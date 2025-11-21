package gerenciadorarquivos.view;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Stream;

import javax.swing.BoxLayout;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;

import gerenciadorarquivos.model.Archive;
import gerenciadorarquivos.model.Book;
import gerenciadorarquivos.model.Movie;
import gerenciadorarquivos.model.Song;
import gerenciadorarquivos.model.TypeFile;

/**
 * Janela principal do gerenciador de arquivos.
 *
 * <p>
 * Exibe controles para adicionar arquivos, aplicar filtros por tipo e categoria,
 * ordenar pela ordem alfabética ou duração e listar as mídias carregadas.
 * </p>
 *
 * <p>
 * Observação importante: este código manipula objetos Archive já carregados de
 * arquivos .tpoo na pasta do usuário; os botões exibidos na lista criam janelas
 * de edição que também atualizam o conteúdo chamando {@link #refreshList(JPanel, JComboBox, JComboBox)}.
 * </p>
 */
public class GerenciatorFileMain extends JFrame {

    private static final long serialVersionUID = 1L;
    private JPanel contentPane;

    /**
     * Lista que contém todos os objetos Archive carregados a partir dos arquivos
     * .tpoo. Esta lista é usada como fonte para filtragem e ordenação.
     */
    private List<Archive> listArchive = new ArrayList<Archive>();

    private JTextField textCategory;

    /**
     * Construtor da janela principal — inicializa a interface, eventos e carrega a lista.
     *
     * @throws IOException caso ocorra erro ao ler os arquivos .tpoo na inicialização
     */
    public GerenciatorFileMain() throws IOException {
        setVisible(true);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 904, 636);
        contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

        setContentPane(contentPane);
        contentPane.setLayout(new BorderLayout(0, 0));

        // -------------------------
        // Top panel: controles
        // -------------------------
        JPanel topPainel = new JPanel();
        contentPane.add(topPainel, BorderLayout.NORTH);
        topPainel.setLayout(new FlowLayout(FlowLayout.CENTER, 5, 5));

        JButton btnAdiction = new JButton("+ Adicionar");
        topPainel.add(btnAdiction);

        JButton btnRefresh = new JButton("Refresh");
        topPainel.add(btnRefresh);

        JComboBox comboBoxOrder = new JComboBox();
        comboBoxOrder.setModel(new DefaultComboBoxModel(new String[] {"ALFABETICO", "DURACAO"}));
        topPainel.add(comboBoxOrder);
        comboBoxOrder.setSelectedIndex(0);

        JComboBox comboBoxTypeFile = new JComboBox();
        comboBoxTypeFile.setModel(new DefaultComboBoxModel(TypeFile.values()));
        topPainel.add(comboBoxTypeFile);
        comboBoxTypeFile.setSelectedIndex(3);

        // -------------------------
        // Painel que conterá a lista de itens
        // -------------------------
        JPanel listPainel = new JPanel();

        // Campo de filtro por categoria (atualiza a lista enquanto digita)
        textCategory = new JTextField();
        textCategory.addKeyListener(new KeyAdapter() {
            @Override
            public void keyReleased(KeyEvent e) {
                try {
                    refreshList(listPainel, comboBoxOrder, comboBoxTypeFile);
                } catch (IOException e1) {
                    // Mantido comportamento original: print do stack trace
                    e1.printStackTrace();
                }
            }
        });
        topPainel.add(textCategory);
        textCategory.setColumns(10);

