package br.gov.ms.imasul.siriema.bo;

import java.util.ArrayList;
import java.util.List;

import javax.ejb.EJB;
import javax.ejb.Local;
import javax.ejb.Stateless;
import javax.inject.Inject;
import javax.xml.soap.SOAPFault;

import br.gov.ms.imasul.siriema.client.MicroServiceGeoAquiferoClient;
import br.gov.ms.imasul.siriema.domain.Aquifero;
import br.gov.ms.imasul.siriema.domain.FonteCaptacaoSubterranea;
import br.gov.ms.imasul.siriema.entity.CaptacaoSubterranea;
import br.gov.ms.imasul.siriema.entity.CorpoDagua;
import br.gov.ms.sgi.crud.annotation.Audited;
import br.gov.ms.sgi.crud.bo.BaseBO;
import br.gov.ms.sgi.crud.exception.SGIErrorException;
import br.gov.ms.sgi.crud.exception.SGIException;
import br.gov.ms.sgi.crud.exception.SGIException.Level;

import com.sun.xml.ws.fault.ServerSOAPFaultException;

/**
 *
 */
@Local(ICaptacaoSubterraneaBO.class)
@Stateless(name = "CaptacaoSubterraneaBO")
public class CaptacaoSubterraneaBO extends BaseBO<CaptacaoSubterranea> implements ICaptacaoSubterraneaBO {

	@EJB
	private ICorpoDaguaBO corpoDaguaBO;

	@EJB
	private IPontoInterferenciaBO pontoInterferenciaBO;

	@Inject
	private MicroServiceGeoAquiferoClient microServiceGeoAquiferoClient;

	/*
	 *
	 */
	@Override
	@Audited
	public CaptacaoSubterranea save(CaptacaoSubterranea model) throws SGIException {
		try {
			model = super.save(model);
			return model;
		} catch (Exception e) {
			throw new SGIException("Erro ao inserir dados : " + e.getMessage(), SGIException.Level.ERROR);
		}
	}
	/*
	 *
	 */
	@Override
	public CorpoDagua findCorpoDAguaByPonto(CaptacaoSubterranea model) throws SGIException {

		//Busca um Aquífero na base georeferenciada pela coordenada.
		return findAquiferosByPontoToGis(model);

	}


	public CorpoDagua findAquiferosByPontoToGis(CaptacaoSubterranea model) throws SGIException {
		try {
			if (model.getCoordenada().getLatitude() == null || model.getCoordenada().getLatitude() == null) {
				return null;
			} else {

				Integer idCorpoDAgua = null;
				Aquifero aquifero = new Aquifero();
				aquifero.setWkt(pontoInterferenciaBO.getPontoInterferenciaWKT(model));

				List<Integer> aquiferos =  microServiceGeoAquiferoClient.listaAquiferos(aquifero);

				for (Integer aquifero1: aquiferos) {
					idCorpoDAgua = aquifero1;
				}

				return corpoDaguaBO.findCorpoDAguaById(idCorpoDAgua);
			}
		} catch (ServerSOAPFaultException e) {
			SOAPFault fault = e.getFault();
			String faultMessage = fault.getFaultString();
			if (fault.getFaultCode().equals("1")) {
				throw new SGIErrorException(faultMessage);
			} else {
				throw new SGIErrorException("Não foi possível executar a busca georreferenciada de Aquíferos.");
			}
		} catch (Exception e) {
			logger.error(e);
			throw new SGIException("Não foi possível executar a busca georreferenciada de Aquíferos.", Level.ERROR);
		}
	}
}