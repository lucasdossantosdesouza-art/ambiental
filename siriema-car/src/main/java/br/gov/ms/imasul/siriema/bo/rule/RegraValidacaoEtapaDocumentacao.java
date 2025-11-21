package br.gov.ms.imasul.siriema.bo.rule;

import br.gov.ms.imasul.siriema.domain.TipoPessoa;

import br.gov.ms.imasul.siriema.domain.TipoRelacaoPosse;
import br.gov.ms.imasul.siriema.entity.*;

import java.util.List;

public class RegraValidacaoEtapaDocumentacao extends BaseRegraEtapaConclusao {

    public RegraValidacaoEtapaDocumentacao(CarConcluido carConcluido) {
        super(carConcluido);
    }

    @Override
    public String execute(CAR model) {
        return execute();
    }

    @Override
    public String execute() {
        return validaEtapaDocumentacao().toString();
    }

    private StringBuilder validaEtapaDocumentacao() {
        StringBuilder msgErro = new StringBuilder();

        if (carConcluido.getListDocumentoPropriedadeImovel().isEmpty()) {
            msgErro.append("O imóvel deve possuir pelo menos um documento adicionado."
                    + NEWLINE);
        } else {
            for (Pessoa requerente : carConcluido.getInvalidRequerentes()) {
                msgErro.append("O requerente <em>"
                        + requerente.getNomePessoa()
                        + "</em> não está identificado como <em>Proprietário/Posseiro/Concessionário</em> de pelo menos um documento de propriedade na etapa de Documentação."
                        + NEWLINE);
            }
            for (Pessoa procurador : carConcluido.getInvalidProcuradores()) {
                msgErro.append("O procurador <em>"
                        + procurador.getNomePessoa()
                        + "</em> não está identificado como <em>Procurador/Designado/Representante Legal</em> de pelo menos um dos requerentes deste processo."
                        + NEWLINE);
            }

            msgErro.append(validaDocumentosConcessao());
        }

        /*if (carConcluido.getModel().getPossuiTituloCotaReservaLegal() == null) {
            msgErro.append("O Imóvel possui Títulos de Cota de Reserva Legal emitido pelo ÓRGÃO AMBIENTAL no âmbito do Decreto Nº 12.528 de 2008? - Preenchimento obrigatório"
                    + NEWLINE);
        }*/

        msgErro.append(validaDocumentosTituloReservaLegal());

        if (verificaValorNuloOuVazio(carConcluido.getModel().getImovel().getPeriodoReservaLegal())) {
            msgErro.append("A Reserva Legal do Imóvel está submetida à legislação de qual período? - Preenchimento obrigatório"
                    + NEWLINE);
        }

        return msgErro;
    }

    private StringBuilder validaDocumentosTituloReservaLegal() {
        StringBuilder msgErro = new StringBuilder("");

        if (carConcluido.getModel().getPossuiTituloCotaReservaLegal() != null
                && carConcluido.getModel().getPossuiTituloCotaReservaLegal()) {
            if (verificaValorNuloOuVazio(carConcluido.getTituloCotaReservaLegal()
                    .getNumeroTermo()))
                msgErro.append("Número do Termo - Preenchimento obrigatório"
                        + NEWLINE);
            if (verificaValorNuloOuVazio(carConcluido.getTituloCotaReservaLegal()
                    .getDataEmissao()))
                msgErro.append("Data de Emissão - Preenchimento obrigatório"
                        + NEWLINE);
            if (verificaValorNuloOuVazio(carConcluido.getTituloCotaReservaLegal()
                    .getQuantidadeCotas()))
                msgErro.append("Quantidade de Cotas - Preenchimento obrigatório"
                        + NEWLINE);
        }
        return msgErro;
    }

    private StringBuilder validaDocumentosConcessao() {
        StringBuilder msgErro = new StringBuilder("");

        Boolean possuiPessoaJuridica = false;

        if (verificaSePossuiDocumentoConcessao()) {

            List<DocumentoPropriedadePessoa> documentoPropriedadePessoas =
                    searchDocumentosPropriedadePessoa(carConcluido.getListDocumentoPropriedadeImovel());

            possuiPessoaJuridica = verificaSePossuiPessoaJuridica(documentoPropriedadePessoas);

            if (verificaValorNuloOuVazio(documentoPropriedadePessoas)
                    || possuiPessoaJuridica.equals(false)) {
                msgErro.append("Foi identificado que o Imóvel possui uma concessão e por este motivo é necessário que o Proprietário "
                        + "identificado seja uma Pessoa Jurídica" + NEWLINE);
            }
        }

        return msgErro;
    }

    private List<DocumentoPropriedadePessoa> searchDocumentosPropriedadePessoa(List<DocumentoPropriedadeImovel> listDocumentoPropriedadeImovel) {
        for (DocumentoPropriedadeImovel documento : carConcluido.getListDocumentoPropriedadeImovel()) {
            if (documento.getRelacaoPosse().getTipo()
                    .equals(TipoRelacaoPosse.PROPRIEDADE)) {
                return documento.getDocumentoPropriedadePessoas();
            }
        }
        return null;
    }

    private Boolean verificaSePossuiPessoaJuridica(List<DocumentoPropriedadePessoa> documentoPropriedadePessoas) {
        if (documentoPropriedadePessoas == null) {
            return false;
        }
        for (DocumentoPropriedadePessoa pessoa : documentoPropriedadePessoas) {
            if (pessoa.getPessoa().getTipoPessoa()
                    .equals(TipoPessoa.JURIDICA)) {
                return true;
            }
        }
        return false;
    }

    private Boolean verificaSePossuiDocumentoConcessao() {
        for (DocumentoPropriedadeImovel documento : carConcluido.getListDocumentoPropriedadeImovel()) {
            if (documento.getRelacaoPosse().getTipo()
                    .equals(TipoRelacaoPosse.CONCESSAO)) {
                return true;
            }
        }
        return false;
    }
}
