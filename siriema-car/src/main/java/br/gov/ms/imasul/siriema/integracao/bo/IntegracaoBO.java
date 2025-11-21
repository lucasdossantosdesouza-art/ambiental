package br.gov.ms.imasul.siriema.integracao.bo;

import java.io.File;
import java.io.Serializable;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Date;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

import javax.ejb.TransactionAttribute;
import javax.ejb.TransactionAttributeType;
import javax.inject.Named;
import javax.naming.InitialContext;
import javax.persistence.EntityManager;
import javax.servlet.http.HttpServletResponse;

import org.apache.commons.lang.StringUtils;
import org.apache.http.HttpHost;
import org.apache.http.HttpResponse;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.entity.mime.MultipartEntityBuilder;
import org.apache.http.entity.mime.content.FileBody;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClients;
import org.apache.http.message.BasicHeader;
import org.apache.http.util.EntityUtils;
import org.apache.log4j.Logger;
import org.codehaus.jackson.annotate.JsonAutoDetect.Visibility;
import org.codehaus.jackson.annotate.JsonMethod;
import org.codehaus.jackson.map.DeserializationConfig;
import org.codehaus.jackson.map.ObjectMapper;
import org.codehaus.jettison.json.JSONObject;

import br.com.nexen.xfweb.mail.XMail;
import br.com.nexen.xfweb.util.XContext;
import br.gov.ms.imasul.siriema.bo.ICarBO;
import br.gov.ms.imasul.siriema.domain.SituacaoCar;
import br.gov.ms.imasul.siriema.domain.SituacaoPendencia;
import br.gov.ms.imasul.siriema.domain.TipoPendenciaProcessoAdministrativo;
import br.gov.ms.imasul.siriema.entity.CAR;
import br.gov.ms.imasul.siriema.entity.FalhaIntegracaoSICAR;
import br.gov.ms.imasul.siriema.entity.Imovel;
import br.gov.ms.imasul.siriema.entity.Pessoa;
import br.gov.ms.imasul.siriema.entity.PessoaFisica;
import br.gov.ms.imasul.siriema.entity.ProcessoAdministrativoParticipe;
import br.gov.ms.imasul.siriema.entity.ProcessoAdministrativoPendencia;
import br.gov.ms.imasul.siriema.entity.RetornoSicar;
import br.gov.ms.imasul.siriema.integracao.wrapper.CadastranteWrapper;
import br.gov.ms.imasul.siriema.integracao.wrapper.DocumentoWrapper;
import br.gov.ms.imasul.siriema.integracao.wrapper.DynamicProxyRoutePlanner;
import br.gov.ms.imasul.siriema.integracao.wrapper.EnderecoCorrespondenciaWrapper;
import br.gov.ms.imasul.siriema.integracao.wrapper.GeoWrapper;
import br.gov.ms.imasul.siriema.integracao.wrapper.ImovelWrapper;
import br.gov.ms.imasul.siriema.integracao.wrapper.InformacaoWrapper;
import br.gov.ms.imasul.siriema.integracao.wrapper.IntegracaoSicarWrapper;
import br.gov.ms.imasul.siriema.integracao.wrapper.OrigemWrapper;
import br.gov.ms.imasul.siriema.integracao.wrapper.PropPossConcWrapper;
import br.gov.ms.imasul.siriema.integracao.wrapper.SicarRetornoWrapper;
import br.gov.ms.imasul.siriema.integracao.wrapper.enums.SituacaoCarEnum;
import br.gov.ms.imasul.siriema.integracao.wrapper.enums.TipoImovelEnum;
import br.gov.ms.imasul.siriema.mail.MailSenderUtil;
import br.gov.ms.imasul.siriema.util.DateUtil;
import br.gov.ms.sgi.crud.entity.IBaseEntity;
import br.gov.ms.sgi.crud.exception.SGIErrorException;

