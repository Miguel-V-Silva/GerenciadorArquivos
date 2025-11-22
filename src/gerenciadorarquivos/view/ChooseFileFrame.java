package gerenciadorarquivos.view;

import java.awt.Button;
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

import gerenciadorarquivos.model.Archive;
import gerenciadorarquivos.model.Book;
import gerenciadorarquivos.model.Movie;
import gerenciadorarquivos.model.Song;
import gerenciadorarquivos.model.TypeFile;

/**
 * Janela responsável por permitir ao usuário escolher um arquivo
 * e preencher as informações necessárias (título, categoria, duração
 * e criador), além de baixar metadados automaticamente quando aplicável.
 *
 * Usada para criar objetos Archive (Book, Movie ou Song),
 * dependendo do tipo de arquivo selecionado.
 */
public class ChooseFileFrame extends JDialog {

    // ============================================================
    //  Atributos
    // ============================================================

    private static final long serialVersionUID = 1L;
    private JPanel contentPane;
    private JPanel panel;
    private Button cancelFileEnter;
    private JButton btnConfirmEnterFile;
    private JButton btnEnterFile;
    private JButton btnGetMetadata;
    private JTextField textTitle;
    private JTextField textCategory;
    private JTextField textDuration;
    private JTextField textCreator;
    private JLabel lblArquivo;
    private JLabel lblCreator;
    private File arquivo;
    private Archive sendArchive;
    private ErrorFrame errorFileIncompatible = new ErrorFrame("Arquivo Inválido");


    // ============================================================
    //  Construtor
    // ============================================================

    /**
     * Cria a janela de seleção de arquivos.
     *
     * @param parent janela pai
     */
    public ChooseFileFrame(JFrame parent) {
        super(parent, true);

        configureWindow();
        initializePanelFields();
        initializeButtons();
        initializeMetadataButton();
        setVisible(true);
    }


    // ============================================================
    //  Configuração da Janela
    // ============================================================

    /**
     * Configura o layout inicial da janela e seus painels.
     */
    private void configureWindow() {
        setDefaultCloseOperation(JDialog.DO_NOTHING_ON_CLOSE);
        setBounds(100, 100, 574, 444);

        contentPane = new JPanel();
        contentPane.setLayout(null);
        setContentPane(contentPane);

        panel = new JPanel();
        panel.setBounds(76, 97, 409, 234);
        panel.setLayout(null);
        panel.setVisible(false);
        contentPane.add(panel);

        JLabel lblWelcomeProgram = new JLabel("Bem Vindo ao seu Gerenciador de Arquivos");
        lblWelcomeProgram.setBounds(173, 11, 205, 14);
        contentPane.add(lblWelcomeProgram);
    }

    /**
     * Cria os campos de entrada dentro do painel interno (título,
     * categoria, duração, criador).
     */
    private void initializePanelFields() {

        JLabel lblTitle = new JLabel("Titulo");
        lblTitle.setBounds(10, 11, 389, 14);
        panel.add(lblTitle);

        textTitle = new JTextField();
        textTitle.setBounds(10, 26, 389, 20);
        textTitle.addKeyListener(confirmEnableListener());
        panel.add(textTitle);

        JLabel lblCategory = new JLabel("Categoria");
        lblCategory.setBounds(10, 57, 389, 14);
        panel.add(lblCategory);

        textCategory = new JTextField();
        textCategory.setBounds(10, 74, 389, 20);
        textCategory.addKeyListener(confirmEnableListener());
        panel.add(textCategory);

        JLabel lblDuration = new JLabel("Duração");
        lblDuration.setBounds(10, 105, 389, 14);
        panel.add(lblDuration);

        textDuration = new JTextField();
        textDuration.setBounds(10, 122, 389, 20);
        textDuration.addKeyListener(confirmEnableListener());
        panel.add(textDuration);

        lblCreator = new JLabel("Criador");
        lblCreator.setBounds(10, 153, 389, 14);
        panel.add(lblCreator);

        textCreator = new JTextField();
        textCreator.setBounds(10, 170, 389, 20);
        textCreator.addKeyListener(confirmEnableListener());
        panel.add(textCreator);
    }


