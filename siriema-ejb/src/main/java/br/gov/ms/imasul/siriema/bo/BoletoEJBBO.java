/**
 *
 */
package br.gov.ms.imasul.siriema.bo;

import java.math.BigDecimal;
import java.sql.Connection;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Map;

import javax.ejb.Local;
import javax.ejb.Stateless;
import javax.inject.Inject;
import javax.persistence.Query;
import javax.persistence.TypedQuery;

import net.sf.jasperreports.engine.JRException;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import br.gov.ms.imasul.siriema.domain.SituacaoBoleto;
import br.gov.ms.imasul.siriema.entity.Boleto;
import br.gov.ms.imasul.siriema.entity.MovimentoBoleto;
import br.gov.ms.imasul.siriema.entity.Relatorio;
import br.gov.ms.sgi.crud.bo.BaseBO;
import br.gov.ms.sgi.crud.dao.query.DefaultPaging;
import br.gov.ms.sgi.crud.exception.SGIErrorException;
import br.gov.ms.sgi.crud.exception.SGIException;

/**
 * @author fcorrea
 *
 */
@Local(IBoletoEJBBO.class)
@Stateless(name = "BoletoEJBBO")
public class BoletoEJBBO extends BaseBO<Boleto> implements IBoletoEJBBO {

	@Inject RelatorioBO relatorioBO;

	/**
	 * Faz o parcelamento - divide o boleto em varios boletos.
	 * @param model  Entidade que representa o boleto a ser parcelado
	 * @param valorUfermsAtual Valor atual da Uferms
	 * @param quantidadeParcelas Número de parcelas
	 * @param vencimentoMesAtual Flag que diz se primeira parcela será alocada no mês inicial
	 * @param diaVencimento Dia do mês que as parcelas vencem
	 */
	public void parcelaBoleto(Boleto model, Double valorUfermsAtual, Integer quantidadeParcelas, boolean vencimentoMesAtual, Integer diaVencimento)
	{
		Boleto boletoPai = new Boleto();
		
		boletoPai = this.geraParcela(0, model, valorUfermsAtual,  quantidadeParcelas, 
				vencimentoMesAtual, diaVencimento, null);
		save(boletoPai);

		Boleto boletoFilho;
		for (int i = 1; i < quantidadeParcelas; i++) {
			boletoFilho = this.geraParcela(i, model, valorUfermsAtual,  quantidadeParcelas, 
					vencimentoMesAtual, diaVencimento, boletoPai);
			save(boletoFilho);
		}
	}
	

