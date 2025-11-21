package br.gov.ms.imasul.siriema.entity;


public enum TipoAssinaturaFiscal {

    FISCAL("Fiscal"),
    REPRESENTANTE_LEGAL("Representante Legal"),
    PROPRIETARIO("Proprietário"),
    CONTATO_DE_OCASIAO("Contato de Ocasião"),
    AUTUADO("Autuado"),
    RESPONSAVEL_PELA_SOLTURA("Responsável Pela Soltura"),
    ADMINISTRADOR_E_FIEL_DEPOSITARIO("Administrador e Fiel Depositário"),
    RECEBEDOR_DA_DOACAO("Recebedor da Doação"),
    PRIMEIRA_TESTEMUNHA("1ª Testemunha"),
    SEGUNDA_TESTEMUNHA("2ª Testemunha");

    private final String valor;

    TipoAssinaturaFiscal(String valor) {
        this.valor = valor;
    }

    public String getValor() {
        return valor;
    }

    public static TipoAssinaturaFiscal recuperaPeloIndice(Integer indice, String tipo,
                                                          String codigo, String campo) {
        if (indice != null) {
            for (TipoAssinaturaFiscal tipoAssinaturaFiscal : TipoAssinaturaFiscal.values()) {
                if (indice.equals(tipoAssinaturaFiscal.ordinal())) {
                    return tipoAssinaturaFiscal;
                }
            }
        }

        throw new RuntimeException("Não foi possível salvar " + tipo.toLowerCase() +
                " [" + codigo + "], pois " + campo + " [" + indice + "] não foi encontrado no SIRIEMA.");
    }

    public static boolean validaTipoRepresentanteTermo(TipoAssinaturaFiscal tipoAssinaturaFiscal){
        switch (tipoAssinaturaFiscal) {
            case REPRESENTANTE_LEGAL:
            case PROPRIETARIO:
            case CONTATO_DE_OCASIAO:
            case AUTUADO:
            case RESPONSAVEL_PELA_SOLTURA:
            case RECEBEDOR_DA_DOACAO:
            case ADMINISTRADOR_E_FIEL_DEPOSITARIO: return true;
            default: return false;
        }
    }

    public static boolean validaTipoRepresentante(TipoAssinaturaFiscal tipoAssinaturaFiscal){
        switch (tipoAssinaturaFiscal) {
            case REPRESENTANTE_LEGAL:
            case PROPRIETARIO:
            case CONTATO_DE_OCASIAO:
            case AUTUADO: return true;
            default: return false;
        }
    }
}
