package view;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JLabel;
import java.awt.BorderLayout;
import java.awt.Font;
import java.math.BigDecimal;

import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableModel;

import controller.PaymentListener;
import controller.PaymentListener2;
import dao.PaymentDAO;

import javax.swing.JTextField;
import javax.swing.JTextArea;
import javax.swing.JSeparator;
import javax.swing.ImageIcon;
import javax.swing.JButton;

public class Payment_2 {

	private JFrame frame;
	private JLabel lblThngTinKhch;
	private JTextField textcName;
	private JTextField textcAge;
	private JLabel lblTui;
	private JTextField textcPhone;
	private JLabel lblSt;
	private JTextField textcIDcard;
	private JLabel lblCccd;
	private JLabel lblThngTinThanh;
	private JLabel lblTn_1;
	private JTextField textamount;
	private JLabel lblTn_2;
	private JTextField textamount2;
	private JLabel lblTn_3;
	private JTextField textamount3;
	private JButton btncancel;
	private JButton btnQrCode;
	
	private MainView mainview;
	private PaymentDAO paymentDAO;
	private Payment_1 payment1;
	/**
	 * Launch the application.
	 */
	
//	  public static void main(String[] args) { EventQueue.invokeLater(new
//	  Runnable() { public void run() { try { Payment_2 window = new
//	  Payment_2(); window.frame.setVisible(true); } catch (Exception e) {
//	  e.printStackTrace(); } } }); }
//	 
	  

	/**
	 * Create the application.
	 */
	public Payment_2(MainView mainView, PaymentDAO paymentDAO) {
	    this.mainview = mainView;
	    this.paymentDAO = paymentDAO;
	    initialize();
	}

	public Payment_2() {
	    this.mainview = null;
	    this.paymentDAO = new PaymentDAO();
	    initialize();
	}
	public void showWindow() {
	    frame.setVisible(true);
	    
	}
	public void unshowWindow() {
	    frame.setVisible(false);
	    
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		frame = new JFrame();
		frame.setBounds(100, 100, 464, 550);
		frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		frame.getContentPane().setLayout(null);
		
		JLabel lblcheckout = new JLabel("Dịch Vụ Thanh Toán");
		lblcheckout.setBounds(10, 30, 429, 27);
		lblcheckout.setHorizontalAlignment(SwingConstants.CENTER);
		lblcheckout.setFont(new Font("Tahoma", Font.BOLD, 22));
		frame.getContentPane().add(lblcheckout);
		
		lblThngTinKhch = new JLabel("Thông Tin Khách Hàng");
		lblThngTinKhch.setHorizontalAlignment(SwingConstants.CENTER);
		lblThngTinKhch.setFont(new Font("Tahoma", Font.BOLD, 15));
		lblThngTinKhch.setBounds(40, 67, 181, 27);
		frame.getContentPane().add(lblThngTinKhch);
		
		textcName = new JTextField();
		textcName.setBounds(112, 103, 253, 27);
		frame.getContentPane().add(textcName);
		textcName.setColumns(10);
		
		JLabel lblTn = new JLabel("Tên");
		lblTn.setHorizontalAlignment(SwingConstants.CENTER);
		lblTn.setFont(new Font("Tahoma", Font.BOLD, 15));
		lblTn.setBounds(50, 101, 66, 27);
		frame.getContentPane().add(lblTn);
		
		textcAge = new JTextField();
		textcAge.setColumns(10);
		textcAge.setBounds(112, 142, 253, 27);
		frame.getContentPane().add(textcAge);
		
		lblTui = new JLabel("Tuổi");
		lblTui.setHorizontalAlignment(SwingConstants.CENTER);
		lblTui.setFont(new Font("Tahoma", Font.BOLD, 15));
		lblTui.setBounds(50, 140, 66, 27);
		frame.getContentPane().add(lblTui);
		
		textcPhone = new JTextField();
		textcPhone.setColumns(10);
		textcPhone.setBounds(112, 180, 253, 27);
		frame.getContentPane().add(textcPhone);
		
		lblSt = new JLabel("SĐT");
		lblSt.setHorizontalAlignment(SwingConstants.CENTER);
		lblSt.setFont(new Font("Tahoma", Font.BOLD, 15));
		lblSt.setBounds(50, 178, 66, 27);
		frame.getContentPane().add(lblSt);
		
		textcIDcard = new JTextField();
		textcIDcard.setColumns(10);
		textcIDcard.setBounds(112, 220, 253, 27);
		frame.getContentPane().add(textcIDcard);
		
		lblCccd = new JLabel("CCCD");
		lblCccd.setHorizontalAlignment(SwingConstants.CENTER);
		lblCccd.setFont(new Font("Tahoma", Font.BOLD, 15));
		lblCccd.setBounds(50, 218, 66, 27);
		frame.getContentPane().add(lblCccd);
		
		lblThngTinThanh = new JLabel("Thông Tin Thanh Toán");
		lblThngTinThanh.setHorizontalAlignment(SwingConstants.CENTER);
		lblThngTinThanh.setFont(new Font("Tahoma", Font.BOLD, 15));
		lblThngTinThanh.setBounds(40, 292, 181, 27);
		frame.getContentPane().add(lblThngTinThanh);
		
		lblTn_1 = new JLabel("Thành Tiền");
		lblTn_1.setHorizontalAlignment(SwingConstants.CENTER);
		lblTn_1.setFont(new Font("Tahoma", Font.BOLD, 15));
		lblTn_1.setBounds(50, 329, 98, 27);
		frame.getContentPane().add(lblTn_1);
		
		textamount = new JTextField();
		textamount.setColumns(10);
		textamount.setBounds(158, 331, 207, 27);
		frame.getContentPane().add(textamount);
		
		lblTn_2 = new JLabel("Khách Đưa");
		lblTn_2.setHorizontalAlignment(SwingConstants.CENTER);
		lblTn_2.setFont(new Font("Tahoma", Font.BOLD, 15));
		lblTn_2.setBounds(50, 366, 98, 27);
		frame.getContentPane().add(lblTn_2);
		
		textamount2 = new JTextField();
		textamount2.setColumns(10);
		textamount2.setBounds(158, 368, 207, 27);
		frame.getContentPane().add(textamount2);
		
		lblTn_3 = new JLabel("Thối Lại");
		lblTn_3.setHorizontalAlignment(SwingConstants.CENTER);
		lblTn_3.setFont(new Font("Tahoma", Font.BOLD, 15));
		lblTn_3.setBounds(40, 403, 98, 27);
		frame.getContentPane().add(lblTn_3);
		
		textamount3 = new JTextField();
		textamount3.setColumns(10);
		textamount3.setBounds(158, 405, 207, 27);
		frame.getContentPane().add(textamount3);
		
		JSeparator separator = new JSeparator();
		separator.setBounds(10, 271, 450, 2);
		frame.getContentPane().add(separator);
		
		JButton btntinh = new JButton("Tính");
		btntinh.setBounds(375, 371, 64, 21);
		frame.getContentPane().add(btntinh);
		btntinh.addActionListener(new PaymentListener2(this, paymentDAO, mainview));
		
		JButton btnapply = new JButton("Xác Nhận");
		btnapply.setFont(new Font("Tahoma", Font.BOLD, 16));
		btnapply.setBounds(112, 449, 116, 32);
		frame.getContentPane().add(btnapply);
		btnapply.addActionListener(new PaymentListener2(this, paymentDAO, mainview));
		
		btncancel = new JButton("Hủy");
		btncancel.setFont(new Font("Tahoma", Font.BOLD, 16));
		btncancel.setBounds(238, 449, 116, 32);
		frame.getContentPane().add(btncancel);
		btncancel.addActionListener(new PaymentListener2(this, paymentDAO, mainview));
		
		btnQrCode = new JButton("QR");
		btnQrCode.setBounds(375, 334, 64, 21);
		frame.getContentPane().add(btnQrCode);
		btnQrCode.addActionListener(new PaymentListener2(this, paymentDAO, mainview));
		
		
	}
	

