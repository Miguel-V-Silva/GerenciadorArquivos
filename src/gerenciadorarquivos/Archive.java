package gerenciadorarquivos;

import java.io.File;
import java.io.IOException;

public abstract class Archive {

	private File file;
	protected int space;
	protected String title;
	protected int duration;
	protected String category;
	
	public Archive() {
	}
	
	public Archive(File file, int space, String title, int duration, String category) {
		this.file = file;
		this.space = space;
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
	
	public abstract String[] getMetaInfo(File archive) throws IOException;
	
	
	
}
