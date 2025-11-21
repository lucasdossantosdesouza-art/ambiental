package br.gov.ms.imasul.siriema.entity;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.OneToMany;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Transient;

import br.gov.ms.imasul.siriema.domain.EstadoSaudeAnimal;
import br.gov.ms.imasul.siriema.domain.IdadeAnimal;
import br.gov.ms.imasul.siriema.domain.SexoAnimal;
import br.gov.ms.sgi.crud.entity.BaseEntity;

/**
 * Entidade que representa os Animais adminitos no CRAS.
 */
@Entity
@Table(name = "f_Animal")
@NamedQueries({
	@NamedQuery(name = "Animal.findAllByAdmissaoAnimal", query = "Select a1 From Animal a1 Where a1.admissaoAnimal = :admissaoAnimal"),
	@NamedQuery(name = "Animal.findById", query = "Select a1 From Animal a1 Where a1.id = :id"),
	@NamedQuery(name = "Animal.findAllByEspecieAnimal", query = "Select a1 From Animal a1 Where a1.especieAnimal = :especieAnimal")
})
public class Animal extends BaseEntity {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
		
	/**
	 * Admissão em que o Animal foi admitido.
	 */
	@JoinColumn(name = "admissaoAnimal_id")
	@ManyToOne(targetEntity = AdmissaoAnimal.class)
	private AdmissaoAnimal admissaoAnimal;
				
	/**
	 * Nome Vulgar que identifica a Espécie do Animal admitido.
	 */
	@JoinColumn(name = "especieAnimal_id")
	@ManyToOne(targetEntity = EspecieNomeVulgar.class)
	private EspecieNomeVulgar especieAnimal;
				
	/**
	 * Estado de Saúde do Animal quando admitido.
	 */
	@Column(name = "estadoSaudeAdmissao_id")
	@Enumerated(EnumType.ORDINAL)
	private EstadoSaudeAnimal estadoSaudeAdmissao;
				
	/**
	 * Idade do Animal  quando admitido.
	 */
	@Column(name = "idadeAdmissao_id")
	@Enumerated(EnumType.ORDINAL)
	private IdadeAnimal idadeAdmissao;
				
	/**
	 * Recinto em que o Animal inicialmente foi acomodado quando admitido.
	 */
	@JoinColumn(name = "recintoAdmissao_id")
	@ManyToOne(targetEntity = RecintoAnimal.class)
	private RecintoAnimal recintoAdmissao;
				
	/**
	 * Sexo do Animal admitido.
	 */
	@Column(name = "sexo_id")
	@Enumerated(EnumType.ORDINAL)
	private SexoAnimal sexo;
	
	/**
	 * Propriedades do Animal.
	 */
	@OneToOne(targetEntity = PropriedadesAnimal.class, cascade = { CascadeType.PERSIST, CascadeType.REMOVE, CascadeType.MERGE })
	private PropriedadesAnimal propriedadesAnimal;
	
	@Transient
	private String nomeCompleto;
		
	/**
	 * 
	 */
	public AdmissaoAnimal getAdmissaoAnimal() {
		return this.admissaoAnimal;
	}

	/**
	 * 
	 */
	public void setAdmissaoAnimal(AdmissaoAnimal admissaoAnimal) {
		this.admissaoAnimal = admissaoAnimal;
	}
					
	/**
	 * 
	 */
	public EspecieNomeVulgar getEspecieAnimal() {
		return this.especieAnimal;
	}

	/**
	 * 
	 */
	public void setEspecieAnimal(EspecieNomeVulgar especieAnimal) {
		this.especieAnimal = especieAnimal;
	}
					
	/**
	 * 
	 */
	public EstadoSaudeAnimal getEstadoSaudeAdmissao() {
		return this.estadoSaudeAdmissao;
	}

	/**
	 * 
	 */
	public void setEstadoSaudeAdmissao(EstadoSaudeAnimal estadoSaudeAdmissao) {
		this.estadoSaudeAdmissao = estadoSaudeAdmissao;
	}
					
	/**
	 * 
	 */
	public IdadeAnimal getIdadeAdmissao() {
		return this.idadeAdmissao;
	}

	/**
	 * 
	 */
	public void setIdadeAdmissao(IdadeAnimal idadeAdmissao) {
		this.idadeAdmissao = idadeAdmissao;
	}
					
	/**
	 * 
	 */
	public RecintoAnimal getRecintoAdmissao() {
		return this.recintoAdmissao;
	}

	/**
	 * 
	 */
	public void setRecintoAdmissao(RecintoAnimal recintoAdmissao) {
		this.recintoAdmissao = recintoAdmissao;
	}
					
	/**
	 * 
	 */
	public SexoAnimal getSexo() {
		return this.sexo;
	}

	/**
	 * 
	 */
	public void setSexo(SexoAnimal sexo) {
		this.sexo = sexo;
	}
					
	/**
	 * Entidade que representa os Manejos de Animais, definidos como os procedimentos de trato e tratamentos aplicados a cada Animal.
	 */
	@OneToMany(mappedBy = "animal", cascade = { CascadeType.PERSIST, CascadeType.REMOVE })
	private List<ManejoAnimal> manejoAnimais = new ArrayList<ManejoAnimal>();
	
	/**
	 * 
	 */
	public List<ManejoAnimal> getManejoAnimais() {
		return manejoAnimais;
	}
		
//	/**
//	 * Entidade que representa as propriedades de um Animal.
//	 */
//	@OneToMany(mappedBy = "animal", cascade = { CascadeType.PERSIST, CascadeType.REMOVE })
//	private List<PropriedadesAnimal> propriedadesAnimais = new ArrayList<PropriedadesAnimal>();
//	
//	/**
//	 * 
//	 */
//	public List<PropriedadesAnimal> getPropriedadesAnimais() {
//		return propriedadesAnimais;
//	}

	public PropriedadesAnimal getPropriedadesAnimal() {
		return propriedadesAnimal;
	}

	public void setPropriedadesAnimal(PropriedadesAnimal propriedadesAnimal) {
		this.propriedadesAnimal = propriedadesAnimal;
	}

	/**
	 * @return the nomeCompleto
	 */
	public String getNomeCompleto() {
		String r = "";
		r += getId() + " - " + getEspecieAnimal().getNome();
		
		if (getPropriedadesAnimal() != null) {
			String numeroMarcacao = getPropriedadesAnimal().getNumeroMarcacao();
			if (numeroMarcacao != null) {
				r += " (" + numeroMarcacao + ")";
			}
		}
		
		return r;
	}

	/**
	 * @param nomeCompleto the nomeCompleto to set
	 */
	public void setNomeCompleto(String nomeCompleto) {
		this.nomeCompleto = nomeCompleto;
	}
	
	
		
}
		