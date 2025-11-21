package br.gov.ms.imasul.siriema.entity;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.*;

import br.gov.ms.imasul.siriema.domain.TipoAlternativaCompensacaoCar;
import br.gov.ms.sgi.crud.entity.BaseEntity;

/**
 * Entidade que representa uma  conta corrente de alternativas de compensação de um CAR
 */
@Entity
@Table(name = "f_ContaCorrenteCompensacao")
@NamedQueries({
		@NamedQuery(name="ContaCorrenteCompensacao.getCountContaCorrenteCompensacaoByCarAndTipoAlternativaCompensacao", query="Select COUNT(ccc) From ContaCorrenteCompensacao ccc Where ccc.car = :car And ccc.tipoAlternativaCompensacaoCar in :tipos"),
		@NamedQuery(name="ContaCorrenteCompensacao.findByCARAndTipoCompensacao", query="Select ccc From ContaCorrenteCompensacao ccc Where ccc.car = :car And ccc.tipoAlternativaCompensacaoCar in :tipos"),
		@NamedQuery(name="ContaCorrenteCompensacao.findByTcraeCARAndTipoCompensacao", query="Select ccc From ContaCorrenteCompensacao ccc Where ccc.tcraeCar = :tcraeCar And ccc.tipoAlternativaCompensacaoCar in :tipos"),
		@NamedQuery(name="ContaCorrenteCompensacao.findByCARAndTipoCompensacaoAtivo", query="Select ccc From ContaCorrenteCompensacao ccc Where ccc.car = :car And ccc.tipoAlternativaCompensacaoCar in :tipos and ccc.ativo = true"),
		@NamedQuery(name="ContaCorrenteCompensacao.findByTcraeCARAndTipoCompensacaoAtivo", query="Select ccc From ContaCorrenteCompensacao ccc Where ccc.tcraeCar = :tcraeCar And ccc.tipoAlternativaCompensacaoCar in :tipos and ccc.ativo = true"),
		@NamedQuery(name="ContaCorrenteCompensacao.findByCAR", query="Select ccc From ContaCorrenteCompensacao ccc Where ccc.car = :car"),
		@NamedQuery(name="ContaCorrenteCompensacao.findByCARAndTipoAndBiomaCompensacao", query="Select ccc From ContaCorrenteCompensacao ccc Where ccc.car = :car And ccc.tipoAlternativaCompensacaoCar in :tipos And ccc.bioma = :bioma"),
		@NamedQuery(name="ContaCorrenteCompensacao.findByTcraeCARAndTipoAndBiomaCompensacao", query="Select ccc From ContaCorrenteCompensacao ccc Where ccc.tcraeCar = :tcraeCar And ccc.tipoAlternativaCompensacaoCar in :tipos And ccc.bioma = :bioma"),
		@NamedQuery(name="ContaCorrenteCompensacao.findByCarAndTiposAlternativaAndContemBioma", query="Select ccc From ContaCorrenteCompensacao ccc Where ccc.car = :car And ccc.tipoAlternativaCompensacaoCar in :tipos and ccc.biomaTCRAE is not null and ccc.ativo = true"),

})
public class ContaCorrenteCompensacao extends BaseEntity {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	/**
	 * 
	 */
	private Double saldo;
		
	/**
	 * 
	 */
	@JoinColumn(name = "car_id")
	@ManyToOne(targetEntity = CAR.class)
	private CAR car;
	
	/**
	 * 
	 */
	@JoinColumn(name = "bioma_id")
	@ManyToOne(targetEntity = Bioma.class)
	private Bioma bioma;
	
	/**
	 * 
	 */
	@Column(name = "tipoAlternativaCompensacao_id")
	@Enumerated(EnumType.ORDINAL)
	private TipoAlternativaCompensacaoCar tipoAlternativaCompensacaoCar;
	
	@OneToMany(mappedBy = "contaCorrenteConpensacao", cascade={CascadeType.PERSIST, CascadeType.MERGE, CascadeType.REMOVE})
	private List<MovimentacaoCompensacao> movimentacoes = new ArrayList<MovimentacaoCompensacao>();

	/**
	 *
	 */
	private Double saldoAnterior;

	/**
	 *
	 */
	private Boolean ativo;

    /**
     *
     */
    @JoinColumn(name = "biomaTCRAE_id")
    @ManyToOne(targetEntity = Bioma.class)
    private Bioma biomaTCRAE;

	/**
	 * Relacionamento com tabela de relatorio do Possuidor do Titulo de Cotas TCRAE

	 */
	@JoinColumn(name = "TcraeCar_id")
	@ManyToOne(targetEntity = TcraeCar.class)
	private TcraeCar tcraeCar;

	@Transient
	private Double quantidadeCotasOriginal;
	
	/**
	 * 
	 */
	public Double getSaldo() {
		return this.saldo;
	}

	/**
	 * 
	 */
	public void setSaldo(Double saldo) {
		this.saldo = saldo;
	}

	public Double getQuantidadeCotasOriginal() {
		return quantidadeCotasOriginal;
	}

	public void setQuantidadeCotasOriginal(Double quantidadeCotasOriginal) {
		this.quantidadeCotasOriginal = quantidadeCotasOriginal;
	}

	public CAR getCar() {
		return car;
	}

	public void setCar(CAR car) {
		this.car = car;
	}

	public Bioma getBioma() {
		return bioma;
	}

	public void setBioma(Bioma bioma) {
		this.bioma = bioma;
	}

	public TipoAlternativaCompensacaoCar getTipoAlternativaCompensacaoCar() {
		return tipoAlternativaCompensacaoCar;
	}

	public void setTipoAlternativaCompensacaoCar(
			TipoAlternativaCompensacaoCar tipoAlternativaCompensacaoCar) {
		this.tipoAlternativaCompensacaoCar = tipoAlternativaCompensacaoCar;
	}
	
	public List<MovimentacaoCompensacao> getMovimentacoes() {
		return movimentacoes;
	}

	public Double getSaldoAnterior() {
		return saldoAnterior;
	}

	public void setSaldoAnterior(Double saldoAnterior) {
		this.saldoAnterior = saldoAnterior;
	}

	public Boolean getAtivo() {
		return ativo;
	}

	public void setAtivo(Boolean ativo) {
		this.ativo = ativo;
	}

	public Bioma getBiomaTCRAE() {
		return biomaTCRAE;
	}

	public void setBiomaTCRAE(Bioma biomaTCRAE) {
		this.biomaTCRAE = biomaTCRAE;
	}

	public TcraeCar getTcraeCar() {
		return tcraeCar;
	}

	public void setTcraeCar(TcraeCar tcraeCar) {
		this.tcraeCar = tcraeCar;
	}
}
		