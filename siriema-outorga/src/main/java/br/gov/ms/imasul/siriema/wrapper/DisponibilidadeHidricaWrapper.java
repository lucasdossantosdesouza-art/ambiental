package br.gov.ms.imasul.siriema.wrapper;

import br.gov.ms.imasul.siriema.deserializer.GeometryDeserializer;
import br.gov.ms.imasul.siriema.domain.TipoDisponibilidadeHidrica;
import br.gov.ms.imasul.siriema.entity.DeclaracaoUso;
import br.gov.ms.imasul.siriema.entity.MemoriaCalculoCaptacaoSuperficial;
import br.gov.ms.imasul.siriema.entity.Outorga;
import br.gov.ms.imasul.siriema.entity.Pessoa;
import br.gov.ms.imasul.siriema.serializer.GeometrySerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.vividsolutions.jts.geom.Geometry;

import java.util.List;

public class DisponibilidadeHidricaWrapper {

    private String arquivoDrenagem;

    private Double ceperm;

    private Integer idProjecao;

    private Integer declaracaoUso;

    private Integer memoriaCalculo;

    private String geometry;

    private String urlMapQ95;

    private String urlMapQML;

    private Double percentualQ95;

    private Double pencentualtrechoReduzido;

    private Integer outorga;

    private Integer tecnico;

    private List<Integer> declaracoesDoProcesso;

    private TipoDisponibilidadeHidrica tipoDisponibilidadeHidrica;

    public DisponibilidadeHidricaWrapper() {

    }

    public DisponibilidadeHidricaWrapper(String geometry, String arquivoDrenagem, Double ceperm, Integer idProjecao,
                                         Integer declaracaoUso, Double percentualQ95, Integer outorga, Integer tecnico,
                                         List<Integer> declaracoesDoProcesso, Integer memoriaCalculo,
                                         TipoDisponibilidadeHidrica tipoDisponibilidadeHidrica) {
        this.geometry=geometry;
        this.arquivoDrenagem=arquivoDrenagem;
        this.ceperm=ceperm;
        this.idProjecao=idProjecao;
        this.declaracaoUso=declaracaoUso;
        this.percentualQ95=percentualQ95;
        this.outorga=outorga;
        this.tecnico=tecnico;
        this.declaracoesDoProcesso=declaracoesDoProcesso;
        this.memoriaCalculo=memoriaCalculo;
        this.tipoDisponibilidadeHidrica=tipoDisponibilidadeHidrica;
    }

    public DisponibilidadeHidricaWrapper(String geometry, String arquivoDrenagem, Integer idProjecao,
                                         Integer declaracaoUso,
                                         Double percentualQ95, Integer outorga, Integer tecnico,
                                         List<Integer> declaracoesDoProcesso, Integer memoriaCalculo,
                                         TipoDisponibilidadeHidrica tipoDisponibilidadeHidrica, Double pencentualtrechoReduzido) {
        this.geometry=geometry;
        this.arquivoDrenagem=arquivoDrenagem;
        this.idProjecao=idProjecao;
        this.declaracaoUso=declaracaoUso;
        this.percentualQ95=percentualQ95;
        this.outorga=outorga;
        this.tecnico=tecnico;
        this.declaracoesDoProcesso=declaracoesDoProcesso;
        this.memoriaCalculo=memoriaCalculo;
        this.tipoDisponibilidadeHidrica=tipoDisponibilidadeHidrica;
        this.pencentualtrechoReduzido=pencentualtrechoReduzido;
    }

    public String getArquivoDrenagem() {
        return arquivoDrenagem;
    }

    public void setArquivoDrenagem(String arquivoDrenagem) {
        this.arquivoDrenagem = arquivoDrenagem;
    }

    public Integer getIdProjecao() {
        return idProjecao;
    }

    public void setIdProjecao(Integer idProjecao) {
        this.idProjecao = idProjecao;
    }

    public Integer getDeclaracaoUso() {
        return declaracaoUso;
    }

    public void setDeclaracaoUso(Integer declaracaoUso) {
        this.declaracaoUso = declaracaoUso;
    }


    public Double getPercentualQ95() {
        return percentualQ95;
    }

    public void setPercentualQ95(Double percentualQ95) {
        this.percentualQ95 = percentualQ95;
    }

    public Integer getOutorga() {
        return outorga;
    }

    public void setOutorga(Integer outorga) {
        this.outorga = outorga;
    }

    public Integer getTecnico() {
        return tecnico;
    }

    public void setTecnico(Integer tecnico) {
        this.tecnico = tecnico;
    }

    public List<Integer> getDeclaracoesDoProcesso() {
        return declaracoesDoProcesso;
    }

    public void setDeclaracoesDoProcesso(List<Integer> declaracoesDoProcesso) {
        this.declaracoesDoProcesso = declaracoesDoProcesso;
    }

    public Double getCeperm() {
        return ceperm;
    }

    public void setCeperm(Double ceperm) {
        this.ceperm = ceperm;
    }

    public Integer getMemoriaCalculo() {
        return memoriaCalculo;
    }

    public void setMemoriaCalculo(Integer memoriaCalculo) {
        this.memoriaCalculo = memoriaCalculo;
    }

    public String getGeometry() {
        return geometry;
    }

    public void setGeometry(String geometry) {
        this.geometry = geometry;
    }

    public TipoDisponibilidadeHidrica getTipoDisponibilidadeHidrica() {
        return tipoDisponibilidadeHidrica;
    }

    public void setTipoDisponibilidadeHidrica(TipoDisponibilidadeHidrica tipoDisponibilidadeHidrica) {
        this.tipoDisponibilidadeHidrica = tipoDisponibilidadeHidrica;
    }

    public Double getPencentualtrechoReduzido() {
        return pencentualtrechoReduzido;
    }

    public void setPencentualtrechoReduzido(Double pencentualtrechoReduzido) {
        this.pencentualtrechoReduzido = pencentualtrechoReduzido;
    }

    public String getUrlMapQ95() {
        return urlMapQ95;
    }

    public void setUrlMapQ95(String urlMapQ95) {
        this.urlMapQ95 = urlMapQ95;
    }

    public String getUrlMapQML() {
        return urlMapQML;
    }

    public void setUrlMapQML(String urlMapQML) {
        this.urlMapQML = urlMapQML;
    }
}
