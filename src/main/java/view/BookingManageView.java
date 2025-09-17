package view;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import java.awt.Font;
import java.awt.HeadlessException;

import javax.swing.JTextField;
import com.toedter.calendar.JCalendar;
import com.toedter.components.JLocaleChooser;

import controller.BookingListener;
import dao.BookingDAO;
import model.Booking;

import com.toedter.calendar.JDateChooser;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.DefaultComboBoxModel;
import java.awt.Scrollbar;
import java.awt.ScrollPane;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;
import java.awt.event.ActionEvent;

public class BookingManageView extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTable table;
	private BookingDAO bookingDAO = new BookingDAO();
	private JDateChooser dateChooser;
	private JComboBox comboBox;
	/**
	 * Launch the application.
	 */
	
	
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					BookingManageView frame = new BookingManageView();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}


	/**
	 * Create the frame.
	 */
	
	
	public BookingManageView() {
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setBounds(100, 100, 571, 501);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lblbooking = new JLabel("Quản Lý Đặt Phòng");
		lblbooking.setFont(new Font("Tahoma", Font.BOLD, 24));
		lblbooking.setBounds(143, 10, 249, 35);
		contentPane.add(lblbooking);
		
		dateChooser = new JDateChooser();
		dateChooser.setBounds(154, 71, 238, 29);
		contentPane.add(dateChooser);
		
		JButton btnSearch = new JButton("Tìm kiếm");
		btnSearch.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
			}
		});
		btnSearch.setFont(new Font("Tahoma", Font.PLAIN, 14));
		btnSearch.setBounds(402, 71, 96, 29);
		contentPane.add(btnSearch);
		
		comboBox = new JComboBox();
		comboBox.setModel(new DefaultComboBoxModel(new String[] {"Ngày Đặt", "Ngày Trả"}));
		comboBox.setFont(new Font("Tahoma", Font.PLAIN, 14));
		comboBox.setBounds(37, 71, 107, 29);
		contentPane.add(comboBox);

		table = new JTable();
		table.setFont(new Font("Tahoma", Font.PLAIN, 12));
		table.setModel(new DefaultTableModel(
			new Object[][] {
			},
			new String[] {
				"Mã đặt phòng", "Ngày đặt phòng", "Ngày trả phòng", "Mã khách hàng", "Mã phòng"
			}
		));
		table.getColumnModel().getColumn(0).setPreferredWidth(84);
		table.getTableHeader().setFont(new Font("Tahoma", Font.PLAIN, 13));
		JScrollPane scrollPane = new JScrollPane(table);
		scrollPane.setBounds(10, 121, 537, 332);
		contentPane.add(scrollPane);
		
		List<Booking> list = bookingDAO.selectAll();
		updateBooking(new ArrayList());
		
		BookingListener bookingListener = new BookingListener(this);
		btnSearch.addActionListener(bookingListener);
	}
	public void updateBooking(List<Booking> list) {
		DefaultTableModel tableModel = (DefaultTableModel) table.getModel();
		tableModel.setRowCount(0);
		
		for (Booking booking : list) {
			Object[] rowData = {
					booking.getbID(), booking.getCheckinDate(), booking.getCheckOutDate(), booking.getCustomer().getcID(), booking.getRoom().getrID()
			};
			tableModel.addRow(rowData);
		}
	}


	public JDateChooser getDateChooser() {
		return dateChooser;
	}


	public void setDateChooser(JDateChooser dateChooser) {
		this.dateChooser = dateChooser;
	}


	public JComboBox getComboBox() {
		return comboBox;
	}


	public void setComboBox(JComboBox comboBox) {
		this.comboBox = comboBox;
	}
	
}
