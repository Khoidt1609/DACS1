package dao;

import model.Payment;
import model.Booking; // Cần thiết cho các truy vấn liên quan
import model.Customer;
import model.Room;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;
import util.HibernateUtil;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.temporal.ChronoUnit;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class PaymentDAO {

    public List<Object[]> selectAllPaymentInfo() {
        // Phương thức này trả về Object[], có thể giữ nguyên hoặc chuyển sang DTO (Data Transfer Object)
        // Với HQL, việc join và select các trường cụ thể sẽ phức tạp hơn selectAll của một Entity.
        // Bạn có thể lấy Payment entities rồi từ đó lấy thông tin Customer, Room, Booking.
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            // Truy vấn tất cả Payment mà chưa thanh toán, và fetch các đối tượng liên quan
            String hql = "SELECT p FROM Payment p " +
                         "LEFT JOIN FETCH p.booking b " +
                         "LEFT JOIN FETCH b.customer c " +
                         "LEFT JOIN FETCH b.room r " +
                         "WHERE p.paymentStatus LIKE :status";
            Query<Payment> query = session.createQuery(hql, Payment.class);
            query.setParameter("status", "Chưa thanh toán");
            List<Payment> payments = query.list();

            return payments.stream().map(p -> new Object[]{
                p.getpID(),
                p.getBooking().getCustomer().getFullName(),
                p.getBooking().getCustomer().getPhoneNumber(),
                p.getBooking().getCustomer().getIdCard(),
                p.getBooking().getRoom().getrID(),
                p.getBooking().getRoom().getFloor(),
                // Tính rentalDays - cần logic tương tự JDBC, dựa trên checkInDate/checkOutDate từ p.getBooking()
                // Ví dụ: ChronoUnit.DAYS.between(p.getBooking().getCheckInDate().toInstant().atZone(ZoneId.systemDefault()).toLocalDate(), p.getBooking().getCheckOutDate().toInstant().atZone(ZoneId.systemDefault()).toLocalDate()),
                // Cần đảm bảo Date là kiểu java.time.LocalDate hoặc chuyển đổi phù hợp
                calculateRentalDays(p.getBooking()), // Tạo hàm riêng để tính toán
                p.getAmount() != null ? p.getAmount().doubleValue() : 0.0 // Chuyển BigDecimal sang double nếu cột table là double
            }).collect(Collectors.toList());
        } catch (Exception e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }
    
    // Hàm helper để tính số ngày thuê
    private long calculateRentalDays(model.Booking booking) { // Đảm bảo model.Booking được import
        if (booking == null || booking.getCheckinDate() == null || booking.getCheckOutDate() == null) {
            return 0;
        }

        java.util.Date checkInUtilDate = booking.getCheckinDate();
        java.util.Date checkOutUtilDate = booking.getCheckOutDate();

        // Chuyển java.util.Date (hoặc java.sql.Date) sang java.time.LocalDate
        LocalDate checkIn;
        LocalDate checkOut;

        if (checkInUtilDate instanceof java.sql.Date) {
            checkIn = ((java.sql.Date) checkInUtilDate).toLocalDate();
        } else {
            checkIn = checkInUtilDate.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
        }

        if (checkOutUtilDate instanceof java.sql.Date) {
            checkOut = ((java.sql.Date) checkOutUtilDate).toLocalDate();
        } else {
            checkOut = checkOutUtilDate.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
        }
        
        long days = ChronoUnit.DAYS.between(checkIn, checkOut);
        return days < 0 ? 0 : days; // Trả về 0 nếu ngày trả trước ngày nhận
    }


    public int getPaymentcount() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Long> query = session.createQuery("SELECT count(p.pID) FROM Payment p", Long.class);
            return query.uniqueResult().intValue();
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }

    public void insert(String pID, BigDecimal amount, String paymethod, String payStatus, String bID) {
        // Nên truyền vào đối tượng Booking thay vì chỉ bID để thiết lập quan hệ
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            Booking booking = session.get(Booking.class, bID); // Lấy booking từ DB
            if (booking != null) {
                Payment payment = new Payment();
                payment.setpID(pID);
                payment.setAmount(amount);
                payment.setPaymentMethod(paymethod);
                payment.setPaymentStatus(payStatus);
                payment.setBooking(booking); // Thiết lập mối quan hệ
                session.save(payment);
                transaction.commit();
            } else {
                System.err.println("Không tìm thấy Booking với ID: " + bID + " để tạo Payment.");
                if(transaction != null) transaction.rollback();
            }
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            e.printStackTrace();
        }
    }
    
    // Hoặc tốt hơn là:
    public void insert(Payment payment) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            session.save(payment);
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            e.printStackTrace();
        }
    }


    public String getbIDfrompayment(String pID) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Payment payment = session.get(Payment.class, pID);
            if (payment != null && payment.getBooking() != null) {
                return payment.getBooking().getbID();
            }
            return null;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public List<Object[]> find(String cname) {
         try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            String hql = "SELECT p FROM Payment p " +
                         "JOIN FETCH p.booking b " +
                         "JOIN FETCH b.customer c " +
                         "JOIN FETCH b.room r " +
                         "WHERE c.fullName LIKE :customerName AND p.paymentStatus LIKE 'Chưa thanh toán'"; // Thêm điều kiện chưa thanh toán nếu cần
            Query<Payment> query = session.createQuery(hql, Payment.class);
            query.setParameter("customerName", "%" + cname + "%");
            List<Payment> payments = query.list();

            return payments.stream().map(p -> new Object[]{
                p.getpID(),
                p.getBooking().getCustomer().getFullName(),
                p.getBooking().getCustomer().getPhoneNumber(),
                p.getBooking().getCustomer().getIdCard(),
                p.getBooking().getRoom().getrID(),
                p.getBooking().getRoom().getFloor(),
                calculateRentalDays(p.getBooking()),
                p.getAmount() != null ? p.getAmount().doubleValue() : 0.0
            }).collect(Collectors.toList());
        } catch (Exception e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    public BigDecimal getamount(String pID) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Payment payment = session.get(Payment.class, pID);
            return (payment != null) ? payment.getAmount() : BigDecimal.ZERO;
        } catch (Exception e) {
            e.printStackTrace();
            return BigDecimal.ZERO;
        }
    }

    public int getage(String pID) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            // Lấy tuổi từ Customer liên kết qua Booking và Payment
            String hql = "SELECT p.booking.customer.age FROM Payment p WHERE p.pID = :paymentId";
            Query<Integer> query = session.createQuery(hql, Integer.class);
            query.setParameter("paymentId", pID);
            Integer age = query.uniqueResult();
            return (age != null) ? age : -1;
        } catch (Exception e) {
            e.printStackTrace();
            return -1;
        }
    }

    public boolean setstatusp(String pID, String status) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            Payment payment = session.get(Payment.class, pID);
            if (payment != null) {
                payment.setPaymentStatus(status);
                session.update(payment);
                transaction.commit();
                return true;
            }
            if(transaction!=null) transaction.rollback(); // Rollback nếu không tìm thấy payment
            return false;
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            e.printStackTrace();
            return false;
        }
    }

    // setstatuspkieuthanhtoan về cơ bản giống hệt setstatusp,
    // nhưng nó cập nhật paymentMethod thay vì paymentStatus trong code JDBC gốc.
    // Nếu mục đích là cập nhật paymentMethod:
    public boolean setPaymentMethod(String pID, String method) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            Payment payment = session.get(Payment.class, pID);
            if (payment != null) {
                payment.setPaymentMethod(method); // Giả sử có setter này trong Payment Entity
                session.update(payment);
                transaction.commit();
                return true;
            }
            if(transaction!=null) transaction.rollback();
            return false;
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            e.printStackTrace();
            return false;
        }
    }
}