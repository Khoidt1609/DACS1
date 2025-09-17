package dao;

import model.Booking;
import model.Customer;
import model.Room;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;
import util.HibernateUtil;

import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.Root;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class BookingDAO implements DAOInterface<Booking> {
	
	public BookingDAO() {
		
	}
    @Override
    public int insert(Booking booking) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            session.save(booking);
            transaction.commit();
            
            return 1;
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            e.printStackTrace();
            return 0;
        }
    }

    @Override
    public int update(Booking booking) {
        
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            session.update(booking);
            transaction.commit();
            return 1;
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            e.printStackTrace();
            return 0;
        }
    }

    @Override
    public int delete(Booking booking) {
     
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            Booking bookingToDelete = session.get(Booking.class, booking.getbID());
            if (bookingToDelete != null) {
                session.delete(bookingToDelete);
            }
            transaction.commit();
            return 1;
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            e.printStackTrace();
            return 0;
        }
    }

    @Override
    public Booking selectById(String bID) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            // Tương tự selectAll, cân nhắc JOIN FETCH nếu cần
            Query<Booking> query = session.createQuery(
                "SELECT b FROM Booking b LEFT JOIN FETCH b.customer LEFT JOIN FETCH b.room WHERE b.bID = :bookingId", Booking.class
            );
            query.setParameter("bookingId", bID);
            return query.uniqueResult();
            // Hoặc: return session.get(Booking.class, bID); (sẽ load lazy customer và room)
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    @Override
    public List<Booking> selectAll() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("FROM Booking", Booking.class).list();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }



    public synchronized int getNextBookingNumber() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            String prefix = "BK";
            Query<String> query = session.createNativeQuery(
                "SELECT MAX(CAST(SUBSTRING(bID, " + (prefix.length() + 1) + ") AS UNSIGNED)) FROM booking WHERE bID LIKE :prefix"
            );
            query.setParameter("prefix", prefix + "%");
            Object result = query.uniqueResult();
            if (result != null) {
                return ((Number) result).intValue() + 1;
            } else {
                return 1;
            }
        } catch (Exception e) {
            e.printStackTrace();
            return 1;
        }
    }

    public List<Booking> searchByDate(String column, Date date) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            CriteriaBuilder cb = session.getCriteriaBuilder();
            CriteriaQuery<Booking> cq = cb.createQuery(Booking.class);
            Root<Booking> root = cq.from(Booking.class);

            cq.select(root)
                    .where(cb.equal(root.get(column), date));

            return session.createQuery(cq).list();
        } catch (Exception e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    public Timestamp getDayIn(String bID) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Booking booking = session.get(Booking.class, bID);
            return (booking != null) ? new Timestamp(booking.getCheckinDate().getTime()) : null;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public Timestamp getDayOut(String bID) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Booking booking = session.get(Booking.class, bID);
            return (booking != null) ? new Timestamp(booking.getCheckOutDate().getTime()) : null;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public String getrID(String bID) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Booking booking = session.get(Booking.class, bID);
            return (booking != null) ? booking.getRoom().getrID() : null;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

	@Override
	public ArrayList<Booking> searchByCondition(String condition, String keyword) {
		// TODO Auto-generated method stub
		return null;
	}
}