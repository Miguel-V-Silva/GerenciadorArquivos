package gerenciadorarquivos.test;

import static org.junit.jupiter.api.Assertions.*;

import java.io.File;

import org.junit.jupiter.api.Test;

import gerenciadorarquivos.model.Movie;

/**
 * Testes unitários para a classe {@link Movie}.
 * Valida a extração de metadados de arquivos MP4.
 */
class MovieTest {

    /**
     * Testa a leitura de metadados quando o arquivo possui informações parciais.
     *
     * @throws Exception caso ocorra erro ao acessar o arquivo
     */
    @Test
    void testGetMetaInfo() throws Exception {
        File f = new File("D:\\Workspace Eclipse\\GerenciadorArquivos\\testfiles\\One Piece Episodio 483.mp4");
        Movie m = new Movie();
        assertNull(m.getMetaInfo(f)[0]);
        assertEquals("24", m.getMetaInfo(f)[1]);
        assertEquals("vide", m.getMetaInfo(f)[2]);
        assertEquals("und", m.getMetaInfo(f)[3]);
    }

    /**
     * Testa a leitura de metadados quando o arquivo não possui tags.
     * Todos os campos devem retornar nulos.
     *
     * @throws Exception caso ocorra erro ao acessar o arquivo
     */
    @Test
    void testGetMetaInfoSemTag() throws Exception {
        File f = new File("D:\\Workspace Eclipse\\GerenciadorArquivos\\testfiles\\One Piece Episodio 483.mp4");
        Movie m = new Movie();
        assertNull(m.getMetaInfo(f)[0]);
        assertNull(m.getMetaInfo(f)[1]);
        assertNull(m.getMetaInfo(f)[2]);
        assertNull(m.getMetaInfo(f)[3]);
    }
}
