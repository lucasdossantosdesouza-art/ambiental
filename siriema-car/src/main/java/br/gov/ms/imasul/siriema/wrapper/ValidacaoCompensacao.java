package br.gov.ms.imasul.siriema.wrapper;

import br.gov.ms.imasul.siriema.domain.TipoAlternativaCompensacaoCar;
import br.gov.ms.imasul.siriema.domain.TipoTemporariedadeTCRAE;
import br.gov.ms.imasul.siriema.entity.AlternativaCompensacaoCar;
import br.gov.ms.imasul.siriema.entity.CAR;
import br.gov.ms.imasul.siriema.entity.TcraeCar;

import java.util.List;

public class ValidacaoCompensacao {

    private CAR carCompensacao;
    private TcraeCar tcraeCarCompensacao;
    private TipoAlternativaCompensacaoCar tipoAlternativaCompensacaoCar;
    private AlternativaCompensacaoCar alternativaCompensacaoCar;
    private TipoTemporariedadeTCRAE temporariedadeCarCompesadoTCRAE;
    private List<AlternativaCompensacaoCar> alternativasCompensacaoCar;

    public ValidacaoCompensacao(TcraeCar tcraeCarCompensacao, TipoAlternativaCompensacaoCar tipoAlternativaCompensacaoCar,
                                AlternativaCompensacaoCar alternativaCompensacaoCar,
                                List<AlternativaCompensacaoCar> alternativasCompensacaoCar,
                                TipoTemporariedadeTCRAE temporariedadeCarCompesadoTCRAE) {
        this.tcraeCarCompensacao = tcraeCarCompensacao;
        this.tipoAlternativaCompensacaoCar = tipoAlternativaCompensacaoCar;
        this.alternativaCompensacaoCar = alternativaCompensacaoCar;
        this.alternativasCompensacaoCar = alternativasCompensacaoCar;
        this.temporariedadeCarCompesadoTCRAE = temporariedadeCarCompesadoTCRAE;
    }

    public CAR getCarCompensacao() {
        return carCompensacao;
    }

    public void setCarCompensacao(CAR carCompensacao) {
        this.carCompensacao = carCompensacao;
    }

    public TcraeCar getTcraeCarCompensacao() {
        return tcraeCarCompensacao;
    }

    public void setTcraeCarCompensacao(TcraeCar tcraeCarCompensacao) {
        this.tcraeCarCompensacao = tcraeCarCompensacao;
    }

    public TipoAlternativaCompensacaoCar getTipoAlternativaCompensacaoCar() {
        return tipoAlternativaCompensacaoCar;
    }

    public void setTipoAlternativaCompensacaoCar(TipoAlternativaCompensacaoCar tipoAlternativaCompensacaoCar) {
        this.tipoAlternativaCompensacaoCar = tipoAlternativaCompensacaoCar;
    }

    public AlternativaCompensacaoCar getAlternativaCompensacaoCar() {
        return alternativaCompensacaoCar;
    }

    public void setAlternativaCompensacaoCar(AlternativaCompensacaoCar alternativaCompensacaoCar) {
        this.alternativaCompensacaoCar = alternativaCompensacaoCar;
    }

    public TipoTemporariedadeTCRAE getTemporariedadeCarCompesadoTCRAE() {
        return temporariedadeCarCompesadoTCRAE;
    }

    public void setTemporariedadeCarCompesadoTCRAE(TipoTemporariedadeTCRAE temporariedadeCarCompesadoTCRAE) {
        this.temporariedadeCarCompesadoTCRAE = temporariedadeCarCompesadoTCRAE;
    }

    public List<AlternativaCompensacaoCar> getAlternativasCompensacaoCar() {
        return alternativasCompensacaoCar;
    }

    public void setAlternativasCompensacaoCar(List<AlternativaCompensacaoCar> alternativasCompensacaoCar) {
        this.alternativasCompensacaoCar = alternativasCompensacaoCar;
    }
}
