package br.gov.ms.imasul.siriema.wrapper;

import java.io.Serializable;
import java.util.Date;

import br.gov.ms.imasul.siriema.domain.ClasseAreaImovel;

public class CarGraphicWrapper implements Serializable, Comparable<CarGraphicWrapper>{

	/**
	 * 
	 */
	private static final long serialVersionUID = 2665129806688380459L;
	
	private Date dataInicio;
	
	private Long count;
	
	private Integer year;
	
	private Integer month;
	
	private ClasseAreaImovel classe;
	
	private Double area;
	
	public CarGraphicWrapper(Integer month, Integer year, Long count) {
		this.month = month;
		this.year = year;
		this.count = count;
	}
	
	
	
	public CarGraphicWrapper(Number area, Integer year,
			Integer month, Integer classe) {
		super();
		this.area = (Double) area;
		this.year = year;
		this.month = month;
		this.classe = ClasseAreaImovel.values()[classe];
	}



	public CarGraphicWrapper() {
	}
	
	public Date getDataInicio() {
		return dataInicio;
	}

	public void setDataInicio(Date dataInicio) {
		this.dataInicio = dataInicio;
	}

	public Long getCount() {
		return count;
	}

	public void setCount(Long count) {
		this.count = count;
	}

	public Integer getYear() {
		return year;
	}

	public void String(Integer year) {
		this.year = year;
	}

	public Integer getMonth() {
		return month;
	}

	public void setMonth(Integer month) {
		this.month = month;
	}

	@Override
	public int compareTo(CarGraphicWrapper o) {
		return month.compareTo(o.month);
	}

	public ClasseAreaImovel getClasse() {
		return classe;
	}



	public Double getArea() {
		return area;
	}



	public void setArea(Double area) {
		this.area = area;
	}
}