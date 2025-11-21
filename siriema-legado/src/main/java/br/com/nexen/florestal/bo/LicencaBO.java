package br.com.nexen.florestal.bo;

import java.lang.reflect.InvocationTargetException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

import javax.persistence.EntityManager;

import org.apache.commons.beanutils.MethodUtils;
import org.apache.log4j.Logger;

import br.com.nexen.florestal.model.BlocoDetalhamento;
import br.com.nexen.florestal.model.CartorioImovel;
import br.com.nexen.florestal.model.CondicionanteEspecifica;
import br.com.nexen.florestal.model.CondicionanteGeral;
import br.com.nexen.florestal.model.Empreendimento;
import br.com.nexen.florestal.model.Imovel;
import br.com.nexen.florestal.model.Licenca;
import br.com.nexen.florestal.model.LicencaCondicionanteGeral;
import br.com.nexen.florestal.model.Processo;
import br.com.nexen.florestal.model.TipoEmpreendimento;
import br.com.nexen.florestal.model.TipoProcessoTipoEmpreendimento;
import br.com.nexen.florestal.model.TipoProcessoTipoEmpreendimentoCondicionanteGeral;
import br.com.nexen.florestal.util.BeanUtil;
import br.com.nexen.xfweb.exception.FacadeErrorException;
import br.com.nexen.xfweb.exception.FacadeException;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.exception.FacadeWarnException;
import br.com.nexen.xfweb.facade.XFacadeContext;
import br.com.nexen.xfweb.model.Report;
import br.com.nexen.xfweb.model.Sequence;
import br.com.nexen.xfweb.util.SecurityUtil;
import br.com.nexen.xfweb.util.Validator;
import br.com.nexen.xfweb.util.XContext;
import br.com.nordestefomento.jrimum.utilix.DateUtil;

public class LicencaBO {

	private final XFacadeContext facadeContext;

	private BeanUtil beanUtil;

	private static final Logger logger = Logger.getLogger(LicencaBO.class);

	public static final String LICENCA_BEAN = "LICENCA_BEAN";

	public LicencaBO(XFacadeContext facadeContext) {
		this.facadeContext = facadeContext;
		this.beanUtil = new BeanUtil();
	}

	public XFacadeContext getFacadeContext() {
		return facadeContext;
	}

	public void validaInsercaoLicenca(Processo processo) throws FacadeInfoException, FacadeErrorException {
		// Verificar se pelo menos um desses campos está preenchido
		Validator.assertRequiredAtLeast("Um desses campos deve estar preenchido: Data de expedição, Data de validade, Sem Data de Validade ou Ano de validade.", facadeContext.getFields().get("dataExpedicao"),
				facadeContext.getFields().get("dataValidade"), facadeContext.getFields().get("anoValidade"), facadeContext.getFields().get("perpetuo"));
		
		List<Imovel> imoveis = processo.getEmpreendimento().getListImoveis();
		for (Imovel imovel : imoveis) {
			if(imovel.getOutrosDadosPosse()==null && CartorioImovel.findByImovel(imovel.getPkImovel()).isEmpty()){
				throw new FacadeErrorException("Essa licença não pode ser criada pois um ou mais imóveis associado a ela não possui dados cartoriais.");
			}
		}
		validaDatasLicenca();

		verificaNumeroLicencaManual(processo);
	}

	private void validaDatasLicenca() throws FacadeInfoException, FacadeErrorException {

		if (facadeContext.getFields().get("anoValidade") != null && !facadeContext.getFields().get("anoValidade").equals("")) {
			// Testa a data de expedicao
			verificaDataExpedicao();
		} else {
			// Testa a data de validade
			verificaDataValidade();
		}

	}

	public void verificaNumeroLicencaManual(Processo processo) throws FacadeInfoException, FacadeErrorException {
		Integer checkNumeroSequencial = validaNumeroLicenca(processo);

		// Validação do número da licença não duplicar para o mesmo tipo de
		// processo
		validaDuplicacaoNumeroLicenca(checkNumeroSequencial, processo);
	}

	private Integer validaNumeroLicenca(Processo processo) throws FacadeInfoException, FacadeErrorException {
		// Validação do campo NÚMERO
		Integer checkNumeroSequencial;
		try {
			if (facadeContext.getFields().get("numeroSequencial") != null) {
				checkNumeroSequencial = Integer.valueOf(facadeContext.getFields().get("numeroSequencial").toString());
			} else {
				checkNumeroSequencial = Integer.valueOf(0);
			}
			if (checkNumeroSequencial.equals(Integer.valueOf(0))) {
				Validator.assertRequired(facadeContext.getFields().get("numero"), "Número da licença obrigatório.");
			}
		} catch (NumberFormatException e) {
			logger.error("Erro ao converter o check de número sequencial de licença!");
			throw new FacadeErrorException("Erro ao gerar o número automatico de licença!");
		}
		return checkNumeroSequencial;
	}

