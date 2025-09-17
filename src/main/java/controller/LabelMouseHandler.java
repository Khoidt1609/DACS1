package controller;

import java.awt.Color;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import javax.swing.BorderFactory;
import javax.swing.JLabel;

// Các DAO import vẫn giữ nguyên, vì chúng ta vẫn new DAO khi cần
import dao.RoomDAO;
import dao.CustomerDAO; // Thêm nếu CustomerView cần DAO
import dao.PaymentDAO;  // Thêm nếu Payment_1 cần DAO
import dao.BookingDAO;  // Thêm nếu BookingManageView cần DAO
// import dao.StatisticDAO; // StatisticView tự khởi tạo DAO

import view.BookingManageView;
import view.CustomerView;
import view.LoginView;
import view.MainView;
import view.Payment_1;
import view.RoomView;
import view.StatisticView;

public class LabelMouseHandler extends MouseAdapter {
    private JLabel label;
    private MainView mainView;
    private String action;

    public LabelMouseHandler(JLabel label, MainView mainView, String action) {
        this.label = label;
        this.mainView = mainView;
        this.action = action;
    }

    @Override
    public void mouseClicked(MouseEvent e) {
        switch (action) {
            case "room":
                // Truyền MainView và RoomDAO đã refactor (nếu RoomView cần)
                RoomView roomView = new RoomView(mainView, new RoomDAO());
                roomView.showWindow();
                break;
            case "customer":
                // Truyền CustomerDAO đã refactor nếu CustomerView cần
                CustomerView customerView = new CustomerView(mainView, new CustomerDAO());
                customerView.showWindow();
                break;
            case "exit":
                if (mainView != null) {
                    mainView.dispose();
                }
                LoginView loginView = new LoginView(); // LoginView tự quản lý DAO
                loginView.getFrame().setVisible(true);
                break;
            case "payment":
                // Truyền PaymentDAO đã refactor nếu Payment_1 cần
                Payment_1 payment1 = new Payment_1(mainView, new PaymentDAO());
                payment1.showWindow();
                break;
            case "booking":
                // BookingManageView tự khởi tạo BookingDAO
                BookingManageView bookingManageView = new BookingManageView();
                bookingManageView.setVisible(true); // Nên là showWindow() hoặc tương tự để nhất quán
                break;
            case "statistic":
                // StatisticView tự khởi tạo StatisticDAO
                StatisticView statisticView = new StatisticView();
                statisticView.showWindow();
                break;
        }
    }

    @Override
    public void mouseEntered(MouseEvent e) {
        label.setBorder(BorderFactory.createLineBorder(Color.BLACK));
    }

    @Override
    public void mouseExited(MouseEvent e) {
        label.setBorder(BorderFactory.createEmptyBorder());
    }
}