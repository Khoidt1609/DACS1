package controller;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
// import java.util.ArrayList; // Không cần ở đây

import javax.swing.JOptionPane;
// import javax.swing.table.DefaultTableModel; // Không cần trực tiếp thao tác với table model của Payment_1

import dao.BookingDAO; // Có thể cần nếu logic phức tạp, nhưng thường không cần ở đây
import dao.PaymentDAO; // Refactored
import dao.RoomDAO;    // Refactored
import view.MainView;
import view.Payment_1;
// import view.Payment_1; // Không cần trực tiếp tham chiếu đến UI của Payment_1
import view.Payment_2;

public class PaymentListener2 implements ActionListener {
    private Payment_2 payment2View; // Đổi tên biến
    private PaymentDAO paymentDAO;
    private MainView mainView; // Đổi tên biến
    // private boolean check = false; // Không cần thiết là instance member

    // RoomDAO và BookingDAO có thể không cần nếu PaymentDAO đã đủ thông tin
    // private RoomDAO roomDAO;
    // private BookingDAO bookingDAO;

    public PaymentListener2(Payment_2 payment2View, PaymentDAO paymentDAO, MainView mainView) {
        this.payment2View = payment2View;
        this.paymentDAO = paymentDAO; // Khởi tạo PaymentDAO đã refactor
        this.mainView = mainView;
        // Khởi tạo DAO không cần thiết ở đây nếu chúng không được dùng
        // this.roomDAO = new RoomDAO();
        // this.bookingDAO = new BookingDAO();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String cmd = e.getActionCommand();
        try {
            String currentPID = payment2View.getPID(); // Lấy pID từ Payment_2
            if (currentPID == null || currentPID.isEmpty()) {
                 JOptionPane.showMessageDialog(payment2View.getFrame(), "Không có thông tin hóa đơn để xử lý!", "Lỗi", JOptionPane.ERROR_MESSAGE);
                return;
            }

            if (cmd.equalsIgnoreCase("Xác Nhận")) {
                // Giả sử paymentMethod được chọn qua UI hoặc mặc định
//                String paymentMethod = payment2View.getSelectedPaymentMethod(); // Cần thêm phương thức này vào Payment_2
                                                                            // Hoặc nếu chỉ có tiền mặt và QR, thì QR đã cập nhật rồi.
                
                // Cập nhật trạng thái thanh toán
                boolean successPaymentStatus = paymentDAO.setstatusp(currentPID, "Đã thanh toán");
                // Cập nhật phương thức thanh toán (nếu chưa được cập nhật bởi nút QR)
                // boolean successPaymentMethod = paymentDAO.setPaymentMethod(currentPID, paymentMethod);


                if (successPaymentStatus) {
                    // Cập nhật trạng thái phòng thành "Đang dọn dẹp" hoặc "Đang trống" tùy logic
                    // Điều này cần lấy Booking ID từ Payment ID, rồi lấy Room ID từ Booking ID
                    String bID = paymentDAO.getbIDfrompayment(currentPID);
                    if (bID != null) {
                        BookingDAO bookingDAO = new BookingDAO(); // Khởi tạo khi cần
                        String rID = bookingDAO.getrID(bID);
                        if (rID != null) {
                            RoomDAO roomDAO = new RoomDAO(); // Khởi tạo khi cần
                            model.Room room = roomDAO.selectById(rID);
                            if (room != null) {
                                room.setStatus("Đang dọn dẹp"); // Hoặc "Đang trống"
                                roomDAO.update(room);
                                if (mainView != null) {
                                    mainView.updateRoom(); // Cập nhật UI chính
                                }
                            }
                        }
                    }
                    
                    payment2View.unshowWindow();
                    JOptionPane.showMessageDialog(mainView, "Thanh toán thành công!");
                    // Cập nhật lại bảng ở Payment_1 view
//                    if (Payment_1.getInstance() != null) { // Nếu Payment_1 là singleton hoặc có thể truy cập static
//                        Payment_1.getInstance().displayAllUnpaidPayments();
//                    }

                } else {
                    JOptionPane.showMessageDialog(mainView, "Thanh toán thất bại!");
                }
            } else if (cmd.equalsIgnoreCase("Hủy")) {
                payment2View.unshowWindow();
            } else if (cmd.equalsIgnoreCase("QR")) {
                // Cập nhật phương thức thanh toán là Chuyển Khoản (CK)
                boolean successMethod = paymentDAO.setPaymentMethod(currentPID, "CK");
                if (successMethod) {
                     payment2View.showQR(); 
                    
                } else {
                    JOptionPane.showMessageDialog(payment2View.getFrame(), "Lỗi khi chọn phương thức QR!", "Lỗi", JOptionPane.ERROR_MESSAGE);
                }
            } else if (cmd.equalsIgnoreCase("Tính")) {
                payment2View.calculateChange(); // Gọi phương thức tính tiền thối
            }
        } catch (Exception e2) {
            JOptionPane.showMessageDialog(payment2View.getFrame(), "Đã xảy ra lỗi: " + e2.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
            e2.printStackTrace();
        }
    }
}