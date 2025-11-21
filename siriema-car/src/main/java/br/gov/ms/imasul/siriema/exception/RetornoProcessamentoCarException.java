package br.gov.ms.imasul.siriema.exception;

import javax.jms.JMSException;
import javax.jms.ObjectMessage;

public class RetornoProcessamentoCarException extends Exception{

	/**
	 *
	 */
	private static final long serialVersionUID = 1L;

	private Integer idCar;

	private ObjectMessage message;

	public RetornoProcessamentoCarException( Integer idCar, ObjectMessage message) {
		super(printErrorProcessamentoCar(message));
		this.idCar = idCar;
		this.message = message;
	}

	public RetornoProcessamentoCarException(String message) {
		super(message);
	}

	public Integer getIdCar() {
		return idCar;
	}

	public static String printErrorProcessamentoCar(ObjectMessage message){
		try {
			Integer idCar = (Integer) message.getObject();

			if (idCar != null){
				return "ERRO AO PROCESSAR RETORNO DO CAR ID - " + idCar
						+ "\n" + "MESSAGE : " + message.toString();
			}
			return "ERRO AO PROCESSAR RETORNO DO CAR, MESSAGE - " + message.getObject().toString();

		} catch (JMSException e) {
			return "ERRO AO PROCESSAR RETORNO DO CAR ID - " + e;
		}
	}
}
