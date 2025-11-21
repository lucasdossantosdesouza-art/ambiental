
package br.gov.ms.imasul.siriema.bo;

import java.text.ParseException;
import java.util.Date;
import java.util.List;
import java.util.Map;

import javax.ejb.Local;

import br.gov.ms.imasul.siriema.entity.DAEMS;
import br.gov.ms.imasul.siriema.entity.DeclaracaoMinerio;
import br.gov.ms.imasul.siriema.entity.DeclaracaoTFRM;
import br.gov.ms.imasul.siriema.entity.DeclaracaoTFRMDAEMS;
import br.gov.ms.imasul.siriema.entity.Pessoa;
import br.gov.ms.imasul.siriema.entity.UFERMS;
import br.gov.ms.sgi.crud.bo.IBaseBO;
import br.gov.ms.sgi.crud.exception.SGIException;

/**
 *
 */
@Local
public interface IDeclaracaoTFRMBO extends IBaseBO<DeclaracaoTFRM> {
	
	public List<DeclaracaoMinerio> getDeclaracaoMinerios(DeclaracaoTFRM model) throws SGIException;
		
	public DeclaracaoTFRM save(DeclaracaoTFRM model,
		List<DeclaracaoMinerio> declaracaoMinerios) throws SGIException;

	Double calculaValorTFRM(DeclaracaoTFRM model);

	UFERMS getValorUFERMSMesReferencia(DeclaracaoTFRM model)
			throws SGIException;

	void cancelarDeclaracaoTFRM(DeclaracaoTFRM model);

	List<DeclaracaoTFRM> findAllByContribuinte(Pessoa pessoaLoggedIn) throws SGIException;

	void validaMesAnoReferencia(DeclaracaoTFRM model) throws SGIException;

	Date getDataVencimento(DeclaracaoTFRM declaracaoTFRM) throws ParseException;

	List<DeclaracaoTFRMDAEMS> getDeclaracaoTFRMDAEMs(DeclaracaoTFRM model)
			throws SGIException;

	List<DeclaracaoTFRM> findFiltered(Class<DeclaracaoTFRM> clazz,
			Map<String, Object> filters, Pessoa pessoaLoggedIn)
			throws SGIException;

	List<DeclaracaoTFRM> findAll() throws SGIException;

	List<DeclaracaoTFRM> findAllByPaga() throws SGIException;

	void atualizaTFRMPaga() throws SGIException;

	public DAEMS getDAEMSInstance(DeclaracaoTFRM model) throws SGIException;
	
}
			