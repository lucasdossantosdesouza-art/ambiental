package br.com.nexen.florestal.util;

import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

import br.com.nexen.florestal.model.CarimboEletronico;
import br.com.nexen.florestal.model.CarimboProduto;
import br.com.nexen.florestal.model.DocumentoProducao;
import br.com.nexen.florestal.model.DocumentoProducaoProduto;
import br.com.nexen.florestal.model.Pessoa;
import br.com.nexen.florestal.model.Produto;
import br.com.nexen.florestal.model.Unidade;
import br.com.nexen.xfweb.util.QueryUtil;

public class DocumentoProducaoUtil {

	/**
	 * Retorna verdadeiro se o documento possui saldo
	 * 
	 * @return Double
	 */
	public static boolean hasSaldo(DocumentoProducao documentoProducao) {

		if (documentoProducao.getStatus().equals(
				DocumentoProducao.Status.Aprovado)) {
			double totalVolumeDocumento = 0.0d;
			double totalVolumeTransportado = 0.0d;
			double saldo = 0.0d;

			/**
			 * calcula o volume total do documento em m³
			 */
			for (Iterator<DocumentoProducaoProduto> iter = documentoProducao
					.getDocumentoProdutos(); iter.hasNext();) {
				DocumentoProducaoProduto item = iter.next();
				Produto produto = item.getProduto();
				Unidade unidadeOrigem = item.getUnidade();
				/**
				 * Pega a unidade M3
				 */
				Map<String, Object> criteria = new HashMap<String, Object>();
				criteria.put("simbolo", "M3");
				Unidade unidadeDestino = QueryUtil
						.find(Unidade.class, criteria);

				Double quantidadeItem = ConversaoReposicaoUtil.converter(
						produto, unidadeOrigem, produto, unidadeDestino, item
								.getQuantidade());
				totalVolumeDocumento += quantidadeItem;
			}

			/**
			 * calcula o volume transportado do produto em m³ (carimbos
			 * pendentes e aprovados)
			 */
			for (Iterator<CarimboEletronico> iter = documentoProducao
					.getCarimboEletronicos(); iter.hasNext();) {
				CarimboEletronico item = iter.next();
				if (item.getStatus().equals(CarimboEletronico.Status.Aprovado)
						|| item.getStatus().equals(
								CarimboEletronico.Status.Pendente)) {
					for (Iterator<CarimboProduto> iter2 = item
							.getCarimboProdutos(); iter2.hasNext();) {
						CarimboProduto carimboProduto = iter2.next();
						if (carimboProduto.getStatus().intValue() == CarimboProduto.APROVADO
								.intValue()) {

							Produto produto = carimboProduto.getProduto();
							Unidade unidadeOrigem = carimboProduto.getUnidade();
							/**
							 * Pega a unidade M3
							 */
							Map<String, Object> criteria = new HashMap<String, Object>();
							criteria.put("simbolo", "M3");
							Unidade unidadeDestino = QueryUtil.find(
									Unidade.class, criteria);
							Double quantidadeItem = ConversaoReposicaoUtil
									.converter(produto, unidadeOrigem, produto,
											unidadeDestino, carimboProduto
													.getQuantidade());
							totalVolumeTransportado += quantidadeItem;
						}

					}
				}
			}
			saldo = totalVolumeDocumento - totalVolumeTransportado;
			if (saldo > 0.0d) {
				return true;
			} else {
				return false;
			}
		} else {
			return false;
		}
	}

	/**
	 * Retorna o saldo de um determinado produto no documento.
	 * 
	 * @param produto
	 *            Produto
	 * @return Integer
	 */
	public static Double getSaldo(DocumentoProducao documentoProducao,
			Produto produto, Unidade unit) {
		if (documentoProducao.getStatus().equals(
				DocumentoProducao.Status.Aprovado)) {
			if (contemProduto(documentoProducao, produto)) {
				double totalVolumeProduto = 0.0d;
				double totalVolumeTransportado = 0.0d;
				double saldo = 0.0d;
				/**
				 * calcula o volume total desse produto nesse documento na
				 * unidade passada como parâmetro
				 */
				for (Iterator<DocumentoProducaoProduto> iter = documentoProducao
						.getDocumentoProdutos(); iter.hasNext();) {
					DocumentoProducaoProduto item = iter.next();
					if (item.getProduto().getPkProduto().equals(
							produto.getPkProduto())
							&& (item.getUnidade().getPkUnidade().equals(unit.getPkUnidade()))) {
						Double quantidadeItem = item.getQuantidade();
						totalVolumeProduto = totalVolumeProduto
								+ quantidadeItem.doubleValue();
					}
				}
				/**
				 * calcula o volume transportado do produto em mdc
				 */
				for (Iterator<CarimboEletronico> iter = documentoProducao
						.getCarimboEletronicos(); iter.hasNext();) {
					CarimboEletronico item = iter.next();
					if (item.getStatus().equals(
							CarimboEletronico.Status.Aprovado)
							|| item.getStatus().equals(
									CarimboEletronico.Status.Pendente)) {
						for (Iterator<CarimboProduto> iter2 = item
								.getCarimboProdutos(); iter2.hasNext();) {
							CarimboProduto carimboProduto = iter2.next();
							if (carimboProduto.getStatus().intValue() == CarimboProduto.APROVADO
									.intValue()
									&& carimboProduto.getProduto()
											.getPkProduto().equals(
													produto.getPkProduto())
									&& carimboProduto.getUnidade()
											.getPkUnidade().equals(unit.getPkUnidade())) {
								Double quantidadeItem = carimboProduto
										.getQuantidade();
								totalVolumeTransportado = totalVolumeTransportado
										+ quantidadeItem.doubleValue();
							}

						}
					}
				}
				saldo = totalVolumeProduto - totalVolumeTransportado;
				return new Double(saldo);
			} else {
				return null;
			}
		} else {
			return null;
		}
	}

