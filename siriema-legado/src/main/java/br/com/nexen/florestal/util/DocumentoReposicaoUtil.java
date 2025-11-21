package br.com.nexen.florestal.util;

import java.util.Date;
import java.util.Iterator;

import br.com.nexen.florestal.model.CarimboEletronico;
import br.com.nexen.florestal.model.CarimboProduto;
import br.com.nexen.florestal.model.DocumentoReposicao;
import br.com.nexen.florestal.model.Unidade;

public class DocumentoReposicaoUtil {

	/**
	 * 
	 * @param unidade
	 *            Integer
	 * @param carimboEletronico
	 *            CarimboEletronico
	 * @return Double Calcula o saldo do documento de reposição, desprezando a
	 *         quantidade utilizada pelo carimbo do parametro
	 */
	public static Double getSaldo(DocumentoReposicao documentoReposicao,
			Unidade unidade, CarimboEletronico carimboEletronico) {

		if (documentoReposicao.getStatus().equals(
				DocumentoReposicao.Status.Aprovado)) {
			double totalVolumeDocumento = 0.0d;
			double totalVolumeTransportado = 0.0d;
			double saldo = 0.0d;

			/**
			 * recupera o valor da unidade correspondente no documento
			 */
			totalVolumeDocumento = documentoReposicao.getVolume();

			/**
			 * recupera o volume transportado dessa unidade
			 */
			Iterator<CarimboEletronico> iter = documentoReposicao
					.getCarimbosEletronicos().listIterator();
			while (iter.hasNext()) {
				CarimboEletronico item = iter.next();
				if ((item.getStatus().equals(CarimboEletronico.Status.Aprovado) || item
						.getStatus().equals(CarimboEletronico.Status.Pendente))
						&& !item.equals(carimboEletronico)) {
					Iterator<CarimboProduto> iter2 = item.getCarimboProdutos();
					while (iter2.hasNext()) {
						CarimboProduto carimboProduto = (CarimboProduto) iter2
								.next();
						if (carimboProduto.getUnidade().equals(unidade)) {
							totalVolumeTransportado = totalVolumeTransportado
									+ carimboProduto.getQuantidade();
						} else {
							totalVolumeTransportado = totalVolumeTransportado
									+ ConversaoReposicaoUtil.converter(
											carimboProduto.getProduto(),
											carimboProduto.getUnidade(),
											carimboProduto.getProduto(),
											unidade, carimboProduto
													.getQuantidade());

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
	 * Retorna o saldo de uma determinada unidade no documento.
	 * 
	 * @param unidade
	 *            Integer Unidade a ser medido o saldo
	 * @return Double Saldo dessa unidade no documento
	 */

	public static Double getSaldo(DocumentoReposicao documentoReposicao,
			Unidade unidade) {

		if (documentoReposicao.getStatus().equals(
				DocumentoReposicao.Status.Aprovado)) {
			double totalVolumeDocumento = documentoReposicao.getVolume();
			double totalVolumeTransportado = 0.0d;
			double saldo = 0.0d;

			/**
			 * recupera o volume transportado dessa unidade
			 */
			Iterator<CarimboEletronico> iter = documentoReposicao
					.getCarimbosEletronicos().listIterator();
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
						} else {
							totalVolumeTransportado = totalVolumeTransportado
									+ ConversaoReposicaoUtil.converter(
											carimboProduto.getProduto(),
											carimboProduto.getUnidade(),
											carimboProduto.getProduto(),
											unidade, carimboProduto
													.getQuantidade());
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
	public static Double getSaldoDataAnterior(
			DocumentoReposicao documentoReposicao, Unidade unidade, Date dFim) {

		if (documentoReposicao.getStatus().equals(
				DocumentoReposicao.Status.Aprovado)) {
			double totalVolumeDocumento = documentoReposicao.getVolume();
			double totalVolumeTransportado = 0.0d;
			double saldo = 0.0d;

			/**
			 * recupera o volume transportado dessa unidade
			 */
			Iterator<CarimboEletronico> iter = documentoReposicao
					.getCarimbosDataAnterior(dFim).listIterator();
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
						} else {
							totalVolumeTransportado = totalVolumeTransportado
									+ ConversaoReposicaoUtil.converter(
											carimboProduto.getProduto(),
											carimboProduto.getUnidade(),
											carimboProduto.getProduto(),
											unidade, carimboProduto
													.getQuantidade());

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
	public static Double getSaldoData(DocumentoReposicao documentoReposicao,
			Unidade unidade, Date dFim) {

		if (documentoReposicao.getStatus().equals(
				DocumentoReposicao.Status.Aprovado)) {
			double totalVolumeDocumento = documentoReposicao.getVolume();
			double totalVolumeTransportado = 0.0d;
			double saldo = 0.0d;

			/**
			 * recupera o volume transportado dessa unidade
			 */
			Iterator<CarimboEletronico> iter = documentoReposicao
					.getCarimbosDataPosterior(dFim).listIterator();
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
						} else {
							totalVolumeTransportado = totalVolumeTransportado
									+ ConversaoReposicaoUtil.converter(
											carimboProduto.getProduto(),
											carimboProduto.getUnidade(),
											carimboProduto.getProduto(),
											unidade, carimboProduto
													.getQuantidade());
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
	 * Retorna o saldo de uma determinada unidade no documento. durante um
	 * determinado espaço de tempo
	 * 
	 * @param unidade
	 *            Integer Unidade a ser medido o saldo
	 * @return Double Saldo dessa unidade no documento
	 */
	public static Double getSaldoPeriodo(DocumentoReposicao documentoReposicao,
			Unidade unidade, Date dInicio, Date dFim) {

		if (documentoReposicao.getStatus().equals(
				DocumentoReposicao.Status.Aprovado)) {
			double totalVolumeDocumento = documentoReposicao.getVolume();
			double totalVolumeTransportado = 0.0d;
			double saldo = 0.0d;

			/**
			 * recupera o volume transportado dessa unidade
			 */
			Iterator<CarimboEletronico> iter = documentoReposicao
					.getCarimbosDataPeriodo(dInicio, dFim).listIterator();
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
						} else {
							totalVolumeTransportado = totalVolumeTransportado
							+ ConversaoReposicaoUtil.converter(
									carimboProduto.getProduto(),
									carimboProduto.getUnidade(),
									carimboProduto.getProduto(),
									unidade, carimboProduto
											.getQuantidade());
						}
					}
				}
			}
			saldo = totalVolumeDocumento - totalVolumeTransportado;
			return saldo;
		} else {
			return null;
		}
	}
}
