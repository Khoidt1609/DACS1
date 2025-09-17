package view;

import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import javax.swing.BorderFactory;
import javax.swing.BoxLayout;
import javax.swing.JLabel;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPopupMenu;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;

import dao.RoomDAO;
import model.Room;

public class RoomPanel extends JPanel {
    private Room room;
    private MainView mainView;

    public RoomPanel(Room room, MainView mainView) {
        this.room = room;
        this.mainView = mainView;
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        setPreferredSize(new Dimension(140, 90));
        setBorder(BorderFactory.createLineBorder(Color.GRAY, 1));
        init();
        setupRightClickMenu();
    }

    private void init() {
        
        JLabel lblSoPhong = new JLabel("Phòng: " + room.getrID());
	    lblSoPhong.setFont(new Font("Arial", Font.PLAIN, 12));
	    lblSoPhong.setAlignmentX(Component.CENTER_ALIGNMENT);
	    lblSoPhong.setForeground(Color.WHITE);
	    
	    JLabel lblLoai = new JLabel("Loại: " + room.getRoomType());
	    lblLoai.setFont(new Font("Arial", Font.PLAIN, 12));
	    lblLoai.setAlignmentX(Component.CENTER_ALIGNMENT);
	    lblLoai.setForeground(Color.WHITE);

	    switch (room.getStatus()) {
        case "Đang trống":
        	setBackground(new Color(0, 200, 102));
            break;
        case "Đang sử dụng":
        	setBackground(new Color(255, 51, 51));
            break;
        case "Đang dọn dẹp":
        	setBackground(new Color(0, 204, 204));
            break;
    }
	    
	    JLabel lblTinhTrang = new JLabel("Tình trạng: " + room.getStatus());
	    lblTinhTrang.setFont(new Font("Arial", Font.PLAIN, 12));
	    lblTinhTrang.setAlignmentX(Component.CENTER_ALIGNMENT);
	    lblTinhTrang.setForeground(Color.WHITE);
	    

	    add(lblSoPhong);
	    add(lblLoai);
	    add(lblTinhTrang);
    }
    private void setupRightClickMenu() {
        JPopupMenu popupMenu = new JPopupMenu();
        JMenuItem itemBooking = new JMenuItem("Đặt phòng");
//        JMenuItem itemDetail = new JMenuItem("Chi tiết phòng");
        JMenuItem itemClean = new JMenuItem("Dọn dẹp phòng");
        JMenuItem itemDone = new JMenuItem("Phòng trống");

        itemBooking.addActionListener(e -> {
            BookingView bookingView = new BookingView(room, mainView);
            bookingView.getFrame().setVisible(true);
        });
        
        itemClean.addActionListener(e -> {
            room.setStatus("Đang dọn dẹp");
            RoomDAO roomDAO = new RoomDAO();
            roomDAO.update(room);
            mainView.updateRoom();
        });
        itemDone.addActionListener(e -> {
            room.setStatus("Đang trống");
            RoomDAO roomDAO = new RoomDAO();
            roomDAO.update(room);
            mainView.updateRoom();
        });
        
        popupMenu.add(itemBooking);
//        popupMenu.add(itemDetail);
        popupMenu.add(itemClean);
        popupMenu.add(itemDone);
        
        addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                if (SwingUtilities.isRightMouseButton(e)) {
                    popupMenu.show(e.getComponent(), e.getX(), e.getY());
                }
            }
        });
    }
    
}