    // ============================================================
    //  Inicialização dos botões
    // ============================================================

    /**
     * Inicializa os botões principais (Confirmar, Cancelar, Selecionar Arquivo).
     */
    private void initializeButtons() {

        btnConfirmEnterFile = new JButton("Confirmar");
        btnConfirmEnterFile.setBounds(10, 342, 139, 49);
        btnConfirmEnterFile.setEnabled(false);
        btnConfirmEnterFile.addActionListener(confirmFileAction());
        contentPane.add(btnConfirmEnterFile);

        cancelFileEnter = new Button("Cancelar");
        cancelFileEnter.setBounds(400, 342, 139, 49);
        cancelFileEnter.addActionListener(e -> dispose());
        contentPane.add(cancelFileEnter);

        btnEnterFile = new JButton("Escolha um Arquivo");
        btnEnterFile.setBounds(173, 36, 205, 29);
        btnEnterFile.addActionListener(selectFileAction());
        contentPane.add(btnEnterFile);

        lblArquivo = new JLabel();
        lblArquivo.setBounds(163, 76, 205, 14);
        contentPane.add(lblArquivo);
    }

    private void initializeMetadataButton() {
        btnGetMetadata = new JButton("Baixar Metadados");
        btnGetMetadata.setBounds(115, 200, 159, 23);
        btnGetMetadata.addActionListener(metadataAction());
        panel.add(btnGetMetadata);
    }


    // ============================================================
    //  Ações(clicar, escrever, etc...
    // ============================================================

    /**
     * Ação que ativa ou desativa o botão confirmar conforme o usuário
     * digita nos campos.
     *
     */
    private KeyAdapter confirmEnableListener() {
        return new KeyAdapter() {
            @Override
            public void keyReleased(KeyEvent e) {
                btnConfirmEnterFile.setEnabled(
                    activeButtonConfirm(textTitle, textDuration, textCategory, textCreator)
                );
            }
        };
    }

    /**
     * Ação responsável por criar o objeto Archive com as informações
     * preenchidas pelo usuário. Ativada pelo botão de confirmar
     *
     */
    private ActionListener confirmFileAction() {
        return e -> {
            try {

                TypeFile type = fileVerificator(arquivo, errorFileIncompatible);

                if (type == TypeFile.BOOK) {
                    sendArchive = new Book(
                            arquivo, (int) arquivo.length(),
                            textTitle.getText(),
                            Integer.parseInt(textDuration.getText()),
                            textCategory.getText(),
                            textCreator.getText()
                    );
                }

                if (type == TypeFile.MOVIE) {
                    sendArchive = new Movie(
                            arquivo, (int) arquivo.length(),
                            textTitle.getText(),
                            Integer.parseInt(textDuration.getText()),
                            textCategory.getText(),
                            textCreator.getText()
                    );
                }

                if (type == TypeFile.SONG) {
                    sendArchive = new Song(
                            arquivo, (int) arquivo.length(),
                            textTitle.getText(),
                            Integer.parseInt(textDuration.getText()),
                            textCategory.getText(),
                            textCreator.getText()
                    );
                }

                dispose();

            } catch (Exception ex) {
                ex.printStackTrace();
            }
        };
    }

