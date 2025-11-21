package br.gov.ms.imasul.siriema.builder;

import br.gov.ms.imasul.siriema.bo.rule.RegraValidacaoEtapaDadosGerais;
import br.gov.ms.imasul.siriema.bo.rule.RegraValidacaoEtapaDocumentacao;
import br.gov.ms.imasul.siriema.entity.CarConcluido;

public class CriadorMensagemConclusao {

    private CarConcluido carConcluido;
    private RegraValidacaoEtapaDadosGerais regraValidacaoEtapaDadosGerais;
    private RegraValidacaoEtapaDocumentacao regraValidacaoEtapaDocumentacao;



    public CriadorMensagemConclusao(CarConcluido carConcluido) {
        this.carConcluido = carConcluido;
        this.regraValidacaoEtapaDadosGerais = new RegraValidacaoEtapaDadosGerais(carConcluido);
        this.regraValidacaoEtapaDocumentacao = new RegraValidacaoEtapaDocumentacao(carConcluido);
    }

    public StringBuilder build() {

        StringBuilder msgErro = new StringBuilder();

        msgErro.append(regraValidacaoEtapaDadosGerais.execute())
                .append(regraValidacaoEtapaDocumentacao.execute());

        return msgErro;
    }

    public CarConcluido getCarConcluido() {
        return carConcluido;
    }

    public void setCarConcluido(CarConcluido carConcluido) {
        this.carConcluido = carConcluido;
    }
}
