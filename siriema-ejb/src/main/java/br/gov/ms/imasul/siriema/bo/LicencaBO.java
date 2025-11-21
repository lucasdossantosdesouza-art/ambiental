package br.gov.ms.imasul.siriema.bo;

import br.com.nexen.florestal.model.AssinaturaDigitalLicenca;
import br.gov.ms.imasul.siriema.annotation.PessoaLoggedIn;
import br.gov.ms.imasul.siriema.domain.Cobranca;
import br.gov.ms.imasul.siriema.domain.EmissaoLicenca;
import br.gov.ms.imasul.siriema.domain.SituacaoLicenca;
import br.gov.ms.imasul.siriema.entity.*;
import br.gov.ms.imasul.siriema.util.DateUtil;
import br.gov.ms.imasul.siriema.util.ObjectUtil;
import br.gov.ms.imasul.siriema.util.SerializationUtil;
import br.gov.ms.sgi.crud.annotation.Audited;
import br.gov.ms.sgi.crud.bo.BaseBO;
import br.gov.ms.sgi.crud.dao.query.BaseNativeQuery;
import br.gov.ms.sgi.crud.exception.SGIErrorException;
import br.gov.ms.sgi.crud.exception.SGIException;
import br.gov.ms.sgi.crud.exception.SGIWarnException;
import org.apache.commons.beanutils.BeanUtils;
import org.apache.commons.beanutils.PropertyUtils;
import org.apache.commons.collections.CollectionUtils;

import javax.ejb.EJB;
import javax.ejb.Local;
import javax.ejb.Stateless;
import javax.inject.Inject;
import javax.persistence.NoResultException;
import javax.persistence.OneToMany;
import javax.persistence.Persistence;
import javax.validation.ConstraintViolationException;
import java.lang.reflect.Field;
import java.text.ParseException;
import java.util.*;

import static br.gov.ms.imasul.siriema.domain.SituacaoLicenca.*;

/**
 *
 */
@Local(ILicencaBO.class)
@Stateless(name = "LicencaBO")
public class LicencaBO extends BaseBO<Licenca> implements ILicencaBO {
	
	private static final String NEWLINE = System.getProperty("line.separator");
	
	@Inject TipoProcessoTipoEmpreendimentoBO tipoProcessoTipoEmpreendimentoBO;
	
	@Inject ProcessoBO processoBO;
	
	@Inject BlocoDetalhamentoBO blocoDetalhamentoBO;
	
	@Inject CondicionanteEspecificaBO condicionanteEspecificaBO;
	
	@EJB ISequenciaBO sequenciaBO;
	
	@Inject @PessoaLoggedIn IPessoa pessoaLoggedIn;

	@Inject LicencaPessoaProcessoBO licencaPessoaProcessoBO;

    @Inject LicencaBaciaEmpreendimentoCARBO licencaBaciaEmpreendimentoCARBO;

    @Inject LicencaCARBO licencaCARBO;

    @EJB
	private IEtapaBO etapaBO;