        // Ação do botão Refresh(atualiza)
        btnRefresh.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    refreshList(listPainel, comboBoxOrder, comboBoxTypeFile);
                } catch (IOException e1) {
                    e1.printStackTrace();
                }
            }
        });

        JScrollPane scroll = new JScrollPane(listPainel);
        scroll.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
        contentPane.add(scroll, BorderLayout.CENTER);
        listPainel.setLayout(new BoxLayout(listPainel, BoxLayout.Y_AXIS));

        // Carrega a lista inicial
        refreshList(listPainel, comboBoxOrder, comboBoxTypeFile);

        // Ação do botão adicionar — abre ChooseFileFrame e adiciona o arquivo retornado
        btnAdiction.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                ChooseFileFrame c1 = new ChooseFileFrame(GerenciatorFileMain.this);
                try {
                    addArchiveList(c1.getChooseFile(), listPainel, comboBoxOrder, comboBoxTypeFile);
                } catch (IOException e1) {
                    e1.printStackTrace();
                }
            }
        });

    }

    /**
     * Cria um botão no painel para uma mídia (Archive). O botão abre o EditFrame
     * quando clicado e, após fechamento, atualiza a lista.
     *
     * <p>Obs: este método não altera {@link #listArchive} a adição à lista é
     * tratada pelo carregamento/refresh. Aqui apenas cria o botão visual para o item.</p>
     *
     * @param archive item para criar o botão
     * @param panel painel onde o botão será adicionado
     * @param order combobox de ordenação atual (repasse para refresh)
     * @param type combobox de tipo (repasse para refresh)
     */
    public void addArchiveList(Archive archive, JPanel panel, JComboBox order, JComboBox type){

        JButton btnNewButton = new JButton(archive.getTitle());
        btnNewButton.setBackground(Color.WHITE);
        btnNewButton.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));
        btnNewButton.setPreferredSize(new Dimension(800, 40));
        btnNewButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        btnNewButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    EditFrame editFrame = new EditFrame(archive, listArchive, GerenciatorFileMain.this);
                    refreshList(panel, order, type);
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

    /**
     * Recarrega a lista de arquivos a partir da pasta de metadados (.tpoo),
     * aplica filtros e preenche o painel apenas com os itens filtrados.
     *
     * <p>Fluxo resumido:</p>
     * <ol>
     *   <li>Limpa o painel e a lista em memória</li>
     *   <li>Carrega todos os arquivos .tpoo e cria objetos Archive correspondentes</li>
     *   <li>Aplica filtros/ordenação via {@link #orderList(List, JComboBox, JComboBox)}</li>
     *   <li>Adiciona ao painel somente os itens resultantes do filtro</li>
     * </ol>
     *
     * @param panel painel Swing onde os botões serão exibidos
     * @param order combobox que define critério de ordenação
     * @param type combobox que define filtro por tipo de mídia
     * @throws IOException caso a leitura dos arquivos .tpoo falhe
     */
    public void refreshList(JPanel panel, JComboBox order, JComboBox type) throws IOException {
        panel.removeAll();
        listArchive.clear();

        
        //Faz com que entre no APPDATA/Local independete do usuario do computador
        String baseDir = System.getProperty("user.home") + File.separator + "AppData" +
                File.separator + "Local" + File.separator + "GerenciadorArquivos";

        File folder = new File(baseDir);
        //Pega apenas os .tpoo, evitando outros tipos de arquivo bugando o sistema
        File[] files = folder.listFiles((directory, nameArchive) -> nameArchive.endsWith(".tpoo"));
        if (files == null) return;

        // 1) Carregar tudo para cada .tpoo lido, criar o objeto apropriado
        for(File arc : files) {
            String line = Files.readString(arc.toPath());
            String[] atributes = line.split(";");

            switch (atributes[0]) {
                case "BOOK":
                    Book book = new Book(
                        new File(atributes[1]),
                        (int) new File(atributes[1]).length(),
                        atributes[3],
                        Integer.parseInt(atributes[4]),
                        atributes[5],
                        atributes[6]
                    );
                    // associa o arquivo auxiliar ao objeto
                    book.setAuxiliarFile(arc);
                    listArchive.add(book);
                    break;

                case "MOVIE":
                    Movie movie = new Movie(
                        new File(atributes[1]),
                        (int) new File(atributes[1]).length(),
                        atributes[3],
                        Integer.parseInt(atributes[4]),
                        atributes[5],
                        atributes[6]
                    );
                    movie.setAuxiliarFile(arc);
                    listArchive.add(movie);
                    break;

                case "SONG":
                    Song song = new Song(
                        new File(atributes[1]),
                        (int) new File(atributes[1]).length(),
                        atributes[3],
                        Integer.parseInt(atributes[4]),
                        atributes[5],
                        atributes[6]
                    );
                    song.setAuxiliarFile(arc);
                    listArchive.add(song);
                    break;
            }
        }

        // 2) Filtrar e ordenar a lista carregada
        List<Archive> filtrado = orderList(listArchive, order, type);

        // 3) Adicionar apenas os itens filtrados ao painel
        for (Archive arq : filtrado) {
            addArchiveList(arq, panel, order, type);
        }

        panel.revalidate();
        panel.repaint();
    }

    /**
     * Aplica filtros por tipo e categoria e efetua a ordenação.
     *
     * <p>Detalhes importantes e explicações internas:</p>
     * <ul>
     *   <li>O filtro por tipo usa {@link TypeFile} (enum) — evita comparar Strings diretamente.</li>
     *   <li>O filtro por categoria usa busca parcial {@code contains()} ignorando case.</li>
     *   <li>A ordenação é aplicada por título ou duração — caso ambas sejam solicitadas
     *       (não esperado), a última chamada de {@code sorted} prevalecerá.</li>
     *   <li>O método converte o Stream em List apenas UMA VEZ no final (para evitar
     *       reuso de stream que causaria {@code IllegalStateException}).</li>
     * </ul>
     *
     * @param listOriginal lista de origem (sem filtros)
     * @param order combobox que indica o tipo de ordenação
     * @param type combobox que indica o tipo de mídia para filtrar
     * @return nova lista contendo somente os itens filtrados e ordenados
     */
    public List<Archive> orderList(List<Archive> listOriginal, JComboBox order, JComboBox type){
        String categoryText = textCategory.getText();
        Stream<Archive> list = listOriginal.stream();

        // DEBUG: mostra o texto da categoria no console
        System.out.println(categoryText);

        // recupera o tipo selecionado no combobox (TypeFile) cast seguro porque model usa o enum
        TypeFile tipoSelecionado = (TypeFile) type.getSelectedItem();

        // ---------------------------
        // FILTRO POR TIPO
        // ---------------------------
        if (tipoSelecionado != TypeFile.NOT_AVALIBLE) {
            // usa comparação por enum para evitar problemas de formato.
            list = list.filter(m -> m.fileVerificator() == tipoSelecionado);
        }

        // ---------------------------
        // FILTRO POR CATEGORIA
        // ---------------------------
        if (categoryText != null && !categoryText.isEmpty()) {
            list = list.filter(m -> 
                // toLowerCase em ambos lados para comparação
                m.getCategory().toLowerCase().contains(categoryText.toLowerCase())
            );
        }

        // ---------------------------
        // ORDENAÇÃO
        // ---------------------------
        // Observação: os ifs usam equalsIgnoreCase no valor do combo de ordenação
        if ("ALFABETICO".equalsIgnoreCase(order.getSelectedItem().toString()))
            list = list.sorted(Comparator.comparing(Archive::getTitle));

        if ("DURACAO".equalsIgnoreCase(order.getSelectedItem().toString()))
            list = list.sorted(Comparator.comparingInt(Archive::getDuration));

        // CONSUME O STREAM APENAS UMA VEZ e retorna o resultado
        List<Archive> resultado = list.toList();

        return resultado;
    }

}
