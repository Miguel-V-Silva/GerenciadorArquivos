package gerenciadorarquivos.test;

import static org.junit.jupiter.api.Assertions.*;

import java.io.File;

import org.junit.jupiter.api.Test;

import gerenciadorarquivos.model.Book;

/**
 * Testes unitários para {@link Book}, validando extração de metadados
 * de arquivos PDF e EPUB.
 */
class BookTest {

    /**
     * Verifica se os metadados de um arquivo PDF são lidos corretamente.
     *
     * @throws Exception caso ocorra falha na leitura do arquivo
     */
    @Test
    void testGetMetaInfoPdf() throws Exception {
        File f = new File("D:\\Workspace Eclipse\\GerenciadorArquivos\\testfiles\\joyland-Stephen-King.pdf");
        Book b = new Book();

        assertEquals("Joyland", b.getMetaInfo(f)[0]);
        assertEquals("173", b.getMetaInfo(f)[1]);
        assertNull(b.getMetaInfo(f)[2]);
        assertEquals("Stephen King", b.getMetaInfo(f)[3]);
    }

    /**
     * Verifica se os metadados de um arquivo EPUB são lidos corretamente.
     *
     * @throws Exception caso ocorra falha na leitura do arquivo
     */
    @Test
    void testGetMetaInfoEpub() throws Exception {
        File f = new File("D:\\Workspace Eclipse\\GerenciadorArquivos\\testfiles\\Revolucao-Dos-Bichos.epub");
        Book b = new Book();

        assertEquals("A revolução dos Bichos", b.getMetaInfo(f)[0]);
        assertEquals("0", b.getMetaInfo(f)[1]);
        assertNull(b.getMetaInfo(f)[2]);
        assertEquals("George Orwell", b.getMetaInfo(f)[3]);
    }
}
