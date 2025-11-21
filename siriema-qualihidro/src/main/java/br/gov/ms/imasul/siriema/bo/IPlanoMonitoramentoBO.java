package br.gov.ms.imasul.siriema.bo;

import java.sql.Connection;
import java.util.EnumSet;
import java.util.List;

import javax.ejb.Local;

import net.sf.jasperreports.engine.JRException;
import net.sf.jasperreports.engine.JasperPrint;
import br.gov.ms.imasul.siriema.domain.DeterminacaoParametroMonitoramento;
import br.gov.ms.imasul.siriema.entity.Amostra;
import br.gov.ms.imasul.siriema.entity.Coleta;
import br.gov.ms.imasul.siriema.entity.ColetaDemanda;
import br.gov.ms.imasul.siriema.entity.ColetaParametroMonitoramento;
import br.gov.ms.imasul.siriema.entity.ColetaTecnico;
import br.gov.ms.imasul.siriema.entity.Demanda;
import br.gov.ms.imasul.siriema.entity.GrupoParametroMonitoramento;
import br.gov.ms.imasul.siriema.entity.Matriz;
import br.gov.ms.imasul.siriema.entity.ParametroMonitoramento;
import br.gov.ms.imasul.siriema.entity.Pessoa;
import br.gov.ms.imasul.siriema.entity.PessoaFisica;
import br.gov.ms.imasul.siriema.entity.PlanoMonitoramento;
import br.gov.ms.imasul.siriema.entity.PontoMonitoramento;
import br.gov.ms.sgi.crud.bo.IBaseBO;
import br.gov.ms.sgi.crud.exception.SGIException;

/**
 *
 */
@Local
public interface IPlanoMonitoramentoBO extends IBaseBO<PlanoMonitoramento> {
	
	public List<PlanoMonitoramento> findAll();
	
	public List<PlanoMonitoramento> findAll(Integer startingAt, Integer maxPerPage, String order, String... sort) throws SGIException;
	
	List<Coleta> getColetas(PlanoMonitoramento model) throws SGIException;
		
	PlanoMonitoramento saveColetasPontosMonitoramento(PlanoMonitoramento model,
			List<PontoMonitoramento> pontosMonitoramento)
			throws SGIException;
	
	PlanoMonitoramento saveColetasQuantidade(PlanoMonitoramento model,
			int quantidadeColetas)
			throws SGIException;

	List<PontoMonitoramento> getPontosMonitoramento(PlanoMonitoramento model)
			throws SGIException;

	List<Demanda> getDemandasPontoMonitoramento(
			PontoMonitoramento model) throws SGIException;

	List<Demanda> getDemandasPrincipaisByPonto(
			PontoMonitoramento pontoMonitoramento) throws SGIException;

	List<Demanda> getDemandasColeta(Coleta coleta) throws SGIException;

	PlanoMonitoramento saveDemandasPontosDefinidos(PlanoMonitoramento model, Coleta coleta,
			List<Demanda> demandasSelectedThisColeta);

	Coleta getColetaById(Integer id) throws SGIException;
	
	public PlanoMonitoramento copyPlanoMonitoramento(PlanoMonitoramento planoMonitoramento) throws SGIException;
	
	PlanoMonitoramento saveDemandasPontosNaoDefinidos(PlanoMonitoramento model,
			Coleta coleta, List<Demanda> demandasPersistentColeta,
			Demanda demanda);

	List<GrupoParametroMonitoramento> getParametrosByColeta(
			Coleta coleta) throws SGIException;

	public List<ColetaParametroMonitoramento> getAmostrasByColeta(Coleta coleta) throws SGIException;

	List<ColetaParametroMonitoramento> getParametrosColeta(Coleta coleta)
			throws SGIException;

	void deleteDemandas(Coleta model);

	List<Amostra> getAllAmostrasByColeta(Coleta coleta) throws SGIException;

	PlanoMonitoramento autorizar(PlanoMonitoramento planoMonitoramento, PessoaFisica tecnico)
			throws SGIException;

	List<ColetaParametroMonitoramento> getAllColetasParametroMonitoramentoByAmostra(
			Amostra amostra) throws SGIException;
	
	void validateAutorizar(PlanoMonitoramento planoMonitoramento);

	List<ColetaParametroMonitoramento> getAllColetasParametroMonitoramentoLaboratorioWithoutAmostraByPlanoMonitoramento(
			PlanoMonitoramento planoMonitoramento) throws SGIException;

	List<Coleta> getAllColetasParametroMonitoramentoLaboratorioByPlanoMonitoramento(
			PlanoMonitoramento planoMonitoramento) throws SGIException;

