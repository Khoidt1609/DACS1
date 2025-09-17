package controller;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.math.BigDecimal;
import java.sql.Timestamp; // Vẫn có thể dùng nếu cần, nhưng java.util.Date là đủ cho Entity
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Date; // Sử dụng java.util.Date
import java.util.List; // Sử dụng List

import javax.swing.JOptionPane;

import dao.BookingDAO;   // Refactored
import dao.CustomerDAO; // Refactored
import dao.PaymentDAO;  // Refactored
import dao.RoomDAO;     // Refactored
import model.Booking;   // Entity
import model.Customer;  // Entity
import model.Payment;   // Entity
import model.Room;      // Entity
import view.BookingManageView;
import view.BookingView;
import view.MainView;
// import view.Payment_1; // Không thấy được sử dụng trực tiếp trong listener này

public class BookingListener implements ActionListener {
    private BookingView bookingView;
    private BookingDAO bookingDAO;
    private CustomerDAO customerDAO;
    private RoomDAO roomDAO;
    private PaymentDAO paymentDAO;
    private MainView mainView;
    private BookingManageView bookingManageView;

    // private Payment_1 paymentview; // Không thấy sử dụng

    public BookingListener(BookingManageView bookingManageView) {
        this.bookingManageView = bookingManageView;
        this.bookingDAO = new BookingDAO(); // Khởi tạo DAO đã refactor
        // customerDAO và roomDAO sẽ được khởi tạo khi cần trong phương thức search
    }

    public BookingListener(BookingView view, MainView mainView) {
        this.bookingView = view;
        this.mainView = mainView;
        this.bookingDAO = new BookingDAO();
        this.customerDAO = new CustomerDAO();
        this.roomDAO = new RoomDAO();
        this.paymentDAO = new PaymentDAO();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String command = e.getActionCommand();
        if (bookingView != null) { // Xử lý cho BookingView
            if (command.equals("Xác Nhận")) {
                apply();
            } else if (command.equals("Hủy")) {
                cancel();
            }
        } else if (bookingManageView != null) { // Xử lý cho BookingManageView
            if (command.equals("Tìm kiếm")) {
                search();
            }
        }
    }

