package br.gov.ms.imasul.siriema.entity;

import javax.persistence.*;

import org.apache.commons.lang.builder.HashCodeBuilder;

import br.gov.ms.imasul.siriema.domain.ClasseAreaImovel;
import br.gov.ms.imasul.siriema.domain.GrupoAreaImovel;
import br.gov.ms.sgi.crud.diff.DiffAsValueObject;
import br.gov.ms.sgi.crud.entity.BaseEntity;

/**
 * Entidade que representa os Áreas de Reserva Legal associados a um CAR.
 */
@Entity
@Table(name = "f_AreaImovel")
@NamedQueries({
	@NamedQuery(name = "AreaImovel.findAllByCAR", query = "Select a1 From AreaImovel a1 Where a1.cAR = :cAR"),
	@NamedQuery(name = "AreaImovel.findAllByCarEClasse", query = "Select a1 From AreaImovel a1 Where a1.cAR = :car and a1.classe in :classes"),
	@NamedQuery(name = "AreaImovel.findByCarAndClasse", query = "Select a1 From AreaImovel a1 Where a1.cAR = :car and a1.classe in :classe"),
	@NamedQuery(name = "AreaImovel.findAreaByCarAndClasse", query = "Select a1.area From AreaImovel a1 WHERE a1.cAR = :car and a1.classe in :classes" ),
	@NamedQuery(name = "AreaImovel.findAllByCarEGrupo", query = "Select a1 From AreaImovel a1 Where a1.cAR = :car and a1.grupo in :grupo"),
	@NamedQuery(name = "AreaImovel.deleteFromShapeByCar", query = "Delete From AreaImovel ai Where ai.cAR = :car " +
					"And ai.origemDocumento = FALSE "),
	@NamedQuery(name = "AreaImovel.FindAreaOrigemDocumentoByCar", query = "Select a From AreaImovel a Where a.cAR = :car and a.origemDocumento = TRUE "),
	@NamedQuery(name = "AreaImovel.SomaAreaByCarEClasse", query = "Select SUM(a1.area) From AreaImovel a1 Where a1.cAR = :car and a1.classe in :classes"),
	@NamedQuery(name = "AreaImovel.SomaAreaByCarEGrupo", query = "Select SUM(a1.area) From AreaImovel a1 Where a1.cAR = :car and a1.grupo in :grupo")
})
public class AreaImovel extends BaseEntity implements DiffAsValueObject {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	/**
	 * Área total georeferenciada da Reserva Legal em hectare (ha).
	 */
	private Double area = 0.0d;
	
	/**
	 * Define a largura de certas propriedades, Cursos dágua por por exemplo.
	 */
	private Double largura = 0.0d;
	
	/**
	 * Define a largura de certas propriedades, Cursos dágua por por exemplo.
	 */
	private String matricula;
	
	/**
	 * Identifica se a área tem origem de um documento de reserva legal aprovada pelo ÓRGÃO AMBIENTAL
	 */
	private boolean origemDocumento;

	private Double larguraApp = 0.0d;
		
	/**
	 * 
	 */
	@JoinColumn(name = "cAR_id")
	@ManyToOne(targetEntity = CAR.class)
	private CAR cAR;


	@Column(name = "classe_id")
	@Enumerated(EnumType.ORDINAL)
	private ClasseAreaImovel classe;


	/**
	 * 
	 */
	@Column(name = "grupo_id")
	@Enumerated(EnumType.ORDINAL)
	private GrupoAreaImovel grupo;
	
	/**
	 * Caso exista alguma área que faça referencia á essa ela deverá ser salva aqui
	 */
	@JoinColumn(name = "referencia_id")
	@OneToOne(targetEntity = AreaImovel.class, cascade=CascadeType.PERSIST)
	public AreaImovel referencia;
	
	/**
	 * 
	 */
	@Transient
	private String geometry;
	
	/**
	 * 
	 */
	public AreaImovel(){
	}
	
	/**
	 * 
	 */
	public AreaImovel(ClasseAreaImovel classeAreaImovel){
		this.classe = classeAreaImovel;
		this.grupo = classeAreaImovel.getGrupo();
		this.origemDocumento = false;
	}

	public AreaImovel(Double area, Double largura, String matricula, boolean origemDocumento, CAR cAR, ClasseAreaImovel classe, GrupoAreaImovel grupo, AreaImovel referencia, String geometry) {
		this.area = area;
		this.largura = largura;
		this.matricula = matricula;
		this.origemDocumento = origemDocumento;
		this.cAR = cAR;
		this.classe = classe;
		this.grupo = grupo;
		this.referencia = referencia;
		this.geometry = geometry;
	}

	/**
	 * 
	 */
	public Double getArea() {
		return this.area;
	}

	/**
	 * 
	 */
	public void setArea(Double area) {
		this.area = area;
	}
		
	/**
	 * 
	 */
	public CAR getCAR() {
		return this.cAR;
	}

	/**
	 * 
	 */
	public void setCAR(CAR cAR) {
		this.cAR = cAR;
	}
					
	/**
	 * 
	 */
	public ClasseAreaImovel getClasse() {
		return this.classe;
	}

	/**
	 * 
	 */
	public void setClasse(ClasseAreaImovel classe) {
		this.classe = classe;
	}
					
	/**
	 * 
	 */
	public GrupoAreaImovel getGrupo() {
		return this.grupo;
	}

	/**
	 * 
	 */
	public void setGrupo(GrupoAreaImovel grupo) {
		this.grupo = grupo;
	}

	/**
	 * 
	 */
	public boolean getOrigemDocumento() {
		return origemDocumento;
	}

	/**
	 * 
	 */
	public void setOrigemDocumento(boolean origemDocumento) {
		this.origemDocumento = origemDocumento;
	}
	
	/**
	 * 
	 */
	public AreaImovel getReferencia() {
		return this.referencia;
	}

	/**
	 * 
	 */
	public void setReferencia(AreaImovel referencia) {
		this.referencia = referencia;
	}
	
	/**
	 * 
	 */
	public Double getLargura() {
		return largura;
	}
	
	/**
	 * 
	 */
	public void setLargura(Double largura) {
		this.largura = largura;
	}

	/**
	 * @return the geometry
	 */
	public String getGeometry() {
		return geometry;
	}

	/**
	 * @param geometry the geometry to set
	 */
	public void setGeometry(String geometry) {
		this.geometry = geometry;
	}

	public String getMatricula() {
		return matricula;
	}
	
	public void setMatricula(String matricula) {
		this.matricula = matricula;
	}

	public Double getLarguraApp() {
		return larguraApp;
	}

	public void setLarguraApp(Double larguraApp) {
		this.larguraApp = larguraApp;
	}

	/**
	 * @see br.gov.ms.sgi.crud.diff.DiffAsValueObject#diffsum()
	 */
	@Override
	public int diffsum() {
		return new HashCodeBuilder()
			.append(grupo)
			.append(classe)
			.append(origemDocumento)
				.toHashCode();
	}

	

}
		