	/**
	 * Calcula o saldo do documento de produção, desprezando a quantidade
	 * utilizada pelo carimbo do parametro
	 * 
	 * @param produto
	 *            Produto
	 * @return Integer
	 */
	public static Double getSaldo(DocumentoProducao documentoProducao,
			Produto produto, Unidade unit, CarimboEletronico carimboEletronico) {

		if (documentoProducao.getStatus().equals(
				DocumentoProducao.Status.Aprovado)) {
			if (contemProduto(documentoProducao, produto)) {

				double totalVolumeProduto = 0.0d;
				double totalVolumeTransportado = 0.0d;
				double saldo = 0.0d;
				/**
				 * calcula o volume total desse produto em mdc nesse documento
				 */
				for (Iterator<DocumentoProducaoProduto> iter = documentoProducao
						.getDocumentoProdutos(); iter.hasNext();) {
					DocumentoProducaoProduto item = iter.next();
					if (item.getProduto().getPkProduto().equals(
							produto.getPkProduto())
							&& (item.getUnidade().getPkUnidade().equals(unit.getPkUnidade()))) {
						Double quantidadeItem = item.getQuantidade();
						totalVolumeProduto = totalVolumeProduto
								+ quantidadeItem.doubleValue();
					}
				}
				/**
				 * calcula o volume transportado do produto em mdc
				 */
				Iterator<CarimboEletronico> iCarimboEletronicos = documentoProducao
						.getCarimboEletronicos();

				while (iCarimboEletronicos.hasNext()) {
					CarimboEletronico item = iCarimboEletronicos.next();

					if ((item.getPkCarimboEletronico().intValue() != carimboEletronico
							.getPkCarimboEletronico().intValue())
							&& (item.getStatus().equals(
									CarimboEletronico.Status.Aprovado) || item
									.getStatus().equals(
											CarimboEletronico.Status.Pendente))) {
						Iterator<CarimboProduto> iCarimboProdutos = item
								.getCarimboProdutos();
						while (iCarimboProdutos.hasNext()) {
							CarimboProduto carimboProduto = (CarimboProduto) iCarimboProdutos
									.next();
							if (carimboProduto.getProduto().getPkProduto()
									.intValue() == produto.getPkProduto()
									.intValue()
									&& (carimboProduto.getUnidade()
											.getPkUnidade().equals(unit.getPkUnidade()))) {
								Double quantidadeItem = carimboProduto
										.getQuantidade();
								totalVolumeTransportado = totalVolumeTransportado
										+ quantidadeItem.doubleValue();
							}

						}
					}
				}
				saldo = totalVolumeProduto - totalVolumeTransportado;
				return new Double(saldo);
			} else {
				return null;
			}
		} else {
			return null;
		}
	}

