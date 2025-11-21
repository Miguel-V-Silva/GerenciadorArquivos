package gerenciadorarquivos.view;

import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;

/**
 * Janela simples utilizada para exibir mensagens de erro ao usuário.
 * 
 * <p>Mostra um texto centralizado e possui um botão "OK" para fechar a janela.</p>
 */
public class ErrorFrame extends JFrame {

    private static final long serialVersionUID = 1L;
    private JPanel contentPane;
    private String menssage;

    /**
     * Constrói uma janela de erro com a mensagem especificada.
     *
     * @param menssage mensagem que será exibida ao usuário
     */
    public ErrorFrame(String menssage) {
        setMenssage(menssage);
        setType(Type.POPUP);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 425, 300);

        contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        setContentPane(contentPane);
        contentPane.setLayout(null);

        // Texto exibido na tela
        JLabel lblNewLabel = new JLabel(this.menssage);
        lblNewLabel.setHorizontalAlignment(SwingConstants.CENTER);
        lblNewLabel.setFont(new Font("Arial", Font.PLAIN, 20));
        lblNewLabel.setBounds(10, 94, 391, 41);
        contentPane.add(lblNewLabel);

        // Botão de OK para fechar a janela
        JButton btnNewButton = new JButton("OK");
        btnNewButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                dispose();
            }
        });
        btnNewButton.setBounds(138, 204, 130, 49);
        contentPane.add(btnNewButton);
    }

    /**
     * Retorna a mensagem exibida nessa janela.
     *
     * @return mensagem de erro
     */
    public String getMenssage() {
        return menssage;
    }

    /**
     * Define a mensagem que será exibida ao usuário.
     *
     * @param menssage nova mensagem
     */
    public void setMenssage(String menssage) {
        this.menssage = menssage;
    }
}
