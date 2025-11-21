package gerenciadorarquivos.model;

import java.io.File;
import java.io.IOException;
import java.util.List;

import org.mp4parser.Box;
import org.mp4parser.IsoFile;
import org.mp4parser.boxes.iso14496.part12.HandlerBox;
import org.mp4parser.boxes.iso14496.part12.MediaHeaderBox;
import org.mp4parser.boxes.iso14496.part12.MetaBox;
import org.mp4parser.boxes.iso14496.part12.MovieHeaderBox;
import org.mp4parser.boxes.threegpp.ts26244.TitleBox;
import org.mp4parser.tools.Path;

/**
 * Representa um arquivo de vídeo do tipo MP4, armazenando informações como
 * título, duração, categoria e idioma.
 *
 * <p>Esta classe também é responsável por extrair metadados internos do formato
 * MP4 utilizando a biblioteca MP4Parser.</p>
 *
 * <h2>Sobre o formato MP4</h2>
 * O arquivo MP4 segue o padrão <b>ISO Base Media File Format (ISO/IEC 14496-12)</b>.
 * Ele é construído como uma estrutura hierárquica de <b>boxes</b> (também chamadas
 * "atoms"), onde cada box contém um tipo e um conteúdo.
 *
 * Exemplos de boxes importantes:
 * <ul>
 *   <li><b>moov</b> – Movie Box: contém todos os metadados principais</li>
 *   <li><b>mvhd</b> – Movie Header Box: contém a duração total</li>
 *   <li><b>trak</b> – Track Box: contém informações de cada trilha do vídeo/áudio</li>
 *   <li><b>mdia</b> – Media Box: informações técnicas da mídia</li>
 *   <li><b>mdhd</b> – Media Header Box: contém idioma, duração da track etc.</li>
 *   <li><b>hdlr</b> – Handler Box: indica o tipo da trilha (vídeo, áudio, texto)</li>
 *   <li><b>meta</b> – Metadata Box: pode conter título, autor etc.</li>
 * </ul>
 *
 * As leituras feitas pelo MP4Parser navegam por essas boxes usando caminhos como:
 * <pre>"moov/mvhd"</pre> ou <pre>"moov/trak/mdia/mdhd"</pre>
 *
 */
public class Movie extends Archive {

    /** Idioma da mídia, extraído do MediaHeaderBox. */
    private String language;

    public Movie() {
        super();
    }

    public Movie(File file, int space, String title, int duration,
                 String category, File axFile, String language) {
        super(file, space, title, duration, category, axFile);
        this.language = language;
    }

    public Movie(File file, int space, String title, int duration,
                 String category, String language) {
        super(file, space, title, duration, category);
        this.language = language;
    }

    /** @return idioma registrado no arquivo MP4 */
    public String getLanguage() {
        return language;
    }

    /** Define o idioma da mídia. */
    public void setLanguage(String language) {
        this.language = language;
    }

    /**
     * Obtém os metadados gerais do arquivo.
     * Atualmente, esta classe suporta apenas MP4.
     */
    @Override
    public String[] getMetaInfo(File archive) throws IOException {
        if (archive.getName().toLowerCase().endsWith(".mp4")) {
            return getMetaMp4(archive);
        }
        return null;
    }

    /**
     * Lê metadados internos de um arquivo MP4.
     *
     * <p>Os valores retornados são:</p>
     * <ol>
     *   <li><b>Título</b> (se existir no Meta/TitleBox)</li>
     *   <li><b>Duração</b> em minutos</li>
     *   <li><b>Handler Type</b> (tipo da trilha, ex: "vide" ou "soun")</li>
     *   <li><b>Idioma</b> definido no MediaHeaderBox</li>
     * </ol>
     *
     * @param file arquivo MP4
     * @return array de metadados
     */
    public String[] getMetaMp4(File file) {
        String[] meta = new String[4];

        try {
            IsoFile isoFile = new IsoFile(file.getAbsolutePath());

            // --------------------------------------------------------------
            // 1) Título - TitleBox dentro do MetaBox
            // --------------------------------------------------------------
            List<MetaBox> metaBoxes = isoFile.getBoxes(MetaBox.class);
            if (!metaBoxes.isEmpty()) {
                for (Box box : metaBoxes.get(0).getBoxes()) {
                    if (box instanceof TitleBox) {
                        meta[0] = ((TitleBox) box).getTitle();
                    }
                }
            }

            // --------------------------------------------------------------
            // 2) Duração - vem da MovieHeaderBox (moov/mvhd)
            //    duration / timescale = duração em segundos
            // --------------------------------------------------------------
            MovieHeaderBox mvhd = Path.getPath(isoFile, "moov/mvhd");
            if (mvhd != null) {
                long seconds = mvhd.getDuration() / mvhd.getTimescale();
                meta[1] = String.valueOf(seconds / 60); // minutos
            } else {
                meta[1] = "0";
            }

            // --------------------------------------------------------------
            // 3) Tipo de trilha - definido na HandlerBox (moov/trak/mdia/hdlr)
            //    handler types comuns:
            //      - "vide" → vídeo
            //      - "soun" → áudio
            //      - "text" → legendas
            // --------------------------------------------------------------
            HandlerBox hdlr = Path.getPath(isoFile, "moov/trak/mdia/hdlr");
            if (hdlr != null) {
                meta[2] = hdlr.getHandlerType();
            }

            // --------------------------------------------------------------
            // 4) Idioma - no MediaHeaderBox (moov/trak/mdia/mdhd)
            //    idioma costuma vir no padrão ISO-639-2 (ex: "eng", "por")
            // --------------------------------------------------------------
            MediaHeaderBox mdhd = Path.getPath(isoFile, "moov/trak/mdia/mdhd");
            if (mdhd != null) {
                meta[3] = mdhd.getLanguage();
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return meta;
    }

    @Override
    public String getCreator() {
        return getLanguage();
    }

    @Override
    public void setCreator(String creator) {
        setLanguage(creator);
    }
}
