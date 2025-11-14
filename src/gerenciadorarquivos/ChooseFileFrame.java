package gerenciadorarquivos;

import java.awt.Button;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

public class ChooseFileFrame extends JDialog {
	//public ChooseFileFrame() {
	//}

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private Button cancelFileEnter;
	private JTextField textTitle;
	private JTextField textCategory;
	private JTextField textDuration;
	private JTextField textCreator;
	private Archive sendArchive;
	private File arquivo;
	private ErrorFrame errorFileIncompatible = new ErrorFrame("Arquivo Inválido");

	public ChooseFileFrame(JFrame parent) {	
		super(parent, true);

		
		setDefaultCloseOperation(JDialog.DO_NOTHING_ON_CLOSE);
		setBounds(100, 100, 574, 444);
		contentPane = new JPanel();
		
		JPanel panel = new JPanel();
		panel.setBounds(76, 97, 409, 234);
		contentPane.add(panel);
		panel.setLayout(null);
		panel.setVisible(false);
		
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JButton btnConfirmEnterFile = new JButton("Confirmar");
		btnConfirmEnterFile.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				try {
					if(fileVerificator(arquivo, errorFileIncompatible) == TypeFile.BOOK) {
						sendArchive = new Book(
								arquivo,
								(int) arquivo.length(),
								textTitle.getText(),
								Integer.parseInt(textDuration.getText()),
								textCategory.getText(),
								textCreator.getText()
								);
						dispose();
						
					}
				} catch (NumberFormatException e1) {
					// TODO Auto-generated catch block
					e1.printStackTrace();
				} catch (FileNotFoundException e1) {
					// TODO Auto-generated catch block
					e1.printStackTrace();
				}
			}
		});
		
		
		
		btnConfirmEnterFile.setEnabled(false);
		btnConfirmEnterFile.setBounds(10, 342, 139, 49);
		contentPane.add(btnConfirmEnterFile);
		
		
		
		textTitle = new JTextField();
		textTitle.addKeyListener(new KeyAdapter() {
			@Override
			public void keyReleased(KeyEvent e) {
				btnConfirmEnterFile.setEnabled(activeButtonConfirm(textTitle, textDuration, textCategory, textCreator));
			}
		});
		textTitle.setBounds(10, 26, 389, 20);
		panel.add(textTitle);
		textTitle.setColumns(10);
		
		JLabel lblCategory = new JLabel("Categoria");
		lblCategory.setBounds(10, 57, 389, 14);
		panel.add(lblCategory);
		
		textCategory = new JTextField();
		textCategory.addKeyListener(new KeyAdapter() {
			@Override
			public void keyReleased(KeyEvent e) {
				btnConfirmEnterFile.setEnabled(activeButtonConfirm(textTitle, textDuration, textCategory, textCreator));
			}
		});
		textCategory.setBounds(10, 74, 389, 20);
		panel.add(textCategory);
		textCategory.setColumns(10);
		
		JLabel lblDuration = new JLabel("Duração");
		lblDuration.setBounds(10, 105, 389, 14);
		panel.add(lblDuration);
		
		textDuration = new JTextField();
		textDuration.addKeyListener(new KeyAdapter() {
			@Override
			public void keyReleased(KeyEvent e) {
				btnConfirmEnterFile.setEnabled(activeButtonConfirm(textTitle, textDuration, textCategory, textCreator));
			}
		});
		textDuration.setBounds(10, 122, 389, 20);
		panel.add(textDuration);
		textDuration.setColumns(10);
		
		JLabel lblCreator = new JLabel("Criador");
		lblCreator.setBounds(10, 153, 389, 14);
		panel.add(lblCreator);
		
		textCreator = new JTextField();
		textCreator.addKeyListener(new KeyAdapter() {
			@Override
			public void keyReleased(KeyEvent e) {
				btnConfirmEnterFile.setEnabled(activeButtonConfirm(textTitle, textDuration, textCategory, textCreator));
			}
		});
		textCreator.setBounds(10, 170, 389, 20);
		panel.add(textCreator);
		textCreator.setColumns(10);
		
		JButton btnEnterFile = new JButton("Escolha um Arquivo");
		JLabel lblArquivo = new JLabel();
		JFileChooser fileChooser = new JFileChooser();
		
		btnEnterFile.addActionListener(new ActionListener() {
				public void actionPerformed(ActionEvent e) {
				int resultado = fileChooser.showOpenDialog(null);
				
				lblArquivo.setBounds(163, 76, 205, 14);
				contentPane.add(lblArquivo);
				
				
				if (resultado == JFileChooser.APPROVE_OPTION) {
				    arquivo = fileChooser.getSelectedFile();
				    
				    try {
						if(fileVerificator(arquivo, errorFileIncompatible) != TypeFile.NOT_AVALIBLE) {
							lblArquivo.setText(arquivo.getName());
							panel.setVisible(true);
							
							if(fileVerificator(arquivo, errorFileIncompatible) == TypeFile.BOOK) {
								lblCreator.setText("Autor");
							}
							
							if(fileVerificator(arquivo, errorFileIncompatible) == TypeFile.MOVIE) {
								lblCreator.setText("Idioma");
							}
							
							if(fileVerificator(arquivo, errorFileIncompatible) == TypeFile.BOOK) {
								lblCreator.setText("Artista");
							}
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
		btnEnterFile.setBounds(173, 36, 205, 29);
		contentPane.add(btnEnterFile);
		
		JButton btnGetMetadata = new JButton("Baixar Metadados");
		btnGetMetadata.setBounds(115, 200, 159, 23);
		panel.add(btnGetMetadata);
		
		JLabel lblTitle = new JLabel("Titulo");
		lblTitle.setBounds(10, 11, 46, 14);
		panel.add(lblTitle);
		btnGetMetadata.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				try {
					if(fileVerificator(arquivo, errorFileIncompatible) == TypeFile.BOOK)  {
						Book book = new Book();
						textTitle.setText(book.getMetaInfo(arquivo)[0]);
						textDuration.setText(book.getMetaInfo(arquivo)[1]);
						textCategory.setText(book.getMetaInfo(arquivo)[2]);
						textCreator.setText(book.getMetaInfo(arquivo)[3]);
						btnConfirmEnterFile.setEnabled(activeButtonConfirm(textTitle, textDuration, textCategory, textCreator));
						
					}
				} catch (IOException e1) {
					// TODO Auto-generated catch block
					e1.printStackTrace();
				}
			}
		});
		
		JLabel lblWelcomeProgram = new JLabel("Bem Vindo ao seu Gerenciador de Arquivos");
		lblWelcomeProgram.setBounds(173, 11, 205, 14);
		contentPane.add(lblWelcomeProgram);
		
		cancelFileEnter = new Button("Cancelar");
		cancelFileEnter.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				dispose();
			}
		});
		cancelFileEnter.setBounds(400, 342, 139, 49);
		contentPane.add(cancelFileEnter);
		
		setVisible(true);
		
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

	public static boolean activeButtonConfirm(JTextField t1, JTextField t2, JTextField t3, JTextField t4) {
		if(!t1.getText().trim().isBlank() && !t2.getText().trim().isBlank() && !t3.getText().isBlank() && !t4.getText().isBlank()) {
			return true;
		}else {
			return false;
		}
	}

	public Archive getChooseFile() {
		return sendArchive;
	}
}
