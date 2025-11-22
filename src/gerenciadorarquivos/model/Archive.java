package gerenciadorarquivos.model;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;


/**
 * Classe abstrata base para representar uma mídia no sistema.
 * 
 * <p>Serve como modelo para subclasses como {@link Book}, {@link Movie} ou Song,
 * armazenando informações essenciais de qualquer arquivo de mídia, como: </p>
 * 
 * <ul>
 *   <li>Arquivo original</li>
 *   <li>Tamanho em bytes</li>
 *   <li>Título</li>
 *   <li>Duração</li>
 *   <li>Categoria (gênero)</li>
 *   <li>Arquivo auxiliar .tpoo (metadados)</li>
 * </ul>
 * 
 * <p>Também define métodos abstratos que cada tipo de mídia deve implementar,
 * como o nome do criador e a extração de metadados.</p>
 */
public abstract class Archive {

	private File file;
	protected int size;
	protected String title;
	protected int duration;
	protected String category;
	protected File auxiliarFile;
	
	/**
	 * Construtor padrão. Útil para frameworks e inicializações manuais.
	 */
	public Archive() {
	}
	
	/**
	 * Construtor principal que define os atributos principais da mídia.
	 *
	 * @param file Arquivo original da mídia.
	 * @param size Tamanho do arquivo em bytes.
	 * @param title Título da mídia.
	 * @param duration Duração (em minutos, páginas, etc).
	 * @param category Categoria ou gênero.
	 */
	public Archive(File file, int size, String title, int duration, String category) {
		this.file = file;
		this.size = size;
		this.title = title;
		this.duration = duration;
		this.category = category;
	}

	/**
	 * Construtor incluindo arquivo auxiliar .tpoo.
	 *
	 * @param file Arquivo original.
	 * @param size Tamanho em bytes.
	 * @param title Título.
	 * @param duration Duração.
	 * @param category Categoria.
	 * @param auxuliarFile Arquivo auxiliar contendo metadados.
	 */
	public Archive(File file, int size, String title, int duration, String category, File auxuliarFile) {
		this.file = file;
		this.size = size;
		this.title = title;
		this.duration = duration;
		this.category = category;
		this.auxiliarFile = auxuliarFile;
	}

	/**
	 * Retorna o nome do criador da mídia (autor, diretor, artista, etc.).
	 *
	 * @return nome do criador.
	 */
	public abstract String getCreator();
	
	/**
	 * Define o criador da mídia.
	 *
	 * @param creator Nome do criador.
	 */
	public abstract void setCreator(String creator);
	
	/**
	 * Lê informações de metadados diretamente do arquivo.
	 *
	 * @param archive Arquivo de mídia.
	 * @return Vetor contendo informações do metadado.
	 * @throws IOException caso ocorra falha na leitura.
	 */
	public abstract String[] getMetaInfo(File archive) throws IOException;
	
	/** @return Arquivo original da mídia. */
	public File getFile() {
		return file;
	}

	/**
	 * Define o arquivo original da mídia.
	 *
	 * @param file Arquivo a ser atribuído.
	 * @throws FileNotFoundException Caso o arquivo não exista.
	 */
	public void setFile(File file) throws FileNotFoundException {
		if(!file.isFile()) {
			throw new FileNotFoundException("O arquivo selecionado não existe ou é nulo");
		}
		this.file = file;
	}

	/** @return Título da mídia. */
	public String getTitle() {
		return title;
	}

	/**
	 * Define o título da mídia.
	 *
	 * @param title Novo título.
	 * @throws IllegalArgumentException Se estiver vazio.
	 */
	public void setTitle(String title) {
		if(title.isBlank()) {
			throw new IllegalArgumentException("O titulo do arquivo é nulo");
		}
		this.title = title;
	}

	/** @return Duração da mídia. */
	public int getDuration() {
		return duration;
	}

	/**
	 * Define a duração.
	 *
	 * @param duration Nova duração.
	 * @throws IllegalArgumentException Se for negativa.
	 */
	public void setDuration(int duration) {
		if(duration < 0) {
			throw new IllegalArgumentException("A duração do arquivo precisa ser igual ou maior que 0");
		}
		this.duration = duration;
	}

	/** @return Categoria da mídia. */
	public String getCategory() {
		return category;
	}

	/**
	 * Define categoria da mídia.
	 *
	 * @param category Nova categoria.
	 */
	public void setCategory(String category) {
		if(category.isBlank()) {
			throw new IllegalArgumentException("O titulo do arquivo é nulo");
		}
		this.category = category;
	}
	