	public JTextField getTextcName() {
		return textcName;
	}

	public void setTextcName(JTextField textcName) {
		this.textcName = textcName;
	}

	public JTextField getTextcAge() {
		return textcAge;
	}

	public void setTextcAge(JTextField textcAge) {
		this.textcAge = textcAge;
	}

	public JTextField getTextcPhone() {
		return textcPhone;
	}

	public void setTextcPhone(JTextField textcPhone) {
		this.textcPhone = textcPhone;
	}

	public JTextField getTextcIDcard() {
		return textcIDcard;
	}

	public void setTextcIDcard(JTextField textcIDcard) {
		this.textcIDcard = textcIDcard;
	}

	public JTextField getTextamount() {
		return textamount;
	}

	public void setTextamount(JTextField textamount) {
		this.textamount = textamount;
	}

	public JTextField getTextamount2() {
		return textamount2;
	}

	public void setTextamount2(JTextField textamount2) {
		this.textamount2 = textamount2;
	}

	public JTextField getTextamount3() {
		return textamount3;
	}

	public void setTextamount3(JTextField textamount3) {
		this.textamount3 = textamount3;
	}

	public JFrame getFrame() {
		return frame;
	}

	public void setFrame(JFrame frame) {
		this.frame = frame;
	}

	public void displayInforFromPayment1()
	{
		DefaultTableModel table_2 = (DefaultTableModel) Payment_1.table_1.getModel();
		 int selectedRow = Payment_1.table_1.getSelectedRow(); 
		 String cName = table_2.getValueAt(selectedRow, 1).toString();
		 String cPhone = table_2.getValueAt(selectedRow, 2).toString();
		 String cIDcard = table_2.getValueAt(selectedRow, 3).toString();
		 String pID = table_2.getValueAt(selectedRow, 0).toString();
		 BigDecimal amount = paymentDAO.getamount(pID);
		 String cAge = String.valueOf (paymentDAO.getage(pID));
		 String amountString = amount.toString();

		 
		 this.textcName.setText(cName);
		 this.textcAge.setText(cAge);
		 this.textcPhone.setText(cPhone);
		 this.textcIDcard.setText(cIDcard);
		 this.textamount.setText(amountString);
		 
	}
	public String getPID () {
		DefaultTableModel table_2 = (DefaultTableModel) Payment_1.table_1.getModel();
		 int selectedRow = Payment_1.table_1.getSelectedRow(); 
		return  table_2.getValueAt(selectedRow, 0).toString();
	}
	
	public void showQR() {
	    JFrame frame = new JFrame();
	    frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
	    ImageIcon imageIcon = new ImageIcon("C:\\Users\\ADMIN\\eclipse-workspace\\Hotelproject\\src\\images\\QRcode.jpg");
	    JLabel label = new JLabel(imageIcon);
	    frame.add(label);
	    frame.pack();
	    frame.setLocationRelativeTo(null);
	    frame.setVisible(true);
	}

	public void calculateChange() {
		double kq;
		double amount = Double.parseDouble(this.textamount.getText());
		double tienkhachdua = Double.parseDouble(this.textamount2.getText());
		kq =  tienkhachdua - amount;
		this.textamount3.setText(Double.toString(kq));

	}
}
