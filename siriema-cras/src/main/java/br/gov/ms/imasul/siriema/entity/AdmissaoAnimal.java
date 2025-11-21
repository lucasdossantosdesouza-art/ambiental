package br.gov.ms.imasul.siriema.entity;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

import br.gov.ms.sgi.crud.entity.BaseEntity;

/**
 * Entidade que representa as Admissões de um ou mais Animais no CRAS.
 */
@Entity
@Table(name = "f_AdmissaoAnimal")
public class AdmissaoAnimal extends BaseEntity {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
		
	/**
	 * Data de entrada dos Animais.
	 */
	@Temporal(TemporalType.TIMESTAMP)
	private Date dataEntrada;
		
	/**
	 * Histórico dos Animais admitidos.
	 */
	private String historico;
		
	/**
	 * Nome da Pessoa que estava em posse dos Animais.
	 */
	private String nomeResponsavelPosse;
		
	/**
	 * Endereço da Pessoa que estava em Posse dos Animais.
	 */
	private String enderecoResponsavelPosse;
		
	/**
	 * Nome da Pessoa Responsável pela Entrega dos Animais.
	 */
	private String nomeResponsavelEntrega;
		
	/**
	 * Endereço de Apreensão dos Animais.
	 */
	private String enderecoApreensao;
		
	/**
	 * Município em que os Animais foram apreendidos.
	 */
	@JoinColumn(name = "municipioApreensao_id")
	@ManyToOne(targetEntity = Municipio.class)
	private Municipio municipioApreensao;
				
	/**
	 * Município do endereço do Responsável pela Posse dos Animais..
	 */
	@JoinColumn(name = "municipioResponsavelPosse_id")
	@ManyToOne(targetEntity = Municipio.class)
	private Municipio municipioResponsavelPosse;
				
	/**
	 * Órgão de Procedência dos Animais que serão admitidos.
	 */
	@JoinColumn(name = "orgaoProcedencia_id")
	@ManyToOne(targetEntity = Orgao.class)
	private Orgao orgaoProcedencia;
				
	/**
	 * Técnico do ÓRGÃO AMBIENTAL que recebeu os Animais no CRAS.
	 */
	@JoinColumn(name = "tecnicoRecebimento_id")
	@ManyToOne(targetEntity = PessoaFisica.class)
	private PessoaFisica tecnicoRecebimento;
				
	/**
	 * Procedência dos Animais que serão admitidos.
	 */
	@JoinColumn(name = "tipoProcedencia_id")
	@ManyToOne(targetEntity = TipoProcedenciaAnimal.class)
	private TipoProcedenciaAnimal tipoProcedencia;
		
	/**
	 * 
	 */
	public Date getDataEntrada() {
		return this.dataEntrada;
	}

	/**
	 * 
	 */
	public void setDataEntrada(Date dataEntrada) {
		this.dataEntrada = dataEntrada;
	}
		
	/**
	 * 
	 */
	public String getHistorico() {
		return this.historico;
	}

	/**
	 * 
	 */
	public void setHistorico(String historico) {
		this.historico = historico;
	}
		
	/**
	 * 
	 */
	public String getNomeResponsavelPosse() {
		return this.nomeResponsavelPosse;
	}

	/**
	 * 
	 */
	public void setNomeResponsavelPosse(String nomeResponsavelPosse) {
		this.nomeResponsavelPosse = nomeResponsavelPosse;
	}
		
	/**
	 * 
	 */
	public String getEnderecoResponsavelPosse() {
		return this.enderecoResponsavelPosse;
	}

	/**
	 * 
	 */
	public void setEnderecoResponsavelPosse(String enderecoResponsavelPosse) {
		this.enderecoResponsavelPosse = enderecoResponsavelPosse;
	}
		
	/**
	 * 
	 */
	public String getNomeResponsavelEntrega() {
		return this.nomeResponsavelEntrega;
	}

	/**
	 * 
	 */
	public void setNomeResponsavelEntrega(String nomeResponsavelEntrega) {
		this.nomeResponsavelEntrega = nomeResponsavelEntrega;
	}
		
	/**
	 * 
	 */
	public String getEnderecoApreensao() {
		return this.enderecoApreensao;
	}

	/**
	 * 
	 */
	public void setEnderecoApreensao(String enderecoApreensao) {
		this.enderecoApreensao = enderecoApreensao;
	}
		
	/**
	 * 
	 */
	public Municipio getMunicipioApreensao() {
		return this.municipioApreensao;
	}

	/**
	 * 
	 */
	public void setMunicipioApreensao(Municipio municipioApreensao) {
		this.municipioApreensao = municipioApreensao;
	}
					
	/**
	 * 
	 */
	public Municipio getMunicipioResponsavelPosse() {
		return this.municipioResponsavelPosse;
	}

	/**
	 * 
	 */
	public void setMunicipioResponsavelPosse(Municipio municipioResponsavelPosse) {
		this.municipioResponsavelPosse = municipioResponsavelPosse;
	}
					
	/**
	 * 
	 */
	public Orgao getOrgaoProcedencia() {
		return this.orgaoProcedencia;
	}

	/**
	 * 
	 */
	public void setOrgaoProcedencia(Orgao orgaoProcedencia) {
		this.orgaoProcedencia = orgaoProcedencia;
	}
					
	/**
	 * @return the tecnicoRecebimento
	 */
	public PessoaFisica getTecnicoRecebimento() {
		return tecnicoRecebimento;
	}

	/**
	 * @param tecnicoRecebimento the tecnicoRecebimento to set
	 */
	public void setTecnicoRecebimento(PessoaFisica tecnicoRecebimento) {
		this.tecnicoRecebimento = tecnicoRecebimento;
	}

	/**
	 * 
	 */
	public TipoProcedenciaAnimal getTipoProcedencia() {
		return this.tipoProcedencia;
	}

	/**
	 * 
	 */
	public void setTipoProcedencia(TipoProcedenciaAnimal tipoProcedencia) {
		this.tipoProcedencia = tipoProcedencia;
	}
					
	/**
	 * Entidade que representa os Animais adminitos no CRAS.
	 */
	@OneToMany(mappedBy = "admissaoAnimal", cascade = { CascadeType.PERSIST, CascadeType.REMOVE })
	private List<Animal> animais = new ArrayList<Animal>();
	
	/**
	 * 
	 */
	public List<Animal> getAnimais() {
		return animais;
	}
		
}
		