    public void apply() {
        try {
            // Tạo Customer
            int cNextNum = customerDAO.getNextCustomerNumber(); // Giả sử phương thức này đã được refactor trong CustomerDAO
            String cID = "KH" + cNextNum;
            String name = bookingView.getTextname().getText();
            int age = Integer.parseInt(bookingView.getTextage().getText());
            String phone = bookingView.getTextphone().getText();
            String gender = bookingView.getRdbMale().isSelected() ? "Nam" : "Nữ";
            String idCard = bookingView.getTextCCCD().getText();

            Date checkInDate = bookingView.getDateCheckin().getDate();
            Date checkOutDate = bookingView.getDateCheckout().getDate();

            if (name.isEmpty() || bookingView.getTextage().getText().isEmpty() || phone.isEmpty() || idCard.isEmpty()
                    || checkInDate == null || checkOutDate == null || checkOutDate.before(checkInDate)) {
                JOptionPane.showMessageDialog(bookingView.getFrame(), "Vui lòng điền đầy đủ và chính xác thông tin!");
                return;
            }
            
            // Kiểm tra xem khách hàng đã tồn tại chưa bằng cID hoặc idCard (CMND)
            Customer existingCustomerByIdCard = null; // Sẽ cần thêm phương thức findByIdCard trong CustomerDAO nếu muốn kiểm tra
            // Hoặc dựa vào cID (nếu cID không phải là tự sinh hoàn toàn mà có thể nhập)
            // Customer existingCustomer = customerDAO.selectById(cID); // Nếu cID có thể nhập
            // if(existingCustomer != null) { ... }

            Customer customer = new Customer(cID, name, age, gender, phone, idCard);
            // Nếu không dùng cascade persist từ Booking, bạn cần save customer trước:
            int customerInsertResult = customerDAO.insert(customer);
            if (customerInsertResult <= 0) {
                JOptionPane.showMessageDialog(bookingView.getFrame(), "Không thể lưu thông tin khách hàng!", "Lỗi", JOptionPane.ERROR_MESSAGE);
                return;
            }


            // Lấy thông tin phòng
            String rID = bookingView.getTextroom().getText();
            Room room = roomDAO.selectById(rID); // Lấy Room Entity từ DB
            if (room == null) {
                JOptionPane.showMessageDialog(bookingView.getFrame(), "Phòng không tồn tại!", "Lỗi", JOptionPane.ERROR_MESSAGE);
                return;
            }
            if (!"Đang trống".equalsIgnoreCase(room.getStatus())) {
                 JOptionPane.showMessageDialog(bookingView.getFrame(), "Phòng " + rID + " không ở trạng thái 'Đang trống'!", "Lỗi", JOptionPane.ERROR_MESSAGE);
                return;
            }


            // Tạo Booking
            int bNextNum = bookingDAO.getNextBookingNumber(); // Giả sử phương thức này đã được refactor
            String bID = "BK" + bNextNum;
            Booking booking = new Booking(bID,  checkInDate, checkOutDate,customer, room);

            int result = bookingDAO.insert(booking);

            if (result > 0) {
                // Cập nhật trạng thái phòng (nên thực hiện trong cùng 1 transaction với việc đặt phòng,
                // nhưng DAO hiện tại đang tự uản lý transaction cho mỗi thao tác đơn lẻ)
                // Để đảm bảo, có thể tạo một service layer để quản lý transaction bao gồm nhiều DAO.
                room.setStatus("Đang sử dụng");
                roomDAO.update(room);

                if (mainView != null) {
                    mainView.updateRoom();
                }

                addPaymentForBooking(booking); // Gọi hàm tạo payment

                JOptionPane.showMessageDialog(bookingView.getFrame(), "Đặt phòng thành công!");
                bookingView.getFrame().dispose();
            } else {
                JOptionPane.showMessageDialog(bookingView.getFrame(), "Đặt phòng không thành công! Dữ liệu không hợp lệ.", "Lỗi", JOptionPane.ERROR_MESSAGE);
            }

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(bookingView.getFrame(), "Dữ liệu tuổi không hợp lệ!", "Lỗi", JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(bookingView.getFrame(), "Đã xảy ra lỗi: " + e.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        }
    }

    public void cancel() {
        if (bookingView != null && bookingView.getFrame() != null) {
            bookingView.getFrame().dispose();
        }
    }

    public void search() { // Cho BookingManageView
        try {
            Date searchDate = bookingManageView.getDateChooser().getDate();
            String selectedType = bookingManageView.getComboBox().getSelectedItem().toString();

            if (searchDate == null) {
                JOptionPane.showMessageDialog(bookingManageView, "Vui lòng chọn ngày.");
                return;
            }

            String dateProperty; // Tên thuộc tính trong Booking Entity
            if (selectedType.equals("Ngày Đặt")) {
                dateProperty = "checkInDate";
            } else if (selectedType.equals("Ngày Trả")) {
                dateProperty = "checkOutDate";
            } else {
                JOptionPane.showMessageDialog(bookingManageView, "Loại tìm kiếm không hợp lệ.", "Lỗi", JOptionPane.ERROR_MESSAGE);
                return;
            }

            List<Booking> list = bookingDAO.searchByDate(dateProperty, searchDate); // DAO trả về List
            if (list.isEmpty()) {
                JOptionPane.showMessageDialog(bookingManageView, "Không tìm thấy kết quả phù hợp.", "Kết quả", JOptionPane.INFORMATION_MESSAGE);
            }
            bookingManageView.updateBooking(new ArrayList<>(list)); // Chuyển List sang ArrayList nếu view yêu cầu

        } catch (Exception e) {
            JOptionPane.showMessageDialog(bookingManageView, "Lỗi khi tìm kiếm: " + e.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        }
    }

    // Đổi tên phương thức để rõ ràng hơn
    public void addPaymentForBooking(Booking booking) { // Đảm bảo booking được truyền vào là non-null và có ID
        try {
            if (booking == null || booking.getbID() == null) {
                System.err.println("Booking hoặc Booking ID là null trong addPaymentForBooking.");
                return;
            }
            int count = paymentDAO.getPaymentcount();
            String pID = "Pay" + (count + 1); // Xem xét lại cách tạo pID cho an toàn hơn

            LocalDate checkInLd = booking.getCheckinDate().toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
            LocalDate checkOutLd = booking.getCheckOutDate().toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
            long daysBetween = ChronoUnit.DAYS.between(checkInLd, checkOutLd);
            if (daysBetween <= 0) { // Nếu cùng ngày hoặc ngày trả trước, tính là 1 ngày
                 daysBetween = 1;
            }

            BigDecimal pricePerDay = booking.getRoom().getPrice(); // Giả sử Room.getPrice() trả về BigDecimal
            // Nếu getPrice() trả về double:
            // BigDecimal pricePerDay = BigDecimal.valueOf(booking.getRoom().getPrice());
            
            BigDecimal days = BigDecimal.valueOf(daysBetween);
            BigDecimal amount = pricePerDay.multiply(days);
            String status = "Chưa thanh toán";
            String paymentMethod = "Tiền mặt"; 

            Payment newPayment = new Payment();
            newPayment.setpID(pID);
            newPayment.setAmount(amount);
            newPayment.setPaymentMethod(paymentMethod);
            newPayment.setPaymentStatus(status);
            newPayment.setBooking(booking); // *** Quan trọng: Thiết lập đối tượng Booking cho Payment ***

            paymentDAO.insert(newPayment); // *** Gọi phương thức insert(Payment payment) của PaymentDAO ***
        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "Lỗi khi tự động tạo hóa đơn: " + e.getMessage(), "Lỗi Payment", JOptionPane.ERROR_MESSAGE);
        }
    }
}