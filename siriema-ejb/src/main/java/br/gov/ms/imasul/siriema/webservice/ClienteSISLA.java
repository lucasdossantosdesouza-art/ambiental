package br.gov.ms.imasul.siriema.webservice;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import javax.annotation.PostConstruct;
import javax.ejb.Local;
import javax.ejb.Stateless;
import javax.xml.soap.SOAPElement;

import org.apache.log4j.Logger;
import org.jfree.util.Log;

import br.gov.ms.imasul.siriema.webservice.sisla.AtivarDesativarBaciaRequestType;
import br.gov.ms.imasul.siriema.webservice.sisla.AtivarDesativarEmpreendimentoRequestType;
import br.gov.ms.imasul.siriema.webservice.sisla.AtivarDesativarImovelRequestType;
import br.gov.ms.imasul.siriema.webservice.sisla.AtivarDesativarPontoInterferenciaRequestType;
import br.gov.ms.imasul.siriema.webservice.sisla.AtivarDesativarPontoMonitoramentoRequestType;
import br.gov.ms.imasul.siriema.webservice.sisla.Bacia;
import br.gov.ms.imasul.siriema.webservice.sisla.InserirAproximacaoRequestType;
import br.gov.ms.imasul.siriema.webservice.sisla.InserirArcoExpansaoRequestType;
import br.gov.ms.imasul.siriema.webservice.sisla.InserirBaciaRequestType;
import br.gov.ms.imasul.siriema.webservice.sisla.InserirEixoDesenvolvimentoRequestType;
import br.gov.ms.imasul.siriema.webservice.sisla.InserirEmpreendimentoRequestType;
import br.gov.ms.imasul.siriema.webservice.sisla.InserirImovelRequestType;
import br.gov.ms.imasul.siriema.webservice.sisla.InserirPontoInterferenciaRequestType;
import br.gov.ms.imasul.siriema.webservice.sisla.InserirPontoMonitoramentoRequestType;
import br.gov.ms.imasul.siriema.webservice.sisla.InserirPotencialCorredorBiodiversidadeRequestType;
import br.gov.ms.imasul.siriema.webservice.sisla.InserirZonaEcologicaEconomicaRequestType;
import br.gov.ms.imasul.siriema.webservice.sisla.PesquisaPontoMonitoramentoPorCorposDaguaRequestType;
import br.gov.ms.imasul.siriema.webservice.sisla.PesquisaPontoMonitoramentoPorWKTRequestType;
import br.gov.ms.imasul.siriema.webservice.sisla.PesquisaPontosPorCorposDaguaRequestType;
import br.gov.ms.imasul.siriema.webservice.sisla.PesquisaPorWKTRequestType;
import br.gov.ms.imasul.siriema.webservice.sisla.RecuperarBaciaRequestType;
import br.gov.ms.imasul.siriema.webservice.sisla.RecuperarBaciaWktRequestType;
import br.gov.ms.imasul.siriema.webservice.sisla.RecuperarEmpreendimentoRequestType;
import br.gov.ms.imasul.siriema.webservice.sisla.RecuperarMunicipioWktRequestType;
import br.gov.ms.imasul.siriema.webservice.sisla.RemoverAproximacaoRequestType;
import br.gov.ms.imasul.siriema.webservice.sisla.RemoverArcoExpansaoRequestType;
import br.gov.ms.imasul.siriema.webservice.sisla.RemoverBaciaRequestType;
import br.gov.ms.imasul.siriema.webservice.sisla.RemoverEixoDesenvolvimentoRequestType;
import br.gov.ms.imasul.siriema.webservice.sisla.RemoverEmpreendimentoRequestType;
import br.gov.ms.imasul.siriema.webservice.sisla.RemoverImovelRequestType;
import br.gov.ms.imasul.siriema.webservice.sisla.RemoverPontoInterferenciaRequestType;
import br.gov.ms.imasul.siriema.webservice.sisla.RemoverPontoMonitoramentoRequestType;
import br.gov.ms.imasul.siriema.webservice.sisla.RemoverPotencialCorredorBiodiversidadeRequestType;
import br.gov.ms.imasul.siriema.webservice.sisla.RemoverZonaEcologicaEconomicaRequestType;
import br.gov.ms.imasul.siriema.webservice.sisla.ServicosSiriemaPortType_Stub;
import br.gov.ms.imasul.siriema.webservice.sisla.ServicosSiriema_Impl;
import br.gov.ms.imasul.siriema.webservice.sisla.ValidarShapefileRequestType;
import br.gov.ms.sgi.crud.exception.SGIErrorException;
import br.gov.ms.sgi.crud.exception.SGIException;

