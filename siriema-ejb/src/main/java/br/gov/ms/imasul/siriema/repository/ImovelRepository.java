package br.gov.ms.imasul.siriema.repository;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.EntityManager;

import br.gov.ms.imasul.siriema.entity.Bioma;
import br.gov.ms.imasul.siriema.entity.Imovel;
import br.gov.ms.imasul.siriema.entity.ImovelBioma;
import br.gov.ms.sgi.crud.exception.SGIErrorException;
import br.gov.ms.sgi.crud.exception.SGIException;
import br.gov.ms.sgi.crud.repository.BaseRepository;

public class ImovelRepository extends BaseRepository{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

		
	public ImovelRepository(EntityManager em) {
		super(em);
	}
	
	public List<Bioma> findAllBiomaByImovel(Imovel imovel) throws SGIException{
		try {
			List<ImovelBioma> imovelBiomas =  this.<ImovelBioma>runNamedQuery("ImovelBioma.findAllByImovel")
					.setParam("imovel", imovel)
					.getResultList();
			
			List<Bioma> biomas = new ArrayList<Bioma>();
			for(ImovelBioma ib : imovelBiomas){
				biomas.add(ib.getBioma());
			}
			
			return biomas;
		} catch (Exception e) {
			logger.error(e);
			throw new SGIErrorException(e.getMessage());
		}
	}
}
