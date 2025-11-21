package br.com.nexen.florestal.util;

import org.apache.log4j.Logger;

/**
 * Esta classe é responsável por fazer a integração do sistema do ÓRGÃO AMBIENTAL com o
 * IBAMA
 * 
 * @author Arilson Brito
 * @version 1.0
 * @see br.gov.ibama.tucunare.projetos.ctf.ws.impl.PessoaImpl
 * 
 */
@SuppressWarnings("unused")
public class XWebServiceIBAMAUtil {

	private static final Logger logger = Logger
			.getLogger(XWebServiceIBAMAUtil.class);
	private static final String END_POINT = "https://tucunare.ibama.gov.br/projetos/ctf/ws/ws_estado.php";

//	/**
//	 * Este médoto é responsável por fazer a conexão com o WebService do IBAMA,
//	 * chamar a função pessoa_consulta e preencher o objeto de retorno da
//	 * função. O objeto de retorno do tipo
//	 * br.gov.ibama.tucunare.projetos.ctf.ws.impl.PessoaImpl, que contem todos
//	 * os dados retornado da função.
//	 * 
//	 * @param numeroCpfCnpj
//	 * @param sitAtividade
//	 * @return br.gov.ibama.tucunare.projetos.ctf.ws.impl.PessoaImpl
//	 * @throws FacadeException
//	 */
//	// public static br.com.nexen.florestal.webservice.binding.Pessoa
//	// conectaPessoaConsultaIBAMA(
//	// String numeroCpfCnpj, String sitAtividade) throws FacadeException {
//	// // URL keyStore = XContext.getXContext().getClass().getClassLoader()
//	// // .getSystemResource("ibama.ks");
//	// // URL keyStore = ClassLoader.getSystemResource("ibama.ks");
//	// String path = "C:\\Siriema\\www\\WEB-INF\\classes\\ibama.ks";
//	//
//	// System.setProperty("javax.net.ssl.trustStore", path);
//	// System.setProperty("javax.net.ssl.keyStore", path);
//	// System.setProperty("javax.net.ssl.keyStorePassword", "siriema");
//	// System.setProperty("javax.net.ssl.algorithm", "RSA");
//	// System.setProperty("javax.net.ssl.keyStoreType", "JKS");
//	// // System.setProperty("java.protocol.handler.pkgs",
//	// // "com.sun.net.ssl.internal.www.protocol");
//	// // Security.addProvider(new com.sun.net.ssl.internal.ssl.Provider());
//	//
//	// br.com.nexen.florestal.webservice.binding.Pessoa pessoa = null;
//	// String atividades = "";
//	// try {
//	//
//	// Stub stub = (Stub) (new WebServiceParaRelaçãoIBAMAComEstadosWSDL_Impl()
//	// .getWebServiceParaRelaçãoIBAMAComEstadosWSDLPort());
//	//
//	// stub._setProperty(javax.xml.rpc.Stub.ENDPOINT_ADDRESS_PROPERTY,
//	// END_POINT);
//	// WebServiceParaRelaçãoIBAMAComEstadosWSDLPortType port =
//	// (WebServiceParaRelaçãoIBAMAComEstadosWSDLPortType) stub;
//	// pessoa = port.pessoa_consulta(numeroCpfCnpj, atividades);
//	//
//	// } catch (RemoteException e) {
//	// logger
//	// .error(
//	// "Não foi possível conectar ao WebService do IBAMA. Serviço indisponível ou permissão de acesso negada. \n",
//	// e);
//	// }
//	// return pessoa;
//	// }
//
////	public static br.com.nexen.florestal.webservice.binding.Pessoa conectaPessoaConsultaIBAMA(
////			String numeroCpfCnpj, String sitAtividade) throws FacadeException {
////
////		String msg = "<soapenv:Envelope xmlns:xsi=\"http://www.w3.org/2001/XMLSchema-instance\" "
////				+ "xmlns:xsd=\"http://www.w3.org/2001/XMLSchema\" "
////				+ "xmlns:soapenv=\"http://schemas.xmlsoap.org/soap/envelope/\" "
////				+ "xmlns:ws=\"http://www.ibama.gov.br/ctf/ws\">"
////				+ "<soapenv:Header/>"
////				+ "<soapenv:Body>"
////				+ "	<ws:pessoa_consulta soapenv:encodingStyle=\"http://schemas.xmlsoap.org/soap/encoding/\">"
////				+ "  <numeroCpfCnpj xsi:type=\"xsd:string\">"+numeroCpfCnpj+"</numeroCpfCnpj>"
////				+ " <sitAtividade xsi:type=\"xsd:string\">"+sitAtividade+"</sitAtividade>"
////				+ " </ws:pessoa_consulta>"
////				+ "</soapenv:Body>"
////				+ "</soapenv:Envelope>";
////
////		logger.debug(msg);
//////		String pathWS = XContext.VariableModule
//////				.getVariableByName("ENDERECO.WS.IBAMA");
////		URL keyStore = XContext.getXContext().getClass().getClassLoader()
////				.getResource(
////						XContext.VariableModule
////								.getVariableByName("PATH.CHAVE.PUBLICA"));
////		File path = new File(keyStore.getFile());
//////		String path = "C:\\Siriema\\www\\WEB-INF\\classes\\ibama.ks";
////		logger.debug("path >>"+path);
////		System.setProperty("javax.net.ssl.trustStore", path.getAbsolutePath());
////		System.setProperty("javax.net.ssl.keyStore", path.getAbsolutePath());
////		System.setProperty("javax.net.ssl.keyStorePassword", "siriema");
////		System.setProperty("javax.net.ssl.algorithm", "RSA");
////		System.setProperty("javax.net.ssl.keyStoreType", "JKS");
////		logger.debug("Conectando ao IBAMA...");
////		try {
////			MessageFactory factory = MessageFactory
////					.newInstance(SOAPConstants.SOAP_1_1_PROTOCOL);
////			
////			SOAPMessage message = null;
////			try {
////				message = factory.createMessage(null, new ByteArrayInputStream(
////						msg.getBytes()));
////				SOAPConnection conn = SOAPConnectionFactory.newInstance()
////						.createConnection();
////				SOAPMessage res = conn.call(message, new URL(END_POINT));
////				ByteArrayOutputStream out = new ByteArrayOutputStream();
////				res.writeTo(out);
////				logger.debug("Retorno do IBAMA" + out);
////			} catch (IOException e) {
////				logger.error("Ocorreu uma exceção de I/O",e);
////				e.printStackTrace();
////			}
////		} catch (SOAPException e) {
////			logger.error("Ocorreu uma exceção no protocolo SOAP",e);
////			e.printStackTrace();
////		} catch (Exception e){
////			logger.error(e);
////			e.printStackTrace();
////		}
////		return null;
////	}
////
//	/**
//	 * Este método é responsável por retornar a regularidade da pessoa retornada
//	 * na consulta a função pessoa_consulta do WS do IBAMA.
//	 * 
//	 * @param pessoaWS
//	 * @return br.gov.ibama.tucunare.projetos.ctf.ws.impl.RegularidadeImpl
//	 * @throws Exception
//	 */
//	public static br.com.nexen.florestal.webservice.binding.Regularidade getRegularidadePessoaIBAMA(
//			br.com.nexen.florestal.webservice.binding.Pessoa pessoaWS)
//			throws Exception {
//		br.com.nexen.florestal.webservice.binding.Regularidade regularidade = null;
//		try {
//			regularidade = pessoaWS.getRegularidade();
//		} catch (Exception e) {
//			logger.debug("ERRO AO RECUPERAR A REGULARIDADE DA PESSOA!");
//			e.printStackTrace();
//		}
//		return regularidade;
//	}
//
//	/**
//	 * Este método é responsável por retornar as iregularidades da pessoa
//	 * retornada na consulta a função pessoa_consulta do WS do IBAMA.
//	 * 
//	 * @param pessoaWS
//	 * @return List<br.com.nexen.florestal.webservice.IrregularidadeWS>
//	 * @throws Exception
//	 */
//	public static List<br.com.nexen.florestal.webservice.binding.IrregularidadeArray> getIrregularidadePessoaIBAMA(
//			br.com.nexen.florestal.webservice.binding.Pessoa pessoaWS)
//			throws Exception {
//		List<br.com.nexen.florestal.webservice.binding.IrregularidadeArray> irregularidades = new ArrayList<br.com.nexen.florestal.webservice.binding.IrregularidadeArray>();
//		br.com.nexen.florestal.webservice.binding.Regularidade regularidade = pessoaWS
//				.getRegularidade();
//
//		if (regularidade.getIndicativoRegularidade().equalsIgnoreCase("N")) {
//
//			Collections.addAll(irregularidades, regularidade
//					.getListaIrregularidades());
//		}
//		return irregularidades;
//	}
//
//	/**
//	 * Este método é respoável por retornar uma coleção das atividades da pessoa
//	 * retornada na consulta a função pessoa_consulta do WS do IBAMA
//	 * 
//	 * @param pessoaWS
//	 * @return List<br.com.nexen.florestal.webservice.AtividadeIbamaWS>
//	 * @throws Exception
//	 */
//	public static List<br.com.nexen.florestal.webservice.binding.AtividadeArray> getAtividadesPPPessoaIBAMA(
//			br.com.nexen.florestal.webservice.binding.Pessoa pessoaWS)
//			throws Exception {
//
//		/**
//		 * RECUPERA O ARRAY DE Atividades
//		 */
//		List<br.com.nexen.florestal.webservice.binding.AtividadeArray> atividades = new ArrayList<br.com.nexen.florestal.webservice.binding.AtividadeArray>();
//		Collections.addAll(atividades, pessoaWS.getAtividade());
//		return atividades;
//	}
//
//	/**
//	 * Este método é responsável por retornar uma coleção dos portes da pessoa
//	 * retornada na consulta a função pessoa_consulta do WS do IBAMA
//	 * 
//	 * @param pessoaWS
//	 * @return List<br.com.nexen.florestal.webservice.PorteWS>
//	 * @throws Exception
//	 */
//	public static List<PorteArray> getPortesPessoaIBAMA(
//			br.com.nexen.florestal.webservice.binding.Pessoa pessoaWS)
//			throws Exception {
//
//		/**
//		 * RECUPERA O ARRAY DE PORTES DA PESSOA
//		 */
//		List<PorteArray> porteList = new ArrayList<PorteArray>();
//		Collections.addAll(porteList, pessoaWS.getPorte());
//		return porteList;
//	}
//
//	/**
//	 * Este método é responsável por retornar o número de cadastro no CTF da
//	 * pessoa retornada na consulta a função pessoa_consulta do WS do IBAMA
//	 * 
//	 * @param pessoaWS
//	 * @return Integer
//	 * @throws Exception
//	 */
//	public static Integer getNumeroCTFPessoaIBAMA(
//			br.com.nexen.florestal.webservice.binding.Pessoa pessoaWS)
//			throws Exception {
//		Integer numeroCTF = null;
//		try {
//			numeroCTF = pessoaWS.getNumeroCadastro();
//			logger.debug("Numero do CTF: " + numeroCTF);
//		} catch (Exception e) {
//			logger.debug("ERRO AO RECUPERAR O NÚMERO DO CTF DA PESSOA!");
//			e.printStackTrace();
//			throw new FacadeException(e.getMessage());
//		}
//		return numeroCTF;
//	}
//
//	/**
//	 * Este método é responsável por fazer a atualização dos dados da pessoa no
//	 * sistema do ÓRGÃO AMBIENTAL de acordo com os dados retornados na consulta a função
//	 * pessoa_consulta do WS do IBAMA.
//	 * 
//	 * @param numeroCpfCnpj
//	 * @param broker
//	 * @throws Exception
//	 */
//	public static void atualizaDados(String numeroCpfCnpj, EntityManager broker)
//			throws Exception {
//		try {
//			br.com.nexen.florestal.webservice.binding.Pessoa pessoaWS = conectaPessoaConsultaIBAMA(
//					numeroCpfCnpj, "NC");
//
//			Pessoa pessoa = Pessoa.getPessoaByIdentificacao(numeroCpfCnpj);
//			pessoa = broker.merge(pessoa);
//			PessoaJuridica pessoaJuridica = null;
//			Cte cte = pessoa.getCte();
//			logger.debug("RECUPEROU O CTE");
//
//			if (pessoa.getTipo().equals(Pessoa.JURIDICA)) {
//				pessoaJuridica = (PessoaJuridica) pessoa;
//			}
//
//			/**
//			 * Atualiza o número do CTF da pessoa
//			 */
//			Integer numeroCTF = getNumeroCTFPessoaIBAMA(pessoaWS);
//			if (numeroCTF != null) {
//				cte.setNumeroCTF(numeroCTF.toString());
//			}
//			logger.debug("Numero do CTF: " + numeroCTF.toString());
//
//			// /**
//			// * Atualiza o endereço
//			// */
//			// EnderecoImpl endereco = getEnderecoPessoaIBAMA(pessoaWS);
//			// if (endereco != null) {
//			// pessoa.atualizaEndereco(endereco);
//			// broker.store(pessoa);
//			// logger.debug("Endereco: " + endereco.getMunicipio()
//			// + ", " + endereco.getBairro() + ", "
//			// + endereco.getNumFone());
//			// }
//
//			/**
//			 * Atualiza os Portes
//			 */
//
//			if (pessoaJuridica != null) {
//				List<PorteArray> portes = getPortesPessoaIBAMA(pessoaWS);
//				if (portes != null && !portes.isEmpty()) {
//
//					// Apaga todos os portes associados
//					pessoaJuridica.removePortes(broker);
////					TODO Adicionar codigo do Webservice do IBAMA apos integracao
////					for (Iterator<br.com.nexen.florestal.webservice.binding.PorteArray> iter = portes
////							.iterator(); iter.hasNext();) {
////						br.com.nexen.florestal.webservice.binding.PorteArray porteWS = iter
////								.next();
////						// Definição da relação das atividades potencialmente
////						// poluidoras com o CTE
////						PessoaJuridicaPorte pessoaJuridicaPorte = pessoaJuridica
////								.adicionaPorteWS(porteWS);
////						broker.persist(pessoaJuridicaPorte);
////						logger.debug("Porte de " + porteWS.getAno_financeiro()
////								+ ": " + porteWS.getDescricao_porte());
////					}
//				} else {
//					logger.debug("Nenhum porte foi retornado");
//				}
//			}
//
//			/**
//			 * Atualiza as Atividades
//			 */
//
//			// Apaga todas as atividades associadas
//			cte.removeAtividades(broker);
//
//			// Associa as atividades retornadas ao CTE
////			TODO Adicionar codigo do WebService do IBAMA
////			List<br.com.nexen.florestal.webservice.binding.Atividade> atividades = getAtividadesPPPessoaIBAMA(pessoaWS);
////			if (atividades != null && !atividades.isEmpty()) {
////				logger.debug("TOTAL DE ATIVIDADES RETORNADAS = [ "
////						+ atividades.size() + " ]");
////				for (Iterator<br.com.nexen.florestal.webservice.binding.Atividade> iter = atividades
////						.iterator(); iter.hasNext();) {
////					br.com.nexen.florestal.webservice.binding.Atividade atividadeIbamaWS = iter
////							.next();
////
////					// Definição da relação das atividades potencialmente
////					// poluidoras
////					// com o CTE
////					CteAtividadePotencialmentePoluidora cteAtividadePotencialmentePoluidora = cte
////							.adicionaAtividadeWS(atividadeIbamaWS, broker);
////					broker.persist(cteAtividadePotencialmentePoluidora);
////					logger.debug("Atividade: "
////							+ atividadeIbamaWS.getCodigoCategoria() + "."
////							+ atividadeIbamaWS.getCodigoDescricao());
////				}
////			}
//
//			Date dataAtualizacao = new Date();
//			cte.setDataUltimaAtualizacao(dataAtualizacao);
//
//			broker.persist(cte);
//		} catch (Exception e) {
//			logger.error("ERRO AO ATUALIZAR OS DADOS DA PESSOA!", e);
//			throw new FacadeException(e.getMessage());
//		}
//	}
//
//	/**
//	 * Este método é responsável por verificar a regularidade da pessoa junto ao
//	 * IBAMA
//	 * 
//	 * @param numeroCpfCnpj
//	 * @return boolean
//	 * @throws Exception
//	 */
//	public static Boolean isRegularIBAMA(
//			br.com.nexen.florestal.webservice.binding.Pessoa pessoaWS)
//			throws Exception {
//		boolean regular = false;
//		try {
//			br.com.nexen.florestal.webservice.binding.Regularidade regularidade = getRegularidadePessoaIBAMA(pessoaWS);
//			if (regularidade.getIndicativoRegularidade().equalsIgnoreCase("N")) {
//				regular = false;
//			} else {
//				regular = true;
//			}
//		} catch (Exception e) {
//			logger.debug("ERRO AO VERIFICAR A REGULARIDADE DA PESSOA!");
//			e.printStackTrace();
//			throw new FacadeException(e.getMessage());
//		}
//		return regular;
//	}
}
