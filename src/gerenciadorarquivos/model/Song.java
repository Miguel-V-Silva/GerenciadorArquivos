package gerenciadorarquivos.model;

import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;

/**
 * Representa um arquivo de música MP3 e permite extrair seus metadados.
 *
 * <p>
 * Muitos arquivos MP3 usam o padrão <b>ID3v1</b> para armazenar título, artista,
 * gênero etc. Esse cabeçalho é extremamente simples e sempre fica nos
 * <b>últimos 128 bytes</b> do arquivo.
 * </p>
 *
 * Estrutura do ID3v1 (sempre fixa):
 *
 * <pre>
 * Bytes 0–2      → "TAG" (identificação do cabeçalho)
 * Bytes 3–32     → Título (30 bytes)
 * Bytes 33–62    → Artista (30 bytes)
 * Bytes 63–92    → Álbum (30 bytes)
 * Bytes 93–96    → Ano (4 bytes)
 * Bytes 97–126   → Comentário (30 bytes)
 * Byte 127       → Gênero (1 byte numérico)
 * </pre>
 *
 * <p>
 * O método {@link #getMetaInfo(File)} faz:
 * </p>
 *
 * <ul>
 *   <li>Abre o arquivo com {@link RandomAccessFile}</li>
 *   <li>Move o ponteiro para 128 bytes antes do final (onde fica o ID3v1)</li>
 *   <li>Lê esse bloco em um buffer</li>
 *   <li>Verifica se os 3 primeiros bytes são "TAG"</li>
 *   <li>Extrai título, artista e gênero pelas posições fixas do buffer</li>
 *   <li>Calcula uma duração aproximada assumindo bitrate de 128 kbps</li>
 * </ul>
 *
 * <p>
 * O retorno é um array contendo:
 * </p>
 * <ol>
 *   <li>Título da música</li>
 *   <li>Duração aproximada</li>
 *   <li>Gênero (código numérico ID3v1)</li>
 *   <li>Artista</li>
 * </ol>
 */
public class Song extends Archive {

    /** Nome do artista da música. */
    private String artist;

    /** Construtor padrão. */
    public Song() {
        super();
    }

    /**
     * Construtor completo com arquivo auxiliar.
     */
    public Song(File file, int space, String title, int duration,
                String category, File axFile, String artist) {

        super(file, space, title, duration, category, axFile);
        this.artist = artist;
    }

    /**
     * Construtor sem arquivo auxiliar.
     */
    public Song(File file, int space, String title, int duration,
                String category, String artist) {

        super(file, space, title, duration, category);
        this.artist = artist;
    }

    /** Retorna o nome do artista. */
    public String getArtist() {
        return artist;
    }

    /** Define o nome do artista. */
    public void setArtist(String artist) {
        this.artist = artist;
    }


    /**
     * Lê os metadados de um arquivo MP3.
     *
     * @param archive Arquivo .mp3 a ser analisado.
     * @return Array com título, duração, gênero e artista.
     */
    @Override
    public String[] getMetaInfo(File archive) throws IOException {

        String[] meta = new String[4]; // título, duração, gênero, artista

        // RandomAccessFile permite ler qualquer posição do arquivo
        RandomAccessFile raf = new RandomAccessFile(archive, "r");

        // Pega os ultimos 128 caracteres(cabeçalho TAG)
        if (raf.length() < 128) {
            raf.close();
            return meta;
        }

        // Move o cursor para 128 bytes antes do fim do arquivo
        // Pois ali sempre fica o cabeçalho.
        raf.seek(raf.length() - 128);

        // Buffer de 128 bytes para armazenar o cabeçalho
        byte[] buffer = new byte[128];
        raf.read(buffer);//lê os 128 caracteres
        raf.close();

        // Os primeiros 3 bytes devem ser "TAG"
        if (!(new String(buffer, 0, 3).equals("TAG"))) {
            return meta; // Não tem ID3v1
        }

        // Agora extrai os dados pelas posições fixas do padrão
        String title  = new String(buffer, 3, 30).trim();   // bytes 3–32
        String artist = new String(buffer, 33, 30).trim();  // bytes 33–62
        String genre  = String.valueOf(buffer[127] & 0xFF); // byte 127 (unsigned)

        // Cálculo aproximado da duração:
        // tamanho total do arquivo (bits) dividido pelo bitrate fixo
        long fileSizeBits = archive.length() * 8;
        long bitrate = 128_000; // 128 kbps

        long durationSeconds = fileSizeBits / bitrate;//duração aproximada do dado geral do arquivo

        // Preenche o array de retorno
        meta[0] = title;
        meta[1] = String.valueOf(durationSeconds);
        meta[2] = genre;
        meta[3] = artist;

        return meta;
    }

    /** Retorna o criador (artista) — compatível com Archive. */
    @Override
    public String getCreator() {
        return getArtist();
    }

    /** Define o criador (artista) — compatível com Archive. */
    @Override
    public void setCreator(String creator) {
        setArtist(creator);
    }
}
