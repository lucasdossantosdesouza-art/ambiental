package br.com.nexen.florestal.model;

import br.com.nexen.xfweb.jpa.JPAUtil;
import br.com.nexen.xfweb.util.QueryUtil;
import br.com.nexen.xfweb.util.paging.Filter;
import br.com.nexen.xfweb.util.paging.FilterCriteria;
import br.com.nexen.xfweb.util.paging.PageIterator;
import org.jfree.util.Log;

import javax.persistence.*;
import java.io.Serializable;
import java.util.*;

import static javax.persistence.GenerationType.IDENTITY;

/**
 * <p>
 * Title: Model de representação da entidade PendenciaProcesso.
 * </p>
 * <p>
 * Project: Controle Florestal. Sistema de Controle Florestal.
 * </p>
 * <p>
 * Description: .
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
 */

@javax.persistence.NamedQueries({
	@NamedQuery( name = "findPendenciaProcessoByStatus",
	query = "select p From PendenciaProcesso p  Where p.processo.pkProcesso = :pkProcesso"
			+ " And p.status in :status " )
} )
@Entity
@Table( name = "f_PendenciaProcesso" )
public class PendenciaProcesso implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 4635624379754430647L;

	/**
	 * Chave primária da entidade (artificial – seqüência).
	 */
	@Id
	@GeneratedValue( strategy = IDENTITY )
	private Integer pkPendenciaProcesso;

	/**
	 * Título da pendência..
	 */
	private String titulo;

	/**
	 * Descrição da pendência..
	 */
	@Lob
	@Basic( fetch = FetchType.EAGER )
	private String descricao;

	/**
	 * Status da pendência..
	 */
	private Integer status;

	/**
	 * Data da pendencia..
	 */
	@Temporal( TemporalType.TIMESTAMP )
	private Date data;

	/**
	 * .
	 */
	/**
	 * @todo Este código foi gerado pelo xFWebBuilder, este atributo deve ter o
	 *       valor inicializado [PendenciaProcesso.ABERTA]
	 */
	public static final int ABERTA = 0;

	/**
	 * .
	 */
	/**
	 * @todo Este código foi gerado pelo xFWebBuilder, este atributo deve ter o
	 *       valor inicializado [PendenciaProcesso.CANCELADA]
	 */
	public static final int CANCELADA = 1;

	/**
	 * .
	 */
	/**
	 * @todo Este código foi gerado pelo xFWebBuilder, este atributo deve ter o
	 *       valor inicializado [PendenciaProcesso.RESOLVIDA]
	 */
	public static final int RESOLVIDA = 2;
	public static final int RESPONDIDA = 3;

	/**
	 * Define o objeto de referencia.
	 */
	@ManyToOne( targetEntity = Processo.class )
	@JoinColumn( name = "fkProcesso" )
	private Processo processo;

	/**
	 * Técnico responsável pelo cadastro da pendencia
	 */
	@ManyToOne( targetEntity = PessoaFisica.class )
	@JoinColumn( name = "fkTecnico" )
	private PessoaFisica tecnico;

	/**
	 * @return the data
	 */
	public Date getData() {
		return data;
	}

	/**
	 * @param data
	 *            the data to set
	 */
	public void setData( Date data ) {
		this.data = data;
	}

	/**
	 * Retorna o valor do pkPendenciaProcesso.
	 * 
	 * @return Integer
	 */
	public Integer getPkPendenciaProcesso() {
		return this.pkPendenciaProcesso;
	}

	/**
	 * Define o valor do atributo pkPendenciaProcesso.
	 * 
	 * @param pkPendenciaProcesso
	 *            Integer
	 */
	public void setPkPendenciaProcesso( Integer pkPendenciaProcesso ) {
		this.pkPendenciaProcesso = pkPendenciaProcesso;
	}

	/**
	 * Retorna o valor do titulo.
	 * 
	 * @return String
	 */
	public String getTitulo() {
		return this.titulo;
	}

	/**
	 * Define o valor do atributo titulo.
	 * 
	 * @param titulo
	 *            String
	 */
	public void setTitulo( String titulo ) {
		this.titulo = titulo;
	}

	/**
	 * Retorna o valor do descricao.
	 * 
	 * @return String
	 */
	public String getDescricao() {
		return this.descricao;
	}

	/**
	 * Define o valor do atributo descricao.
	 * 
	 * @param descricao
	 *            String
	 */
	public void setDescricao( String descricao ) {
		this.descricao = descricao;
	}

	/**
	 * Retorna o valor do status.
	 * 
	 * @return Integer
	 */
	public Integer getStatus() {
		return this.status;
	}

	/**
	 * Define o valor do atributo status.
	 * 
	 * @param status
	 *            Integer
	 */
	public void setStatus( Integer status ) {
		this.status = status;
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
	 * @return the tecnico
	 */
	public PessoaFisica getTecnico() {
		return tecnico;
	}

	/**
	 * @param tecnico the tecnico to set
	 */
	public void setTecnico(PessoaFisica tecnico) {
		this.tecnico = tecnico;
	}

	/**
	 * Retorna o objeto como um texto (campos e valores).
	 * 
	 * @return String
	 */
	public String toString() {
		return "pkPendenciaProcesso = [" + this.pkPendenciaProcesso + "], titulo = [" + this.titulo
				+ "], descricao = [" + this.descricao + "], status = [" + this.status + "]";
	}

	/**
	 * Retorna todos os objetos desta classe.
	 * 
	 * @return Iterator
	 */
	public static Iterator<PendenciaProcesso> findAll() {
		String order[] = { "titulo" };
		return QueryUtil.findAll( PendenciaProcesso.class, order ).listIterator();
	}

	/**
	 * Retorna todos os objetos desta classe.
	 * 
	 * @param filter
	 * @return
	 */
	public static PageIterator<PendenciaProcesso> findAll( Filter filter ) {
		return new PageIterator<PendenciaProcesso>( PendenciaProcesso.class, filter );
	}

	/**
	 * Retorna todos os objetos desta classe.
	 * 
	 * @param filter
	 * @return
	 */
	public static PendenciaProcesso findByPrimaryKey( Filter filter ) {
		Map<String, FilterCriteria> parametros = filter.getParameters();
		if ( parametros != null && parametros.get( "pkPendenciaProcesso" ) != null ) {
			Integer pk = (Integer) parametros.get( "pkPendenciaProcesso" ).getValue();
			return QueryUtil.find( PendenciaProcesso.class, pk );
		} else {
			Log.error( "[PENDENCIAPROCESSO] Chave primária de Pendencia Processo esperada." );
			return null;
		}

	}

	/**
	 * Retorna o objeto desta classe pela Primary Key.
	 * 
	 * @param pk
	 *            Integer Identificador do objeto.
	 * @return PendenciaProcesso
	 */
	public static PendenciaProcesso findByPrimaryKey( Integer pk ) {
		return QueryUtil.find( PendenciaProcesso.class, pk );
	}

	/**
	 * getNomeStatus Retorna o nome do status
	 * 
	 * @return String
	 */
	public String getNomeStatus() {
		String nomeStatus = null;
		switch( this.status.intValue() ) {
		case PendenciaProcesso.ABERTA: {
			nomeStatus = "ABERTA";
			break;
		}
		case PendenciaProcesso.CANCELADA: {
			nomeStatus = "CANCELADA";
			break;
		}
		case PendenciaProcesso.RESOLVIDA: {
			nomeStatus = "RESOLVIDA";
			break;
		}
			case PendenciaProcesso.RESPONDIDA: {
				nomeStatus = "RESPONDIDA";
				break;
			}
		}
		return nomeStatus;
	}

	/**
	 * Retorna Pendencias de Processo por Status
	 * 
	 * @param pkProcesso
	 *            , Status
	 * @return List
	 */
	public static List<PendenciaProcesso> findPendenciaProcessoByStatus( Integer pkProcesso, Integer... status ) {
		try {
			Map<String, Object> criteria = new HashMap<String, Object>();
			criteria.put( "pkProcesso", pkProcesso );
			criteria.put( "status", Arrays.asList(status));
			return QueryUtil.getResultListFromNamedQuery( "findPendenciaProcessoByStatus", criteria );
		}catch (NoResultException e) {
			return null;
		}
	}

    public static boolean temPendencia(Integer pkProcesso, SituacaoOficioPendencia... status ) {
		EntityManager em = null;
		boolean temPendencia;

		try {
			em = JPAUtil.createEntityManager();
			String sql = "SELECT count(*)" +
					" FROM f_LicenciamentoAmbiental licAmb  " +
					"  JOIN f_OficioPendencia oficioPendencia  ON licAmb.id = oficioPendencia.processoAdministrativo_id " +
					"  JOIN f_processo p ON p.pkProcesso = licAmb.fkProcesso  " +
					" where " +
					"  p.pkProcesso = " + pkProcesso +
					"  and oficioPendencia.situacao_id IN " + converterStatusPendenciaProcessoToSituacaoOficioPendencia(Arrays.asList(status));

			temPendencia = (Integer)em.createNativeQuery(sql).getSingleResult() > 0;
		} finally {
			if (em != null) {
				em.close();
			}

		}

		return temPendencia;
    }

    public static String converterStatusPendenciaProcessoToSituacaoOficioPendencia(List<SituacaoOficioPendencia> statusPendencias){
		String situacaoOficioPendenciaList = "(";
		for (SituacaoOficioPendencia statusPendencia : statusPendencias) {
			situacaoOficioPendenciaList += statusPendencia.ordinal()+",";
		}
		return situacaoOficioPendenciaList.substring(0,situacaoOficioPendenciaList.length()-1) + ")";

	}

	public static boolean temPendencia(Integer pkProcesso, Integer... status ) {
		return PendenciaProcesso.temPendencia(pkProcesso,true, status);
	}

	public static boolean temPendencia(Integer pkProcesso, boolean validaPreProcesso, Integer... status) {
		EntityManager em = null;
		boolean temPendencia;

		//se é para verificar os processo em aberto precisa verificar as pendencias do pré-processos
		boolean verificaPendenciasAbertas = (Arrays.asList(status).contains(0));



		try {
			em = JPAUtil.createEntityManager();
			String sql = "SELECT count(*)" +
				" FROM f_processo processo"+
						" LEFT JOIN f_pendenciaprocesso pp ON processo.pkProcesso = pp.fkProcesso"+
						" LEFT JOIN f_LicenciamentoAmbiental licAmb ON processo.pkProcesso = licAmb.fkProcesso"+
						"  LEFT JOIN f_OficioPendencia oficioPendencia ON oficioPendencia.processoAdministrativo_id = licAmb.id";

			if(verificaPendenciasAbertas) {
				sql +=  "  LEFT JOIN f_ProcessoAdministrativoPendencia pap ON pap.oficio_id = oficioPendencia.id" +
						" where processo.pkProcesso = " + pkProcesso +
						"  AND (oficioPendencia.situacao_id IN " + converterStatusPendenciaProcessoToSituacaoOficioPendencia(Arrays.asList(SituacaoOficioPendencia.ENVIADO));
					if(validaPreProcesso){
						sql +=  " OR (processo.dataFormacao is null and pp.status=0) ";
					}
					sql +=  ")";
			} else {
				sql +=  " where processo.pkProcesso = " + pkProcesso +
						"  AND (pap.situacao_id IN " + converterStatusPendenciaProcessoToSituacaoPendencia(Arrays.asList(status));
			}

			temPendencia = (Integer)em.createNativeQuery(sql).getSingleResult() > 0;
		} finally {
			if (em != null) {
				em.close();
			}

		}

		return temPendencia;
	}

	public static String temOficioPendenciaAberto(Integer pkProcesso) {
		EntityManager em = null;
		String temOficioPendencia;

		try {
			em = JPAUtil.createEntityManager();
			String sql = "SELECT\n" +
					"  ('Processo aguardando atendimento de ofício de pendência do '+pc.numero+' - Vencimento do ofício: '\n" +
					"        +(convert(varchar, oficioPendencia.dataVencimento, 103)))\n" +
					"FROM f_processo p\n" +
					"  join f_empreendimento e on p.fkEmpreendimento = e.pkEmpreendimento\n" +
					"  join f_ProcessoAdministrativo pc on e.car_id = pc.id\n" +
					"  join f_CAR car on e.car_id = car.id\n" +
					"  join f_OficioPendencia oficioPendencia on pc.id = oficioPendencia.processoAdministrativo_id\n" +
					"WHERE p.pkProcesso =  "+ pkProcesso +
					" and  oficioPendencia.situacao_id = 1";


		try {
			temOficioPendencia = (String)em.createNativeQuery(sql).getSingleResult();
		} catch (NoResultException e) {
			return null;
		}
		} finally {
			if (em != null) {
				em.close();
			}

		}

		return temOficioPendencia;
	}



	public static String temCarInscritoEtapas(Integer pkProcesso) {
		EntityManager em = null;
		String temCarInscritoEtapas;

		try {
			em = JPAUtil.createEntityManager();
			String sql = "SELECT('Processo aguardando análise do '+ pc.numero)\n" +
					"FROM f_processo p\n" +
					"  join f_empreendimento e on p.fkEmpreendimento = e.pkEmpreendimento\n" +
					"  join f_ProcessoAdministrativo pc on e.car_id = pc.id\n" +
					"  join f_CAR car on e.car_id = car.id\n" +
					"  join f_Tramitacao tra on tra.id = pc.tramitacaoAtual_id\n" +
					"  join f_etapa etapa on tra.etapa_id = etapa.pkEtapa\n" +
					"WHERE p.pkProcesso = "+ pkProcesso +
					"and  car.situacaoCar_id =1\n" +
					"and etapa.pkEtapa in (26,27,28)";

			try {
				temCarInscritoEtapas = (String)em.createNativeQuery(sql).getSingleResult();
			} catch (NoResultException e) {
				return null;
			}
		} finally {
			if (em != null) {
				em.close();
			}

		}

		return temCarInscritoEtapas;
	}

	public static String converterStatusPendenciaProcessoToSituacaoPendencia(List<Integer> statusPendencias){
		String situacaoOficioPendenciaList = "(";
		for (Integer statusPendencia : statusPendencias) {
			situacaoOficioPendenciaList += statusPendencia + ",";
		}
		return situacaoOficioPendenciaList.substring(0,situacaoOficioPendenciaList.length()-1) + ")";

	}


}
