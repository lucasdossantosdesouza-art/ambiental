package br.gov.ms.imasul.siriema.bo.rule;


import br.gov.ms.imasul.siriema.entity.CAR;
import br.gov.ms.imasul.siriema.entity.CarConcluido;
import br.gov.ms.imasul.siriema.entity.Imovel;

public class RegraValidacaoEtapaDadosGerais extends BaseRegraEtapaConclusao {

    public RegraValidacaoEtapaDadosGerais(CarConcluido carConcluido) {
        super(carConcluido);
    }

    @Override
    public String execute(CAR model) {
        return execute();
    }

    @Override
    public String execute() {
        return validaEtapaDadosGerais();
    }

    private String validaEtapaDadosGerais() {
        StringBuilder msgErro = new StringBuilder();
        CAR model = carConcluido.getModel();

        if (model.getImovel() != null) {
            Imovel imovel = model.getImovel();
            if (verificaValorNuloOuVazio(imovel.getNome()))
                msgErro.append("Nome do Imóvel - Preenchimento obrigatório"
                        + NEWLINE);
            if (verificaValorNuloOuVazio(model.getImovel().getMunicipio()))
                msgErro.append("Município da Sede - Preenchimento obrigatório"
                        + NEWLINE);
            if (verificaValorNuloOuVazio(model.getImovel().getRoteiroAcesso()))
                msgErro.append("Roteiro de Acesso Detalhado - Preenchimento obrigatório"
                        + NEWLINE);
            if (verificaValorNuloOuVazio(model.getImovel().getTipo()))
                msgErro.append("Zona de Localização - Preenchimento obrigatório"
                        + NEWLINE);
            if (verificaValorNuloOuVazio(model.getImovel().getAreaTotal()))
                msgErro.append("Área Total Levantada (ha) - Preenchimento obrigatório"
                        + NEWLINE);
            if (verificaValorNuloOuVazio(model.getImovel()
                    .getAreaTotalDiferenteAnteriorMarco()))
                msgErro.append("A Área Total Levantada do Imóvel era diferente em 22 de Julho de 2008? - Preenchimento obrigatório"
                        + NEWLINE);
            if (model.getImovel().getAreaTotalDiferenteAnteriorMarco() != null
                    && model.getImovel().getAreaTotalDiferenteAnteriorMarco()) {
                if (verificaValorNuloOuVazio(model.getImovel()
                        .getAreaTotalAnteriorMarco()))
                    msgErro.append("Área Total do Imóvel em 22 de Julho de 2008 (ha) - Preenchimento obrigatório"
                            + NEWLINE);
            }
            if (verificaValorNuloOuVazio(model.getImovel()
                    .getDestinacaoServicoPublico()))
                msgErro.append("O Imóvel é destinado a abastecimento público, geração de energia ou tratamento de esgoto? - Preenchimento obrigatório"
                        + NEWLINE);
            if (verificaValorNuloOuVazio(model.getImovel()
                    .getLoteReformaAgraria()))
                msgErro.append("O Imóvel é um lote de assentamento de reforma agrária? - Preenchimento obrigatório"
                        + NEWLINE);
            if (model.getImovel().getLoteReformaAgraria() != null
                    && model.getImovel().getLoteReformaAgraria()) {
                if (verificaValorNuloOuVazio(model.getImovel()
                        .getOrgaoAssentamento()))
                    msgErro.append("Órgão do assentamento - Preenchimento obrigatório"
                            + NEWLINE);
                if (verificaValorNuloOuVazio(model.getImovel()
                        .getNomeAssentamento()))
                    msgErro.append("Nome do assentamento - Preenchimento obrigatório"
                            + NEWLINE);
                if (verificaValorNuloOuVazio(model.getImovel()
                        .getNumeroLotesAssentamento()))
                    msgErro.append("Número de Lotes - Preenchimento obrigatório"
                            + NEWLINE);
            }
        }

        return msgErro.toString();
    }
}
