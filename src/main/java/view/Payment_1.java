package view;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.SwingConstants;
import java.awt.Font;
import java.sql.Date;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import javax.swing.JTextField;
import javax.swing.JTable;
import javax.swing.JScrollBar;
import javax.swing.JButton;
import com.toedter.components.JSpinField;

import controller.PaymentListener;
import dao.BookingDAO;

import dao.PaymentDAO;
import dao.RoomDAO;
import model.Customer;
import model.Payment;

import com.toedter.calendar.JDateChooser;
import javax.swing.table.DefaultTableModel;
import javax.swing.JScrollPane;
import java.awt.Color;

public class Payment_1 {

	private JFrame frame;
	private JTextField textfindname;
	private JTable table;
	private JLabel lblTnKhchHng;
	private JTextField textName;
	private JTextField textnoRoom;
	private JLabel lblPhngS;
	private JButton btnthanhtoan;
	public static JTable table_1;
	private JScrollPane scrollPane;
	
	
	private MainView mainview;
	private PaymentDAO paymentDAO;
	private BookingDAO checkinDAO = new BookingDAO();
	private JDateChooser dateChooser = new JDateChooser();
	private JButton btnRefresh;

	/**
	 * Launch the application.
	 */
	
//	  public static void main(String[] args) { EventQueue.invokeLater(new
//	  Runnable() { public void run() { try { Payment_1 window = new
//	  Payment_1(); window.frame.setVisible(true); } catch (Exception e) {
//	  e.printStackTrace(); } } }); }
//	 

	/**
	 * Create the application.
	 */
	public Payment_1(MainView mainView, PaymentDAO paymentDAO) {
	    this.mainview = mainView;
	    this.paymentDAO = paymentDAO;
	    initialize();
	}

	public Payment_1() {
	    this.mainview = null;
	    this.paymentDAO = new PaymentDAO();
	    initialize();
	}
	
	public void showWindow() {
	    frame.setVisible(true);
	    displayFoundPayments();
	}
	public JFrame getFrame() {
		return frame;
	}

	public void setFrame(JFrame frame) {
		this.frame = frame;
	}

	public JTable getTable() {
		return table;
	}

	public void setTable(JTable table) {
		this.table = table;
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		frame = new JFrame();
		frame.setBounds(100, 100, 963, 568);
		frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		frame.getContentPane().setLayout(null);
		
		JLabel lblcheckout = new JLabel("Dịch Vụ Thanh Toán");
		lblcheckout.setFont(new Font("Tahoma", Font.BOLD, 22));
		lblcheckout.setHorizontalAlignment(SwingConstants.CENTER);
		lblcheckout.setBounds(26, 27, 253, 74);
		frame.getContentPane().add(lblcheckout);
		
		JLabel lblNewLabel = new JLabel("Tên");
		lblNewLabel.setFont(new Font("Tahoma", Font.BOLD, 15));
		lblNewLabel.setBounds(375, 65, 51, 26);
		frame.getContentPane().add(lblNewLabel);
		
		textfindname = new JTextField(); //text de tim ten khach hangs
		textfindname.setFont(new Font("Patrick Hand", Font.PLAIN, 16));
		textfindname.setBounds(375, 90, 266, 26);
		frame.getContentPane().add(textfindname);
		textfindname.setColumns(10);
		
		lblTnKhchHng = new JLabel("Tên Khách Hàng");
		lblTnKhchHng.setFont(new Font("Tahoma", Font.BOLD, 15));
		lblTnKhchHng.setBounds(41, 407, 124, 26);
		frame.getContentPane().add(lblTnKhchHng);
		
		textName = new JTextField(); 
		textName.setToolTipText("");
		textName.setHorizontalAlignment(SwingConstants.LEFT);
		textName.setFont(new Font("Patrick Hand", Font.BOLD, 20));
		textName.setBounds(41, 436, 282, 37);
		frame.getContentPane().add(textName);
		textName.setColumns(10);
		
		textnoRoom = new JTextField();
		textnoRoom.setHorizontalAlignment(SwingConstants.LEFT);
		textnoRoom.setFont(new Font("Patrick Hand", Font.BOLD, 20));
		textnoRoom.setColumns(10);
		textnoRoom.setBounds(339, 436, 146, 37);
		frame.getContentPane().add(textnoRoom);
		
		lblPhngS = new JLabel("Phòng Số");
		lblPhngS.setFont(new Font("Tahoma", Font.BOLD, 15));
		lblPhngS.setBounds(339, 407, 124, 26);
		frame.getContentPane().add(lblPhngS);
		
		JButton btnfind = new JButton("Tìm");
		btnfind.setFont(new Font("Tahoma", Font.BOLD, 15));
		btnfind.setBounds(682, 90, 96, 23);
		frame.getContentPane().add(btnfind);
		btnfind.addActionListener(new PaymentListener(this, paymentDAO, mainview));
		
		btnthanhtoan = new JButton("Thanh Toán");
		btnthanhtoan.setFont(new Font("Tahoma", Font.BOLD, 15));
		btnthanhtoan.setBounds(759, 438, 124, 34);
		frame.getContentPane().add(btnthanhtoan);
		btnthanhtoan.addActionListener(new PaymentListener(this, paymentDAO, mainview));

		
		
		
		dateChooser.setBounds(510, 435, 185, 38);
		frame.getContentPane().add(dateChooser);
		
		JLabel lnlngaytraphong = new JLabel("Ngày Trả Phòng");
		lnlngaytraphong.setFont(new Font("Tahoma", Font.BOLD, 15));
		lnlngaytraphong.setBounds(510, 407, 124, 26);
		frame.getContentPane().add(lnlngaytraphong);
		
		table_1 = new JTable();
		table_1.setFont(new Font("Tahoma", Font.PLAIN, 15));
		table_1.setModel(new DefaultTableModel(
			new Object[][] {
			},
			new String[] {
				"M\u00E3 s\u1ED1", "H\u1ECD v\u00E0 T\u00EAn", "S\u0110T", "CCCD", "S\u1ED1 Ph\u00F2ng", "T\u1EA7ng", "S\u1ED1 Ng\u00E0y", "Th\u00E0nh Ti\u1EC1n"
			}
		));
		
		scrollPane = new JScrollPane(table_1);
		scrollPane.setBounds(41, 141, 870, 265);
		frame.getContentPane().add(scrollPane);
		
		btnRefresh = new JButton("Tải lại");
		btnRefresh.setFont(new Font("Tahoma", Font.BOLD, 15));
		btnRefresh.setBounds(788, 90, 124, 26);
		frame.getContentPane().add(btnRefresh);
		btnRefresh.addActionListener(new PaymentListener(this, paymentDAO, mainview));
		
		table_1.getSelectionModel().addListSelectionListener(e -> {
		    if (!e.getValueIsAdjusting()) { // Kiểm tra xem người dùng đã chọn xong chưa
		        displayinfor2(); // Gọi hàm để hiển thị thông tin của dòng đã chọn
		    }
		});
		
	}
	
