package gerenciadorarquivos.view;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Stream;

import javax.swing.BorderFactory;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.border.EmptyBorder;
import javax.swing.table.AbstractTableModel;

import gerenciadorarquivos.model.Archive;
import gerenciadorarquivos.model.Book;
import gerenciadorarquivos.model.Movie;
import gerenciadorarquivos.model.Song;
import gerenciadorarquivos.model.TypeFile;

/**
 * Janela principal do gerenciador de arquivos.
 *
 * <p>
 * Agora exibe os itens em uma {@link JTable} (ao invés de botões). A tabela
 * lista Título, Categoria, Duração e Tipo. Duplo clique em uma linha abre a
 * janela de edição {@link gerenciadorarquivos.view.EditFrame}.
 * </p>
 *
 * <p>Comportamento de filtros/ordenação é mantido igual ao original.</p>
 */
public class GerenciatorFileMain extends JFrame {

    private static final long serialVersionUID = 1L;
    private JPanel contentPane;

    /**
     * Lista que contém todos os objetos Archive carregados a partir dos arquivos
     * .tpoo. Esta lista é usada como fonte para filtragem e ordenação.
     */
    private List<Archive> listArchive = new ArrayList<>();

    private JTextField textCategory;

    // Componentes da tabela
    private JTable table;
    private ArchiveTableModel tableModel;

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

        // Campo de filtro por categoria (atualiza a lista enquanto digita)
        textCategory = new JTextField();
        textCategory.addKeyListener(new KeyAdapter() {
            @Override
            public void keyReleased(KeyEvent e) {
                try {
                    refreshList(comboBoxOrder, comboBoxTypeFile);
                } catch (IOException e1) {
                    e1.printStackTrace();
                }
            }
        });
        topPainel.add(textCategory);
        textCategory.setColumns(10);

