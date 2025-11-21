
package br.gov.ms.imasul.siriema.bo;

import java.util.EnumSet;
import java.util.List;

import javax.ejb.Local;

import br.gov.ms.imasul.siriema.domain.SituacaoAnalise;
import br.gov.ms.imasul.siriema.entity.Amostra;
import br.gov.ms.imasul.siriema.entity.Analise;
import br.gov.ms.imasul.siriema.entity.ColetaParametroMonitoramento;
import br.gov.ms.imasul.siriema.entity.ParametroMonitoramento;
import br.gov.ms.imasul.siriema.entity.PessoaFisica;
import br.gov.ms.imasul.siriema.entity.PlanoMonitoramento;
import br.gov.ms.imasul.siriema.entity.VariavelAnalise;
import br.gov.ms.sgi.crud.bo.IBaseBO;
import br.gov.ms.sgi.crud.exception.SGIException;

/**
 *
 */
@Local
public interface IAnaliseBO extends IBaseBO<Analise> {
	
	List<VariavelAnalise> getVariavelAnalises(Analise model) throws SGIException;
	
	void insertVariavelAnalises(Analise model, List<VariavelAnalise> list) throws SGIException;

	void deleteVariavelAnalises(Analise model) throws SGIException;
		
	Analise save(Analise analise) throws SGIException;
	
	public List<Analise> findAllByAmostra(Amostra amostra) throws SGIException;
	
	List<Analise> getAnalisesByColetaParametroMonitoramento(
			ColetaParametroMonitoramento coletaParametroMonitoramento)
			throws SGIException;

	Analise justificar(Analise model, PessoaFisica tecnicoLogado) throws SGIException;

	Analise repetir(Analise model) throws SGIException;

	Analise realizar(Analise analise, PessoaFisica tecnicoLogado) throws SGIException;

	Analise desprezar(Analise model) throws SGIException;

	List<Analise> findAll();
	
	public List<Analise> findAll(Integer startingAt, Integer maxPerPage, String order, String... sort) throws SGIException;
	
	/**
	 * Método para recuperar a lista de analises por amostra e situacao 
	 * @param amostra
	 * @param situacaoAnalise 
	 * @return List<Analise>
	 * @throws SGIException
	 */
	public List<Analise> findAllByAmostraParametroSituacao(Amostra amostra, ParametroMonitoramento parametroMonitoramento, SituacaoAnalise situacaoAnalise) throws SGIException;
	
	/**
	 * Método utilizado para recuperar Analise por coleta Parametro de monitoramento e situacao
	 * @param coletaParametroMonitoramento
	 * @param situacaoAnalise
	 * @return Analise
	 * @throws SGIException
	 */
	public Analise findByColetaParametroMonitoramentoSituacao(ColetaParametroMonitoramento coletaParametroMonitoramento, SituacaoAnalise situacaoAnalise) throws SGIException;

	public List<Analise> findAllBySituacao(EnumSet<SituacaoAnalise> situacoes);

	public List<Analise> findAllNaoCanceladas();

	public List<Analise> findAllBySituacao(EnumSet<SituacaoAnalise> situacoes,
			int startingAt, int maxPerPage, String sortField,
			String sortOrder);

	public List<Analise> findAllNaoCanceladas(int startingAt, int maxPerPage,
			String sortField, String sortOrder);
	
	public List<Analise> findAllByParametroMonitoramentoAndPlanoMonitoramento(
			ParametroMonitoramento parametroMonitoramento,
			PlanoMonitoramento planoMonitoramento);


	public void saveVariaveisAnalise(Analise model,List<VariavelAnalise> variaveisAnalise)
			throws SGIException;

	public Analise saveEdit(Analise model) throws SGIException;

	public Long findAllBySituacaoCount(EnumSet<SituacaoAnalise> situacoes);


	public Long findAllNaoCanceladasCount();

	public List<Analise> findByColetaParametroMonitoramento(ColetaParametroMonitoramento coletaParametroMonitoramento);

}