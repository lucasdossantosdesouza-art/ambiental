package br.gov.ms.imasul.siriema.repository;

import java.util.ArrayList;
import java.util.Date;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import javax.persistence.EntityManager;
import javax.persistence.Query;

import br.gov.ms.imasul.siriema.domain.SituacaoCar;
import br.gov.ms.imasul.siriema.entity.DemonstrativoCadastroCAR;
import br.gov.ms.imasul.siriema.entity.NaturezaJuridica;
import br.gov.ms.imasul.siriema.entity.Pessoa;
import br.gov.ms.sgi.crud.repository.BaseRepository;

public class DemonstrativoRepository extends BaseRepository{
	
	public DemonstrativoRepository(EntityManager em) {
		super();
		this.em = em;
	}

	/**
	 * 
	 */
	private static final long serialVersionUID = -2818481762922587852L;

	public List<DemonstrativoCadastroCAR> findAllDemonstrativosCAR() throws Exception {
		
        List<DemonstrativoCadastroCAR> listDemonstrativo = new ArrayList<DemonstrativoCadastroCAR>();
		
        StringBuilder sql = new StringBuilder();
		 sql.append("SELECT  COALESCE(consulta1.pessoaJuridica, consulta2.pessoaJuridica),")
			.append("		COALESCE(consulta1.numeroidentificacao, consulta2.numeroidentificacao),")
			.append("		CASE WHEN consulta1.qtdCARMenorQue4 IS NOT NULL THEN consulta1.qtdCARMenorQue4 ELSE 0 END AS qtdCARMenorQue4,")
			.append(" CASE WHEN consulta2.qtdCARMaiorQue4 IS NOT NULL THEN consulta2.qtdCARMaiorQue4 ELSE 0 END AS qtdCARMaiorQue4")
			.append(" FROM    (SELECT   pub.nomePessoa AS pessoaJuridica, pub.cnpj AS numeroidentificacao,")
			.append("           COUNT(*) AS qtdCARMenorQue4")
			.append(" FROM      v_CAR car")
			.append("           INNER JOIN f_relacaopessoa relacao ON car.pessoaCadastrante_id = relacao.fkrepresentante")
			.append("           INNER JOIN f_pessoa cadastrante ON cadastrante.pkpessoa = relacao.fkrepresentante")
			.append("           INNER JOIN f_pessoa pub ON pub.pkpessoa = relacao.fkrepresentado")
			.append("           INNER JOIN f_imovel im ON im.pkimovel = car.imovel_id")
			.append(" WHERE     car.situacaoCar_id IN (1,2,5)")
			.append("           AND pub.tipo = 1 ")
			.append("           AND pub.fknaturezajuridica = 63")
			.append("           AND im.quantidadeModuloFiscal <= 4")
			.append(" GROUP BY  pub.nomePessoa, ")
			.append("           pub.cnpj")
			.append(") AS consulta1")
			.append(" LEFT JOIN (SELECT   pub.nomePessoa AS pessoaJuridica, pub.cnpj AS numeroidentificacao,")
			.append("                   COUNT(*) AS qtdCARMaiorQue4")
			.append("            FROM   v_CAR car")
			.append("                   INNER JOIN f_relacaopessoa relacao ON car.pessoaCadastrante_id = relacao.fkrepresentante")
			.append("                   INNER JOIN f_pessoa cadastrante ON cadastrante.pkpessoa = relacao.fkrepresentante")
			.append("                   INNER JOIN f_pessoa pub ON pub.pkpessoa = relacao.fkrepresentado")
			.append("                   INNER JOIN f_imovel im ON im.pkimovel = car.imovel_id")
			.append("            WHERE  car.situacaoCar_id IN (1,2,5)")
			.append("                   AND pub.tipo = 1")
			.append("                   AND pub.fknaturezajuridica = 63")
			.append("                   AND im.quantidadeModuloFiscal > 4")
			.append("            GROUP BY pub.nomePessoa, ")
			.append("                   pub.cnpj")
			.append("          ) AS consulta2 ON consulta2.numeroidentificacao = consulta1.numeroidentificacao")
			.append(" ORDER BY consulta1.pessoaJuridica");
		
		@SuppressWarnings("unchecked")
		List<DemonstrativoCadastroCAR> demonstrativosCAR = (List<DemonstrativoCadastroCAR>) em.createNativeQuery(sql.toString()).getResultList();
		
        @SuppressWarnings("rawtypes")
		Iterator itr = demonstrativosCAR.iterator();
        
        while(itr.hasNext()){
           Object[] obj = (Object[]) itr.next();
           
           String nomePessoa = String.valueOf(obj[0]);  
           String cnpj = String.valueOf(obj[1]);
           Integer qtdCarMenor = Integer.parseInt(String.valueOf(obj[2]));
           Integer qtdCarMaior = Integer.parseInt(String.valueOf(obj[3]));
           
           listDemonstrativo.add(new DemonstrativoCadastroCAR(nomePessoa, qtdCarMenor, qtdCarMaior, cnpj));
       }

        
        return listDemonstrativo;

	}
	
