package gerenciadorarquivos.test;

import static org.junit.jupiter.api.Assertions.*;

import java.io.File;

import org.junit.jupiter.api.Test;

import gerenciadorarquivos.model.Song;

/**
 * Testes unitários para a classe {@link Song}.
 * Verifica a extração de metadados de arquivos MP3.
 */
class SongTest {

    /**
     * Testa a leitura de metadados quando o arquivo possui tags válidas.
     *
     * @throws Exception caso ocorra falha ao acessar o arquivo
     */
    @Test
    void testGetMetaInfo() throws Exception {
        File f = new File("D:\\Workspace Eclipse\\GerenciadorArquivos\\testfiles\\O Sol Ex.mp3");
        Song s = new Song();
        assertEquals("O Sol", s.getMetaInfo(f)[0]);
        assertEquals("514", s.getMetaInfo(f)[1]);
        assertEquals("13", s.getMetaInfo(f)[2]);
        assertEquals("Vitor Kley", s.getMetaInfo(f)[3]);
    }

    /**
     * Testa a leitura de metadados quando o arquivo não possui tags.
     * Todos os valores retornados devem ser nulos.
     *
     * @throws Exception caso ocorra falha ao acessar o arquivo
     */
    @Test
    void testGetMetaInfoSemTag() throws Exception {
        File f = new File("D:\\Workspace Eclipse\\GerenciadorArquivos\\testfiles\\GYE9H4SMq5E.mp3");
        Song s = new Song();
        assertNull(s.getMetaInfo(f)[0]);
        assertNull(s.getMetaInfo(f)[1]);
        assertNull(s.getMetaInfo(f)[2]);
        assertNull(s.getMetaInfo(f)[3]);
    }
}
