package br.gov.ms.imasul.siriema.entity;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.persistence.*;

import br.gov.ms.imasul.siriema.wrapper.ProcessoAdministrativoDocumentoWrapper;
import org.apache.commons.lang.builder.HashCodeBuilder;

import com.fasterxml.jackson.annotation.JsonIdentityInfo;
import com.fasterxml.jackson.annotation.ObjectIdGenerators;

import br.gov.ms.imasul.siriema.domain.SituacaoProcessoAdministrativoDocumento;
import br.gov.ms.imasul.siriema.domain.TipoDocumentoComplementar;
import br.gov.ms.sgi.crud.annotation.SQLDate;
import br.gov.ms.sgi.crud.diff.DiffAsValueObject;
import br.gov.ms.sgi.crud.entity.BaseEntity;

/**
 * Entidade que representa os Documentos associados a um Processo Administrativo.
 * @author Rayner Correa
 * @since 15/10/2013
 * @version 1.0
 */
@Entity
@Table(name = "f_ProcessoAdministrativoDocumento")
@NamedQueries({
	@NamedQuery(name = "ProcessoAdministrativoDocumento.findAllByProcessoAdministrativo", query = "Select a1 From ProcessoAdministrativoDocumento a1 Inner Join a1.documento d " +
			"Where a1.processoAdministrativo = :processoAdministrativo AND a1.tipoDocumentoComplementar IS NULL AND (d.codigoDocumento IS NULL OR d.codigoDocumento != 'CANCCAR')"),
	@NamedQuery(name = "ProcessoAdministrativoDocumento.findAllComplementaresByProcessoAdministrativo", query = "Select a1 From ProcessoAdministrativoDocumento a1 Where a1.processoAdministrativo = :processoAdministrativo and a1.tipoDocumentoComplementar = :tipoDocumentoComplementar"),
	@NamedQuery(name = "ProcessoAdministrativoDocumento.findAllDocumentosAnaliseTecnicaByProcesso", query = "Select a1 From ProcessoAdministrativoDocumento a1 Where a1.processoAdministrativo = :processoAdministrativo And a1.anexoAnalise = :anexoAnalise"),
	@NamedQuery(name = "ProcessoAdministrativoDocumento.findAllDocumentosComplementares", query = "Select a1 From ProcessoAdministrativoDocumento a1 Where a1.processoAdministrativo = :processoAdministrativo And a1.tipoDocumentoComplementar is not NULL"),
	@NamedQuery(name = "ProcessoAdministrativoDocumento.findAllByProcessoAdministrativoAndExistsDocumentos",
				query = "SELECT pad FROM ProcessoAdministrativoDocumento pad WHERE pad.processoAdministrativo = :processoAdministrativo AND (pad.anexoClonado IS NULL OR pad.anexoClonado = 0) "
						+ "AND EXISTS (SELECT d FROM Documento d INNER JOIN ReferenciaDocumento rd ON rd.documento = d "
						+ "WHERE rd.documentoReferente IN :documentoReferente AND pad.documento = d) AND pad.tipoDocumentoComplementar IS NULL"),
	@NamedQuery(name = "ProcessoAdministrativoDocumento.findAllByProcessoAdministrativoAndExistsDocumentosAndAnexoClonadoAndAnexoOriginalAlterado",
				query = "SELECT pad FROM ProcessoAdministrativoDocumento pad WHERE pad.processoAdministrativo = :processoAdministrativo AND pad.anexoClonado = :anexoClonado AND pad.anexoOriginalAlterado = :anexoOriginalAlterado "
						+ "AND EXISTS (SELECT d FROM Documento d INNER JOIN ReferenciaDocumento rd ON rd.documento = d "
						+ "WHERE rd.documentoReferente IN :documentoReferente AND pad.documento = d) AND pad.tipoDocumentoComplementar IS NULL"),
	@NamedQuery(name = "ProcessoAdministrativoDocumento.findAllByProcessoAdministrativoAndCodigoDocumentoCANCCAR", query = "Select a1 From ProcessoAdministrativoDocumento a1 Inner Join a1.documento d " +
			"Where a1.processoAdministrativo = :processoAdministrativo AND a1.tipoDocumentoComplementar IS NULL AND d.codigoDocumento = 'CANCCAR'"),
	@NamedQuery(name = "ProcessoAdministrativoDocumento.findAllByProcessoAdministrativoAndDocumento", query = "Select pad From ProcessoAdministrativoDocumento pad Where pad.processoAdministrativo = :processoAdministrativo AND pad.documento = :documento")
})
@JsonIdentityInfo(
		generator = ObjectIdGenerators.PropertyGenerator.class,
		property = "id")
