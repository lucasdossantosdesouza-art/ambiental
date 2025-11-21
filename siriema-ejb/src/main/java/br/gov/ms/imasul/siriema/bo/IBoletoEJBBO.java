package br.gov.ms.imasul.siriema.bo;

import java.sql.Connection;
import java.util.List;
import java.util.Map;

import javax.ejb.Local;

import net.sf.jasperreports.engine.JRException;
import net.sf.jasperreports.engine.JasperPrint;
import br.gov.ms.imasul.siriema.entity.Boleto;
import br.gov.ms.imasul.siriema.entity.MovimentoBoleto;
import br.gov.ms.sgi.crud.bo.IBaseBO;
import br.gov.ms.sgi.crud.exception.SGIException;

/**
 *
 */
@Local
public interface IBoletoEJBBO extends IBaseBO<Boleto> {
	
	public List<MovimentoBoleto> getMovimentoBoletos(Boleto model) throws SGIException;

	public Boleto cancelar(Boleto model);

	public JasperPrint imprimirListagemArrecadacaoDiaria(
			Map<String, Object> reportFilters, String caminho, Connection conn) throws SGIException, JRException;

	public JasperPrint imprimirListagemBoletos(Map<String, Object> params,
			String caminhoReports, Connection conn) throws SGIException, JRException;

	public JasperPrint imprimirArrecadacaoConsolidada(Map<String, Object> params,
			String caminhoRelatorio, Connection conn) throws SGIException,
			JRException;
	
	public void parcelaBoleto(Boleto model, Double valorUfermsAtual,
			Integer quantidadeParcelas, boolean vencimentoMesAtual,
			Integer diaVencimento);

}
