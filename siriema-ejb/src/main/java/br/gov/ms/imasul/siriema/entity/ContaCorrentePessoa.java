package br.gov.ms.imasul.siriema.entity;

import br.gov.ms.sgi.crud.entity.BaseEntity;

import javax.persistence.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Entidade que representa uma  conta corrente de alternativas de compensação de um CAR
 */
@Entity
@Table(name = "f_ContaCorrentePessoa")
public class ContaCorrentePessoa extends BaseEntity {

	private static final long serialVersionUID = 1L;

	@JoinColumn(name = "tcraeCarOrigem_id")
	@ManyToOne(targetEntity = TcraeCar.class)
	private TcraeCar tcraeCar;

	@JoinColumn(name = "bioma_id")
	@ManyToOne(targetEntity = Bioma.class)
	private Bioma bioma;
	
	@OneToMany(mappedBy = "contaCorrentePessoaOrigem", cascade={CascadeType.PERSIST, CascadeType.MERGE, CascadeType.REMOVE})
	private List<MovimentacaoCompensacao> movimentacoes = new ArrayList<MovimentacaoCompensacao>();

	@JoinColumn(name = "pessoa_id")
	@ManyToOne(targetEntity = Pessoa.class)
	private Pessoa pessoa;

	private Boolean ativo;

	private Double saldo;

	public ContaCorrentePessoa() {
	}

	public ContaCorrentePessoa(TcraeCar tcraeCar, Bioma bioma, Pessoa pessoa, Boolean ativo, Double saldo) {
		this.tcraeCar = tcraeCar;
		this.bioma = bioma;
		this.pessoa = pessoa;
		this.ativo = ativo;
		this.saldo = saldo;
	}

	public Pessoa getPessoa() {
		return pessoa;
	}

	public void setPessoa(Pessoa pessoa) {
		this.pessoa = pessoa;
	}

	public Bioma getBioma() {
		return bioma;
	}

	public void setBioma(Bioma bioma) {
		this.bioma = bioma;
	}

	public List<MovimentacaoCompensacao> getMovimentacoes() {
		return movimentacoes;
	}

	public void setMovimentacoes(List<MovimentacaoCompensacao> movimentacoes) {
		this.movimentacoes = movimentacoes;
	}

	public Boolean getAtivo() {
		return ativo;
	}

	public void setAtivo(Boolean ativo) {
		this.ativo = ativo;
	}

	public Double getSaldo() {
		return saldo;
	}

	public void setSaldo(Double saldo) {
		this.saldo = saldo;
	}

	public TcraeCar getTcraeCar() {
		return tcraeCar;
	}

	public void setTcraeCar(TcraeCar tcraeCar) {
		this.tcraeCar = tcraeCar;
	}
}
		