	List<ColetaParametroMonitoramento> getAllColetaParametroMonitoramentoByColeta(
			Coleta coleta) throws SGIException;
	
	List<ColetaParametroMonitoramento> getAllColetasParametroMonitoramentoByPlanoMonitoramento(
			PlanoMonitoramento planoMonitoramento) throws SGIException;

	/**
	 * Método para recuperar todos as coletas parametro de monitoramento por plano de monitoramento
	 * @param planoMonitoramento
	 * @return List<ColetaParametroMonitoramento>
	 * @throws SGIException
	 */
	public List<ColetaParametroMonitoramento> getAllColetaParametroMonitoramentoByPlanoMonitoramento(
			PlanoMonitoramento planoMonitoramento) throws SGIException;

	void validateCancelar(PlanoMonitoramento planoMonitoramento);

	PlanoMonitoramento cancelar(PlanoMonitoramento planoMonitoramento)
			throws SGIException;
	
	/**
	 * Método para recuperar todos as coletas parametro de monitoramento por coleta e plano de monitoramento
	 * @param coleta
	 * @return List<ColetaParametroMonitoramento>
	 * @throws SGIException
	 */
	public List<ColetaParametroMonitoramento> getAllColetaParametroMonitoramentoByColetaPlanoMonitoramento(
			Coleta coleta) throws SGIException;

	/**
	 * Método para recuperar todos as coletas parametro de monitoramento por coleta e parametro do tipo laboratorio
	 * @param coleta
	 * @return List<ColetaParametroMonitoramento>
	 * @throws SGIException
	 */
	public List<ColetaParametroMonitoramento> getAllColetaParametroMonitoramentoByColetaParametroLaboratorio(
			Coleta coleta) throws SGIException;

	public List<ColetaDemanda> getColetaDemandaByColeta(Coleta coleta);

	void validateImprimirColetas(PlanoMonitoramento planoMonitoramento);

	/**
	 * Método para gerar o jasper do relatório de Ponto(s) de Monitoramento por Plano de Monitoramento
	 * @param caminhoRelatorio
	 * @param planoMonitoramento
	 * @param conn
	 * @return JasperPrint
	 * @throws SGIException
	 * @throws JRException
	 */
	public JasperPrint imprimirPontoMonitoramentoByPlanoMonitoramento(String caminhoRelatorio, PlanoMonitoramento planoMonitoramento, Connection conn) throws SGIException, JRException;

	void validateExcluir(PlanoMonitoramento planoMonitoramento);



	void gerarFichaColetas(PlanoMonitoramento model, PessoaFisica tecnicoPrincipal,
			List<ColetaTecnico> coletaTecnicos, PessoaFisica responsavelColeta,
			Pessoa unidadeColetora);

	JasperPrint imprimirFichaColeta(String caminhoRelatorio,
			PlanoMonitoramento planoMonitoramento, String unidadeColetadora,
			String coordenador, String telefone, Connection conn)
			throws SGIException, JRException;

	JasperPrint imprimirEtiquetasAmostraByPlanoMonitoramento(
			String caminhoRelatorio, PlanoMonitoramento planoMonitoramento,
			String unidadeColetadora, Connection conn) throws SGIException, JRException;

	void validateImprimirEtiquetas(PlanoMonitoramento planoMonitoramento);
	
	public void savePontosNaoDefinidos(Coleta coletaDefault, List<Coleta> coletas) throws SGIException;

	public void deleteParametros(Coleta model,
			List<ColetaParametroMonitoramento> coletaParametroMonitoramento);

	PlanoMonitoramento saveParametros(PlanoMonitoramento model, Coleta coleta,
			List<ColetaParametroMonitoramento> parametrosParaInserir);

	PlanoMonitoramento removeParametros(PlanoMonitoramento model,
			Coleta coleta,
			List<ColetaParametroMonitoramento> parametrosParaRemover);

	public List<Coleta> getColetasParaReplicacaoAmostra(Amostra amostra, List<Coleta> coletasPlanoMonitoramentoLaboratorio) throws SGIException;

	public void replicarAmostra(Coleta[] coletasParaReplicacaoAmostraSelected,
			Amostra amostra) throws SGIException;

	public List<ColetaParametroMonitoramento> getAllByColetaAndMatrizAndDeterminacaoParametro(
			Coleta coleta, Matriz matriz, EnumSet<DeterminacaoParametroMonitoramento> determinacaoValor) throws SGIException;

	public List<PlanoMonitoramento> getallByAnalisePrevistaAndParametroMonitoramento(ParametroMonitoramento parametroMonitoramento);

}