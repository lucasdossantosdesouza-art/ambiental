package br.gov.ms.imasul.siriema.bo;

import java.util.List;
import java.util.Map;

import javax.ejb.Local;

import br.gov.ms.imasul.siriema.entity.*;
import br.gov.ms.sgi.crud.bo.IBaseBO;
import br.gov.ms.sgi.crud.exception.SGIException;

/**
 *
 */
@Local
public interface INotificacaoFiscalBO extends IBaseBO<NotificacaoFiscal> {
	
	public NotificacaoFiscal save(NotificacaoFiscal model) throws SGIException;
	
	public NotificacaoFiscal save(NotificacaoFiscal model, List<Nota> listaNota) throws SGIException;
	
	public List<NotificacaoFiscal> findFiltered(Map<String, Object> filters);
	
	public void deleteNotificacaoTecnico(NotificacaoFiscal model, NotificacaoTecnico notificacaoTecnico) throws SGIException;
	
	public void deleteNotificacaoDigitalizadaArquivo(NotificacaoFiscal model, NotificacaoDigitalizada arquivo) throws SGIException;
	
	public List<NotificacaoTecnico> findNotificacaoTecnicosByNotificacaoFiscal(NotificacaoFiscal notificacaoFiscal) throws SGIException;
	
	public List<Nota> getNotas(NotificacaoFiscal model) throws SGIException;

    List<NotificacaoFiscal> findByPessoaFiscalizada(Pessoa pessoaFiscalizada) throws SGIException;
}