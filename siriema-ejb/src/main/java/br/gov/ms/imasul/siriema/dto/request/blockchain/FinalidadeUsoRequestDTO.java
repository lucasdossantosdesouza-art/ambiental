package br.gov.ms.imasul.siriema.dto.request.blockchain;

import javax.persistence.*;
import br.gov.ms.imasul.siriema.domain.ReusoAgua;

public class FinalidadeUsoRequestDTO {

	private String descricaoTipoTratamento;
	
	private Double dbo;
		
	private Double temperatura;
		
	private Double nitrogenioAmoniacalTotal;
		
	private Double fosforoTotal;
		
	private Double mediaDbo;
		
	private Double mediaNitrogenioAmoniacalTotal;
		
	private Double mediaFosforoTotal;
	
	private Double mediaTemperatura;
	
	@Enumerated(EnumType.ORDINAL)
	private ReusoAgua reusoAgua;

	private Boolean anteriorADataDaResolucaoCERHMSQuarentaEQuatro;


	public String getDescricaoTipoTratamento() {
		return descricaoTipoTratamento;
	}

	public void setDescricaoTipoTratamento(String descricaoTipoTratamento) {
		this.descricaoTipoTratamento = descricaoTipoTratamento;
	}

	public Double getDbo() {
		return dbo;
	}

	public void setDbo(Double dbo) {
		this.dbo = dbo;
	}

	public Double getTemperatura() {
		return temperatura;
	}

	public void setTemperatura(Double temperatura) {
		this.temperatura = temperatura;
	}

	public Double getNitrogenioAmoniacalTotal() {
		return nitrogenioAmoniacalTotal;
	}

	public void setNitrogenioAmoniacalTotal(Double nitrogenioAmoniacalTotal) {
		this.nitrogenioAmoniacalTotal = nitrogenioAmoniacalTotal;
	}

	public Double getFosforoTotal() {
		return fosforoTotal;
	}

	public void setFosforoTotal(Double fosforoTotal) {
		this.fosforoTotal = fosforoTotal;
	}

	public Double getMediaDbo() {
		return mediaDbo;
	}

	public void setMediaDbo(Double mediaDbo) {
		this.mediaDbo = mediaDbo;
	}

	public Double getMediaNitrogenioAmoniacalTotal() {
		return mediaNitrogenioAmoniacalTotal;
	}

	public void setMediaNitrogenioAmoniacalTotal(Double mediaNitrogenioAmoniacalTotal) {
		this.mediaNitrogenioAmoniacalTotal = mediaNitrogenioAmoniacalTotal;
	}

	public Double getMediaFosforoTotal() {
		return mediaFosforoTotal;
	}

	public void setMediaFosforoTotal(Double mediaFosforoTotal) {
		this.mediaFosforoTotal = mediaFosforoTotal;
	}

	public Double getMediaTemperatura() {
		return mediaTemperatura;
	}

	public void setMediaTemperatura(Double mediaTemperatura) {
		this.mediaTemperatura = mediaTemperatura;
	}

	public ReusoAgua getReusoAgua() {
		return reusoAgua;
	}

	public void setReusoAgua(ReusoAgua reusoAgua) {
		this.reusoAgua = reusoAgua;
	}

	public Boolean getAnteriorADataDaResolucaoCERHMSQuarentaEQuatro() {
		return anteriorADataDaResolucaoCERHMSQuarentaEQuatro;
	}

	public void setAnteriorADataDaResolucaoCERHMSQuarentaEQuatro(Boolean anteriorADataDaResolucaoCERHMSQuarentaEQuatro) {
		this.anteriorADataDaResolucaoCERHMSQuarentaEQuatro = anteriorADataDaResolucaoCERHMSQuarentaEQuatro;
	}
}