/**
 * Session Bean implementation class ClienteSISLA
 */
@Local(IClienteSISLA.class)
@Stateless(name="ClienteSISLA")
public class ClienteSISLA implements IClienteSISLA {

	private ServicosSiriemaPortType_Stub port;
	private static final String login = "siriemaws";
	private static final String senha = "siriemasisla";

	private static final Logger logger = Logger.getLogger(ClienteSISLA.class);

	@PostConstruct
	public void init() {
    	port = (ServicosSiriemaPortType_Stub)(new ServicosSiriema_Impl().getServicosSiriemaPort());

		System.setProperty("java.net.useSystemProxies","true");
		/*System.getProperties().put("proxySet", "true");
		System.getProperties().put("proxyHost", "proxy.sgi.ms.gov.br");
		System.getProperties().put("proxyPort", 8080);*/
	}

	/*
	 * PONTOS INTERFERENCIA
	 */
	public Integer inserirPontoInterferencia(boolean ativo, Integer projecao, String shapeWKT, String numero)  throws SGIErrorException{
		InserirPontoInterferenciaRequestType param = new InserirPontoInterferenciaRequestType();
		param.setAtivo(ativo);
		param.setProjecao(projecao);
		param.setShapeWkt(shapeWKT);
		param.setNumero(numero);
		try {
			return port.inserirPontoInterferencia(param);
		} catch (Exception e) {
			logger.error(e.getMessage());
			throw new SGIErrorException(
					"Ocorreu um erro ao inserir um ponto de interferência, favor entrar em contato com o suporte.");
		}

	}

	public Integer removerPontoInterferencia(Integer gid) throws SGIErrorException{
		RemoverPontoInterferenciaRequestType param = new RemoverPontoInterferenciaRequestType();
		param.setId(gid);
		try {
			return port.removerPontoInterferencia(param);
		} catch (Exception e) {
			logger.error(e.getMessage());
			throw new SGIErrorException(
					"Ocorreu um erro ao remover um ponto de interferência, favor entrar em contato com o suporte.");
		}

	}
	
	public Integer ativarDesativarPontoInterferencia(Integer gid, boolean ativo)  throws SGIErrorException{
		AtivarDesativarPontoInterferenciaRequestType param = new AtivarDesativarPontoInterferenciaRequestType();
		param.setAtivo(ativo);
		param.setId(gid);
		try {
			return port.ativarDesativarPontoInterferencia(param);
		} catch (Exception e) {
			logger.error(e.getMessage());
			throw new SGIErrorException(
					"Ocorreu um erro ao ativar/desativar um ponto de interferência, favor entrar em contato com o suporte.");
		}

	}
	
	
	public Integer ativarDesativarImovel(Integer gid, boolean ativo)  throws SGIErrorException{
		AtivarDesativarImovelRequestType param = new AtivarDesativarImovelRequestType();
		param.setAtivo(ativo);
		param.setIdImovel(gid);
		try {
			return port.ativarDesativarImovel(param);
		} catch (Exception e) {
			logger.error(e.getMessage());
			throw new SGIErrorException(
					"Ocorreu um erro ao ativar/desativar um imóvel, favor entrar em contato com o suporte.");
		}

	}

	
	
	

