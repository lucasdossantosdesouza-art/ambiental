package br.gov.ms.imasul.siriema.bo;

import br.gov.ms.imasul.siriema.entity.UcsSemShape;
import br.gov.ms.sgi.crud.bo.BaseBO;
import br.gov.ms.sgi.crud.exception.SGIException;
import br.gov.ms.sgi.crud.exception.SGIException.Level;

import javax.ejb.Local;
import javax.ejb.Stateless;
import java.util.List;


@Local(IUcsSemShapeBO.class)
@Stateless(name = "UcsSemShapeBO")
public class UcsSemShapeBO extends BaseBO<UcsSemShape> implements IUcsSemShapeBO{

	@Override
	public List<UcsSemShape> findAllInMunicipio(String codigoIBGE) throws SGIException {
		try {
			return dao.<UcsSemShape>runNamedQuery("UcsSemShape.findAllInMunicipio")
					.setParam("codigoIBGE", codigoIBGE)
					.getResultList();
		} catch (Exception e) {
			throw new SGIException("Erro ao recuperar dados associados : " + e.getMessage(), Level.ERROR);
		}
	}
}