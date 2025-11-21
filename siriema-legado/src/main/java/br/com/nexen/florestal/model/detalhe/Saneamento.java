package br.com.nexen.florestal.model.detalhe;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import br.com.nexen.florestal.model.Licenca;
import br.com.nexen.florestal.model.Processo;
import br.com.nexen.xfweb.util.QueryUtil;
import br.com.nexen.xfweb.util.paging.Filter;
import br.com.nexen.xfweb.util.paging.PageIterator;

/**
 * Essa entidade representa detalhes de obras de saneamento
 * 
 * @author lcalmom
 * 
 */

@Entity
@Table(name = "f_Saneamento")
public class Saneamento implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 2139462110794281377L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer pkSaneamento;

	private Integer populacao;

	private Double consumoHabitante;

	private Double vazaoProjeto;

	private Double previsaoPerdas;

	private String manacial;

	private Integer capitacaoSubterranea;

	public static Integer NAO = 0;

	public static Integer SIM = 1;

	private Integer numeroPocos;

	private Integer licenciado;

	private Double efluenteLiquido;

	private String destino;

	private String observacao;

	@ManyToOne(targetEntity = Processo.class)
	@JoinColumn(name = "fkProcesso")
	private Processo processo;

	@ManyToOne(targetEntity = Licenca.class)
	@JoinColumn(name = "fkLicenca")
	private Licenca licenca;
	
	
	public Processo getProcesso() {
		return processo;
	}

	public void setProcesso(Processo processo) {
		this.processo = processo;
	}

	public void setLicenca(Licenca licenca) {
		this.licenca = licenca;
	}

	public Licenca getLicenca() {
		return licenca;
	}

	public Integer getCapitacaoSubterranea() {
		return capitacaoSubterranea;
	}

	public void setCapitacaoSubterranea(Integer capitacaoSubterranea) {
		this.capitacaoSubterranea = capitacaoSubterranea;
	}

	public Double getConsumoHabitante() {
		return consumoHabitante;
	}

	public void setConsumoHabitante(Double consumoHabitante) {
		this.consumoHabitante = consumoHabitante;
	}

	public String getDestino() {
		return destino;
	}

	public void setDestino(String destino) {
		this.destino = destino;
	}

	public Double getEfluenteLiquido() {
		return efluenteLiquido;
	}

	public void setEfluenteLiquido(Double efluenteLiquido) {
		this.efluenteLiquido = efluenteLiquido;
	}

	public Integer getLicenciado() {
		return licenciado;
	}

	public void setLicenciado(Integer licenciado) {
		this.licenciado = licenciado;
	}

	public String getManacial() {
		return manacial;
	}

	public void setManacial(String manacial) {
		this.manacial = manacial;
	}

	public Integer getNumeroPocos() {
		return numeroPocos;
	}

	public void setNumeroPocos(Integer numeroPocos) {
		this.numeroPocos = numeroPocos;
	}

	public String getObservacao() {
		return observacao;
	}

	public void setObservacao(String observacao) {
		this.observacao = observacao;
	}

	public Integer getPkSaneamento() {
		return pkSaneamento;
	}

	public void setPkSaneamento(Integer pkSaneamento) {
		this.pkSaneamento = pkSaneamento;
	}

	public Integer getPopulacao() {
		return populacao;
	}

	public void setPopulacao(Integer populacao) {
		this.populacao = populacao;
	}

	public Double getPrevisaoPerdas() {
		return previsaoPerdas;
	}

	public void setPrevisaoPerdas(Double previsaoPerdas) {
		this.previsaoPerdas = previsaoPerdas;
	}

	public Double getVazaoProjeto() {
		return vazaoProjeto;
	}

	public void setVazaoProjeto(Double vazaoProjeto) {
		this.vazaoProjeto = vazaoProjeto;
	}

	/**
	 * Retorna o objeto como um texto (campos e valores).
	 * 
	 * @return String
	 */
	public String toString() {
		return "pkSaneamento = [" + this.pkSaneamento + "], destino = ["
				+ this.destino + "], manacial = [" + this.manacial
				+ "], observacao = [" + this.observacao
				+ "], capitacaoSubterranea = [" + this.capitacaoSubterranea
				+ "], consumoHabitante = [" + this.consumoHabitante
				+ "], efluenteLiquido = [" + this.efluenteLiquido
				+ "], licenciado = [" + this.licenciado + "], numeroPocos = ["
				+ this.numeroPocos + "], populacao = [" + this.populacao
				+ "], vazaoProjeto = [" + this.vazaoProjeto
				+ "], previsaoPerdas = [" + this.previsaoPerdas + "]";
	}

	/**
	 * Retorna todos os objetos desta classe.
	 * 
	 * @return Iterator
	 */
	public static Iterator<Saneamento> findAll() {
		String order[] = { "destino" };
		return QueryUtil.<Saneamento> findAll(Saneamento.class, order)
				.listIterator();
	}

	/**
	 * Retorna o objeto desta classe pela Primary Key.
	 * 
	 * @param pk
	 *            Integer Identificador do objeto.
	 * @return Etapa
	 */
	public static Saneamento findByPrimaryKey(Integer pk) {
		return (Saneamento) QueryUtil.find(Saneamento.class, pk);
	}

	public static PageIterator<Saneamento> findAll(Filter filter) {
		return new PageIterator<Saneamento>(Saneamento.class, filter);
	}
	
	/**
	 * Retorna o detalhe de saneamento de um processo
	 * @param processo
	 * @return
	 */
	public static Saneamento findByProcesso(Processo processo){
		Map<String, Object> map = new HashMap<String, Object>(1);
		map.put("processo.pkProcesso", processo.getPkProcesso());
		return QueryUtil.find(Saneamento.class, map);
	}

	/**
	 * Retorna o detalhe de saneamento de uma licenca
	 * @param processo
	 * @return
	 */
	public static Saneamento findByLicenca(Licenca licenca){
		Map<String, Object> map = new HashMap<String, Object>(1);
		map.put("licenca.pkLicenca", licenca.getPkLicenca());
		return QueryUtil.find(Saneamento.class, map);
	}
}
