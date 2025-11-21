package br.gov.ms.imasul.siriema.bo;

import java.util.List;
import java.util.Map;

import javax.ejb.Local;

import br.gov.ms.imasul.siriema.domain.DeterminacaoParametroMonitoramento;
import br.gov.ms.imasul.siriema.entity.ParametroMonitoramento;
import br.gov.ms.imasul.siriema.entity.ParametroMonitoramentoRecipiente;
import br.gov.ms.imasul.siriema.entity.ParametroMonitoramentoTipoPreservacao;
import br.gov.ms.imasul.siriema.entity.RecipienteAmostra;
import br.gov.ms.imasul.siriema.entity.TipoPreservacaoAmostra;
import br.gov.ms.imasul.siriema.entity.ValorReferenciaParametroMonitoramento;
import br.gov.ms.imasul.siriema.entity.VariavelAnaliseParametroMonitoramento;
import br.gov.ms.sgi.crud.bo.IBaseBO;
import br.gov.ms.sgi.crud.exception.SGIException;

/**
 *
 */
@Local
public interface IParametroMonitoramentoBO extends IBaseBO<ParametroMonitoramento> {

	List<ParametroMonitoramento> findByNomeDeterminacao(String nome, DeterminacaoParametroMonitoramento determinacao) throws SGIException;

	List<ParametroMonitoramento> findFiltered(Class<ParametroMonitoramento> clazz, Map<String, Object> filters) throws SGIException;

	List<VariavelAnaliseParametroMonitoramento> getVariavelAnaliseParametroMonitoramentos(ParametroMonitoramento model) throws SGIException;

	List<ValorReferenciaParametroMonitoramento> getValorReferenciaParametroMonitoramentos(ParametroMonitoramento model) throws SGIException;

	List<ParametroMonitoramentoTipoPreservacao> getParametroMonitoramentoTipoPreservacoes(ParametroMonitoramento model) throws SGIException;

	List<ParametroMonitoramentoRecipiente> getParametroMonitoramentoRecipientes(ParametroMonitoramento model) throws SGIException;

	ParametroMonitoramento save(ParametroMonitoramento model,
				List<VariavelAnaliseParametroMonitoramento> variavelAnaliseParametroMonitoramentos,
				List<ValorReferenciaParametroMonitoramento> valorReferenciaParametroMonitoramentos,
				List<TipoPreservacaoAmostra> tipoPreservacaoAmostras,
				List<RecipienteAmostra> recipienteAmostras) throws SGIException;

	List<ParametroMonitoramento> findAllFilter(Map<String, Object> filters) throws SGIException;

	List<ParametroMonitoramento> findAll() throws SGIException;

	void validateAddVariavelAnaliseParametroMonitoramentos(VariavelAnaliseParametroMonitoramento variavel, List<VariavelAnaliseParametroMonitoramento> list) throws SGIException;

	void validateAddValorReferenciaParametroMonitoramentos(ValorReferenciaParametroMonitoramento valor, List<ValorReferenciaParametroMonitoramento> list) throws SGIException;

	List<ParametroMonitoramento> autoCompleteByNome(String nome);
	
	public List<VariavelAnaliseParametroMonitoramento> getVariavelAnaliseParametroMonitoramentosOrderByOrdem(ParametroMonitoramento model) throws SGIException;

	public List<RecipienteAmostra> getRecipienteAmostras(ParametroMonitoramento model)
			throws SGIException;

	public List<TipoPreservacaoAmostra> getTipoPreservacaoAmostras(
			ParametroMonitoramento model) throws SGIException;
}