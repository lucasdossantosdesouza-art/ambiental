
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
 * Entidade que representa as Imagens incluídas na Galeria de Fotos da Coleta.
 */
@Entity
@Table(name = "f_ColetaImagem")
@NamedQueries({
	@NamedQuery(name = "ColetaImagem.findAllByColeta", query = "Select a1 From ColetaImagem a1 Where a1.coleta = :coleta")
})
public class ColetaImagem extends BaseEntity {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	
	/**
	 * Arquivo de imagem relacionado à Coleta.
	 */
	private String arquivo;
		
	/**
	 * Data da Imagem.
	 */
	@Temporal(TemporalType.TIMESTAMP)
	private Date dataImagem;
		
	/**
	 * Coleta que a Imagem pertence.
	 */
	@JoinColumn(name = "coleta_id")
	@ManyToOne(targetEntity = Coleta.class)
	private Coleta coleta;
				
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
	public Date getDataImagem() {
		return this.dataImagem;
	}

	/**
	 * 
	 */
	public void setDataImagem(Date dataImagem) {
		this.dataImagem = dataImagem;
	}
		
	/**
	 * 
	 */
	public Coleta getColeta() {
		return this.coleta;
	}

	/**
	 * 
	 */
	public void setColeta(Coleta coleta) {
		this.coleta = coleta;
	}
					
}
		