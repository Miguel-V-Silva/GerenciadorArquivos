package gerenciadorarquivos;

import java.io.File;
import java.io.FileWriter;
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
	
	@Override
	public void saveTpoo() throws IOException {
		String appData = System.getenv("LOCALAPPDATA");
	    File folder = new File(appData, "GerenciadorArquivos");
	    folder.mkdirs();

	    File file = new File(folder, toTpooFile(this.getFile().getName()) + ".tpoo");

	    try (FileWriter fw = new FileWriter(file)) {
	        String linha = String.join(";",
	                "BOOK",
	                this.getTitle(),
	                this.getCategory(),
	                String.valueOf(this.getDuration()),
	                this.getAuthor(),
	                this.getFile().getAbsolutePath(),
	                String.valueOf(this.getSize())
	        );

	        fw.write(linha);
	        
	    }
		
	}
}
