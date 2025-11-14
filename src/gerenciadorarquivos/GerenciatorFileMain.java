package gerenciadorarquivos;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

public class GerenciatorFileMain extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private List<Archive> listArchive = new ArrayList<Archive>();

	public GerenciatorFileMain() {
			
		setVisible(true);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 904, 636);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(new BorderLayout(0, 0));
		
		
		JPanel topPainel = new JPanel();
		contentPane.add(topPainel, BorderLayout.NORTH);
		topPainel.setLayout(new FlowLayout(FlowLayout.CENTER, 5, 5));
		
		JButton btnAdiction = new JButton("+ Adicionar");
		
		topPainel.add(btnAdiction);
		
		JButton btnEdit = new JButton("Editar");
		btnEdit.setEnabled(false);
		topPainel.add(btnEdit); 
		
		JPanel listPainel = new JPanel();
		contentPane.add(listPainel, BorderLayout.CENTER);
		listPainel.setLayout(new BoxLayout(listPainel, BoxLayout.Y_AXIS));
		
		btnAdiction.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				ChooseFileFrame c1 = new ChooseFileFrame(GerenciatorFileMain.this);
				addArchiveList(c1.getChooseFile(), listPainel);
			}
		});
	}
	
	public void addArchiveList(Archive archive, JPanel panel) {
		this.listArchive.add(archive);
		try {
			archive.saveTpoo();
		} catch (IOException e) {
			System.out.println("Erro ao salvar aquivo tpoo: "+e.getMessage());
		}
		
		JButton btnNewButton = new JButton(archive.getTitle());
	    btnNewButton.setBackground(Color.WHITE);
	    btnNewButton.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40)); 
	    btnNewButton.setPreferredSize(new Dimension(800, 40)); 
	    btnNewButton.setAlignmentX(Component.CENTER_ALIGNMENT);
	    panel.add(btnNewButton);

	    panel.revalidate();
	    panel.repaint();
	}
}
