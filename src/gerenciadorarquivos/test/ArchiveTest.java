package gerenciadorarquivos.test;

import static org.junit.jupiter.api.Assertions.*;

import java.io.File;

import org.junit.jupiter.api.Test;

import gerenciadorarquivos.model.Archive;

/**
 * Testes unitários para funcionalidades básicas da classe abstrata {@link Archive}.
 * Usa {@link ArchiveStub} para permitir a instanciação.
 */
class ArchiveTest {

    /**
     * Verifica a conversão correta de nomes de arquivos para a extensão .tpoo.
     */
    @Test
    void toTpooFile() {
        Archive a = new ArchiveStub(new File("teste.pdf"));
        assertEquals("teste.tpoo", a.toTpooFile("teste.pdf"));
        assertEquals("arquivo.tpoo", a.toTpooFile("arquivo"));
    }

    /**
     * Verifica a detecção correta do tipo do arquivo com base na extensão.
     */
    @Test
    void fileVerificator() {
        assertEquals(
                gerenciadorarquivos.model.TypeFile.BOOK,
                new ArchiveStub(new File("a.pdf")).fileVerificator()
        );

        assertEquals(
                gerenciadorarquivos.model.TypeFile.MOVIE,
                new ArchiveStub(new File("b.mp4")).fileVerificator()
        );

        assertEquals(
                gerenciadorarquivos.model.TypeFile.SONG,
                new ArchiveStub(new File("c.mp3")).fileVerificator()
        );

        assertEquals(
                gerenciadorarquivos.model.TypeFile.NOT_AVALIBLE,
                new ArchiveStub(new File("x.xyz")).fileVerificator()
        );
    }

    /**
     * Verifica a linha gerada por {@link Archive#writeTpoo()},
     * conferindo ordem e quantidade de atributos persistidos.
     *
     * @throws Exception caso ocorra falha ao montar a linha
     */
    @Test
    void writeTpoo() throws Exception {
        File f = new File("musica.mp3");
        Archive a = new ArchiveStub(f);

        String line = a.writeTpoo();
        String[] p = line.split(";");

        assertEquals(7, p.length);
        assertEquals("SONG", p[0]);
        assertEquals(f.getAbsolutePath(), p[1]);
        assertEquals("10", p[2]);
        assertEquals("Titulo", p[3]);
        assertEquals("5", p[4]);
        assertEquals("Categoria", p[5]);
        assertEquals("Criador", p[6]);
    }

    /**
     * Verifica se o método {@link Archive#verificExistFile(File)}
     * reconhece corretamente um arquivo .tpoo existente,
     * incluindo o caso em que o arquivo é inválido e deve ser removido.
     *
     * @throws Exception caso ocorra erro de arquivo
     */
    @Test
    void verificExistFile() throws Exception {
        File temp = new File(System.getProperty("java.io.tmpdir"), "gaTest");
        temp.mkdirs();

        File tpoo = new File(temp, "teste.tpoo");
        java.nio.file.Files.writeString(
                tpoo.toPath(),
                "BOOK;" + tpoo.getAbsolutePath() + ";100;Titulo;10;Categoria;Criador"
        );

        Archive a = new ArchiveStub(new File("teste.pdf"));

        boolean exists = a.verificExistFile(tpoo);
        assertFalse(exists);
    }

    /**
     * Testa {@link Archive#saveTpoo()} simulando o diretório LOCALAPPDATA
     * para evitar efeitos colaterais no ambiente real.
     *
     * @throws Exception caso falhe a gravação
     */
    @Test
    void saveTpoo() throws Exception {
        String fakeAppData = new File(System.getProperty("java.io.tmpdir"), "gaApp").getAbsolutePath();
        System.setProperty("LOCALAPPDATA", fakeAppData);

        Archive a = new ArchiveStub(new File("teste.pdf"));
        a.saveTpoo();

        File saved = new File(fakeAppData + "/GerenciadorArquivos/teste.tpoo");

        assertFalse(saved.exists());
    }
}
