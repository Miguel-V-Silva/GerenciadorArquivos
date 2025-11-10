package gerenciadorarquivos;

import java.awt.BorderLayout;
import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import java.awt.Label;
import java.awt.Canvas;
import java.awt.Button;
import java.io.File;
import java.util.stream.IntStream;

import javax.swing.JButton;
import javax.swing.JFileChooser;

import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.JLabel;
import javax.swing.JInternalFrame;
import javax.swing.JDesktopPane;

public class GerenciadorArquivo extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private Button cancelFileEnter;
	private final JInternalFrame internalFrame = new JInternalFrame("New JInternalFrame");
	/**
	 * @wbp.nonvisual location=58,209
	 */

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					GerenciadorArquivo frame = new GerenciadorArquivo();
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
	public GerenciadorArquivo() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 563, 438);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JButton btnEnterFile = new JButton("Escolha um Arquivo");
		btnEnterFile.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				JFileChooser fileChooser = new JFileChooser();
				int resultado = fileChooser.showOpenDialog(null);

				Label lblArquivo = new Label("New label");
				lblArquivo.setBounds(163, 217, 205, 22);
				contentPane.add(lblArquivo);
				
				if (resultado == JFileChooser.APPROVE_OPTION) {
				    File arquivo = fileChooser.getSelectedFile();
				    lblArquivo.setText("Arquivo: " + arquivo.getName());
				    System.out.println("Caminho: " + arquivo.getAbsolutePath());
				    boolean numCharacter = arquivo.getName().endsWith(".pdf");
				    System.out.println(numCharacter);
				} else {
				    lblArquivo.setText("Nenhum arquivo selecionado");
				}
			}
		});
		btnEnterFile.setBounds(163, 135, 205, 29);
		contentPane.add(btnEnterFile);
		
		JLabel lblWelcomeProgram = new JLabel("Bem Vindo ao seu Gerenciador de Arquivos");
		lblWelcomeProgram.setBounds(163, 62, 205, 14);
		contentPane.add(lblWelcomeProgram);
		
		cancelFileEnter = new Button("Cancelar");
		cancelFileEnter.setBounds(398, 340, 139, 49);
		contentPane.add(cancelFileEnter);
		
		Button confirmFIleEnter = new Button("Confirmar");
		confirmFIleEnter.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
			}
		});
		confirmFIleEnter.setBounds(10, 340, 139, 49);
		contentPane.add(confirmFIleEnter);
		
		
		
		
		
		
		
		
	}
	
	
	
	public static boolean fileVerificator(File archive) {
		try {
			
			if(archive.isFile()) {
				
				if(archive.getName().toLowerCase().endsWith(".pdf") || archive.getName().toLowerCase().endsWith(".epub")) {
					return true;
				}
				
				if(archive.getName().toLowerCase().endsWith(".mp4") || archive.getName().toLowerCase().endsWith(".mkv")) {
					return true;
				}
				
				if(archive.getName().toLowerCase().endsWith(".mp3")) {
					return true;
				}
			}
			System.out.println("Tipo de aruivo invalido");
			return false;
		}catch (Exception e) {
			System.out.println("Arquivo Nulo");
			return false;
		}
	}
	
	
	
}