	/*
	 * PONTOS MONITORAMENTO
	 */
	public Integer inserirPontoMonitoramento(boolean ativo, String shapeWKT, Integer projecao, String numero, String codigoImasul, Integer tipoSistemaId, String latitude, String longitude)  throws SGIErrorException{
		InserirPontoMonitoramentoRequestType param = new InserirPontoMonitoramentoRequestType();
		param.setAtivo(ativo);
		param.setShapeWkt(shapeWKT);
		param.setProjecao(projecao);
		param.setNumero(numero);
		param.setLatitude(latitude);
		param.setLongitude(longitude);
		if(codigoImasul == null || codigoImasul.isEmpty()){
			codigoImasul = "";
		}
		param.setCodigo_imasul(codigoImasul);
		param.setTipo_sistema_id(tipoSistemaId);

		try {
			return port.inserirPontoMonitoramento(param);
		} catch (Exception e) {
			logger.error(e.getMessage());
			throw new SGIErrorException("Ocorreu um erro ao inserir um ponto de monitoramento, favor entrar em contato com o suporte.");
		}

	}

	public Integer removerPontoMonitoramento(Integer gid) throws SGIErrorException{
		RemoverPontoMonitoramentoRequestType param = new RemoverPontoMonitoramentoRequestType();
		param.setId(gid);
		try {
			return port.removerPontoMonitoramento(param);
		} catch (Exception e) {
			e.printStackTrace();
			logger.error(e.getMessage());
			throw new SGIErrorException(
					"Ocorreu um erro ao remover um ponto de monitoramento, favor entrar em contato com o suporte.");
		}

	}

	public Integer ativarDesativarPontoMonitoramento(Integer gid, boolean ativo)  throws SGIErrorException{
		AtivarDesativarPontoMonitoramentoRequestType param = new AtivarDesativarPontoMonitoramentoRequestType();
		param.setAtivo(ativo);
		param.setId(gid);
		try {
			return port.ativarDesativarPontoMonitoramento(param);
		} catch (Exception e) {
			logger.error(e.getMessage());
			throw new SGIErrorException(
					"Ocorreu um erro ao ativar/desativar um ponto de monitoramento, favor entrar em contato com o suporte.");
		}

	}

	@SuppressWarnings("rawtypes")
	public List<Integer> pesquisaPontoMonitoramentoPorWKT(String wkt, Integer codigoProjecao, Integer margemErro) throws SGIErrorException{
		PesquisaPontoMonitoramentoPorWKTRequestType param = new PesquisaPontoMonitoramentoPorWKTRequestType();

		param.setShapeWkt(wkt);
		param.setProjecao(codigoProjecao);
		param.setMargemErro(margemErro);

		List<Integer> retorno = new ArrayList<Integer>();

		try {
			SOAPElement result = port.pesquisaPontoMonitoramentoPorWKT(param);

			Iterator iterator = result.getChildElements();

			while (iterator.hasNext()) {
				SOAPElement item = (SOAPElement) iterator.next();
                Iterator iteratorItens = item.getChildElements();

                while (iteratorItens.hasNext()) {
                	SOAPElement node = (SOAPElement) iteratorItens.next();
                	if(node.getElementName().getLocalName().equals("id")){
                		retorno.add(Integer.parseInt(node.getValue()));
                	}
                }
			}

		} catch (Exception e) {
			throw new SGIErrorException("Ocorreu um erro ao retornar os Pontos de Monitoramento");
		}

		return retorno;
	}