public class ProcessoAdministrativoDocumento extends BaseEntity implements DiffAsValueObject, Comparable<ProcessoAdministrativoDocumento> {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	/**
	 * Documento que comprova a aprovação.
	 */
	private String arquivo;

	private String hashBlockchain;
		
	/**
	 * Descrição do Documento que comprova a aprovação.
	 */
	private String descricao;
	
	/**
	 * Identifica se o Documento é Obrigatório.
	 */
	private Boolean obrigatorio;
	
	/**
	 * Especifica se o anexo é de
	 * analise tecnica ou não
	 */
	private Boolean anexoAnalise;

	/**
	 * Especifica se o anexo foi clonado de outro Processo
	 */
	private Boolean anexoClonado;

	/**
	 * Especifica se o anexo original foi substituido
	 */
	private Boolean anexoOriginalAlterado;

	/**
	 * Data da Analise do Documento pelo Tecnico Responsável pelo Processo
	 */
	@SQLDate(message = "Data da Analise - A data informada não é válida.")
	@Temporal(TemporalType.TIMESTAMP)
	private Date dataAnalise;
	
	/**
	 * Data do Envio do Documento pelo Requerente
	 */
	@SQLDate
	@Temporal(TemporalType.TIMESTAMP)
	private Date dataEnvio;
	
	/**
	 * Entidade que representa os Documentos associados a um Tipo de Empreendimento em um Tipo de Processo.
	 */
	@JoinColumn(name = "documento_id")
	@ManyToOne(targetEntity = Documento.class)
	private Documento documento;
				
	/**
	 * Entidade que representa os processos administrativos ambientais
	 */
	@JoinColumn(name = "processoAdministrativo_id")
	@ManyToOne(targetEntity = ProcessoAdministrativo.class)
	private ProcessoAdministrativo processoAdministrativo;
	
	/**
	 * Situação do Documento do Processo
	 */
	@Column(name = "situacao_id")
	@Enumerated(EnumType.ORDINAL)
	public SituacaoProcessoAdministrativoDocumento situacao;
	
	/**
	 * Tipo de Documento Complementar
	 */
	@Column(name = "tipoDocumentoComplementar_id")
	@Enumerated(EnumType.ORDINAL)
	public TipoDocumentoComplementar tipoDocumentoComplementar;
	
	
	/**
	 * Tecnico Reponsável pela analise do Documento
	 */
	@JoinColumn(name = "tecnicoResponsavelAnalise_id")
	@ManyToOne(targetEntity = PessoaFisica.class)
	private PessoaFisica tecnicoResponsavelAnalise;
	
	/**
	 * Pessoa que submeteu o Documento
	 */
	@JoinColumn(name = "pessoa_id")
	@ManyToOne(targetEntity = Pessoa.class)
	private Pessoa pessoa;


	@Transient
	private boolean isDocProcessoAtual;
	
	/**
	 * 
	 */
	public ProcessoAdministrativoDocumento() {
		situacao = SituacaoProcessoAdministrativoDocumento.ENTREGUE;
	}
	
	/**
	 * 
	 */
	public ProcessoAdministrativoDocumento(ProcessoAdministrativo processoAdministrativo, Documento documento) {
		this();
		this.processoAdministrativo = processoAdministrativo;
		this.documento = documento;
	}

	public ProcessoAdministrativoDocumento(ProcessoAdministrativoDocumentoWrapper processoAdministrativoDocumentoWrapper) {
		this();
		this.processoAdministrativo = processoAdministrativoDocumentoWrapper.getProcessoAdministrativo();
		this.documento = processoAdministrativoDocumentoWrapper.getDocumento();
		this.arquivo = processoAdministrativoDocumentoWrapper.getArquivo();
		this.dataEnvio = processoAdministrativoDocumentoWrapper.getDataCriacao();
		this.pessoa = processoAdministrativoDocumentoWrapper.getPessoa();
	}

	

	public ProcessoAdministrativoDocumento(String arquivo,
			Boolean obrigatorio, Documento documento,
			ProcessoAdministrativo processoAdministrativo) {
		this();
		this.arquivo = arquivo;
		this.obrigatorio = obrigatorio;
		this.documento = documento;
		this.processoAdministrativo = processoAdministrativo;
	}

	/**
	 * 
	 */
	public String getArquivo() {
		return this.arquivo;
	}

	/**
	 * 
	 */
	public void setArquivo(String arquivo) {
		this.arquivo = arquivo;
	}
		
	/**
	 * 
	 */
	public String getDescricao() {
		return this.descricao;
	}

	/**
	 * 
	 */
	public void setDescricao(String descricao) {
		this.descricao = descricao;
	}
		
	/**
	 * 
	 */
	public Documento getDocumento() {
		return this.documento;
	}