	@SuppressWarnings("unchecked")
	public List<DemonstrativoCadastroCAR> findDemonstrativosByPessoaJuridica(String cnpjPessoaJuridica, NaturezaJuridica nj, Map<String, Object> filtersPesquisa){
		
		try {
			
			String representante = getValue("representante", filtersPesquisa);
			String municipio = getValue("municipio", filtersPesquisa);
			Date dataInicio = getValue("dataInicio", filtersPesquisa);
			Date dataFinal = getValue("dataFim", filtersPesquisa);
			
			StringBuilder sql = getSql(cnpjPessoaJuridica, "<=", nj, representante, municipio, dataInicio, dataFinal);
			
			List<Object[]> objects;
			Iterator<Object[]> itr;
			List<DemonstrativoCadastroCAR> listDemonstrativo = populaComMenoresIguaisA4(sql, representante, municipio, dataInicio, dataFinal);
			
			sql = getSql(cnpjPessoaJuridica, ">", nj, representante, municipio, dataInicio, dataFinal);
		
			Query query = em.createNativeQuery(sql.toString());
			
			setParameters(representante, municipio, dataInicio, dataFinal, query);
			
			objects = query.getResultList();
			
			itr = objects.iterator();
			while(itr.hasNext()){
		           Object[] obj = (Object[]) itr.next();
		           String cpf = String.valueOf(obj[0]);  
		           String nomePessoa = String.valueOf(obj[1]);
		           Integer qtd = Integer.parseInt(String.valueOf(obj[3]));
		           boolean temPessoa = false;
		           for(int i = 0;  i < listDemonstrativo.size(); i++){
		        	   if(listDemonstrativo.get(i).getNumeroIdentificacao().equalsIgnoreCase(cpf)){
		        		   listDemonstrativo.get(i).setQtdCarMaior(qtd);
		        		   temPessoa = true;
		        		   break;
		        	   }
		           }
		           
		           if(!temPessoa){
		        	   listDemonstrativo.add(new DemonstrativoCadastroCAR(nomePessoa, 0, qtd, cpf));
		           }
		       }
			return listDemonstrativo;
		} catch (Exception e) {
			e.printStackTrace();
			return null;
		}
	}

	private void setParameters(String representante, String municipio,
			Date dataInicio, Date dataFinal, Query query){
		
		if(representante != null){
			query.setParameter(1, "%"+representante+"%");
		}
		
		if(municipio != null){
			query.setParameter(2, "%"+municipio+"%");
		}
		
		if(dataInicio != null){
			query.setParameter(3, dataInicio);
		}
		
		if(dataFinal != null){
			query.setParameter(4, dataFinal);
		}
	}

	@SuppressWarnings("unchecked")
	private List<DemonstrativoCadastroCAR> populaComMenoresIguaisA4(StringBuilder sql, String representante, String municipio, Date dataInicio, Date dataFinal) {
		List<Object[]> objects = null;

		List<DemonstrativoCadastroCAR> listDemonstrativo = new ArrayList<DemonstrativoCadastroCAR>();
		
		Query query = em.createNativeQuery(sql.toString());
		
		setParameters(representante, municipio, dataInicio, dataFinal, query);
		
		objects = query.getResultList();
		
		Iterator<Object[]> itr = objects.iterator();
		while(itr.hasNext()){
		       Object[] obj = (Object[]) itr.next();
		       String cpf = String.valueOf(obj[0]);  
		       String nomePessoa = String.valueOf(obj[1]);
		       Integer qtd = Integer.parseInt(String.valueOf(obj[3]));
		       listDemonstrativo.add(new DemonstrativoCadastroCAR(nomePessoa, qtd, 0, cpf));
		   }
		return listDemonstrativo;
	}