	@SuppressWarnings("rawtypes")
	public List<Integer> pesquisaPontoMonitoramentoPorCorposDagua(List<Integer> corposDagua, Integer margemErro) throws SGIErrorException{
		PesquisaPontoMonitoramentoPorCorposDaguaRequestType param = new PesquisaPontoMonitoramentoPorCorposDaguaRequestType();

		//Montando String para envio
		String idBacias = "";
		for(Integer i=0;i<corposDagua.size();i++){
			if(i != 0)
				idBacias += ",";
			idBacias += corposDagua.get(i);
		}
		param.setId_bacias(idBacias);
		param.setMargemErro(margemErro);

		List<Integer> retorno = new ArrayList<Integer>();

		try {
			SOAPElement result = port.pesquisaPontoMonitoramentoPorCorposDagua(param);

			Iterator iterator = result.getChildElements();

			while (iterator.hasNext()) {
				SOAPElement item = (SOAPElement) iterator.next();
                Iterator iteratorItens = item.getChildElements();

                while (iteratorItens.hasNext()) {
                	SOAPElement node = (SOAPElement) iteratorItens.next();
                	if(node.getElementName().getLocalName().equals("id")){
                		retorno.add(Integer.parseInt(node.getValue()));
                	}
                }
			}

		} catch (Exception e) {
			throw new SGIErrorException("Ocorreu um erro ao retornar os Pontos de Monitoramento relacionados a este Corpo D'água");
		}

		return retorno;
	}

	/*
	 * IMOVEL
	 */
	public Integer inserirImovel(Integer pkImovel, Integer tipoShapeImovel,
			Boolean ativo, Integer codigoProjecao, String shapeWKT)
			throws SGIException {

		InserirImovelRequestType param = new InserirImovelRequestType();

		param.setIdImovel(pkImovel);
		param.setProjecao(codigoProjecao);
		param.setTipoImovel(tipoShapeImovel.toString());
		param.setShapeWkt(shapeWKT);
		param.setAtivo(ativo);
		try {
			return port.inserirImovel(param);
		} catch (Exception e) {
			logger.error(e.getMessage());
			throw new SGIErrorException(
					"Ocorreu um erro no ShapeFile, favor verificar seu arquivo e tentar novamente.");
		}
	}

	public Integer removerImovel(Integer pkImovel, String tipoShapeImovel)
			throws SGIException {
		RemoverImovelRequestType param = new RemoverImovelRequestType();

		param.setIdImovel(pkImovel);
		param.setTipoImovel(tipoShapeImovel.toString());
		try {
			return port.removerImovel(param);
		} catch (Exception e) {
			logger.error(e.getMessage());
			throw new SGIErrorException(
					"Ocorreu um erro na exclusão do imóvel, favor procurar um administrador do sistema.");
		}
	}

	public Integer removerImovel(Integer pkImovel) throws SGIErrorException {
		RemoverImovelRequestType param = new RemoverImovelRequestType();

		param.setIdImovel(pkImovel);
		try {
			return port.removerImovel(param);
		} catch (Exception e) {
			logger.error(e.getMessage());
			throw new SGIErrorException(e.getMessage());
		}
	}
	/*
	 * EMPREENDIMENTO
	 */

	public Integer inserirEmpreendimento(Integer pkEmpreendimento, String tipo,
			boolean ativo, Integer projecao, String shpeWKT)
			throws SGIErrorException {
		InserirEmpreendimentoRequestType param = new InserirEmpreendimentoRequestType();

		param.setIdEmpreendimento(pkEmpreendimento);
		param.setTipo(tipo);
		param.setProjecao(projecao);
		param.setAtivo(ativo);
		param.setShapeWkt(shpeWKT);

		try {
			return port.inserirEmpreendimento(param);
		} catch (Exception e) {
			logger.error(e.getMessage());
			throw new SGIErrorException(
					"Ocorreu um erro no ShapeFile, favor verificar seu arquivo e tentar novamente.");
		}

	}

	public Integer ativarDesativarEmpreendimento(Integer pkEmpreendimento,
			Integer gid, String tipoEmpreendimento, boolean ativo) throws SGIErrorException {
		AtivarDesativarEmpreendimentoRequestType param = new AtivarDesativarEmpreendimentoRequestType();
		param.setIdEmpreendimento(pkEmpreendimento);
		param.setGid(gid);
		param.setTipoEmpreendimento(tipoEmpreendimento);
		param.setAtivo(ativo);
		try {
			return port.ativarDesativarEmpreendimento(param);
		} catch (Exception e) {
			logger.error(e.getMessage());
			throw new SGIErrorException(
					"Ocorreu um erro no ShapeFile, favor verificar seu arquivo e tentar novamente.");
		}
	}

