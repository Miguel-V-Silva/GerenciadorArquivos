package gerenciadorarquivos.view;

import java.awt.BorderLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.util.List;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SpringLayout;
import javax.swing.border.TitledBorder;

import gerenciadorarquivos.model.Archive;
import gerenciadorarquivos.model.TypeFile;

public class EditFrame extends JDialog {

    private static final long serialVersionUID = 1L;

    // -----------------------------
    // Campos de texto
    // -----------------------------
    private JTextField textEditCategory;
    private JTextField textEditDuration;
    private JTextField textEditCreator;
    private JTextField textEditTitle;
    private JTextField textEditName;

    // -----------------------------
    // Labels
    // -----------------------------
    private JLabel lblEditDuration;
    private JLabel lblEditCreator;
    private JLabel lblEditTitle;
    private JLabel lblEditName;

    // -----------------------------
    // Botões
    // -----------------------------
    private JButton btnMoveFile;

    // --------------------------------------------------------
    // CONSTRUTOR PRINCIPAL — NÃO ALTERADO
    // --------------------------------------------------------
    public EditFrame(Archive archive, List<Archive> list, JFrame parent) throws FileNotFoundException {

        // Janela modal
        super(parent, true);

        setBounds(100, 100, 704, 380);
        getContentPane().setLayout(new BorderLayout());

        // =====================================================
        // PAINEL DE AÇÕES: Confirmar, Excluir ou Mover arquivo
        // =====================================================
        JPanel actionsArchive = new JPanel();
        getContentPane().add(actionsArchive, BorderLayout.SOUTH);
        actionsArchive.setLayout(new BorderLayout(0, 0));

        // -------------------------
        // Botão de Excluir
        // -------------------------
        JButton btnDeleteArchive = new JButton("Excluir");
        btnDeleteArchive.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                list.remove(archive); //remove da lista de arquivos no painel
                archive.getFile().delete(); //deleta o arquivo
                archive.getAuxiliarFile().delete(); //deleta o arquivo auxiliar
                dispose(); //fecha a tela
            }
        });
        actionsArchive.add(btnDeleteArchive, BorderLayout.EAST);

        // -------------------------
        // Botão de Confirmar
        // -------------------------
        JButton btnConfirmEdit = new JButton("Confirmar");
        btnConfirmEdit.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                // Atualiza os campos do objeto
                archive.setTitle(textEditTitle.getText());
                archive.setCategory(textEditCategory.getText());
                archive.setDuration(Integer.parseInt(textEditDuration.getText()));
                archive.setCreator(textEditCreator.getText());

                // Caminhos dos novos arquivos
                File newMain = new File(archive.getFile().getParent(), textEditName.getText() + getExtension(archive.getFile()));
                File newTpoo = new File(archive.getAuxiliarFile().getParent(), textEditName.getText() + ".tpoo");

                // Evitar locks
                System.gc();
                try { Thread.sleep(10); } catch (Exception ex) {}// espera 10ms

                //renomeia e escreve no console se renomeou
                System.out.println("Main renomeado? " + archive.getFile().renameTo(newMain));
                System.out.println("Tpoo renomeado? " + archive.getAuxiliarFile().renameTo(newTpoo));

                // Atualiza arquivo físico dentro do objeto
                try {
                    archive.setFile(newMain);
                    archive.setAuxiliarFile(newTpoo);
                } catch (FileNotFoundException e1) {
                    e1.printStackTrace();
                }

                // Atualiza o TPOO reescrevendo ele
                try (FileWriter writer = new FileWriter(archive.getAuxiliarFile(), false)) {
                    writer.write(archive.writeTpoo());
                } catch (Exception e2) {}

                dispose();// fecha a tela
            }
        });
        actionsArchive.add(btnConfirmEdit, BorderLayout.WEST);

        // -------------------------
        // Botão Mover
        // -------------------------
        btnMoveFile = new JButton("Mover");
        btnMoveFile.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
            	//Usuario escolhe a pasta
                JFileChooser chooser = new JFileChooser();
                chooser.setFileSelectionMode(JFileChooser.DIRECTORIES_ONLY);//somente pastas

                int result = chooser.showOpenDialog(null);

                if (result == JFileChooser.APPROVE_OPTION) {

                    File selectFolder = chooser.getSelectedFile();
                    File newPathFile = new File(selectFolder.getAbsolutePath() + "\\" + archive.getFile().getName());

                    //Evita locks
                    System.gc();
                    try { Thread.sleep(10); } catch (Exception ex) {}

                    //Se o arquivo conseguir ser movido ele setará o novo caminho do arquivo
                    //Caso contrário ele dara um erro interrompendo o processo
                    if(!archive.getFile().renameTo(newPathFile)){
                    	ErrorFrame error = new ErrorFrame("Arquivo não conseguiu ser movido");
                    	return;
                    }

                    try {
                        archive.setFile(newPathFile);
                    } catch (FileNotFoundException e1) {
                        e1.printStackTrace();
                    }
                }

                //reescreve o caminho no .tpoo
                try (FileWriter writer = new FileWriter(archive.getAuxiliarFile(), false)) {
                    writer.write(archive.writeTpoo());
                } catch (IOException e2) {
                    System.out.println("Arquivo Não Conseguiu ser Renomeado");
                }
            }
        });
        actionsArchive.add(btnMoveFile, BorderLayout.CENTER);

        // =====================================================
        // PAINEL DE PROPRIEDADES
        // =====================================================
        JPanel editProprieties = new JPanel();
        editProprieties.setBorder(new TitledBorder(null, "Editar", TitledBorder.LEFT, TitledBorder.BELOW_TOP, null, null));
        getContentPane().add(editProprieties, BorderLayout.CENTER);

        SpringLayout sl = new SpringLayout();
        editProprieties.setLayout(sl);

        // -----------------------------
        // Campo de Categoria
        // -----------------------------
        textEditCategory = new JTextField();
        sl.putConstraint(SpringLayout.WEST, textEditCategory, 6, SpringLayout.WEST, editProprieties);
        sl.putConstraint(SpringLayout.EAST, textEditCategory, -22, SpringLayout.EAST, editProprieties);
        textEditCategory.setText(archive.getCategory());
        textEditCategory.setColumns(10);
        editProprieties.add(textEditCategory);

        JLabel lblEditCategory = new JLabel("Categoria");
        sl.putConstraint(SpringLayout.NORTH, lblEditCategory, 125, SpringLayout.NORTH, editProprieties);
        sl.putConstraint(SpringLayout.NORTH, textEditCategory, 6, SpringLayout.SOUTH, lblEditCategory);
        sl.putConstraint(SpringLayout.WEST, lblEditCategory, 6, SpringLayout.WEST, editProprieties);
        editProprieties.add(lblEditCategory);

        // -----------------------------
        // Campo de Duração
        // -----------------------------
        lblEditDuration = new JLabel("Duração");
        sl.putConstraint(SpringLayout.NORTH, lblEditDuration, 6, SpringLayout.SOUTH, textEditCategory);
        sl.putConstraint(SpringLayout.WEST, lblEditDuration, 6, SpringLayout.WEST, editProprieties);
        editProprieties.add(lblEditDuration);

        textEditDuration = new JTextField();
        sl.putConstraint(SpringLayout.NORTH, textEditDuration, 6, SpringLayout.SOUTH, lblEditDuration);
        sl.putConstraint(SpringLayout.WEST, textEditDuration, 6, SpringLayout.WEST, editProprieties);
        sl.putConstraint(SpringLayout.EAST, textEditDuration, -22, SpringLayout.EAST, editProprieties);
        textEditDuration.setText(String.valueOf(archive.getDuration()));
        textEditDuration.setColumns(10);
        editProprieties.add(textEditDuration);

        // -----------------------------
        // Campo de Criador
        // -----------------------------
        lblEditCreator = new JLabel("Criador");
        sl.putConstraint(SpringLayout.NORTH, lblEditCreator, 6, SpringLayout.SOUTH, textEditDuration);
        sl.putConstraint(SpringLayout.WEST, lblEditCreator, 6, SpringLayout.WEST, editProprieties);
        editProprieties.add(lblEditCreator);

        textEditCreator = new JTextField();
        sl.putConstraint(SpringLayout.NORTH, textEditCreator, 6, SpringLayout.SOUTH, lblEditCreator);
        sl.putConstraint(SpringLayout.WEST, textEditCreator, 6, SpringLayout.WEST, editProprieties);
        sl.putConstraint(SpringLayout.EAST, textEditCreator, -22, SpringLayout.EAST, editProprieties);

        if (archive.fileVerificator() == TypeFile.BOOK) {
            lblEditCreator.setText("Autor");
        }
        if (archive.fileVerificator() == TypeFile.MOVIE) {
            lblEditCreator.setText("Idioma");
        }
        if (archive.fileVerificator() == TypeFile.SONG) {
            lblEditCreator.setText("Artista");
        }

        textEditCreator.setText(archive.getCreator());
        textEditCreator.setColumns(10);
        editProprieties.add(textEditCreator);

        // -----------------------------
        // Campo de Título
        // -----------------------------
        lblEditTitle = new JLabel("Titulo");
        sl.putConstraint(SpringLayout.WEST, lblEditTitle, 0, SpringLayout.WEST, textEditCategory);
        editProprieties.add(lblEditTitle);

        textEditTitle = new JTextField();
        sl.putConstraint(SpringLayout.SOUTH, lblEditTitle, -6, SpringLayout.NORTH, textEditTitle);
        sl.putConstraint(SpringLayout.WEST, textEditTitle, 0, SpringLayout.WEST, textEditCategory);
        sl.putConstraint(SpringLayout.SOUTH, textEditTitle, -6, SpringLayout.NORTH, lblEditCategory);
        sl.putConstraint(SpringLayout.EAST, textEditTitle, -22, SpringLayout.EAST, editProprieties);

        textEditTitle.setText(archive.getTitle());
        textEditTitle.setColumns(10);
        editProprieties.add(textEditTitle);

        // -----------------------------
        // Campo de Nome do Arquivo
        // -----------------------------
        lblEditName = new JLabel("Nome");
        sl.putConstraint(SpringLayout.WEST, lblEditName, 0, SpringLayout.WEST, textEditCategory);
        editProprieties.add(lblEditName);

        textEditName = new JTextField();
        sl.putConstraint(SpringLayout.SOUTH, lblEditName, -6, SpringLayout.NORTH, textEditName);
        sl.putConstraint(SpringLayout.WEST, textEditName, 6, SpringLayout.WEST, editProprieties);
        sl.putConstraint(SpringLayout.SOUTH, textEditName, -6, SpringLayout.NORTH, lblEditTitle);
        sl.putConstraint(SpringLayout.EAST, textEditName, 0, SpringLayout.EAST, textEditCategory);

        //Tira a extensão do arquivo para que o usuario não mude e fique mais bonitinho
        int index = archive.getFile().getName().lastIndexOf('.');
        String newName = "";
        if (index > 0) {
            newName = archive.getFile().getName().substring(0, index);
        }
        System.out.println("Criador: " + newName);
        textEditName.setText(newName);

        textEditName.setColumns(10);
        editProprieties.add(textEditName);

        // Exibir janela
        setVisible(true);
    }

    /**
     *  Método para que descubra e retorna a extensão de um arquivo
     * 	@param file arquivo para descobrir a extensão
     *  @return retorna a extensão do arquivo
     * 
     */
    private String getExtension(File file) {
        String name = file.getName();
        int dot = name.lastIndexOf(".");
        if (dot == -1) return "";
        return name.substring(dot);
    }

}
