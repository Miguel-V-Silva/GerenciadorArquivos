package gerenciadorarquivos.model;

/**
 * Representa os tipos de arquivos reconhecidos pelo sistema.
 *
 * <p>
 * Este enum é usado para identificar qual categoria um arquivo pertence
 * (livro, filme, música) e também para filtrar a lista exibida na interface.
 * </p>
 *
 * <ul>
 *   <li>{@link #BOOK}  → Arquivos do tipo livro</li>
 *   <li>{@link #MOVIE} → Arquivos do tipo filme</li>
 *   <li>{@link #SONG}  → Arquivos do tipo música</li>
 *   <li>{@link #NOT_AVALIBLE} → Usado quando o tipo não pôde ser identificado</li>
 * </ul>
 *
 * <p>
 * Ele aparece, por exemplo, no ComboBox da interface gráfica para permitir
 * filtrar os arquivos por tipo.
 * </p>
 */
public enum TypeFile {

    /** Arquivo do tipo livro. */
    BOOK,

    /** Arquivo do tipo filme. */
    MOVIE,

    /** Arquivo do tipo música. */
    SONG,

    /**
     * Indica que o tipo não está disponível ou não pôde ser reconhecido.
     * Geralmente usado como "Mostrar todos".
     */
    NOT_AVALIBLE
}