	public Integer recuperarEmpreendimento(Integer pkEmpreendimento,
			Integer gid, String tipoEmpreendimento) throws SGIErrorException {
		RecuperarEmpreendimentoRequestType param = new RecuperarEmpreendimentoRequestType();
		param.setIdEmpreendimento(pkEmpreendimento);
		param.setGid(gid);
		param.setTipoEmpreendimento(tipoEmpreendimento);
		try {
			return port.recuperarEmpreendimento(param).getGid();
		} catch (Exception e) {
			logger.error(e.getMessage());
			throw new SGIErrorException(
					"Ocorreu um erro no ShapeFile, favor verificar seu arquivo e tentar novamente.");
		}
	}

	public Integer removerEmpreendimento(Integer pkEmpreendimento, Integer gid,
			String tipoEmpreendimento) throws SGIErrorException {
		RemoverEmpreendimentoRequestType param = new RemoverEmpreendimentoRequestType();
		param.setIdEmpreendimento(pkEmpreendimento);
		param.setGid(gid);
		param.setTipoEmpreendimento(tipoEmpreendimento);
		try {
			return port.removerEmpreendimento(param);
		} catch (Exception e) {
			logger.error(e.getMessage());
			throw new SGIErrorException(
					"Ocorreu um erro no ShapeFile, favor verificar seu arquivo e tentar novamente.");
		}
	}

	public Integer removerEmpreendimento(Integer pkEmpreendimento) throws SGIErrorException {
		logger.debug("PK EMPREENDIMENTO:" +pkEmpreendimento);
		RemoverEmpreendimentoRequestType param = new RemoverEmpreendimentoRequestType();
		param.setIdEmpreendimento(pkEmpreendimento);
		try {
			return port.removerEmpreendimento(param);
		} catch (Exception e) {
			logger.error("Ocorreu um erro no ShapeFile, favor verificar seu arquivo e tentar novamente.",e);
			throw new SGIErrorException(
					"Ocorreu um erro no ShapeFile, favor verificar seu arquivo e tentar novamente.");
		} 
	}

	
	/*
	 * CORPO D'ÁGUA
	 */
	public Integer inserirCorpoDagua(Integer pkBacia, Integer projecao, boolean ativo, String shapeWKT) throws SGIErrorException {
		InserirBaciaRequestType param = new InserirBaciaRequestType();

		param.setIdBacia(pkBacia);
		param.setProjecao(projecao);
		param.setAtivo(ativo);
		param.setShapeWkt(shapeWKT);
		try {
			return port.inserirBacia(param);
		} catch (Exception e) {
			logger.error(e.getMessage());
			throw new SGIErrorException("Ocorreu um erro no ShapeFile, favor verificar seu arquivo e tentar novamente.");
		}
	}


	public Integer ativarDesativarCorpoDagua(Integer pkBacia, Integer gid, boolean ativo) throws SGIErrorException {
		AtivarDesativarBaciaRequestType param = new AtivarDesativarBaciaRequestType();

		param.setIdBacia(pkBacia);
		param.setAtivo(ativo);
		param.setGid(gid);
		try {
			return port.ativarDesativarBacia(param);
		} catch (Exception e) {
			logger.error(e.getMessage());
			throw new SGIErrorException("Ocorreu um erro ao ativar/desativar um corpo d\'agua, favor entrar em contato com o suporte.");
		}
	}

	public Bacia recuperarCorpoDagua(Integer pkCorpoDagua, Integer gid) throws SGIErrorException {
		RecuperarBaciaRequestType param = new RecuperarBaciaRequestType();
		param.setGid(gid);
		param.setIdBacia(pkCorpoDagua);
		try {
			return port.recuperarBacia(param);
		} catch (Exception e) {
			logger.error(e.getMessage());
			throw new SGIErrorException(
					"Ocorreu um erro ao buscar um corpo d\'agua, favor entrar em contato com o suporte.");
		}
	}

