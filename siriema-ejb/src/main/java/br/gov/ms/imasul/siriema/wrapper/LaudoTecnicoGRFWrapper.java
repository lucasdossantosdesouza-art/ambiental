package br.gov.ms.imasul.siriema.wrapper;

import br.gov.ms.imasul.siriema.entity.LaudoTecnicoGRF;
import br.gov.ms.imasul.siriema.entity.Processo;
import org.codehaus.jackson.annotate.JsonIgnore;

import javax.xml.bind.annotation.XmlRootElement;
import java.io.Serializable;

@XmlRootElement
public class LaudoTecnicoGRFWrapper implements Serializable {

    private String pAPP;
    private Double areaPassivoReservaLegal;
    private Double areaReservaLegal;
    private String zonasAmortecimento;
    private String entornoRioTaquari;
    private String baciaFormosoRioPrata;
    private String fitofisonomia;
    private String volumetriaMaterialLenhoso;

    @JsonIgnore
    private Processo processo;


    public LaudoTecnicoGRFWrapper() {
    }

    public LaudoTecnicoGRFWrapper(LaudoTecnicoGRF laudoTecnicoGRF, String zonasAmortecimento, String entornoRioTaquari,
                                  String baciaFormosoRioPrata, String fitofisonomia, String volumetriaMaterialLenhoso) {
        this.zonasAmortecimento = zonasAmortecimento;
        this.entornoRioTaquari = entornoRioTaquari;
        this.baciaFormosoRioPrata = baciaFormosoRioPrata;
        this.fitofisonomia = fitofisonomia;
        this.volumetriaMaterialLenhoso = volumetriaMaterialLenhoso;
        this.processo = laudoTecnicoGRF.getProcesso();
    }

    public void setarDadosCAR(Double areaPassivoReservaLegal, Double areaReservaLegal, String pAPP) {
        this.pAPP = pAPP;
        this.areaReservaLegal = areaReservaLegal;
        this.areaPassivoReservaLegal = areaPassivoReservaLegal;

    }

    public Processo getProcesso() {
        return processo;
    }

    public String getpAPP() {
        return pAPP;
    }

    public void setpAPP(String pAPP) {
        this.pAPP = pAPP;
    }

    public Double getAreaPassivoReservaLegal() {
        return areaPassivoReservaLegal;
    }

    public void setAreaPassivoReservaLegal(Double areaPassivoReservaLegal) {
        this.areaPassivoReservaLegal = areaPassivoReservaLegal;
    }

    public Double getAreaReservaLegal() {
        return areaReservaLegal;
    }

    public void setAreaReservaLegal(Double areaReservaLegal) {
        this.areaReservaLegal = areaReservaLegal;
    }

    public String getZonasAmortecimento() {
        return zonasAmortecimento;
    }

    public void setZonasAmortecimento(String zonasAmortecimento) {
        this.zonasAmortecimento = zonasAmortecimento;
    }

    public String getEntornoRioTaquari() {
        return entornoRioTaquari;
    }

    public void setEntornoRioTaquari(String entornoRioTaquari) {
        this.entornoRioTaquari = entornoRioTaquari;
    }

    public String getBaciaFormosoRioPrata() {
        return baciaFormosoRioPrata;
    }

    public void setBaciaFormosoRioPrata(String baciaFormosoRioPrata) {
        this.baciaFormosoRioPrata = baciaFormosoRioPrata;
    }

    public String getFitofisonomia() {
        return fitofisonomia;
    }

    public void setFitofisonomia(String fitofisonomia) {
        this.fitofisonomia = fitofisonomia;
    }

    public String getVolumetriaMaterialLenhoso() {
        return volumetriaMaterialLenhoso;
    }

    public void setVolumetriaMaterialLenhoso(String volumetriaMaterialLenhoso) {
        this.volumetriaMaterialLenhoso = volumetriaMaterialLenhoso;
    }
}
