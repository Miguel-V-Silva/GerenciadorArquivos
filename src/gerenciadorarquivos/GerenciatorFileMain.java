package gerenciadorarquivos;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import java.awt.BorderLayout;

public class GerenciatorFileMain extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private List<Archive> listArchive = new ArrayList<Archive>();

	public GerenciatorFileMain() {
		setVisible(true);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 300);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		
		JButton btnNewButton = new JButton("+ Adicionar");
		btnNewButton.setBounds(10, 11, 138, 23);
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				ChooseFileFrame frame = new ChooseFileFrame();
				if (frame.getChooseFile() != null) {
					listArchive.add(frame.getChooseFile());
				}
				
				
			}
		});
		contentPane.setLayout(null);
		contentPane.add(btnNewButton);
		
		JButton btnList = new JButton("Listar");
		btnList.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
			
				for (Archive archive : listArchive) {
					System.out.println(archive.getTitle());
				}
				
			}
		});
		btnList.setBounds(286, 11, 138, 23);
		contentPane.add(btnList);
	}
}
