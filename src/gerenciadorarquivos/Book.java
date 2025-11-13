package gerenciadorarquivos;

import java.io.File;
import java.io.IOException;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDDocumentInformation;

public class Book extends Archive{
	private String author;

	public Book() {
		super();
	}
	
	public Book(File file, int space, String title, int duration, String category, String author) {
		super(file, space, title, duration, category);
		this.author = author;
	}



	public String getAuthor() {
		return author;
	}

	public void setAuthor(String author) {
		this.author = author;
	}
	
	@Override
	public String[] getMetaInfo(File archive) throws IOException {
		String[] metadata = new String[4];
		PDDocument file = PDDocument.load(archive);
		PDDocumentInformation info = file.getDocumentInformation();
		
		metadata[0] = info.getTitle();
		metadata[1] = String.valueOf(file.getNumberOfPages());
		metadata[2] = info.getSubject();
		metadata[3] = info.getAuthor();
		
		return metadata;
	}
}
