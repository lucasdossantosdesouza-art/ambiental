package br.gov.ms.imasul.siriema.entity;

import br.gov.ms.imasul.siriema.domain.SituacaoProcessoDocumento;
import br.gov.ms.sgi.crud.entity.BaseEntity;

import javax.persistence.*;
import java.util.Date;

/**
 * 
 */
@Entity
@Table(name = "f_ProcessoDocumento")
@AttributeOverride(name = "id", column = @Column(name = "pkProcessoDocumento"))
@NamedQueries({
		@NamedQuery(name="ProcessoDocumento.findAllByProcesso", query="Select pd From ProcessoDocumento pd Where pd.processo = :processo"),
		@NamedQuery(name = "ProcessoDocumento.findAllByIdProcesso", query = "Select pd From ProcessoDocumento pd Where pd.processo.id = :pkProcesso"),
		@NamedQuery(name = "ProcessoDocumento.findAllByProcessoAdministrativoAndExistsDocumentos",
				query = "SELECT pad FROM ProcessoDocumento pad WHERE pad.processo = :processo "
						+ "AND pad.pessoaGRF.id =  :idPessoaGRF "
						+ "AND EXISTS (SELECT d FROM Documento d INNER JOIN ReferenciaDocumento rd ON rd.documento = d "
						+ "WHERE rd.documentoReferente = :documentoReferente AND pad.documento = d)")
})

public class ProcessoDocumento extends BaseEntity {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	/**
	 * Versão digital do documento.
	 */
	private String arquivo;
	
	/**
	 * Processo aonde esta esse documento
	 */
	@ManyToOne(targetEntity = Processo.class)
	@JoinColumn(name = "fkProcesso")
	private Processo processo;

	/**
	 * Documento desse ProcessoDocumento
	 */
	@ManyToOne(targetEntity = Documento.class)
	@JoinColumn(name = "fkDocumento")
	private Documento documento;

	/**
	 * Data de recebimento do documento
	 */
	@Temporal(TemporalType.TIMESTAMP)
	private Date dataRecebimento;

	@Temporal(TemporalType.TIMESTAMP)
	private Date dataCriacao;
	/**
	 * Técnico responsável pelo cadastro do documento
	 */
	@ManyToOne(targetEntity = PessoaFisica.class)
	@JoinColumn(name = "fkTecnico")
	private PessoaFisica tecnico;

	@ManyToOne( targetEntity = Pessoa.class )
	@JoinColumn( name = "fkPessoaGRF" )
	private Pessoa pessoaGRF;

	@Transient
	private boolean docObrigatorio;

	private SituacaoProcessoDocumento status;

	private boolean prioritarioOrdenacao;

//	@Temporal(TemporalType.TIMESTAMP)
//	private Date dataCriacao;

	public ProcessoDocumento() {
//		dataCriacao = new Date();
	}

	/**
	 *
	 */
	public ProcessoDocumento(ProcessoAdministrativo processoAdministrativo, Documento documento) {
		this();
		this.processo = processo;
		this.documento = documento;
	}



	public ProcessoDocumento(String arquivo,
										   Boolean obrigatorio, Documento documento,
										   Processo processo) {
		this();
		this.arquivo = arquivo;
//		this.obrigatorio = obrigatorio;
		this.documento = documento;
		this.processo = processo;
	}

	public String getArquivo() {
		return this.arquivo;
	}

	public void setArquivo(String arquivo) {
		this.arquivo = arquivo;
	}
		
	public Date getDataRecebimento() {
		return this.dataRecebimento;
	}

	public void setDataRecebimento(Date dataRecebimento) {
		this.dataRecebimento = dataRecebimento;
	}
		
	public SituacaoProcessoDocumento getStatus() {
		return this.status;
	}

	public void setStatus(SituacaoProcessoDocumento status) {
		this.status = status;
	}

	public Processo getProcesso() {
		return processo;
	}

	public void setProcesso(Processo processo) {
		this.processo = processo;
	}

	public Documento getDocumento() {
		return documento;
	}

	public void setDocumento(Documento documento) {
		this.documento = documento;
	}

	/**
	 * @return the tecnico
	 */
	public PessoaFisica getTecnico() {
		return tecnico;
	}

	/**
	 * @param tecnico the tecnico to set
	 */
	public void setTecnico(PessoaFisica tecnico) {
		this.tecnico = tecnico;
	}

	public Pessoa getPessoaGRF() {
		return pessoaGRF;
	}

	public void setPessoaGRF(Pessoa pessoaGRF) {
		this.pessoaGRF = pessoaGRF;
	}

	public boolean isDocObrigatorio() {
		return docObrigatorio;
	}

	public void setDocObrigatorio(boolean docObrigatorio) {
		this.docObrigatorio = docObrigatorio;
	}

	public Date getDataCriacao() {
		return dataCriacao;
	}

	public void setDataCriacao(Date dataCriacao) {
		this.dataCriacao = dataCriacao;
	}

	public boolean isPrioritarioOrdenacao() {
		return prioritarioOrdenacao;
	}

	public void setPrioritarioOrdenacao(boolean prioritarioOrdenacao) {
		this.prioritarioOrdenacao = prioritarioOrdenacao;
	}
}
		