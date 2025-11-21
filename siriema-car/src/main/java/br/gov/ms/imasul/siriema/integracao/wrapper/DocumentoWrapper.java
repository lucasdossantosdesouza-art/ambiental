package br.gov.ms.imasul.siriema.integracao.wrapper;

import java.io.Serializable;
import java.util.List;

import br.gov.ms.imasul.siriema.domain.TipoRelacaoPosse;
import br.gov.ms.imasul.siriema.integracao.wrapper.enums.TipoDocConcessionarioEnum;
import br.gov.ms.imasul.siriema.integracao.wrapper.enums.TipoDocumentoPosseEnum;
import br.gov.ms.imasul.siriema.integracao.wrapper.enums.TipoDocumentoPropriedadeEnum;

public class DocumentoWrapper implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	public DocumentoWrapper(TipoRelacaoPosse tipo, String denominacao,
			Double area, List<String> proprietariosPosseirosConcessionarios,
			TipoDocumentoPropriedadeEnum tipoDocumentoPropriedade,
			TipoDocumentoPosseEnum tipoDocumentoPosse,
			TipoDocConcessionarioEnum tipoDocumentoConcessao,
			DetalheDocPropWrapper detalheDocumentoPropriedade,
			DetalheDocPosseWrapper detalheDocumentoPosse, String ccir,
			String certificacaoIncra, ReservaLegalWrapper reservaLegal) {
		super();
		this.tipo = tipo;
		this.denominacao = denominacao;
		this.area = area;
		this.proprietariosPosseirosConcessionarios = proprietariosPosseirosConcessionarios;
		this.tipoDocumentoPropriedade = tipoDocumentoPropriedade;
		this.tipoDocumentoPosse = tipoDocumentoPosse;
		this.tipoDocumentoConcessao = tipoDocumentoConcessao;
		this.detalheDocumentoPropriedade = detalheDocumentoPropriedade;
		this.detalheDocumentoPosse = detalheDocumentoPosse;
		this.ccir = ccir;
		this.certificacaoIncra = certificacaoIncra;
		this.reservaLegal = reservaLegal;
	}

	public DocumentoWrapper() {
	}

	private TipoRelacaoPosse tipo;
	
	private String denominacao;
	
	private Double area;
	
	private List<String> proprietariosPosseirosConcessionarios;
	
	private TipoDocumentoPropriedadeEnum tipoDocumentoPropriedade;
	
	private TipoDocumentoPosseEnum tipoDocumentoPosse;
	
	private TipoDocConcessionarioEnum tipoDocumentoConcessao;
	
	private DetalheDocPropWrapper detalheDocumentoPropriedade;
	
	private DetalheDocPosseWrapper detalheDocumentoPosse;
	
	private String ccir;
	
	private String certificacaoIncra;
	
	private ReservaLegalWrapper reservaLegal;

	public TipoRelacaoPosse getTipo() {
		return tipo;
	}

	public void setTipo(TipoRelacaoPosse tipo) {
		this.tipo = tipo;
	}

	public String getDenominacao() {
		return denominacao;
	}

	public void setDenominacao(String denominacao) {
		this.denominacao = denominacao;
	}

	public Double getArea() {
		return area;
	}

	public void setArea(Double area) {
		this.area = area;
	}

	public List<String> getProprietariosPosseirosConcessionarios() {
		return proprietariosPosseirosConcessionarios;
	}

	public void setProprietariosPosseirosConcessionarios(
			List<String> proprietariosPosseirosConcessionarios) {
		this.proprietariosPosseirosConcessionarios = proprietariosPosseirosConcessionarios;
	}

	public TipoDocumentoPropriedadeEnum getTipoDocumentoPropriedade() {
		return tipoDocumentoPropriedade;
	}

	public void setTipoDocumentoPropriedade(
			TipoDocumentoPropriedadeEnum tipoDocumentoPropriedade) {
		this.tipoDocumentoPropriedade = tipoDocumentoPropriedade;
	}

	public TipoDocumentoPosseEnum getTipoDocumentoPosse() {
		return tipoDocumentoPosse;
	}

	public void setTipoDocumentoPosse(TipoDocumentoPosseEnum tipoDocumentoPosse) {
		this.tipoDocumentoPosse = tipoDocumentoPosse;
	}

	public TipoDocConcessionarioEnum getTipoDocumentoConcessao() {
		return tipoDocumentoConcessao;
	}

	public void setTipoDocumentoConcessao(
			TipoDocConcessionarioEnum tipoDocumentoConcessao) {
		this.tipoDocumentoConcessao = tipoDocumentoConcessao;
	}

	public DetalheDocPropWrapper getDetalheDocumentoPropriedade() {
		return detalheDocumentoPropriedade;
	}

	public void setDetalheDocumentoPropriedade(
			DetalheDocPropWrapper detalheDocumentoPropriedade) {
		this.detalheDocumentoPropriedade = detalheDocumentoPropriedade;
	}

	public DetalheDocPosseWrapper getDetalheDocumentoPosse() {
		return detalheDocumentoPosse;
	}

	public void setDetalheDocumentoPosse(
			DetalheDocPosseWrapper detalheDocumentoPosse) {
		this.detalheDocumentoPosse = detalheDocumentoPosse;
	}

	public String getCcir() {
		return ccir;
	}

	public void setCcir(String ccir) {
		this.ccir = ccir;
	}

	public String getCertificacaoIncra() {
		return certificacaoIncra;
	}

	public void setCertificacaoIncra(String certificacaoIncra) {
		this.certificacaoIncra = certificacaoIncra;
	}
	
	public ReservaLegalWrapper getReservaLegal() {
		return reservaLegal;
	}
	
	public void setReservaLegal(ReservaLegalWrapper reservaLegal) {
		this.reservaLegal = reservaLegal;
	}
}
