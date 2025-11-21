package br.com.nexen.florestal.webservice;

import javax.xml.ws.soap.SOAPFaultException;

import org.apache.log4j.Logger;

import br.com.nexen.florestal.webservice.sisla.AtivarDesativarBaciaRequestType;
import br.com.nexen.florestal.webservice.sisla.AtivarDesativarEmpreendimentoRequestType;
import br.com.nexen.florestal.webservice.sisla.AtivarDesativarPontoInterferenciaRequestType;
import br.com.nexen.florestal.webservice.sisla.Bacia;
import br.com.nexen.florestal.webservice.sisla.InserirBaciaRequestType;
import br.com.nexen.florestal.webservice.sisla.InserirEmpreendimentoRequestType;
import br.com.nexen.florestal.webservice.sisla.InserirEmpreendimentoResponseType;
import br.com.nexen.florestal.webservice.sisla.InserirImovelRequestType;
import br.com.nexen.florestal.webservice.sisla.InserirPontoInterferenciaRequestType;
import br.com.nexen.florestal.webservice.sisla.RecuperarBaciaRequestType;
import br.com.nexen.florestal.webservice.sisla.RecuperarEmpreendimentoRequestType;
import br.com.nexen.florestal.webservice.sisla.RemoverBaciaRequestType;
import br.com.nexen.florestal.webservice.sisla.RemoverEmpreendimentoRequestType;
import br.com.nexen.florestal.webservice.sisla.RemoverImovelRequestType;
import br.com.nexen.florestal.webservice.sisla.RemoverPontoInterferenciaRequestType;
import br.com.nexen.florestal.webservice.sisla.ServicosSiriema;
import br.com.nexen.florestal.webservice.sisla.ServicosSiriemaPortType;
import br.com.nexen.florestal.webservice.sisla.ValidarShapefileRequestType;
import br.com.nexen.xfweb.exception.FacadeInfoException;

import com.sun.xml.ws.client.ClientTransportException;

import java.util.List;

import java.util.HashMap;
import java.util.Map;

/**
 * Session Bean implementation class ClienteSISLA
 */

public class ClienteSISLA implements IClienteSISLA {

	private ServicosSiriema service;
	private ServicosSiriemaPortType port;
	private static final String login = "siriemaws";
	private static final String senha = "siriemasisla";

	private static final Logger logger = Logger.getLogger(ClienteSISLA.class);

	public ClienteSISLA() {
		this.service = new ServicosSiriema();
		this.port = service.getServicosSiriemaPort();
	}

	public Integer inserirImovel(Integer pkImovel, Integer tipoShapeImovel, Boolean ativo, Integer codigoProjecao, String shapeWKT)
			throws FacadeInfoException {

		InserirImovelRequestType param = new InserirImovelRequestType();

		param.setIdImovel(pkImovel);
		param.setProjecao(codigoProjecao);
		param.setTipoImovel(tipoShapeImovel.toString());
		param.setShapeWkt(shapeWKT);
		param.setAtivo(ativo);
		try {
			return port.inserirImovel(param).getGid();
		}catch (SOAPFaultException e) {
			throw e;
		}catch (Exception e) {
			logger.error(e.getMessage());
			throw new FacadeInfoException(e.getMessage());
		}
	}

	public Integer removerImovel(Integer pkImovel, Integer tipoShapeImovel) throws FacadeInfoException {
		RemoverImovelRequestType param = new RemoverImovelRequestType();

		param.setIdImovel(pkImovel);
		param.setTipoImovel(tipoShapeImovel.toString());
		try {
			return port.removerImovel(param).getReturn();
		} catch (Exception e) {
			logger.error(e.getMessage());
			throw new FacadeInfoException(e.getMessage());
		}
	}

	public Integer removerImovel(Integer pkImovel) throws FacadeInfoException {
		RemoverImovelRequestType param = new RemoverImovelRequestType();

		param.setIdImovel(pkImovel);
		try {
			return port.removerImovel(param).getReturn();
		} catch (Exception e) {
			logger.error(e.getMessage());
			throw new FacadeInfoException(e.getMessage());
		}
	}

