package praktikum8;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.swing.JPasswordField;
import java.awt.Color;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class AppWindow extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField textField;
	private JTextField UsernameField;
	private JPasswordField passwordField;
	private JTextField fieldMMS;
	private JPasswordField passwordField_1;
	private String username="pasha";
	private String password="giri";

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					AppWindow frame = new AppWindow();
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
	public AppWindow() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 300);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(255, 255, 128));
		contentPane.setForeground(new Color(255, 255, 0));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel NAMA = new JLabel("NAMA");
		NAMA.setBounds(10, 76, 46, 14);
		contentPane.add(NAMA);
		
		JLabel ID = new JLabel("ID");
		ID.setBounds(10, 51, 83, 14);
		contentPane.add(ID);
		
		textField = new JTextField();
		textField.setBounds(102, 48, 78, 20);
		contentPane.add(textField);
		textField.setColumns(10);
		
		UsernameField = new JTextField();
		UsernameField.setBounds(102, 74, 78, 17);
		contentPane.add(UsernameField);
		UsernameField.setColumns(10);
		
		passwordField = new JPasswordField();
		passwordField.setBounds(102, 98, 78, 20);
		contentPane.add(passwordField);
		
		JLabel lblNewLabel_1 = new JLabel("Password");
		lblNewLabel_1.setBounds(10, 101, 46, 14);
		contentPane.add(lblNewLabel_1);
		
		JLabel RepeatPassword = new JLabel("RepeatPassword");
		RepeatPassword.setBounds(10, 135, 90, 14);
		contentPane.add(RepeatPassword);
		
		fieldMMS = new JTextField();
		fieldMMS.setBounds(102, 160, 78, 20);
		contentPane.add(fieldMMS);
		fieldMMS.setColumns(10);
		
		JLabel Edit = new JLabel("Edit");
		Edit.setBounds(10, 160, 46, 14);
		contentPane.add(Edit);
		
		passwordField_1 = new JPasswordField();
		passwordField_1.setBounds(102, 132, 78, 20);
		contentPane.add(passwordField_1);
		
		JButton StartButton = new JButton("Start");
		StartButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				handleLogin();
			}
		});
		StartButton.setBounds(279, 97, 89, 23);
		contentPane.add(StartButton);

	}
	
		private void handleLogin() {
			String inputUsername = UsernameField.getText();
		    String inputPassword = new String(passwordField.getPassword());
		    
		    if (username.equals(inputUsername) && password.equals(inputPassword)) {
		    	JOptionPane.showMessageDialog(this, "Login Berhasil");
		    	return;
		    } 
		    
		    	JOptionPane.showMessageDialog(this, "GAGAL GOBLOK!!!");
		    	
		    
		}
}