	/**
	 * Gerador das parcelas do boleto
	 * @param incrementalMes Mês sendo gerado
	 * @param model  Representa o boleto a ser parcelado
	 * @param valorUfermsAtual Valor da uferms no dia de hoje
	 * @param quantidadeParcela Número de parcelas a serem feitas
	 * @param vencimentoMesAtual Flag que diz se primeira parcela será alocada no mês inicial
	 * @param diaVencimento Dia do mês que as parcelas vencem 
	 * @param boletoAnterior Representa a entidade do Boleto/Parcela do mês anterior
	 * @return
	 */
	private Boleto geraParcela(Integer incrementalMes, Boleto model,
			Double valorUfermsAtual, Integer quantidadeParcela,
			boolean vencimentoMesAtual, Integer diaVencimento,
			Boleto boletoAnterior) {
		Double ufermsDigitadaParcela = 0d, valorBoleto = 0d;
		Boleto boleto = new Boleto();

		// Se o operador digitar em uferms
		if (model.getValorUferms() != null) {
			ufermsDigitadaParcela = model.getValorUferms() / quantidadeParcela;
			valorBoleto = valorUfermsAtual * ufermsDigitadaParcela;

			// Se o operador digitar em real
		} else {
			ufermsDigitadaParcela = (model.getValorReal() / valorUfermsAtual)
					/ quantidadeParcela;
			valorBoleto = model.getValorReal() / quantidadeParcela;
		}

		BigDecimal bigUferms = new BigDecimal(ufermsDigitadaParcela);
		BigDecimal bigReal = new BigDecimal(valorBoleto);

		Calendar calendar = Calendar.getInstance();
		calendar.setTime(new Date());
		calendar.set(Calendar.DAY_OF_MONTH, Integer.valueOf(diaVencimento));

		// Marcado no formulário como emissão do 1º boleto a partir do mês atual
		if (vencimentoMesAtual) {
			calendar.add(Calendar.MONTH, incrementalMes);
		} else {
			calendar.add(Calendar.MONTH, incrementalMes + 1);
		}

		boleto.setDataVencimento(calendar.getTime());
		boleto.setCentroInformacao(model.getTecnico().getPropriedadesTecnico()
				.getCentroInformacao());
		boleto.setDataEmissao(new Date());
		if (model.getProcesso() != null) {
			boleto.setProcesso(model.getProcesso());
			boleto.setEmpreendimento(model.getProcesso().getEmpreendimento()
					.getNome());
		} else {
			boleto.setNumeroProcesso(model.getNumeroProcesso());
			boleto.setEmpreendimento(model.getEmpreendimento());
		}

		boleto.setObservacao(model.getObservacao());
		boleto.setPessoa(model.getPessoa());
		boleto.setTecnico(model.getTecnico());
		boleto.setTipoArrecadacaoBoleto(model.getTipoArrecadacaoBoleto());
		boleto.setSituacaoBoleto(SituacaoBoleto.EMITIDO);
		boleto.setBoletoAnterior(boletoAnterior);

		if (incrementalMes + 1 > 1) {
			boleto.setValorUferms(bigUferms.setScale(2,
					BigDecimal.ROUND_HALF_EVEN).doubleValue());
			boleto.setValorReal(bigReal.setScale(2, BigDecimal.ROUND_HALF_EVEN)
					.doubleValue());

			// Arredondamento das casas decimais para cima na primeira parcela
		} else {

			if (model.getValorUferms() != null) {
				// Verifica se o resto da divisão eh diferente de 0 e se o resto
				// não eh
				// igual ao próprio valor
				if (!(new BigDecimal(model.getValorUferms())
						.remainder(new BigDecimal(quantidadeParcela)))
						.equals(new BigDecimal(0d))
						&& !(new BigDecimal(model.getValorUferms())
								.remainder(new BigDecimal(quantidadeParcela)))
								.equals(new BigDecimal(valorBoleto))) {
					boleto.setValorReal(bigReal
							.setScale(2, BigDecimal.ROUND_UP).doubleValue());
					boleto.setValorUferms(bigUferms.setScale(2,
							BigDecimal.ROUND_UP).doubleValue());

				} else {
					boleto.setValorUferms(bigUferms.setScale(2,
							BigDecimal.ROUND_HALF_EVEN).doubleValue());
					boleto.setValorReal(bigReal.setScale(2,
							BigDecimal.ROUND_HALF_EVEN).doubleValue());

				}
			} else {
				// Verifica se o resto da divisão eh diferente de 0 e se o resto
				// não eh
				// igual ao próprio valor
				if (!(new BigDecimal(model.getValorReal()).remainder(new BigDecimal(
						quantidadeParcela))).equals(new BigDecimal(0d))
						&& !(new BigDecimal(model.getValorReal())
								.remainder(new BigDecimal(quantidadeParcela)))
								.equals(new BigDecimal(valorBoleto))) {
					boleto.setValorReal(bigReal
							.setScale(2, BigDecimal.ROUND_UP).doubleValue());
					boleto.setValorUferms(bigUferms.setScale(2,
							BigDecimal.ROUND_UP).doubleValue());

				} else {
					boleto.setValorUferms(bigUferms.setScale(2,
							BigDecimal.ROUND_HALF_EVEN).doubleValue());
					boleto.setValorReal(bigReal.setScale(2,
							BigDecimal.ROUND_HALF_EVEN).doubleValue());

				}
			}
		}

		return boleto;
	}

	
	@Override
	public JasperPrint imprimirArrecadacaoConsolidada(Map<String,Object> params, String caminhoRelatorio,Connection conn) throws SGIException, JRException {
			try {
				Relatorio report = relatorioBO.findByName("Arrecadação Consolidado");
				String fullCaminho = report.getFileName().replace("/jsp/florestal/Reports", "");
				return JasperFillManager.fillReport(caminhoRelatorio+fullCaminho, params, conn);
			} catch (Exception e) {
				e.printStackTrace();
				throw new SGIErrorException("Não foi possível imprimir o relatório de arrecadação");
			}
		 
	}
	
	
	@Override
	public JasperPrint imprimirListagemArrecadacaoDiaria(Map<String,Object> params, String caminhoRelatorio,Connection conn) throws SGIException, JRException {
			try {
				Relatorio report = relatorioBO.findByName("Relatório de Listagem Arrecadação Diária");
				String fullCaminho = report.getFileName().replace("/jsp/florestal/Reports", "");
				return JasperFillManager.fillReport(caminhoRelatorio+fullCaminho, params, conn);
			} catch (Exception e) {
				e.printStackTrace();
				throw new SGIErrorException("Não foi possível imprimir a listagem de arrecadação diária");
			}
		 
	}
	
