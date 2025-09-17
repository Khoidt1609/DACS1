package controller;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList; // Cần thiết nếu view yêu cầu ArrayList
import java.util.List;

import javax.swing.JOptionPane;
// Các import liên quan đến tính toán ngày/tiền không còn cần thiết ở listener nếu DAO đã xử lý
// import java.math.BigDecimal;
// import java.sql.Timestamp;
// import java.time.LocalDate;
// import java.time.temporal.ChronoUnit;

import dao.BookingDAO; // Refactored
import dao.PaymentDAO; // Refactored
import dao.RoomDAO;    // Refactored
// import model.Booking; // Không cần trực tiếp ở đây nữa

import view.MainView;
import view.Payment_1;
import view.Payment_2;

public class PaymentListener implements ActionListener {
    private Payment_1 payment1View; // Đổi tên biến để rõ ràng hơn
    private PaymentDAO paymentDAO;
    private MainView mainView; // Đổi tên biến để rõ ràng hơn

    // BookingDAO và RoomDAO có thể không cần thiết ở đây nữa nếu logic đã chuyển vào PaymentDAO
    // private BookingDAO bookingDAO = new BookingDAO();
    // private RoomDAO roomDAO = new RoomDAO();
    // private int count = 0; // Không thấy sử dụng
    // private BigDecimal amount; // Không thấy sử dụng
    // private Payment_2 payment2; // Không nên là instance member nếu chỉ tạo khi cần
    // private Booking booking; // Không thấy sử dụng

    public PaymentListener(Payment_1 payment1View, PaymentDAO paymentDAO, MainView mainView) {
        this.payment1View = payment1View;
        this.paymentDAO = paymentDAO; // Khởi tạo PaymentDAO đã refactor
        this.mainView = mainView;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String cmd = e.getActionCommand();
        try {
            if (cmd.equalsIgnoreCase("Thanh Toán")) {
                // Kiểm tra xem có dòng nào được chọn trong bảng không
                if (payment1View.getTable().getSelectedRow() == -1) {
                    JOptionPane.showMessageDialog(payment1View.getFrame(), "Vui lòng chọn một hóa đơn để thanh toán!", "Thông báo", JOptionPane.INFORMATION_MESSAGE);
                    return;
                }
                Payment_2 payment2 = new Payment_2(); // chỉ tạo khi cần
                payment2.showWindow();
                
                payment2.displayInforFromPayment1(); // Gọi phương thức mới để lấy dữ liệu từ Payment_1
            } else if (cmd.equalsIgnoreCase("Tìm")) {
                findPayment();
            } else if (cmd.equalsIgnoreCase("Tải lại")) {
                payment1View.displayAllUnpaidPayments(); // Gọi phương thức để hiển thị tất cả hóa đơn chưa thanh toán
            }
        } catch (Exception e2) {
            JOptionPane.showMessageDialog(payment1View.getFrame(), "Đã xảy ra lỗi: " + e2.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
            e2.printStackTrace();
        }
    }

    public void findPayment() {
        payment1View.displayFoundPayments(); // Payment_1 sẽ tự lấy keyword và gọi DAO
    }
}	