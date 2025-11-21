package br.gov.ms.imasul.siriema.bo;

import java.util.List;

import javax.ejb.Local;

import br.gov.ms.imasul.siriema.entity.Fiscalizacao;
import br.gov.ms.imasul.siriema.entity.LaudoConstatacao;
import br.gov.ms.imasul.siriema.entity.PessoaFisica;
import br.gov.ms.sgi.crud.bo.IBaseBO;
import br.gov.ms.sgi.crud.exception.SGIException;

/**
 *
 */
@Local
public interface IFiscalizacaoBO extends IBaseBO<Fiscalizacao> {
	
	public List<LaudoConstatacao> getLaudoConstatacoes(Fiscalizacao model) throws SGIException;
		
	public Fiscalizacao save(Fiscalizacao model,
		List<LaudoConstatacao> laudoConstatacoes) throws SGIException;

	public void deleteFiscalizacaoTecnico(Fiscalizacao fiscalizacao, PessoaFisica tecnico);
	
	public void deleteAllFiscalizacaoTecnico(Fiscalizacao fiscalizacao);
}