	@Override
	public JasperPrint imprimirListagemBoletos(Map<String,Object> params, String caminhoRelatorio,Connection conn) throws SGIException, JRException {
			try {
				Relatorio report = relatorioBO.findByName("Relatório Listagem de Boletos");
				String fullCaminho = report.getFileName().replace("/jsp/florestal/Reports", "");
				return JasperFillManager.fillReport(caminhoRelatorio+fullCaminho, params, conn);
			} catch (Exception e) {
				e.printStackTrace();
				throw new SGIErrorException("Não foi possível imprimir a o Relatório de Listagem de Boletos____");
			}
		 
	}
	
	@SuppressWarnings({ "unused", "unchecked" })
	@Override
	public List<MovimentoBoleto> getMovimentoBoletos(Boleto model) throws SGIException {
		try {
			return dao.<MovimentoBoleto> createNamedQuery("MovimentoBoleto.findByBoleto")
						.setParameter("boleto", model).getResultList();
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}
	
	@Override       
	public List<Boleto> findFiltered(Class<Boleto> clazz, Integer startingAt, Integer maxPerPage, Map<String, Object> filters, String order, String... orderBy) throws ClassNotFoundException {
		String sql = "SELECT obj FROM Boleto obj Where 3=3 ";

		try {

			sql += getSqlFiltered(filters);
			
			if (orderBy.length > 0) {
				sql += " Order By";

				for (int i = 0; i < orderBy.length; i++) {
					sql += " obj." + orderBy[i] + " " + order;
					if (i < orderBy.length-1) {
						sql += ",";
					}
				}
			}

			TypedQuery<Boleto> query = dao.createQuery(sql, Boleto.class, new DefaultPaging(startingAt, maxPerPage));

			setParameterFiltered(filters, query);

			return query.getResultList();

		} catch (SGIException e) {
			e.printStackTrace();
		}

		return null;
	}
	
	private String getSqlFiltered(Map<String, Object> filters) {
		/**
		 *  Itera o HashMap para a criação do sql com as cláusulas de filtro.
		 */
		String sql = "";
		
		for (Map.Entry<String, Object> filter : filters.entrySet()) {
			if (filter.getValue() != null && filter.getValue() != "") {
				if (filter.getKey().toString().equals("codigoBoleto")) {
					sql += " AND obj.id = :codigoBoleto";
				} else if (filter.getKey().toString().equals("dataEmissaoInicio")) {
					sql += " AND obj.dataEmissao >= :dataEmissaoInicio";
				} else if (filter.getKey().toString().equals("dataEmissaoFim")) {
					sql += " AND obj.dataEmissao <= :dataEmissaoFim";
				} else if(filter.getKey().toString().equals("dataMovimentoInicio")){
					sql += "  AND EXISTS (SELECT m.boleto FROM MovimentoBoleto m "
							+ "WHERE obj = m.boleto "
							+ "		AND m.dataMovimento >= :dataMovimentoInicio)";
				} else if(filter.getKey().toString().equals("dataMovimentoFim")){
					sql += " AND EXISTS (SELECT m.boleto FROM MovimentoBoleto m "
							+ "WHERE obj = m.boleto "
							+ "		AND m.dataMovimento <= :dataMovimentoFim)";
				} else if(filter.getKey().toString().equals("dataMovimentoFim")){
					sql += " AND EXISTS (SELECT m.boleto FROM MovimentoBoleto m "
							+ "WHERE obj = m.boleto "
							+ "		AND m.dataMovimento <= :dataMovimentoFim)";
				} else{
					sql += " AND obj." + filter.getKey().toString() + " = :" + filter.getKey().toString().replace(".", "");
				}
			}
		}
		return sql;
	}
	

	@Override
	public Long getRowCountFiltered(Map<String, Object> filters,
			Class<Boleto> clazz) throws ClassNotFoundException {
		try{
			
			String sql = "Select count(obj) from Boleto obj Where 1=1 ";
			
			sql += getSqlFiltered(filters);
			
			Query query = dao.createQuery(sql);
	
			setParameterFiltered(filters, query);
			
			return (Long) query.getSingleResult();
		} catch (SGIException e) {
			logger.debug(e);
		}
		return null;
	}
	
	
	private void setParameterFiltered(Map<String, Object> filters,
			Query query) {
		/**
		 *  Itera o HashMap para a definição dos parâmetros.
		 */
		for (Map.Entry<String, Object> filter : filters.entrySet()) {
			if (filter.getValue() != null) {
				if (filter.getKey().toString().equals("id")) {
					query.setParameter(filter.getKey().toString().replace(".", ""), Integer.parseInt((String)filter.getValue()));
				} else {
					query.setParameter(filter.getKey().toString().replace(".", ""), filter.getValue());
				}
			}
		}
	}
	
	@Override
	public Boleto cancelar(Boleto model)
	{
		try {
			model.setSituacaoBoleto(SituacaoBoleto.CANCELADO);
			model = super.save(model);

			return model;

		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}

	
}