	private StringBuilder getSql(String cnpj, String compator, NaturezaJuridica nj, String representante, String municipio, Date dataInicio, Date dataFinal) {
		StringBuilder sql = new StringBuilder();
		
		sql.append("SELECT    pes.cpf AS numeroidentificacao,")
		.append("		  pes.nomePessoa AS nomePessoa, ")
		.append("		  pub.cnpj AS cnpj,")
		.append("		  COUNT(*) AS qtd")
		.append(" FROM    v_CAR car")
		.append("  		  INNER JOIN f_relacaopessoa relacao ON car.pessoaCadastrante_id = relacao.fkrepresentante")
		.append("  		  INNER JOIN f_pessoa pub ON pub.pkpessoa = relacao.fkrepresentado")
		.append("  		  INNER JOIN f_pessoa pes ON pes.pkpessoa = relacao.fkrepresentante")
		.append("  		  INNER JOIN f_imovel im ON im.pkimovel = car.imovel_id")
		.append("  		  INNER JOIN f_municipio m ON m.pkmunicipio = im.fkmunicipio ")
		.append("WHERE car.situacaoCar_id IN ( 2, 4, 8, 1, 5, 7 )")
		.append(representante != null ? " and pes.nome like ?1" : "")
		.append(municipio != null ? " and m.nome like ?2" : "")
		.append(dataInicio != null ? " and car.dataInicio >= ?3" : "")
		.append(dataFinal != null ? " and car.dataInicio <= ?4" : "")
		.append("  			 AND pub.tipo = 1")
		.append("			 AND pub.fknaturezajuridica = "+nj.getPkNaturezaJuridica())
		.append(" 			 AND pub.numeroIdentificacao = '"+cnpj+"'")
		.append("			 AND im.quantidadeModuloFiscal " + compator +" 4")
		.append(" GROUP BY  pes.cpf ,")
		.append(" 			pes.nomePessoa,")
		.append(" 			pub.cnpj");
		return sql;
	}
	
	@SuppressWarnings("unchecked")
	private <E>E getValue(String key, Map<String, Object> filtersPesquisa){
		if(filtersPesquisa != null && filtersPesquisa.containsKey(key) && filtersPesquisa.get(key) != null){
			return (E)filtersPesquisa.get(key);
		}
		
		return null;
	}
	
	@SuppressWarnings("unchecked")
	public List<String> getCars(Map<String, Object> filtersPesquisa, DemonstrativoCadastroCAR dcc) {
		Map<String, Object> carsFilters = new HashMap<String, Object>();
		Pessoa representante = new PessoaRepository(em).findByDocumento(dcc
				.getNumeroIdentificacao());
		EnumSet<SituacaoCar> situacoes = EnumSet.allOf(SituacaoCar.class);
		situacoes.remove(SituacaoCar.INCOMPLETO);
		situacoes.remove(SituacaoCar.CANCELADO);
		situacoes.remove(SituacaoCar.RETIFICADO);
		carsFilters.put("situacoes", situacoes);
		carsFilters.put("pessoaCadastrante", representante);
		carsFilters.put("ativo", true);
		
		StringBuilder sql = new StringBuilder("");
		
		sql.append("Select c.numero From CAR c Where c.situacaoCar In :situacoes And c.pessoaCadastrante = :pessoaCadastrante And c.ativo = :ativo ");
		
		if (filtersPesquisa != null) {
			if (filtersPesquisa.get("municipio") != null) {
				sql.append(" And c.imovel.municipio.nome Like :municipio");
				carsFilters.put("municipio",
						"%" + filtersPesquisa.get("municipio") + "%");
			}
			if (filtersPesquisa.get("dataInicio") != null) {
				sql.append(" And c.dataInicio >= :dataInicio");
				carsFilters.put("dataInicio",
						filtersPesquisa.get("dataInicio"));
			}
			if (filtersPesquisa.get("dataFim") != null) {
				sql.append(" And c.dataInicio <= :dataFim");
				carsFilters.put("dataFim", filtersPesquisa.get("dataFim"));
			}
			
			if(filtersPesquisa.containsKey("demonstrativoExterno") && filtersPesquisa.get("demonstrativoExterno") != null){
				sql.append(" And c.imovel.quantidadeModuloFiscal <= 4");
			}
		}
		Query query = em.createQuery(sql.toString());
		for(Map.Entry<String, Object> entry: carsFilters.entrySet()){
			query.setParameter(entry.getKey(), entry.getValue());
		}
		
		return query.getResultList();
	}
}
