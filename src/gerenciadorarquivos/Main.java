package gerenciadorarquivos;

import java.io.File;
import java.io.IOException;
import java.util.Scanner;

public class Main {

	public static void main(String[] args) throws IOException {
		/*EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					GerenciatorFileMain gen = new GerenciatorFileMain();
					gen.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
		
		*/
		
		File file = new File("C:\\Users\\miguelvieiro\\Downloads\\trabaio.pdf");
		String path = file.getAbsolutePath().substring(0, file.getAbsolutePath().length() - file.getName().length());
		
		Scanner input = new Scanner(System.in);
		
		System.out.println("Digite o novo nome do arquivo");
		String newName = input.next() + ".pdf";
		System.out.println(path);
		System.out.println(newName);
		File newFile = new File(path + newName);
		System.out.println(newFile.getAbsolutePath());
		boolean a = file.renameTo(newFile);
		System.out.println(a);
		
	}
	
}