	/**
	 * Evita que o numero da licenca, caso digitado, seja duplicado para um
	 * mesmo processo
	 * 
	 * @param check
	 * @param processo
	 * @throws FacadeInfoException
	 * @throws FacadeErrorException
	 */
	private void validaDuplicacaoNumeroLicenca(Integer check, Processo processo) throws FacadeInfoException, FacadeErrorException {
		try {
			Integer pkTipoProcesso;
			if (processo != null && check.equals(0)) {
				pkTipoProcesso = processo.getTipoProcesso().getPkTipoProcesso();
				Integer numeroLicenca = Integer.valueOf(facadeContext.getFields().get("numero").toString());
				if (Licenca.findLicencaByNumero(numeroLicenca, pkTipoProcesso) != null) {
					throw new FacadeInfoException("Já existe uma licença cadastrada com esse número para este tipo de processo.");
				}
			}
		} catch (NumberFormatException e) {
			logger.error("Ocorreu um erro de parsing no número da licença", e);
			throw new FacadeErrorException("O número da licença deve ser um número inteiro válido.");
		}

	}

	private void verificaDataExpedicao() throws FacadeInfoException, FacadeErrorException {
		Date dataExpedicao;
		SimpleDateFormat simpleDateFormat = new SimpleDateFormat("dd/MM/yyyy");

		// Se a data de expedição estiver preenchida, calcular a data de
		// validade
		if (facadeContext.getFields().get("dataExpedicao") != null && !facadeContext.getFields().get("dataExpedicao").equals("")) {
			try {

				dataExpedicao = simpleDateFormat.parse(facadeContext.getFields().get("dataExpedicao").toString());
				
				if (dataExpedicao.before(DateUtil.truncarData(new Date()))) {
					throw new FacadeInfoException("A data de expedição deve ser maior que a data atual.");
				}
			} catch (ParseException e) {
				throw new FacadeErrorException("A Data de expedição entrada é inválida.");
			}
		}

	}

	private void verificaDataValidade() throws FacadeInfoException, FacadeErrorException {
		SimpleDateFormat simpleDateFormat = new SimpleDateFormat("dd/MM/yyyy");

		Integer perpetuo;
		try {
			if (facadeContext.getFields().get("perpetuo") != null) {
				perpetuo = Integer.valueOf(facadeContext.getFields().get("perpetuo").toString());
			} else {
				perpetuo = Integer.valueOf(0);
			}
			if (perpetuo.equals(Integer.valueOf(0))) {
				Validator.assertRequired(facadeContext.getFields().get("dataValidade"), "A Data de Validade é obrigatória se não forem preenchidos pelo menos um dos campos: Ano de Validade ou Sem Data de Validade!");
				try {
					Date dataValidade = simpleDateFormat.parse(facadeContext.getFields().get("dataValidade").toString());
					if (dataValidade.before(new Date())) {
						throw new FacadeInfoException("A data de validade deve ser maior que a data atual.");
					}
				} catch (ParseException e) {
					throw new FacadeErrorException("A Data de validade informada é inválida.");
				}
			}
		} catch (NumberFormatException e) {
			logger.error("Erro ao converter o check de Sem Data de Validade!");
			throw new FacadeErrorException("Erro ao gerar a data de validade da licença!");
		}
	}

	private Date calculaDataValidadePeloAno(Date dataExpedicao, Integer anoValidade) {
		Calendar calendar = Calendar.getInstance();
		calendar.setTime(dataExpedicao);
		calendar.add(Calendar.YEAR, anoValidade);
		return calendar.getTime();
	}

