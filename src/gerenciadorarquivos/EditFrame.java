package gerenciadorarquivos;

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

public class EditFrame extends JDialog {

    private static final long serialVersionUID = 1L;
    private JTextField textEditCategory;
    private JTextField textEditDuration;
    private JLabel lblEditDuration;
    private JTextField textEditCreator;
    private JLabel lblEditCreator;
    private JLabel lblEditTitle;
    private JTextField textEditTitle;
    private JLabel lblEditName;
    private JTextField textEditName;
    private JButton btnMoveFile;

    public EditFrame(Archive archive, List<Archive> list, JFrame parent) throws FileNotFoundException {
        super(parent, true);
        setBounds(100, 100, 704, 380);
        getContentPane().setLayout(new BorderLayout());

        {
            JPanel actionsArchive = new JPanel();
            getContentPane().add(actionsArchive, BorderLayout.SOUTH);
            actionsArchive.setLayout(new BorderLayout(0, 0));

            {
                JButton btnDeleteArchive = new JButton("Excluir");
                btnDeleteArchive.addActionListener(new ActionListener() {
                    public void actionPerformed(ActionEvent e) {
                        list.remove(archive);
                        archive.getFile().delete();
                        archive.getAuxiliarFile().delete();
                        dispose();
                    }
                });
                actionsArchive.add(btnDeleteArchive, BorderLayout.EAST);
            }

            {
                JButton btnConfirmEdit = new JButton("Confirmar");
                btnConfirmEdit.addActionListener(new ActionListener() {
                    public void actionPerformed(ActionEvent e) {

                        archive.setTitle(textEditTitle.getText());
                        archive.setCategory(textEditCategory.getText());
                        archive.setDuration(Integer.parseInt(textEditDuration.getText()));
                        archive.setCreator(textEditCreator.getText());

                        try (FileWriter writer = new FileWriter(archive.getAuxiliarFile(), false)) {
                            writer.write(archive.writeTpoo());
                        } catch (IOException e2) {
                            System.out.println("Arquivo Não Conseguiu ser Renomeado");
                        }

                        File renameFile = new File(archive.getFile().getParent(), textEditName.getText() + getExtension(archive.getFile()));
                        archive.getFile().renameTo(renameFile);
                        archive.setFile(renameFile);

                        File renameAuxiliarFile = new File(archive.getAuxiliarFile().getParent(), textEditName.getText() + ".tpoo");
                        archive.getAuxiliarFile().renameTo(renameAuxiliarFile);
                        archive.setAuxiliarFile(renameAuxiliarFile);
                        System.out.println(archive.getFile().getAbsolutePath());

                        dispose();
                    }
                });
                actionsArchive.add(btnConfirmEdit, BorderLayout.WEST);
            }
            {
            	btnMoveFile = new JButton("Mover");
            	btnMoveFile.addActionListener(new ActionListener() {
            		public void actionPerformed(ActionEvent e) {
            			JFileChooser chooser = new JFileChooser();
            			chooser.setFileSelectionMode(JFileChooser.DIRECTORIES_ONLY);

            			int result = chooser.showOpenDialog(null);

            			if (result == JFileChooser.APPROVE_OPTION) {
            			    File selectFolder = chooser.getSelectedFile();
            			    File newPathFile = new File(selectFolder.getAbsolutePath() +"\\"+ archive.getFile().getName());
            			    archive.getFile().renameTo(newPathFile);
            			    archive.setFile(newPathFile);
            			}
            			
            			try (FileWriter writer = new FileWriter(archive.getAuxiliarFile(), false)) {
                            writer.write(archive.writeTpoo());
                            ErrorFrame ef = new ErrorFrame("Arquivo movido");
                        } catch (IOException e2) {
                            System.out.println("Arquivo Não Conseguiu ser Renomeado");
                        }
            			
            		
            		}
            	});
            	actionsArchive.add(btnMoveFile, BorderLayout.CENTER);
            }
        }

        {
            JPanel editProprieties = new JPanel();
            editProprieties.setBorder(new TitledBorder(null, "Editar", TitledBorder.LEFT, TitledBorder.BELOW_TOP, null, null));
            getContentPane().add(editProprieties, BorderLayout.CENTER);

            SpringLayout sl_editProprieties = new SpringLayout();
            editProprieties.setLayout(sl_editProprieties);

            textEditCategory = new JTextField();
            sl_editProprieties.putConstraint(SpringLayout.WEST, textEditCategory, 6, SpringLayout.WEST, editProprieties);
            sl_editProprieties.putConstraint(SpringLayout.EAST, textEditCategory, -22, SpringLayout.EAST, editProprieties);
            editProprieties.add(textEditCategory);
            textEditCategory.setText(archive.getCategory());
            textEditCategory.setColumns(10);

            JLabel lblEditCategory = new JLabel("Categoria");
            sl_editProprieties.putConstraint(SpringLayout.NORTH, lblEditCategory, 125, SpringLayout.NORTH, editProprieties);
            sl_editProprieties.putConstraint(SpringLayout.NORTH, textEditCategory, 6, SpringLayout.SOUTH, lblEditCategory);
            sl_editProprieties.putConstraint(SpringLayout.WEST, lblEditCategory, 6, SpringLayout.WEST, editProprieties);
            editProprieties.add(lblEditCategory);

            {
                lblEditDuration = new JLabel("Duração");
                sl_editProprieties.putConstraint(SpringLayout.NORTH, lblEditDuration, 6, SpringLayout.SOUTH, textEditCategory);
                sl_editProprieties.putConstraint(SpringLayout.WEST, lblEditDuration, 6, SpringLayout.WEST, editProprieties);
                editProprieties.add(lblEditDuration);
            }

            {
                textEditDuration = new JTextField();
                sl_editProprieties.putConstraint(SpringLayout.NORTH, textEditDuration, 6, SpringLayout.SOUTH, lblEditDuration);
                sl_editProprieties.putConstraint(SpringLayout.WEST, textEditDuration, 6, SpringLayout.WEST, editProprieties);
                sl_editProprieties.putConstraint(SpringLayout.EAST, textEditDuration, -22, SpringLayout.EAST, editProprieties);
                editProprieties.add(textEditDuration);
                textEditDuration.setText(String.valueOf(archive.getDuration()));
                textEditDuration.setColumns(10);
            }

            {
                lblEditCreator = new JLabel("Criador");
                sl_editProprieties.putConstraint(SpringLayout.NORTH, lblEditCreator, 6, SpringLayout.SOUTH, textEditDuration);
                sl_editProprieties.putConstraint(SpringLayout.WEST, lblEditCreator, 6, SpringLayout.WEST, editProprieties);
                editProprieties.add(lblEditCreator);
            }

            {
                textEditCreator = new JTextField();
                sl_editProprieties.putConstraint(SpringLayout.NORTH, textEditCreator, 6, SpringLayout.SOUTH, lblEditCreator);
                sl_editProprieties.putConstraint(SpringLayout.WEST, textEditCreator, 6, SpringLayout.WEST, editProprieties);
                sl_editProprieties.putConstraint(SpringLayout.EAST, textEditCreator, -22, SpringLayout.EAST, editProprieties);

                if (archive.fileVerificator() == TypeFile.BOOK) {
                    lblEditCreator.setText("Autor");
                    textEditCreator.setText(archive.getCreator());
                }
                if (archive.fileVerificator() == TypeFile.MOVIE) {
                    lblEditCreator.setText("Idioma");
                    textEditCreator.setText(archive.getCreator());
                }
                if (archive.fileVerificator() == TypeFile.SONG) {
                    lblEditCreator.setText("Artista");
                    textEditCreator.setText(archive.getCreator());
                }

                textEditCreator.setColumns(10);
                editProprieties.add(textEditCreator);
            }

            {
                lblEditTitle = new JLabel("Titulo");
                sl_editProprieties.putConstraint(SpringLayout.WEST, lblEditTitle, 0, SpringLayout.WEST, textEditCategory);
                editProprieties.add(lblEditTitle);
            }

            {
                textEditTitle = new JTextField();
                sl_editProprieties.putConstraint(SpringLayout.SOUTH, lblEditTitle, -6, SpringLayout.NORTH, textEditTitle);
                sl_editProprieties.putConstraint(SpringLayout.WEST, textEditTitle, 0, SpringLayout.WEST, textEditCategory);
                sl_editProprieties.putConstraint(SpringLayout.SOUTH, textEditTitle, -6, SpringLayout.NORTH, lblEditCategory);
                sl_editProprieties.putConstraint(SpringLayout.EAST, textEditTitle, -22, SpringLayout.EAST, editProprieties);

                textEditTitle.setText(archive.getTitle());
                editProprieties.add(textEditTitle);
                textEditTitle.setColumns(10);
            }

            {
                lblEditName = new JLabel("Nome");
                sl_editProprieties.putConstraint(SpringLayout.WEST, lblEditName, 0, SpringLayout.WEST, textEditCategory);
                editProprieties.add(lblEditName);
            }

            {
                textEditName = new JTextField();
                sl_editProprieties.putConstraint(SpringLayout.SOUTH, lblEditName, -6, SpringLayout.NORTH, textEditName);
                sl_editProprieties.putConstraint(SpringLayout.WEST, textEditName, 6, SpringLayout.WEST, editProprieties);
                sl_editProprieties.putConstraint(SpringLayout.SOUTH, textEditName, -6, SpringLayout.NORTH, lblEditTitle);
                sl_editProprieties.putConstraint(SpringLayout.EAST, textEditName, 0, SpringLayout.EAST, textEditCategory);

                int index = archive.getFile().getName().lastIndexOf('.');
                String newName = "";
                if (index > 0) {
                    newName = archive.getFile().getName().substring(0, index);
                }

                System.out.println("Criador: " + newName);
                textEditName.setText(newName);

                textEditName.setColumns(10);
                editProprieties.add(textEditName);
            }
        }

        setVisible(true);
    }
    
    private String getExtension(File file) {
        String name = file.getName();
        int dot = name.lastIndexOf(".");
        if (dot == -1) return "";
        return name.substring(dot);
    }
}
