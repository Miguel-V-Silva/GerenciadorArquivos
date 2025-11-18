package gerenciadorarquivos;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.List;

import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.border.EmptyBorder;

public class GerenciatorFileMain extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private List<Archive> listArchive = new ArrayList<Archive>();

	public GerenciatorFileMain() throws IOException {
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
		
		JPanel listPainel = new JPanel();
		JScrollPane scroll = new JScrollPane(listPainel);
		scroll.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
		contentPane.add(scroll, BorderLayout.CENTER);
		listPainel.setLayout(new BoxLayout(listPainel, BoxLayout.Y_AXIS));
		refreshList(listPainel);
		btnAdiction.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				ChooseFileFrame c1 = new ChooseFileFrame(GerenciatorFileMain.this);
				try {
					addArchiveList(c1.getChooseFile(), listPainel);
				} catch (IOException e1) {
					// TODO Auto-generated catch block
					e1.printStackTrace();
				}
			}
		});
		
	}
	
	public void addArchiveList(Archive archive, JPanel panel){
		this.listArchive.add(archive);
		
		JButton btnNewButton = new JButton(archive.getTitle());
	    btnNewButton.setBackground(Color.WHITE);
	    btnNewButton.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40)); 
	    btnNewButton.setPreferredSize(new Dimension(800, 40)); 
	    btnNewButton.setAlignmentX(Component.CENTER_ALIGNMENT);
	    btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				try {
					EditFrame editFrame = new EditFrame(archive, listArchive, GerenciatorFileMain.this);
					refreshList(panel);
				} catch (FileNotFoundException e1) {
					e1.printStackTrace();
				} catch (IOException e1) {
					e1.printStackTrace();
				}
			}
		});
	    panel.add(btnNewButton);
	    panel.revalidate();
	    panel.repaint();
	}

	public void refreshList(JPanel panel) throws IOException {
		panel.removeAll();
		listArchive.clear();
		File folder = new File("C:\\Users\\Miguel\\AppData\\Local\\GerenciadorArquivos");
		
		File[] files = folder.listFiles((directory, nameArchive) -> nameArchive.endsWith(".tpoo"));
		if(files == null) {
			return;
		}	
		for(File arc : files) {
			String line = Files.readString(arc.toPath());
			
			String[] atributes = line.split(";");
			
			switch (atributes[0]) {
			case "BOOK":
					File file = new File(atributes[1]);
					File axFile = new File(arc.getPath());
					Book book = new Book(
							file,
							(int) file.length(),
							atributes[3],
							Integer.parseInt(atributes[4]),
							atributes[5],
							atributes[6]
							);
					book.setAuxiliarFile(axFile);
					listArchive.add(book);
					addArchiveList(book, panel);
				break;
			
			}
		}
		panel.revalidate();
	    panel.repaint();
	}
}
