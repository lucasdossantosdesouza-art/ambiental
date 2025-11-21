
package br.gov.ms.imasul.siriema.entity;

import java.util.Date;

import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

import br.gov.ms.sgi.crud.entity.BaseEntity;

/**
 * Entidade que representa as Imagens incluídas na Galeria do Ponto de Monitoramento.
 */
@Entity
@NamedQueries({
	@NamedQuery(name = "PontoMonitoramentoImagem.findAllByPontoMonitoramento", query = "SELECT a from PontoMonitoramentoImagem a Where a.pontoMonitoramento = :pontoMonitoramento")	
})
@Table(name = "f_PontoMonitoramentoImagem")
public class PontoMonitoramentoImagem extends BaseEntity {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	
	/**
	 * Data de Início do monitoramento solicitado pela Demanda. Armazenada automaticamente pelo sistema na associação da Demanda ao Ponto de Monitoramento.
	 */
	@Temporal(TemporalType.TIMESTAMP)
	private Date dataInclusao;
	
	/**
	 * Arquivo de imagem relacionado ao Ponto de Monitoramento.
	 */
	private String arquivo;
		
	/**
	 * Ponto de Monitoramento que a Imagem pertence.
	 */
	@JoinColumn(name = "pontoMonitoramento_id")
	@ManyToOne(targetEntity = PontoMonitoramento.class)
	private PontoMonitoramento pontoMonitoramento;
				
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
	public Date getDataInclusao() {
		return this.dataInclusao;
	}

	/**
	 * 
	 */
	public void setDataInclusao(Date dataInclusao) {
		this.dataInclusao = dataInclusao;
	}
		
	/**
	 * 
	 */
	public PontoMonitoramento getPontoMonitoramento() {
		return this.pontoMonitoramento;
	}

	/**
	 * 
	 */
	public void setPontoMonitoramento(PontoMonitoramento pontoMonitoramento) {
		this.pontoMonitoramento = pontoMonitoramento;
	}
					
}
		