package gerenciadorarquivos;

import java.awt.EventQueue;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;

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
		setBounds(100, 100, 722, 540);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(new BoxLayout(contentPane, BoxLayout.X_AXIS));
		
		for (int i = 0; i < 3; i++) {
		    final int index = i;

		    JButton btnNewButton = new JButton("" + index);
		    btnNewButton.addActionListener(new ActionListener() {
		        public void actionPerformed(ActionEvent e) {
		            System.out.println(index);
		            
		        }
		    });

		    contentPane.add(btnNewButton);
		}
		
	}
	
	public void tstButton(JTextField t1, JTextField t2, JButton b1) {
		if(!t1.getText().trim().isBlank() && !t2.getText().trim().isBlank()) {
			b1.setVisible(true);
		}else {
			b1.setVisible(false);
		}
	}

}
