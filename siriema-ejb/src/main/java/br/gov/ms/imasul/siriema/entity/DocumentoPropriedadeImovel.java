package br.gov.ms.imasul.siriema.entity;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.persistence.*;

import org.apache.commons.lang.builder.HashCodeBuilder;

import br.gov.ms.imasul.siriema.domain.TipoCartorio;
import br.gov.ms.sgi.crud.annotation.SQLDate;
import br.gov.ms.sgi.crud.diff.DiffAsValueObject;
import br.gov.ms.sgi.crud.entity.BaseEntity;

/**
 * Entidade que representa um documento que comprova a propriedade, posse ou concessão do Imóvel
 */
@Entity
@Table(name = "f_DocumentoPropriedadeImovel")
@NamedQueries({
	@NamedQuery(name = "DocumentoPropriedadeImovel.findAllByCAR", query = "Select a1 From DocumentoPropriedadeImovel a1 Where a1.cAR = :cAR")
})
public class DocumentoPropriedadeImovel extends BaseEntity implements DiffAsValueObject {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	/**
	 * Arquivo que comprove a propriedade/posse.
	 */
	private String arquivo;
		
	/**
	 * Data do documento
	 */
	@SQLDate(message = "Data do Documento - A data informada não é válida.")
	@Temporal(TemporalType.TIMESTAMP)
	private Date data;
		
	/**
	 * Nome do Cartório da Escritura do Imóvel.
	 */
	private String nomeCartorio;
		
	/**
	 * Numero da Matrícula/Registro.
	 */
	private String matriculaCartorio;
		
	/**
	 * Livro da Escritura do Imóvel.
	 */
	private String livroCartorio;
		
	/**
	 * Folha do Livro da Escritura do Imóvel.
	 */
	private String folhaCartorio;
		
	/**
	 * Número de inscrição do Imóvel no Cadastro de Imóvel Rural do INCRA.
	 */
	private String numeroCCIR;
	
	/**
	 * Número de Inscrição na Receita Federal.
	 */
	private String nirf;
		
	/**
	 * Área Total Matriculada em hectare (ha) na Escritura do Imóvel.
	 */
	private Double areaTotal;
	
	/**
	 * Especifica se o perímrtro do Imóvel é certificado pelo INCRA.
	 */
	private Boolean perimetroCertificado;
		
	/**
	 * Número de Certificação do INCRA.
	 */
	private String numeroCertificacao;
		
	/**
	 * Documentos que comprovam propriedade/posse associados ao CAR
	 */
	@JoinColumn(name = "cAR_id")
	@ManyToOne(targetEntity = CAR.class)
	private CAR cAR;
				
	/**
	 * Identifica  o município do cartório
	 */
	@JoinColumn(name = "municipioCartorio_id")
	@ManyToOne(targetEntity = Municipio.class)
	private Municipio municipioCartorio;
				
	/**
	 * Orgão expeditor do documento.
	 */
	@JoinColumn(name = "orgao_id")
	@ManyToOne(targetEntity = Orgao.class)
	private Orgao orgao;
				
	/**
	 * Identifica  o tipo de Cartório
	 */
	@Column(name = "tipoCartorio_id")
	@Enumerated(EnumType.ORDINAL)
	private TipoCartorio tipoCartorio;
				
	/**
	 * Identifica  o tipo de documento de propriedade/posse.
	 */
	@JoinColumn(name = "relacaoPosse_id")
	@ManyToOne(targetEntity = RelacaoPosse.class)
	private RelacaoPosse relacaoPosse;

	/**
	 * 
	 */
	public String getArquivo() {
		return this.arquivo;
	}

	/**
	 * 
	 */
	public void setArquivo(String arquivo) {
		this.arquivo = arquivo;
	}
		
	/**
	 * 
	 */
	public Date getData() {
		return this.data;
	}

	/**
	 * 
	 */
	public void setData(Date data) {
		this.data = data;
	}
		
	/**
	 * 
	 */
	public String getNomeCartorio() {
		return this.nomeCartorio;
	}

	/**
	 * 
	 */
	public void setNomeCartorio(String nomeCartorio) {
		this.nomeCartorio = nomeCartorio;
	}
		
	/**
	 * 
	 */
	public String getMatriculaCartorio() {
		return this.matriculaCartorio;
	}

