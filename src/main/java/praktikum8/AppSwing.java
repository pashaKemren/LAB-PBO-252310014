package praktikum8;

import javax.swing.JFrame;
import javax.swing.WindowConstants;
import javax.swing.JLabel;
import javax.swing.JButton;
import java.awt.FlowLayout;

public class AppSwing extends JFrame{
	AppSwing() {
		setSize(300, 300);
		setTitle("MAVEN NIH BOSS");
		
		// tambah label
//		JLabel label = new JLabel("WOI");
//		frame.add(label);

		
//		pack();
		setLocationRelativeTo(null);
		
		generatedUI(this);
		
		setVisible(true);
		setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
	};
	
	public static void main(String[] args) {
		new AppSwing();
	}
	
	private void generatedUI(JFrame frame) {
		JButton button1 = new JButton("Button 1");
		JButton button2 = new JButton("Button 2");
		JButton button3 = new JButton("Button 3");
		JButton button4 = new JButton("Button 4");
		
		frame.setLayout(new FlowLayout(FlowLayout.LEFT));
		
		frame.add(button1); frame.add(button2);
		frame.add(button3); frame.add(button4);
	}
}