    /**
     * Listener responsável pela seleção de arquivos no JFileChooser.
     *
     */
    private ActionListener selectFileAction() {
        return e -> {
            JFileChooser fileChooser = new JFileChooser();
            int resultado = fileChooser.showOpenDialog(null);

            if (resultado != JFileChooser.APPROVE_OPTION) {
                lblArquivo.setText("Nenhum arquivo selecionado");
                return;
            }

            arquivo = fileChooser.getSelectedFile();
            try {
                TypeFile type = fileVerificator(arquivo, errorFileIncompatible);

                if (type != TypeFile.NOT_AVALIBLE) {
                    lblArquivo.setText(arquivo.getName());
                    panel.setVisible(true);

                    if (type == TypeFile.BOOK) lblCreator.setText("Autor");
                    if (type == TypeFile.MOVIE) lblCreator.setText("Idioma");
                    if (type == TypeFile.SONG) lblCreator.setText("Artista");

                } else {
                    lblArquivo.setText("Tipo de Arquivo inválido");
                    errorFileIncompatible.setVisible(true);
                }

            } catch (FileNotFoundException ex) {
                ex.printStackTrace();
            }
        };
    }

    /**
     * Listener que realiza a leitura automática de metadados usando a classe
     * Archive correta (Book/Movie/Song).
     *
     */
    private ActionListener metadataAction() {
        return e -> {
            try {
                TypeFile type = fileVerificator(arquivo, errorFileIncompatible);

                Archive temp = null;

                if (type == TypeFile.BOOK) temp = new Book();
                if (type == TypeFile.MOVIE) temp = new Movie();
                if (type == TypeFile.SONG) temp = new Song();

                if (temp != null) {
                    String[] meta = temp.getMetaInfo(arquivo);
                    textTitle.setText(meta[0]);
                    textDuration.setText(meta[1]);
                    textCategory.setText(meta[2]);
                    textCreator.setText(meta[3]);
                    btnConfirmEnterFile.setEnabled(
                        activeButtonConfirm(textTitle, textDuration, textCategory, textCreator)
                    );
                }

            } catch (IOException ex) {
                ex.printStackTrace();
            }
        };
    }


    // ============================================================
    //  MÉTODOS
    // ============================================================

    /**
     * Retorna o objeto Archive preenchido pelo usuário anteriormente e salva o arquivo .tpoo.
     *
     * @return Archive preenchido
     * @throws IOException caso o arquivo .tpoo não possa ser salvo
     */
    public Archive getChooseFile() throws IOException {
        sendArchive.saveTpoo();
        return sendArchive;
    }

    /**
     * Verifica se os campos obrigatórios foram preenchidos.
     * Ele serve para que o botão de confirmar fique desabilitado, fazendo com que o usuário não consiga colocar valores nulos no objeto
     *
     * @param t1, t2, t3, t4 os 4 campos de texto que aparecem na tela
     * 
     * @return true se todos os campos não estão vazios
     * @return false se pelo menos um dos campos forem vazieis
     */
    private static boolean activeButtonConfirm(JTextField t1, JTextField t2, JTextField t3, JTextField t4) {
        return !t1.getText().trim().isBlank() && !t2.getText().trim().isBlank() && !t3.getText().trim().isBlank() && !t4.getText().trim().isBlank();
    }

    /**
     * Verifica o tipo de arquivo com base na sua extensão.
     *
     * @param file arquivo selecionado
     * @param errorFrame janela de erro exibida de aviso
     * 
     * @return tipo do arquivo detectado
     * @throws FileNotFoundException se o arquivo não existir
     */
    private static TypeFile fileVerificator(File file, ErrorFrame errorFrame) throws FileNotFoundException {
        try {
            if (file.isFile()) {

                String name = file.getName().toLowerCase();

                if (name.endsWith(".pdf") || name.endsWith(".epub")) return TypeFile.BOOK;
                if (name.endsWith(".mp4") || name.endsWith(".mkv")) return TypeFile.MOVIE;
                if (name.endsWith(".mp3")) return TypeFile.SONG;

                errorFrame.setMenssage("Tipo de Arquivo Inválido");
                return TypeFile.NOT_AVALIBLE;
            }

            errorFrame.setMenssage("Selecione um arquivo");
            return TypeFile.NOT_AVALIBLE;

        } catch (Exception e) {
            errorFrame.setMenssage("Erro: " + e.getLocalizedMessage());
            return TypeFile.NOT_AVALIBLE;
        }
    }

}