	/**
	 * Cria uma licenca manual a partir de um processo.
	 * 
	 * @param processo
	 * @throws FacadeErrorException
	 */
	public Licenca criarLicencaManual(Processo processo) throws FacadeErrorException {
		SimpleDateFormat simpleDateFormat = new SimpleDateFormat("dd/MM/yyyy");

		String numero = gerarNumero(processo);
		String observacoes = this.facadeContext.getFields().get("observacoes").toString();

		Date dataValidade = null;
		Date dataExpedicao = null;
		try {
			if (this.facadeContext.getFields().get("perpetuo") == null || this.facadeContext.getFields().get("perpetuo").equals("")) {
				if (this.facadeContext.getFields().get("dataValidade") == null || this.facadeContext.getFields().get("dataValidade").equals("")) {
					Integer anoValidade = Integer.valueOf(this.facadeContext.getFields().get("anoValidade").toString());
					if (this.facadeContext.getFields().get("dataExpedicao") != null) {
						dataExpedicao = simpleDateFormat.parse(this.facadeContext.getFields().get("dataExpedicao").toString());
						dataValidade = calculaDataValidadePeloAno(dataExpedicao, anoValidade);
					}
					
				} else {
					dataValidade = simpleDateFormat.parse(this.facadeContext.getFields().get("dataValidade").toString());
					dataExpedicao = simpleDateFormat.parse(this.facadeContext.getFields().get("dataExpedicao").toString());
	
				}
			} else{
				dataExpedicao = simpleDateFormat.parse(this.facadeContext.getFields().get("dataExpedicao").toString());
			}
		} catch (ParseException e) {
			throw new FacadeErrorException("A Data de expedição entrada é inválida.");
		}
		

		Licenca licenca = constroiLicenca(processo, dataValidade, dataExpedicao, Integer.valueOf(numero), SecurityUtil.generateSecurityStamp(), getReport(),observacoes);
		this.facadeContext.getEntityManager().persist(licenca);
		this.facadeContext.getEntityManager().flush();

		duplicaDadosProcesso(licenca, processo);

		return licenca;
	}

	private Report getReport() {
		if (this.facadeContext.getFields().get("relatorio.pkReport") != null) {
			return Report.findByPrimaryKey(Integer.valueOf(this.facadeContext.getFields().get("relatorio.pkReport").toString()));
		} else {
			return null;
		}
	}

	/**
	 * Cria uma licenca  automatica a partir de um processo.
	 * 
	 * @param processo
	 * @throws FacadeErrorException
	 */
	public Licenca criarLicencaAutomatica(Processo processo) throws FacadeErrorException {
		TipoProcessoTipoEmpreendimento tpte = TipoProcessoTipoEmpreendimento.findTipoProcessoTipoEmpreendimentoByProcesso(processo);

		String numero = gerarNumero(processo);
		String observacoes= null; //Não tem observações para as Licenças Automaticas
		
		//String observacoes = this.facadeContext.getFields().get("observacoes").toString();
		

		Licenca licenca = constroiLicenca(processo, calculaDataValidade(tpte.getPrazoValidadeLicenca()), Integer.valueOf(numero), SecurityUtil.generateSecurityStamp(), tpte.getReport(),observacoes);
		this.facadeContext.getEntityManager().persist(licenca);
		this.facadeContext.getEntityManager().flush();

		duplicaDadosProcesso(licenca, processo);

		return licenca;
	}

	/**
	 * Retorna o proximo numero sequencial da licenca para esse tipo de
	 * processo.
	 * 
	 * @param processo
	 * @return
	 */
	private String gerarNumero(Processo processo) {
	//	return Sequence.getSequence("Licenca_" + processo.getTipoProcesso().getPkTipoProcesso().toString(), "numero", facadeContext.getEntityManager()).getNextValueWithoutYear(
	//			facadeContext.getEntityManager());
		return Sequence.getSequence("Licenca_" + processo.getTipoProcesso().getSigla(), "numero", facadeContext.getEntityManager()).getNextValueWithoutYear(
				facadeContext.getEntityManager()); //Retorna a Sequencia da Licença pela Sigla da mesma, e não mais pelo tipo de processo - Alterado em 29/07/13
	}

	/**
	 * Seta os atributos da licenca.
	 * 
	 * @param processo
	 * @param dataValidade
	 * @param numero
	 * @param codigoSeguranca
	 * @param report
	 * @return
	 */
	private Licenca constroiLicenca(Processo processo, Date dataValidade, Integer numero, String codigoSeguranca, Report report, String observacoes) {
		Date now = new Date();

		Licenca licenca = new Licenca();
		licenca.setProcesso(processo);
		licenca.setNumeroProcesso(processo.getNumero());
		licenca.setSituacao(Licenca.Situacao.Emitida);
		licenca.setDataValidade(dataValidade);
		licenca.setDataRegistro(now);
		licenca.setDataExpedicao(now);
		licenca.setNumero(numero);
		licenca.setCodigoSeguranca(codigoSeguranca);
		licenca.setRelatorio(report);
		licenca.setObservacoes(observacoes);

		return licenca;
	}

