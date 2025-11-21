package br.gov.ms.imasul.siriema.bo;

import br.gov.ms.imasul.siriema.entity.CAR;
import br.gov.ms.sgi.crud.bo.BaseBO;
import br.gov.ms.sgi.crud.exception.SGIException;

import javax.ejb.Local;
import javax.ejb.Stateless;
import javax.enterprise.inject.Default;

@Default
@Stateless(name = "EmpreendimentoCarBO")
@Local(IEmpreendimentoCarBO.class)
public class EmpreendimentoCarBO extends BaseBO<CAR> implements IEmpreendimentoCarBO {

	private static double LINEAR_TOLERANCE_BUFFER = 5.0; // 5 metros
	private static double ANGULAR_TOLERANCE_BUFFER = 0.00005; // 5 metros
	private static double TOLERANCE_BUFFER_CRAE = -0.05; // 5 centímetros

	// Classe responsável por setar os valores dos atributos usados nos
	// parametros do serviço
//	static class ServiceParam extends ParameterValue {
//		public ServiceParam(String paramName, String paramValue) {
//			super();
//			this.setName(paramName);
//			this.setValue(paramValue);
//		}
//	}

	private static final String NEWLINE = System.getProperty("line.separator");

	@Override
	public CAR findByNumero(String numero) throws SGIException {
		try {
			return dao.<CAR> runNamedQuery("CAR.findByNumero")
					.setParam("numero", numero).getSingleResult();
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}

}