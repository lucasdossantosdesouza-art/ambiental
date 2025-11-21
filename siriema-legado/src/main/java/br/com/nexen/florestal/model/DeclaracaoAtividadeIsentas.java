package br.com.nexen.florestal.model;

import java.io.Serializable;
import java.util.Date;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.Map;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

import br.com.nexen.xfweb.util.QueryUtil;
import br.com.nexen.xfweb.util.paging.Filter;
import br.com.nexen.xfweb.util.paging.FilterCriteria;
import br.com.nexen.xfweb.util.paging.PageIterator;

/**
 * <p>
 * Title: Model de representação da entidade DeclaracaoAtividadeIsentas .
 * </p>
 * <p>
 * Project: Controle Florestal. Sistema de Controle Florestal.
 * </p>
 * <p>
 * Description: Essa entidade representa uma Declaração Emitida para Uma Atividade que está Isenta de
 * Licenciamento Ambiental
 * </p>
 * <p>
 * Copyright: SGI-Imasul/MS - dez/2011
 * </p>
 * 
 * @author Marcelo C. Souza
 * @version 1.0
 */

@Entity
@Table( name = "f_DeclaracaoAtividadeIsentas" )
@NamedQueries({
@NamedQuery(name="DeclaracaoAtividadeIsentas.findByCodigoSeguranca",query="Select d From DeclaracaoAtividadeIsentas d Where d.codigoSeguranca = :codigoSeguranca ")
}
)
public class DeclaracaoAtividadeIsentas implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1915462123343978635L;

	@Id
	@GeneratedValue( strategy = GenerationType.IDENTITY )
	private Integer pkDeclaracaoAtividadeIsentas;

	private String numero;

	@ManyToOne( targetEntity = Pessoa.class )
	@JoinColumn( name = "fkPessoa" )
	private Pessoa pessoa;

	@ManyToOne( targetEntity = AtividadeIsentas.class )
	@JoinColumn( name = "fkAtividadeIsentas" )
	private AtividadeIsentas atividadeIsentas;

	private Integer status;

	public static int EMITIDO = 0;

	public static int CANCELADO = 1;

	@Temporal( TemporalType.TIMESTAMP )
	private Date dataDeclaracao;
	
	private String codigoSeguranca;

	public Integer getPkDeclaracaoAtividadeIsentas() {
		return pkDeclaracaoAtividadeIsentas;
	}

	public void setPkDeclaracaoAtividadeIsentas( Integer pkDeclaracaoAtividadeIsentas ) {
		this.pkDeclaracaoAtividadeIsentas = pkDeclaracaoAtividadeIsentas;
	}

	public String getNumero() {
		return numero;
	}

	public void setNumero( String numero ) {
		this.numero = numero;
	}

	public AtividadeIsentas getAtividadeIsentas() {
		return atividadeIsentas;
	}

	public void setAtividadeIsentas( AtividadeIsentas atividadeIsentas ) {
		this.atividadeIsentas = atividadeIsentas;
	}

	public Pessoa getPessoa() {
		return pessoa;
	}

	public void setPessoa( Pessoa pessoa ) {
		this.pessoa = pessoa;
	}

	/**
	 * Retorna o objeto desta classe pela Primary Key.
	 * 
	 * @param pk
	 *            Integer Identificador do objeto.
	 * @return DeclaracaoAtividadeIsentas
	 */
	public static DeclaracaoAtividadeIsentas findByPrimaryKey( Integer pk ) {
		return QueryUtil.find( DeclaracaoAtividadeIsentas.class, pk );
	}

	/**
	 * Retorna todos os objetos desta classe.
	 * 
	 * @return PageIterator
	 */
	public static PageIterator<DeclaracaoAtividadeIsentas> findAll( Filter filter ) {
		return new PageIterator<DeclaracaoAtividadeIsentas>( DeclaracaoAtividadeIsentas.class, filter );
	}

	/**
	 * Retorna todos os objetos desta classe.
	 * 
	 * @return Iterator
	 */
	public static Iterator<DeclaracaoAtividadeIsentas> findAll() {
		String order[] = { "numero" };
		return QueryUtil.<DeclaracaoAtividadeIsentas> findAll( DeclaracaoAtividadeIsentas.class, order ).listIterator();
	}

	/**
	 * Retorna o objeto como um texto (campos e valores).
	 * 
	 * @return String
	 */
	@Override
	public String toString() {
		return "pkDeclaracaoAtividadeIsentas = [" + this.pkDeclaracaoAtividadeIsentas + "], numero = ["
				+ this.numero + "], fkAtividadeIsentas = [" + this.atividadeIsentas.getPkAtividadeIsentas()
				+ "], dataDeclaracao = [" + this.dataDeclaracao + "], fkPessoa = ["
				+ this.pessoa.getPkPessoa() + "]";
	}

	public String getNomeStatus() {
		String nomeStatus = "";
		switch( this.status ) {
		case 0:
			nomeStatus = "EMITIDO";
			break;
		case 1:
			nomeStatus = "CANCELADO";
			break;
		}
		return nomeStatus;
	}

	public Date getDataDeclaracao() {
		return dataDeclaracao;
	}

	public void setDataDeclaracao( Date dataDeclaracao ) {
		this.dataDeclaracao = dataDeclaracao;
	}

	public String getCodigoSeguranca() {
		return codigoSeguranca;
	}

	public void setCodigoSeguranca(String codigoSeguranca) {
		this.codigoSeguranca = codigoSeguranca;
	}

	public Integer getStatus() {
		return status;
	}

	public void setStatus( Integer status ) {
		this.status = status;
	}

	public static PageIterator<DeclaracaoAtividadeIsentas> findAllPlus( Filter filter ) {
		Map<String, FilterCriteria> parameters = filter.getParameters();
		String qry = "Select dai From DeclaracaoAtividadeIsentas dai";
		boolean where = false;

		// Criteria criteria = new Criteria();
		FilterCriteria tipo = parameters.get( "tipo" );
		FilterCriteria nome = parameters.get( "nome" );
		FilterCriteria razaoSocial = parameters.get( "razaoSocial" );
		FilterCriteria cpf = parameters.get( "cpf" );
		FilterCriteria cnpj = parameters.get( "cnpj" );
		FilterCriteria passaporte = parameters.get( "passaporte" );
		FilterCriteria identificacaoEstrangeira = parameters.get( "identificacaoEstrangeira" );
		FilterCriteria numero = parameters.get( "numero" );
		FilterCriteria status = parameters.get( "status" );

		if ( ( ( nome != null ) && ( !nome.equals( "" ) ) )
				|| ( ( razaoSocial != null ) && ( !razaoSocial.equals( "" ) ) ) ) {
			/** SE FOR FILTRADO POR NOME * */
			if ( ( nome != null ) && ( !nome.equals( "" ) ) ) {
				if ( !where ) {
					qry = qry + " Where ";
					where = true;
				} else {
					qry = qry + " And ";
				}

				qry =
						qry + "dai.pessoa.pkPessoa in ("
								+ "Select p From PessoaFisica p Where p.nome like concat(concat(%,:nome),%)"
								+ ")";
			}

			/** SE FOR FILTRADO POR RAZAO SOCIAL * */
			if ( ( razaoSocial != null ) && ( !razaoSocial.equals( "" ) ) ) {
				if ( !where ) {
					qry = qry + " Where ";
					where = true;
				} else {
					qry = qry + " And ";
				}

				qry =
						qry
								+ "dai.pessoa.pkPessoa in ("
								+ "Select p From PessoaJuridica p Where p.razaoSocial like concat(concat(%,:razaoSocial,%)"
								+ ")";
			}

		}

		if ( ( tipo != null ) && ( !tipo.equals( "" ) ) ) {

			/** SE FOR FILTRADO POR TIPO * */
			if ( !where ) {
				qry = qry + " Where ";
				where = true;
			} else {
				qry = qry + " And ";
			}

			qry = qry + " dai.pessoa.tipo is not null ";
			qry = qry + " And ";

			/** SE FOR FILTRADO POR CPF/CNPJ/IDENTIFICACAO ESTRANGEIRA * */
			if ( cpf != null ) {
				qry =
						qry + "dai.pessoa.pkPessoa in (" + "Select p From PessoaFisica p Where p.cpf = :cpf"
								+ ")";
			} else if ( passaporte != null ) {
				qry =
						qry + "dai.pessoa.pkPessoa in ("
								+ "Select p From PessoaFisica p Where p.passaporte = :passaporte " + ")";
			} else if ( cnpj != null ) {
				qry =
						qry + "dai.pessoa.pkPessoa in ("
								+ "Select p From PessoaJuridica p Where p.cnpj = :cnpj " + ")";
			} else if ( identificacaoEstrangeira != null ) {
				qry =
						qry
								+ "dai.pessoa.pkPessoa in ("
								+ "Select p From PessoaJuridica p Where p.identificacaoEstrangeira = :identificacaoEstrangeira "
								+ ")";
			}

		}

		if ( ( numero != null ) && ( !numero.equals( "" ) ) ) {
			/** SE FOR FILTRADO PELO NUMERO Da DECLARAÇÃO DE ATIVIDADE DE ISENTAS **/
			String n = numero.getValue().toString();
			int tamanho = n.length();
			for ( int i = 0; i < 10 - tamanho; i++ ) {
				n = "0" + n;
			}
			if ( !where ) {
				qry = qry + " Where ";
				where = true;
			} else {
				qry = qry + " And ";
			}
			qry = qry + " dai.numero = :numero ";
		}

		if ( ( status != null ) && ( !status.equals( "" ) ) ) {
			if ( !where ) {
				qry = qry + " Where ";
				where = true;
			} else {
				qry = qry + " And ";
			}
			qry = qry + " dai.status = :status ";
		}

		return new PageIterator<DeclaracaoAtividadeIsentas>( DeclaracaoAtividadeIsentas.class, filter, qry, "dai" );
	}

	public static DeclaracaoAtividadeIsentas findByCodigoSeguranca(String codigoSeguranca){
		Map <String, Object> map = new Hashtable<String, Object>();
		map.put("codigoSeguranca", codigoSeguranca);
		
		return QueryUtil.getSingleResultFromNamedQuery("DeclaracaoAtividadeIsentas.findByCodigoSeguranca", map);
	}
	
}
