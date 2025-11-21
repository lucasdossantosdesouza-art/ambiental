package br.gov.ms.imasul.siriema.bo;

import java.util.List;

import javax.ejb.Local;
import javax.ejb.Stateless;
import javax.enterprise.inject.Default;

import br.gov.ms.imasul.siriema.entity.Fiscalizacao;
import br.gov.ms.imasul.siriema.entity.FiscalizacaoTecnico;
import br.gov.ms.imasul.siriema.entity.LaudoConstatacao;
import br.gov.ms.imasul.siriema.entity.PessoaFisica;
import br.gov.ms.sgi.crud.annotation.Audited;
import br.gov.ms.sgi.crud.bo.BaseBO;
import br.gov.ms.sgi.crud.exception.SGIErrorException;
import br.gov.ms.sgi.crud.exception.SGIException;

/**
 *
 */
@Default
@Stateless(name = "FiscalizacaoBO")
@Local(IFiscalizacaoBO.class)
public class FiscalizacaoBO extends BaseBO<Fiscalizacao> implements IFiscalizacaoBO {
	
	/**
	 * 
	 */
	@Override
	public List<LaudoConstatacao> getLaudoConstatacoes(Fiscalizacao model) throws SGIException {
		try {
			return dao.<LaudoConstatacao> runNamedQuery("LaudoConstatacao.findAllByFiscalizacao")
						.setParam("fiscalizacao", model).getResultList();
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}
	
	/**
	 * 
	 */
	private void deleteLaudoConstatacoes(Fiscalizacao model) throws SGIException {
		try {
			dao.deleteCollection(model, LaudoConstatacao.class);
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
		model.getLaudoConstatacoes().clear();
	}

	/**
	 * 
	 */
	private void insertLaudoConstatacoes(Fiscalizacao model, List<LaudoConstatacao> list) throws SGIException {
		deleteLaudoConstatacoes(model);

		for (LaudoConstatacao item : list) {
			item.setFiscalizacao(model);
	        if (!model.getLaudoConstatacoes().contains(item)) {
	        	model.getLaudoConstatacoes().add(item);
	        }
		}
		if (model.getLaudoConstatacoes().isEmpty()) {
			throw new SGIErrorException("É necessário no mínimo um item para esta associação.");
		}
	}

	/**
	 * 
	 */
	@Audited
	@Override
	public Fiscalizacao save(Fiscalizacao model, 
		List<LaudoConstatacao> laudoConstatacoes) throws SGIException {
		try {
			model = super.save(model);
			
			insertLaudoConstatacoes(model, laudoConstatacoes);
    	
			return model;
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}
	
	@Override
	public void deleteFiscalizacaoTecnico(Fiscalizacao fiscalizacao, PessoaFisica tecnico) {
		if (fiscalizacao != null && tecnico != null ) {
			try {
				//TODO dao.delete(fiscalizacaoTecnico);
			} catch (Exception e) {
				throw new SGIErrorException("Não foi possível excluir fiscalização técnico.");
			}
		}
	}
	
	@Override
	public void deleteAllFiscalizacaoTecnico(Fiscalizacao fiscalizacao) {
		if (fiscalizacao != null) {
			try {
				dao.deleteCollection(fiscalizacao, FiscalizacaoTecnico.class);
			} catch (Exception e) {
				throw new SGIErrorException("Não foi possível excluir todos os técnico vinculados a fiscalização.");
			}
		}
		
	}
}