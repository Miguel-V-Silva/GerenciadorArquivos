package gerenciadorarquivos.test;

import gerenciadorarquivos.model.Archive;

import java.io.File;

/**
 * Stub de {@link Archive} usado exclusivamente para testes.
 * Fornece valores fixos para os metadados e substitui o criador.
 */
class ArchiveStub extends Archive {

    /**
     * Cria o stub com valores fixos de teste.
     *
     * @param f arquivo associado ao stub
     */
    public ArchiveStub(File f) {
        super(f, 10, "Titulo", 5, "Categoria");
    }

    /**
     * Criador usado no stub.
     */
    private String creator = "Criador";

    /**
     * Retorna o criador fixo definido para testes.
     *
     * @return criador
     */
    @Override
    public String getCreator() {
        return creator;
    }

    /**
     * Define o criador no stub. Usado para validar mutabilidade.
     *
     * @param creator novo criador
     */
    @Override
    public void setCreator(String creator) {
        this.creator = creator;
    }

    /**
     * Retorna informações de metadados artificiais para testes.
     *
     * @param archive arquivo do qual extrair os metadados
     * @return array contendo metadados fictícios
     */
    @Override
    public String[] getMetaInfo(File archive) {
        return new String[]{"meta"};
    }
}