	/**
	 * Retorna o saldo durante um determinado espaço de tempo
	 * 
	 * @param unidade
	 *            Integer Unidade a ser medido o saldo
	 * @return Double Saldo dessa unidade no documento
	 */
	public static Double getSaldoPeriodo(DocumentoProducao documentoProducao,
			Unidade unidade, String dInicio, String dFim) {

		if (documentoProducao.getStatus().equals(
				DocumentoProducao.Status.Aprovado)) {
			double totalVolumeDocumento = 0.0d;
			double totalVolumeTransportado = 0.0d;
			double saldo = 0.0d;

			/**
			 * recupera o total de volume do documento para aquela unidade
			 */

			Iterator<DocumentoProducaoProduto> iDocumentoProduto = documentoProducao
					.getDocumentoProdutos();
			while (iDocumentoProduto.hasNext()) {
				DocumentoProducaoProduto documentoProducaoProduto = iDocumentoProduto.next();
				if (documentoProducaoProduto.getUnidade().equals(unidade)) {
					totalVolumeDocumento = +documentoProducaoProduto.getQuantidade()
							.doubleValue();
				}
			}

			/**
			 * recupera o volume transportado dessa unidade
			 */
			Iterator<CarimboEletronico> iter = documentoProducao
					.getCarimbosPeriodo(dInicio, dFim);
			while (iter.hasNext()) {
				CarimboEletronico item = iter.next();
				if (item.getStatus().equals(CarimboEletronico.Status.Aprovado)
						|| item.getStatus().equals(
								CarimboEletronico.Status.Pendente)) {
					Iterator<CarimboProduto> iter2 = item.getCarimboProdutos();
					while (iter2.hasNext()) {
						CarimboProduto carimboProduto = iter2.next();
						if (carimboProduto.getUnidade().equals(unidade)) {
							totalVolumeTransportado = totalVolumeTransportado
									+ carimboProduto.getQuantidade()
											.doubleValue();
						}
					}
				}
			}

			saldo = totalVolumeDocumento - totalVolumeTransportado;
			return new Double(saldo);
		} else {
			return null;
		}
	}

	/**
	 * Retorna o saldo de uma determinada unidade no documento. até uma
	 * determinada data
	 * 
	 * @param unidade
	 *            Integer Unidade a ser medido o saldo
	 * @return Double Saldo dessa unidade no documento
	 */
	public static Double getSaldoData(DocumentoProducao documentoProducao,
			Unidade unidade, String dFim) {

		if (documentoProducao.getStatus().equals(
				DocumentoProducao.Status.Aprovado)) {
			double totalVolumeDocumento = 0.0d;
			double totalVolumeTransportado = 0.0d;
			double saldo = 0.0d;

			/**
			 * recupera o total de volume do documento para aquela unidade
			 */

			Iterator<DocumentoProducaoProduto> iDocumentoProduto = documentoProducao
					.getDocumentoProdutos();
			while (iDocumentoProduto.hasNext()) {
				DocumentoProducaoProduto documentoProducaoProduto = iDocumentoProduto.next();
				if (documentoProducaoProduto.getUnidade().equals(unidade)) {
					totalVolumeDocumento = +documentoProducaoProduto.getQuantidade()
							.doubleValue();
				}
			}

			/**
			 * recupera o volume transportado dessa unidade
			 */
			Iterator<CarimboEletronico> iter = documentoProducao.getCarimbosData(dFim);
			while (iter.hasNext()) {
				CarimboEletronico item = iter.next();
				if (item.getStatus().equals(CarimboEletronico.Status.Aprovado)
						|| item.getStatus().equals(
								CarimboEletronico.Status.Pendente)) {
					Iterator<CarimboProduto> iter2 = item.getCarimboProdutos();
					while (iter2.hasNext()) {
						CarimboProduto carimboProduto = iter2.next();
						if (carimboProduto.getUnidade().equals(unidade)) {
							totalVolumeTransportado = totalVolumeTransportado
									+ carimboProduto.getQuantidade()
											.doubleValue();
						}
					}
				}
			}

			saldo = totalVolumeDocumento - totalVolumeTransportado;
			return new Double(saldo);
		} else {
			return null;
		}
	}

	public static double getVolume(DocumentoProducao documentoProducao, int restrito, Unidade unidade) {
		double totalVolumeDocumento = 0.0d;

		/**
		 * recupera o total de volume do documento para aquela unidade
		 */

		Iterator<DocumentoProducaoProduto> iDocumentoProduto = documentoProducao
				.getDocumentoProdutos();
		while (iDocumentoProduto.hasNext()) {
			DocumentoProducaoProduto documentoProducaoProduto = iDocumentoProduto.next();
			if (documentoProducaoProduto.getUnidade().getPkUnidade().equals(unidade.getPkUnidade())
					&& documentoProducaoProduto.getRestrito().intValue() == restrito) {
				totalVolumeDocumento = +documentoProducaoProduto.getQuantidade()
						.doubleValue();
			}
		}
		return totalVolumeDocumento;
	}

