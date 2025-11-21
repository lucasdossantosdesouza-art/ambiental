package br.com.nexen.florestal.model;

import java.io.Serializable;
import java.util.Iterator;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import br.com.nexen.xfweb.util.QueryUtil;
import br.com.nexen.xfweb.util.paging.Filter;
import br.com.nexen.xfweb.util.paging.PageIterator;

@Entity
@Table(name="f_GeracaoEnergia")
public class GeracaoEnergia implements Serializable{
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 817919161028933369L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer pkGeracaoEnergia;
	
	private Integer numeroEmpregados;
	
	private Double areaOcupadaPrevista;
	
	private String horarioInicioFuncionamento;
	
	private String horarioFimFuncionamento;
	
	@ManyToOne
	@JoinColumn(name="fkProcesso")
	private Processo processo;

	public Processo getProcesso() {
		return processo;
	}

	public void setProcesso(Processo processo) {
		this.processo = processo;
	}

	public Integer getPkGeracaoEnergia() {
		return pkGeracaoEnergia;
	}

	public void setPkGeracaoEnergia(Integer pkGeracaoEnergia) {
		this.pkGeracaoEnergia = pkGeracaoEnergia;
	}

	public Integer getNumeroEmpregados() {
		return numeroEmpregados;
	}

	public void setNumeroEmpregados(Integer numeroEmpregados) {
		this.numeroEmpregados = numeroEmpregados;
	}

	public Double getAreaOcupadaPrevista() {
		return areaOcupadaPrevista;
	}

	public void setAreaOcupadaPrevista(Double areaOcupadaPrevista) {
		this.areaOcupadaPrevista = areaOcupadaPrevista;
	}

	public String getHorarioInicioFuncionamento() {
		return horarioInicioFuncionamento;
	}

	public void setHorarioInicioFuncionamento(String horarioInicioFuncionamento) {
		this.horarioInicioFuncionamento = horarioInicioFuncionamento;
	}

	public String getHorarioFimFuncionamento() {
		return horarioFimFuncionamento;
	}

	public void setHorarioFimFuncionamento(String horarioFimFuncionamento) {
		this.horarioFimFuncionamento = horarioFimFuncionamento;
	}
	
	public static Iterator<GeracaoEnergia> findAll() {
		return QueryUtil.<GeracaoEnergia>findAll(GeracaoEnergia.class).listIterator();
	}

	/**
	 * Retorna o objeto desta classe pela Primary Key.
	 * 
	 * @param pk
	 *            Integer Identificador do objeto.
	 * @return GeracaoEnergia
	 */
	public static GeracaoEnergia findByPrimaryKey(Integer pk) {
		return QueryUtil.find(GeracaoEnergia.class, pk);
	}

	public static PageIterator<GeracaoEnergia> findAll(Filter filter) {
		return new PageIterator<GeracaoEnergia>(GeracaoEnergia.class, filter);
	}

}
