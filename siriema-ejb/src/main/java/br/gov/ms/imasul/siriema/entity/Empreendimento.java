package br.gov.ms.imasul.siriema.entity;

import java.io.Serializable;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import br.gov.ms.sgi.crud.entity.BaseEntity;
import com.fasterxml.jackson.annotation.JsonManagedReference;

import javax.persistence.*;
import java.util.ArrayList;
import java.util.List;

/**
 * <p>
 * Title: Model de representação da entidade Empreendimento.
 * </p>
 * <p>
 * Project: Controle Florestal. Sistema de Controle Florestal.
 * </p>
 * <p>
 * Description: Essa classe representa um empreendimento .
 * </p>
 */

@Entity
@Table(name = "f_Empreendimento")
@AttributeOverride(name = "id", column = @Column(name = "pkEmpreendimento"))
@NamedQueries({
	@NamedQuery(name = "Empreendimento.findAllByPessoa", query = "SELECT emp FROM Empreendimento emp WHERE EXISTS "
																	+ "(SELECT pe FROM PessoaEmpreendimento pe WHERE pe.empreendimento = emp AND pe.pessoa = :pessoa) "
																	+ "ORDER BY emp.id desc "),
	@NamedQuery(name = "Empreendimento.findAllByRequerente", query = "SELECT emp FROM Empreendimento emp WHERE EXISTS "
			+ "(SELECT pe FROM PessoaEmpreendimento pe WHERE pe.empreendimento = emp AND pe.pessoa = :pessoa AND pe.papel.nome = 'REQUERENTE') "
			+ "ORDER BY emp.nome "),
	@NamedQuery(name = "Empreendimento.findEmpreendimentoVinculadoAImovel",
				query = "SELECT emp FROM Empreendimento emp JOIN EmpreendimentoImovel ei ON emp = ei.empreendimento "
			+ "WHERE emp = :empreendimento AND emp.car IS NULL "),
	@NamedQuery(name = "Empreendimento.findEmpreendimentoByCar",
				query = "SELECT e FROM Empreendimento e WHERE e.car = :car"),
	@NamedQuery(name = "Empreendimento.findEmpreendimentoVinculadosAProcessosAmbientaisByCar",
			query = "Select e from Processo pr " +
					"Join pr.empreendimento e " +
					"Join e.car c " +
					"Join pr.caminho caminho " +
					"Join caminho.etapa etapa " +
					"Where e.car.id = :car " +
					" and pr.statusProcesso = br.gov.ms.imasul.siriema.entity.Processo.StatusProcesso.Ativo " +
					" and etapa.nome not in ('Arquivamento/Indeferimento', 'Arquivo Temporário', 'Arquivamento') " +
					" and (" +
					"	(pr.id in (Select l.processo.id from Licenca l where l.situacao in (br.gov.ms.imasul.siriema.domain.SituacaoLicenca.EMITIDA)))" +
					"	OR " +
					"	(pr.id in (Select p1.id from Processo p1 where p1 = pr and p1.dataFormacao is not null " +
					"				and p1.id not in (Select l1.processo.id from Licenca l1 where l1.situacao in (br.gov.ms.imasul.siriema.domain.SituacaoLicenca.EMITIDA) " +
					"				and l1.processo = l1.processo)" +
					"			  )" +
					"	)" +
					")"
	)



})
public class Empreendimento extends BaseEntity {
	/**
	 *
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * Nome do empreendimento..
	 */
	private String nome;

	/**
	 * Valor do investimento..
	 */
	private Double investimento;

	/**
	 * ShapeFile SHP da Unidade de Converção..
	 */
	private String shapeFileSHP;
	/**
	 * ShapeFile DBF da Unidade de Converção..
	 */
	private String shapeFileDBF;

	private String shapeFileSHX;

	/**
	 * Define o objeto de referencia.
	 */
	@ManyToOne(targetEntity = TipoEmpreendimento.class)
	@JoinColumn(name = "fkTipoEmpreendimento")
	private TipoEmpreendimento tipoEmpreendimento = new TipoEmpreendimento();

