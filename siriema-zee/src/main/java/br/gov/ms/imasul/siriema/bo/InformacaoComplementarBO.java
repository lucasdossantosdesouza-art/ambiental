package br.gov.ms.imasul.siriema.bo;

import java.util.List;

import javax.ejb.Local;
import javax.ejb.Stateless;

import br.gov.ms.imasul.siriema.entity.Aproximacao;
import br.gov.ms.imasul.siriema.entity.InformacaoComplementar;
import br.gov.ms.sgi.crud.annotation.Audited;
import br.gov.ms.sgi.crud.bo.BaseBO;
import br.gov.ms.sgi.crud.exception.SGIErrorException;
import br.gov.ms.sgi.crud.exception.SGIException;

/**
 *
 */
@Local(IInformacaoComplementarBO.class)
@Stateless(name = "InformacaoComplementarBO")
public class InformacaoComplementarBO extends BaseBO<InformacaoComplementar> implements IInformacaoComplementarBO {

		
	@Override
	public List<InformacaoComplementar> findAllByNomeAndAproximacao(String nome, Aproximacao aproximacao) throws SGIException {
		try {
			return dao.<InformacaoComplementar> runNamedQuery("InformacaoComplementar.findAllByNomeAndAproximacao")
						.setParam("nome", nome)
						.setParam("aproximacao", aproximacao)
						.getResultList();
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}
	
	/**
	 * 
	 */
	@Override
	public List<InformacaoComplementar> getOrderedList() throws SGIException {
		try {
			return dao.<InformacaoComplementar> runNamedQuery("InformacaoComplementar.getOrderedList").getResultList();
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}

	/* (non-Javadoc)
	 * @see br.gov.ms.sgi.crud.bo.BaseBO#save(br.gov.ms.sgi.crud.entity.IBaseEntity)
	 */
	@Override
	@Audited
	public InformacaoComplementar save(InformacaoComplementar model)
			throws SGIException {
		
		validateSave(model);
		
		model = super.save(model);
		
		return model;
	}

	private void validateSave(InformacaoComplementar model) {
		validateShapeFiles(model);		
		List<InformacaoComplementar> informacoesComMesmoNomeEAproximacao = findAllByNomeAndAproximacao(model.getNome(), model.getAproximacao());
		informacoesComMesmoNomeEAproximacao.remove(model);
		if(informacoesComMesmoNomeEAproximacao != null && informacoesComMesmoNomeEAproximacao.size() > 0){
			throw new SGIErrorException("Já existe uma Informação Complementar com o mesmo nome e mesma Aproximação.");
		}
	}
	
	/**
	 * Validando o envio dos ShapeFiles
	 *
	 * @param model
	 * @throws SGIException
	 */
	private void validateShapeFiles(InformacaoComplementar model) throws SGIException{
		/*
		 * Verificando extensão dos Shape Files
		 */
		if(model.getShapeFileDBF() != null && !model.getShapeFileDBF().substring(model.getShapeFileDBF().lastIndexOf('.') + 1, model.getShapeFileDBF().length()).equalsIgnoreCase("DBF")){
			throw new SGIErrorException("A extensão do Arquivo Shape DBF deve ser .dbf");
		}
		if(model.getShapeFileSHX() != null && !model.getShapeFileSHX().substring(model.getShapeFileSHX().lastIndexOf('.') + 1, model.getShapeFileSHX().length()).equalsIgnoreCase("SHX")){
			throw new SGIErrorException("A extensão do Arquivo Shape SHX deve ser .shx");
		}
		if(model.getShapeFileSHP() != null && !model.getShapeFileSHP().substring(model.getShapeFileSHP().lastIndexOf('.') + 1, model.getShapeFileSHP().length()).equalsIgnoreCase("SHP")){
			throw new SGIErrorException("A extensão do Arquivo Shape SHP deve ser .shp");
		}
	}
	
	
	
}