	private Licenca constroiLicenca(Processo processo, Date dataValidade, Date dataExpedicao, Integer numero, String codigoSeguranca, Report report, String observacoes) {
		Date now = new Date();

		Licenca licenca = new Licenca();
		licenca.setProcesso(processo);
		licenca.setNumeroProcesso(processo.getNumero());
		licenca.setSituacao(Licenca.Situacao.Emitida);
		licenca.setDataValidade(dataValidade);
		licenca.setDataRegistro(now);
		licenca.setDataExpedicao(dataExpedicao);
		licenca.setNumero(numero);
		licenca.setCodigoSeguranca(codigoSeguranca);
		licenca.setRelatorio(report);
		licenca.setObservacoes(observacoes);

		return licenca;
	}

	/**
	 * Calcula a data de validade da licenca com base nos dias configurados no
	 * tipo de processo tipo de empreendimento.
	 * 
	 * @see TipoProcessoTipoEmpreendimento
	 * @param numeroDias
	 * @return
	 */
	private Date calculaDataValidade(int numeroDias) {
		if (numeroDias < 1) {
			return null;
		}
		Calendar cal = Calendar.getInstance();
		cal.setTime(new Date());
		cal.add(Calendar.DAY_OF_YEAR, numeroDias);
		return cal.getTime();
	}

	/**
	 * Duplica todas as entidade associadas a um processo para manutencao de
	 * historico pela licenca.
	 * 
	 * @param licenca
	 * @param processo
	 * @throws FacadeErrorException
	 */
	private void duplicaDadosProcesso(Licenca licenca, Processo processo) throws FacadeErrorException {

		constroiBlocosDetalhamento(getBlocosDetalhamento(processo), processo, licenca);

		// Recuperar as condicionantes Gerais. Buscar as condicionantes Gerais
		// pelo TipoProcesso e inserí-las
		// em LicencaCondicioananteGeral com o
		// código da licença.
		constroiCondicionantesGerais(processo, licenca);

		constroiCondicionantesEspecificas(processo, licenca);
	}

	/**
	 * Retorna os blocos de detalhamento de um processo.
	 * 
	 * @param processo
	 * @return
	 */
	private List<BlocoDetalhamento> getBlocosDetalhamento(Processo processo) {
		// Recuperar os blocos de detalhamento
		Empreendimento empreendimento = processo.getEmpreendimento();
		TipoEmpreendimento tipoEmpreendimento = empreendimento.getTipoEmpreendimento();
		return BlocoDetalhamento.findPorTipoEmpreendimentoTipoProcesso(processo.getTipoProcesso(), tipoEmpreendimento);
	}

	/**
	 * Duplica os dados dos blocos de detalhamento associando-os a licenca.
	 * 
	 * @param blocos
	 * @param processo
	 * @param licenca
	 * @throws FacadeErrorException
	 */
	private void constroiBlocosDetalhamento(List<BlocoDetalhamento> blocos, Processo processo, Licenca licenca) throws FacadeErrorException {
		for (BlocoDetalhamento blocoDetalhamento : blocos) {
			String className = XContext.getXContext().lookupModelClass(blocoDetalhamento.getModel());
			try {
				Class<?> cls = Class.forName(className);
				Object bean = MethodUtils.invokeExactStaticMethod(cls, "findByProcesso", new Object[] { processo, facadeContext.getEntityManager() },
						new Class[] { Processo.class, EntityManager.class });
				if (bean != null) {
					constroiBean(blocoDetalhamento, bean, licenca);
				}
			} catch (ClassNotFoundException e) {
				logger.error("Ocorreu um erro inesperado na criação da licença.", e);
				throw new FacadeErrorException("Ocorreu um erro inesperado. Sua solicitação não foi registrada, favor entrar em contato com o suporte técnico.");
			} catch (NoSuchMethodException e) {
				logger.error("Ocorreu um erro inesperado na criação da licença.", e);
				throw new FacadeErrorException("Ocorreu um erro inesperado. Sua solicitação não foi registrada, favor entrar em contato com o suporte técnico.");
			} catch (IllegalAccessException e) {
				logger.error("Ocorreu um erro inesperado na criação da licença.", e);
				throw new FacadeErrorException("Ocorreu um erro inesperado. Sua solicitação não foi registrada, favor entrar em contato com o suporte técnico.");
			} catch (InvocationTargetException e) {
				logger.error("Ocorreu um erro inesperado na criação da licença.", e);
				throw new FacadeErrorException("Ocorreu um erro inesperado. Sua solicitação não foi registrada, favor entrar em contato com o suporte técnico.");
			} catch (FacadeException e) {
				logger.error("Ocorreu um erro inesperado na criação da licença.", e);
				throw new FacadeErrorException("Ocorreu um erro inesperado. Sua solicitação não foi registrada, favor entrar em contato com o suporte técnico.");
			} catch (InstantiationException e) {
				logger.error("Ocorreu um erro inesperado na criação da licença.", e);
				throw new FacadeErrorException("Ocorreu um erro inesperado. Sua solicitação não foi registrada, favor entrar em contato com o suporte técnico.");
			}
		}
	}

