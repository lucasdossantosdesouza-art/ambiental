package br.gov.ms.imasul.siriema.entity;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.persistence.*;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlRootElement;

import br.gov.ms.imasul.siriema.domain.CategoriaProcessoAdministrativo;
import br.gov.ms.imasul.siriema.domain.SituacaoOficioMinisterioPublico;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;

@DiscriminatorValue(value = "ofcmp")
@XmlRootElement
@XmlAccessorType(XmlAccessType.FIELD)
public class OficioMinisterioPublico extends ProcessoAdministrativo implements Serializable{

    private static final long serialVersionUID = 1L;
    private String descricao;
    private String numeroOficio;
	private String arquivoResposta;
	private Integer diasPrazoFinalDeResposta;

	@JoinColumn(name = "requerente")
	@ManyToOne
	private Pessoa requerente;

	@Enumerated(EnumType.ORDINAL)
	@Column(name = "situacaoOficioMinisterioPublico_id")
	private SituacaoOficioMinisterioPublico situacaoOficio;

	@Transient
	private List<DocumentoOficioMinisterioPublico> documentos;

	@Temporal(TemporalType.TIMESTAMP)
	private Date dataEdicao;

	@Temporal(TemporalType.TIMESTAMP)
	private Date dataPrazoDilacao;

	@Temporal(TemporalType.TIMESTAMP)
	private Date dataPrazoFinalOriginal;

	@Temporal(TemporalType.TIMESTAMP)
	private Date dataAprovacao;

	@JoinColumn(name = "tecnicoAprovacao")
	@ManyToOne
	@JsonDeserialize
	private Pessoa tecnicoAprovacao;

	@OneToMany(mappedBy = "oficioMinisterioPublico", cascade = {CascadeType.PERSIST, CascadeType.REMOVE, CascadeType.MERGE })
	@JsonDeserialize
	private List<Diligencia> diligencias = new ArrayList<>();

	@OneToMany(mappedBy = "oficioMinisterioPublico", cascade = {CascadeType.PERSIST, CascadeType.REMOVE, CascadeType.MERGE })
	@JsonDeserialize
	private List<OficioMinisterioPublicoPrazoDilacao> oficioMinisterioPublicoPrazosDilacoes;

    public OficioMinisterioPublico(){
        super();
        this.setCategoria(CategoriaProcessoAdministrativo.OFICIO_MP);
        this.documentos = new ArrayList<>();
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    @Override
    public Pessoa getRequerente() {
        return requerente;
    }

    public void setRequerente(Pessoa requerente) {
        this.requerente = requerente;
    }

    public String getNumeroOficio() {
        return numeroOficio;
    }

    public void setNumeroOficio(String numeroOficio) {
        this.numeroOficio = numeroOficio;
    }

    public List<DocumentoOficioMinisterioPublico> getDocumentos() {
        return documentos;
    }

    public void setDocumentos(List<DocumentoOficioMinisterioPublico> documentos) {
        this.documentos = documentos;
    }

    public SituacaoOficioMinisterioPublico getSituacaoOficio() {
        return situacaoOficio;
    }
    
    public void setSituacaoOficio(SituacaoOficioMinisterioPublico situacaoOficio) {
		this.situacaoOficio = situacaoOficio;
	}

	public Date getDataEdicao() {
		return dataEdicao;
	}

	public void setDataEdicao(Date dataEdicao) {
		this.dataEdicao = dataEdicao;
	}

	public String getArquivoResposta() {
		return arquivoResposta;
	}

	public void setArquivoResposta(String arquivoResposta) {
		this.arquivoResposta = arquivoResposta;
	}

	public List<OficioMinisterioPublicoPrazoDilacao> getOficioMinisterioPublicoPrazosDilacoes() {
		return oficioMinisterioPublicoPrazosDilacoes;
	}

	public void setOficioMinisterioPublicoPrazosDilacoes(List<OficioMinisterioPublicoPrazoDilacao> oficioMinisterioPublicoPrazosDilacoes) {
		this.oficioMinisterioPublicoPrazosDilacoes = oficioMinisterioPublicoPrazosDilacoes;
	}

	public Date getDataPrazoDilacao() {
		return dataPrazoDilacao;
	}

	public void setDataPrazoDilacao(Date dataPrazoDilacao) {
		this.dataPrazoDilacao = dataPrazoDilacao;
	}

	public Date getDataPrazoFinalOriginal() {
		return dataPrazoFinalOriginal;
	}

	public void setDataPrazoFinalOriginal(Date dataPrazoFinalOriginal) {
		this.dataPrazoFinalOriginal = dataPrazoFinalOriginal;
	}

	public Integer getDiasPrazoFinalDeResposta() {
		return diasPrazoFinalDeResposta;
	}

	public void setDiasPrazoFinalDeResposta(Integer diasPrazoFinalDeResposta) {
		this.diasPrazoFinalDeResposta = diasPrazoFinalDeResposta;
	}

	@Override
	public boolean equals(Object o) {
		if (this == o) return true;
		if (o == null || getClass() != o.getClass()) return false;
		if (!super.equals(o)) return false;

		OficioMinisterioPublico that = (OficioMinisterioPublico) o;

		if (descricao != null ? !descricao.equals(that.descricao) : that.descricao != null) return false;
		if (numeroOficio != null ? !numeroOficio.equals(that.numeroOficio) : that.numeroOficio != null) return false;
		if (arquivoResposta != null ? !arquivoResposta.equals(that.arquivoResposta) : that.arquivoResposta != null)
			return false;
		if (requerente != null ? !requerente.equals(that.requerente) : that.requerente != null) return false;
		if (situacaoOficio != that.situacaoOficio) return false;
		return documentos != null ? documentos.equals(that.documentos) : that.documentos == null;
	}

	@Override
	public int hashCode() {
		int result = super.hashCode();
		result = 31 * result + (descricao != null ? descricao.hashCode() : 0);
		result = 31 * result + (numeroOficio != null ? numeroOficio.hashCode() : 0);
		result = 31 * result + (arquivoResposta != null ? arquivoResposta.hashCode() : 0);
		result = 31 * result + (requerente != null ? requerente.hashCode() : 0);
		result = 31 * result + (situacaoOficio != null ? situacaoOficio.hashCode() : 0);
		result = 31 * result + (documentos != null ? documentos.hashCode() : 0);
		return result;
	}



	public Pessoa getTecnicoAprovacao() {
		return tecnicoAprovacao;
	}

	public void setTecnicoAprovacao(Pessoa tecnicoAprovacao) {
		this.tecnicoAprovacao = tecnicoAprovacao;
	}

	public Date getDataAprovacao() {
		return dataAprovacao;
	}

	public void setDataAprovacao(Date dataAprovacao) {
		this.dataAprovacao = dataAprovacao;
	}

	public List<Diligencia> getDiligencias() {
		return diligencias;
	}

	public void setDiligencias(List<Diligencia> diligencias) {
		this.diligencias = diligencias;
	}
}