	/** @return Tamanho do arquivo. */
	public int getSize() {
		return size;
	}

	/**
	 * Define tamanho do arquivo.
	 *
	 * @param size Novo tamanho.
	 * @throws IllegalArgumentException Se o valor for negativo.
	 */
	public void setSize(int size) {
		if(size < 0) {
			throw new IllegalArgumentException("O tamanho do arquivo precisa ser igual ou maior que 0");
		}
		this.size = size;
	}
	
	/** @return Arquivo auxiliar .tpoo associado. */
	public File getAuxiliarFile() {
		return auxiliarFile;
	}

	/**
	 * Define o arquivo auxiliar .tpoo.
	 *
	 * @param auxiliarFile Arquivo auxiliar.
	 * @throws FileNotFoundException Se o arquivo não existir.
	 */
	public void setAuxiliarFile(File auxiliarFile) throws FileNotFoundException {
		if(!auxiliarFile.isFile()) {
			throw new FileNotFoundException("O arquivo selecionado não existe ou é nulo");
		}
		this.auxiliarFile = auxiliarFile;
	}
	
	/**
	 * Salva o arquivo no formato .tpoo contendo metadados da mídia.
	 *
	 * @throws IOException Caso falhe ao escrever.
	 */
	public void saveTpoo() throws IOException {
		String appData = System.getenv("LOCALAPPDATA");
	    File folder = new File(appData, "GerenciadorArquivos");
	    folder.mkdirs();

	    File file = new File(folder, toTpooFile(this.getFile().getName()));

	    if(verificExistFile(file)) {
	    	throw new IllegalArgumentException("Arquivo já exitente");
	    }
	    
	    try (FileWriter fw = new FileWriter(file)) {
	        fw.write(writeTpoo());
	    }
	    setAuxiliarFile(file);
	}
	
	/**
	 * Converte um nome de arquivo para extensão .tpoo.
	 *
	 * @param original Nome original.
	 * @return Nome convertido.
	 */
	public String toTpooFile(String original) {
	    int index = original.lastIndexOf('.');
	    if (index > 0) {
	        original = original.substring(0, index);
	    }
	    return original + ".tpoo";
	}
	
	/**
	 * Verifica o tipo do arquivo com base na extensão.
	 *
	 * @return Tipo correspondente: BOOK, MOVIE, SONG ou NOT_AVAILABLE.
	 */
	public TypeFile fileVerificator(){
		try {
			
				if(file.getName().toLowerCase().endsWith(".pdf") || file.getName().toLowerCase().endsWith(".epub")) {
					return TypeFile.BOOK;
				}
				
				if(file.getName().toLowerCase().endsWith(".mp4") || file.getName().toLowerCase().endsWith(".mkv")) {
					return TypeFile.MOVIE;
				}
				
				if(file.getName().toLowerCase().endsWith(".mp3")) {
					return TypeFile.SONG;
				}
				
				return TypeFile.NOT_AVALIBLE;

		}catch (Exception e) {
			return TypeFile.NOT_AVALIBLE;
		}
	}
	
	/**
	 * Cria a linha de texto que será salva no arquivo .tpoo.
	 *
	 * @return linha formatada com todos os atributos.
	 * @throws FileNotFoundException Se o arquivo original não existir.
	 */
	public String writeTpoo() throws FileNotFoundException {
		String linha = String.join(";",
                fileVerificator().toString(),
                
                this.getFile().getAbsolutePath(),
                String.valueOf(this.getSize()),
                this.getTitle(),
                String.valueOf(this.getDuration()),
                this.getCategory(),
                this.getCreator()
        );
		return linha;
	}

	/**
	 * Verifica se um arquivo .tpoo já existe dentro da pasta de metadados.
	 *
	 * @param file Arquivo .tpoo a verificar.
	 * @return true se já existir, false caso contrário.
	 * @throws IOException Caso a leitura falhe.
	 */
	public boolean verificExistFile(File file) throws IOException {
		String baseDir = System.getProperty("user.home") + File.separator + "AppData" +
                File.separator + "Local" + File.separator + "GerenciadorArquivos";

        File folder = new File(baseDir);
		File[] files = folder.listFiles((directory, nameArchive) -> nameArchive.endsWith(".tpoo"));
		
		for(File arc : files) {
			if(arc.getPath().equals(file.getPath())) {
				String line = Files.readString(arc.toPath());
				String[] atributes = line.split(";");
				
				if(!atributes[3].equals(file.getAbsolutePath())) {
					arc.delete();
					System.out.println("deletado: "+atributes[3]);
					return false;
				}
				
				return true;
			}
		}
		return false;
	}
}