    public Integer inserirEmpreendimento(Integer pkEmpreendimento, String tipo, boolean ativo, Integer projecao, String shpeWKT){
	    return inserirEmpreendimento(pkEmpreendimento, tipo, ativo, projecao, shpeWKT,null,null, false);
    }

	public Integer inserirEmpreendimento(Integer pkEmpreendimento, String tipo, boolean ativo, Integer projecao, String shpeWKT,String naoValidar, Integer idCar, boolean obrasLineares)
			throws SOAPFaultException {
		InserirEmpreendimentoRequestType param = new InserirEmpreendimentoRequestType();

		param.setIdEmpreendimento(pkEmpreendimento);
		param.setTipo(tipo);
		param.setProjecao(projecao);
		param.setAtivo(ativo);
		param.setShapeWkt(shpeWKT);
		param.setIdCar(idCar);
		param.setObrasLineares(obrasLineares);
		param.setNaoValidar(naoValidar);

		InserirEmpreendimentoResponseType response = null;
		try {
			response = port.inserirEmpreendimento(param);
		} catch (SOAPFaultException e) {
			throw e;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return response != null ? response.getReturn() : null;
	}

	public Integer ativarDesativarEmpreendimento(Integer pkEmpreendimento, Integer gid, String tipoEmpreendimento, boolean ativo)
			throws FacadeInfoException {
		AtivarDesativarEmpreendimentoRequestType param = new AtivarDesativarEmpreendimentoRequestType();
		param.setIdEmpreendimento(pkEmpreendimento);
		param.setGid(gid);
		param.setTipoEmpreendimento(tipoEmpreendimento);
		param.setAtivo(ativo);
		try {
			return port.ativarDesativarEmpreendimento(param).getRetorno();
		} catch (Exception e) {
			logger.error(e.getMessage());
			throw new FacadeInfoException(e.getMessage());
		}
	}

	public Integer recuperarEmpreendimento(Integer pkEmpreendimento, Integer gid, String tipoEmpreendimento) throws FacadeInfoException {
		RecuperarEmpreendimentoRequestType param = new RecuperarEmpreendimentoRequestType();
		param.setIdEmpreendimento(pkEmpreendimento);
		param.setGid(gid);
		param.setTipoEmpreendimento(tipoEmpreendimento);
		try {
			return port.recuperarEmpreendimento(param).getReturn().getGid();
		} catch (Exception e) {
			logger.error(e.getMessage());
			throw new FacadeInfoException(e.getMessage());
		}
	}

	public Integer removerEmpreendimento(Integer pkEmpreendimento, Integer gid, String tipoEmpreendimento) throws FacadeInfoException {
		RemoverEmpreendimentoRequestType param = new RemoverEmpreendimentoRequestType();
		param.setIdEmpreendimento(pkEmpreendimento);
		param.setGid(gid);
		param.setTipoEmpreendimento(tipoEmpreendimento);
		try {
			return port.removerEmpreendimento(param).getReturn();
		} catch (Exception e) {
			logger.error(e.getMessage(), e);
			throw new FacadeInfoException(e.getMessage());
		}
	}

	public Integer removerEmpreendimento(Integer pkEmpreendimento) throws FacadeInfoException {
		RemoverEmpreendimentoRequestType param = new RemoverEmpreendimentoRequestType();
		param.setIdEmpreendimento(pkEmpreendimento);
		param.setGid(0);
		param.setTipoEmpreendimento(null);
		try {
			return port.removerEmpreendimento(param).getReturn();

		} catch (ClientTransportException e) {
			logger.error("Ocorreu um erro na camada de transporte.", e);
			return null;
		} catch (Exception e) {
			logger.error(e.getMessage(), e);
			throw new FacadeInfoException(e.getMessage());
		}
	}

	public String validarShapeFile(Integer projecao, String shapeWKT) throws FacadeInfoException {
		ValidarShapefileRequestType param = new ValidarShapefileRequestType();
		param.setProjecao(projecao);
		param.setShapeWkt(shapeWKT);
		param.setLogin(login);
		param.setSenha(senha);
		try {
			return port.validarShapefile(param).getReturn();
		} catch (Exception e) {
			logger.error(e.getMessage(),e);
			throw new FacadeInfoException(e.getMessage());
		}
	}

	public Integer inserirCorpoDagua(Integer pkBacia, Integer projecao, boolean ativo, String shapeWKT) throws FacadeInfoException {
		InserirBaciaRequestType param = new InserirBaciaRequestType();

		param.setIdBacia(pkBacia);
		param.setProjecao(projecao);
		param.setAtivo(ativo);
		param.setShapeWkt(shapeWKT);
		try {
			return port.inserirBacia(param).getReturn();
		} catch (Exception e) {
			logger.error(e.getMessage());
			throw new FacadeInfoException(e.getMessage());
		}
	}

	public Integer ativarDesativarCorpoDagua(Integer pkBacia, Integer gid, boolean ativo) throws FacadeInfoException {
		AtivarDesativarBaciaRequestType param = new AtivarDesativarBaciaRequestType();

		param.setIdBacia(pkBacia);
		param.setAtivo(ativo);
		param.setGid(gid);
		try {
			return port.ativarDesativarBacia(param).getRetorno();
		} catch (Exception e) {
			logger.error(e.getMessage());
			throw new FacadeInfoException(e.getMessage());
		}
	}

	public Bacia recuperarCorpoDagua(Integer pkCorpoDagua, Integer gid) throws FacadeInfoException {
		RecuperarBaciaRequestType param = new RecuperarBaciaRequestType();
		param.setGid(gid);
		param.setIdBacia(pkCorpoDagua);
		try {
			return port.recuperarBacia(param).getReturn();
		} catch (Exception e) {
			logger.error(e.getMessage());
			throw new FacadeInfoException(e.getMessage());
		}
	}

	public Integer removerCorpoDagua(Integer pkCorpoDagua, Integer gid) throws FacadeInfoException {
		RemoverBaciaRequestType param = new RemoverBaciaRequestType();
		param.setGid(gid);
		param.setIdBacia(pkCorpoDagua);
		try {
			return port.removerBacia(param).getReturn();
		} catch (Exception e) {
			logger.error(e.getMessage());
			throw new FacadeInfoException(e.getMessage());
		}
	}

	public Integer inserirPontoInterferencia(boolean ativo, Integer projecao, String shapeWKT) throws FacadeInfoException {
		InserirPontoInterferenciaRequestType param = new InserirPontoInterferenciaRequestType();
		param.setAtivo(ativo);
		param.setProjecao(projecao);
		param.setShapeWkt(shapeWKT);
		try {
			return port.inserirPontoInterferencia(param).getReturn();
		} catch (Exception e) {
			logger.error(e.getMessage());
			throw new FacadeInfoException(e.getMessage());
		}

	}

	public Integer ativarDesativarPontoInterferencia(Integer gid, boolean ativo) throws FacadeInfoException {
		AtivarDesativarPontoInterferenciaRequestType param = new AtivarDesativarPontoInterferenciaRequestType();
		param.setAtivo(ativo);
		param.setId(gid);
		try {
			return port.ativarDesativarPontoInterferencia(param).getRetorno();
		} catch (Exception e) {
			logger.error(e.getMessage());
			throw new FacadeInfoException(e.getMessage());
		}

	}

	public Integer removerPontoInterferencia(Integer gid, boolean ativo) throws FacadeInfoException {
		RemoverPontoInterferenciaRequestType param = new RemoverPontoInterferenciaRequestType();
		param.setId(gid);
		try {
			return port.removerPontoInterferencia(param).getReturn();
		} catch (Exception e) {
			logger.error(e.getMessage());
			throw new FacadeInfoException(e.getMessage());
		}

	}

}