	/**
	 * Retorna o saldo de uma determinada unidade no documento. até uma
	 * determinada data
	 * 
	 * @param unidade
	 *            Integer Unidade a ser medido o saldo
	 * @return Double Saldo dessa unidade no documento
	 */
	public static Double getSaldoRestrito(DocumentoProducao documentoProducao, Unidade unidade, Pessoa pessoa) {

		if (documentoProducao.getStatus().equals(DocumentoProducao.Status.Aprovado)) {
			double totalVolumeDocumento = 0.0d;
			double totalVolumeTransportado = 0.0d;
			double saldo = 0.0d;

			/**
			 * recupera o total de volume do documento para aquela unidade
			 */

			Iterator<DocumentoProducaoProduto> iDocumentoProduto = documentoProducao
					.getDocumentoProdutos();
			while (iDocumentoProduto.hasNext()) {
				DocumentoProducaoProduto documentoProducaoProduto = iDocumentoProduto.next();
				if (documentoProducaoProduto.getUnidade().equals(unidade)
						&& documentoProducaoProduto.getRestrito().intValue() == DocumentoProducaoProduto.RESTRITO) {
					totalVolumeDocumento = +documentoProducaoProduto.getQuantidade()
							.doubleValue();
				}
			}

			/**
			 * recupera o volume transportado dessa unidade
			 */
			// Instancia o SimpleDateForma, o calendar e a o Date com a data
			// atual
			Date hoje = new Date();
			Calendar cal = Calendar.getInstance();
			cal.setTime(hoje);

			// Pega o primeiro dia do mes atual
			cal.set(Calendar.DAY_OF_MONTH, 1);
			Date dataInicial = cal.getTime();

			// Pega a colecao de carimbos do inicio do mes até hoje
			Iterator<CarimboEletronico> iter = CarimboEletronico
					.findByRemetentePeriodo(pessoa.getPkPessoa(), dataInicial,
							hoje);

			while (iter.hasNext()) {
				CarimboEletronico item = iter.next();
				if (item.getStatus().equals(CarimboEletronico.Status.Aprovado)
						|| item.getStatus().equals(
								CarimboEletronico.Status.Pendente)) {
					Iterator<CarimboProduto> iter2 = item.getCarimboProdutos();
					while (iter2.hasNext()) {
						CarimboProduto carimboProduto = iter2.next();
						if (carimboProduto.getUnidade().equals(unidade)) {
							totalVolumeTransportado = totalVolumeTransportado
									+ carimboProduto.getQuantidade()
											.doubleValue();
						}
					}
				}
			}

			saldo = totalVolumeDocumento - totalVolumeTransportado;
			return new Double(saldo);
		} else {
			return null;
		}
	}

	/**
	 * Retorna o saldo de uma determinada unidade no documento. até uma
	 * determinada data
	 * 
	 * @param unidade
	 *            Integer Unidade a ser medido o saldo
	 * @return Double Saldo dessa unidade no documento
	 */
	public static Double getSaldoDataAnterior(DocumentoProducao documentoProducao,
			Integer unidade, String dFim) {

		if (documentoProducao.getStatus().equals(
				DocumentoProducao.Status.Aprovado)) {
			double totalVolumeDocumento = 0.0d;
			double totalVolumeTransportado = 0.0d;
			double saldo = 0.0d;

			/**
			 * recupera o valor da unidade correspondente no documento
			 */
			Iterator<DocumentoProducaoProduto> iDocumentoProduto = documentoProducao
					.getDocumentoProdutos();
			while (iDocumentoProduto.hasNext()) {
				DocumentoProducaoProduto documentoProducaoProduto = iDocumentoProduto.next();
				if (documentoProducaoProduto.getUnidade().equals(unidade)) {
					totalVolumeDocumento = +documentoProducaoProduto.getQuantidade()
							.doubleValue();
				}
			}

			/**
			 * recupera o volume transportado dessa unidade
			 */
			Iterator<CarimboEletronico> iter = documentoProducao
					.getCarimbosDataAnterior(dFim);
			while (iter.hasNext()) {
				CarimboEletronico item = iter.next();
				if (item.getStatus().equals(CarimboEletronico.Status.Aprovado)
						|| item.getStatus().equals(
								CarimboEletronico.Status.Pendente)) {
					Iterator<CarimboProduto> iter2 = item.getCarimboProdutos();
					while (iter2.hasNext()) {
						CarimboProduto carimboProduto = (CarimboProduto) iter2
								.next();
						if (carimboProduto.getUnidade().equals(unidade)) {
							totalVolumeTransportado = totalVolumeTransportado
									+ carimboProduto.getQuantidade()
											.doubleValue();
						}
					}
				}
			}
			saldo = totalVolumeDocumento - totalVolumeTransportado;
			return new Double(saldo);
		} else {
			return null;
		}
	}

	/**
	 * Verifica se o documento contem o produto passado como parametro
	 * 
	 * @param produto
	 *            Produto
	 * @return boolean
	 */
	public static boolean contemProduto(DocumentoProducao documentoProducao,
			Produto produto) {
		boolean encontrado = false;

		for (Iterator<DocumentoProducaoProduto> iter = documentoProducao
				.getDocumentoProdutos(); iter.hasNext();) {
			DocumentoProducaoProduto item = iter.next();
			encontrado = item.getProduto().getPkProduto().equals(
					produto.getPkProduto());
			if (encontrado) {
				break;
			}
		}
		return encontrado;
	}
}
