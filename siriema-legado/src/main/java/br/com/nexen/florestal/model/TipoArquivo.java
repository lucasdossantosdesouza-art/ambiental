package br.com.nexen.florestal.model;

import org.apache.commons.lang.ObjectUtils;
import org.apache.commons.lang.builder.HashCodeBuilder;
import javax.persistence.*;
import javax.validation.constraints.Pattern;
import java.io.Serializable;

/**
 * Entidade que representa os Tipos de Arquivo a serem entregues como Documentos pelo ÓRGÃO AMBIENTAL quando no cadastro de uma Pessoa, um Imóvel, um Empreendimento ou um Processo
 */
@Entity
@Table(name = "f_TipoArquivo")
public class TipoArquivo implements Serializable {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	protected Integer id;

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	/**
	 * Nome do Tipo de Arquivo;
	 */
	private String nome;
		
	/**
	 * Extensão que corresponde ao tipo de arquivo
	 */
	@Pattern(regexp="[\\w]{0,25}" ,message="Extensão invalida. A extensão do arquivo não pode conter os seguintes caracteres: . / ? < > \\ : * | ")
	private String extensao;
		
	/**
	 * 
	 */
	public String getNome() {
		return this.nome;
	}

	/**
	 * 
	 */
	public void setNome(String nome) {
		this.nome = nome;
	}
		
	/**
	 * 
	 */
	public String getExtensao() {
		return this.extensao;
	}

	/**
	 * 
	 */
	public void setExtensao(String extensao) {
		this.extensao = extensao;
	}

	public Integer getId() {
		return this.id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public boolean isPersistent() {
		return (id != null);
	}

	public boolean equalsIgnoreId(TipoArquivo obj) {
		return this.toString().equals(obj.toString());
	}

	@Override
	public boolean equals(Object obj) {
		if (obj == null) {
			return false;
		}

		if (this.getClass() != obj.getClass()) {
			return false;
		}

		TipoArquivo that = (TipoArquivo) obj;
		return (this.isPersistent() && that.isPersistent())
				? ObjectUtils.equals(this.getId(), that.getId())
				: equalsIgnoreId(that);
	}

	@Override
	public int hashCode() {
		if (this.id == null) {
			return HashCodeBuilder.reflectionHashCode(this);
		}
		return id.hashCode();
	}
		
}
		