package br.gov.ms.imasul.siriema.dto.request.blockchain;

import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import br.gov.ms.imasul.siriema.domain.ClasseAreaImovel;
import br.gov.ms.imasul.siriema.domain.GrupoAreaImovel;

public class AreaImovelRequestDTO {

	private Integer id;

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
	@Enumerated(EnumType.ORDINAL)
	private ClasseAreaImovel classe;
				
	/**
	 * 
	 */
	@Enumerated(EnumType.ORDINAL)
	private GrupoAreaImovel grupo;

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
	public Double getLargura() {
		return largura;
	}
	
	/**
	 * 
	 */
	public void setLargura(Double largura) {
		this.largura = largura;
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

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public boolean isOrigemDocumento() {
		return origemDocumento;
	}
}
		