	/**
	 * Controi o bean de um bloco de detalhamento, a partir dos dados atualmente
	 * preenchidos em processo para associacao com a licenca.
	 * 
	 * @param blocoDetalhamento
	 * @param bean
	 * @param licenca
	 * @throws IllegalAccessException
	 * @throws InvocationTargetException
	 * @throws NoSuchMethodException
	 * @throws FacadeErrorException
	 * @throws FacadeWarnException
	 * @throws FacadeInfoException
	 * @throws FacadeException
	 * @throws InstantiationException
	 * @throws ClassNotFoundException
	 */
	private void constroiBean(BlocoDetalhamento blocoDetalhamento, Object bean, Licenca licenca) throws IllegalAccessException, InvocationTargetException, NoSuchMethodException, FacadeErrorException,
			FacadeWarnException, FacadeInfoException, FacadeException, InstantiationException, ClassNotFoundException {
		// RECUPERA O FACADE

		detachBean(bean, licenca);
	}


	/**
	 * Tira o bean do contexto de persistencia, seta o processo dele para NULL e
	 * seta a Licenca atual, duplicando assim o bean no banco de dados.
	 * 
	 * @param bean
	 * @param licenca
	 * @throws IllegalAccessException
	 * @throws InvocationTargetException
	 * @throws NoSuchMethodException
	 */
	private void detachBean(Object bean, Licenca licenca) throws IllegalAccessException, InvocationTargetException, NoSuchMethodException {
		// Faz a copia de tudo relacionado a esse bean.
		bean = beanUtil.copy(bean, licenca, this.facadeContext.getEntityManager());
		this.facadeContext.getEntityManager().flush();
		//limpa o cache
		this.facadeContext.getEntityManager().getEntityManagerFactory().getCache().evict(bean.getClass());
		
	}


	/**
	 * Busca as condicionantes gerais em processo e coloca elas na licenca.
	 * 
	 * @param processo
	 * @param licenca
	 */
	private void constroiCondicionantesGerais(Processo processo, Licenca licenca) {
		List<TipoProcessoTipoEmpreendimentoCondicionanteGeral> listTipoProcessoTipoEmpreendimentoCondicionanteGeral = TipoProcessoTipoEmpreendimentoCondicionanteGeral
				.findByTipoProcessoTipoEmpreendimento(processo.getTipoProcesso(), processo.getEmpreendimento().getTipoEmpreendimento());
		if (listTipoProcessoTipoEmpreendimentoCondicionanteGeral != null) {
			for (TipoProcessoTipoEmpreendimentoCondicionanteGeral tipoProcessoTipoEmpreendimentoCondicionanteGeral : listTipoProcessoTipoEmpreendimentoCondicionanteGeral) {
				CondicionanteGeral condicionanteGeral = new CondicionanteGeral();
				condicionanteGeral = tipoProcessoTipoEmpreendimentoCondicionanteGeral.getCondicionanteGeral();
				LicencaCondicionanteGeral licencaCondicionanteGeral = new LicencaCondicionanteGeral();
				licencaCondicionanteGeral.setCondicionanteGeral(condicionanteGeral);
				licencaCondicionanteGeral.setLicenca(licenca);
				facadeContext.getEntityManager().persist(licencaCondicionanteGeral);
			}
		}
	}

	private void constroiCondicionantesEspecificas(Processo processo, Licenca licenca) {
		// Recuperar as condicionantes específicas. Buscar as condicionantes
		// pelo processo e inserí-las novamente com o código da licença.
		List<CondicionanteEspecifica> listCondicionanteEspecifica = CondicionanteEspecifica.findByProcesso(processo.getPkProcesso());
		if (listCondicionanteEspecifica != null) {
			for (CondicionanteEspecifica condicionanteEspecifica : listCondicionanteEspecifica) {
				condicionanteEspecifica.setPkCondicionanteEspecifica(null);
				condicionanteEspecifica.setProcesso(null);
				condicionanteEspecifica.setLicenca(licenca);
				facadeContext.getEntityManager().persist(condicionanteEspecifica);
			}
		}
	}

}
