package gerenciadorarquivos;

import java.awt.Button;
import java.awt.Label;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.io.FileNotFoundException;

import javax.swing.JButton;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class ChooseFileFrame extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private Button cancelFileEnter;

	public ChooseFileFrame() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 563, 438);
		contentPane = new JPanel();
		
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JButton btnConfirmEnterFile = new JButton("Confirmar");
		btnConfirmEnterFile.setEnabled(false);
		btnConfirmEnterFile.setBounds(10, 342, 139, 49);
		contentPane.add(btnConfirmEnterFile);
		
		JButton btnEnterFile = new JButton("Escolha um Arquivo");
		Label lblArquivo = new Label();
		JFileChooser fileChooser = new JFileChooser();
		btnEnterFile.addActionListener(new ActionListener() {
				public void actionPerformed(ActionEvent e) {
				
				
				int resultado = fileChooser.showOpenDialog(null);

				
				lblArquivo.setBounds(163, 217, 205, 22);
				contentPane.add(lblArquivo);
				
				
				if (resultado == JFileChooser.APPROVE_OPTION) {
				    File arquivo = fileChooser.getSelectedFile();
				    ErrorFrame errorFileIncompatible = new ErrorFrame("Arquivo Inválido");
				    
				    try {
						if(fileVerificator(arquivo, errorFileIncompatible) != TypeFile.NOT_AVALIBLE) {
							btnConfirmEnterFile.setEnabled(true);
							lblArquivo.setText(arquivo.getName());
 
						}else {
							errorFileIncompatible.setVisible(true);
							lblArquivo.setText("Tipo de Arquivo inválido");
						}
					} catch (FileNotFoundException e1) {
						// TODO Auto-generated catch block
						e1.printStackTrace();
					}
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
		cancelFileEnter.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				dispose();
			}
		});
		cancelFileEnter.setBounds(400, 342, 139, 49);
		contentPane.add(cancelFileEnter);
	}
	
	
	
	public static TypeFile fileVerificator(File archive, ErrorFrame errorFrame) throws FileNotFoundException{
		try {
			
			if(archive.isFile()) {
				
				if(archive.getName().toLowerCase().endsWith(".pdf") || archive.getName().toLowerCase().endsWith(".epub")) {
					return TypeFile.BOOK;
				}
				
				if(archive.getName().toLowerCase().endsWith(".mp4") || archive.getName().toLowerCase().endsWith(".mkv")) {
					return TypeFile.MOVIE;
				}
				
				if(archive.getName().toLowerCase().endsWith(".mp3")) {
					return TypeFile.SONG;
				}
				
				errorFrame.setMenssage("Tipo de Arquivo Inválido");
				return TypeFile.NOT_AVALIBLE;
			}
			errorFrame.setMenssage("Selecione um arquivo");
			return TypeFile.NOT_AVALIBLE;
		}catch (Exception e) {
			errorFrame.setMenssage("Erro: "+e.getLocalizedMessage());
			return TypeFile.NOT_AVALIBLE;
		}
	}
}
