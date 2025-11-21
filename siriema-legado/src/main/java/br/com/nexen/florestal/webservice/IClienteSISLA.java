package br.com.nexen.florestal.webservice;

import br.com.nexen.florestal.webservice.sisla.Bacia;
import br.com.nexen.xfweb.exception.FacadeInfoException;

import javax.xml.ws.soap.SOAPFaultException;


public interface IClienteSISLA {

	public Integer inserirImovel(Integer pkImovel, Integer tipoShapeImovel,
			Boolean ativo, Integer codigoProjecao, String shapeWKT)
			throws FacadeInfoException;

	public Integer removerImovel(Integer pkImovel, Integer tipoShapeImovel)
			throws FacadeInfoException;

	public Integer removerImovel(Integer pkImovel)
			throws FacadeInfoException;

	public Integer inserirEmpreendimento(Integer pkEmpreendimento, String tipo,
										 boolean ativo, Integer projecao, String shpeWKT)
			throws SOAPFaultException;

	public Integer inserirEmpreendimento(Integer pkEmpreendimento, String tipo,
			boolean ativo, Integer projecao, String shpeWKT, String naoValidar, Integer idCar, boolean obrasLineares)
			throws SOAPFaultException;

	public Integer ativarDesativarEmpreendimento(Integer pkEmpreendimento,
			Integer gid, String tipoEmpreendimento, boolean ativo)
			throws FacadeInfoException;

	public Integer recuperarEmpreendimento(Integer pkEmpreendimento,
			Integer gid, String tipoEmpreendimento) throws FacadeInfoException;

	public Integer removerEmpreendimento(Integer pkEmpreendimento, Integer gid,
			String tipoEmpreendimento) throws FacadeInfoException;

	public Integer removerEmpreendimento(Integer pkEmpreendimento) throws FacadeInfoException;
	
	public String validarShapeFile(Integer projecao, String shapeWKT)
			throws FacadeInfoException;

	public Integer inserirCorpoDagua(Integer pkBacia, Integer projecao,
			boolean ativo, String shapeWKT) throws FacadeInfoException;

	public Integer ativarDesativarCorpoDagua(Integer pkBacia, Integer gid,
			boolean ativo) throws FacadeInfoException;

	public Bacia recuperarCorpoDagua(Integer pkCorpoDagua, Integer gid)
			throws FacadeInfoException;

	public Integer removerCorpoDagua(Integer pkCorpoDagua, Integer gid)
			throws FacadeInfoException;

	public Integer inserirPontoInterferencia(boolean ativo, Integer projecao,
			String shapeWKT) throws FacadeInfoException;

	public Integer ativarDesativarPontoInterferencia(Integer gid, boolean ativo)
			throws FacadeInfoException;

	public Integer removerPontoInterferencia(Integer gid, boolean ativo)
			throws FacadeInfoException;
}
