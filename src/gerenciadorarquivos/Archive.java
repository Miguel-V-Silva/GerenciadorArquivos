package gerenciadorarquivos;

import java.io.File;
import java.io.IOException;

public abstract class Archive {

	private File file;
	protected int size;
	protected String title;
	protected int duration;
	protected String category;
	
	public Archive() {
	}
	
	public Archive(File file, int size, String title, int duration, String category) {
		this.file = file;
		this.size = size;
		this.title = title;
		this.duration = duration;
		this.category = category;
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

	public abstract String[] getMetaInfo(File archive) throws IOException;
	
	public abstract void saveTpoo() throws IOException;
	
	public String toTpooFile(String original) {
	    int index = original.lastIndexOf('.');
	    if (index > 0) {
	        original = original.substring(0, index);
	    }
	    return original + ".tpoo";
	}
	
}
