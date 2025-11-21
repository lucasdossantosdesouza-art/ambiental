package br.gov.ms.imasul.siriema.bo;

import java.util.List;

import javax.ejb.Local;

import br.gov.ms.imasul.siriema.domain.DeterminacaoParametroMonitoramento;
import br.gov.ms.imasul.siriema.domain.SituacaoAnalise;
import br.gov.ms.imasul.siriema.domain.SituacaoParametroMonitoramento;
import br.gov.ms.imasul.siriema.domain.SituacaoPlanoMonitoramento;
import br.gov.ms.imasul.siriema.entity.Amostra;
import br.gov.ms.imasul.siriema.entity.Analise;
import br.gov.ms.imasul.siriema.entity.Coleta;
import br.gov.ms.imasul.siriema.entity.ColetaDemanda;
import br.gov.ms.imasul.siriema.entity.ColetaImagem;
import br.gov.ms.imasul.siriema.entity.ColetaParametroMonitoramento;
import br.gov.ms.imasul.siriema.entity.ColetaTecnico;
import br.gov.ms.imasul.siriema.entity.DemandaPontoMonitoramento;
import br.gov.ms.imasul.siriema.entity.PessoaFisica;
import br.gov.ms.imasul.siriema.entity.VariavelAnalise;
import br.gov.ms.sgi.crud.bo.IBaseBO;
import br.gov.ms.sgi.crud.exception.SGIException;

/**
 *
 */
@Local
public interface IColetaBO extends IBaseBO<Coleta> {
	
	List<Amostra> getAmostras(Coleta model) throws SGIException;
	
	void insertAmostras(Coleta model, List<Amostra> list) throws SGIException;

	void deleteAmostras(Coleta model) throws SGIException;
		
	List<ColetaParametroMonitoramento> getColetaParametroMonitoramentos(Coleta model) throws SGIException;
	
	List<ColetaParametroMonitoramento> findAllColetaParametroMonitoramentosByColeta(Coleta model) throws SGIException;
	
	public void deleteColetaImagem(Coleta model, ColetaImagem coletaImagem) throws SGIException;
	
	public void deleteColetaImagems(Coleta model) throws SGIException;
	
	void insertColetaParametroMonitoramentos(Coleta model, List<ColetaParametroMonitoramento> list) throws SGIException;

	void deleteColetaParametroMonitoramentos(Coleta model) throws SGIException;
		
	List<ColetaDemanda> getColetaDemandas(Coleta model) throws SGIException;
	
	void insertColetaDemandas(Coleta model, List<ColetaDemanda> list) throws SGIException;

	void deleteColetaDemandas(Coleta model) throws SGIException;
		
	Coleta save(Coleta model, PessoaFisica pessoaLogada) throws SGIException;

	List<ColetaParametroMonitoramento> getColetaParametroMonitoramentosHasAmostra(
			Coleta model) throws SGIException;

	void insertColetaTecnicos(Coleta model, List<ColetaTecnico> list)
			throws SGIException;

	void deleteColetaTecnicos(Coleta model) throws SGIException;
	
	public List<Coleta> findAllByPlanoAutorizado() throws SGIException;

	Coleta justificar(Coleta coleta, PessoaFisica pessoaLogada) throws SGIException;

	/**
	 * Método para validar e efetuar a alteração da situação da coleta para realizado 
	 * caso todas a situações sejam atendidas
	 * @param coleta
	 * @throws SGIException
	 */
	public Coleta validarRealizacaoColeta(Coleta coleta, PessoaFisica pessoaLogada) throws SGIException;
	
	/**
	 * Método para calcular o resultado de coleta parametro de monitoramento apartir 
	 * do valor da coleta parametro de monitoramento
	 * contra o valor de referencia do parametro de monitoramento
	 * @param coleta
	 * @return Coleta
	 * @throws SGIException
	 */
	public Coleta calcularResultadoColetaParametroMonitoramento(Coleta coleta) throws SGIException;
	
