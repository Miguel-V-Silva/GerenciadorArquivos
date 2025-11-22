package gerenciadorarquivos.test;

import static org.junit.jupiter.api.Assertions.*;

import java.io.File;

import org.junit.jupiter.api.Test;

import gerenciadorarquivos.model.Song;

class SongTest {

	@Test
	void testGetSetCreator() {
		Song s = new Song();
		s.setCreator("autor");
		assertEquals("autor", s.getCreator());
	}
	
	@Test
	void testGetSetArtist() {
		Song s = new Song();
		s.setArtist("artista");
		assertEquals("artista", s.getArtist());
	}

	@Test
	void testGetMetaInfo() throws Exception {
	    File f = new File("D:\\Workspace Eclipse\\GerenciadorArquivos\\testfiles\\O Sol Ex.mp3");
	    Song s = new Song();
	    assertEquals("O Sol", s.getMetaInfo(f)[0]);
	    assertEquals("514", s.getMetaInfo(f)[1]);
	    assertEquals("13", s.getMetaInfo(f)[2]);
	    assertEquals("Vitor Kley", s.getMetaInfo(f)[3]);
	}
	
	@Test
	void testGetMetaInfoSemTag() throws Exception {
	    File f = new File("D:\\Workspace Eclipse\\GerenciadorArquivos\\testfiles\\GYE9H4SMq5E.mp3");
	    Song s = new Song();
	    assertNull(s.getMetaInfo(f)[0]);
	    assertNull(s.getMetaInfo(f)[1]);
	    assertNull(s.getMetaInfo(f)[2]);
	    assertNull(s.getMetaInfo(f)[3]);
	}

	@Test
	void testSong() {
	    Song s = new Song();
	    assertNull(s.getArtist());
	}
}
