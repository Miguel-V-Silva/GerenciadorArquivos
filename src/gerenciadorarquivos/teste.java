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
import javax.swing.JList;
import javax.swing.JSpinner;
import javax.swing.JScrollPane;
import java.awt.GridBagLayout;
import java.awt.GridBagConstraints;
import java.awt.Insets;
import javax.swing.JTextArea;
import javax.swing.JLabel;
import javax.swing.JScrollBar;
import java.awt.List;
import javax.swing.AbstractListModel;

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
		setBounds(100, 100, 939, 570);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(new BoxLayout(contentPane, BoxLayout.X_AXIS));
		
		JScrollBar scrollBar = new JScrollBar();
		contentPane.add(scrollBar);
		
		JList list = new JList();
		list.setModel(new AbstractListModel() {
			String[] values = new String[] {"Pedro", "Jose"};
			public int getSize() {
				return values.length;
			}
			public Object getElementAt(int index) {
				return values[index];
			}
		});
		contentPane.add(list);
		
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