	/**
	 * Método para validar a coleta parametro de monitoramento
	 * @param coleta
	 * @return Coleta 
	 * @throws SGIException
	 */
	public Coleta validarColetaParametroMonitoramento(Coleta coleta) throws SGIException;
	
	/**
	 * Método para validar a coleta se todos os itens de coletaParametroMonitoramento estão validos ou justificados e 
	 * se nenhuma analise possuir situação de prevista.  
	 * @param coleta
	 * @return Coleta com alteração de situação caso seja validada
	 * @throws SGIException
	 */
	public Coleta validarColeta(Coleta coleta) throws SGIException;
	
	/**
	 * Método para setar ao atributo disable a validação de recebimento ou edição da amostra 
	 * caso possua alguma analise diferente de Prevista.  
	 * @return List<Amostra>
	 * @throws SGIException
	 */
	public List<Amostra> setDisableAmostra(Coleta coleta) throws SGIException;
	
	List<ColetaParametroMonitoramento> getColetaParametroMonitoramentosCampo(
			Coleta model) throws SGIException;
	
	/**
	 * Método para atualizar os valores de parâmetros da coleta e vairaveis quando é marcado para justificar
	 * @param coleta
	 * @return List<ColetaParametroMonitoramento>
	 * @throws SGIException
	 */
	public List<ColetaParametroMonitoramento> atualizarValoresParametroColeta(Coleta coleta) throws SGIException;
	
	/**
	 * Método para recuperar a entidade DemandaPontoMonitoramento por Demanda da Coleta e Ponto da Coleta
	 * @param coleta
	 * @return DemandaPontoMonitoramento
	 * @throws SGIException
	 */
	public List<DemandaPontoMonitoramento> findDemandaPontoMonitoramentoByColeta(Coleta coleta) throws SGIException;

	Coleta saveColetaPlano(Coleta model) throws SGIException;
	
	public Coleta save(Coleta model, List<ColetaParametroMonitoramento> listParametroMonitoramento) throws SGIException;

	Coleta aprovarColetaParametroMonitoramento(Coleta coleta)
			throws SGIException;

	Coleta aprovarColeta(Coleta coleta) throws SGIException;
	
	public List<Coleta> findAllBySituacao(SituacaoPlanoMonitoramento situacao, Integer startingAt, Integer maxPerPage, String order, String... sort) throws SGIException;
	
	public Long getRowCountFindAllBySituacao(SituacaoPlanoMonitoramento situacao) throws SGIException;
	
	public void refreshModel(Coleta coleta);
	
	public ColetaParametroMonitoramento atualizarColetaParametroMonitoramento(ColetaParametroMonitoramento coletaParametroMonitoramento) throws SGIException;

	public ColetaParametroMonitoramento calcularResultadoColetaParametroMonitoramento(
			ColetaParametroMonitoramento coletaParametroMonitoramento);

	/**
	 * Método para recuperar as variáveis de analise de laboratório
	 * @param coletaParametroMonitoramento
	 * @return List<VariavelAnalise>
	 * @throws SGIException
	 */
	public List<VariavelAnalise> getVariaveisAnalise(ColetaParametroMonitoramento coletaParametroMonitoramento) throws SGIException;
	
	/**
	 * Método para recuperar Analise por Coleta Parametro de Monitoramento e Situacao Analise 
	 * @param coletaParametroMonitoramento
	 * @param SituacaoAnalise
	 * @return Analise
	 * @throws SGIException
	 */
	public Analise getAnaliseByColetaParametroMonitoramentoSituacao(ColetaParametroMonitoramento coletaParametroMonitoramento, SituacaoAnalise situacaoAnalise) throws SGIException;
	
	public void deleteAmostraAndColetaParametroMonitoramento(Coleta coleta, DeterminacaoParametroMonitoramento determinacaoParametroMonitoramento);

	List<ColetaParametroMonitoramento> getColetaParametroMonitoramentosBySituacao(Coleta model, SituacaoParametroMonitoramento situacaoParametroMonitoramento) throws SGIException;

	public Coleta invalidarParametroMonitoramentoSeHouverContestacaoPendente(Coleta model);

}