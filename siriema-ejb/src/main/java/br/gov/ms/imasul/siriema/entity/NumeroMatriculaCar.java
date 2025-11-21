package br.gov.ms.imasul.siriema.entity;

import javax.persistence.*;

import br.gov.ms.sgi.crud.entity.BaseEntity;

@Entity
@Table(name = "f_NumeroMatriculaCar")
@NamedQueries({
	@NamedQuery(name = "NumeroMatriculaCar.findNumeroMatriculasByCarId", query = "Select m From NumeroMatriculaCar m where m.car = :car"),
	@NamedQuery(name = "NumeroMatriculaCar.findNumeroMatriculasByNumero", query = "Select m From NumeroMatriculaCar m " +
			"where m.numeroMatricula = :numeroMatricula and m.car = :car"),
	@NamedQuery(name = "NumeroMatriculaCar.findNumeroMatriculasByTCRAECar", query = "Select m From NumeroMatriculaCar m where m.tcraeCar = :tcraeCar"),
})
public class NumeroMatriculaCar extends BaseEntity{

	/**
	 *Entidade para associar ao TCRAE o numero do Arquivo Shape*
	 * 
	 */
	private static final long serialVersionUID = 2788403815164818814L;
	
	public NumeroMatriculaCar(){}
	
	public NumeroMatriculaCar(String numeroMatricula, CAR car, String geometry) {
		this.car = car;
		this.numeroMatricula = numeroMatricula;
		this.geometry = geometry;
	}

	@JoinColumn(name = "car_id")
	@ManyToOne(targetEntity = CAR.class)
	private CAR car ;
	
	private String numeroMatricula;
	
	private String geometry;
	
	private Boolean vinculadaAoTcrae;

	@JoinColumn(name = "tcraeCar_id")
	@ManyToOne(targetEntity = TcraeCar.class)
	private TcraeCar tcraeCar;
	
	public CAR getCar() {
		return car;
	}

	public void setCar(CAR car) {
		this.car = car;
	}
	
	public String getNumeroMatricula() {
		return numeroMatricula;
	}

	public void setNumeroMatricula(String numeroMatricula) {
		this.numeroMatricula = numeroMatricula;
	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public TcraeCar getTcraeCar() {
		return tcraeCar;
	}

	public void setTcraeCar(TcraeCar tcraeCar) {
		this.tcraeCar = tcraeCar;
	}

	@Override
	public String toString() {
		return "NumeroMatriculaCar [id=" + id + ", car=" + car + ", numeroMatricula=" + numeroMatricula + "]";
	}

	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + ((car == null) ? 0 : car.hashCode());
		result = prime * result + ((id == null) ? 0 : id.hashCode());
		result = prime * result + ((tcraeCar == null) ? 0 : tcraeCar.hashCode());
		result = prime * result + ((numeroMatricula == null) ? 0 : numeroMatricula.hashCode());
		return result;
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		NumeroMatriculaCar other = (NumeroMatriculaCar) obj;
		if (car == null) {
			if (other.car != null)
				return false;
		} else if (!car.equals(other.car))
			return false;
		if (id == null) {
			if (other.id != null)
				return false;
		} else if (!id.equals(other.id))
			return false;
		if (tcraeCar == null) {
			if (other.tcraeCar != null)
				return false;
		} else if (!tcraeCar.equals(other.tcraeCar))
			return false;
		if (numeroMatricula == null) {
			if (other.numeroMatricula != null)
				return false;
		} else if (!numeroMatricula.equals(other.numeroMatricula))
			return false;
		return true;
	}

	public String getGeometry() {
		return geometry;
	}

	public void setGeometry(String geometry) {
		this.geometry = geometry;
	}

	public Boolean getVinculadaAoTcrae() {
		return vinculadaAoTcrae;
	}

	public void setVinculadaAoTcrae(Boolean vinculadaAoTcrae) {
		this.vinculadaAoTcrae = vinculadaAoTcrae;
	}
	
}