	public Integer removerCorpoDagua(Integer pkCorpoDagua, Integer gid) throws SGIErrorException {
		RemoverBaciaRequestType param = new RemoverBaciaRequestType();
		param.setGid(gid);
		param.setIdBacia(pkCorpoDagua);
		try {
			return port.removerBacia(param);
		} catch (Exception e) {
			logger.error(e.getMessage());
			throw new SGIErrorException(
					"Ocorreu um erro ao remover um corpo d\'agua, favor entrar em contato com o suporte.");
		}
	}

	@SuppressWarnings("rawtypes")
	public List<Integer> recuperarCorpoDaguaWkt(String wkt, Integer codigoProjecao) throws SGIErrorException{
		RecuperarBaciaWktRequestType param = new RecuperarBaciaWktRequestType();

		param.setShapeWkt(wkt);
		param.setProjecao(codigoProjecao);

		List<Integer> retorno = new ArrayList<Integer>();

		try {
			SOAPElement result = port.recuperarBaciaWkt(param);

			Iterator iterator = result.getChildElements();

			while (iterator.hasNext()) {
				SOAPElement item = (SOAPElement) iterator.next();
                Iterator iteratorItens = item.getChildElements();

                while (iteratorItens.hasNext()) {
                	SOAPElement node = (SOAPElement) iteratorItens.next();
                	if(node.getElementName().getLocalName().equals("id")){
                		retorno.add(Integer.parseInt(node.getValue()));
                	}
                }
			}

		} catch (Exception e) {
			Log.error("Ocorreu um erro ao carregar o corpo d\'agua a partir do WKT, favor entrar em contato com o suporte.",e);
			throw new SGIErrorException("Ocorreu um erro ao carregar o corpo d\'agua a partir do WKT, favor entrar em contato com o suporte.");
		}

		return retorno;
	}
	
	/*
	 * APROXIMAÇÃO
	 */
	public Integer inserirAproximacao(Integer id, Integer numero) throws SGIErrorException{
		InserirAproximacaoRequestType param = new InserirAproximacaoRequestType();
		param.setId(id);
		param.setNumero(numero);
		try {
			return port.inserirAproximacao(param);
		} catch (Exception e) {
			logger.error(e.getMessage());
			throw new SGIErrorException("Ocorreu um erro ao inserir a aproximação, favor entrar em contato com o suporte.");
		}

	}

	public Integer removerAproximacao(Integer id) throws SGIErrorException{
		RemoverAproximacaoRequestType param = new RemoverAproximacaoRequestType();
		param.setId(id);
		try {
			return port.removerAproximacao(param);
		} catch (Exception e) {
			logger.error(e.getMessage());
			throw new SGIErrorException("Ocorreu um erro ao remover a aproximação, favor entrar em contato com o suporte.");
		}

	}
	
	/*
	 * ZONA ECOLOGICA ECONOMICA
	 */
	@Override
	public Integer inserirZonaEcologicaEconomica(Integer projecao, String shapeWKT, Integer id, String sigla, String nome, Double areaTotal, Integer aproximacaoId, String municipios) throws SGIErrorException{
		InserirZonaEcologicaEconomicaRequestType param = new InserirZonaEcologicaEconomicaRequestType();
		param.setProjecao(projecao);
		param.setShapeWKT(shapeWKT);
		param.setId(id);
		param.setSigla(sigla);
		param.setNome(nome);
		if(areaTotal != null){
			param.setArea_total(areaTotal);
		}
		param.setAproximacao_id(aproximacaoId);
		param.setMunicipios(municipios);
		try {
			return port.inserirZonaEcologicaEconomica(param);
		} catch (Exception e) {
			logger.error(e.getMessage());
			throw new SGIErrorException("Ocorreu um erro ao inserir a zona ecologica economica, favor entrar em contato com o suporte.");
		}

	}

	@Override
	public Integer removerZonaEcologicaEconomica(Integer id) throws SGIErrorException{
		RemoverZonaEcologicaEconomicaRequestType param = new RemoverZonaEcologicaEconomicaRequestType();
		param.setId(id);
		try {
			return port.removerZonaEcologicaEconomica(param);
		} catch (Exception e) {
			logger.error(e.getMessage());
			throw new SGIErrorException("Ocorreu um erro ao remover a zona ecologica economica, favor entrar em contato com o suporte.");
		}

	}
	