	public JTextField getfindname() {
		return textfindname;
	}

	
	public void displayAllUnpaidPayments() {
	    String[] columnNames = {"Mã thanh toán", "Họ và tên", "SĐT", "CCCD", "Số phòng", "Tầng", "Số ngày thuê", "Thành tiền"};
	    DefaultTableModel model = new DefaultTableModel(columnNames, 0);	    	    
	    List<Object[]> payments = paymentDAO.selectAllPaymentInfo();	   
	    for (Object[] row : payments) {
	        model.addRow(row);
	    }	    
	    table_1.setModel(model); 
	}

	public void displayinfor2() {
		    DefaultTableModel table_2 = (DefaultTableModel) this.table_1.getModel();
		    int selectedRow = table_1.getSelectedRow(); 
		    String cName = table_2.getValueAt(selectedRow, 1).toString();
		    String rID = table_2.getValueAt(selectedRow, 4).toString();
		    Timestamp dateCheckout = checkinDAO.getDayOut(paymentDAO.getbIDfrompayment(table_2.getValueAt(selectedRow, 0).toString()));
		    
		    this.textName.setText(cName);
		    this.textnoRoom.setText(rID);
		    dateChooser.setDate(dateCheckout);
	}

	public void displayFoundPayments() {
	    String cname = getfindname().getText().trim();
	    String[] columnNames = {"Mã thanh toán", "Họ và tên", "SĐT", "CCCD", "Số phòng", "Tầng", "Số ngày thuê", "Thành tiền"};
	    DefaultTableModel model = new DefaultTableModel(columnNames, 0);

	    List<Object[]> payments = paymentDAO.find(cname);

	    if (payments.isEmpty()) {	        
	        JOptionPane.showMessageDialog(frame, "Không tìm thấy khách hàng có tên: " + cname); 
	        return; 
	    }
	    for (Object[] row : payments) {
	        model.addRow(row);
	    }
	    table_1.setModel(model); 
	}


	
//	
	public void updateTable(Customer customer) {
	    // Lấy model của bảng
	    DefaultTableModel tableModel = (DefaultTableModel) table_1.getModel();
	    
	    
	    tableModel.setRowCount(0);
	    
	    // Thêm dòng khách hàng vào bảng
	    Object[] row = {
	        customer.getcID(), // Mã số khách hàng
	        customer.getFullName(), // Họ và tên
	        customer.getPhoneNumber(), // Số điện thoại
	        customer.getIdCard(), // CCCD
	        "Chưa có thông tin phòng", // Thông tin phòng, nếu có thể thêm, thì thay đổi
	        "Chưa có thông tin tầng", // Thông tin tầng
	        "Chưa có thông tin ngày", // Ngày trả phòng, nếu có thể thêm, thì thay đổi
	        "Chưa có thông tin thành tiền" // Thành tiền, nếu có thể thêm, thì thay đổi
	    };
	    tableModel.addRow(row); // Thêm dòng vào bảng
	}
}