	/**
	 * 
	 */
	public void setDocumento(Documento documento) {
		this.documento = documento;
	}
					
	/**
	 * 
	 */
	public ProcessoAdministrativo getProcessoAdministrativo() {
		return this.processoAdministrativo;
	}

	/**
	 * 
	 */
	public void setProcessoAdministrativo(ProcessoAdministrativo processoAdministrativo) {
		this.processoAdministrativo = processoAdministrativo;
	}
					
	public Boolean getObrigatorio() {
		return obrigatorio;
	}

	public void setObrigatorio(Boolean obrigatorio) {
		this.obrigatorio = obrigatorio;
	}
	
	/**
	 * 
	 */
	public SituacaoProcessoAdministrativoDocumento getSituacao() {
		return this.situacao;
	}

	/**
	 * 
	 */
	public void setSituacao(SituacaoProcessoAdministrativoDocumento situacao) {
		this.situacao = situacao;
	}
	
	
	public Date getDataAnalise() {
		return dataAnalise;
	}

	public void setDataAnalise(Date dataAnalise) {
		this.dataAnalise = dataAnalise;
	}
	
	/**
	 * @return the tecnicoResponsavelAnalise
	 */
	public PessoaFisica getTecnicoResponsavelAnalise() {
		return tecnicoResponsavelAnalise;
	}

	/**
	 * @param tecnicoResponsavelAnalise the tecnicoResponsavelAnalise to set
	 */
	public void setTecnicoResponsavelAnalise(PessoaFisica tecnicoResponsavelAnalise) {
		this.tecnicoResponsavelAnalise = tecnicoResponsavelAnalise;
	}

	public Pessoa getPessoa() {
		return pessoa;
	}
	
	public void setPessoa(Pessoa pessoa) {
		this.pessoa = pessoa;
	}
	
	public Boolean getAnexoAnalise() {
		return anexoAnalise;
	}

	public void setAnexoAnalise(Boolean anexoAnalise) {
		this.anexoAnalise = anexoAnalise;
	}
	
	public TipoDocumentoComplementar getTipoDocumentoComplementar() {
		return tipoDocumentoComplementar;
	}

	public void setTipoDocumentoComplementar(
			TipoDocumentoComplementar tipoDocumentoComplementar) {
		this.tipoDocumentoComplementar = tipoDocumentoComplementar;
	}

	public Date getDataEnvio() {
		return dataEnvio;
	}

	public void setDataEnvio(Date dataEnvio) {
		this.dataEnvio = dataEnvio;
	}

	public Boolean getAnexoClonado() {
		return anexoClonado;
	}

	public void setAnexoClonado(Boolean anexoClonado) {
		this.anexoClonado = anexoClonado;
	}

	public Boolean getAnexoOriginalAlterado() {
		return anexoOriginalAlterado;
	}

	public void setAnexoOriginalAlterado(Boolean anexoOriginalAlterado) {
		this.anexoOriginalAlterado = anexoOriginalAlterado;
	}

	public boolean isDocProcessoAtual() {
		return isDocProcessoAtual;
	}

	public void setDocProcessoAtual(boolean docProcessoAtual) {
		isDocProcessoAtual = docProcessoAtual;
	}

	/**
	 * CollectionBuilder pattern
	 */
	public static class CollectionBuilder {
		
		private ProcessoAdministrativo owner;
		private List<Documento> members;
		
		public CollectionBuilder owner(ProcessoAdministrativo owner) {
			this.owner = owner;
			return this;
		}
		
		public CollectionBuilder members(List<Documento> members) {
			this.members = members;
			return this;
		}
		
		public List<ProcessoAdministrativoDocumento> build() {
			List<ProcessoAdministrativoDocumento> list = new ArrayList<ProcessoAdministrativoDocumento>();
			for (Documento member : this.members) {
				list.add(new ProcessoAdministrativoDocumento(owner, member));
			}
			return list;
		}

	}

	/**
	 * @see br.gov.ms.sgi.crud.diff.DiffAsValueObject#diffsum()
	 */
	@Override
	public int diffsum() {
		return new HashCodeBuilder()
					.append(documento)
					.append(arquivo)
					.append(pessoa)
						.toHashCode();
					
	}

	public Object clone() throws CloneNotSupportedException {
		return super.clone();
	}

	@Override
	public int compareTo(ProcessoAdministrativoDocumento processoDoc) {
		if (this.getId() != null && processoDoc.getId() != null){
			if (this.getId() > processoDoc.getId()){
				return -1;
			}else {
				return 1;
			}
		}
		return 0;
	}


	public String getHashBlockchain() {
		return hashBlockchain;
	}

	public void setHashBlockchain(String hashBlockchain) {
		this.hashBlockchain = hashBlockchain;
	}
}
		