	/**
	 * Define o objeto de referencia.
	 */
	@ManyToOne(targetEntity = SituacaoEmpreendimento.class)
	@JoinColumn(name = "fkSituacaoEmpreendimento")
	private SituacaoEmpreendimento situacaoEmpreendimento;

	/**
	 * Define o objeto de referencia.
	 */
	@ManyToOne(targetEntity = Projecao.class)
	@JoinColumn(name = "fkProjecao")
	private Projecao projecao;

	@JoinColumn(name = "car_id")
	@ManyToOne(targetEntity = CAR.class)
	private CAR car;


	/**
	 * Define se o objeto está ativo ou inativo. A exclusão deste objeto é
	 * lógica.
	 */
	private Boolean active;

	/**
	 * Área do imóvel informada no formulário.
	 */
	private Double areaInformada;

	/**
	 * Área do imóvel calculada através do shapefile informado no formulário.
	 */
	private Double areaCalculada;

	@OneToMany(mappedBy = "empreendimento")
	private List<ProcessoEmpreendimento> processosEmpreendimento = new ArrayList<>();

	private boolean possuiProcessoForaDoSiriema;

	private Boolean contemObrasLineares;

	@Transient
	private String wkt;

	@Transient
	private  String projecaoStr;

	@Transient
	private  Integer carId;

	public Empreendimento() {

	}

	public Empreendimento(String wkt, String projecaoStr) {
		this.wkt = wkt;
		this.projecaoStr = projecaoStr;
	}

	/**
	 *
	 * Retorna o valor do pkEmpreendimento.
	 *
	 * @return Integer
	 */
	public Integer getPkEmpreendimento() {
		return this.id;
	}

	/**
	 * Define o valor do atributo pkEmpreendimento.
	 *
	 * @param pkEmpreendimento
	 *            Integer
	 */
	public void setPkEmpreendimento(Integer pkEmpreendimento) {
		this.id = pkEmpreendimento;
	}

	/**
	 * Retorna o valor do nome.
	 *
	 * @return String
	 */
	public String getNome() {
		return this.nome;
	}

	/**
	 * Define o valor do atributo nome.
	 *
	 * @param nome
	 *            String
	 */
	public void setNome(String nome) {
		this.nome = nome;
	}

	/**
	 * Retorna o valor do investimento.
	 *
	 * @return String
	 */
	public Double getInvestimento() {
		return this.investimento;
	}

	/**
	 * Define o valor do atributo investimento.
	 *
	 * @param investimento
	 *            String
	 */
	public void setInvestimento(Double investimento) {
		this.investimento = investimento;
	}

	/**
	 * Retorna o valor atributo/objeto shapeFileDBF
	 *
	 * @return String
	 */
	public String getShapeFileDBF() {
		return shapeFileDBF;
	}

	/**
	 * Define o valor atributo/objeto shapeFileDBF
	 *
	 * @param shapeFileDBF
	 */
	public void setShapeFileDBF(String shapeFileDBF) {
		this.shapeFileDBF = shapeFileDBF;
	}

	/**
	 * Retorna o valor atributo/objeto shapeFileSHP
	 *
	 * @return String
	 */
	public String getShapeFileSHP() {
		return shapeFileSHP;
	}

	/**
	 * Define o valor atributo/objeto shapeFileSHP
	 *
	 * @param shapeFileSHP
	 */
	public void setShapeFileSHP(String shapeFileSHP) {
		this.shapeFileSHP = shapeFileSHP;
	}

	/**
	 * Retorna o valor atributo/objeto active
	 *
	 * @return Integer
	 */
	public Boolean getActive() {
		return active;
	}

	/**
	 * Define o valor atributo/objeto active
	 *
	 * @param active
	 */
	public void setActive(Boolean active) {
		this.active = active;
	}

