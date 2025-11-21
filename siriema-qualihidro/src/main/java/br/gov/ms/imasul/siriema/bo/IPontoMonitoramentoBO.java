package br.gov.ms.imasul.siriema.bo;

import br.gov.ms.imasul.siriema.entity.*;
import br.gov.ms.sgi.crud.bo.IBaseBO;
import br.gov.ms.sgi.crud.exception.SGIException;
import net.sf.jasperreports.engine.JRException;
import net.sf.jasperreports.engine.JasperPrint;

import javax.ejb.Local;
import java.sql.Connection;
import java.util.List;
import java.util.Map;

/**
 *
 */
@Local
public interface IPontoMonitoramentoBO extends IBaseBO<PontoMonitoramento> {

	List<PontoMonitoramento> findFiltered(Class<PontoMonitoramento> clazz, Map<String, Object> filters) throws SGIException, ClassNotFoundException;

	List<PontoMonitoramento> findByGeometries(List<Integer> geometries) throws SGIException;

	List<PontoMonitoramentoPadraoQualidade> getPadraoQualidades(
			PontoMonitoramento model) throws SGIException;

	PontoMonitoramento save(PontoMonitoramento model) throws SGIException;

	PontoMonitoramento save(PontoMonitoramento model, List<PontoMonitoramentoPadraoQualidade> pontoMonitoramentoPadraoQualidades, List<Demanda> demandasPrincipais, List<Demanda> demandasSecundarias, List<PontoMonitoramentoImagem> pontoMonitoramentoImagems) throws SGIException;

	List<PontoMonitoramento> findAllFilter(Class<PontoMonitoramento> clazz, Map<String, Object> filters) throws SGIException;

	List<PontoMonitoramentoImagem> getPontoMonitoramentoImagems(PontoMonitoramento model) throws SGIException;

	void validateAddPadraoQualidade(PontoMonitoramentoPadraoQualidade variavel, List<PontoMonitoramentoPadraoQualidade> list) throws SGIException;

	List<PontoMonitoramento> findAll() throws SGIException;

	JasperPrint imprimirPontoMonitoramento(String caminhoRelatorio,
			PontoMonitoramento model, Connection conn) throws SGIException,
			JRException;
	
	public List<PontoMonitoramento> autoComplete(String numero) throws SGIException, Exception;

	public List<DemandaPontoMonitoramento> getDemandasPrincipais(
			PontoMonitoramento model, boolean incluirInativas)
			throws SGIException;

	public List<DemandaPontoMonitoramento> getDemandasSecundarias(
			PontoMonitoramento model, boolean incluirInativas)
			throws SGIException;

	public List<DemandaPontoMonitoramento> getDemandas(PontoMonitoramento model,
			boolean incluirInativas, boolean isPrincipal) throws SGIException;

	public List<PontoMonitoramento> findAllByCorpoDaguaGeometry(CorpoDagua corpoDagua)
			throws SGIException;

	void deletePontoMonitoramentoImagem(PontoMonitoramento model, PontoMonitoramentoImagem imagem) throws SGIException;

	public PontoMonitoramento findByNumero(String numero) throws SGIException;

	public List<PontoMonitoramento> findAllCustom() throws SGIException;

	public PontoMonitoramento findByIdCustom(Integer id) throws SGIException;
}
