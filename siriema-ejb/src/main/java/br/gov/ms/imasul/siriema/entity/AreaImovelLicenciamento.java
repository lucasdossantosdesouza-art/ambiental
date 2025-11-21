package br.gov.ms.imasul.siriema.entity;

import br.gov.ms.imasul.siriema.domain.ClasseAreaImovel;
import br.gov.ms.imasul.siriema.domain.GrupoAreaImovel;
import br.gov.ms.sgi.crud.diff.DiffAsValueObject;
import br.gov.ms.sgi.crud.entity.BaseEntity;
import com.fasterxml.jackson.annotation.JsonIgnore;
import org.apache.commons.lang.builder.HashCodeBuilder;

import javax.persistence.*;

@Entity
@Table(name = "f_AreaImovelLicenciamento")
@NamedQueries({
	@NamedQuery(name = "AreaImovelLicenciamento.findAllByImovel", query = "Select a1 From AreaImovelLicenciamento a1 Where a1.imovelLicenciamento = :imovel")

})
public class AreaImovelLicenciamento extends BaseEntity implements DiffAsValueObject {

	private static final long serialVersionUID = 1L;

	/**
	 * Área total georeferenciada da Reserva Legal em hectare (ha).
	 */
	private Double area = 0.0d;

	/**
	 * Define a largura de certas propriedades, Cursos dágua por por exemplo.
	 */
	private Double largura = 0.0d;

	@JoinColumn(name = "imovel_id")
	@ManyToOne(targetEntity = Imovel.class)
	private Imovel imovelLicenciamento;

	@Column(name = "classe_id")
	@Enumerated(EnumType.ORDINAL)
	private ClasseAreaImovel classe;

	@Column(name = "grupo_id")
	@Enumerated(EnumType.ORDINAL)
	private GrupoAreaImovel grupo;

	@Transient
	private String geometry;

	@Transient
	private Integer projecao;

	@Transient
	private Integer cl;

	@Transient
	private String  wkt;


	public AreaImovelLicenciamento(ClasseAreaImovel classeAreaImovel){
		this.classe = classeAreaImovel;
		this.grupo = classeAreaImovel.getGrupo();
	}

	public AreaImovelLicenciamento(Double area, Double largura, Imovel imovel, ClasseAreaImovel classe, GrupoAreaImovel grupo, String geometry,Integer projecao) {
		this.area = area;
		this.largura = largura;
		this.imovelLicenciamento = imovel;
		this.classe = classe;
		this.grupo = grupo;
		this.geometry = geometry;
		this.projecao = projecao;
	}

	public AreaImovelLicenciamento(String wkt, int projecao, Integer cl) {
		this.wkt = wkt;
		this.projecao = projecao;
		this.cl = cl;
	}

	public AreaImovelLicenciamento() {
	}

	public Double getArea() {
		return this.area;
	}

	public void setArea(Double area) {
		this.area = area;
	}

	public ClasseAreaImovel getClasse() {
		return this.classe;
	}

	public void setClasse(ClasseAreaImovel classe) {
		this.classe = classe;
	}

	public GrupoAreaImovel getGrupo() {
		return this.grupo;
	}

	public void setGrupo(GrupoAreaImovel grupo) {
		this.grupo = grupo;
	}

	public Double getLargura() {
		return largura;
	}

	public void setLargura(Double largura) {
		this.largura = largura;
	}

	public String getGeometry() {
		return geometry;
	}

	public void setGeometry(String geometry) {
		this.geometry = geometry;
	}

	@JsonIgnore
	public Imovel getImovelLicenciamento() {
		return imovelLicenciamento;
	}

	public void setImovelLicenciamento(Imovel imovelLicenciamento) {
		this.imovelLicenciamento = imovelLicenciamento;
	}

	public Integer getProjecao() {
		return projecao;
	}

	public void setProjecao(Integer projecao) {
		this.projecao = projecao;
	}

	public Integer getCl() {
		return cl;
	}

	public void setCl(Integer cl) {
		this.cl = cl;
	}

	public String getWkt() {
		return wkt;
	}

	public void setWkt(String wkt) {
		this.wkt = wkt;
	}

	/**
	 * @see DiffAsValueObject#diffsum()
	 */
	@Override
	public int diffsum() {
		return new HashCodeBuilder()
			.append(grupo)
			.append(classe)
				.toHashCode();
	}
}
		