	/*
	 * POTENCIAL CORREDOR BIODIVERSIDADE
	 */
	@Override
	public Integer inserirPotencialCorredorBiodiversidade(Integer projecao, String shapeWKT, Integer id, String nome, Integer aproximacaoId, String municipios) throws SGIErrorException{
		InserirPotencialCorredorBiodiversidadeRequestType param = new InserirPotencialCorredorBiodiversidadeRequestType();
		param.setProjecao(projecao);
		param.setShapeWKT(shapeWKT);
		param.setId(id);
		param.setNome(nome);
		param.setAproximacao_id(aproximacaoId);
		param.setMunicipios(municipios);
		try {
			return port.inserirPotencialCorredorBiodiversidade(param);
		} catch (Exception e) {
			logger.error(e.getMessage());
			throw new SGIErrorException("Ocorreu um erro ao inserir o potencial corredor de biodiversidade, favor entrar em contato com o suporte.");
		}

	}

	@Override
	public Integer removerPotencialCorredorBiodiversidade(Integer id) throws SGIErrorException{
		RemoverPotencialCorredorBiodiversidadeRequestType param = new RemoverPotencialCorredorBiodiversidadeRequestType();
		param.setId(id);
		try {
			return port.removerPotencialCorredorBiodiversidade(param);
		} catch (Exception e) {
			logger.error(e.getMessage());
			throw new SGIErrorException("Ocorreu um erro ao remover o potencial corredor de biodiversidade, favor entrar em contato com o suporte.");
		}

	}
	
	/*
	 * ARCO EXPANSAO
	 */
	@Override
	public Integer inserirArcoExpansao(Integer projecao, String shapeWKT, Integer id, String sigla, String nome, Integer aproximacaoId, String municipios) throws SGIErrorException{
		InserirArcoExpansaoRequestType param = new InserirArcoExpansaoRequestType();
		param.setProjecao(projecao);
		param.setShapeWKT(shapeWKT);
		param.setId(id);
		param.setSigla(sigla);
		param.setNome(nome);
		param.setAproximacao_id(aproximacaoId);
		param.setMunicipios(municipios);
		try {
			return port.inserirArcoExpansao(param);
		} catch (Exception e) {
			logger.error(e.getMessage());
			throw new SGIErrorException("Ocorreu um erro ao inserir o arco de expansao, favor entrar em contato com o suporte.");
		}

	}

	@Override
	public Integer removerArcoExpansao(Integer id) throws SGIErrorException{
		RemoverArcoExpansaoRequestType param = new RemoverArcoExpansaoRequestType();
		param.setId(id);
		try {
			return port.removerArcoExpansao(param);
		} catch (Exception e) {
			logger.error(e.getMessage());
			throw new SGIErrorException("Ocorreu um erro ao remover o arco de expansao, favor entrar em contato com o suporte.");
		}

	}

	/*
	 * EIXO DE DESENVOLVIMENTO
	 */
	@Override
	public Integer inserirEixoDesenvolvimento(Integer projecao, String shapeWKT, Integer id, String sigla, String nome, Integer aproximacaoId, String municipios) throws SGIErrorException{
		InserirEixoDesenvolvimentoRequestType param = new InserirEixoDesenvolvimentoRequestType();
		param.setProjecao(projecao);
		param.setShapeWKT(shapeWKT);
		param.setId(id);
		param.setSigla(sigla);
		param.setNome(nome);
		param.setAproximacao_id(aproximacaoId);
		param.setMunicipios(municipios);
		try {
			return port.inserirEixoDesenvolvimento(param);
		} catch (Exception e) {
			logger.error(e.getMessage());
			throw new SGIErrorException("Ocorreu um erro ao inserir o eixo de desenvolvimento, favor entrar em contato com o suporte.");
		}

	}

