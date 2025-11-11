package gerenciadorarquivos;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JButton;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class GerenciatorFileMain extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;

	public GerenciatorFileMain() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 300);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JButton btnNewButton = new JButton("+ Adicionar");
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				ChooseFileFrame frame = new ChooseFileFrame();
				frame.setVisible(true);
			}
		});
		btnNewButton.setBounds(10, 11, 138, 23);
		contentPane.add(btnNewButton);
	}
}