@Named
public class IntegracaoBO implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private static final String HTTP_RESPONSE = "HTTP_RESPONSE";
	private static final String CLOSEABLE_HTTP_CLIENT = "CLOSEABLE_HTTP_CLIENT";
	
	private static final Integer PROXY = 0;
	private static final Integer PROXY_PORT = 1;
	private static final Integer URL_SICAR_SINCRONIZACAO = 2;
	private static final Integer TOKEN = 3;
	private static final Integer KEY_TOKEN = 4;
	private static final Integer URL_SICAR = 5;
	
	public static final String SIMPLE_DATE_FORMAT = "dd/MM/yyyy";
	
	public static final String DEFAULT_DATETIME_FORMAT = "dd/MM/yyyy HH:mm:ss";
	
	private static Logger logger = Logger.getRootLogger();

	private final static String CARBO_JNDI_PATH = "java:app/siriema-car/CarBO!br.gov.ms.imasul.siriema.bo.ICarBO";
	
	private static ICarBO carBO;
	
	static {
		try {
			carBO = (ICarBO) new InitialContext().lookup(CARBO_JNDI_PATH);
		} catch (Exception e) {
				e.printStackTrace();
		}
	}
	
	public IntegracaoBO() {
		
	}
	
	 public void integracaoSicar(EntityManager em, String pathTempZip){
		
		PropPossConcBO propPossConcWrapperBO = new PropPossConcBO();
		InformacaoBO informacaoBO = new InformacaoBO(carBO);
		GeoBO geoBO = new GeoBO(carBO);
		
		List<CAR> list = getCARs(em);
		
		for (CAR car : list) {
			boolean erro = false;
			StringBuilder messageErrBuilder = null;
			try {
				OrigemWrapper origem = getOrigemWrapper(car);
				CadastranteWrapper cadastrante = getCadastranteWrapper(car);
				ImovelWrapper imovel = getImovelWrapper(car);
				Map<DocumentoWrapper, List<PropPossConcWrapper>> map = propPossConcWrapperBO.getListPropPossConc(car);
				List<PropPossConcWrapper> propPossConcWrappers = new ArrayList<PropPossConcWrapper>();
				List<DocumentoWrapper> documentoWrappers = new ArrayList<DocumentoWrapper>();
				for(DocumentoWrapper documentoWrapper : map.keySet()){
					documentoWrappers.add(documentoWrapper);
					propPossConcWrappers.addAll(map.get(documentoWrapper));
				}
				List<InformacaoWrapper> listInformacaoWrapper = informacaoBO.getListInformacaoWrapper(car);
				List<GeoWrapper> listGeoWrappers = geoBO.getListGeoWrappers(car);
				
				IntegracaoSicarWrapper wrapper = new IntegracaoSicarWrapper(1.3, origem, cadastrante, imovel, propPossConcWrappers, documentoWrappers, listInformacaoWrapper, listGeoWrappers);
				wrapper.getZipFileWithJson(pathTempZip, car.getNumero());
				saveRetornoSicar(em, wrapper, car, pathTempZip);
				deleteFalhaIntegracaoSICARFromCAR(em, car);
				em.flush();
			} catch (Exception e) {
				erro = true;
				messageErrBuilder = new StringBuilder();
				messageErrBuilder.append("[CAR: ")
				.append(car.getNumero())
				.append("]")
				.append("Erro: ")
				.append(e.toString())
				.append(". MENSAGE: ")
				.append(e.getMessage());
			}
			
			if(erro){
				saveMessageErro(em, car, messageErrBuilder);
			}
		}
	}

	private void deleteFalhaIntegracaoSICARFromCAR(EntityManager em, CAR car) {
		em.createQuery("Delete From FalhaIntegracaoSICAR f Where f.cAR = :car").setParameter("car", car).executeUpdate();
	}
	 
	@TransactionAttribute(TransactionAttributeType.REQUIRES_NEW) 
	private void saveMessageErro(EntityManager em, CAR car,
			StringBuilder messageErrBuilder) {
		FalhaIntegracaoSICAR falhaIntegracaoSICAR = getFalhaIntegracaoSICAR(em, car);
		falhaIntegracaoSICAR.setMensagemDeErro(messageErrBuilder.toString());
		save(em, falhaIntegracaoSICAR);
	}

	private FalhaIntegracaoSICAR getFalhaIntegracaoSICAR(EntityManager em, CAR car) {
		FalhaIntegracaoSICAR falhaIntegracaoSICAR = null;
		try {
			falhaIntegracaoSICAR = (FalhaIntegracaoSICAR) em
					.createNamedQuery("FalhaIntegracaoSICAR.findAllByCAR")
					.setParameter("cAR", car).getSingleResult();
		} catch (Exception e) {
			falhaIntegracaoSICAR = null;
		}
		if(falhaIntegracaoSICAR == null){
			falhaIntegracaoSICAR = new FalhaIntegracaoSICAR(car);
		}
		return falhaIntegracaoSICAR;
	}
	
	
	
	private ImovelWrapper getImovelWrapper(CAR car) {
		ImovelWrapper imovelWrapper = new ImovelWrapper();
		imovelWrapper.setIdPai(null);
		
		Imovel imovel = car.getImovel();
		
		imovelWrapper.setTipo(TipoImovelEnum.getTipoImovelEnumByCAR(imovel));
		if(imovelWrapper.getTipo().equals(TipoImovelEnum.AST)){
			imovelWrapper.setFracaoIdeal(imovel.getFracaoIdealMediaImovel().intValue());
			imovelWrapper.setCodigoProjetoAssentamento(imovel.getCodigoProjetoAssentamento());
			imovelWrapper.setDataCriacaoAssentamento(DateUtil.format(imovel.getDataCriacaoAssentamento(), SIMPLE_DATE_FORMAT));
		}
		imovelWrapper.setNome(car.getImovel().getNome());
		imovelWrapper.setCodigoMunicipio(Integer.valueOf(imovel.getMunicipio().getCodigoIBGE()));
		imovelWrapper.setCep(null);
		imovelWrapper.setDescricaoAcesso(imovel.getRoteiroAcesso());
		imovelWrapper.setZonaLocalizacao(imovel.getTipo().toString());
		imovelWrapper.setTelefone(null);
		imovelWrapper.setEmail(null);
		imovelWrapper.setModulosFiscais(imovel.getQuantidadeModuloFiscal());
		imovelWrapper.setEnderecoCorrespondencia(getEnderecoWrapperByPessoa(car.getPessoaCadastrante()));
		
		if(imovelWrapper.getEnderecoCorrespondencia().getCodigoMunicipio() == null){
			imovelWrapper.getEnderecoCorrespondencia().setCodigoMunicipio(Integer.valueOf(imovel.getMunicipio().getCodigoIBGE()));
		}
		
		return imovelWrapper;
	}

	private OrigemWrapper getOrigemWrapper(CAR car) {
		String numeroCAR = car.getNumero();
		List<CAR> carsRetificados = carBO.getCarsRetificado(car);
		if(!carsRetificados.isEmpty()){
			numeroCAR = carsRetificados.get(carsRetificados.size() - 1).getNumero();
		}
		
		return new OrigemWrapper(numeroCAR, DateUtil.format(car.getDataInicio() == null ? car.getDataCriacao() : car.getDataInicio(), DEFAULT_DATETIME_FORMAT), SituacaoCarEnum.IN);
	}
	
	private CadastranteWrapper getCadastranteWrapper(CAR car) {
		PessoaFisica cadastranteCAR = car.getPessoaCadastrante().<PessoaFisica>self();
		CadastranteWrapper cadastrante = new CadastranteWrapper();
		cadastrante.setCpf(removeMasks(cadastranteCAR.getCpf()));
		cadastrante.setDataNascimento(getDataNascimento(cadastranteCAR));
		cadastrante.setNome(cadastranteCAR.getNome());
		cadastrante.setNomeMae(getNomeMae(cadastranteCAR));
		return cadastrante;
	}

	public static String getDataNascimento(PessoaFisica cadastranteCAR) {
		return (cadastranteCAR.getDataNascimento() == null) ? "01/01/1900" : DateUtil.format(cadastranteCAR.getDataNascimento(), SIMPLE_DATE_FORMAT);
	}

	public String getNomeMae(PessoaFisica cadastranteCAR) {
		return cadastranteCAR.getFiliacaoMae() != null ? cadastranteCAR.getFiliacaoMae() : "Nao informado";
	}
	
	private EnderecoCorrespondenciaWrapper getEnderecoWrapperByPessoa(
			Pessoa pessoaCadastrante) {
		EnderecoCorrespondenciaWrapper enderecoWrapper = new EnderecoCorrespondenciaWrapper();
		String endereco = pessoaCadastrante.getEndereco();
		if(endereco.length() > 100){
			enderecoWrapper.setLogradouro(endereco.substring(0, 100));
			enderecoWrapper.setComplemento(endereco.substring(100, endereco.length()).toString());
		}else{
			enderecoWrapper.setLogradouro(endereco);
		}
		String cep = removeMasks(pessoaCadastrante.getCep());
		cep = cep != null ? cep : "00000000";
		enderecoWrapper.setCep(cep);
		Integer codigoIBGE = pessoaCadastrante.<PessoaFisica>self().getMunicipio().getCodigoIBGE() != null ? Integer.valueOf(pessoaCadastrante.<PessoaFisica>self().getMunicipio().getCodigoIBGE()) : null;
		enderecoWrapper.setCodigoMunicipio(codigoIBGE);
		return enderecoWrapper;
	}

	@SuppressWarnings("unchecked")
	private List<CAR> getCARs(EntityManager em) {
		return em.createQuery("Select c From CAR c "
							+ " Where c.ativo = true And c.situacaoCar In :situacoes "
								+ "	AND NOT EXISTS("
													+ " Select pr "
													+ " From PradeCar pr "
													+ "	Where pr.cAR = c"
												+ " ) "
								+ " AND NOT EXISTS("
												+ "	Select dpi "
												+ "	From DocumentoPropriedadeImovel dpi "
												+ "	Where dpi.cAR = c And dpi.relacaoPosse.tipo = br.gov.ms.imasul.siriema.domain.TipoRelacaoPosse.POSSE"
											+ ") "
							+ " AND NOT EXISTS("
											+ "	Select tac "
											+ "	From TermoAjusteConduta tac "
											+ "	Where tac = c.termoAjusteConduta And tac.dataEncerramento Is null AND tac.dataAssinatura Is null And tac.orgao Is null"
										+ ") "
							+ " AND NOT EXISTS("
											+ " Select p "
											+ " From ProcessoAdministrativoPendencia p "
											+ " Where p.processoAdministrativo = c And p.tipo = br.gov.ms.imasul.siriema.domain.TipoPendenciaProcessoAdministrativo.INTEGRACAO"
							+ " )"				
							+ "	AND ((NOT EXISTS("
													+ " Select s  "
													+ " From RetornoSicar s"
													+ " Where s.cAR = c"
												+ ")"
										+ " ) "
									+ " ) "
							+ " ORDER BY c.dataInicio ASC")
							.setParameter("situacoes", EnumSet.of(SituacaoCar.INSCRITO, SituacaoCar.APROVADO))
							.setMaxResults(150)
							.getResultList();
	}

	private void saveRetornoSicar(EntityManager em, IntegracaoSicarWrapper integracao, CAR car, String pathTempZip) throws Exception{
		Map<Integer, Object> param = buildParam(em);
		
		SicarRetornoWrapper retornoWrapper = getSicarRetorno(param, integracao.getZipFileWithJson(pathTempZip, car.getNumero()));
		
		if(retornoWrapper.getCodigoResposta() == HttpServletResponse.SC_BAD_GATEWAY){
			return;
		}
		
		RetornoSicar retorno = getRetornoSicarFromCAR(em, car, retornoWrapper);
		
		boolean enviaEmailPendencia = false;
		
		if(retornoWrapper.getCodigoResposta() == HttpServletResponse.SC_OK){
			retorno.setSuccess(true);
			setReciboCarNacional(em, car, param, retorno);
		}else if(retornoWrapper.getCodigoResposta() == HttpServletResponse.SC_BAD_REQUEST){
			retorno.setSuccess(false);
			for(int i = 0; i < retornoWrapper.getMensagensResposta().size() ; i++){
				if(i==0 && retornoWrapper.getMensagensResposta().size() > 1){
					continue;
				}
				String erro = retornoWrapper.getMensagensResposta().get(i);
				erro = new String(erro.getBytes(Charset.forName("UTF-8")), Charset.forName("UTF-8"));
				if(erro != null && erro.contains("Objeto")){
					erro = erro.replace("Objeto ", "");
					char first = Character.toUpperCase(erro.charAt(0));
					erro = first + erro.substring(1);
				}
				
				ProcessoAdministrativoPendencia pendencia = new ProcessoAdministrativoPendencia();
				pendencia.setTitulo("Informação Não segue o padrão estabelecido para a integração com o Sicar");
				pendencia.setTipo(TipoPendenciaProcessoAdministrativo.INTEGRACAO);
				pendencia.setDescricao(erro+" Por esse motivo, seu CAR encontra-se Pendente e é necessário que resolva essa pendência para podermos dar prosseguimento na sua análise.");
				pendencia.setSituacao(SituacaoPendencia.ABERTA);
				pendencia.setDataCriacao(new Date());
				pendencia.setProcessoAdministrativo(car);
				if(!pendencia.getDescricao().contains("Foi encontrada sobreposição de 100,00% com outro imóvel já inscrito no CAR que possui os mesmos documentos (CPF e/ou CNPJ)")){
					save(em, pendencia);
				}
				enviaEmailPendencia = true;
			}
		}else if(retornoWrapper.getCodigoResposta() == HttpServletResponse.SC_INTERNAL_SERVER_ERROR){
			retorno.setSuccess(false);
			retorno.setCountFail(1);
			if(retorno.getCountFail() >= 5){
				ProcessoAdministrativoPendencia pendencia = new ProcessoAdministrativoPendencia();
				pendencia.setTitulo("Falha na integração com o SICAR");
				pendencia.setTipo(TipoPendenciaProcessoAdministrativo.INTEGRACAO);
				pendencia.setDescricao("Falha na integração com o SICAR. Por esse motivo, seu CAR encontra-se Pendente e é necessário que resolva essa pendência para podermos dar prosseguimento na sua análise.");
				pendencia.setSituacao(SituacaoPendencia.ABERTA);
				pendencia.setDataCriacao(new Date());
				pendencia.setProcessoAdministrativo(car);
				save(em, pendencia);
				enviaEmailPendencia = true;
			}
		}
		
		if(enviaEmailPendencia){
			enviaEmailsParticipes(car.getProcessoAdministrativoParticipes(), "car/templates/avisoerrosincronizacaosicar.html");
		}
		
		save(em, retorno);
	}

	private RetornoSicar getRetornoSicarFromCAR(EntityManager em, CAR car,
			SicarRetornoWrapper retornoWrapper) {
	
		RetornoSicar retornoSicar = null;
		try {
			retornoSicar = (RetornoSicar) em.createNamedQuery("RetornoSicar.findAllByCAR").setParameter("cAR", car).getSingleResult();
		} catch (Exception e) {
			retornoSicar = new RetornoSicar(retornoWrapper.getCodigoImovelComMascara(), retornoWrapper.getUrlReciboInscricao(), car);
		}
		return retornoSicar;
	}
	
	/**
	 * 
	 * @param em EntityManager
	 * @param car CAR
	 * @param param Map<Integer, Object> se n\E3o for passado o m\E9todo construir\E1 um localmente
	 * @param retorno Objeto populado a partir do retorno do SICAR
	 * @throws Exception
	 */
	public void setReciboCarNacional(EntityManager em, CAR car,
			Map<Integer, Object> param, RetornoSicar retorno) throws Exception {
		
		if (param == null) {
			param = buildParam(em);
		}
		
		String reciboSICAR = getReciboSicar(retorno.getUrlReciboInscricao(), param);
		
		logger.debug("URL do Recibo do SICAR ["+reciboSICAR+"]");
		
		car.setDataRetornoSicar(null);
		car.setReciboCarNacional(null);
		
		if(StringUtils.isNotEmpty(reciboSICAR)){
			car.setReciboCarNacional(param.get(URL_SICAR)+reciboSICAR);
			car.setDataRetornoSicar(new Date());
		}
		car = save(em, car);
	}
	
	private void enviaEmailsParticipes(List<ProcessoAdministrativoParticipe> participes, String path) throws Exception {
		for(ProcessoAdministrativoParticipe p: participes){
			try {
				enviarEmail(p.getPessoa(), p.getProcessoAdministrativo().<CAR>self(), path);
			} catch (Exception e) {
				throw new Exception("Ocorreu um erro ao enviar email para o participe: "+p.getPessoa().getNomePessoa()+" . Erro na classe "+getClass().getSimpleName()+":"+Thread.currentThread().getStackTrace()[2].getLineNumber());
			}
		}
	}

	public static Map<Integer, Object> buildParam(EntityManager em) {
		
		Map<Integer, Object> params = new TreeMap<Integer, Object>();
		params.put(PROXY, "proxy.sgi.ms.gov.br");
		params.put(PROXY_PORT, 8080);
		params.put(URL_SICAR_SINCRONIZACAO, XContext.VariableModule.getVariableByName("SICAR.URL.SINCRONIA"));
        params.put(URL_SICAR, XContext.VariableModule.getVariableByName("SICAR.URL"));
		params.put(TOKEN, "TOKEN");
		params.put(KEY_TOKEN, XContext.VariableModule.getVariableByName("SICAR.TOKEN"));
		
		return params;
	}

	private Map<String, Object> executePost(Map<Integer, Object> param, File fileToSend) throws Exception{
		Map<String, Object> map = new TreeMap<String, Object>();
		
		DynamicProxyRoutePlanner routePlanner = getProxy(param);
		
		CloseableHttpClient closeableHttpClient = HttpClients.custom().setRoutePlanner(routePlanner).build();
		HttpPost postRequest = new HttpPost((String)param.get(URL_SICAR_SINCRONIZACAO));
		
		MultipartEntityBuilder entity = MultipartEntityBuilder.create();
		
		logger.debug("Enviando arquivo ["+fileToSend.getName()+"]");
		
		entity.addPart("fileUpload", new FileBody(fileToSend));
		
		postRequest.setEntity(entity.build());
		
		postRequest.setHeader(new BasicHeader((String)param.get(TOKEN), (String)param.get(KEY_TOKEN)));
		
		HttpResponse httpResponse = closeableHttpClient.execute(postRequest);
		
		logger.debug("Arquivo ["+fileToSend.getName()+"] enviado com sucesso.");
		
		map.put(HTTP_RESPONSE, httpResponse);
		map.put(CLOSEABLE_HTTP_CLIENT, closeableHttpClient);
		
		return map;
	}

	private DynamicProxyRoutePlanner getProxy(Map<Integer, Object> param) {
		HttpHost proxy = new HttpHost((String)param.get(PROXY), (Integer)param.get(PROXY_PORT));
		
		DynamicProxyRoutePlanner routePlanner = new DynamicProxyRoutePlanner(proxy);
		return routePlanner;
	}
	
	private String getReciboSicar(String url, Map<Integer, Object> param) throws Exception{
		HttpGet httpGet = new HttpGet(url);
		
		DynamicProxyRoutePlanner routePlanner = getProxy(param);
		
		CloseableHttpClient client = HttpClients.custom().setRoutePlanner(routePlanner).build();
		
		HttpResponse response = client.execute(httpGet);
		
		if(response.getStatusLine().getStatusCode() == HttpServletResponse.SC_OK){
			String json =  new String(EntityUtils.toByteArray(response.getEntity()));
			return new JSONObject(json).getString("dados");
		}
		
		return null;
	}
	
	private SicarRetornoWrapper getSicarRetorno(Map<Integer, Object> param, File fileToSend) throws Exception{
		
		
		Map<String, Object> map = executePost(param, fileToSend);
		
		ObjectMapper mapper = new ObjectMapper().setVisibility(JsonMethod.FIELD, Visibility.ANY);
		mapper.configure(DeserializationConfig.Feature.FAIL_ON_UNKNOWN_PROPERTIES, false);
		
		String content = new String(EntityUtils.toByteArray(((HttpResponse) map.get(HTTP_RESPONSE)).getEntity()));
		
		logger.debug("JSON resposta["+content+"]");
		
		((CloseableHttpClient) map.get(CLOSEABLE_HTTP_CLIENT)).close();
		
		return mapper.readValue(content, SicarRetornoWrapper.class);
	}
	
	private void enviarEmail(Pessoa pessoa, CAR model, String path) throws Exception {
		if(pessoa == null){
			throw new Exception("Pessoa Não encontrada!");
		}
		
		if(pessoa.getEmail() == null || pessoa.getEmail().isEmpty()){
			throw new Exception("E-mail Não encontrado!");
		}
		try{
			MailSenderUtil mail = new MailSenderUtil("", "");
			
			String messageTemplate = mail.templateFromFile(path);

			Map<String, Object> map = new HashMap<String, Object>();
			map.put("PESSOA.NOME", pessoa.getNomePessoa());
			map.put("CAR.NUMERO", model.getNumero().toString());
			map.put("PESSOA.EMAIL", pessoa.getEmail());
			map.put("SERVER.HOST", mail.getHostName());

			// Prepara o texto e template do e-mail
			String messageBody = XMail.transformMailTemplate(messageTemplate,map);
			
			mail.addEmail(pessoa.getEmail());
			mail.setSubject("ÓRGÃO AMBIENTAL::CAR - Integração com o SICAR(Sistema Nacional de Cadastro Ambiental Rural).");
			mail.setMessage(messageBody);
			mail.send();
		}catch (Exception e) {
			e.printStackTrace();
			throw new SGIErrorException("Não foi possível enviar o e-mail de confirmação. Favor contatar o administrador do sistema.");
		}
	}
	
	public <T extends IBaseEntity> T save(EntityManager em, T model){
		if(model != null && model.isPersistent()){
			model = em.merge(model);
		}else{
			em.persist(model);
		}
		return model;
	}
	
	public String removeMasks(String number){
		if(number == null){
			return null;
		}
		return number.replaceAll("[^0-9]", "");
	}
}