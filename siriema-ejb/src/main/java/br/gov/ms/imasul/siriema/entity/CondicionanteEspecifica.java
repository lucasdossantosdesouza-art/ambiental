package br.gov.ms.imasul.siriema.entity;

import javax.persistence.AttributeOverride;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.Lob;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;

import br.gov.ms.sgi.crud.entity.BaseEntity;

@Entity
@Table(name = "f_condicionanteespecifica")
@AttributeOverride(name = "id", column = @Column(name = "pkCondicionanteEspecifica"))
@NamedQueries({
		@NamedQuery(name = "CondicionanteEspecifica.findByProcesso", query = "Select c From CondicionanteEspecifica c Where c.processo.id = :pkProcesso"),
		@NamedQuery(name = "CondicionanteEspecifica.findByLicenca", query = "Select c From CondicionanteEspecifica c Where c.licenca = :licenca ORDER BY c.numero") 
})
public class CondicionanteEspecifica extends BaseEntity {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * Número da condicionante a ser exibido na licença ambiental..
	 */
	private Integer numero;
	
	/**
	 * Título da condicionate..
	 */
	private String titulo;

	/**
	 * Conteúdo legal da condicionate..
	 */
	@Lob
	private String texto;

	/**
	 * Define o objeto de referencia.
	 */
	@JoinColumn(name = "fklicenca")
	@ManyToOne(targetEntity = Licenca.class)
	private Licenca licenca;
				
	/**
	 * 
	 */
	@JoinColumn(name = "fkprocesso")
	@ManyToOne(targetEntity = Processo.class)
	private Processo processo;

	/**
	 * Técnico que cadastrou a condicionante especifica
	 */
	@ManyToOne(targetEntity = PessoaFisica.class)
	@JoinColumn(name = "fktecnico")
	private PessoaFisica tecnico;

	public Integer getPkCondicionanteEspecifica() {
		return id;
	}

	public void setPkCondicionanteEspecifica(Integer pkCondicionanteEspecifica) {
		this.id = pkCondicionanteEspecifica;
	}

	public Integer getNumero() {
		return numero;
	}

	public void setNumero(Integer numero) {
		this.numero = numero;
	}

	public String getTitulo() {
		return titulo;
	}

	public void setTitulo(String titulo) {
		this.titulo = titulo;
	}

	public String getTexto() {
		return texto;
	}

	public void setTexto(String texto) {
		this.texto = texto;
	}

	public Licenca getLicenca() {
		return licenca;
	}

	public void setLicenca(Licenca licenca) {
		this.licenca = licenca;
	}

	public Processo getProcesso() {
		return processo;
	}

	public void setProcesso(Processo processo) {
		this.processo = processo;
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
	
}