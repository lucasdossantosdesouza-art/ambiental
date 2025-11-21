package br.gov.ms.imasul.siriema.bo;

import java.util.List;

import javax.ejb.Local;
import javax.ejb.Stateless;
import javax.inject.Inject;

import br.gov.ms.imasul.siriema.annotation.PessoaLoggedIn;
import br.gov.ms.imasul.siriema.domain.TipoPontoInterferencia;
import br.gov.ms.imasul.siriema.entity.DeclaracaoUso;
import br.gov.ms.imasul.siriema.entity.IPessoa;
import br.gov.ms.imasul.siriema.entity.Industria;
import br.gov.ms.imasul.siriema.entity.IndustriaProdutoUnidade;
import br.gov.ms.sgi.crud.annotation.Audited;
import br.gov.ms.sgi.crud.bo.BaseBO;
import br.gov.ms.sgi.crud.exception.SGIErrorException;
import br.gov.ms.sgi.crud.exception.SGIException;

/**
 *
 */
@Local(IIndustriaBO.class)
@Stateless(name = "IndustriaBO")
public class IndustriaBO extends BaseBO<Industria> implements IIndustriaBO {

	
	@Inject @PessoaLoggedIn IPessoa pessoaLoggedIn;

	/*
	 *
	 */
	@Override
	public List<IndustriaProdutoUnidade> getIndustriaProdutoUnidades(Industria model) throws SGIException {
		try {
			return dao.<IndustriaProdutoUnidade> runNamedQuery("IndustriaProdutoUnidade.findAllByIndustria")
						.setParam("industria", model).getResultList();
		} catch (Exception e) {
			throw new SGIException("Erro ao recuperar dados associados : " + e.getMessage(), SGIException.Level.ERROR);
		}
	}

	/*
	 *
	 */
	@Override
	public void deleteIndustriaProdutoUnidades(Industria model) throws SGIException {
		try {
			dao.deleteCollection(model, IndustriaProdutoUnidade.class);
		} catch (Exception e) {
			throw new SGIException("Erro ao excluir dados associados : " + e.getMessage(), SGIException.Level.ERROR);
		}
	}

	/*
	 *
	 */
	private void insertIndustriaProdutoUnidades(Industria model, List<IndustriaProdutoUnidade> list) throws SGIException {
		for ( IndustriaProdutoUnidade item : list) {
			item.setIndustria(model);
			item.setId(null); // Utilizado para reinserção de objetos removidos pelo delete mas mantidos na lista
	        dao.insert(item);
	        
		}
		if (list.isEmpty()) {
			throw new SGIErrorException("É necessário no mínimo um item para esta associação.");
		}
	}

	/*
	 *
	 */
	@Override
	@Audited
	public Industria save(Industria model, List<IndustriaProdutoUnidade> list, DeclaracaoUso declaracao) throws SGIException {
		if(model.getRamoAtividade() == null) {
			throw new SGIErrorException("Ramo de Atividade - Preenchimento obrigatório");
		}

		try {
			model.getIndustriaProdutoUnidades().clear();
			model = super.save(model);

			if (!declaracao.getTipoPontoInterferencia().equals(TipoPontoInterferencia.LANCAMENTOTRANSPORTEEDISPOSICAOFINALDEEFLUENTES)) {
				insertIndustriaProdutoUnidades(model, list);
			}
			return model;
		} catch (Exception e) {
			throw new SGIException("Erro ao inserir dados : " + e.getMessage(), SGIException.Level.ERROR);
		}
	}
}