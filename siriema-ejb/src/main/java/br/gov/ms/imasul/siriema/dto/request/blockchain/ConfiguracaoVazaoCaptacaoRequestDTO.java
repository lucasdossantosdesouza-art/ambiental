package br.gov.ms.imasul.siriema.dto.request.blockchain;

import java.util.ArrayList;
import java.util.List;
import javax.persistence.Column;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import br.gov.ms.imasul.siriema.domain.UnidadeVazao;

public class ConfiguracaoVazaoCaptacaoRequestDTO {

	private Integer id;
	
	private Integer anoInicio;
		
	private Integer anoFim;
		
	private Double capacidade;
	
	private Double vazaoMedia;
	
	private Integer horasDia;
		
	private Integer diaMes;
		
	private Integer minutosDia;

	@Column(name = "unidadeVazaoCaptacao_id")
	@Enumerated(EnumType.ORDINAL)
	public UnidadeVazao unidadeVazaoCaptacao;
				
	private List<ConfiguracaoVazaoCaptacaoMesesAnoRequestDTO> configuracaoVazaoCaptacaoMesesAnos = new ArrayList<ConfiguracaoVazaoCaptacaoMesesAnoRequestDTO>();


	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public Integer getAnoInicio() {
		return anoInicio;
	}

	public void setAnoInicio(Integer anoInicio) {
		this.anoInicio = anoInicio;
	}

	public Integer getAnoFim() {
		return anoFim;
	}

	public void setAnoFim(Integer anoFim) {
		this.anoFim = anoFim;
	}

	public Double getCapacidade() {
		return capacidade;
	}

	public void setCapacidade(Double capacidade) {
		this.capacidade = capacidade;
	}

	public Double getVazaoMedia() {
		return vazaoMedia;
	}

	public void setVazaoMedia(Double vazaoMedia) {
		this.vazaoMedia = vazaoMedia;
	}

	public Integer getHorasDia() {
		return horasDia;
	}

	public void setHorasDia(Integer horasDia) {
		this.horasDia = horasDia;
	}

	public Integer getDiaMes() {
		return diaMes;
	}

	public void setDiaMes(Integer diaMes) {
		this.diaMes = diaMes;
	}

	public Integer getMinutosDia() {
		return minutosDia;
	}

	public void setMinutosDia(Integer minutosDia) {
		this.minutosDia = minutosDia;
	}

	public UnidadeVazao getUnidadeVazaoCaptacao() {
		return unidadeVazaoCaptacao;
	}

	public void setUnidadeVazaoCaptacao(UnidadeVazao unidadeVazaoCaptacao) {
		this.unidadeVazaoCaptacao = unidadeVazaoCaptacao;
	}

	public List<ConfiguracaoVazaoCaptacaoMesesAnoRequestDTO> getConfiguracaoVazaoCaptacaoMesesAnos() {
		return configuracaoVazaoCaptacaoMesesAnos;
	}

	public void setConfiguracaoVazaoCaptacaoMesesAnos(List<ConfiguracaoVazaoCaptacaoMesesAnoRequestDTO> configuracaoVazaoCaptacaoMesesAnos) {
		this.configuracaoVazaoCaptacaoMesesAnos = configuracaoVazaoCaptacaoMesesAnos;
	}
}