	@Override
	public Integer removerEixoDesenvolvimento(Integer id) throws SGIErrorException{
		RemoverEixoDesenvolvimentoRequestType param = new RemoverEixoDesenvolvimentoRequestType();
		param.setId(id);
		try {
			return port.removerEixoDesenvolvimento(param);
		} catch (Exception e) {
			logger.error(e.getMessage());
			throw new SGIErrorException("Ocorreu um erro ao remover o eixo de desenvolvimento, favor entrar em contato com o suporte.");
		}

	}

	/*
	 * OUTROS
	 */

	public String validarShapeFile(Integer projecao, String shapeWKT) throws SGIErrorException {
		ValidarShapefileRequestType param = new ValidarShapefileRequestType();
		param.setProjecao(projecao);
		param.setShapeWkt(shapeWKT);
		param.setLogin(login);
		param.setSenha(senha);
		try {
			return port.validarShapefile(param);
		} catch (Exception e) {
			logger.error(e.getMessage());
			throw new SGIErrorException(
					"Ocorreu um erro no ShapeFile, favor verificar seu arquivo e tentar novamente.");
		}
	}

	public String recuperarMunicipioWkt(String wkt, Integer codigoProjecao) throws SGIErrorException{
		RecuperarMunicipioWktRequestType param = new RecuperarMunicipioWktRequestType();

		param.setShapeWkt(wkt);
		param.setProjecao(codigoProjecao);
		try {
			return port.recuperarMunicipioWkt(param);
		} catch (Exception e) {
			logger.error(e.getMessage());
			throw new SGIErrorException("Ocorreu um erro ao carregar o município a partir do WKT, favor entrar em contato com o suporte.");
		}
	}

	@SuppressWarnings("rawtypes")
	public List<Integer> pesquisaPontosPorCorposDagua(Integer[] corposDagua, Integer margemErro) throws SGIErrorException{
		PesquisaPontosPorCorposDaguaRequestType param = new PesquisaPontosPorCorposDaguaRequestType();

		//Montando String para envio
		String idBacias = "";
		for(Integer i=0;i<corposDagua.length;i++){
			if(i != 0)
				idBacias += ",";
			idBacias += corposDagua[i];
		}
		param.setId_bacias(idBacias);
		param.setMargemErro(margemErro);

		List<Integer> retorno = new ArrayList<Integer>();

		try {
			SOAPElement result = port.pesquisaPontosPorCorposDagua(param);

			Iterator iterator = result.getChildElements();

			while (iterator.hasNext()) {
				SOAPElement item = (SOAPElement) iterator.next();
                Iterator iteratorItens = item.getChildElements();

                while (iteratorItens.hasNext()) {
                	SOAPElement node = (SOAPElement) iteratorItens.next();
                	if(node.getElementName().getLocalName().equals("id")){
                		retorno.add(Integer.parseInt(node.getValue()));
                	}
                }
			}

		} catch (Exception e) {
			throw new SGIErrorException("Ocorreu um erro ao retornar os Pontos de Interferência relacionados a este Corpo D'água");
		}

		return retorno;
	}

	public Integer[] pesquisaPorWKT(String wkt, Integer codigoProjecao, Integer margemErro) throws SGIErrorException{
		PesquisaPorWKTRequestType param = new PesquisaPorWKTRequestType();

		param.setShapeWkt(wkt);
		param.setProjecao(codigoProjecao);
		param.setMargemErro(margemErro);
		String stringRetorno = "";
		String [] retornos;
		Integer[] retorno = null;

		try {
			stringRetorno = port.pesquisaPorWKT(param);
		} catch (Exception e) {
			throw new SGIErrorException("Ocorreu um erro ao carregar o município a partir do WKT, favor entrar em contato com o suporte.");
		}

		if(!stringRetorno.isEmpty()){
			retornos = stringRetorno.split(";");
			retorno = new Integer[retornos.length];
			for(Integer i=0;i<retornos.length;i++)
				retorno[i] = Integer.parseInt(retornos[i]);
		}
		return retorno;
	}
}