	/**
	 * 
	 */
	public void setMatriculaCartorio(String matriculaCartorio) {
		this.matriculaCartorio = matriculaCartorio;
	}
		
	/**
	 * 
	 */
	public String getLivroCartorio() {
		return this.livroCartorio;
	}

	/**
	 * 
	 */
	public void setLivroCartorio(String livroCartorio) {
		this.livroCartorio = livroCartorio;
	}
		
	/**
	 * 
	 */
	public String getFolhaCartorio() {
		return this.folhaCartorio;
	}

	/**
	 * 
	 */
	public void setFolhaCartorio(String folhaCartorio) {
		this.folhaCartorio = folhaCartorio;
	}
		
	/**
	 * 
	 */
	public String getNumeroCCIR() {
		return this.numeroCCIR;
	}

	/**
	 * 
	 */
	public void setNumeroCCIR(String numeroCCIR) {
		this.numeroCCIR = numeroCCIR;
	}
	
	/**
	 * 
	 */
	public String getNirf() {
		return this.nirf;
	}

	/**
	 * 
	 */
	public void setNirf(String nirf) {
		this.nirf = nirf;
	}
		
	/**
	 * 
	 */
	public Double getAreaTotal() {
		return this.areaTotal;
	}

	/**
	 * 
	 */
	public void setAreaTotal(Double areaTotal) {
		this.areaTotal = areaTotal;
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
	public Municipio getMunicipioCartorio() {
		return this.municipioCartorio;
	}

	/**
	 * 
	 */
	public void setMunicipioCartorio(Municipio municipioCartorio) {
		this.municipioCartorio = municipioCartorio;
	}
					
	/**
	 * 
	 */
	public Orgao getOrgao() {
		return this.orgao;
	}

	/**
	 * 
	 */
	public void setOrgao(Orgao orgao) {
		this.orgao = orgao;
	}
					
	/**
	 * 
	 */
	public TipoCartorio getTipoCartorio() {
		return this.tipoCartorio;
	}

	/**
	 * 
	 */
	public void setTipoCartorio(TipoCartorio tipoCartorio) {
		this.tipoCartorio = tipoCartorio;
	}
	
					
	public RelacaoPosse getRelacaoPosse() {
		return relacaoPosse;
	}

	public void setRelacaoPosse(RelacaoPosse relacaoPosse) {
		this.relacaoPosse = relacaoPosse;
	}

	/**
	 * @return the perimetroCertificado
	 */
	public Boolean getPerimetroCertificado() {
		return perimetroCertificado;
	}

	/**
	 * @param perimetroCertificado the perimetroCertificado to set
	 */
	public void setPerimetroCertificado(Boolean perimetroCertificado) {
		this.perimetroCertificado = perimetroCertificado;
	}

	/**
	 * @return the numeroCertificacao
	 */
	public String getNumeroCertificacao() {
		return numeroCertificacao;
	}

	/**
	 * @param numeroCertificacao the numeroCertificacao to set
	 */
	public void setNumeroCertificacao(String numeroCertificacao) {
		this.numeroCertificacao = numeroCertificacao;
	}

	/**
	 * Entidade que relaciona pessoa e documento 
	 */
	@OneToMany(mappedBy = "documentoPropriedadeImovel", cascade = { CascadeType.PERSIST, CascadeType.REMOVE },orphanRemoval = true)
	private List<DocumentoPropriedadePessoa> documentoPropriedadePessoas = new ArrayList<DocumentoPropriedadePessoa>();
	
	/**
	 * 
	 */
	public List<DocumentoPropriedadePessoa> getDocumentoPropriedadePessoas() {
		return documentoPropriedadePessoas;
	}

	/**
	 * @see br.gov.ms.sgi.crud.diff.DiffAsValueObject#diffsum()
	 */
	@Override
	public int diffsum() {
		return new HashCodeBuilder()
					.append(relacaoPosse)
					.append(data)
						.toHashCode();
	}
	
	public List<Pessoa> getPessoas(List<DocumentoPropriedadePessoa> documentoPropriedadePessoas){
		List<Pessoa> pessoas = new ArrayList<Pessoa>();
		for (DocumentoPropriedadePessoa documentoPropriedadePessoa : documentoPropriedadePessoas) {
				pessoas.add(documentoPropriedadePessoa.getPessoa());
		}
		return pessoas;
	}

}
		