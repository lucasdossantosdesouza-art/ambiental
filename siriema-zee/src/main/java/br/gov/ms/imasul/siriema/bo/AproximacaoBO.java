
package br.gov.ms.imasul.siriema.bo;

import java.util.List;

import javax.ejb.EJB;
import javax.ejb.Local;
import javax.ejb.Stateless;
import javax.enterprise.inject.Default;

import br.gov.ms.imasul.siriema.entity.Aproximacao;
import br.gov.ms.imasul.siriema.entity.AproximacaoMaterial;
import br.gov.ms.imasul.siriema.entity.AproximacaoProduto;
import br.gov.ms.imasul.siriema.entity.ArcoExpansao;
import br.gov.ms.imasul.siriema.entity.EixoDesenvolvimento;
import br.gov.ms.imasul.siriema.entity.InformacaoComplementar;
import br.gov.ms.imasul.siriema.entity.PoloLigacao;
import br.gov.ms.imasul.siriema.entity.PotencialCorredorBiodiversidade;
import br.gov.ms.imasul.siriema.entity.ZonaEcologicaEconomica;
import br.gov.ms.sgi.crud.annotation.Audited;
import br.gov.ms.sgi.crud.bo.BaseBO;
import br.gov.ms.sgi.crud.exception.SGIErrorException;
import br.gov.ms.sgi.crud.exception.SGIException;

/**
 *
 */
@Default
@Local(IAproximacaoBO.class)
@Stateless(name = "AproximacaoBO")
public class AproximacaoBO extends BaseBO<Aproximacao> implements IAproximacaoBO {
	
	@EJB ISequenciaBO sequenciaBO;
	
	/**
	 * 
	 */
	@Override
	public List<AproximacaoMaterial> getAproximacaoMateriais(Aproximacao model) throws SGIException {
		try {
			return dao.<AproximacaoMaterial> runNamedQuery("AproximacaoMaterial.findAllByAproximacao")
						.setParam("aproximacao", model).getResultList();
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}
	
	/**
	 * 
	 */
	private void deleteAproximacaoMateriais(Aproximacao model) throws SGIException {
		try {
			dao.deleteCollection(model, AproximacaoMaterial.class);
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
		model.getAproximacaoMateriais().clear();
	}

	/**
	 * 
	 */
	private void insertAproximacaoMateriais(Aproximacao model, List<AproximacaoMaterial> list) throws SGIException {
		deleteAproximacaoMateriais(model);

		for (AproximacaoMaterial item : list) {
			item.setAproximacao(model);
	        if (!model.getAproximacaoMateriais().contains(item)) {
	        	model.getAproximacaoMateriais().add(item);
	        }
		}
		if (model.getAproximacaoMateriais().isEmpty()) {
			throw new SGIErrorException("É necessário a inclusão de no mínimo um Material/Embasamento.");
		}
	}
	/**
	 * 
	 */
	@Override
	public List<AproximacaoProduto> getAproximacaoProdutos(Aproximacao model) throws SGIException {
		try {
			return dao.<AproximacaoProduto> runNamedQuery("AproximacaoProduto.findAllByAproximacao")
						.setParam("aproximacao", model).getResultList();
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}
	
	/**
	 * 
	 */
	private void deleteAproximacaoProdutos(Aproximacao model) throws SGIException {
		try {
			dao.deleteCollection(model, AproximacaoProduto.class);
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
		model.getAproximacaoProdutos().clear();
	}

	/**
	 * 
	 */
	private void insertAproximacaoProdutos(Aproximacao model, List<AproximacaoProduto> list) throws SGIException {
		deleteAproximacaoProdutos(model);

		for (AproximacaoProduto item : list) {
			item.setAproximacao(model);
	        if (!model.getAproximacaoProdutos().contains(item)) {
	        	model.getAproximacaoProdutos().add(item);
	        }
		}
		if (model.getAproximacaoProdutos().isEmpty()) {
			throw new SGIErrorException("É necessário a inclusão de no mínimo um Produto.");
		}
	}

	/**
	 * 
	 */

	@Override
	@Audited
	public Aproximacao save(Aproximacao model, 
		List<AproximacaoMaterial> aproximacaoMateriais,
		List<AproximacaoProduto> aproximacaoProdutos) throws SGIException {
		try {
			
			// gerar numeracao			
			gerarNumero(model);
			
			model = super.save(model);
			
			insertAproximacaoMateriais(model, aproximacaoMateriais);
    	
			insertAproximacaoProdutos(model, aproximacaoProdutos);
    	
			return model;
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}

	private void gerarNumero(Aproximacao model) {
		if (model.getId() == null && model.getNumero() == null) {
			String numero = sequenciaBO.getNextValue("Aproximacao.numero", ' ', 1);
			model.setNumero(Integer.parseInt(numero));
		}				
	}
	
	@Audited
	@Override
	public void delete(Aproximacao model) throws SGIException {
		
		// verificar se ha dependencia na zona
		List<ZonaEcologicaEconomica> zonas = dao.<ZonaEcologicaEconomica> runNamedQuery("ZonaEcologicaEconomica.findAllByAproximacao")
																.setParam("aproximacao", model).getResultList();
		if (zonas != null && zonas.size() > 0) {
			throw new SGIErrorException("Esta Aproximação está associada a uma Zona Ecológica Econômica e não pode ser excluída.");
		}
		
		// verificar se ha dependencia no potencial		
		List<PotencialCorredorBiodiversidade> potenciais = dao.<PotencialCorredorBiodiversidade> runNamedQuery("PotencialCorredorBiodiversidade.findAllByAproximacao")
																.setParam("aproximacao", model).getResultList();
		if (potenciais != null && potenciais.size() > 0) {
			throw new SGIErrorException("Esta Aproximação está associada a um Potencial Corredor de Biodiversidade e não pode ser excluída.");
		}

		// verificar se ha dependencia no arco		
		List<ArcoExpansao> arcos = dao.<ArcoExpansao> runNamedQuery("ArcoExpansao.findAllByAproximacao")
																.setParam("aproximacao", model).getResultList();
		if (arcos != null && arcos.size() > 0) {
			throw new SGIErrorException("Esta Aproximação está associada a um Arco de Expansão e não pode ser excluída.");
		}
		
		// verificar se ha dependencia no eixo		
		List<EixoDesenvolvimento> eixos = dao.<EixoDesenvolvimento> runNamedQuery("EixoDesenvolvimento.findAllByAproximacao")
																.setParam("aproximacao", model).getResultList();
		if (eixos != null && eixos.size() > 0) {
			throw new SGIErrorException("Esta Aproximação está associada a um Eixo de Desenvolvimento e não pode ser excluída.");
		}		

		// verificar se ha dependencia no polo		
		List<PoloLigacao> polos = dao.<PoloLigacao> runNamedQuery("PoloLigacao.findAllByAproximacao")
																.setParam("aproximacao", model).getResultList();
		if (polos != null && polos.size() > 0) {
			throw new SGIErrorException("Esta Aproximação está associada a um Pólo de Ligação e não pode ser excluída.");
		}	
	
		// verificar se ha dependencia na informacao complementar		
		List<InformacaoComplementar> informacoes = dao.<InformacaoComplementar> runNamedQuery("InformacaoComplementar.findAllByAproximacao")
																.setParam("aproximacao", model).getResultList();
		if (informacoes != null && informacoes.size() > 0) {
			throw new SGIErrorException("Esta Aproximação está associada a uma Informação Complementar e não pode ser excluída.");
		}	

		super.delete(model);
	}
	
}
			