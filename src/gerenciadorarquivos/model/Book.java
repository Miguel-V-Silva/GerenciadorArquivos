package gerenciadorarquivos.model;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDDocumentInformation;

import nl.siegmann.epublib.epub.EpubReader;

/**
 * Representa um livro no sistema, podendo ser um arquivo PDF ou EPUB.
 * 
 * <p>Ela herda de {@link Archive} e adiciona o atributo específico
 * de livros: o autor. Também implementa a leitura de metadados de arquivos
 * PDF e EPUB utilizando as bibliotecas PDFBox e EpubLib.</p>
 */
public class Book extends Archive{
	
	/** Autor do livro. */
	private String author;

	/**
	 * Construtor padrão.
	 * <p>Utilizado quando é necessário inicializar o objeto sem
	 * valores definidos inicialmente.</p>
	 */
	public Book() {
		super();
	}
	
	/**
	 * Construtor completo, incluindo arquivo auxiliar (.tpoo).
	 *
	 * @param file Arquivo original do livro.
	 * @param space Tamanho do arquivo em bytes.
	 * @param title Título do livro.
	 * @param duration Número de páginas (ou duração equivalente).
	 * @param category Categoria/gênero literário.
	 * @param axFile Arquivo auxiliar .tpoo.
	 * @param author Autor do livro.
	 */
	public Book(File file, int space, String title, int duration, String category, File axFile, String author ) {
		super(file, space, title, duration, category, axFile);
		this.author = author;
	}
	
	/**
	 * Construtor sem arquivo auxiliar.
	 *
	 * @param file Arquivo original.
	 * @param space Tamanho em bytes.
	 * @param title Título do livro.
	 * @param duration Número de páginas.
	 * @param category Categoria literária.
	 * @param author Autor.
	 */
	public Book(File file, int space, String title, int duration, String category, String author) {
		super(file, space, title, duration, category);
		this.author = author;
	}

	/** 
	 * @return Autor do livro.
	 */
	public String getAuthor() {
		return author;
	}

	/**
	 * Define o autor da mídia.
	 *
	 * @param author Novo autor.
	 * @throws IllegalArgumentException Se estiver vazio.
	 */
	public void setAuthor(String author) {
		if(author.isBlank()) {
			throw new IllegalArgumentException("O titulo do arquivo é nulo");
		}
		this.author = author;
	}
	
	/**
	 * {@inheritDoc}
	 * 
	 * <p>Retorna o autor do livro como criador.</p>
	 */
	@Override
	public String getCreator() {
		return getAuthor();
	}
	
	/**
	 * {@inheritDoc}
	 * 
	 * <p>Define o autor como criador do livro.</p>
	 */
	@Override
	public void setCreator(String creator) {
		setAuthor(creator);
	}
	
	/**
	 * Lê os metadados do arquivo PDF ou EPUB informado.
	 * 
	 * <p>Os metadados retornados seguem a ordem:</p>
	 * <ol>
	 *   <li>Título</li>
	 *   <li>Número de páginas (ou 0 para EPUB)</li>
	 *   <li>Assunto/Categoria</li>
	 *   <li>Autor</li>
	 * </ol>
	 *
	 * @param archive Arquivo PDF ou EPUB.
	 * @return Array contendo metadados ou {@code null} se não for possível ler.
	 * @throws IOException Caso ocorra erro na leitura do arquivo PDF.
	 */
	@Override
	public String[] getMetaInfo(File archive) throws IOException {
		String[] metadata = new String[4];
		
		// Metadados para PDF
		if(archive.getName().endsWith(".pdf")) {
			try (PDDocument file = PDDocument.load(archive)) {
				PDDocumentInformation info = file.getDocumentInformation();
				
				metadata[0] = info.getTitle();//titulo
				metadata[1] = String.valueOf(file.getNumberOfPages());//duração
				metadata[2] = info.getSubject();//categoria
				metadata[3] = info.getAuthor();//autor
				
				file.close();
				return metadata;
			}
		}
		
		// METADADOS PARA EPUB
		if (archive.getName().endsWith(".epub")) {

		    try {
		        EpubReader reader = new EpubReader();
		        nl.siegmann.epublib.domain.Book epubBook = //Como já existe uma classe "Book" para não confundir coloca-se o import aqui
		                reader.readEpub(new FileInputStream(archive));

		        metadata[0] = epubBook.getTitle();

		        if (!epubBook.getMetadata().getSubjects().isEmpty())
		            metadata[2] = epubBook.getMetadata().getSubjects().get(0);

		        if (!epubBook.getMetadata().getAuthors().isEmpty()) {
		            String first = epubBook.getMetadata().getAuthors().get(0).getFirstname();
		            String last  = epubBook.getMetadata().getAuthors().get(0).getLastname();
		            metadata[3] = (first + " " + last).trim();
		        }

		        metadata[1] = "0"; // EPUB não possui número real de páginas

		        return metadata;

		    } catch (Exception e) {
		        e.printStackTrace();
		    }
		}
		
		return null;
	}
	
}
