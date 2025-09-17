package view;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JLabel;
import java.awt.Font;
import javax.swing.SwingConstants;

import com.toedter.calendar.JDateChooser;

import javax.swing.JTextField;
import javax.swing.JSeparator;


import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JComboBox;


import controller.BookingListener;
import model.Room;

import javax.swing.JRadioButton;

public class BookingView{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private JFrame frame;
	private JTextField textname;
	private JTextField textage;
	private JTextField textphone;
	private JTextField textCCCD;
	private JTextField textroomtype;
	private JTextField textfloor;
	private JTextField textroom;

	private JRadioButton rdbMale;

	private JRadioButton rdbFemale;

	private JDateChooser dateCheckin;

	private JDateChooser dateCheckout;
	
	private MainView mainView;
	private Room room;
	
	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					BookingView window = new BookingView();
					window.frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}
	/**
	 * Create the application.
	 */
	public BookingView(Room room, MainView mainView) {
		this.room = room;
		this.mainView =  mainView;
	    initialize();
	    
	    // Tự động điền thông tin phòng
	    textroom.setText(room.getrID());
	    textroomtype.setText(room.getRoomType());
	    textfloor.setText(String.valueOf(room.getFloor()));
	   
	}
	public BookingView() {
		initialize();
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		frame = new JFrame();
		frame.setBounds(100, 100, 459, 661);
		frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		frame.getContentPane().setLayout(null);
		
		JLabel lblchu = new JLabel("Dịch Vụ Đặt Phòng");
		lblchu.setFont(new Font("Tahoma", Font.BOLD, 25));
		lblchu.setBounds(96, 22, 239, 32);
		frame.getContentPane().add(lblchu);
		
		JLabel lblThngTinKhch = new JLabel("Thông Tin Khách Hàng");
		lblThngTinKhch.setHorizontalAlignment(SwingConstants.CENTER);
		lblThngTinKhch.setFont(new Font("Tahoma", Font.BOLD, 15));
		lblThngTinKhch.setBounds(24, 64, 181, 27);
		frame.getContentPane().add(lblThngTinKhch);
		
		JLabel lblTn = new JLabel("Tên");
		lblTn.setHorizontalAlignment(SwingConstants.CENTER);
		lblTn.setFont(new Font("Tahoma", Font.BOLD, 14));
		lblTn.setBounds(56, 105, 66, 27);
		frame.getContentPane().add(lblTn);
		
		textname = new JTextField();
		textname.setColumns(10);
		textname.setBounds(118, 107, 253, 27);
		frame.getContentPane().add(textname);
		
		textage = new JTextField();
		textage.setColumns(10);
		textage.setBounds(118, 146, 253, 27);
		frame.getContentPane().add(textage);
		
		JLabel lblTui = new JLabel("Tuổi");
		lblTui.setHorizontalAlignment(SwingConstants.CENTER);
		lblTui.setFont(new Font("Tahoma", Font.BOLD, 14));
		lblTui.setBounds(56, 144, 66, 27);
		frame.getContentPane().add(lblTui);
		
		JLabel lblPhone = new JLabel("SĐT");
		lblPhone.setHorizontalAlignment(SwingConstants.CENTER);
		lblPhone.setFont(new Font("Tahoma", Font.BOLD, 14));
		lblPhone.setBounds(56, 209, 66, 27);
		frame.getContentPane().add(lblPhone);
		
		textphone = new JTextField();
		textphone.setColumns(10);
		textphone.setBounds(118, 211, 253, 27);
		frame.getContentPane().add(textphone);
		
		textCCCD = new JTextField();
		textCCCD.setColumns(10);
		textCCCD.setBounds(118, 251, 253, 27);
		frame.getContentPane().add(textCCCD);
		
		JLabel lblCccd = new JLabel("CCCD");
		lblCccd.setHorizontalAlignment(SwingConstants.CENTER);
		lblCccd.setFont(new Font("Tahoma", Font.BOLD, 14));
		lblCccd.setBounds(56, 249, 66, 27);
		frame.getContentPane().add(lblCccd);
		
		JSeparator separator = new JSeparator();
		separator.setBounds(10, 303, 451, 2);
		frame.getContentPane().add(separator);
		
		textroomtype = new JTextField();
		textroomtype.setColumns(10);
		textroomtype.setBounds(118, 449, 253, 27);
		frame.getContentPane().add(textroomtype);
		
		JLabel lblSt_1 = new JLabel("Loại");
		lblSt_1.setHorizontalAlignment(SwingConstants.CENTER);
		lblSt_1.setFont(new Font("Tahoma", Font.BOLD, 14));
		lblSt_1.setBounds(56, 447, 66, 27);
		frame.getContentPane().add(lblSt_1);
		
		JLabel lblTng = new JLabel("Tầng");
		lblTng.setHorizontalAlignment(SwingConstants.CENTER);
		lblTng.setFont(new Font("Tahoma", Font.BOLD, 14));
		lblTng.setBounds(56, 409, 66, 27);
		frame.getContentPane().add(lblTng);
		
		textfloor = new JTextField();
		textfloor.setColumns(10);
		textfloor.setBounds(118, 411, 253, 27);
		frame.getContentPane().add(textfloor);
		
		textroom = new JTextField();
		textroom.setColumns(10);
		textroom.setBounds(118, 372, 253, 27);
		frame.getContentPane().add(textroom);
		
		JLabel lblPhng = new JLabel("Phòng");
		lblPhng.setHorizontalAlignment(SwingConstants.CENTER);
		lblPhng.setFont(new Font("Tahoma", Font.BOLD, 14));
		lblPhng.setBounds(56, 370, 66, 27);
		frame.getContentPane().add(lblPhng);
		
		JLabel lblThngTinPhng = new JLabel("Thông Tin Phòng Đặt");
		lblThngTinPhng.setHorizontalAlignment(SwingConstants.CENTER);
		lblThngTinPhng.setFont(new Font("Tahoma", Font.BOLD, 15));
		lblThngTinPhng.setBounds(36, 326, 181, 27);
		frame.getContentPane().add(lblThngTinPhng);
		
		JLabel lblCheckin = new JLabel("Ngày Đặt");
		lblCheckin.setHorizontalAlignment(SwingConstants.CENTER);
		lblCheckin.setFont(new Font("Tahoma", Font.BOLD, 14));
		lblCheckin.setBounds(36, 486, 86, 27);
		frame.getContentPane().add(lblCheckin);
		
		JLabel lblCheckout = new JLabel("Ngày Trả");
		lblCheckout.setHorizontalAlignment(SwingConstants.CENTER);
		lblCheckout.setFont(new Font("Tahoma", Font.BOLD, 14));
		lblCheckout.setBounds(36, 523, 86, 27);
		frame.getContentPane().add(lblCheckout);
		
		dateCheckin = new JDateChooser();
		dateCheckin.setBounds(118, 486, 253, 27);
		dateCheckin.setDate(new java.util.Date());
		frame.getContentPane().add(dateCheckin);
		
		dateCheckout = new JDateChooser();
		dateCheckout.setBounds(118, 523, 253, 27);
		frame.getContentPane().add(dateCheckout);
		
		
		
		JLabel lblGender = new JLabel("Giới tính");
		lblGender.setFont(new Font("Tahoma", Font.BOLD, 14));
		lblGender.setBounds(48, 183, 74, 19);
		frame.getContentPane().add(lblGender);
		
		rdbMale = new JRadioButton("Nam");
		rdbMale.setFont(new Font("Tahoma", Font.PLAIN, 14));
		rdbMale.setBounds(118, 179, 103, 21);
		frame.getContentPane().add(rdbMale);
		
		rdbFemale = new JRadioButton("Nữ");
		rdbFemale.setFont(new Font("Tahoma", Font.PLAIN, 14));
		rdbFemale.setBounds(223, 179, 103, 21);
		frame.getContentPane().add(rdbFemale);
		ButtonGroup grGender = new ButtonGroup();
		grGender.add(rdbFemale);
		grGender.add(rdbMale);
		
		JButton btncancel = new JButton("Hủy");
		btncancel.setFont(new Font("Tahoma", Font.BOLD, 16));
		btncancel.setBounds(244, 566, 116, 32);
		frame.getContentPane().add(btncancel);
		
		JButton btnapply = new JButton("Xác Nhận");
		btnapply.setFont(new Font("Tahoma", Font.BOLD, 16));
		btnapply.setBounds(118, 566, 116, 32);
		frame.getContentPane().add(btnapply);
		
		BookingListener bookingListener = new BookingListener(this, mainView);
		btnapply.addActionListener(bookingListener);
		btncancel.addActionListener(bookingListener);
		
	}
	
	public JFrame getFrame() {
		return frame;
	}
	public void setFrame(JFrame frame) {
		this.frame = frame;
	}
	
	public JTextField getTextname() {
		return textname;
	}
	public void setTextname(JTextField textname) {
		this.textname = textname;
	}
	public JTextField getTextage() {
		return textage;
	}
	public void setTextage(JTextField textage) {
		this.textage = textage;
	}
	public JTextField getTextphone() {
		return textphone;
	}
	public void setTextphone(JTextField textphone) {
		this.textphone = textphone;
	}
	public JTextField getTextCCCD() {
		return textCCCD;
	}
	public void setTextCCCD(JTextField textCCCD) {
		this.textCCCD = textCCCD;
	}
	public JTextField getTextroomtype() {
		return textroomtype;
	}
	public void setTextroomtype(JTextField textroomtype) {
		this.textroomtype = textroomtype;
	}

	public JTextField getTextfloor() {
		return textfloor;
	}
	public void setTextfloor(JTextField textfloor) {
		this.textfloor = textfloor;
	}
	public JTextField getTextroom() {
		return textroom;
	}
	public void setTextroom(JTextField textroom) {
		this.textroom = textroom;
	}
	public JRadioButton getRdbMale() {
		return rdbMale;
	}
	public void setRdbMale(JRadioButton rdbMale) {
		this.rdbMale = rdbMale;
	}
	public JRadioButton getRdbFemale() {
		return rdbFemale;
	}
	public void setRdbFemale(JRadioButton rdbFemale) {
		this.rdbFemale = rdbFemale;
	}
	public JDateChooser getDateCheckin() {
		return dateCheckin;
	}
	public void setDateCheckin(JDateChooser dateCheckin) {
		this.dateCheckin = dateCheckin;
	}
	public JDateChooser getDateCheckout() {
		return dateCheckout;
	}
	public void setDateCheckout(JDateChooser dateCheckout) {
		this.dateCheckout = dateCheckout;
	}
}
