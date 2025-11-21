package br.gov.ms.imasul.siriema.entity.unit;

import java.io.Serializable;
import java.math.BigDecimal;

public class SampleEntity implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 5276166695987806768L;
	
	private Long id;
	
	private String description;
	
	private BigDecimal value1 = BigDecimal.ZERO;
	
	private BigDecimal value2 = BigDecimal.ZERO;
	
	private BigDecimal sum = BigDecimal.ZERO;

	public SampleEntity() {	}
	
	
	public SampleEntity(Long id, String description, BigDecimal value1, BigDecimal value2) {
		this.id = id;
		this.description = description;
		this.value1 = value1;
		this.value2 = value2;
	}
	
	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public BigDecimal getValue1() {
		return value1;
	}

	public void setValue1(BigDecimal value1) {
		this.value1 = value1;
	}

	public BigDecimal getValue2() {
		return value2;
	}

	public void setValue2(BigDecimal value2) {
		this.value2 = value2;
	}

	public BigDecimal getSum() {
		return sum;
	}

	public void setSum(BigDecimal sum) {
		this.sum = sum;
	}
	
	public BigDecimal sum() {
		this.sum =  this.value1.add(this.value2);
		return this.sum;
	}
	
	public BigDecimal divide() throws ArithmeticException {
		return new BigDecimal(1).divide(new BigDecimal(0));
	}
	
	public static int add(int val1, int val2) {
		return val1 + val2;
	}
}