        // -------------------------
        // TABELA: cria modelo e tabela
        // -------------------------
        tableModel = new ArchiveTableModel(new ArrayList<>());
        table = new JTable(tableModel);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        // Duplo clique abre EditFrame para a linha selecionada
        table.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                // 2 cliques = editar
                if (e.getClickCount() == 2) {
                    int row = table.getSelectedRow();
                    if (row >= 0) {
                        Archive arq = tableModel.getArchiveAt(row);
                        try {
                            // abre edição — o EditFrame atualiza arquivos e tpoo
                            new gerenciadorarquivos.view.EditFrame(arq, listArchive, GerenciatorFileMain.this);
                            // após edição recarrega a tabela
                            refreshList(comboBoxOrder, comboBoxTypeFile);
                        } catch (Exception ex) {
                            ex.printStackTrace();
                        }
                    }
                }
            }
        });

        // Adiciona a tabela dentro de um scroll pane
        JScrollPane scroll = new JScrollPane(table);
        scroll.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
        scroll.setBorder(BorderFactory.createTitledBorder("Mídias"));
        contentPane.add(scroll, BorderLayout.CENTER);

        // Ações dos botões superiores
        btnRefresh.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    refreshList(comboBoxOrder, comboBoxTypeFile);
                } catch (IOException e1) {
                    e1.printStackTrace();
                }
            }
        });

        // Carrega a lista inicial
        refreshList(comboBoxOrder, comboBoxTypeFile);

        // Ação do botão adicionar — abre ChooseFileFrame e depois recarrega a tabela
        btnAdiction.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                gerenciadorarquivos.view.ChooseFileFrame c1 = new gerenciadorarquivos.view.ChooseFileFrame(GerenciatorFileMain.this);
                try {
                    // getChooseFile já salva o .tpoo; só precisamos recarregar tudo na tabela
                    c1.getChooseFile();
                    refreshList(comboBoxOrder, comboBoxTypeFile);
                } catch (IOException e1) {
                    e1.printStackTrace();
                }
            }
        });
    }

    /**
     * Recarrega a lista de arquivos a partir da pasta de metadados (.tpoo),
     * aplica filtros e atualiza a tabela com os itens filtrados.
     *
     * <p>Fluxo resumido:</p>
     * <ol>
     *   <li>Limpa a lista em memória</li>
     *   <li>Carrega todos os arquivos .tpoo e cria objetos Archive correspondentes</li>
     *   <li>Aplica filtros/ordenação via {@link #orderList(List, JComboBox, JComboBox)}</li>
     *   <li>Atualiza o modelo da tabela com os itens resultantes do filtro</li>
     * </ol>
     *
     * @param order combobox que define critério de ordenação
     * @param type combobox que define filtro por tipo de mídia
     * @throws IOException caso a leitura dos arquivos .tpoo falhe
     */
    private void refreshList(JComboBox order, JComboBox type) throws IOException {
        listArchive.clear();

        // Faz com que entre no APPDATA/Local independente do usuário do computador
        String baseDir = System.getProperty("user.home") + File.separator + "AppData" +
                File.separator + "Local" + File.separator + "GerenciadorArquivos";

        File folder = new File(baseDir);
        File[] files = folder.listFiles((directory, nameArchive) -> nameArchive.endsWith(".tpoo"));
        if (files == null) {
            // atualiza tabela vazia
            tableModel.setData(new ArrayList<>());
            return;
        }

        // 1) Carregar tudo: para cada .tpoo lido, criar o objeto apropriado
        for (File arc : files) {
            String line = Files.readString(arc.toPath());
            String[] atributes = line.split(";");

            switch (atributes[0]) {
                case "BOOK": {
                    Book book = new Book(
                        new File(atributes[1]),
                        (int) new File(atributes[1]).length(),
                        atributes[3],
                        Integer.parseInt(atributes[4]),
                        atributes[5],
                        atributes[6]
                    );
                    book.setAuxiliarFile(arc);
                    listArchive.add(book);
                    break;
                }

                case "MOVIE": {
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
                }

                case "SONG": {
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
        }

        // 2) Filtrar e ordenar a lista carregada
        List<Archive> filtrado = orderList(listArchive, order, type);

        // 3) Atualizar a tabela com os itens filtrados
        tableModel.setData(filtrado);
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
    private List<Archive> orderList(List<Archive> listOriginal, JComboBox order, JComboBox type) {
        String categoryText = textCategory.getText();
        Stream<Archive> list = listOriginal.stream();

        // DEBUG: mostra o texto da categoria no console
        System.out.println(categoryText);

        TypeFile tipoSelecionado = (TypeFile) type.getSelectedItem();

        // FILTRO POR TIPO
        if (tipoSelecionado != TypeFile.NOT_AVALIBLE) {
            list = list.filter(m -> m.fileVerificator() == tipoSelecionado);
        }

        // FILTRO POR CATEGORIA (BUSCA PARCIAL, IGNORANDO CASE)
        if (categoryText != null && !categoryText.isEmpty()) {
            list = list.filter(m ->
                m.getCategory() != null && m.getCategory().toLowerCase().contains(categoryText.toLowerCase())
            );
        }

        // ORDENACAO
        if ("ALFABETICO".equalsIgnoreCase(order.getSelectedItem().toString()))
            list = list.sorted(Comparator.comparing(Archive::getTitle, Comparator.nullsFirst(String::compareToIgnoreCase)));

        if ("DURACAO".equalsIgnoreCase(order.getSelectedItem().toString()))
            list = list.sorted(Comparator.comparingInt(Archive::getDuration));

        // CONSUME O STREAM APENAS UMA VEZ e retorna o resultado
        return list.toList();
    }

 // =====================================================
 // Modelo de tabela para exibir Archive
 // =====================================================

 /**
  * Implementação de {@link AbstractTableModel} usada para exibir objetos
  * {@link Archive} em uma {@link javax.swing.JTable}.
  *
  * <p>
  * Esta tabela exibe quatro colunas: <b>Título</b>, <b>Categoria</b>,
  * <b>Duração</b> e <b>Tipo</b>.
  * </p>
  *
  * <p>
  * A lista interna de dados pode ser substituída através do método
  * {@link #setData(List)}, que automaticamente chama
  * {@link #fireTableDataChanged()} para atualizar a JTable vinculada.
  * </p>
  */
 private static class ArchiveTableModel extends AbstractTableModel {

     /** Nome das colunas exibidas na JTable. */
     private final String[] columns = { "Título", "Categoria", "Duração", "Tipo" };

     /** Lista de objetos Archive representados na tabela. */
     private List<Archive> data;

     /**
      * Construtor do modelo que recebe a lista inicial de dados.
      *
      * @param initialData lista inicial de {@link Archive}. Caso seja {@code null},
      *                    a tabela é inicializada vazia.
      */
     public ArchiveTableModel(List<Archive> initialData) {
         setData(initialData);
     }

     /**
      * Atualiza os dados exibidos na tabela substituindo a lista atual.
      *
      * <p>
      * Após atualizar a lista interna, o método
      * {@link #fireTableDataChanged()} é chamado para forçar a JTable
      * a redesenhar todas as linhas.
      * </p>
      *
      * @param newData nova lista de {@link Archive}. Se {@code null}, a tabela fica vazia.
      */
     public void setData(List<Archive> newData) {
         this.data = (newData == null) ? new ArrayList<>() : new ArrayList<>(newData);
         if(newData == null) {
        	 data = new ArrayList<Archive>();
         }else {
        	 data = new ArrayList<Archive>(newData);
         }
         fireTableDataChanged();
     }

     /**
      * Retorna o objeto {@link Archive} correspondente à linha selecionada.
      *
      * @param row índice da linha desejada.
      * @return o {@link Archive} da linha ou {@code null} se o índice for inválido.
      */
     public Archive getArchiveAt(int row) {
         if (row < 0 || row >= data.size()) {
        	 return null;
         }
         return data.get(row);
     }

     /** {@inheritDoc} */
     @Override
     public int getRowCount() {
         return data.size();
     }

     /** {@inheritDoc} */
     @Override
     public int getColumnCount() {
         return columns.length;
     }

     /** {@inheritDoc} */
     @Override
     public String getColumnName(int column) {
         return columns[column];
     }

     /**
      * Retorna o valor exibido em cada célula da tabela.
      *
      * @param rowIndex    número da linha
      * @param columnIndex número da coluna
      * @return o valor correspondente do objeto {@link Archive}
      */
     @Override
     public Object getValueAt(int rowIndex, int columnIndex) {
         Archive a = data.get(rowIndex);

         switch (columnIndex) {
             case 0: return a.getTitle();
             case 1: return a.getCategory();
             case 2: return a.getDuration();
             case 3: return a.fileVerificator();
             default: return null;
         }
     }
 }

}
