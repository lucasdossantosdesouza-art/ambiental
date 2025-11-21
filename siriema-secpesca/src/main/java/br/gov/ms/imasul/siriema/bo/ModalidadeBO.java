/**
 * 
 */
package br.gov.ms.imasul.siriema.bo;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.ejb.Local;
import javax.ejb.Stateless;

import br.gov.ms.imasul.siriema.entity.AutorizacaoAmbientalPesca;
import br.gov.ms.imasul.siriema.entity.Modalidade;
import br.gov.ms.imasul.siriema.entity.ModalidadePeriodo;
import br.gov.ms.imasul.siriema.entity.Pessoa;
import br.gov.ms.imasul.siriema.util.ObjectUtil;
import br.gov.ms.sgi.crud.annotation.Audited;
import br.gov.ms.sgi.crud.bo.BaseBO;
import br.gov.ms.sgi.crud.exception.SGIErrorException;
import br.gov.ms.sgi.crud.exception.SGIException;
import br.gov.ms.sgi.crud.exception.SGIException.Level;

/**
 * @author Helton M. Leite
 * @since 31/08/2012
 * 
 */

@Local(IModalidadeBO.class)
@Stateless(name = "ModalidadeBO")
public class ModalidadeBO extends BaseBO<Modalidade> implements IModalidadeBO {
	
	@Override
	public List<ModalidadePeriodo> getModalidadePeriodos(Modalidade model) throws SGIException {
		try {
			return dao.<ModalidadePeriodo> runNamedQuery("ModalidadePeriodo.findAllByModalidade")
						.setParam("modalidade", model).getResultList();
		} catch (Exception e) {
			e.printStackTrace();
			throw new SGIException("Erro ao recuperar dados associados : " + e.getMessage(), SGIException.Level.ERROR);
		}
	}

	@Override
	@Audited
	public Modalidade save(Modalidade model, List<ModalidadePeriodo> list, Pessoa pessoa) throws SGIException {
		try {
			insertModalidadePeriodos(model, list);
			model.setResponsavelAtivoInativo(pessoa);
			model.setDataAtivoInativo(new Date());
			model = super.save(model);
			return model;
		} catch (Exception e) {
			e.printStackTrace();
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		} 
	}

	private void insertModalidadePeriodos(Modalidade model, List<ModalidadePeriodo> list) throws SGIException {
		for (ModalidadePeriodo item : list) {
	        if (!model.getModalidadePeriodos().contains(item)) {
	        	item.setModalidade(model);
	        	item.setId(null);
	        	model.getModalidadePeriodos().add(item);
	        }
		}
		if (model.getModalidadePeriodos().isEmpty()) {
			throw new SGIErrorException("É necessário no mínimo um item para esta associação.");
		}
	}

	/* (non-Javadoc)
	 * @see br.gov.ms.imasul.siriema.bo.IModalidadeBO#deleteModalidadePeriodo(br.gov.ms.imasul.siriema.entity.ModalidadePeriodo)
	 */
	@Override
	public void deleteModalidadePeriodo(ModalidadePeriodo modalidadePeriodo) throws SGIException {
		try {
			validateDeleteModalidadePeriodo(modalidadePeriodo);
			dao.delete(modalidadePeriodo);
		} catch (SGIException e) {
			throw new SGIErrorException(e.getMessage());
		}
	}

	/**
	 * Método para validar a inclusão de um mesmo período para a modalidade atual
	 * @param modalidadePeriodo
	 * @return ModalidadePeriodo
	 */
	@Override
	public ModalidadePeriodo validateModalidadePeriodo(List<ModalidadePeriodo> listModalidadePeriodo, ModalidadePeriodo modalidadePeriodo) throws SGIException {
		if (listModalidadePeriodo != null && listModalidadePeriodo.size() > 0) {
			for (ModalidadePeriodo modalidadePeriodoTemp : listModalidadePeriodo) {
				if (modalidadePeriodo.getPeriodoModalidadePesca().equals(modalidadePeriodoTemp.getPeriodoModalidadePesca())) {
					return modalidadePeriodoTemp;
				}
			}
		} 
		return null;
	}

	@Override
	public void validateDeleteModalidadePeriodo(ModalidadePeriodo modalidadePeriodo) throws SGIException {
		List<AutorizacaoAmbientalPesca> listaAutorizacaoAmbientalPesca = new ArrayList<AutorizacaoAmbientalPesca>();
		if (modalidadePeriodo != null) {
			listaAutorizacaoAmbientalPesca = dao.<AutorizacaoAmbientalPesca> runNamedQuery("AutorizacaoAmbientalPesca.findAllByModalidadePeriodo").setParam("modalidadePeriodo", modalidadePeriodo).getResultList();
			if (!listaAutorizacaoAmbientalPesca.isEmpty()) {
				throw new SGIException("Não é possivel remover este período possui associação.", Level.ERROR);
			}
		} else {
			throw new SGIException("Modalidade período obrigatório.", Level.ERROR);
		}
	}

	@Override
	@Audited
	public void updateModalidade(Modalidade model) throws SGIException {
		try {
			if (ObjectUtil.allNotNull(model)) {
				dao.update(model);
			}
		} catch (SGIException e) {
			throw new SGIErrorException(e.getMessage());
		}
	}
}
