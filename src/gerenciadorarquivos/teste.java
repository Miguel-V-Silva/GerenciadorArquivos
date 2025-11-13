package gerenciadorarquivos;

import java.awt.EventQueue;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

public class teste extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField textTest;
	private JButton btnSend;
	private JTextField textTest2;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					teste frame = new teste();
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
	public teste() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 300);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lblTest = new JLabel("TestLabel");
		lblTest.setBounds(76, 74, 46, 14);
		contentPane.add(lblTest);
		
		textTest = new JTextField();
		textTest.addKeyListener(new KeyAdapter() {
			
			@Override
			public void keyReleased(KeyEvent e) {
				tstButton(textTest, textTest2, btnSend);
			}
		});
		textTest.setBounds(76, 91, 86, 20);
		contentPane.add(textTest);
		textTest.setColumns(10);
		
		textTest2 = new JTextField();
		textTest2.addKeyListener(new KeyAdapter() {
			
			@Override
			public void keyReleased(KeyEvent e) {
				tstButton(textTest, textTest2, btnSend);
			}
		});
		textTest2.setBounds(76, 126, 86, 20);
		contentPane.add(textTest2);
		textTest2.setColumns(10);
		
		btnSend = new JButton("Send");
		btnSend.setVisible(false);
		btnSend.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				System.out.println("Digitado: "+ textTest.getText());
			}
		});
		btnSend.setBounds(84, 157, 89, 23);
		contentPane.add(btnSend);
		
		System.out.println("Text 1: "+textTest.getText());
		System.out.println("Text 2: "+textTest2.getText());
		System.out.println(textTest.getText().isBlank());
		
		
	}
	
	public void tstButton(JTextField t1, JTextField t2, JButton b1) {
		if(!t1.getText().trim().isBlank() && !t2.getText().trim().isBlank()) {
			b1.setVisible(true);
		}else {
			b1.setVisible(false);
		}
	}

}
