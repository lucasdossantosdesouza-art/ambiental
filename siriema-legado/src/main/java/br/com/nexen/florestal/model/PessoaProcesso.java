package br.com.nexen.florestal.model;

import java.io.Serializable;
import java.util.*;

import javax.persistence.*;

import br.com.nexen.xfweb.util.QueryUtil;
import br.com.nexen.xfweb.util.paging.Filter;
import br.com.nexen.xfweb.util.paging.FilterCriteria;
import br.com.nexen.xfweb.util.paging.PageIterator;
import org.apache.commons.lang.StringUtils;

/**
 * <p>
 * Title: Model de representação da entidade PessoaProcesso.
 * </p>
 * <p>
 * Project: Controle Florestal. Sistema de Controle Florestal.
 * </p>
 * <p>
 * Description: Essa entidade representa a associação entre uma pessoa e um processo. .
 * </p>
 * <p>
 * Copyright: Nexen Tecnologia LTDA. Copyright (c) 2004
 * </p>
 * <p>
 * Company: Nexen Tecnologia
 * </p>
 * 
 * @author Letícia
 * @version 1.0
 * @see Processo
 * @see Papel
 * @see Pessoa
 */
@NamedQueries( {
		@NamedQuery( name = "findByProcessoPapel", query = "Select pp From PessoaProcesso pp "
				+ " Where pp.processo.pkProcesso = :pkProcesso " + "   and pp.papel.pkPapel = :pkPapel" ),
		@NamedQuery( name = "findPessoaProcessoByPkProcesso", query = "Select pp From PessoaProcesso pp "
				+ " Where pp.processo.pkProcesso = :pkProcesso " ),
		@NamedQuery( name = "findPessoaProcessoByPessoaProcesso", query = "Select pp From PessoaProcesso pp "
				+ " Where pp.pessoa.pkPessoa = :pkPessoa and pp.processo.pkProcesso = :pkProcesso" ),
		@NamedQuery( name = "findPessoaProcessoByProcesso", query = "Select pp From PessoaProcesso pp "
				+ " Where pp.processo.pkProcesso = :pkProcesso and pp.pessoa.pkPessoa != :pkRequerenteProcesso" )
} )
@Entity
@Table( name = "f_PessoaProcesso" )
public class PessoaProcesso implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 2123739910842710286L;

	/**
	 * Chave primária da entidade (artificial – seqüência).
	 */

	@Id
	@GeneratedValue( strategy = GenerationType.IDENTITY )
	private Integer pkPessoaProcesso;


	@Transient
	private Integer status;

	/**
	 * Define o objeto de referencia.
	 */

	@ManyToOne( targetEntity = Processo.class )
	@JoinColumn( name = "fkProcesso" )
	private Processo processo;

	/**
	 * Define o objeto de referencia.
	 */

	@ManyToOne( targetEntity = Papel.class )
	@JoinColumn( name = "fkPapel" )
	private Papel papel;

	/**
	 * Define o objeto de referencia.
	 */

	@ManyToOne( targetEntity = Pessoa.class )
	@JoinColumn( name = "fkPessoa" )
	private Pessoa pessoa;

	public PessoaProcesso() {
		super();
	}

	public PessoaProcesso(Processo processo, Pessoa pessoa, Papel papel) {
		this();
		this.processo = processo;
		this.pessoa = pessoa;
		this.papel = papel;
	}

	/**
	 * Retorna o valor do pkPessoaProcesso.
	 * 
	 * @return Integer
	 */
	public Integer getPkPessoaProcesso() {
		return this.pkPessoaProcesso;
	}

	/**
	 * Define o valor do atributo pkPessoaProcesso.
	 * 
	 * @param pkPessoaProcesso
	 *            Integer
	 */
	public void setPkPessoaProcesso( Integer pkPessoaProcesso ) {
		this.pkPessoaProcesso = pkPessoaProcesso;
	}

	/**
	 * Define o valor do atributo/objeto processo.
	 * 
	 * @param processo
	 *            Processo
	 */
	public void setProcesso( Processo processo ) {
		this.processo = processo;
	}

	/**
	 * Retorna o valor do objeto processo.
	 * 
	 * @return Processo
	 */
	public Processo getProcesso() {
		return this.processo;
	}

	/**
	 * Define o valor do atributo/objeto papel.
	 * 
	 * @param papel
	 *            Papel
	 */
	public void setPapel( Papel papel ) {
		this.papel = papel;
	}

	/**
	 * Retorna o valor do objeto papel.
	 * 
	 * @return Papel
	 */
	public Papel getPapel() {
		return this.papel;
	}

	/**
	 * Define o valor do atributo/objeto pessoa.
	 * 
	 * @param pessoa
	 *            Pessoa
	 */
	public void setPessoa( Pessoa pessoa ) {
		this.pessoa = pessoa;
	}

	/**
	 * Retorna o valor do objeto pessoa.
	 * 
	 * @return Pessoa
	 */
	public Pessoa getPessoa() {
		return this.pessoa;
	}

	/**
	 * Retorna o objeto como um texto (campos e valores).
	 * 
	 * @return String
	 */
	@Override
	public String toString() {
		return "pkPessoaProcesso = [" + this.pkPessoaProcesso + "]";
	}

	/**
	 * Retorna todos os objetos desta classe.
	 * 
	 * @return Iterator
	 */
	public static Iterator<PessoaProcesso> findAll() {
		String order[] = { "" };
		return QueryUtil.<PessoaProcesso> findAll( PessoaProcesso.class, order ).listIterator();
	}

	/**
	 * Retorna todos os objetos desta classe.
	 * 
	 * @return PageIterator
	 */
	public static PageIterator<PessoaProcesso> findAll( Filter filter ) {
		return new PageIterator<PessoaProcesso>( PessoaProcesso.class, filter );
	}

	/**
	 * Retorna o objeto desta classe pela Primary Key.
	 * 
	 * @param pk
	 *            Integer Identificador do objeto.
	 * @return PessoaProcesso
	 */
	public static PessoaProcesso findByPrimaryKey( Integer pk ) {
		return QueryUtil.find( PessoaProcesso.class, pk );
	}

	/**
	 * Retorna todos os objetos desta classe pela pkProcesso.
	 * 
	 * @return Iterator
	 */
	public static List<PessoaProcesso> findPessoaProcessoByPkProcesso( Integer pkProcesso ) {
		Map<String, Object> map = new HashMap<String, Object>();
		map.put( "pkProcesso", pkProcesso );
		return QueryUtil.<PessoaProcesso> getResultListFromNamedQuery( "findPessoaProcessoByPkProcesso", map );
	}

	/**
	 * Retorna os Processos que atendem aos filtros passados por parametros
	 * 
	 * @param filter
	 * @return PageIterator
	 */
	public static PageIterator<PessoaProcesso> findAllPlus( Filter filter ) {
		Map<String, FilterCriteria> parameters = filter.getParameters();

		//Deverá ser refatorado o xfweb-framework. Hoje, se o atributo vem nulo o método ascending() retorna false. Porém quando usa via reflection vem nulo.
//		Para não afetar a lógica de todas as telas que usam o método findAllPlus, adotou-se esta solução paleativa. REVER
		if(!filter.ascending()){
			filter.setAscending(false);
		}

		FilterCriteria requerente = parameters.get( "requerente" );
		FilterCriteria pkPessoa = parameters.get( "pkPessoa" );
		FilterCriteria tipoIdentificacao = parameters.get( "tipoIdentificacao" );
		parameters.remove( "tipoIdentificacao" );
		FilterCriteria spi = parameters.get( "spi" );
		FilterCriteria papel = parameters.get( "papel" );
		FilterCriteria papelOutros = parameters.get( "papelOutros" );
		parameters.remove( "papelOutros" );
		FilterCriteria numero = parameters.get( "numero" );
		FilterCriteria cpf = parameters.get( "cpf" );
		FilterCriteria cnpj = parameters.get( "cnpj" );
		FilterCriteria passaporte = parameters.get( "passaporte" );
		FilterCriteria identificacaoEstrangeira = parameters.get( "identificacaoEstrangeira" );
	//	FilterCriteria numeroImasul = parameters.get( "numeroImasul" );
		FilterCriteria tipoEmpreendimento = parameters.get( "tipoEmpreendimento" );
		FilterCriteria tipoProcesso = parameters.get( "tipoProcesso" );
		FilterCriteria centroInformacao = parameters.get( "centroInformacao" );
		FilterCriteria centroInformacaoPendente = parameters.get( "centroInformacaoPendente" );
		FilterCriteria etapa = parameters.get( "etapa" );
		FilterCriteria tecnico = parameters.get( "tecnico" ); // Tecnico que está Pendente de Aceitação do Encaminhamento do Processo
		FilterCriteria tecnicoCaminhoAnterior = parameters.get( "tecnicoCaminhoAnterior" ); // Tecnico que está Pendente de Aceitação do Encaminhamento do Processo
		FilterCriteria responsavelAtual = parameters.get( "responsavelAtual" ); // Tecnico que está com a Carga do Processo
		FilterCriteria statusProcesso = parameters.get( "statusProcesso" );
		FilterCriteria statusPagamento = parameters.get( "statusPagamento" );
		FilterCriteria preProcesso = parameters.get( "preProcesso" );
		FilterCriteria licencaEmitida = parameters.get( "licencaEmitida" );
		FilterCriteria licencaAssinada = parameters.get( "licencaAssinada" );
		FilterCriteria numeroLicenca = parameters.get( "numeroLicenca" );

		String qry = "Select pproc From PessoaProcesso pproc";

		boolean where = false;

		/**
		 * Filtrar pelo papel ou limpar a duplicidade do pessoa processo para pessoas com mais de um papel no processo
		 */

		if ( ( papelOutros !=null ) && (!papelOutros.getValue().equals( "" ) ) ) {  //Utilizado para Pesquisar Outros Papeis que não seja o Requerente (Resp.Tecn.,Procurador)
			papel = papelOutros;
			parameters.put("papel", papelOutros);
		}

		if ( ( papel != null ) && ( !papel.getValue().equals( "" ) ) ) {
			if ( !where )
				qry = qry + " Where ";
			else
				qry = qry + " And ";
			where = true;
			qry = qry + " ( pproc.papel.pkPapel = :papel )";
		} else {
			if ( !where )
				qry = qry + " Where ";
			else
				qry = qry + " And ";
			where = true;
			qry = qry + " ( pproc.papel.pkPapel = " +
					"( select MAX(pproc2.papel.pkPapel) " +
                       "  From PessoaProcesso pproc2 "+
                       " Where pproc.processo.pkProcesso = pproc2.processo.pkProcesso "+
                       " and pproc.pessoa.pkPessoa = pproc2.pessoa.pkPessoa ) " +
					" )";
		}

		/**
		 * Filtrar sempre pela pessoa (fkPessoa)
		 */

		if ( ( pkPessoa != null ) && ( !pkPessoa.getValue().equals( "" ) ) ) {
			if ( !where )
				qry = qry + " Where ";
			else
				qry = qry + " And ";
			where = true;
			qry = qry + " ( pproc.pessoa.pkPessoa = :pkPessoa )";
		}

		/** Pesquisa pelo numero spi */
		if ( ( spi != null ) && ( !spi.getValue().equals( "" ) ) ) {
			if ( !where )
				qry = qry + " Where ";
			else
				qry = qry + " And ";
			where = true;
			qry = qry + " ( pproc.processo.spi = :spi )";
		}

		/**
		 * Pesquisa pelo numero do processo
		 */
		if ( ( numero != null ) && ( !numero.getValue().equals( "" ) ) ) {
			if ( !where )
				qry = qry + " Where ";
			else
				qry = qry + " And ";
			where = true;
			qry = qry + " ( upper (pproc.processo.numero) like concat('%',concat(:numero,'%')))";
		}

		/**
		 * Pesquisa pelo numero Imasul
		 */
/*		if ( ( numeroImasul != null ) && ( !numeroImasul.getValue().equals( "" ) ) ) {
			if ( !where )
				qry = qry + " Where ";
			else
				qry = qry + " And ";
			where = true;
			qry = qry + " ( pproc.pessoa.numeroIMASUL = :numeroImasul )";
		}
*/
		/**
		 * Pesquisa pelo Tipo de Empreendimento
		 */
		if ( ( tipoEmpreendimento != null ) && ( !tipoEmpreendimento.getValue().equals( "" ) ) ) {
			if ( !where )
				qry = qry + " Where ";
			else
				qry = qry + " And ";
			where = true;
			qry =
					qry
							+ " ( pproc.processo.empreendimento.tipoEmpreendimento.pkTipoEmpreendimento = :tipoEmpreendimento )";
		}

		/**
		 * Pesquisa pelo Tipo de Processo
		 */
		if ( ( tipoProcesso != null ) && ( !tipoProcesso.getValue().equals( "" ) ) ) {
			if ( !where )
				qry = qry + " Where ";
			else
				qry = qry + " And ";
			where = true;
			qry = qry + " ( pproc.processo.tipoProcesso.pkTipoProcesso = :tipoProcesso )";
		}

		/**
		 * Pesquisa pelo Centro de Informação que está com a Carga do Processo
		 */
		if ( ( centroInformacao != null ) && ( !centroInformacao.getValue().equals( "" ) ) ) {
			if ( !where )
				qry = qry + " Where ";
			else
				qry = qry + " And ";
			where = true;

			qry =
					qry
							+ " ( (pproc.processo.caminho.centroInformacao.pkCentroInformacao = :centroInformacao) and (pproc.processo.caminho.tecnico is null) )";

		}

		/**
		 *  Pesquisa pelo ("Pauta Geral) -->
		 *  Possuir data de formação preenchida;
		 *	A tramitação atual (fkCaminho) do Processo esteja preenchida;
		 *	Essa tramitação deve possuir o campo fkTecnico vazio;
		 *	O campo fkCentroInformação (setor) deve ser igual ao Setor do Técnico logado no sistema;
		 *	O status do encaminhamento deve ser igual a aceito.
		 */
		if ( ( centroInformacaoPendente != null ) && ( !centroInformacaoPendente.getValue().equals( "" ) ) ) {
			if ( !where )
				qry = qry + " Where ";
			else
				qry = qry + " And ";
			where = true;

			qry =
					qry
							+ " pproc.processo.pkProcesso in ("
							+ " Select c.processo.pkProcesso From Caminho c LEFT JOIN c.tecnico tecnico"
							+ " Where c.processo.pkProcesso = pproc.processo.pkProcesso"
							+ " And (c.centroInformacao.pkCentroInformacao = :centroInformacaoPendente"
							+ " 	 and tecnico.pkPessoa is null "
							+ " 	 and c.dataSaida is null "
							+ "		 and c.statusEncaminhamento = br.com.nexen.florestal.model.Caminho.StatusEncaminhamento.ACEITO "
							+ " and c.processo.caminho is not null "
							+ " and c.processo.dataFormacao is not null "
							+")) ";

		}


		/**
		 * Pesquisa pela Etapa
		 */
		if ( ( etapa != null ) && ( !etapa.getValue().equals( "" ) ) ) {
			if ( !where )
				qry = qry + " Where ";
			else
				qry = qry + " And ";
			where = true;
			qry = qry + " ( pproc.processo.caminho.etapa.pkEtapa = :etapa )";
		}

		/**
		 *  Pesquisa pelo ("LicencaAssinada") --> Licencas Assinada
		 */
		if ( licencaAssinada != null ) {

			if ( !where )
				qry = qry + " Where ";
			else
				qry = qry + " And ";
			where = true;

		     qry += (licencaAssinada.getValue().equals("0")?"NOT ":"")+"EXISTS ("
						+" Select assinaturaDigitalLicenca from AssinaturaDigitalLicenca assinaturaDigitalLicenca, Licenca licenca"
						+" Where assinaturaDigitalLicenca.licenca = licenca" +
						"  AND licenca.processo = pproc.processo) ";

			parameters.remove( "licencaAssinada" );
		}

		/**
		 * Pesquisa pelo ("LicencaEmitida") --> Licencas emitidas
		 */
		if ( licencaEmitida != null ) {

			if ( !where )
				qry = qry + " Where ";
			else
				qry = qry + " And ";
			where = true;

			qry +=	(licencaEmitida.getValue().equals("0")?"NOT ":"")+"EXISTS ("
					  +" Select licenca from  Licenca licenca "
					  +" Where licenca.processo = pproc.processo)";

			parameters.remove( "licencaEmitida" );
		}

		/**
		 * Pesquisa pelo numero da Licença
		 */
		if ( ( numeroLicenca != null ) && ( !numeroLicenca.getValue().equals( "" ) ) ) {
			if ( !where )
				qry = qry + " Where ";
			else
				qry = qry + " And ";
			where = true;
			qry +=
					"EXISTS ("
					+" Select licenca from  Licenca licenca "
					+" Where licenca.processo = pproc.processo"
					+"  and licenca.numeracaoAnual like :numeroLicenca)";

			numeroLicenca.setValue(numeroLicenca.getValue()+"%");
		}

		/**
		 * Pesquisa pelo Tecnico Responsavel Atual (Tecnico que está com a Carga do Processo) ou por Padrão pela Pauta do Tecnico Logado
		 * Quando acessado pela opção Processo Ambiental Contexto Interno
		 */

		if ( ( responsavelAtual != null ) && ( !responsavelAtual.getValue().equals( "" ) ) ) {
			if ( !where )
				qry = qry + " Where ";
			else
				qry = qry + " And ";
			where = true;
			qry = qry + " ( pproc.processo.caminho.tecnico.pkPessoa = :responsavelAtual ) ";
		}


		/**
		 * Pesquisa pelo ("Encaminhado Para") --> Tecnico que Está Pendente de Aceitar um Processo
		 */
		if ( ( tecnico != null ) && ( !tecnico.getValue().equals( "" ) ) ) {
			if ( !where )
				qry = qry + " Where ";
			else
				qry = qry + " And ";
			where = true;

			qry =
					qry
							+ " ( pproc.processo.pkProcesso in ("
							+ " Select c.processo.pkProcesso From Caminho c"
							+ " Where c.processo.pkProcesso = pproc.processo.pkProcesso"
							+ " And c.tecnico.pkPessoa = :tecnico and c.dataSaida is null and c.statusEncaminhamento = br.com.nexen.florestal.model.Caminho.StatusEncaminhamento.PENDENTE )) ";
		}

		/**
		 * Pesquisa pelo ("Encaminhado Para") --> Tecnico que Está Pendente de Aceitar um Processo
		 */
		if ( ( tecnicoCaminhoAnterior != null ) && ( !tecnicoCaminhoAnterior.getValue().equals( "" ) ) ) {
			if ( !where )
				qry = qry + " Where ";
			else
				qry = qry + " And ";
			where = true;
			
			qry =
					qry
					+" (pproc.processo.caminho.tecnico.pkPessoa = :tecnicoCaminhoAnterior)"
					+" and EXISTS ("
					+" Select c from Caminho c"
					+" Where c.processo.pkProcesso = pproc.processo.pkProcesso"
					+" And c.statusEncaminhamento = br.com.nexen.florestal.model.Caminho.StatusEncaminhamento.PENDENTE)";
		}
		
		/**
		 * Pesquisa pelo Status do Encaminhamento (0=Aceito, 1=Pendente, 2=Recusado)
		 */
		/*
		 * if ( ( statusEncaminhamento != null ) && ( !statusEncaminhamento.getValue().equals( "" ) ) ) {
		 * if ( !where )
		 * qry = qry + " Where ";
		 * else
		 * qry = qry + " And ";
		 * where = true;
		 * qry =
		 * qry + " ( pproc.processo.caminho.statusEncaminhamento = :statusEncaminhamento ) ";
		 * }
		 */
		/**
		 * Pesquisa pelo Requerente
		 */
		if ( requerente != null ) {
			if ( !where )
				qry = qry + " Where ";
			else
				qry = qry + " And ";
			where = true;

			/**
			 * FARA A CONSULTA DO REQUERENTE DEPENDENDO DO TIPO SELECIONADO
			 * (CPF/PASSAPORTE) OU (CNPJ/ID.ESTRANGEIRA) *
			 */
			if ( ( tipoIdentificacao.getValue().equals( "cpf" ) )
					|| ( tipoIdentificacao.getValue().equals( "passaporte" ) ) ) {
				qry =
						qry
								+ "pproc.pessoa.pkPessoa in ("
								+ "Select pproc2.pessoa.pkPessoa From PessoaProcesso pproc2, PessoaFisica pf "
								+ " Where pproc2.pessoa.pkPessoa = pf.pkPessoa"
								+ " And upper (pf.nome) like concat('%',concat(:requerente,'%')))";
				parameters.remove( "cpf" );
				parameters.remove( "passaporte" );
			} else {
				qry =
						qry
								+ "pproc.pessoa.pkPessoa in ("
								+ "Select pproc2.pessoa.pkPessoa From PessoaProcesso pproc2, PessoaJuridica pj "
								+ " Where pproc2.pessoa.pkPessoa = pj.pkPessoa"
								+ " And upper (pj.razaoSocial) like concat('%',concat(:requerente,'%')))";
				parameters.remove( "cnpj" );
				parameters.remove( "identificacaoEstrangeira" );
			}

		} else {

			/**
			 * Pesquisa pelo tipo de Identificação
			 */
			if ( ( tipoIdentificacao != null ) && ( !tipoIdentificacao.getValue().equals( "" ) ) ) {
				if ( ( ( cpf != null ) && ( !cpf.getValue().equals( "" ) ) )
						|| ( ( cnpj != null ) && ( !cnpj.getValue().equals( "" ) ) )
						|| ( ( passaporte != null ) && ( !passaporte.getValue().equals( "" ) ) )
						|| ( ( identificacaoEstrangeira != null ) && ( !identificacaoEstrangeira.getValue().equals( "" ) ) ) ) {

					if ( !where )
						qry = qry + " Where ";
					else
						qry = qry + " And ";
					where = true;

					/** SE FOR FILTRADO POR TIPO * */
					if ( ( tipoIdentificacao.getValue().equals( "cpf" ) )
							|| ( tipoIdentificacao.getValue().equals( "passaporte" ) ) ) {
						qry =
								qry
										+ "pproc.pessoa.pkPessoa in ("
										+ "Select pproc2.pessoa.pkPessoa From PessoaProcesso pproc2, PessoaFisica pf "
										+ " Where pproc2.pessoa.pkPessoa = pf.pkPessoa" + " And pf."
										+ tipoIdentificacao.getValue() + " = :"
										+ tipoIdentificacao.getValue() + ")";
					} else {
						qry =
								qry
										+ "pproc.pessoa.pkPessoa in ("
										+ "Select pproc2.pessoa.pkPessoa From PessoaProcesso pproc2, PessoaJuridica pj "
										+ " Where pproc2.pessoa.pkPessoa = pj.pkPessoa" + " And pj."
										+ tipoIdentificacao.getValue() + " = :"
										+ tipoIdentificacao.getValue() + ")";
					}
				}
			}
		}

		if(preProcesso != null ){
			if ( !where )
				qry = qry + " Where ";
			else
				qry = qry + " And ";
			where = true;

			qry =
					qry
							+" NOT EXISTS ("
							+" Select processoLic from LicenciamentoAmbiental licAmbiental " +
							" JOIN licAmbiental.processo processoLic "
							+" Where processoLic.pkProcesso = pproc.processo.pkProcesso"
							+" And licAmbiental.bloqueadoEdicao = " + Boolean.FALSE + ")";

			parameters.remove("preProcesso");
		}


        if ((statusPagamento != null) && (!statusPagamento.getValue().equals("")) ) {
            if (!where)
                qry = qry + " Where ";
            else
                qry = qry + " And ";
            where = true;

            qry = qry + " (pproc.processo.statusPagamento in :statusPagamento)";
			preProcesso.setValue(EnumSet.of(Processo.StatusPagamento.Pago, Processo.StatusPagamento.Isento));
			filter.getParameters().put("statusPagamento", preProcesso);
        }

		if ( !where )
			qry = qry + " Where ";
		else
			qry = qry + " And ";
		where = true;

		/**
		 * Filtra pelo Status do Processo (0=Inativo/Cancelado; 1=Ativo). Por padrão sempre filtra pelo Status 1=Ativo
		 */
        if ( statusProcesso == null )
            qry = qry + " (pproc.processo.statusProcesso = br.com.nexen.florestal.model.Processo.StatusProcesso.Ativo)";
        else
            qry = qry + " (pproc.processo.statusProcesso = :statusProcesso)";

        if(StringUtils.isEmpty(filter.getSortField())){
            filter.setSortField("processo.caminho.dataEntrada");
        }
		return new PageIterator<PessoaProcesso>( PessoaProcesso.class, filter, qry, "pproc" );
	}

	public static List<PessoaProcesso> findByProcessoPapel( Processo processo, Papel papel ) {
		Map<String, Object> map = new HashMap<String, Object>();
		map.put( "pkProcesso", processo.getPkProcesso() );
		map.put( "pkPapel", papel.getPkPapel() );

		return QueryUtil.getResultListFromNamedQuery( "findByProcessoPapel", map );
	}

	public static PessoaProcesso findByPessoaProcesso( Pessoa pessoa, Processo processo ) {
		Map<String, Object> map = new HashMap<String, Object>();
		map.put( "pkProcesso", processo.getPkProcesso() );
		map.put( "pkPessoa", pessoa.getPkPessoa() );

		return QueryUtil.getSingleResultFromNamedQuery( "findPessoaProcessoByPessoaProcesso", map );
	}

	public static List<PessoaProcesso> findPessoaProcessoByProcesso( Processo processo ) {
		Map<String, Object> map = new HashMap<String, Object>();
		map.put( "pkProcesso", processo.getPkProcesso() );
		map.put("pkRequerenteProcesso", processo.getPessoa().getPkPessoa());
		return QueryUtil.getResultListFromNamedQuery( "findPessoaProcessoByProcesso", map );
	}

	public Integer getStatus() {
		return status;
	}

	public void setStatus(Integer status) {
		this.status = status;
	}
}