	/**
	 * Define o valor do atributo/objeto tipoEmpreendimento.
	 *
	 * @param tipoEmpreendimento
	 *            TipoEmpreendimento
	 */
	public void setTipoEmpreendimento(TipoEmpreendimento tipoEmpreendimento) {
		this.tipoEmpreendimento = tipoEmpreendimento;
	}

	/**
	 * Retorna o valor do objeto tipoEmpreendimento.
	 *
	 * @return TipoEmpreendimento
	 */
	public TipoEmpreendimento getTipoEmpreendimento() {
		return this.tipoEmpreendimento;
	}

	/**
	 * Define o valor do atributo/objeto situacaoEmpreendimento.
	 *
	 * @param situacaoEmpreendimento
	 *            SituacaoEmpreendimento
	 */
	public void setSituacaoEmpreendimento(
			SituacaoEmpreendimento situacaoEmpreendimento) {
		this.situacaoEmpreendimento = situacaoEmpreendimento;
	}

	/**
	 * Retorna o valor do objeto situacaoEmpreendimento.
	 *
	 * @return SituacaoEmpreendimento
	 */
	public SituacaoEmpreendimento getSituacaoEmpreendimento() {
		return this.situacaoEmpreendimento;
	}

	/**
	 * Retorna o valor do atributo/objeto areaCalculada.
	 *
	 * @return String
	 */
	public Double getAreaCalculada() {
		return areaCalculada;
	}

	/**
	 * Define o valor do atributo/objeto areaCalculada
	 *
	 * @param areaCalculada
	 */
	public void setAreaCalculada(Double areaCalculada) {
		this.areaCalculada = areaCalculada;
	}

	/**
	 * Retorna o valor do atributo/objeto areaInformada
	 *
	 * @return String
	 */
	public Double getAreaInformada() {
		return areaInformada;
	}

	public String getAreaInformadaFMT() {
		if(areaInformada != null) {
			DecimalFormat df = new DecimalFormat( "0.0000" );
			df.setRoundingMode( RoundingMode.HALF_EVEN );
			return df.format( areaInformada );
		}

		return "";
	}

	/**
	 * Define o valor do atributo/objeto areaInformada
	 *
	 * @param areaInformada
	 */
	public void setAreaInformada(Double areaInformada) {
		this.areaInformada = areaInformada;
	}

	/**
	 * Retorna o nome do tipo de empreendimento
	 *
	 * @return String
	 */
	public String getNomeTipoEmpreendimento() {
		String nome = "";
		if (this.tipoEmpreendimento != null) {
			nome = tipoEmpreendimento.getNome();
		}
		return nome;
	}

	/**
	 * Retorna o nome da situação do empreendimento
	 *
	 * @return String
	 */
	public String getNomeSituacaoEmpreendimento() {
		String nome = "";
		if (this.situacaoEmpreendimento != null) {
			nome = situacaoEmpreendimento.getNome();
		}
		return nome;
	}

	/**
	 * Retorna o valor atributo/objeto projecao
	 *
	 * @return
	 */
	public Projecao getProjecao() {
		return projecao;
	}

	/**
	 * Define o valor atributo/objeto projecao
	 *
	 * @param projecao
	 */
	public void setProjecao(Projecao projecao) {
		this.projecao = projecao;
	}

	public String getShapeFileSHX() {
		return shapeFileSHX;
	}

	public void setShapeFileSHX(String shapeFileSHX) {
		this.shapeFileSHX = shapeFileSHX;
	}

	/**
	 * Entidade que identifica os Imóveis que o Empreendimento faz parte.
	 */
	@OneToMany(mappedBy = "empreendimento", cascade = { CascadeType.PERSIST, CascadeType.REMOVE })
	@JsonManagedReference(value = "Empreendimento.empreendimentoImoveis")
	private List<EmpreendimentoImovel> empreendimentoImoveis = new ArrayList<EmpreendimentoImovel>();

