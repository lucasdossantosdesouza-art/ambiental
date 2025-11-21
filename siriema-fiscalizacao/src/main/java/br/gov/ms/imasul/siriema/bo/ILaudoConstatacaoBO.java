package br.gov.ms.imasul.siriema.bo;

import java.util.List;
import java.util.Map;

import javax.ejb.Local;

import br.gov.ms.imasul.siriema.entity.AutoInfracao;
import br.gov.ms.imasul.siriema.entity.ItemLaudoConstatacao;
import br.gov.ms.imasul.siriema.entity.LaudoConstatacao;
import br.gov.ms.imasul.siriema.entity.LaudoDigitalizado;
import br.gov.ms.imasul.siriema.entity.LaudoTecnico;
import br.gov.ms.imasul.siriema.entity.NotificacaoFiscal;
import br.gov.ms.imasul.siriema.entity.Pessoa;
import br.gov.ms.sgi.crud.bo.IBaseBO;
import br.gov.ms.sgi.crud.exception.SGIException;

/**
 *
 */
@Local
public interface ILaudoConstatacaoBO extends IBaseBO<LaudoConstatacao> {
	
	public List<LaudoConstatacao> findFiltered(Map<String, Object> filters);
	
	public List<LaudoConstatacao> getOrderedList() throws SGIException;
	
	public List<NotificacaoFiscal> getNotificacaoFiscais(LaudoConstatacao model) throws SGIException;
		
	public List<AutoInfracao> getAutoInfracoes(LaudoConstatacao model) throws SGIException;
		
	public LaudoConstatacao save(LaudoConstatacao model) throws SGIException;
	
	public LaudoConstatacao save(LaudoConstatacao model, List<ItemLaudoConstatacao> listaItemLaudoConstatacao) throws SGIException;
	
	public LaudoConstatacao save(LaudoConstatacao model,
		List<NotificacaoFiscal> notificacaoFiscais,
		List<AutoInfracao> autoInfracoes) throws SGIException;

	List<LaudoConstatacao> autoCompleteByNumero(String numero)
			throws SGIException, Exception;
	
	public void deleteLaudoDigitalizadoArquivo(LaudoConstatacao model, LaudoDigitalizado arquivo) throws SGIException;
	
	public void deleteLaudoTecnico(LaudoConstatacao model, LaudoTecnico laudoTecnico) throws SGIException;
	
	public List<LaudoConstatacao> findAllByPessoaFiscalizada(Pessoa pessoa) throws SGIException;
	
	public List<LaudoConstatacao> findAllByPessoaFiscalizadaSituacao(Pessoa pessoa) throws SGIException;
	
	public List<LaudoConstatacao> findAllByPessoaFiscalizada(Pessoa pessoa, LaudoConstatacao laudoConstatacao) throws SGIException;
	
	public List<LaudoTecnico> findLaudoTecnicosByLaudoConstatacao(LaudoConstatacao laudoConstatacao) throws SGIException;
	
	public List<LaudoConstatacao> findAllOrdered(Integer startingAt, Integer maxPerPage, String order, String... sort) throws SGIException;
	
	public List<ItemLaudoConstatacao> getConstatacao(LaudoConstatacao model) throws SGIException;
}