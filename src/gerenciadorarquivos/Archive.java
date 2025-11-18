package gerenciadorarquivos;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;

public abstract class Archive {

	private File file;
	protected int size;
	protected String title;
	protected int duration;
	protected String category;
	protected File auxiliarFile;
	
	public Archive() {
	}
	
	public Archive(File file, int size, String title, int duration, String category) {
		this.file = file;
		this.size = size;
		this.title = title;
		this.duration = duration;
		this.category = category;
	}

	public Archive(File file, int size, String title, int duration, String category, File auxuliarFile) {
		this.file = file;
		this.size = size;
		this.title = title;
		this.duration = duration;
		this.category = category;
		this.auxiliarFile = auxuliarFile;
	}

	public File getFile() {
		return file;
	}

	public void setFile(File file) {
		this.file = file;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public int getDuration() {
		return duration;
	}

	public void setDuration(int duration) {
		this.duration = duration;
	}

	public String getCategory() {
		return category;
	}

	public void setCategory(String category) {
		this.category = category;
	}
	
	public int getSize() {
		return size;
	}

	public void setSize(int size) {
		this.size = size;
	}
	
	public File getAuxiliarFile() {
		return auxiliarFile;
	}

	public void setAuxiliarFile(File auxiliarFile) {
		this.auxiliarFile = auxiliarFile;
	}

	public abstract String[] getMetaInfo(File archive) throws IOException;
	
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
	
	public abstract String getCreator();
	
	public abstract void setCreator(String creator);
	
	public String toTpooFile(String original) {
	    int index = original.lastIndexOf('.');
	    if (index > 0) {
	        original = original.substring(0, index);
	    }
	    return original + ".tpoo";
	}
	
	public TypeFile fileVerificator() throws FileNotFoundException{
		try {
			
			if(file.isFile()) {
				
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
			}
			return TypeFile.NOT_AVALIBLE;
		}catch (Exception e) {
			return TypeFile.NOT_AVALIBLE;
		}
	}
	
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

	public boolean verificExistFile(File file) throws IOException {
		File folder = new File("C:\\Users\\Miguel\\AppData\\Local\\GerenciadorArquivos");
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