	/**
	 *
	 */
	public List<EmpreendimentoImovel> getEmpreendimentoImoveis() {
		return empreendimentoImoveis;
	}

	/**
	 * Entidade que representa as Bacias e Sub-Bacias que o Empreendimento faz parte.
	 */
	@OneToMany(mappedBy = "empreendimento", cascade = { CascadeType.PERSIST, CascadeType.REMOVE })
	private List<EmpreendimentoBacia> empreendimentoBacias = new ArrayList<EmpreendimentoBacia>();

	/**
	 *
	 */
	public List<EmpreendimentoBacia> getEmpreendimentoBacias() {
		return empreendimentoBacias;
	}

	/**
	 * Entidade que identifica os Municípios que o Empreendimento faz parte.
	 */
	@OneToMany(mappedBy = "empreendimento", cascade = { CascadeType.PERSIST, CascadeType.REMOVE })
	private List<EmpreendimentoMunicipio> empreendimentoMunicipios = new ArrayList<EmpreendimentoMunicipio>();

	/**
	 *
	 */
	public List<EmpreendimentoMunicipio> getEmpreendimentoMunicipios() {
		return empreendimentoMunicipios;
	}

	/**
	 * Entidade que identifica os Municípios que o Empreendimento faz parte.
	 */
	@OneToMany(mappedBy = "empreendimento", cascade = { CascadeType.PERSIST, CascadeType.REMOVE })
	private List<PessoaEmpreendimento> pessoaEmpreendimentos = new ArrayList<PessoaEmpreendimento>();

	/**
	 *
	 */
	public List<PessoaEmpreendimento> getPessoaEmpreendimentos() {
		return pessoaEmpreendimentos;
	}
	
	public String getEmpreendimentoMunicipiosFormatados(){
		String formatado = "";
		for(EmpreendimentoMunicipio em : empreendimentoMunicipios){
			formatado += em.getMunicipio().getNome()+", ";
		}
		formatado = formatado.substring(0, formatado.length()-2);
		return formatado;
	}

	public String getEmpreendimentoBaciasFormatados(){
		String formatado = "";
		for(EmpreendimentoBacia em : empreendimentoBacias){
			formatado += em.getBacia().getNome()+", ";
		}

		if(formatado != "") {
			formatado = formatado.substring( 0, formatado.length() - 2 );
		}else{
			return "---";
		}
		return formatado;
	}

	public boolean possuiShapefile() {
		return (this.shapeFileSHP != null
				&& this.shapeFileSHX != null
				&& this.shapeFileDBF != null);
	}

	public CAR getCar() {
		return car;
	}

	public void setCar(CAR car) {
		this.car = car;
	}

	public boolean isPossuiProcessoForaDoSiriema() {
		return possuiProcessoForaDoSiriema;
	}

	public void setPossuiProcessoForaDoSiriema(boolean possuiProcessoForaDoSiriema) {
		this.possuiProcessoForaDoSiriema = possuiProcessoForaDoSiriema;
	}

	public List<ProcessoEmpreendimento> getProcessosEmpreendimento() {
		return processosEmpreendimento;
	}

	public void setProcessosEmpreendimento(List<ProcessoEmpreendimento> processosEmpreendimento) {
		this.processosEmpreendimento = processosEmpreendimento;
	}

	public Boolean getContemObrasLineares() {
		return contemObrasLineares;
	}

	public void setContemObrasLineares(Boolean contemObrasLineares) {
		this.contemObrasLineares = contemObrasLineares;
	}

	public String getWkt() {
		return wkt;
	}

	public void setWkt(String wkt) {
		this.wkt = wkt;
	}

	public String getProjecaoStr() {
		return projecaoStr;
	}

	public void setProjecaoStr(String projecaoStr) {
		this.projecaoStr = projecaoStr;
	}

	public Integer getCarId() {
		return carId;
	}

	public void setCarId(Integer carId) {
		this.carId = carId;
	}
}