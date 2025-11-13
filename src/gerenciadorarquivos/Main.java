package gerenciadorarquivos;

import java.awt.EventQueue;

public class Main {

	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					GerenciatorFileMain frame = new GerenciatorFileMain();
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
		
		
	}
	
}