	@Override
	public List<Licenca> findAllByRequerente(Pessoa pessoa) {
		try {
			List<Licenca> listaLicencas = dao.<Licenca> runNamedQuery("Licenca.findAllByRequerente").setParam("pessoa", pessoa)
					.getResultList(); 
			return listaLicencas; 
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}
	
	@Override
	public List<Licenca> findAllByProcessoESituacao(Processo processo, SituacaoLicenca situacaoLicenca) {
		try {
			List<Licenca> listaLicencas = dao.<Licenca> runNamedQuery("Licenca.findAllByProcesso").setParam("processo", processo)
					.setParam("situacao", situacaoLicenca).getResultList(); 
			return listaLicencas; 
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}

	@Override
	public List<Licenca> findAllByProcessoESituacoes(Processo processo, EnumSet<SituacaoLicenca> situacoesLicenca) {
		try {
			List<Licenca> listaLicencas = dao.<Licenca> runNamedQuery("Licenca.findAllByProcessoAndSituacao").setParam("processo", processo)
					.setParam("situacoes", situacoesLicenca).getResultList();
			return listaLicencas;
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}

	@Override
	public List<Licenca> findAll() {
		try {
			List<Licenca> listaLicencas = dao.<Licenca> runNamedQuery("Licenca.findAll").getResultList();
			return listaLicencas; 
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}		
	}
	
	@Override
	public List<Licenca> findAllByProcessos(Pessoa pessoa) {
		try {
			List<Integer> listaProcessos = new ArrayList<Integer>();
			List<PessoaProcesso> listaPessoaProcessos = dao.<PessoaProcesso> runNamedQuery("PessoaProcesso.findAllProcessosByPessoa").setParam("pessoa", pessoa).getResultList();
			
			if (listaPessoaProcessos != null && !listaPessoaProcessos.isEmpty()) {
				for (PessoaProcesso pessoaProcesso : listaPessoaProcessos) {
					if (pessoaProcesso.getProcesso() != null) {
						listaProcessos.add(pessoaProcesso.getProcesso().getPkProcesso());
					}
				}
			}
			
			List<Licenca> listaLicencas = dao.<Licenca> runNamedQuery("Licenca.findAllByProcessos").setParam("processos", listaProcessos)
					.getResultList();
			return listaLicencas; 
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}

	@Override
	public List<Licenca> findAllByPkProcesso(Integer pkProcesso) {
		try {
			return dao.<Licenca> runNamedQuery("Licenca.findAllByPkProcesso")
					.setParam("pkprocesso", pkProcesso)
					.getResultList();
		}catch (Exception e){
			e.getMessage();
		}
		return null;
	}

	@Override
	public Licenca findLicencaByCodigoSeguranca(String codigoSeguranca) {
		Licenca licenca = dao.<Licenca> runNamedQuery("Licenca.findLicencaByCodigoSeguranca")
				.setParam("codigoSeguranca", codigoSeguranca).getSingleResult();
		return licenca;
	}

	@Override
	public Licenca atualizaBlocosECondicionantes(Licenca model) throws SGIException, ConstraintViolationException{
		duplicaDadosProcesso(model);
		evictPersistenceCache(model);
		return model;
	}
	
	private void evictPersistenceCache(Licenca model) {
		Object primaryKey = model.getId();
		dao.getEntityManager().getEntityManagerFactory().getCache().evict(Licenca.class, primaryKey);
		Persistence.createEntityManagerFactory("xfweb").getCache().evict(br.com.nexen.florestal.model.Licenca.class);
	}
	
	private void evictPersistenceCacheBlocoDetalhamento(IBlocoDetalhamento blocoDetalhamento) {
		dao.getEntityManager().getEntityManagerFactory().getCache().evict(blocoDetalhamento.getClass());
	}
	
	@Audited
	@Override
	public Licenca save(Licenca model, PessoaFisica tecnico)
			throws SGIException, ConstraintViolationException {
		try {
			validateSave(model, tecnico);
			
			model.setDataValidade(geraDataValidade(model));
			
			model = super.save(model);
			
			if (!model.isPersistent()) {
				atualizaBlocosECondicionantes(model);
			}
			
			evictPersistenceCache(model);
			return model;
		} catch (SGIException e) {
			throw e;
		} catch (Exception e) {
			throw new SGIErrorException(e.getMessage());
		}
	}
	
	@Audited
	@Override
	public Licenca save(Licenca model, List<CondicionanteEspecifica> listCondicionante)
			throws SGIException, ConstraintViolationException {
		try {
			model = save(model);

			insertCondicionanteEspecifica(model, listCondicionante);

			return model;
		} catch (SGIException e) {
			throw e;
		} catch (Exception e) {
			throw new SGIErrorException(e.getMessage());
		}
	}
	
	private void validateSave(Licenca model, PessoaFisica tecnico) throws ParseException {
		StringBuffer validacoes = new StringBuffer();
		
		if (model.getDataValidade() != null) {
			if (model.getAnoValidade() != null) {
				validacoes.append("Informe apenas a Data de Validade ou o Prazo em anos."+NEWLINE);
			} else if (DateUtil.compareDateOnly(model.getDataRegistro(), model.getDataValidade()) > 0) {
				validacoes.append("A Data de Validade não pode ser anterior à data atual."+NEWLINE);
			}
		}
		if (!processoBO.validaCargaProcesso(model.getProcesso(), tecnico)) {
			validacoes.append("O processo não está em sua carga."+NEWLINE);
		}
		if (!model.isPersistent()
				&& !processoBO.validaRascunhoUnico(model.getProcesso())) {
			validacoes.append("É permitido apenas um único rascunho de licença por processo."+NEWLINE);
		}
		if (!processoBO.validaDadosPosseImovel(model.getProcesso())) {
			validacoes.append("Um ou mais imóveis associados ao processo não possuem dados de propriedade, posse ou concessão."+NEWLINE);
		}
		
		if (!validacoes.toString().isEmpty()) {
			throw new SGIWarnException(validacoes.toString());
		}
	}
	
	private void validateEmitir(Licenca model) throws ParseException {
		StringBuffer validacoes = new StringBuffer();
		
		if (model.getDataValidade() != null
			&& (DateUtil.compareDateOnly(model.getDataExpedicao(), model.getDataValidade()) > 0)) {
				validacoes.append("A Data de Validade não pode ser anterior à Data de Expedição."+NEWLINE);
		}
		
		if (!validacoes.toString().isEmpty()) {
			throw new SGIErrorException(validacoes.toString());
		}
	}

	/**
	 * Duplica todas as entidade associadas a um processo
	 */
	private void duplicaDadosProcesso(Licenca licenca){
		TipoProcessoTipoEmpreendimento tpte = tipoProcessoTipoEmpreendimentoBO.findByProcesso(licenca.getProcesso().getId());
		if (tpte == null) {
			throw new SGIErrorException(
					"O tipo de processo " + licenca.getProcesso().getTipoProcesso().getNome() + " não pode ser utilizado para este tipo de empreendimento.");
		}
		
		processoBO.evictPersistenceCache(licenca.getProcesso().getId());
		
		for(ProcessoEmpreendimentoDetalhamento ped : tpte.getProcessoEmpreendimentoDetalhamentos()){
			deleteBlocoDetalhamento(licenca, ped.getBlocoDetalhamento().getModel());

			List<IBlocoDetalhamento> list = copiaBlocosDetalhamento(licenca, ped.getBlocoDetalhamento());
			for (Object entity : list) {
				dao.insertOrUpdate((IBlocoDetalhamento) entity);
			}
		}
		
		deleteCondicionanteEspecifica(licenca);
		for (CondicionanteEspecifica ce : condicionanteEspecificaBO.findAllByIdProcesso(licenca.getProcesso().getId())) {
			copiaCondicionanteEspecifica(ce, licenca);
		}
		
		deleteCondicionanteGeral(licenca);
		for (TipoProcessoTipoEmpreendimentoCondicionanteGeral tptec : tpte.getTipoProcessoTipoEmpreendimentoCondicionanteGerais()) {
			copiaCondicionanteGeral(tptec.getCondicionanteGeral(), licenca);
		}

		if(ObjectUtil.allNotNull(licenca,licenca.getProcesso(),licenca.getProcesso().getEmpreendimento())){
			licencaPessoaProcessoBO.versiona(licenca);

			if(licenca.getProcesso().getEmpreendimento().getCar() != null){
				licencaBaciaEmpreendimentoCARBO.versiona(licenca);
				licencaCARBO.versiona(licenca);

			}
		}
	}

	private void copiaCondicionanteEspecifica(CondicionanteEspecifica condicionante, Licenca licenca){
		try {
			CondicionanteEspecifica newCondicionante = new CondicionanteEspecifica();
			newCondicionante = (CondicionanteEspecifica) BeanUtils.cloneBean(condicionante);
			resetAttrBean(newCondicionante, "id", "processo");
			PropertyUtils.setSimpleProperty( newCondicionante, "licenca", licenca );
			dao.insert(newCondicionante);
			if(!licenca.getCondicionanteEspecificas().contains(newCondicionante)) {
				licenca.getCondicionanteEspecificas().add(newCondicionante);
			}
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}
	
	private void copiaCondicionanteGeral(CondicionanteGeral condicionante, Licenca licenca){
		LicencaCondicionanteGeral licencaCondicionanteGeral = new LicencaCondicionanteGeral();
		licencaCondicionanteGeral.setCondicionanteGeral(condicionante);
		licencaCondicionanteGeral.setLicenca(licenca);
		dao.insert(licencaCondicionanteGeral);
		if(!licenca.getLicencaCondicionanteGerais().contains(licencaCondicionanteGeral)) {
			licenca.getLicencaCondicionanteGerais().add(licencaCondicionanteGeral);
		}
	}
	
	private void deleteCondicionanteGeral(Licenca model) throws SGIException {
		model.getLicencaCondicionanteGerais().clear();
		try {
			dao.deleteCollection(model, LicencaCondicionanteGeral.class);
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}
	
	@SuppressWarnings("unchecked")
	private void deleteBlocoDetalhamento(Licenca model, String clazz) throws SGIException {
		try {
			List<IBlocoDetalhamento> list = dao.getEntityManager()
					.createQuery("Select c from " + clazz + " c Where c.licenca = :licenca")
						.setParameter("licenca", model)
							.getResultList();
			
			for (IBlocoDetalhamento obj : list) {
				if (!dao.isPersistent(obj)) {
					obj = dao.update(obj);
				}
				dao.refresh(obj);
				dao.delete(obj);
			}
		} catch (Exception e) {
			e.printStackTrace();
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}
	
	private List<IBlocoDetalhamento> copiaBlocosDetalhamento(Licenca licenca, BlocoDetalhamento bloco){
		try {
			List<IBlocoDetalhamento> list = new ArrayList<IBlocoDetalhamento>();
			for(IBlocoDetalhamento obj : buscarBlocosDetalhamentoPorModel(bloco.getModel(), licenca.getProcesso())){
				evictPersistenceCacheBlocoDetalhamento(obj);
				if(obj.getProcesso() == null){
					obj.setProcesso(licenca.getProcesso());	
				}
				IBlocoDetalhamento newObj = SerializationUtil.<IBlocoDetalhamento>clone(obj);
				dao.getEntityManager().detach(newObj);
				resetAttrBean(newObj, "id", "processo");
				PropertyUtils.setSimpleProperty( newObj, "licenca", licenca );
				deepCopy(newObj);
				list.add(newObj);
				dao.update(obj);
				dao.getEntityManager().merge(newObj);	
			}
			return list;
		} catch (Exception e) {
			e.printStackTrace();
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}
	
	private List<IBlocoDetalhamento> buscarBlocosDetalhamentoPorModel(String clazz, Processo processo){
		List<IBlocoDetalhamento> list = null;
		list = blocoDetalhamentoBO.findBlocoDetalhamentoByModel(clazz, processo);
		return list;
	}
	
	@SuppressWarnings("unchecked")
	private void deepCopy(Object bean){
		try {
			Field fields[] = bean.getClass().getDeclaredFields();
			for(Field f : fields){
				f.setAccessible(true);
				if(f.getAnnotation(OneToMany.class) != null){
					Collection<Object> col = (Collection<Object>) f.get(bean);
					for (Object obj : col) {
						dao.getEntityManager().detach(obj);
						resetAttrBean(obj, "id");
						Field fields2[] = obj.getClass().getDeclaredFields();
						for(Field f2 : fields2){
							f2.setAccessible(true);
							if(f2.getGenericType().equals(bean.getClass())){
								PropertyUtils.setSimpleProperty( obj, f2.getName(), bean );
							}
						}
						deepCopy(obj);
						dao.getEntityManager().merge(obj);							
					}
				}
			}
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}
	
	@Audited
	@Override
	public Licenca emitir(Licenca model, List<CondicionanteEspecifica> listCondicionanteEspecifica) throws SGIException {
		try {
			model.setSituacao(SituacaoLicenca.EMITIDA);
			model.setDataValidade(geraDataValidade(model));
			model.setCodigoSeguranca(geraCodigoSeguranca(model));
			model.setNumero(geraNumeroSequencial(model));
			
			validateEmitir(model);
			
			model = super.save(model);
			
			atualizaBlocosECondicionantes(model);
			
			return model;
			
		} catch (Exception e) {
			e.printStackTrace();
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}
	
	@Audited
	@Override
	public Licenca cancelar(Licenca model) throws SGIException {
		try {
			model.setSituacao(SituacaoLicenca.CANCELADA);
			model = super.save(model);
			
			evictPersistenceCache(model);
			
			return model;
			
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}
	
	private Date geraDataValidade(Licenca model){
		Date dataValidade  = null;
		if(model.getAnoValidade() == null) {
			dataValidade = model.getDataValidade();
		} else if (model.getDataExpedicao() != null) {
			dataValidade = DateUtil.add(model.getDataExpedicao(), model.getAnoValidade(), Calendar.YEAR);
		}
		return dataValidade;
	}
	
	private String geraCodigoSeguranca(Licenca model){
		Integer id = model.getId();
		
		String codigo = String.valueOf(System.currentTimeMillis());
		while(codigo.length() != 16){
			codigo = codigo + "0";
		}
		
		codigo = codigo.substring(id.toString().length(), codigo.length());
		codigo = codigo + id;
		return codigo;
	}
	
	private Integer geraNumeroSequencial(Licenca model){
		String anoExpedicao = String.valueOf(DateUtil.getYear(model.getDataExpedicao()));
		String siglaRequerimento = model.getProcesso().getTipoProcesso().getSigla();
		String nomeSequencia = "Licenca_"+siglaRequerimento+".numero";
		
		String numeroSequencia = sequenciaBO.getNextValueWithYear(nomeSequencia, anoExpedicao, '0', 6);
		
		return Integer.parseInt(numeroSequencia);
	}
	
	/**
	 *
	 */
	private void deleteCondicionanteEspecifica(Licenca model) throws SGIException {
		model.getCondicionanteEspecificas().clear();
		try {
			dao.deleteCollection(model, CondicionanteEspecifica.class);
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}

	/**
	 *
	 */
	private void insertCondicionanteEspecifica(Licenca model, List<CondicionanteEspecifica> list) throws SGIException {
		deleteCondicionanteEspecifica(model);

		for (CondicionanteEspecifica item : list) {
			item.setLicenca(model);
			item.setTecnico((PessoaFisica) pessoaLoggedIn);
	        if (!model.getCondicionanteEspecificas().contains(item)) {
	        	model.getCondicionanteEspecificas().add(item);
	        }
		}
	}

	@Override
	public Licenca imprimirLicencaAutomatica(Processo processo)
			throws SGIException {
		try {
			Licenca licenca = processoBO.getUltimaLicenca(processo, EnumSet.of(RASCUNHO, EMITIDA, CANCELADA));
			Licenca novaLicenca = new Licenca();
			if(licenca == null){
				setupModel(processo, novaLicenca);
			} else {
				if(licenca.getSituacao().equals(SituacaoLicenca.EMITIDA)){
					return licenca;
				}if(licenca.getSituacao().equals(SituacaoLicenca.RASCUNHO)){
					return licenca;
				}if(licenca.getSituacao().equals(SituacaoLicenca.CANCELADA)){
					novaLicenca.setDataValidade(licenca.getDataValidade());
					novaLicenca.setDataExpedicao(new Date());
					setupModel(processo, novaLicenca);
				}
			}
			
			TipoProcessoTipoEmpreendimento tpte = tipoProcessoTipoEmpreendimentoBO.findByProcesso(processo.getId());
			novaLicenca.setRelatorio(tpte.getReport());
			novaLicenca = super.save(novaLicenca);
			evictPersistenceCache(novaLicenca);
			return novaLicenca;
		} catch (SGIException e) {
			e.printStackTrace();
			throw new SGIErrorException("Ocorreu um erro na Criação da sua Licença, favor contactar nosso Suporte Técnico.");
		}
	}

	private void setupModel(Processo processo, Licenca licenca) {
		licenca.setProcesso(processo);
		licenca.setNumeroProcesso(processo.getNumero());
		licenca.setSpi(processo.getSpi());
	}

	@Override
	public Licenca emitirLicencaAutomatica(Licenca model)
			throws SGIException {
		try {
			model.setSituacao(SituacaoLicenca.EMITIDA);
			
			if(model.getDataExpedicao() == null){
				model.setDataExpedicao(new Date());
			}
			
			model.setDataValidade(gerarDataValidadeParaAmbienteExterno(model));
			
			if(model.getCodigoSeguranca() == null){
				model.setCodigoSeguranca(geraCodigoSeguranca(model));
			}
			
			if(model.getNumero() == null || model.getNumero().equals(0)){
				model.setNumero(geraNumeroSequencial(model));
			}
			validateEmitir(model);
			model = super.save(model);
			atualizaBlocosECondicionantes(model);
			return model;
		} catch (Exception e) {
			e.printStackTrace();
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}
	
	private Date gerarDataValidadeParaAmbienteExterno(Licenca model){
		Date dataValidade  = null;
		if(model.getDataValidade() != null) {
			dataValidade = model.getDataValidade();
		}else{ 
			TipoProcessoTipoEmpreendimento tpte = tipoProcessoTipoEmpreendimentoBO.findByProcesso(model.getProcesso().getId());
			 
			dataValidade = DateUtil.add(model.getDataExpedicao(), tpte.getPrazoValidadeLicenca(), Calendar.DAY_OF_MONTH);
		}
		return dataValidade;
	}
	
	public void validarLicencaParaImpressao(Processo processo) {
		validarSeEstaLicencaPodeSerImpressaEletronicamente(processo);
		if (estaLicencaNaoEstaPaga(processo)) {
			throw new SGIErrorException("Esse processo requer o pagamento das suas custas para a sua impressão, esse pagamento ainda não foi identificado. Caso já tenha realizado o pagamento favor tentar novamente em algumas horas.");
		}
	}

	@Override
	public void validarSeEstaLicencaPodeSerImpressaEletronicamente(Processo processo) throws SGIException {
		Licenca licenca = processoBO.getUltimaLicenca(processo, EnumSet.of(EMITIDA));
		if(isLicencaManual(processo)){
			if(licenca == null)
				throw new SGIErrorException("Essa licença não pode ser impressa eletrônicamente, pois ainda não foi emitida. Aguarde sua emissão e tente novamente.");
			else if (!deveImprimirLicencaAssinadaExterna(licenca))
				throw new SGIErrorException("Essa licença não pode ser impressa eletrônicamente, pois ainda não foi assinada. Aguarde sua assinatura e tente novamente.");
		} else if (isLicencaEspecial(processo)){
			if(licenca == null)
				throw new SGIErrorException("Essa licença não pode ser impressa eletrônicamente, pois ainda não foi emitida. Aguarde sua emissão e tente novamente.");
		}
	}

	@Override
	public boolean estaLicencaPodeSerImpressa(Licenca model, Processo processo) throws SGIException {
		if(SituacaoLicenca.RASCUNHO.equals(model.getSituacao())) {
			if (isento(processo)) {
				return true;
			}
			if (!estaLicencaNaoEstaPaga(processo) || isPessoaNaturezaJuridica(processo)) {
				return true;
			}
		}
		return false;
	}

	@Override
	public boolean isento(Processo processo) throws SGIException {
		return essaLicencaEAutomatica(processo) && essaCobrancaEIsenta(processo);
	}

	@Override
	public boolean isLicencaAutomatica(Processo processo) throws SGIException {
		return essaLicencaEAutomatica(processo);
	}

	@Override
	public boolean isPessoaNaturezaJuridica(Processo processo) throws SGIException {
		Pessoa pessoa = processo.getPessoa();
		if(pessoa instanceof PessoaJuridica){
			PessoaJuridica pessoaJuridica = (PessoaJuridica) processo.getPessoa();
			if(pessoaJuridica.getNaturezaJuridica().getSigla().equals("DIPU")){
				return true;
			}
		}
		return false;
	}
	@Override
	public boolean isLicencaManual(Processo processo) {
		EmissaoLicenca emissaoLicenca = processo.getTipoProcesso().getEmissaoLicenca();
		return EmissaoLicenca.MANUAL.equals(emissaoLicenca);
	}

	@Override
	public boolean isLicencaEspecial(Processo processo) {
		EmissaoLicenca emissaoLicenca = processo.getTipoProcesso().getEmissaoLicenca();
		return EmissaoLicenca.ESPECIAL.equals(emissaoLicenca);
	}

	private boolean essaCobrancaEIsenta(Processo processo) {
		return Cobranca.ISENTO.equals(processo.getTipoProcesso().getCobranca());
	}

	private boolean essaLicencaEAutomatica(Processo processo) {
		EmissaoLicenca emissaoLicenca = processo.getTipoProcesso().getEmissaoLicenca();
		return EmissaoLicenca.AUTOMATICO.equals(emissaoLicenca);
	}

	@Override
	public boolean estaLicencaNaoEstaPaga(Processo processo) throws SGIException {
		EmissaoLicenca emissaoLicenca = processo.getTipoProcesso().getEmissaoLicenca();
		boolean naoEstaPago = emissaoLicenca != null;
		naoEstaPago = naoEstaPago && emissaoLicenca.equals(EmissaoLicenca.AUTOMATICO);
		naoEstaPago = naoEstaPago && processo.getStatusPagamento() == null;

		if (processo.getStatusPagamento() != null) {
			naoEstaPago = naoEstaPago || processo.getStatusPagamento().equals(Processo.StatusPagamento.Em_Aberto);
		}

		return naoEstaPago && processo.getTipoProcesso().getCobranca().equals(Cobranca.EMISSAO_DE_BOLETO);
	}

	@Override
	public boolean validaNumeroARTVazioParaAlgunsBlocosDetalhamentos(Integer processoID) {
		boolean valido = true;

		final BlocoDetalhamento blocoDetalhamento = dao.<BlocoDetalhamento>runNamedQuery("Processo.findNomeBlocoDetalhamentoByIdProcesso").setParam("pkProcesso", processoID).getSingleResult();

		if(blocoDetalhamento != null){
			switch (blocoDetalhamento.getModel()){
				case "ExploracaoVegetal":
					final ExploracaoVegetal exploracaoVegetal = dao.<ExploracaoVegetal>runNamedQuery("ExploracaoVegetal.findByProcesso").setParam("pkProcesso", processoID).getSingleResult();
					valido = exploracaoVegetal.getNumeroArt()!=null;
					break;
				case "SupressaoVegetal":
					final SupressaoVegetal supressaoVegetal = dao.<SupressaoVegetal>runNamedQuery("SupressaoVegetal.findByProcesso").setParam("pkProcesso", processoID).getSingleResult();
					valido = supressaoVegetal.getNumeroArt()!=null;
					break;
				case "AproveitamentoLenhoso":
					final AproveitamentoLenhoso aproveitamentoLenhoso = dao.<AproveitamentoLenhoso>runNamedQuery("AproveitamentoLenhoso.findByProcesso").setParam("pkProcesso", processoID).getSingleResult();
					valido = aproveitamentoLenhoso.getNumeroArt()!=null;
					break;
				case "AproveitamentoLenhosoAAVencida":
					final AproveitamentoLenhosoAAVencida aproveitamentoLenhosoAAVencida = dao.<AproveitamentoLenhosoAAVencida>runNamedQuery("AproveitamentoLenhosoAAVencida.findByProcesso").setParam("pkProcesso", processoID).getSingleResult();
					valido = aproveitamentoLenhosoAAVencida.getNumeroArt()!=null;
					break;
				case "SupressaoVegetalFaixaServidao":
					final SupressaoVegetalFaixaServidao supressaoVegetalFaixaServidao = dao.<SupressaoVegetalFaixaServidao>runNamedQuery("SupressaoVegetalFaixaServidao.findByProcesso").setParam("pkProcesso", processoID).getSingleResult();
					valido = supressaoVegetalFaixaServidao.getNumeroArt()!=null;
					break;
			}
		}

		return valido;
	}

	public byte[] getLicencaAssinada(Integer licencaId) throws SGIException {
		try {
			List<Licenca> listDocumentacaoTCRAE = new ArrayList<>();
			BaseNativeQuery query =  dao.runNativeQuery(
					"SELECT arquivoLicenca FROM f_AssinaturaDigitalLicenca where licenca_id = "+licencaId);

			for (Object object : query.getResultList()) {
				return (byte[]) object;
			}
		} catch (NoResultException e) {
			logger.error(e.getMessage(), e);
		} catch (Exception e) {
			throw e;
		}

		return null;
	}

	public boolean deveImprimirLicencaAssinadaExterna(Processo processo){
		boolean deveAssinar = false;
		if(processo!=null && processo.getId()!=null){
			Licenca licenca = processoBO.getUltimaLicenca(processo, EnumSet.of(EMITIDA));
			deveAssinar = deveImprimirLicencaAssinadaExterna(licenca);
		}
		return deveAssinar;
	}

	public boolean deveImprimirLicencaAssinadaExterna(Licenca licenca){
		return AssinaturaDigitalLicenca.temLicencaAssinadaVisaoExterna(licenca.getProcesso().getPkProcesso());
	}

	public byte[] getLicencaAssinadaExterna(Integer licencaId) throws SGIException {
		try {
			Licenca licenca = findById(Licenca.class, licencaId);
			List<Etapa> etapa = etapaBO.findEtapasByNome("Assinatura");

			if(deveImprimirLicencaAssinadaExterna(licenca)) { //se ja passou da etapa assinatura
				BaseNativeQuery query = dao.runNativeQuery(
						"SELECT arquivoLicenca FROM f_AssinaturaDigitalLicenca where licenca_id = " + licencaId);

				for (Object object : query.getResultList()) {
					return (byte[]) object;
				}
			}
		} catch (NoResultException e) {
			logger.error(e.getMessage(), e);
		} catch (Exception e) {
			throw e;
		}

		return null;
	}


}