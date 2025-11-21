package br.gov.ms.imasul.siriema.entity;

import javax.persistence.Entity;
import javax.persistence.NamedNativeQueries;
import javax.persistence.NamedNativeQuery;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;
import javax.persistence.Transient;

import br.gov.ms.sgi.crud.entity.BaseEntity;

@Entity
@NamedNativeQueries({
    @NamedNativeQuery(name = "Sequencia.sequenciaNotificacaoFiscal", query = "SELECT NEXT VALUE FOR SequenciaNotificacaoFiscal"),
    @NamedNativeQuery(name = "Sequencia.sequenciaTituloDeCotas", query = "SELECT NEXT VALUE FOR sequenciaTituloDeCotas")
}) 
@NamedQueries( {
		@NamedQuery(name = "Sequencia.findByNameAndYear", query = "Select s From Sequencia s Where s.name = :name and s.year = :year"),
		@NamedQuery(name = "Sequencia.findByName", query = "Select s From Sequencia s Where s.name = :name") })
@Table(name="f_Sequencia")
public class Sequencia extends BaseEntity{
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private String name;
	
	private String value;
	
	private String year;
	
	@Transient
	private char padChar;
	
	@Transient
	private int maxChar;

	public Sequencia() {
	}
	
	public Sequencia(String name) {
		super();
		this.name = name;
	}

	public Sequencia(String name, String year) {
		this(name);
		this.year = year;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getValue() {
		return value;
	}

	public void setValue(String value) {
		this.value = value;
	}

	public String getYear() {
		return year;
	}

	public void setYear(String year) {
		this.year = year;
	}

	public char getPadChar() {
		return padChar;
	}

	public void setPadChar(char padChar) {
		this.padChar = padChar;
	}

	public int getMaxChar() {
		return maxChar;
	}

	public void setMaxChar(int maxChar) {
		this.maxChar = maxChar;
	}

	
	
}
