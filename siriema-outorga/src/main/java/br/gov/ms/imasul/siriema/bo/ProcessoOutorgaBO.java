package br.gov.ms.imasul.siriema.bo;

import java.io.File;
import java.io.IOException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.*;
import java.util.Map.Entry;

import javax.ejb.EJB;
import javax.ejb.Local;
import javax.ejb.Stateless;
import javax.enterprise.inject.Default;
import javax.inject.Inject;
import javax.persistence.NoResultException;
import javax.persistence.Query;
import javax.persistence.TypedQuery;

import br.gov.ms.imasul.siriema.client.Imp.BlockchainOutorgaServiceClientImp;
import br.gov.ms.imasul.siriema.domain.*;
import br.gov.ms.imasul.siriema.dto.request.blockchain.*;
import br.gov.ms.imasul.siriema.dto.response.blockchain.BlockchainResponseDTO;
import br.gov.ms.imasul.siriema.entity.*;
import br.gov.ms.imasul.siriema.exception.ProcessoPreRequisitoEJBException;
import br.gov.ms.imasul.siriema.exception.ProcessoTransferidoEJBException;
import br.gov.ms.imasul.siriema.util.*;
import br.gov.ms.imasul.siriema.exception.ProcessoOutourgaComDURHComSituacaoEmRetificacaoException;
import br.gov.ms.imasul.siriema.exception.ProcessosDePreRequisitosException;
import br.gov.ms.imasul.siriema.repository.ProcessoOutorgaRepository;
import br.gov.ms.sgi.crud.bo.BaseBO;
import br.gov.ms.sgi.crud.bo.IBaseBO;
import br.gov.ms.sgi.crud.dao.query.BaseQuery;
import br.gov.ms.sgi.crud.dao.query.DefaultPaging;
import br.gov.ms.sgi.crud.dao.query.DefaultSorting;
import br.gov.ms.sgi.crud.dao.query.QueryPaging;
import br.gov.ms.sgi.crud.exception.SGIErrorException;
import br.gov.ms.sgi.crud.exception.SGIException;
import br.gov.ms.sgi.crud.exception.SGIException.Level;
import org.apache.commons.collections.CollectionUtils;


/**
 *
 */
@Default
@Stateless(name = "ProcessoOutorgaBO")
@Local(IProcessoOutorgaBO.class)
public class ProcessoOutorgaBO extends BaseBO<Outorga> implements IProcessoOutorgaBO {

    @EJB IBaseBO<ProcessoOutorgaDeclaracaoUso> processoOutorgaDeclaracaoUsoBO;
    @EJB IProcessoAdministrativoDocumentoBO processoAdministrativoDocumentoBO;
    @EJB IProcessoAdministrativoBO processoAdministrativoBO;
    @EJB IOficioPendenciaBO oficioPendenciaBO;
    @EJB ISequenciaBO sequenciaBO;
    @Inject PapelBO papelBO;
    @Inject UFERMSBO ufermsBO;
    @Inject TipoArrecadacaoBoletoBO tipoArrecadacaoBoletoBO;
    @Inject ProcessoOutorgaRepository processoOutorgaRepository;
    @EJB IPessoaDocumentoBO pessoaDocumentoBO;
    @EJB IPessoaBO pessoaBO;
    @EJB IProcessoAdministrativoPendenciaBO processoAdministrativoPendenciaBO;
    @EJB IPortariaOutorgaBO portariaOutorgaBO;
    @EJB IDocumentoBO documentoBO;
    @EJB IDeclaracaoUsoBO declaracaoUsoBO;
    @EJB ICentroInformacaoBO centroInformacaoBO;
    @EJB ITipoProcessoOutorgaBO tipoProcessoOutorgaBO;

    private CentroInformacao centroInformacaoCAT;

    private static final String NEWLINE = System.getProperty("line.separator");
    private static final String TIPOARRECADACAOBOLETO = "047";
    private static final String TRANSF = "TRANSF";

    /**
     *
     */
    private void insertConfiguracaoUsoOutorgas(Outorga model, List<ProcessoOutorgaDeclaracaoUso> outorgaDeclaracoesUso) throws SGIException {

    	if(CollectionUtils.isEmpty(model.getOutorgaDeclaracoesUso())){
			model.setOutorgaDeclaracoesUso(new ArrayList<ProcessoOutorgaDeclaracaoUso>());
		}else{
			model.getOutorgaDeclaracoesUso().clear();
		}

		if(CollectionUtils.isNotEmpty(outorgaDeclaracoesUso)) {
			ProcessoOutorgaDeclaracaoUso processoOutorgaDeclaracaoUso;
			for (ProcessoOutorgaDeclaracaoUso item : outorgaDeclaracoesUso) {
				processoOutorgaDeclaracaoUso = new ProcessoOutorgaDeclaracaoUso();
				processoOutorgaDeclaracaoUso.setMemoriaCalculoDisponibilidadeHidrica(item.getMemoriaCalculoDisponibilidadeHidrica());
				processoOutorgaDeclaracaoUso.setDeclaracaoUso(item.getDeclaracaoUso());
				processoOutorgaDeclaracaoUso.setProcessoOutorga(model);
				model.getOutorgaDeclaracoesUso().add(processoOutorgaDeclaracaoUso);
			}
		}

		super.save(model);

	}

	@Override
	public Outorga saveEtapaDeclaracaoUso(Outorga model,
			List<ProcessoOutorgaDeclaracaoUso> declaracoesUsoProcessoOutorga,
			List<ProcessoAdministrativoParticipe> participesProcessoOutorga) throws SGIException{
		try{

            configureParticipesToPersiste(model);

			copyAndSaveDadosParticipesDeProcessoAnteriorSePossuiPreRequisito(model, participesProcessoOutorga);

			copyDadosParticipesDeProcessoAnteriorSePossuiProcessoRenovacao(model, participesProcessoOutorga);

			model = super.save(model);

			insertConfiguracaoUsoOutorgas(model, declaracoesUsoProcessoOutorga);

			return model;
		} catch (Exception e) {
			throw new SGIErrorException(e.getMessage());
		}
	}

	private void copyDadosParticipesDeProcessoAnteriorSePossuiProcessoRenovacao(Outorga model, List<ProcessoAdministrativoParticipe> participesProcessoOutorga) {
		if(model.getProcessoOutorgaRenovacao() != null && !model.isPersistent()) {
			List<ProcessoAdministrativoParticipe> participesProcessoPreRequisito = model.getProcessoOutorgaRenovacao().getProcessoAdministrativoParticipes();

			for (ProcessoAdministrativoParticipe processoAdministrativoParticipe : participesProcessoPreRequisito) {
				if (!participesProcessoOutorga.contains(processoAdministrativoParticipe)) {
					participesProcessoOutorga.add(processoAdministrativoParticipe);
				}
			}
			processoAdministrativoBO.save(model, participesProcessoPreRequisito);
		}
	}

	@Override
	public Outorga saveEtapaProcessoTransferencia(Outorga model, List<ProcessoAdministrativoParticipe> participesProcessoOutorga) throws SGIException {
		try{

			configureParticipesToPersiste(model);

			copyAndSaveDadosParticipesDeProcessoAnteriorSeForTransferencia(model, participesProcessoOutorga);

			model = super.save(model);

			return model;
		} catch (Exception e) {
			throw new SGIErrorException(e.getMessage());
		}
	}

	@Override
	public List<Outorga> findAllBySituacao(SituacaoOutorga situacao) throws SGIException {
		Map<String, Object> filters = new HashMap<String, Object>();
		filters.put("situacaoOutorga", situacao);

		return dao.findAllByFilter(Outorga.class, filters, new DefaultSorting(), new DefaultPaging());
	}

	@Override
	public Outorga saveEtapaParticipes(Outorga model,List<ProcessoAdministrativoParticipe> listProcessoAdministrativoParticipes) throws SGIException{
		try {
			processoAdministrativoBO.save(model, listProcessoAdministrativoParticipes);
			return model;
		} catch (Exception e) {
			throw new SGIErrorException(e.getMessage());
		}
	}

	@Override
	public ProcessoOutorgaDeclaracaoUso findProcessoOutorgaDeclaracaoUsoByProcessoAndDeclaracao(Outorga outorga, DeclaracaoUso declaracaoUso) throws SGIException {
		Map<String, Object> filters = new HashMap<String, Object>();
		filters.put("processoOutorga", outorga);
		filters.put("declaracaoUso", declaracaoUso);

		return dao.findOneByFilter(ProcessoOutorgaDeclaracaoUso.class, filters);
	}

	@Override
	public ProcessoOutorgaDeclaracaoUso findProcessoOutorgaDeclaracaoUsoByDeclaracaoAndSituacaoProcesso(SituacaoOutorga situacao, DeclaracaoUso declaracaoUso) throws SGIException {
		Map<String, Object> filters = new HashMap<String, Object>();
		filters.put("processoOutorga.situacaoOutorga", situacao);
		filters.put("declaracaoUso", declaracaoUso);

		return dao.findOneByFilter(ProcessoOutorgaDeclaracaoUso.class, filters);
	}

	@Override
	public Outorga saveEtapaDocumentos(Outorga model, List<ProcessoAdministrativoDocumento> listProcessoOutorgaDocumentos,
			List<ProcessoAdministrativoDocumento> listProcessoOutorgaDocumentosComplementares ,Map<ProcessoAdministrativoParticipe, List<PessoaDocumento>> mapParticipesDocumento) throws SGIException{
		try {
			deleteAllProcessoOutorgaDocumentos(model);
			model.getProcessoAdministrativoDocumentos().clear();
			model.getProcessoAdministrativoParticipes().clear();

			List<ProcessoAdministrativoDocumento> documentosComAnexo= new ArrayList<ProcessoAdministrativoDocumento>();

			for(ProcessoAdministrativoDocumento processoOutorgaDocumento : listProcessoOutorgaDocumentos){
				if(processoOutorgaDocumento.getArquivo()!= null || (processoOutorgaDocumento.getObrigatorio() != null && processoOutorgaDocumento.getObrigatorio())){
					if(processoOutorgaDocumento.isPersistent()){
						ObjectUtil.deepResetID(processoOutorgaDocumento);
					}
					documentosComAnexo.add(processoOutorgaDocumento);
				}
			}

			List<ProcessoAdministrativoDocumento> complementaresArquivo = new ArrayList<ProcessoAdministrativoDocumento>();

			for(ProcessoAdministrativoDocumento processoOutorgaDocumentoComplementar : listProcessoOutorgaDocumentosComplementares){
				if(processoOutorgaDocumentoComplementar.getArquivo()!=null){
					if(processoOutorgaDocumentoComplementar.isPersistent()){
						ObjectUtil.deepResetID(processoOutorgaDocumentoComplementar);
					}
					complementaresArquivo.add(processoOutorgaDocumentoComplementar);
				}
			}

			for (Entry<ProcessoAdministrativoParticipe, List<PessoaDocumento>> map : mapParticipesDocumento.entrySet()) {
				pessoaDocumentoBO.save(map.getKey().getPessoa(), map.getValue());
			}

			for (Entry<ProcessoAdministrativoParticipe, List<PessoaDocumento>> map : mapParticipesDocumento.entrySet()) {
				for (PessoaDocumento pd : map.getValue()) {
					if(pd.getArquivo() != null){
						ProcessoAdministrativoDocumento processoAdministrativoDocumento =
									new ProcessoAdministrativoDocumento(
											map.getKey().getProcessoAdministrativo(),
											pd.getDocumento()
											);
						processoAdministrativoDocumento.setArquivo(pd.getArquivo());
						processoAdministrativoDocumento.setPessoa(pd.getPessoa());
						processoAdministrativoDocumento = processoAdministrativoDocumentoBO.save(processoAdministrativoDocumento);
						model.getProcessoAdministrativoDocumentos().add(processoAdministrativoDocumento);
					}
				}
			}

			model.getProcessoAdministrativoDocumentos().addAll(documentosComAnexo);
			model.getProcessoAdministrativoDocumentos().addAll(complementaresArquivo);

			model = super.save(model);
			model.getProcessoAdministrativoParticipes().addAll(processoAdministrativoBO.getProcessoAdministrativoParticipes(model));
			return model;
		} catch (Exception e) {
			throw new SGIErrorException(e.getMessage());
		}
	}
	
	@Override
	public Outorga concluirProcessoOutorga(Outorga model, Map<ProcessoAdministrativoParticipe, List<PessoaDocumento>> mapParticipesDocumento) throws SGIException{
		try {
			validarProcessoPreRequisito(model);
			validarProcessoTransferencia(model);
            validaDeclaracaoUso(model);
            validaParticipes(model);
            validaDocumentosObrigatorios(model);
            validarDurhsAnexadasNoProcesso(model);
            validaDocumentoPessoa(model, mapParticipesDocumento);

            respondeOficio(model);
            resolvePendencias(model);
            return setupConcluir(model);
        } catch (ProcessoOutourgaComDURHComSituacaoEmRetificacaoException e) {
            throw e;
		} catch (ProcessoPreRequisitoEJBException e) {
			throw e;
		} catch (ProcessoTransferidoEJBException e) {
			throw e;
		} catch (SGIErrorException e) {
			throw e;
		} catch (Exception e) {
			e.printStackTrace();
			throw new SGIErrorException(e.getMessage());
		}
	}

	private void validarProcessoPreRequisito(Outorga model) {
    	if (model.getProcessoOutorgaPreventiva() != null) {
			List<Outorga> processosOutorga = findAllProcessosOutorgasByPreRequisito(model.getProcessoOutorgaPreventiva());
			for (Outorga outorga : processosOutorga) {
				if (!outorga.equals(model) && SituacaoOutorga.CRIADO.equals(outorga.getSituacaoOutorga())) {
					throw new ProcessoPreRequisitoEJBException("Não é possível concluir este processo, pois o processo " + model.getProcessoOutorgaPreventiva().getNumero() +
							" deferido anteriormente, já foi utilizado no processo " + outorga.getNumero() +
							". Favor excluí-lo e criar um novo com outro processo deferido anteriormente.");
				}
			}
		}
	}

	private void validarProcessoTransferencia(Outorga model) {
		if (model.getProcessoOutorgaTransferido() != null) {
			List<Outorga> processosOutorga = findAllProcessosOutorgasByProcessoTransferido(model.getProcessoOutorgaTransferido());
			for (Outorga outorga : processosOutorga) {
				if (!outorga.equals(model) && SituacaoOutorga.CRIADO.equals(outorga.getSituacaoOutorga())) {
					throw new ProcessoTransferidoEJBException("Não é possível concluir este processo, pois o processo " + model.getProcessoOutorgaTransferido().getNumero() +
							" ao qual está requisitando a transferência, já foi utilizado no processo de transferência " + outorga.getNumero() +
							". Favor excluí-lo e criar um novo com outro processo a ser transferido.");
				}
			}
		}
	}

	private void validarDurhsAnexadasNoProcesso(Outorga model) {
    	if (model.getProcessoOutorgaPreventiva() == null
				&& model.getProcessoOutorgaTransferido() == null
				&& model.getProcessoOutorgaRenovacao() == null
				&& SituacaoOutorga.INCOMPLETO.equals(model.getSituacaoOutorga())) {
			final List<DeclaracaoUso> declaracaoUsos = getDeclaracoesUsoByProcessoOutorga(model);
			final List<Outorga> processosOutorga = findAllProcessosOutorgaComDurhsAnexadas(model, declaracaoUsos);
			if (processosOutorga != null && !processosOutorga.isEmpty()) {
				throw new SGIErrorException("Não é possível concluir este processo, pois esta(s) DURH(s) já está(ão) inserida(s) em outro processo já criado. Verifique!");
			}
		}
	}

	private void respondeOficio(Outorga model) {
		List<OficioPendencia> oficios = oficioPendenciaBO.findAllByProcessoAdministrativo(model);
		for (OficioPendencia oficioPendencia : oficios) {
			if (SituacaoOficioPendencia.ENVIADO.equals(oficioPendencia.getSituacao())) {
				oficioPendencia.setSituacao(SituacaoOficioPendencia.RESPONDIDO);
				oficioPendencia.setDataResposta( new Date() );
				oficioPendenciaBO.save(oficioPendencia);
			}
		}

		model.getOficioPendencias().clear();
		model.getOficioPendencias().addAll(oficios);
	}

    public void resolvePendencias(Outorga model) {
        List<ProcessoAdministrativoPendencia> pendencias = processoAdministrativoPendenciaBO
                .findAllByProcessoAdministrativoAndSituacao(model,
                        SituacaoPendencia.ABERTA);

        if (pendencias != null && !pendencias.isEmpty()) {
            for (ProcessoAdministrativoPendencia processoAdministrativoPendencia : pendencias) {
                processoAdministrativoPendencia.setSituacao(SituacaoPendencia.RESOLVIDA);
                processoAdministrativoPendencia.setDataFinalizacao(new Date());
                processoAdministrativoPendenciaBO.save(processoAdministrativoPendencia);
            }
        }
    }

	private void validaDocumentoPessoa(Outorga model, Map<ProcessoAdministrativoParticipe, List<PessoaDocumento>> mapParticipesDocumento) {

		removeObrigatoriedadeParaRequerenteAnteriorTransferencia(model, mapParticipesDocumento);

		for (Entry<ProcessoAdministrativoParticipe, List<PessoaDocumento>> map : mapParticipesDocumento.entrySet()) {
			List<PessoaDocumento> pessoaDocumentos = map.getValue();

			for (PessoaDocumento pessoaDocumento : pessoaDocumentos) {
				if (pessoaDocumento.getArquivo() == null) {
					throw new SGIErrorException("Todos os documentos obrigatórios devem ser "
							+ "informados antes da conclusão da solicitação do Processo de Outorga, verifique e anexe os documentos solicitados.");
				}
			}
		}

	}

	private void removeObrigatoriedadeParaRequerenteAnteriorTransferencia(Outorga model, Map<ProcessoAdministrativoParticipe, List<PessoaDocumento>> mapParticipesDocumento) {
		Iterator<ProcessoAdministrativoParticipe> itr = mapParticipesDocumento.keySet().iterator();
		while (itr.hasNext()) {
			ProcessoAdministrativoParticipe participe = (ProcessoAdministrativoParticipe) itr.next();

			if (ehProcessoTransferencia(model) && validaParticipesDentroDoProcessoOutorgaTransferido(model, participe)){
				itr.remove();
			}
		}
	}

	private boolean validaParticipesDentroDoProcessoOutorgaTransferido(Outorga model, ProcessoAdministrativoParticipe participe) {
		for (ProcessoAdministrativoParticipe processoAdministrativoParticipe : model.getProcessoOutorgaTransferido().getProcessoAdministrativoParticipes()) {
			if (processoAdministrativoParticipe.getPessoa().equals(participe.getPessoa()) && processoAdministrativoParticipe.getPapel().equals(participe.getPapel())){
				return true;
			}
		}
		return false;
	}

	private boolean ehProcessoTransferencia(Outorga model) {
		if (TRANSF.equals(model.getTipoProcesso().getSigla())) {
			return true;
		}
		return false;
	}

	private void validaDeclaracaoUso(Outorga model) {
		List<ProcessoOutorgaDeclaracaoUso> processosOutorgaDeclaracaoUso = getProcessoOutorgaDeclaracaoUso(model);
		for (ProcessoOutorgaDeclaracaoUso processoOutorgaDeclaracaoUso : processosOutorgaDeclaracaoUso) {
			if(model.isEmRetificacao()) {
				if (SituacaoDeclaracaoUso.EM_RETIFICACAO.equals(processoOutorgaDeclaracaoUso.getDeclaracaoUso().getSituacao())) {
					throw new ProcessoOutourgaComDURHComSituacaoEmRetificacaoException("Exite(m) DURH(s) anexada(s) a este processo em situação igual a Em Retificação, retorne a(s) DURH(s) e conclua as alterações no botão Enviar.");
				}
			}
			if (processoOutorgaDeclaracaoUso.getDeclaracaoUso().getTipoPontoInterferencia().equals(TipoPontoInterferencia.BARRAMENTO)) {
				if(processoOutorgaDeclaracaoUso.getDeclaracaoUso().getPontoInterferencia() instanceof Barramento){
					Barramento barramento = (Barramento)processoOutorgaDeclaracaoUso.getDeclaracaoUso().getPontoInterferencia();
					if (barramento.getVazaoDefluente() == null) {
						throw new SGIErrorException("Toda DURH com Ponto de Interferência igual a "
								+ "Barramento deve ter o campo Vazão Defluente preenchido. Corrija sua DURH para continuar.");
					}
				}
			}
			if(declaracaoUsoComVazaoInsignificante(processoOutorgaDeclaracaoUso)){
				throw new SGIErrorException("Não é possível concluir a Solicitação de Outorga, existem DURHs anexadas" +
						" ao processo em situação de vazão Insignificante. Verifique.");
			}
		}
	}

	private boolean declaracaoUsoComVazaoInsignificante(ProcessoOutorgaDeclaracaoUso processoOutorgaDeclaracaoUso){
		return getSituacaoDURH(processoOutorgaDeclaracaoUso).equals(SituacaoDeclaracaoUso.ENVIADA)
				|| getSituacaoDURH(processoOutorgaDeclaracaoUso).equals(SituacaoDeclaracaoUso.VALIDADA);
	}

	private SituacaoDeclaracaoUso getSituacaoDURH(ProcessoOutorgaDeclaracaoUso processoOutorgaDeclaracaoUso){
		return processoOutorgaDeclaracaoUso.getDeclaracaoUso().getSituacao();
	}


	private void validaDocumentosObrigatorios(Outorga model) throws IOException {

		List<ProcessoOutorgaDeclaracaoUso> outorgaDeclaracaoUsos = this.getProcessoOutorgaDeclaracaoUso(model);
		List<TipoFinalidadeUso> finalidadeUsos = new ArrayList<>();
		List<TipoPontoInterferencia> pontoInterferencias = new ArrayList<>();

		for(ProcessoOutorgaDeclaracaoUso pod: outorgaDeclaracaoUsos){
			finalidadeUsos.add(pod.declaracaoUso.getTipoFinalidadeUso());
			pontoInterferencias.add(pod.getDeclaracaoUso().getTipoPontoInterferencia());
		}

		Set<Documento> documentosRequerido = new TreeSet<Documento>();
		for(TipoProcessoOutorgaDocumento tpod : ((TipoProcessoOutorga) model.getTipoProcesso()).getTipoProcessoOutorgaDocumentos()){
			if(tpod.getObrigatorio() != null){
				if(tpod.getObrigatorio()){
					documentosRequerido.add(tpod.getDocumento());
				}
			}
		}

		List<ConfiguracaoOutorgaPonto> configuracaoOutorgaPontos = ((TipoProcessoOutorga)model.getTipoProcesso()).getConfiguracaoOutorgaPontos();
		for(ConfiguracaoOutorgaPonto cop: configuracaoOutorgaPontos){
			for(OutorgaPontoDocumento opd: cop.getOutorgaPontoDocumentos()){
				if(opd.getObrigatorio() != null){
					if(opd.getObrigatorio() && pontoInterferencias.contains(cop.getTipoPontoInterferencia())){
						documentosRequerido.add(opd.getDocumento());
					}
				}
			}
			for(ConfiguracaoPontoFinalidade cpf: cop.getConfiguracaoPontoFinalidades()){
				for(PontoFinalidadeDocumento pfd: cpf.getPontoFinalidadeDocumentos()){
					if(pfd.getObrigatorio() != null){
						if(pfd.getObrigatorio() && pontoInterferencias.contains(cop.getTipoPontoInterferencia()) && finalidadeUsos.contains(cpf.getTipoFinalidadeUso())){
							documentosRequerido.add(pfd.getDocumento());
						}
					}
				}
			}
		}

		for(ProcessoAdministrativoDocumento pad: model.getProcessoAdministrativoDocumentos()){
			if (pad.getObrigatorio() != null && pad.getObrigatorio() && (!documentosRequerido.contains(pad.getDocumento()) || documentosRequerido.isEmpty())) {
				documentosRequerido.add(pad.getDocumento());
			}
		}

		if(!documentosRequerido.isEmpty()) {
			boolean faltaDocumento = true;
			for(ProcessoAdministrativoDocumento pad: model.getProcessoAdministrativoDocumentos()){
				if (pad.getArquivo() != null) {
					File arquivo = FileSystemUtil.getFileFromURL(pad.getArquivo());
					if (pad.getArquivo() != null && arquivo.exists() && !pad.getArquivo().isEmpty()) {
						documentosRequerido.remove(pad.getDocumento());
					}
				}
				if(documentosRequerido.isEmpty()){
					faltaDocumento = false;
					break;
				}
			}
			if(faltaDocumento && !documentosRequerido.isEmpty()){
				throw new SGIErrorException("Existem documentos que são obrigatórios para esse Tipo de Processo e não foram preenchidos.");
			}
		}
	}

	private void validaParticipes(Outorga model) {
		List<ProcessoAdministrativoParticipe> participes = model.getProcessoAdministrativoParticipes();
		if(!participes.isEmpty()){

			boolean temRequerente = false;
			boolean temRequerenteTransferencia = false;
			boolean temResponsavelTecnico = false;

			StringBuffer mensagemErro = new StringBuffer();

			for(ProcessoAdministrativoParticipe pap: participes){

				if (pap.getPapel().equals(papelBO.getRequerente())) temRequerente = true;

				if (pap.getPapel().equals(papelBO.getRequerenteTransferencia())) temRequerenteTransferencia = true;

				if (pap.getPapel().equals(papelBO.getResponsavelTecnico())) temResponsavelTecnico = true;
			}

			if (model.getProcessoOutorgaTransferido() != null) {
				if (!temRequerente) mensagemErro.append("Não foi informado o Requerente Anterior desse Processo." + NEWLINE);

				if (!temRequerenteTransferencia) mensagemErro.append("Não foi informado o Requerente da Transferência desse Processo." + NEWLINE);
			} else {
				if (!temRequerente) mensagemErro.append("Não foi informado o Requerente desse Processo." + NEWLINE);
			}

			if (!temResponsavelTecnico) mensagemErro.append("Não foi informado o Responsável Técnico desse Processo.");

			if (mensagemErro.length() > 0) throw new SGIErrorException(mensagemErro.toString());

		} else {
			throw new SGIErrorException("Não foi informado os Participes do Processo.");
		}
	}



	private synchronized Outorga setupConcluir(Outorga model) {
		if (model.getNumero() == null) {
			zerarSequenciaProcessoOutorga();
			String numeroProcesso = sequenciaBO.getNextValue ("ProcessoOutorga.numero", '0', 7);
			model.setNumero("PRE" + numeroProcesso +"/"+ (Calendar.getInstance().get(Calendar.YEAR)));

		}
		//essa regra foi incluída em 05/08/2021 - Antes disso a cada conclusão o sistema atualizava a data de início com a data atual. Se atentar a isso para fins de relatório.
		if(model.getDataInicio() == null) {
			model.setDataInicio(new Date());
		}

		model.setSituacaoOutorga(SituacaoOutorga.CRIADO);
		model.setDataEdicao(new Date());
		model.setDataLiberacaoRetificacao(null);
		model.setTecnicoLiberacaoRetificacao(null);

		if(!model.isEmRetificacao()){
			configuraSituacaoPagamento(model);
		}

		Outorga outorgaResult = super.save(model);

		//envia dados para registrar blockchain
		/*BlockchainResponseDTO response = registraBlockchainOutorga(outorgaResult, true);

		if ((!response.getHttpPStatus().equals("200")) && (!response.getHttpPStatus().equals("201"))) {
			throw new SGIException("Erro ao registrar blockchain: "+response.getMessage(), SGIException.Level.ERROR);
		}*/

		return outorgaResult;
	}

	public void registraBlockchainOutorga(Outorga model, boolean desconectar) {
		try
		{
			ProcessoOutorgaRequestDTO processoOutorgaRequestDTO = new ProcessoOutorgaRequestDTO();
			processoOutorgaRequestDTO.setArquivosCopiado(model.getArquivosCopiado());
			processoOutorgaRequestDTO.setDataAprovacao(model.getDataAprovacao());
			processoOutorgaRequestDTO.setDataCumprimento(model.getDataCumprimento());
			processoOutorgaRequestDTO.setDataLiberacao(model.getDataLiberacao());
			processoOutorgaRequestDTO.setHashBlockchain(model.getNumeroProtocoloSPI());
			processoOutorgaRequestDTO.setId(model.getId());
			processoOutorgaRequestDTO.setNumeroProtocoloSPI(model.getNumeroProtocoloSPI());

			List<ProcessoOutorgaDeclaracaoUsoRequestDTO> listProcessoOutorgaDeclaracaoUsoRequestDTO = new ArrayList<ProcessoOutorgaDeclaracaoUsoRequestDTO>();
			for (int k = 0; k < model.getOutorgaDeclaracoesUso().size(); k++) {

				ProcessoOutorgaDeclaracaoUsoRequestDTO processoOutorgaDeclaracaoUsoRequestDTO = new ProcessoOutorgaDeclaracaoUsoRequestDTO();

				MemoriaCalculoDisponibilidadeHidricaRequestDTO memoriaCalculoDisponibilidadeHidricaRequestDTO = new MemoriaCalculoDisponibilidadeHidricaRequestDTO();
				if (model.getOutorgaDeclaracoesUso().get(k).getMemoriaCalculoDisponibilidadeHidrica() != null) {
					if (model.getOutorgaDeclaracoesUso().get(k).getMemoriaCalculoDisponibilidadeHidrica().getTecnico() != null) {
						PessoaRequestDTO tecnico = new PessoaRequestDTO();
						tecnico.setCaixaPostal(model.getOutorgaDeclaracoesUso().get(k).getMemoriaCalculoDisponibilidadeHidrica().getTecnico().getCaixaPostal());
						tecnico.setCep(model.getOutorgaDeclaracoesUso().get(k).getMemoriaCalculoDisponibilidadeHidrica().getTecnico().getCep());
						tecnico.setCidade(model.getOutorgaDeclaracoesUso().get(k).getMemoriaCalculoDisponibilidadeHidrica().getTecnico().getCidade());
						tecnico.setComplemento(model.getOutorgaDeclaracoesUso().get(k).getMemoriaCalculoDisponibilidadeHidrica().getTecnico().getComplemento());
						tecnico.setDataCadastro(model.getOutorgaDeclaracoesUso().get(k).getMemoriaCalculoDisponibilidadeHidrica().getTecnico().getDataCadastro());
						tecnico.setDataRegimeEspecial(model.getOutorgaDeclaracoesUso().get(k).getMemoriaCalculoDisponibilidadeHidrica().getTecnico().getDataRegimeEspecial());
						tecnico.setEmail(model.getOutorgaDeclaracoesUso().get(k).getMemoriaCalculoDisponibilidadeHidrica().getTecnico().getEmail());
						tecnico.setEmailAlternativo(model.getOutorgaDeclaracoesUso().get(k).getMemoriaCalculoDisponibilidadeHidrica().getTecnico().getEmailAlternativo());
						tecnico.setEndereco(model.getOutorgaDeclaracoesUso().get(k).getMemoriaCalculoDisponibilidadeHidrica().getTecnico().getEndereco());
						tecnico.setEstado(model.getOutorgaDeclaracoesUso().get(k).getMemoriaCalculoDisponibilidadeHidrica().getTecnico().getEstado());
						tecnico.setFax(model.getOutorgaDeclaracoesUso().get(k).getMemoriaCalculoDisponibilidadeHidrica().getTecnico().getFax());
						tecnico.setFaxAlternativo(model.getOutorgaDeclaracoesUso().get(k).getMemoriaCalculoDisponibilidadeHidrica().getTecnico().getFaxAlternativo());
						tecnico.setMunicipio(model.getOutorgaDeclaracoesUso().get(k).getMemoriaCalculoDisponibilidadeHidrica().getTecnico().getMunicipio());
						tecnico.setNacionalidade(model.getOutorgaDeclaracoesUso().get(k).getMemoriaCalculoDisponibilidadeHidrica().getTecnico().getNacionalidade());
						tecnico.setNomePessoa(model.getOutorgaDeclaracoesUso().get(k).getMemoriaCalculoDisponibilidadeHidrica().getTecnico().getNomePessoa());
						tecnico.setNomeRazao(model.getOutorgaDeclaracoesUso().get(k).getMemoriaCalculoDisponibilidadeHidrica().getTecnico().getNomeRazao());
						tecnico.setNumeroIdentificacao(model.getOutorgaDeclaracoesUso().get(k).getMemoriaCalculoDisponibilidadeHidrica().getTecnico().getNumeroIdentificacao());
						tecnico.setPais(model.getOutorgaDeclaracoesUso().get(k).getMemoriaCalculoDisponibilidadeHidrica().getTecnico().getPais());
						tecnico.setPeriodoPagamentoRegimeEspecial(model.getOutorgaDeclaracoesUso().get(k).getMemoriaCalculoDisponibilidadeHidrica().getTecnico().getPeriodoPagamentoRegimeEspecial());
						tecnico.setPeriodoRegimeEspecial(model.getOutorgaDeclaracoesUso().get(k).getMemoriaCalculoDisponibilidadeHidrica().getTecnico().getPeriodoRegimeEspecial());
						tecnico.setPermitirVerCarRT(model.getOutorgaDeclaracoesUso().get(k).getMemoriaCalculoDisponibilidadeHidrica().getTecnico().isPermitirVerCarRT());
						tecnico.setPorte(model.getOutorgaDeclaracoesUso().get(k).getMemoriaCalculoDisponibilidadeHidrica().getTecnico().getPorte());
						tecnico.setProvincia(model.getOutorgaDeclaracoesUso().get(k).getMemoriaCalculoDisponibilidadeHidrica().getTecnico().getProvincia());
						tecnico.setStatus(model.getOutorgaDeclaracoesUso().get(k).getMemoriaCalculoDisponibilidadeHidrica().getTecnico().getStatus());
						tecnico.setStatusRegimeEspecial(model.getOutorgaDeclaracoesUso().get(k).getMemoriaCalculoDisponibilidadeHidrica().getTecnico().getStatusRegimeEspecial());
						tecnico.setTelefone(model.getOutorgaDeclaracoesUso().get(k).getMemoriaCalculoDisponibilidadeHidrica().getTecnico().getTelefone());
						tecnico.setTelefoneAlternativo1(model.getOutorgaDeclaracoesUso().get(k).getMemoriaCalculoDisponibilidadeHidrica().getTecnico().getTelefoneAlternativo1());
						tecnico.setTelefoneAlternativo2(model.getOutorgaDeclaracoesUso().get(k).getMemoriaCalculoDisponibilidadeHidrica().getTecnico().getTelefoneAlternativo2());
						tecnico.setTipo(model.getOutorgaDeclaracoesUso().get(k).getMemoriaCalculoDisponibilidadeHidrica().getTecnico().getTipo());

						if (model.getOutorgaDeclaracoesUso().get(k).getMemoriaCalculoDisponibilidadeHidrica().getTecnico().getUser() != null) {
							UsuarioRequestDTO usuario = new UsuarioRequestDTO();
							usuario.setActive(model.getOutorgaDeclaracoesUso().get(k).getMemoriaCalculoDisponibilidadeHidrica().getTecnico().getUser().getActive());
							usuario.setAdministradorAplicativoFiscalizacao(model.getOutorgaDeclaracoesUso().get(k).getMemoriaCalculoDisponibilidadeHidrica().getTecnico().getUser().getAdministradorAplicativoFiscalizacao());
							usuario.setAdministrator(model.getOutorgaDeclaracoesUso().get(k).getMemoriaCalculoDisponibilidadeHidrica().getTecnico().getUser().getAdministrator());
							usuario.setBloqueado(model.getOutorgaDeclaracoesUso().get(k).getMemoriaCalculoDisponibilidadeHidrica().getTecnico().getUser().getBloqueado());
							usuario.setChangePassword(model.getOutorgaDeclaracoesUso().get(k).getMemoriaCalculoDisponibilidadeHidrica().getTecnico().getUser().getChangePassword());
							usuario.setDescription(model.getOutorgaDeclaracoesUso().get(k).getMemoriaCalculoDisponibilidadeHidrica().getTecnico().getUser().getDescription());
							usuario.setEmail(model.getOutorgaDeclaracoesUso().get(k).getMemoriaCalculoDisponibilidadeHidrica().getTecnico().getUser().getEmail());
							usuario.setGroup(model.getOutorgaDeclaracoesUso().get(k).getMemoriaCalculoDisponibilidadeHidrica().getTecnico().getUser().getGroup());
							usuario.setLogin(model.getOutorgaDeclaracoesUso().get(k).getMemoriaCalculoDisponibilidadeHidrica().getTecnico().getUser().getLogin());

							if (model.getOutorgaDeclaracoesUso().get(k).getMemoriaCalculoDisponibilidadeHidrica().getTecnico().getUser().getModule() != null) {
								ModuloRequestDTO modulo = new ModuloRequestDTO();
								modulo.setActive(model.getOutorgaDeclaracoesUso().get(k).getMemoriaCalculoDisponibilidadeHidrica().getTecnico().getUser().getModule().getActive());
								modulo.setCode(model.getOutorgaDeclaracoesUso().get(k).getMemoriaCalculoDisponibilidadeHidrica().getTecnico().getUser().getModule().getCode());
								modulo.setDescription(model.getOutorgaDeclaracoesUso().get(k).getMemoriaCalculoDisponibilidadeHidrica().getTecnico().getUser().getModule().getDescription());
								modulo.setName(model.getOutorgaDeclaracoesUso().get(k).getMemoriaCalculoDisponibilidadeHidrica().getTecnico().getUser().getModule().getName());
								modulo.setSystem(model.getOutorgaDeclaracoesUso().get(k).getMemoriaCalculoDisponibilidadeHidrica().getTecnico().getUser().getModule().getSystem());
								usuario.setModule(modulo);
							}

							usuario.setName(model.getOutorgaDeclaracoesUso().get(k).getMemoriaCalculoDisponibilidadeHidrica().getTecnico().getUser().getName());
							usuario.setPassword(model.getOutorgaDeclaracoesUso().get(k).getMemoriaCalculoDisponibilidadeHidrica().getTecnico().getUser().getPassword());
							tecnico.setUser(usuario);
						}

						memoriaCalculoDisponibilidadeHidricaRequestDTO.setTecnico(tecnico);
					}

					memoriaCalculoDisponibilidadeHidricaRequestDTO.setStatusFila(model.getOutorgaDeclaracoesUso().get(k).getMemoriaCalculoDisponibilidadeHidrica().getStatusFila());
					memoriaCalculoDisponibilidadeHidricaRequestDTO.setDataRetornoFila(model.getOutorgaDeclaracoesUso().get(k).getMemoriaCalculoDisponibilidadeHidrica().getDataRetornoFila());
					memoriaCalculoDisponibilidadeHidricaRequestDTO.setDataEnvioFila(model.getOutorgaDeclaracoesUso().get(k).getMemoriaCalculoDisponibilidadeHidrica().getDataEnvioFila());
					memoriaCalculoDisponibilidadeHidricaRequestDTO.setDataCriacao(model.getOutorgaDeclaracoesUso().get(k).getMemoriaCalculoDisponibilidadeHidrica().getDataCriacao());

					processoOutorgaDeclaracaoUsoRequestDTO.setMemoriaCalculoDisponibilidadeHidrica(memoriaCalculoDisponibilidadeHidricaRequestDTO);
				}

				DeclaracaoUsoRequestDTO declaracaoUsoRequestDTO = new DeclaracaoUsoRequestDTO();
				declaracaoUsoRequestDTO.setCodigoSeguranca(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getCodigoSeguranca());

				List<ConfiguracaoVazaoCaptacaoRequestDTO> listConfiguracaoVazaoCaptacaoRequestDTO = new ArrayList<ConfiguracaoVazaoCaptacaoRequestDTO>();
				for (int g = 0; g < model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getConfiguracaoVazaoCaptacoes().size(); g++) {

					ConfiguracaoVazaoCaptacaoRequestDTO configuracaoVazaoCaptacaoRequestDTO = new ConfiguracaoVazaoCaptacaoRequestDTO();
					configuracaoVazaoCaptacaoRequestDTO.setAnoFim(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getConfiguracaoVazaoCaptacoes().get(g).getAnoFim());
					configuracaoVazaoCaptacaoRequestDTO.setAnoInicio(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getConfiguracaoVazaoCaptacoes().get(g).getAnoInicio());
					configuracaoVazaoCaptacaoRequestDTO.setCapacidade(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getConfiguracaoVazaoCaptacoes().get(g).getCapacidade());

					List<ConfiguracaoVazaoCaptacaoMesesAnoRequestDTO> listConfiguracaoVazaoCaptacaoMesesAnoRequestDTO = new ArrayList<ConfiguracaoVazaoCaptacaoMesesAnoRequestDTO>();
					for (int r = 0; r < model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getConfiguracaoVazaoCaptacoes().get(g).getConfiguracaoVazaoCaptacaoMesesAnos().size(); r++) {

						ConfiguracaoVazaoCaptacaoMesesAnoRequestDTO configuracaoVazaoCaptacaoMesesAnoRequestDTO = new ConfiguracaoVazaoCaptacaoMesesAnoRequestDTO();
						configuracaoVazaoCaptacaoMesesAnoRequestDTO.setId(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getConfiguracaoVazaoCaptacoes().get(g).getConfiguracaoVazaoCaptacaoMesesAnos().get(r).getId());
						configuracaoVazaoCaptacaoMesesAnoRequestDTO.setMesesAno(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getConfiguracaoVazaoCaptacoes().get(g).getConfiguracaoVazaoCaptacaoMesesAnos().get(r).getMesesAno());

						listConfiguracaoVazaoCaptacaoMesesAnoRequestDTO.add(r, configuracaoVazaoCaptacaoMesesAnoRequestDTO);
					}

					configuracaoVazaoCaptacaoRequestDTO.setConfiguracaoVazaoCaptacaoMesesAnos(listConfiguracaoVazaoCaptacaoMesesAnoRequestDTO);

					configuracaoVazaoCaptacaoRequestDTO.setDiaMes(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getConfiguracaoVazaoCaptacoes().get(g).getDiaMes());
					configuracaoVazaoCaptacaoRequestDTO.setHorasDia(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getConfiguracaoVazaoCaptacoes().get(g).getHorasDia());
					configuracaoVazaoCaptacaoRequestDTO.setId(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getConfiguracaoVazaoCaptacoes().get(g).getId());
					configuracaoVazaoCaptacaoRequestDTO.setMinutosDia(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getConfiguracaoVazaoCaptacoes().get(g).getMinutosDia());
					configuracaoVazaoCaptacaoRequestDTO.setUnidadeVazaoCaptacao(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getConfiguracaoVazaoCaptacoes().get(g).getUnidadeVazaoCaptacao());
					configuracaoVazaoCaptacaoRequestDTO.setVazaoMedia(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getConfiguracaoVazaoCaptacoes().get(g).getVazaoMedia());

					listConfiguracaoVazaoCaptacaoRequestDTO.add(g, configuracaoVazaoCaptacaoRequestDTO);
				}

				declaracaoUsoRequestDTO.setConfiguracaoVazaoCaptacoes(listConfiguracaoVazaoCaptacaoRequestDTO);

				declaracaoUsoRequestDTO.setDataCriacao(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getDataCriacao());
				declaracaoUsoRequestDTO.setDataEnvio(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getDataEnvio());
				declaracaoUsoRequestDTO.setDataRetificacao(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getDataRetificacao());
				declaracaoUsoRequestDTO.setDataValidacao(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getDataValidacao());

				FinalidadeUsoRequestDTO finalidadeUsoRequestDTO = new FinalidadeUsoRequestDTO();
				finalidadeUsoRequestDTO.setAnteriorADataDaResolucaoCERHMSQuarentaEQuatro(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getFinalidadeUso().getAnteriorADataDaResolucaoCERHMSQuarentaEQuatro());
				finalidadeUsoRequestDTO.setDbo(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getFinalidadeUso().getDbo());
				finalidadeUsoRequestDTO.setDescricaoTipoTratamento(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getFinalidadeUso().getDescricaoTipoTratamento());
				finalidadeUsoRequestDTO.setFosforoTotal(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getFinalidadeUso().getFosforoTotal());
				finalidadeUsoRequestDTO.setMediaDbo(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getFinalidadeUso().getMediaDbo());
				finalidadeUsoRequestDTO.setMediaFosforoTotal(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getFinalidadeUso().getMediaFosforoTotal());
				finalidadeUsoRequestDTO.setMediaNitrogenioAmoniacalTotal(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getFinalidadeUso().getMediaNitrogenioAmoniacalTotal());
				finalidadeUsoRequestDTO.setMediaTemperatura(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getFinalidadeUso().getMediaTemperatura());
				finalidadeUsoRequestDTO.setNitrogenioAmoniacalTotal(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getFinalidadeUso().getNitrogenioAmoniacalTotal());
				finalidadeUsoRequestDTO.setReusoAgua(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getFinalidadeUso().getReusoAgua());
				finalidadeUsoRequestDTO.setTemperatura(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getFinalidadeUso().getTemperatura());

				declaracaoUsoRequestDTO.setFinalidadeUso(finalidadeUsoRequestDTO);

				declaracaoUsoRequestDTO.setJustificativa(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getJustificativa());
				declaracaoUsoRequestDTO.setNumero(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getNumero());
				declaracaoUsoRequestDTO.setObservacoes(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getObservacoes());

				PontoInterferenciaRequestDTO pontoInterferenciaRequestDTO = new PontoInterferenciaRequestDTO();
				pontoInterferenciaRequestDTO.setAltimetria(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getPontoInterferencia().getAltimetria());

				if (model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getPontoInterferencia().getCorpoDagua() != null) {
					CorpoDaguaRequestDTO corpoDaguaRequestDTO = new CorpoDaguaRequestDTO();
					corpoDaguaRequestDTO.setAltimetria(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getPontoInterferencia().getCorpoDagua().getAltimetria());
					corpoDaguaRequestDTO.setCodigoOtto(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getPontoInterferencia().getCorpoDagua().getCodigoOtto());
					corpoDaguaRequestDTO.setDominioCorpoDagua(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getPontoInterferencia().getCorpoDagua().getDominioCorpoDagua());
					corpoDaguaRequestDTO.setExtensao(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getPontoInterferencia().getCorpoDagua().getExtensao());
					corpoDaguaRequestDTO.setGeometry(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getPontoInterferencia().getCorpoDagua().getGeometry());
					corpoDaguaRequestDTO.setNome(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getPontoInterferencia().getCorpoDagua().getNome());

					if (model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getPontoInterferencia().getCorpoDagua().getPadraoQualidade() != null) {
						PadraoQualidadeRequestDTO padraoQualidadeRequestDTO = new PadraoQualidadeRequestDTO();
						padraoQualidadeRequestDTO.setDboLim(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getPontoInterferencia().getCorpoDagua().getPadraoQualidade().getDboLim());
						padraoQualidadeRequestDTO.setId(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getPontoInterferencia().getCorpoDagua().getPadraoQualidade().getId());
						padraoQualidadeRequestDTO.setNome(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getPontoInterferencia().getCorpoDagua().getPadraoQualidade().getNome());

						corpoDaguaRequestDTO.setPadraoQualidade(padraoQualidadeRequestDTO);
					}

					corpoDaguaRequestDTO.setReservaTotalExplotavel(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getPontoInterferencia().getCorpoDagua().getReservaTotalExplotavel());
					corpoDaguaRequestDTO.setShapeFileDBF(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getPontoInterferencia().getCorpoDagua().getShapeFileDBF());
					corpoDaguaRequestDTO.setShapeFileSHP(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getPontoInterferencia().getCorpoDagua().getShapeFileSHP());
					corpoDaguaRequestDTO.setShapeFileSHX(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getPontoInterferencia().getCorpoDagua().getShapeFileSHX());
					corpoDaguaRequestDTO.setTipoCorpoDagua(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getPontoInterferencia().getCorpoDagua().getTipoCorpoDagua());
					corpoDaguaRequestDTO.setUnidadeVazao(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getPontoInterferencia().getCorpoDagua().getUnidadeVazao());
					corpoDaguaRequestDTO.setVazao(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getPontoInterferencia().getCorpoDagua().getVazao());
					corpoDaguaRequestDTO.setVolumeExplotavelAtual(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getPontoInterferencia().getCorpoDagua().getVolumeExplotavelAtual());

					pontoInterferenciaRequestDTO.setCorpoDagua(corpoDaguaRequestDTO);
				}


				if (model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getPontoInterferencia() != null) {
					pontoInterferenciaRequestDTO.setDescricaoCorpoDagua(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getPontoInterferencia().getDescricaoCorpoDagua());
					pontoInterferenciaRequestDTO.setGeometry(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getPontoInterferencia().getGeometry());
					pontoInterferenciaRequestDTO.setLatitude(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getPontoInterferencia().getLatitude());
					pontoInterferenciaRequestDTO.setLongitude(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getPontoInterferencia().getLongitude());
					pontoInterferenciaRequestDTO.setMunicipioPonto(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getPontoInterferencia().getMunicipioPonto());
					pontoInterferenciaRequestDTO.setPossuiLicensaAutorizacao(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getPontoInterferencia().getPossuiLicensaAutorizacao());
					pontoInterferenciaRequestDTO.setProjecaoLocalizacaoPonto(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getPontoInterferencia().getProjecaoLocalizacaoPonto());
					pontoInterferenciaRequestDTO.setReferencia(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getPontoInterferencia().getReferencia());
					pontoInterferenciaRequestDTO.setShapeFileDBF(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getPontoInterferencia().getShapeFileDBF());
					pontoInterferenciaRequestDTO.setShapeFileSHP(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getPontoInterferencia().getShapeFileSHP());
					pontoInterferenciaRequestDTO.setShapeFileSHX(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getPontoInterferencia().getShapeFileSHX());

					CorpoDaguaRequestDTO corpoDaguaRequest = new CorpoDaguaRequestDTO();
					corpoDaguaRequest.setAltimetria(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getPontoInterferencia().getSubBacia().getAltimetria());
					corpoDaguaRequest.setCodigoOtto(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getPontoInterferencia().getSubBacia().getCodigoOtto());
					corpoDaguaRequest.setDominioCorpoDagua(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getPontoInterferencia().getSubBacia().getDominioCorpoDagua());
					corpoDaguaRequest.setExtensao(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getPontoInterferencia().getSubBacia().getExtensao());
					corpoDaguaRequest.setGeometry(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getPontoInterferencia().getSubBacia().getGeometry());
					corpoDaguaRequest.setNome(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getPontoInterferencia().getSubBacia().getNome());

					if (model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getPontoInterferencia().getSubBacia().getPadraoQualidade() != null) {
						PadraoQualidadeRequestDTO padraoQualidadeRequest = new PadraoQualidadeRequestDTO();
						padraoQualidadeRequest.setDboLim(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getPontoInterferencia().getSubBacia().getPadraoQualidade().getDboLim());
						padraoQualidadeRequest.setId(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getPontoInterferencia().getSubBacia().getPadraoQualidade().getId());
						padraoQualidadeRequest.setNome(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getPontoInterferencia().getSubBacia().getPadraoQualidade().getNome());

						corpoDaguaRequest.setPadraoQualidade(padraoQualidadeRequest);
					}

					corpoDaguaRequest.setReservaTotalExplotavel(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getPontoInterferencia().getSubBacia().getReservaTotalExplotavel());
					corpoDaguaRequest.setShapeFileDBF(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getPontoInterferencia().getSubBacia().getShapeFileDBF());
					corpoDaguaRequest.setShapeFileSHP(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getPontoInterferencia().getSubBacia().getShapeFileSHP());
					corpoDaguaRequest.setShapeFileSHX(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getPontoInterferencia().getSubBacia().getShapeFileSHX());
					corpoDaguaRequest.setTipoCorpoDagua(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getPontoInterferencia().getSubBacia().getTipoCorpoDagua());
					corpoDaguaRequest.setUnidadeVazao(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getPontoInterferencia().getSubBacia().getUnidadeVazao());
					corpoDaguaRequest.setVazao(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getPontoInterferencia().getSubBacia().getVazao());
					corpoDaguaRequest.setVolumeExplotavelAtual(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getPontoInterferencia().getSubBacia().getVolumeExplotavelAtual());

					pontoInterferenciaRequestDTO.setSubBacia(corpoDaguaRequest);
				}

				pontoInterferenciaRequestDTO.setUsaAgua(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getPontoInterferencia().getUsaAgua());

				declaracaoUsoRequestDTO.setPontoInterferencia(pontoInterferenciaRequestDTO);

				if (model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getRequerente() != null) {
					PessoaRequestDTO requerenteDTO = new PessoaRequestDTO();
					requerenteDTO.setCaixaPostal(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getRequerente().getCaixaPostal());
					requerenteDTO.setCep(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getRequerente().getCep());
					requerenteDTO.setCidade(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getRequerente().getCidade());
					requerenteDTO.setComplemento(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getRequerente().getComplemento());
					requerenteDTO.setDataCadastro(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getRequerente().getDataCadastro());
					requerenteDTO.setDataRegimeEspecial(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getRequerente().getDataRegimeEspecial());
					requerenteDTO.setEmailAlternativo(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getRequerente().getEmailAlternativo());
					requerenteDTO.setEndereco(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getRequerente().getEndereco());
					requerenteDTO.setEstado(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getRequerente().getEstado());
					requerenteDTO.setFaxAlternativo(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getRequerente().getFaxAlternativo());
					requerenteDTO.setFax(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getRequerente().getFax());
					requerenteDTO.setMunicipio(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getRequerente().getMunicipio());
					requerenteDTO.setNacionalidade(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getRequerente().getNacionalidade());
					requerenteDTO.setNomePessoa(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getRequerente().getNomePessoa());
					requerenteDTO.setNomeRazao(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getRequerente().getNomeRazao());
					requerenteDTO.setNumeroIdentificacao(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getRequerente().getNumeroIdentificacao());
					requerenteDTO.setPais(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getRequerente().getPais());
					requerenteDTO.setPeriodoPagamentoRegimeEspecial(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getRequerente().getPeriodoPagamentoRegimeEspecial());
					requerenteDTO.setPeriodoRegimeEspecial(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getRequerente().getPeriodoRegimeEspecial());
					requerenteDTO.setPermitirVerCarRT(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getRequerente().isPermitirVerCarRT());
					requerenteDTO.setPorte(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getRequerente().getPorte());
					requerenteDTO.setProvincia(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getRequerente().getProvincia());
					requerenteDTO.setStatus(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getRequerente().getStatus());
					requerenteDTO.setStatusRegimeEspecial(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getRequerente().getStatusRegimeEspecial());
					requerenteDTO.setTelefoneAlternativo1(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getRequerente().getTelefoneAlternativo1());
					requerenteDTO.setTelefone(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getRequerente().getTelefone());
					requerenteDTO.setTelefoneAlternativo2(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getRequerente().getTelefoneAlternativo2());
					requerenteDTO.setTipo(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getRequerente().getTipo());

					if (model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getRequerente().getUser() != null) {
						UsuarioRequestDTO usuarioRequest = new UsuarioRequestDTO();
						usuarioRequest.setPassword(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getRequerente().getUser().getPassword());
						usuarioRequest.setName(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getRequerente().getUser().getName());

						if (model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getRequerente().getUser().getModule() != null) {
							ModuloRequestDTO moduloRequest = new ModuloRequestDTO();
							moduloRequest.setSystem(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getRequerente().getUser().getModule().getSystem());
							moduloRequest.setName(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getRequerente().getUser().getModule().getName());
							moduloRequest.setDescription(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getRequerente().getUser().getModule().getDescription());
							moduloRequest.setCode(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getRequerente().getUser().getModule().getCode());
							moduloRequest.setActive(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getRequerente().getUser().getModule().getActive());

							usuarioRequest.setModule(moduloRequest);
						}

						usuarioRequest.setLogin(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getRequerente().getUser().getLogin());
						usuarioRequest.setGroup(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getRequerente().getUser().getGroup());
						usuarioRequest.setEmail(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getRequerente().getUser().getEmail());
						usuarioRequest.setDescription(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getRequerente().getUser().getDescription());
						usuarioRequest.setChangePassword(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getRequerente().getUser().getChangePassword());
						usuarioRequest.setBloqueado(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getRequerente().getUser().getBloqueado());
						usuarioRequest.setAdministrator(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getRequerente().getUser().getAdministrator());
						usuarioRequest.setAdministradorAplicativoFiscalizacao(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getRequerente().getUser().getAdministradorAplicativoFiscalizacao());
						usuarioRequest.setActive(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getRequerente().getUser().getActive());

						requerenteDTO.setUser(usuarioRequest);
					}

					declaracaoUsoRequestDTO.setRequerente(requerenteDTO);
				}

				declaracaoUsoRequestDTO.setSituacao(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getSituacao());
				declaracaoUsoRequestDTO.setTipoFinalidadeUso(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getTipoFinalidadeUso());
				declaracaoUsoRequestDTO.setTipoPontoInterferencia(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getTipoPontoInterferencia());
				declaracaoUsoRequestDTO.setJustificativaUsoInsignificante(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getJustificativaUsoInsignificante());
				declaracaoUsoRequestDTO.setSituacaoAnterior(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getSituacaoAnterior());
				declaracaoUsoRequestDTO.setVersao(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getVersao());


				if (model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getInteressadoDeclaracaoUsos() != null) {
					List<InteressadoDeclaracaoUsoRequestDTO> listInteressadoDeclaracaoUsoRequestDTO = new ArrayList<InteressadoDeclaracaoUsoRequestDTO>();
					for (int n = 0; n < model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getInteressadoDeclaracaoUsos().size(); n++) {

						InteressadoDeclaracaoUsoRequestDTO interessadoDeclaracaoUsos = new InteressadoDeclaracaoUsoRequestDTO();
						interessadoDeclaracaoUsos.setDataInclusao(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getInteressadoDeclaracaoUsos().get(n).getDataInclusao());

						if (model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getDocumentosDeclaracaoUso().get(n).getPessoaResponsavel() != null) {
							PessoaRequestDTO pessoaResponsavel = new PessoaRequestDTO();
							pessoaResponsavel.setCaixaPostal(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getDocumentosDeclaracaoUso().get(n).getPessoaResponsavel().getCaixaPostal());
							pessoaResponsavel.setCep(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getDocumentosDeclaracaoUso().get(n).getPessoaResponsavel().getCep());
							pessoaResponsavel.setCidade(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getDocumentosDeclaracaoUso().get(n).getPessoaResponsavel().getCidade());
							pessoaResponsavel.setComplemento(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getDocumentosDeclaracaoUso().get(n).getPessoaResponsavel().getComplemento());
							pessoaResponsavel.setDataCadastro(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getDocumentosDeclaracaoUso().get(n).getPessoaResponsavel().getDataCadastro());
							pessoaResponsavel.setDataRegimeEspecial(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getDocumentosDeclaracaoUso().get(n).getPessoaResponsavel().getDataRegimeEspecial());
							pessoaResponsavel.setEmail(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getDocumentosDeclaracaoUso().get(n).getPessoaResponsavel().getEmail());
							pessoaResponsavel.setEmailAlternativo(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getDocumentosDeclaracaoUso().get(n).getPessoaResponsavel().getEmailAlternativo());
							pessoaResponsavel.setEndereco(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getDocumentosDeclaracaoUso().get(n).getPessoaResponsavel().getEndereco());
							pessoaResponsavel.setEstado(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getDocumentosDeclaracaoUso().get(n).getPessoaResponsavel().getEstado());
							pessoaResponsavel.setFax(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getDocumentosDeclaracaoUso().get(n).getPessoaResponsavel().getFax());
							pessoaResponsavel.setFaxAlternativo(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getDocumentosDeclaracaoUso().get(n).getPessoaResponsavel().getFaxAlternativo());
							pessoaResponsavel.setMunicipio(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getDocumentosDeclaracaoUso().get(n).getPessoaResponsavel().getMunicipio());
							pessoaResponsavel.setNacionalidade(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getDocumentosDeclaracaoUso().get(n).getPessoaResponsavel().getNacionalidade());
							pessoaResponsavel.setNomePessoa(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getDocumentosDeclaracaoUso().get(n).getPessoaResponsavel().getNomePessoa());
							pessoaResponsavel.setNomeRazao(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getDocumentosDeclaracaoUso().get(n).getPessoaResponsavel().getNomeRazao());
							pessoaResponsavel.setNumeroIdentificacao(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getDocumentosDeclaracaoUso().get(n).getPessoaResponsavel().getNumeroIdentificacao());
							pessoaResponsavel.setPais(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getDocumentosDeclaracaoUso().get(n).getPessoaResponsavel().getPais());
							pessoaResponsavel.setPeriodoPagamentoRegimeEspecial(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getDocumentosDeclaracaoUso().get(n).getPessoaResponsavel().getPeriodoPagamentoRegimeEspecial());
							pessoaResponsavel.setPeriodoRegimeEspecial(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getDocumentosDeclaracaoUso().get(n).getPessoaResponsavel().getPeriodoRegimeEspecial());
							pessoaResponsavel.setPermitirVerCarRT(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getDocumentosDeclaracaoUso().get(n).getPessoaResponsavel().isPermitirVerCarRT());
							pessoaResponsavel.setPorte(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getDocumentosDeclaracaoUso().get(n).getPessoaResponsavel().getPorte());
							pessoaResponsavel.setProvincia(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getDocumentosDeclaracaoUso().get(n).getPessoaResponsavel().getProvincia());
							pessoaResponsavel.setStatus(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getDocumentosDeclaracaoUso().get(n).getPessoaResponsavel().getStatus());
							pessoaResponsavel.setStatusRegimeEspecial(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getDocumentosDeclaracaoUso().get(n).getPessoaResponsavel().getStatusRegimeEspecial());
							pessoaResponsavel.setTelefone(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getDocumentosDeclaracaoUso().get(n).getPessoaResponsavel().getTelefone());
							pessoaResponsavel.setTelefoneAlternativo1(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getDocumentosDeclaracaoUso().get(n).getPessoaResponsavel().getTelefoneAlternativo1());
							pessoaResponsavel.setTelefoneAlternativo2(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getDocumentosDeclaracaoUso().get(n).getPessoaResponsavel().getTelefoneAlternativo2());
							pessoaResponsavel.setTipo(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getDocumentosDeclaracaoUso().get(n).getPessoaResponsavel().getTipo());

							if (model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getDocumentosDeclaracaoUso().get(n).getPessoaResponsavel().getUser() != null) {
								UsuarioRequestDTO usuario = new UsuarioRequestDTO();
								usuario.setActive(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getDocumentosDeclaracaoUso().get(n).getPessoaResponsavel().getUser().getActive());
								usuario.setAdministradorAplicativoFiscalizacao(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getDocumentosDeclaracaoUso().get(n).getPessoaResponsavel().getUser().getAdministradorAplicativoFiscalizacao());
								usuario.setAdministrator(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getDocumentosDeclaracaoUso().get(n).getPessoaResponsavel().getUser().getAdministrator());
								usuario.setBloqueado(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getDocumentosDeclaracaoUso().get(n).getPessoaResponsavel().getUser().getBloqueado());
								usuario.setChangePassword(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getDocumentosDeclaracaoUso().get(n).getPessoaResponsavel().getUser().getChangePassword());
								usuario.setDescription(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getDocumentosDeclaracaoUso().get(n).getPessoaResponsavel().getUser().getDescription());
								usuario.setEmail(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getDocumentosDeclaracaoUso().get(n).getPessoaResponsavel().getUser().getEmail());
								usuario.setGroup(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getDocumentosDeclaracaoUso().get(n).getPessoaResponsavel().getUser().getGroup());
								usuario.setLogin(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getDocumentosDeclaracaoUso().get(n).getPessoaResponsavel().getUser().getLogin());

								if (model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getDocumentosDeclaracaoUso().get(n).getPessoaResponsavel().getUser().getModule() != null) {
									ModuloRequestDTO modulo = new ModuloRequestDTO();
									modulo.setActive(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getDocumentosDeclaracaoUso().get(n).getPessoaResponsavel().getUser().getModule().getActive());
									modulo.setCode(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getDocumentosDeclaracaoUso().get(n).getPessoaResponsavel().getUser().getModule().getCode());
									modulo.setDescription(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getDocumentosDeclaracaoUso().get(n).getPessoaResponsavel().getUser().getModule().getDescription());
									modulo.setName(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getDocumentosDeclaracaoUso().get(n).getPessoaResponsavel().getUser().getModule().getName());
									modulo.setSystem(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getDocumentosDeclaracaoUso().get(n).getPessoaResponsavel().getUser().getModule().getSystem());
									usuario.setModule(modulo);
								}

								usuario.setName(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getDocumentosDeclaracaoUso().get(n).getPessoaResponsavel().getUser().getName());
								usuario.setPassword(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getDocumentosDeclaracaoUso().get(n).getPessoaResponsavel().getUser().getPassword());
								pessoaResponsavel.setUser(usuario);
							}

							interessadoDeclaracaoUsos.setPessoaResponsavel(pessoaResponsavel);
						}


						if (model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getDocumentosDeclaracaoUso().get(n).getPessoaResponsavel() != null) {
							PessoaRequestDTO pessoaResponsavel = new PessoaRequestDTO();
							pessoaResponsavel.setCaixaPostal(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getDocumentosDeclaracaoUso().get(n).getPessoaResponsavel().getCaixaPostal());
							pessoaResponsavel.setCep(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getDocumentosDeclaracaoUso().get(n).getPessoaResponsavel().getCep());
							pessoaResponsavel.setCidade(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getDocumentosDeclaracaoUso().get(n).getPessoaResponsavel().getCidade());
							pessoaResponsavel.setComplemento(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getDocumentosDeclaracaoUso().get(n).getPessoaResponsavel().getComplemento());
							pessoaResponsavel.setDataCadastro(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getDocumentosDeclaracaoUso().get(n).getPessoaResponsavel().getDataCadastro());
							pessoaResponsavel.setDataRegimeEspecial(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getDocumentosDeclaracaoUso().get(n).getPessoaResponsavel().getDataRegimeEspecial());
							pessoaResponsavel.setEmail(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getDocumentosDeclaracaoUso().get(n).getPessoaResponsavel().getEmail());
							pessoaResponsavel.setEmailAlternativo(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getDocumentosDeclaracaoUso().get(n).getPessoaResponsavel().getEmailAlternativo());
							pessoaResponsavel.setEndereco(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getDocumentosDeclaracaoUso().get(n).getPessoaResponsavel().getEndereco());
							pessoaResponsavel.setEstado(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getDocumentosDeclaracaoUso().get(n).getPessoaResponsavel().getEstado());
							pessoaResponsavel.setFax(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getDocumentosDeclaracaoUso().get(n).getPessoaResponsavel().getFax());
							pessoaResponsavel.setFaxAlternativo(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getDocumentosDeclaracaoUso().get(n).getPessoaResponsavel().getFaxAlternativo());
							pessoaResponsavel.setMunicipio(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getDocumentosDeclaracaoUso().get(n).getPessoaResponsavel().getMunicipio());
							pessoaResponsavel.setNacionalidade(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getDocumentosDeclaracaoUso().get(n).getPessoaResponsavel().getNacionalidade());
							pessoaResponsavel.setNomePessoa(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getDocumentosDeclaracaoUso().get(n).getPessoaResponsavel().getNomePessoa());
							pessoaResponsavel.setNomeRazao(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getDocumentosDeclaracaoUso().get(n).getPessoaResponsavel().getNomeRazao());
							pessoaResponsavel.setNumeroIdentificacao(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getDocumentosDeclaracaoUso().get(n).getPessoaResponsavel().getNumeroIdentificacao());
							pessoaResponsavel.setPais(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getDocumentosDeclaracaoUso().get(n).getPessoaResponsavel().getPais());
							pessoaResponsavel.setPeriodoPagamentoRegimeEspecial(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getDocumentosDeclaracaoUso().get(n).getPessoaResponsavel().getPeriodoPagamentoRegimeEspecial());
							pessoaResponsavel.setPeriodoRegimeEspecial(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getDocumentosDeclaracaoUso().get(n).getPessoaResponsavel().getPeriodoRegimeEspecial());
							pessoaResponsavel.setPermitirVerCarRT(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getDocumentosDeclaracaoUso().get(n).getPessoaResponsavel().isPermitirVerCarRT());
							pessoaResponsavel.setPorte(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getDocumentosDeclaracaoUso().get(n).getPessoaResponsavel().getPorte());
							pessoaResponsavel.setProvincia(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getDocumentosDeclaracaoUso().get(n).getPessoaResponsavel().getProvincia());
							pessoaResponsavel.setStatus(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getDocumentosDeclaracaoUso().get(n).getPessoaResponsavel().getStatus());
							pessoaResponsavel.setStatusRegimeEspecial(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getDocumentosDeclaracaoUso().get(n).getPessoaResponsavel().getStatusRegimeEspecial());
							pessoaResponsavel.setTelefone(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getDocumentosDeclaracaoUso().get(n).getPessoaResponsavel().getTelefone());
							pessoaResponsavel.setTelefoneAlternativo1(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getDocumentosDeclaracaoUso().get(n).getPessoaResponsavel().getTelefoneAlternativo1());
							pessoaResponsavel.setTelefoneAlternativo2(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getDocumentosDeclaracaoUso().get(n).getPessoaResponsavel().getTelefoneAlternativo2());
							pessoaResponsavel.setTipo(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getDocumentosDeclaracaoUso().get(n).getPessoaResponsavel().getTipo());

							UsuarioRequestDTO usuario = new UsuarioRequestDTO();
							usuario.setActive(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getDocumentosDeclaracaoUso().get(n).getPessoaResponsavel().getUser().getActive());
							usuario.setAdministradorAplicativoFiscalizacao(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getDocumentosDeclaracaoUso().get(n).getPessoaResponsavel().getUser().getAdministradorAplicativoFiscalizacao());
							usuario.setAdministrator(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getDocumentosDeclaracaoUso().get(n).getPessoaResponsavel().getUser().getAdministrator());
							usuario.setBloqueado(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getDocumentosDeclaracaoUso().get(n).getPessoaResponsavel().getUser().getBloqueado());
							usuario.setChangePassword(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getDocumentosDeclaracaoUso().get(n).getPessoaResponsavel().getUser().getChangePassword());
							usuario.setDescription(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getDocumentosDeclaracaoUso().get(n).getPessoaResponsavel().getUser().getDescription());
							usuario.setEmail(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getDocumentosDeclaracaoUso().get(n).getPessoaResponsavel().getUser().getEmail());
							usuario.setGroup(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getDocumentosDeclaracaoUso().get(n).getPessoaResponsavel().getUser().getGroup());
							usuario.setLogin(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getDocumentosDeclaracaoUso().get(n).getPessoaResponsavel().getUser().getLogin());

							ModuloRequestDTO modulo = new ModuloRequestDTO();
							modulo.setActive(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getDocumentosDeclaracaoUso().get(n).getPessoaResponsavel().getUser().getModule().getActive());
							modulo.setCode(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getDocumentosDeclaracaoUso().get(n).getPessoaResponsavel().getUser().getModule().getCode());
							modulo.setDescription(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getDocumentosDeclaracaoUso().get(n).getPessoaResponsavel().getUser().getModule().getDescription());
							modulo.setName(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getDocumentosDeclaracaoUso().get(n).getPessoaResponsavel().getUser().getModule().getName());
							modulo.setSystem(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getDocumentosDeclaracaoUso().get(n).getPessoaResponsavel().getUser().getModule().getSystem());
							usuario.setModule(modulo);

							usuario.setName(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getDocumentosDeclaracaoUso().get(n).getPessoaResponsavel().getUser().getName());
							usuario.setPassword(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getDocumentosDeclaracaoUso().get(n).getPessoaResponsavel().getUser().getPassword());
							pessoaResponsavel.setUser(usuario);

							interessadoDeclaracaoUsos.setPessoaResponsavel(pessoaResponsavel);
						}

						listInteressadoDeclaracaoUsoRequestDTO.add(n, interessadoDeclaracaoUsos);
					}

					declaracaoUsoRequestDTO.setInteressadoDeclaracaoUsos(listInteressadoDeclaracaoUsoRequestDTO);
				}


				List<DocumentoDeclaracaoUsoRequestDTO> listDocumentoDeclaracaoUsoRequestDTO = new ArrayList<DocumentoDeclaracaoUsoRequestDTO>();
				for (int l = 0; l < model.getOutorgaDeclaracoesUso().get(l).getDeclaracaoUso().getDocumentosDeclaracaoUso().size(); l++) {

					DocumentoDeclaracaoUsoRequestDTO documentoDeclaracaoUsoRequestDTO = new DocumentoDeclaracaoUsoRequestDTO();
					documentoDeclaracaoUsoRequestDTO.setArquivo(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getDocumentosDeclaracaoUso().get(l).getArquivo());
					documentoDeclaracaoUsoRequestDTO.setDataDeAnexo(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getDocumentosDeclaracaoUso().get(l).getDataDeAnexo());
					documentoDeclaracaoUsoRequestDTO.setDescricao(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getDocumentosDeclaracaoUso().get(l).getDescricao());
					documentoDeclaracaoUsoRequestDTO.setId(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getDocumentosDeclaracaoUso().get(l).getId());

					if (model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getDocumentosDeclaracaoUso().get(l).getPessoaResponsavel() != null) {
						PessoaRequestDTO pessoaResponsavel = new PessoaRequestDTO();
						pessoaResponsavel.setCaixaPostal(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getDocumentosDeclaracaoUso().get(l).getPessoaResponsavel().getCaixaPostal());
						pessoaResponsavel.setCep(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getDocumentosDeclaracaoUso().get(l).getPessoaResponsavel().getCep());
						pessoaResponsavel.setCidade(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getDocumentosDeclaracaoUso().get(l).getPessoaResponsavel().getCidade());
						pessoaResponsavel.setComplemento(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getDocumentosDeclaracaoUso().get(l).getPessoaResponsavel().getComplemento());
						pessoaResponsavel.setDataCadastro(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getDocumentosDeclaracaoUso().get(l).getPessoaResponsavel().getDataCadastro());
						pessoaResponsavel.setDataRegimeEspecial(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getDocumentosDeclaracaoUso().get(l).getPessoaResponsavel().getDataRegimeEspecial());
						pessoaResponsavel.setEmail(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getDocumentosDeclaracaoUso().get(l).getPessoaResponsavel().getEmail());
						pessoaResponsavel.setEmailAlternativo(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getDocumentosDeclaracaoUso().get(l).getPessoaResponsavel().getEmailAlternativo());
						pessoaResponsavel.setEndereco(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getDocumentosDeclaracaoUso().get(l).getPessoaResponsavel().getEndereco());
						pessoaResponsavel.setEstado(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getDocumentosDeclaracaoUso().get(l).getPessoaResponsavel().getEstado());
						pessoaResponsavel.setFax(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getDocumentosDeclaracaoUso().get(l).getPessoaResponsavel().getFax());
						pessoaResponsavel.setFaxAlternativo(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getDocumentosDeclaracaoUso().get(l).getPessoaResponsavel().getFaxAlternativo());
						pessoaResponsavel.setMunicipio(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getDocumentosDeclaracaoUso().get(l).getPessoaResponsavel().getMunicipio());
						pessoaResponsavel.setNacionalidade(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getDocumentosDeclaracaoUso().get(l).getPessoaResponsavel().getNacionalidade());
						pessoaResponsavel.setNomePessoa(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getDocumentosDeclaracaoUso().get(l).getPessoaResponsavel().getNomePessoa());
						pessoaResponsavel.setNomeRazao(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getDocumentosDeclaracaoUso().get(l).getPessoaResponsavel().getNomeRazao());
						pessoaResponsavel.setNumeroIdentificacao(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getDocumentosDeclaracaoUso().get(l).getPessoaResponsavel().getNumeroIdentificacao());
						pessoaResponsavel.setPais(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getDocumentosDeclaracaoUso().get(l).getPessoaResponsavel().getPais());
						pessoaResponsavel.setPeriodoPagamentoRegimeEspecial(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getDocumentosDeclaracaoUso().get(l).getPessoaResponsavel().getPeriodoPagamentoRegimeEspecial());
						pessoaResponsavel.setPeriodoRegimeEspecial(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getDocumentosDeclaracaoUso().get(l).getPessoaResponsavel().getPeriodoRegimeEspecial());
						pessoaResponsavel.setPermitirVerCarRT(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getDocumentosDeclaracaoUso().get(l).getPessoaResponsavel().isPermitirVerCarRT());
						pessoaResponsavel.setPorte(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getDocumentosDeclaracaoUso().get(l).getPessoaResponsavel().getPorte());
						pessoaResponsavel.setProvincia(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getDocumentosDeclaracaoUso().get(l).getPessoaResponsavel().getProvincia());
						pessoaResponsavel.setStatus(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getDocumentosDeclaracaoUso().get(l).getPessoaResponsavel().getStatus());
						pessoaResponsavel.setStatusRegimeEspecial(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getDocumentosDeclaracaoUso().get(l).getPessoaResponsavel().getStatusRegimeEspecial());
						pessoaResponsavel.setTelefone(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getDocumentosDeclaracaoUso().get(l).getPessoaResponsavel().getTelefone());
						pessoaResponsavel.setTelefoneAlternativo1(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getDocumentosDeclaracaoUso().get(l).getPessoaResponsavel().getTelefoneAlternativo1());
						pessoaResponsavel.setTelefoneAlternativo2(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getDocumentosDeclaracaoUso().get(l).getPessoaResponsavel().getTelefoneAlternativo2());
						pessoaResponsavel.setTipo(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getDocumentosDeclaracaoUso().get(l).getPessoaResponsavel().getTipo());

						if (model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getDocumentosDeclaracaoUso().get(l).getPessoaResponsavel().getUser() != null) {
							UsuarioRequestDTO usuario = new UsuarioRequestDTO();
							usuario.setActive(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getDocumentosDeclaracaoUso().get(l).getPessoaResponsavel().getUser().getActive());
							usuario.setAdministradorAplicativoFiscalizacao(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getDocumentosDeclaracaoUso().get(l).getPessoaResponsavel().getUser().getAdministradorAplicativoFiscalizacao());
							usuario.setAdministrator(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getDocumentosDeclaracaoUso().get(l).getPessoaResponsavel().getUser().getAdministrator());
							usuario.setBloqueado(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getDocumentosDeclaracaoUso().get(l).getPessoaResponsavel().getUser().getBloqueado());
							usuario.setChangePassword(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getDocumentosDeclaracaoUso().get(l).getPessoaResponsavel().getUser().getChangePassword());
							usuario.setDescription(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getDocumentosDeclaracaoUso().get(l).getPessoaResponsavel().getUser().getDescription());
							usuario.setEmail(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getDocumentosDeclaracaoUso().get(l).getPessoaResponsavel().getUser().getEmail());
							usuario.setGroup(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getDocumentosDeclaracaoUso().get(l).getPessoaResponsavel().getUser().getGroup());
							usuario.setLogin(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getDocumentosDeclaracaoUso().get(l).getPessoaResponsavel().getUser().getLogin());

							if (model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getDocumentosDeclaracaoUso().get(l).getPessoaResponsavel().getUser().getModule() != null) {
								ModuloRequestDTO modulo = new ModuloRequestDTO();
								modulo.setActive(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getDocumentosDeclaracaoUso().get(l).getPessoaResponsavel().getUser().getModule().getActive());
								modulo.setCode(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getDocumentosDeclaracaoUso().get(l).getPessoaResponsavel().getUser().getModule().getCode());
								modulo.setDescription(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getDocumentosDeclaracaoUso().get(l).getPessoaResponsavel().getUser().getModule().getDescription());
								modulo.setName(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getDocumentosDeclaracaoUso().get(l).getPessoaResponsavel().getUser().getModule().getName());
								modulo.setSystem(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getDocumentosDeclaracaoUso().get(l).getPessoaResponsavel().getUser().getModule().getSystem());
								usuario.setModule(modulo);
							}

							usuario.setName(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getDocumentosDeclaracaoUso().get(l).getPessoaResponsavel().getUser().getName());
							usuario.setPassword(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getDocumentosDeclaracaoUso().get(l).getPessoaResponsavel().getUser().getPassword());
							pessoaResponsavel.setUser(usuario);
						}

						documentoDeclaracaoUsoRequestDTO.setPessoaResponsavel(pessoaResponsavel);
					}

					listDocumentoDeclaracaoUsoRequestDTO.add(l, documentoDeclaracaoUsoRequestDTO);
				}

				declaracaoUsoRequestDTO.setDocumentosDeclaracaoUso(listDocumentoDeclaracaoUsoRequestDTO);


				if (model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getResponsavelRetificacao() != null) {
					PessoaRequestDTO responsalvelRetificacao = new PessoaRequestDTO();
					responsalvelRetificacao.setCaixaPostal(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getResponsavelRetificacao().getCaixaPostal());
					responsalvelRetificacao.setCep(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getResponsavelRetificacao().getCep());
					responsalvelRetificacao.setCidade(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getResponsavelRetificacao().getCidade());
					responsalvelRetificacao.setComplemento(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getResponsavelRetificacao().getComplemento());
					responsalvelRetificacao.setDataCadastro(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getResponsavelRetificacao().getDataCadastro());
					responsalvelRetificacao.setDataRegimeEspecial(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getResponsavelRetificacao().getDataRegimeEspecial());
					responsalvelRetificacao.setEmail(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getResponsavelRetificacao().getEmail());
					responsalvelRetificacao.setEmailAlternativo(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getResponsavelRetificacao().getEmailAlternativo());
					responsalvelRetificacao.setEndereco(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getResponsavelRetificacao().getEndereco());
					responsalvelRetificacao.setEstado(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getResponsavelRetificacao().getEstado());
					responsalvelRetificacao.setFax(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getResponsavelRetificacao().getFax());
					responsalvelRetificacao.setFaxAlternativo(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getResponsavelRetificacao().getFaxAlternativo());
					responsalvelRetificacao.setMunicipio(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getResponsavelRetificacao().getMunicipio());
					responsalvelRetificacao.setNacionalidade(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getResponsavelRetificacao().getNacionalidade());
					responsalvelRetificacao.setNomePessoa(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getResponsavelRetificacao().getNomePessoa());
					responsalvelRetificacao.setNomeRazao(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getResponsavelRetificacao().getNomeRazao());
					responsalvelRetificacao.setNumeroIdentificacao(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getResponsavelRetificacao().getNumeroIdentificacao());
					responsalvelRetificacao.setPais(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getResponsavelRetificacao().getPais());
					responsalvelRetificacao.setPeriodoPagamentoRegimeEspecial(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getResponsavelRetificacao().getPeriodoPagamentoRegimeEspecial());
					responsalvelRetificacao.setPeriodoRegimeEspecial(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getResponsavelRetificacao().getPeriodoRegimeEspecial());
					responsalvelRetificacao.setPermitirVerCarRT(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getResponsavelRetificacao().isPermitirVerCarRT());
					responsalvelRetificacao.setPorte(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getResponsavelRetificacao().getPorte());
					responsalvelRetificacao.setProvincia(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getResponsavelRetificacao().getProvincia());
					responsalvelRetificacao.setStatus(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getResponsavelRetificacao().getStatus());
					responsalvelRetificacao.setStatusRegimeEspecial(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getResponsavelRetificacao().getStatusRegimeEspecial());
					responsalvelRetificacao.setTelefone(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getResponsavelRetificacao().getTelefone());
					responsalvelRetificacao.setTelefoneAlternativo1(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getResponsavelRetificacao().getTelefoneAlternativo1());
					responsalvelRetificacao.setTelefoneAlternativo2(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getResponsavelRetificacao().getTelefoneAlternativo2());
					responsalvelRetificacao.setTipo(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getResponsavelRetificacao().getTipo());

					if (model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getResponsavelRetificacao().getUser() != null) {
						UsuarioRequestDTO usuario = new UsuarioRequestDTO();
						usuario.setActive(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getResponsavelRetificacao().getUser().getActive());
						usuario.setAdministradorAplicativoFiscalizacao(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getResponsavelRetificacao().getUser().getAdministradorAplicativoFiscalizacao());
						usuario.setAdministrator(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getResponsavelRetificacao().getUser().getAdministrator());
						usuario.setBloqueado(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getResponsavelRetificacao().getUser().getBloqueado());
						usuario.setChangePassword(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getResponsavelRetificacao().getUser().getChangePassword());
						usuario.setDescription(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getResponsavelRetificacao().getUser().getDescription());
						usuario.setEmail(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getResponsavelRetificacao().getUser().getEmail());
						usuario.setGroup(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getResponsavelRetificacao().getUser().getGroup());
						usuario.setLogin(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getResponsavelRetificacao().getUser().getLogin());

						if (model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getResponsavelRetificacao().getUser().getModule() != null) {
							ModuloRequestDTO modulo = new ModuloRequestDTO();
							modulo.setActive(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getResponsavelRetificacao().getUser().getModule().getActive());
							modulo.setCode(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getResponsavelRetificacao().getUser().getModule().getCode());
							modulo.setDescription(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getResponsavelRetificacao().getUser().getModule().getDescription());
							modulo.setName(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getResponsavelRetificacao().getUser().getModule().getName());
							modulo.setSystem(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getResponsavelRetificacao().getUser().getModule().getSystem());
							usuario.setModule(modulo);
						}

						usuario.setName(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getResponsavelRetificacao().getUser().getName());
						usuario.setPassword(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getResponsavelRetificacao().getUser().getPassword());
						responsalvelRetificacao.setUser(usuario);
					}

					declaracaoUsoRequestDTO.setResponsavelRetificacao(responsalvelRetificacao);
				}


				if (model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getResponsavelTecnico() != null) {
					PessoaFisicaRequestDTO responsavelTecnico = new PessoaFisicaRequestDTO();
					responsavelTecnico.setCargo(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getResponsavelTecnico().getCargo());
					responsavelTecnico.setSexo(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getResponsavelTecnico().getSexo());
					responsavelTecnico.setRg(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getResponsavelTecnico().getRg());

					if (model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getResponsavelTecnico().getPropriedadesTecnico() != null) {
						PropriedadesTecnicoRequestDTO propriedadesTecnicoRequestDTO = new PropriedadesTecnicoRequestDTO();
						propriedadesTecnicoRequestDTO.setMatricula(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getResponsavelTecnico().getPropriedadesTecnico().getMatricula());

						if (model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getResponsavelTecnico().getPropriedadesTecnico().getCentroInformacao() != null) {
							CentroInformacaoRequestDTO centroInformacaoPropTec = new CentroInformacaoRequestDTO();
							centroInformacaoPropTec.setGerente(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getResponsavelTecnico().getPropriedadesTecnico().getCentroInformacao().getGerente());
							centroInformacaoPropTec.setId(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getResponsavelTecnico().getPropriedadesTecnico().getCentroInformacao().getId());
							centroInformacaoPropTec.setNome(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getResponsavelTecnico().getPropriedadesTecnico().getCentroInformacao().getNome());
							centroInformacaoPropTec.setSigla(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getResponsavelTecnico().getPropriedadesTecnico().getCentroInformacao().getSigla());
							propriedadesTecnicoRequestDTO.setCentroInformacao(centroInformacaoPropTec);
						}

						responsavelTecnico.setPropriedadesTecnico(propriedadesTecnicoRequestDTO);
					}

					responsavelTecnico.setProfissao(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getResponsavelTecnico().getProfissao());
					responsavelTecnico.setPassaporte(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getResponsavelTecnico().getPassaporte());
					responsavelTecnico.setOrgaoEmissor(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getResponsavelTecnico().getOrgaoEmissor());
					responsavelTecnico.setNumeroConselhoProfissional(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getResponsavelTecnico().getNumeroConselhoProfissional());
					responsavelTecnico.setNome(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getResponsavelTecnico().getNome());
					responsavelTecnico.setNaturalidade(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getResponsavelTecnico().getNaturalidade());
					responsavelTecnico.setFiliacaoPai(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getResponsavelTecnico().getFiliacaoPai());
					responsavelTecnico.setFiliacaoMae(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getResponsavelTecnico().getFiliacaoMae());
					responsavelTecnico.setEstadoEmissorConselhoProfissional(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getResponsavelTecnico().getEstadoEmissorConselhoProfissional());
					responsavelTecnico.setEstadoCivil(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getResponsavelTecnico().getEstadoCivil());
					responsavelTecnico.setDataPassaporte(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getResponsavelTecnico().getDataPassaporte());
					responsavelTecnico.setDataNascimento(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getResponsavelTecnico().getDataNascimento());
					responsavelTecnico.setCpf(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getResponsavelTecnico().getCpf());
					responsavelTecnico.setConselhoProfissional(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getResponsavelTecnico().getConselhoProfissional());


					if (model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getResponsavelTecnico().getConjuge() != null) {
						PessoaFisicaConjugeRequestDTO conjuge = new PessoaFisicaConjugeRequestDTO();
						conjuge.setCargo(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getResponsavelTecnico().getConjuge().getCargo());
						conjuge.setSexo(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getResponsavelTecnico().getConjuge().getSexo());
						conjuge.setRg(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getResponsavelTecnico().getConjuge().getRg());
						conjuge.setProfissao(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getResponsavelTecnico().getConjuge().getProfissao());
						conjuge.setPassaporte(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getResponsavelTecnico().getConjuge().getPassaporte());
						conjuge.setOrgaoEmissor(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getResponsavelTecnico().getConjuge().getOrgaoEmissor());
						conjuge.setNumeroConselhoProfissional(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getResponsavelTecnico().getConjuge().getNumeroConselhoProfissional());
						conjuge.setNome(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getResponsavelTecnico().getConjuge().getNome());
						conjuge.setNaturalidade(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getResponsavelTecnico().getConjuge().getNaturalidade());
						conjuge.setFiliacaoPai(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getResponsavelTecnico().getConjuge().getFiliacaoPai());
						conjuge.setFiliacaoMae(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getResponsavelTecnico().getConjuge().getFiliacaoMae());
						conjuge.setEstadoEmissorConselhoProfissional(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getResponsavelTecnico().getConjuge().getEstadoEmissorConselhoProfissional());
						conjuge.setEstadoCivil(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getResponsavelTecnico().getConjuge().getEstadoCivil());
						conjuge.setDataPassaporte(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getResponsavelTecnico().getConjuge().getDataPassaporte());
						conjuge.setDataNascimento(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getResponsavelTecnico().getConjuge().getDataNascimento());
						conjuge.setCpf(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getResponsavelTecnico().getConjuge().getCpf());
						conjuge.setConselhoProfissional(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getResponsavelTecnico().getConjuge().getConselhoProfissional());
						responsavelTecnico.setConjuge(conjuge);
					}

					declaracaoUsoRequestDTO.setResponsavelTecnico(responsavelTecnico);
				}


				if (model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getTecnicoAtualizacao() != null) {
					PessoaFisicaRequestDTO tecnicoAtualizacao = new PessoaFisicaRequestDTO();
					tecnicoAtualizacao.setCargo(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getTecnicoAtualizacao().getCargo());
					tecnicoAtualizacao.setSexo(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getTecnicoAtualizacao().getSexo());
					tecnicoAtualizacao.setRg(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getTecnicoAtualizacao().getRg());


					if (model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getTecnicoAtualizacao().getPropriedadesTecnico() != null) {

						PropriedadesTecnicoRequestDTO propriedadesTecnicoRequestDTO = new PropriedadesTecnicoRequestDTO();
						propriedadesTecnicoRequestDTO.setMatricula(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getTecnicoAtualizacao().getPropriedadesTecnico().getMatricula());

						if (model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getTecnicoAtualizacao().getPropriedadesTecnico().getCentroInformacao() != null) {
							CentroInformacaoRequestDTO centroInformacaoPropTec = new CentroInformacaoRequestDTO();
							centroInformacaoPropTec.setGerente(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getTecnicoAtualizacao().getPropriedadesTecnico().getCentroInformacao().getGerente());
							centroInformacaoPropTec.setId(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getTecnicoAtualizacao().getPropriedadesTecnico().getCentroInformacao().getId());
							centroInformacaoPropTec.setNome(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getTecnicoAtualizacao().getPropriedadesTecnico().getCentroInformacao().getNome());
							centroInformacaoPropTec.setSigla(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getTecnicoAtualizacao().getPropriedadesTecnico().getCentroInformacao().getSigla());
							propriedadesTecnicoRequestDTO.setCentroInformacao(centroInformacaoPropTec);
						}

						tecnicoAtualizacao.setPropriedadesTecnico(propriedadesTecnicoRequestDTO);
					}

					tecnicoAtualizacao.setProfissao(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getTecnicoAtualizacao().getProfissao());
					tecnicoAtualizacao.setPassaporte(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getTecnicoAtualizacao().getPassaporte());
					tecnicoAtualizacao.setOrgaoEmissor(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getTecnicoAtualizacao().getOrgaoEmissor());
					tecnicoAtualizacao.setNumeroConselhoProfissional(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getTecnicoAtualizacao().getNumeroConselhoProfissional());
					tecnicoAtualizacao.setNome(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getTecnicoAtualizacao().getNome());
					tecnicoAtualizacao.setNaturalidade(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getTecnicoAtualizacao().getNaturalidade());
					tecnicoAtualizacao.setFiliacaoPai(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getTecnicoAtualizacao().getFiliacaoPai());
					tecnicoAtualizacao.setFiliacaoMae(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getTecnicoAtualizacao().getFiliacaoMae());
					tecnicoAtualizacao.setEstadoEmissorConselhoProfissional(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getTecnicoAtualizacao().getEstadoEmissorConselhoProfissional());
					tecnicoAtualizacao.setEstadoCivil(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getTecnicoAtualizacao().getEstadoCivil());
					tecnicoAtualizacao.setDataPassaporte(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getTecnicoAtualizacao().getDataPassaporte());
					tecnicoAtualizacao.setDataNascimento(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getTecnicoAtualizacao().getDataNascimento());
					tecnicoAtualizacao.setCpf(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getTecnicoAtualizacao().getCpf());
					tecnicoAtualizacao.setConselhoProfissional(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getTecnicoAtualizacao().getConselhoProfissional());


					if (model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getTecnicoAtualizacao().getConjuge() != null) {
						PessoaFisicaConjugeRequestDTO conjuge = new PessoaFisicaConjugeRequestDTO();
						conjuge.setCargo(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getTecnicoAtualizacao().getConjuge().getCargo());
						conjuge.setSexo(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getTecnicoAtualizacao().getConjuge().getSexo());
						conjuge.setRg(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getTecnicoAtualizacao().getConjuge().getRg());
						conjuge.setProfissao(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getTecnicoAtualizacao().getConjuge().getProfissao());
						conjuge.setPassaporte(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getTecnicoAtualizacao().getConjuge().getPassaporte());
						conjuge.setOrgaoEmissor(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getTecnicoAtualizacao().getConjuge().getOrgaoEmissor());
						conjuge.setNumeroConselhoProfissional(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getTecnicoAtualizacao().getConjuge().getNumeroConselhoProfissional());
						conjuge.setNome(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getTecnicoAtualizacao().getConjuge().getNome());
						conjuge.setNaturalidade(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getTecnicoAtualizacao().getConjuge().getNaturalidade());
						conjuge.setFiliacaoPai(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getTecnicoAtualizacao().getConjuge().getFiliacaoPai());
						conjuge.setFiliacaoMae(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getTecnicoAtualizacao().getConjuge().getFiliacaoMae());
						conjuge.setEstadoEmissorConselhoProfissional(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getTecnicoAtualizacao().getConjuge().getEstadoEmissorConselhoProfissional());
						conjuge.setEstadoCivil(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getTecnicoAtualizacao().getConjuge().getEstadoCivil());
						conjuge.setDataPassaporte(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getTecnicoAtualizacao().getConjuge().getDataPassaporte());
						conjuge.setDataNascimento(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getTecnicoAtualizacao().getConjuge().getDataNascimento());
						conjuge.setCpf(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getTecnicoAtualizacao().getConjuge().getCpf());
						conjuge.setConselhoProfissional(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getTecnicoAtualizacao().getConjuge().getConselhoProfissional());
						tecnicoAtualizacao.setConjuge(conjuge);
					}

					declaracaoUsoRequestDTO.setTecnicoAtualizacao(tecnicoAtualizacao);
				}


				if (model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getTecnicoUsoInsignificante() != null) {
					PessoaFisicaRequestDTO tecnicoUsoInsignificante = new PessoaFisicaRequestDTO();
					tecnicoUsoInsignificante.setCargo(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getTecnicoUsoInsignificante().getCargo());
					tecnicoUsoInsignificante.setSexo(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getTecnicoUsoInsignificante().getSexo());
					tecnicoUsoInsignificante.setRg(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getTecnicoUsoInsignificante().getRg());

					if (model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getTecnicoUsoInsignificante().getPropriedadesTecnico() != null) {

						PropriedadesTecnicoRequestDTO propriedadesTecnicoRequestDTO = new PropriedadesTecnicoRequestDTO();
						propriedadesTecnicoRequestDTO.setMatricula(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getTecnicoUsoInsignificante().getPropriedadesTecnico().getMatricula());

						if (model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getTecnicoUsoInsignificante().getPropriedadesTecnico().getCentroInformacao() != null) {
							CentroInformacaoRequestDTO centroInformacaoPropTec = new CentroInformacaoRequestDTO();
							centroInformacaoPropTec.setGerente(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getTecnicoUsoInsignificante().getPropriedadesTecnico().getCentroInformacao().getGerente());
							centroInformacaoPropTec.setId(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getTecnicoUsoInsignificante().getPropriedadesTecnico().getCentroInformacao().getId());
							centroInformacaoPropTec.setNome(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getTecnicoUsoInsignificante().getPropriedadesTecnico().getCentroInformacao().getNome());
							centroInformacaoPropTec.setSigla(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getTecnicoUsoInsignificante().getPropriedadesTecnico().getCentroInformacao().getSigla());
							propriedadesTecnicoRequestDTO.setCentroInformacao(centroInformacaoPropTec);
						}

						tecnicoUsoInsignificante.setPropriedadesTecnico(propriedadesTecnicoRequestDTO);
					}

					tecnicoUsoInsignificante.setProfissao(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getTecnicoUsoInsignificante().getProfissao());
					tecnicoUsoInsignificante.setPassaporte(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getTecnicoUsoInsignificante().getPassaporte());
					tecnicoUsoInsignificante.setOrgaoEmissor(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getTecnicoUsoInsignificante().getOrgaoEmissor());
					tecnicoUsoInsignificante.setNumeroConselhoProfissional(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getTecnicoUsoInsignificante().getNumeroConselhoProfissional());
					tecnicoUsoInsignificante.setNome(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getTecnicoUsoInsignificante().getNome());
					tecnicoUsoInsignificante.setNaturalidade(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getTecnicoUsoInsignificante().getNaturalidade());
					tecnicoUsoInsignificante.setFiliacaoPai(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getTecnicoUsoInsignificante().getFiliacaoPai());
					tecnicoUsoInsignificante.setFiliacaoMae(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getTecnicoUsoInsignificante().getFiliacaoMae());
					tecnicoUsoInsignificante.setEstadoEmissorConselhoProfissional(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getTecnicoUsoInsignificante().getEstadoEmissorConselhoProfissional());
					tecnicoUsoInsignificante.setEstadoCivil(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getTecnicoUsoInsignificante().getEstadoCivil());
					tecnicoUsoInsignificante.setDataPassaporte(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getTecnicoUsoInsignificante().getDataPassaporte());
					tecnicoUsoInsignificante.setDataNascimento(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getTecnicoUsoInsignificante().getDataNascimento());
					tecnicoUsoInsignificante.setCpf(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getTecnicoUsoInsignificante().getCpf());
					tecnicoUsoInsignificante.setConselhoProfissional(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getTecnicoUsoInsignificante().getConselhoProfissional());


					if (model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getTecnicoUsoInsignificante().getConjuge() != null) {
						PessoaFisicaConjugeRequestDTO conjuge = new PessoaFisicaConjugeRequestDTO();
						conjuge.setCargo(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getTecnicoUsoInsignificante().getConjuge().getCargo());
						conjuge.setSexo(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getTecnicoUsoInsignificante().getConjuge().getSexo());
						conjuge.setRg(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getTecnicoUsoInsignificante().getConjuge().getRg());
						conjuge.setProfissao(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getTecnicoUsoInsignificante().getConjuge().getProfissao());
						conjuge.setPassaporte(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getTecnicoUsoInsignificante().getConjuge().getPassaporte());
						conjuge.setOrgaoEmissor(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getTecnicoUsoInsignificante().getConjuge().getOrgaoEmissor());
						conjuge.setNumeroConselhoProfissional(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getTecnicoUsoInsignificante().getConjuge().getNumeroConselhoProfissional());
						conjuge.setNome(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getTecnicoUsoInsignificante().getConjuge().getNome());
						conjuge.setNaturalidade(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getTecnicoUsoInsignificante().getConjuge().getNaturalidade());
						conjuge.setFiliacaoPai(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getTecnicoUsoInsignificante().getConjuge().getFiliacaoPai());
						conjuge.setFiliacaoMae(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getTecnicoUsoInsignificante().getConjuge().getFiliacaoMae());
						conjuge.setEstadoEmissorConselhoProfissional(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getTecnicoUsoInsignificante().getConjuge().getEstadoEmissorConselhoProfissional());
						conjuge.setEstadoCivil(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getTecnicoUsoInsignificante().getConjuge().getEstadoCivil());
						conjuge.setDataPassaporte(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getTecnicoUsoInsignificante().getConjuge().getDataPassaporte());
						conjuge.setDataNascimento(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getTecnicoUsoInsignificante().getConjuge().getDataNascimento());
						conjuge.setCpf(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getTecnicoUsoInsignificante().getConjuge().getCpf());
						conjuge.setConselhoProfissional(model.getOutorgaDeclaracoesUso().get(k).getDeclaracaoUso().getTecnicoUsoInsignificante().getConjuge().getConselhoProfissional());
						tecnicoUsoInsignificante.setConjuge(conjuge);
					}

					declaracaoUsoRequestDTO.setTecnicoUsoInsignificante(tecnicoUsoInsignificante);
				}

				processoOutorgaDeclaracaoUsoRequestDTO.setDeclaracaoUso(declaracaoUsoRequestDTO);

				listProcessoOutorgaDeclaracaoUsoRequestDTO.add(k, processoOutorgaDeclaracaoUsoRequestDTO);
			}

			processoOutorgaRequestDTO.setOutorgaDeclaracoesUso(listProcessoOutorgaDeclaracaoUsoRequestDTO);

			processoOutorgaRequestDTO.setPassoAtual(model.getPassoAtual());


			if (model.getResponsavelAprovacao() != null) {
				PessoaRequestDTO responsavelAprov = new PessoaRequestDTO();
				responsavelAprov.setCaixaPostal(model.getResponsavelAprovacao().getCaixaPostal());
				responsavelAprov.setCep(model.getResponsavelAprovacao().getCep());
				responsavelAprov.setCidade(model.getResponsavelAprovacao().getCidade());
				responsavelAprov.setComplemento(model.getResponsavelAprovacao().getComplemento());
				responsavelAprov.setDataCadastro(model.getResponsavelAprovacao().getDataCadastro());
				responsavelAprov.setDataRegimeEspecial(model.getResponsavelAprovacao().getDataRegimeEspecial());
				responsavelAprov.setEmail(model.getResponsavelAprovacao().getEmail());
				responsavelAprov.setEmailAlternativo(model.getResponsavelAprovacao().getEmailAlternativo());
				responsavelAprov.setEndereco(model.getResponsavelAprovacao().getEndereco());
				responsavelAprov.setEstado(model.getResponsavelAprovacao().getEstado());
				responsavelAprov.setFax(model.getResponsavelAprovacao().getFax());
				responsavelAprov.setFaxAlternativo(model.getResponsavelAprovacao().getFaxAlternativo());
				responsavelAprov.setMunicipio(model.getResponsavelAprovacao().getMunicipio());
				responsavelAprov.setNacionalidade(model.getResponsavelAprovacao().getNacionalidade());
				responsavelAprov.setNomePessoa(model.getResponsavelAprovacao().getNomePessoa());
				responsavelAprov.setNomeRazao(model.getResponsavelAprovacao().getNomeRazao());
				responsavelAprov.setNumeroIdentificacao(model.getResponsavelAprovacao().getNumeroIdentificacao());
				responsavelAprov.setPais(model.getResponsavelAprovacao().getPais());
				responsavelAprov.setPeriodoPagamentoRegimeEspecial(model.getResponsavelAprovacao().getPeriodoPagamentoRegimeEspecial());
				responsavelAprov.setPeriodoRegimeEspecial(model.getResponsavelAprovacao().getPeriodoRegimeEspecial());
				responsavelAprov.setPermitirVerCarRT(model.getResponsavelAprovacao().isPermitirVerCarRT());
				responsavelAprov.setPorte(model.getResponsavelAprovacao().getPorte());
				responsavelAprov.setProvincia(model.getResponsavelAprovacao().getProvincia());
				responsavelAprov.setStatus(model.getResponsavelAprovacao().getStatus());
				responsavelAprov.setStatusRegimeEspecial(model.getResponsavelAprovacao().getStatusRegimeEspecial());
				responsavelAprov.setTelefone(model.getResponsavelAprovacao().getTelefone());
				responsavelAprov.setTelefoneAlternativo1(model.getResponsavelAprovacao().getTelefoneAlternativo1());
				responsavelAprov.setTelefoneAlternativo2(model.getResponsavelAprovacao().getTelefoneAlternativo2());
				responsavelAprov.setTipo(model.getResponsavelAprovacao().getTipo());

				UsuarioRequestDTO usuario = new UsuarioRequestDTO();
				usuario.setActive(model.getResponsavelAprovacao().getUser().getActive());
				usuario.setAdministradorAplicativoFiscalizacao(model.getResponsavelAprovacao().getUser().getAdministradorAplicativoFiscalizacao());
				usuario.setAdministrator(model.getResponsavelAprovacao().getUser().getAdministrator());
				usuario.setBloqueado(model.getResponsavelAprovacao().getUser().getBloqueado());
				usuario.setChangePassword(model.getResponsavelAprovacao().getUser().getChangePassword());
				usuario.setDescription(model.getResponsavelAprovacao().getUser().getDescription());
				usuario.setEmail(model.getResponsavelAprovacao().getUser().getEmail());
				usuario.setGroup(model.getResponsavelAprovacao().getUser().getGroup());
				usuario.setLogin(model.getResponsavelAprovacao().getUser().getLogin());

				ModuloRequestDTO modulo = new ModuloRequestDTO();
				modulo.setActive(model.getResponsavelAprovacao().getUser().getModule().getActive());
				modulo.setCode(model.getResponsavelAprovacao().getUser().getModule().getCode());
				modulo.setDescription(model.getResponsavelAprovacao().getUser().getModule().getDescription());
				modulo.setName(model.getResponsavelAprovacao().getUser().getModule().getName());
				modulo.setSystem(model.getResponsavelAprovacao().getUser().getModule().getSystem());
				usuario.setModule(modulo);

				usuario.setName(model.getResponsavelAprovacao().getUser().getName());
				usuario.setPassword(model.getResponsavelAprovacao().getUser().getPassword());
				responsavelAprov.setUser(usuario);
				processoOutorgaRequestDTO.setResponsavelAprovacao(responsavelAprov);
			}

			processoOutorgaRequestDTO.setSituacaoOutorga(model.getSituacaoOutorga());

			if (model.getResponsavelLiberacao() != null) {
				PessoaRequestDTO responsavelLiber = new PessoaRequestDTO();
				responsavelLiber.setCaixaPostal(model.getResponsavelLiberacao().getCaixaPostal());
				responsavelLiber.setCep(model.getResponsavelLiberacao().getCep());
				responsavelLiber.setCidade(model.getResponsavelLiberacao().getCidade());
				responsavelLiber.setComplemento(model.getResponsavelLiberacao().getComplemento());
				responsavelLiber.setDataCadastro(model.getResponsavelLiberacao().getDataCadastro());
				responsavelLiber.setDataRegimeEspecial(model.getResponsavelLiberacao().getDataRegimeEspecial());
				responsavelLiber.setEmail(model.getResponsavelLiberacao().getEmail());
				responsavelLiber.setEmailAlternativo(model.getResponsavelLiberacao().getEmailAlternativo());
				responsavelLiber.setEndereco(model.getResponsavelLiberacao().getEndereco());
				responsavelLiber.setEstado(model.getResponsavelLiberacao().getEstado());
				responsavelLiber.setFax(model.getResponsavelLiberacao().getFax());
				responsavelLiber.setFaxAlternativo(model.getResponsavelLiberacao().getFaxAlternativo());
				responsavelLiber.setMunicipio(model.getResponsavelLiberacao().getMunicipio());
				responsavelLiber.setNacionalidade(model.getResponsavelLiberacao().getNacionalidade());
				responsavelLiber.setNomePessoa(model.getResponsavelLiberacao().getNomePessoa());
				responsavelLiber.setNomeRazao(model.getResponsavelLiberacao().getNomeRazao());
				responsavelLiber.setNumeroIdentificacao(model.getResponsavelLiberacao().getNumeroIdentificacao());
				responsavelLiber.setPais(model.getResponsavelLiberacao().getPais());
				responsavelLiber.setPeriodoPagamentoRegimeEspecial(model.getResponsavelLiberacao().getPeriodoPagamentoRegimeEspecial());
				responsavelLiber.setPeriodoRegimeEspecial(model.getResponsavelLiberacao().getPeriodoRegimeEspecial());
				responsavelLiber.setPermitirVerCarRT(model.getResponsavelLiberacao().isPermitirVerCarRT());
				responsavelLiber.setPorte(model.getResponsavelLiberacao().getPorte());
				responsavelLiber.setProvincia(model.getResponsavelLiberacao().getProvincia());
				responsavelLiber.setStatus(model.getResponsavelLiberacao().getStatus());
				responsavelLiber.setStatusRegimeEspecial(model.getResponsavelLiberacao().getStatusRegimeEspecial());
				responsavelLiber.setTelefone(model.getResponsavelLiberacao().getTelefone());
				responsavelLiber.setTelefoneAlternativo1(model.getResponsavelLiberacao().getTelefoneAlternativo1());
				responsavelLiber.setTelefoneAlternativo2(model.getResponsavelLiberacao().getTelefoneAlternativo2());
				responsavelLiber.setTipo(model.getResponsavelLiberacao().getTipo());

				UsuarioRequestDTO usuarioLiber = new UsuarioRequestDTO();
				usuarioLiber.setActive(model.getResponsavelLiberacao().getUser().getActive());
				usuarioLiber.setAdministradorAplicativoFiscalizacao(model.getResponsavelLiberacao().getUser().getAdministradorAplicativoFiscalizacao());
				usuarioLiber.setAdministrator(model.getResponsavelLiberacao().getUser().getAdministrator());
				usuarioLiber.setBloqueado(model.getResponsavelLiberacao().getUser().getBloqueado());
				usuarioLiber.setChangePassword(model.getResponsavelLiberacao().getUser().getChangePassword());
				usuarioLiber.setDescription(model.getResponsavelLiberacao().getUser().getDescription());
				usuarioLiber.setEmail(model.getResponsavelLiberacao().getUser().getEmail());
				usuarioLiber.setGroup(model.getResponsavelLiberacao().getUser().getGroup());
				usuarioLiber.setLogin(model.getResponsavelLiberacao().getUser().getLogin());

				ModuloRequestDTO moduloLiber = new ModuloRequestDTO();
				moduloLiber.setActive(model.getResponsavelLiberacao().getUser().getModule().getActive());
				moduloLiber.setCode(model.getResponsavelLiberacao().getUser().getModule().getCode());
				moduloLiber.setDescription(model.getResponsavelLiberacao().getUser().getModule().getDescription());
				moduloLiber.setName(model.getResponsavelLiberacao().getUser().getModule().getName());
				moduloLiber.setSystem(model.getResponsavelLiberacao().getUser().getModule().getSystem());
				usuarioLiber.setModule(moduloLiber);

				usuarioLiber.setName(model.getResponsavelLiberacao().getUser().getName());
				usuarioLiber.setPassword(model.getResponsavelLiberacao().getUser().getPassword());
				responsavelLiber.setUser(usuarioLiber);

				processoOutorgaRequestDTO.setResponsavelLiberacao(responsavelLiber);
			}


			processoOutorgaRequestDTO.setPossuiProtocoloSPI(model.getPossuiProtocoloSPI());

			//BlockchainOutorgaServiceClientImp blockchainOutorgaServiceClientImp = new BlockchainOutorgaServiceClientImp();
			//BlockchainResponseDTO response = blockchainOutorgaServiceClientImp.registrarBlockchainProcessoOutorga(processoOutorgaRequestDTO, desconectar);

			//return response;
		}
		catch (Exception e)
		{
			throw new SGIException("Não foi possível registrar blockchain: "+e.getMessage(), SGIException.Level.ERROR);
		}
	}


	private void zerarSequenciaProcessoOutorga() {
		Sequencia sequenciaAtual = sequenciaBO.findByName("ProcessoOutorga.numero");
		if(Integer.parseInt(sequenciaAtual.getYear()) < DateUtil.getYear(new Date())){
			sequenciaBO.updateSequenciaProcessoOutorga(sequenciaAtual);
		}
	}

	private void configuraSituacaoPagamento(Outorga model) {
		TipoProcessoOutorga tipoProcessoOutorga = (TipoProcessoOutorga)model.getTipoProcesso();

		if(ehInsento(model)){
			model.setSituacaoPagamentoProcesso(SituacaoPagamentoProcesso.ISENTO);
		}else if(tipoProcessoOutorga.getTipoCobranca().equals(TipoCobrancaProcesso.EMISSAO_DE_BOLETO)){
			Boleto boleto = emitirBoleto(model);
			if(!boleto.isPersistent()){
				boleto = dao.insert(boleto);
				ProcessoAdministrativoBoleto newProcessoBoleto = new ProcessoAdministrativoBoleto(model, boleto, false);
				newProcessoBoleto = dao.insert(newProcessoBoleto);
				model.getProcessoAdministrativoBoletos().add(newProcessoBoleto);
			}

			if(!boleto.getSituacaoBoleto().equals(SituacaoBoleto.PAGO)){
				model.setSituacaoPagamentoProcesso(SituacaoPagamentoProcesso.PENDENTE);
			}
		}
	}

	private boolean ehInsento(Outorga model) {

		TipoProcessoOutorga tipoProcessoOutorga = model.getTipoProcesso().<TipoProcessoOutorga>self();

		if(tipoProcessoOutorga.getTipoCobranca().equals(TipoCobrancaProcesso.ISENTO)){
			return true;
		}

		List<Pessoa> requerentes = processoAdministrativoBO.getRequerentes(model);
		for(Pessoa requerente: requerentes){
			if(requerente.isJuridica() && requerente.<PessoaJuridica>self().isDeDireitoPublico()){
				return true;
			}
		}

		return false;
	}

	@Override
	public Boleto emitirBoleto(Outorga model) throws SGIException{
		Boleto boleto = getBoleto(model);
		if(boleto != null){
			if(!boleto.getSituacaoBoleto().equals(SituacaoBoleto.CANCELADO) && !boleto.getSituacaoBoleto().equals(SituacaoBoleto.VENCIDO)){
				return boleto;
			}
		}

		return novoBoleto(model);
	}

	private Double getValorBoletoEmUFERMS(Outorga model) throws SGIErrorException{

		if (ehInsento(model)) {
			return new Double(0);
		}

		TipoProcessoOutorga tipoProcesso = model.getTipoProcesso().<TipoProcessoOutorga>self();

		Integer quantidadeDeDURH = getDeclaracoesUsoByProcessoOutorga(model).size();

		//Valor do Relatório Técnico (RT)
		Double RT = NumberUtil.getDoubleOrZero(tipoProcesso.getValorRelatorioTecnico()) * quantidadeDeDURH;

		//Campo de Custo da hora de Técnicos
		Double CH = NumberUtil.getDoubleOrZero(tipoProcesso.getCustoHoraTecnicos());

		 //Campo Número de Técnicos envolvidos;
		Integer T1 = tipoProcesso.getNumeroTecnicosAnalise() != null ? tipoProcesso.getNumeroTecnicosAnalise() : 0;

		//Campo Número de Horas de Análise;
		Double H = NumberUtil.getDoubleOrZero(tipoProcesso.getNumeroHorasAnalise());

		//Custo dos Serviços Técnicos
		Double ST = 0.0d;

		if(tipoProcesso.getUsarNumeroDURHs() != null && tipoProcesso.getUsarNumeroDURHs()){
			ST = (T1 * H * CH * quantidadeDeDURH);
		}else{
			ST = (T1 * H * CH);
		}

		//Percentual de custo administrativo
		Double percentualCusto = NumberUtil.getDoubleOrZero(tipoProcesso.getPercentualCustoAdministrativo());

		//Custo Administrativo (CA)
		Double CA = (((RT+ST)/100) * percentualCusto);

		Double valorDoCustoAdministrativo = (RT + ST + CA);

		if(valorDoCustoAdministrativo <= 0){
			throw new SGIErrorException("Não foi possível encontrar o valor correto das custas do seu Processo de Outorga. Por favor, entre em contato com a nossa central de atendimento");
		}

		return valorDoCustoAdministrativo;
	}

	private Boleto novoBoleto(Outorga model) throws SGIException{
		try {
			Date hoje = new Date();
			Boleto boleto = new Boleto();
			boleto.setPessoa(contemProcessoOutorgaTransferido(model) ? model.getRequerenteTransferencia() : model.getRequerente());
			boleto.setDataEmissao(hoje);
			boleto.setSituacaoBoleto(SituacaoBoleto.EMITIDO);

			Calendar dataVencimento = Calendar.getInstance();
			dataVencimento.setTime(hoje);
			dataVencimento.add(Calendar.DAY_OF_MONTH , 30);
			boleto.setDataVencimento(dataVencimento.getTime());


			//Seta o valor em UFERMS do boleto
			boleto.setValorUferms(getValorBoletoEmUFERMS(model));

			//Seta o valor a ser PAGO do boleto
			boleto.setValorReal(ufermsBO.getValorReal(hoje, boleto.getValorUferms()));

			boleto.setTipoArrecadacaoBoleto(tipoArrecadacaoBoletoBO.getByCodigo(TIPOARRECADACAOBOLETO));

			if (model.getNumero() != null && model.getProcessoOutorgaRenovacao() == null){
				boleto.setObservacao("Guia de recolhimento referente ao Processo de Outorga "
						+ model.getNumero().replace("PRE", "") + ". " + NEWLINE
						+ "Não receber após vencimento.");
			} if (model.getNumero() != null && model.getProcessoOutorgaRenovacao() != null){
				boleto.setObservacao("Guia de recolhimento referente à Renovação Processo de Outorga "
						+ model.getNumero().replace("PRE", "") + ". " + NEWLINE
						+ "Não receber após vencimento.");
			} else{
				boleto.setObservacao("Não receber após vencimento.");
			}

			return boleto;
		} catch (SGIException e) {
			throw e;
		} catch (Exception e) {
			logger.error(e);
			throw new SGIErrorException("Não foi possível emitir boleto das custas processuais de Outorga. Por favor, entre em contato com a nossa central de atendimento.");
		}
	}

	@Override
	public Boleto getBoleto(Outorga model) throws SGIException{
		return processoAdministrativoBO.getUltimoBoleto(model);
	}

	private void deleteAllProcessoOutorgaDocumentos(Outorga model){
		try {
			dao.deleteCollection(model, ProcessoAdministrativoDocumento.class);
		} catch (SGIException e) {
			throw new SGIException("Não foi possível deletar ProcessoOutorgaDocumentos.",Level.INFO);
		}
		model.getProcessoAdministrativoDocumentos().clear();
	}

	@Override
	public List<ProcessoOutorgaDeclaracaoUso> getProcessoOutorgaDeclaracaoUso(Outorga model) throws SGIException {
		try {
			return dao.<ProcessoOutorgaDeclaracaoUso> runNamedQuery("ProcessoOutorgaDeclaracaoUso.findAllByProcessoOutorga")
						.setParam("processoOutorga", model).getResultList();
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}

	@Override
	public List<ProcessoAdministrativoDocumento> getProcessoOutorgaDocumentos(Outorga model) throws SGIException {
		try {
			return dao.<ProcessoAdministrativoDocumento> runNamedQuery("ProcessoAdministrativoDocumento.findAllByProcessoAdministrativo")
						.setParam("processoAdministrativo", model).getResultList();
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}

	@Override
	public List<ProcessoAdministrativoDocumento> getProcessoOutorgaDocumentosComplementares(Outorga model) throws SGIException {
		try {
			return dao.<ProcessoAdministrativoDocumento> runNamedQuery("ProcessoAdministrativoDocumento.findAllComplementaresByProcessoAdministrativo")
					.setParam("processoAdministrativo", model)
					.setParam("tipoDocumentoComplementar", TipoDocumentoComplementar.RETIFICACAO)
					.getResultList();
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}


	@Override
	public ConfiguracaoUsoOutorga getConfiguracaoUsoOutorgaByAtributos(ProcessoOutorgaDeclaracaoUso processoOutorgaDeclaracaoUso, TipoProcessoOutorga tipoProcessoOutorga) throws SGIException {
		try {
			if(tipoProcessoOutorga == null){
				throw new SGIException("Tipo de Processo - Preenchimento Obrigatório.",Level.ERROR);
			}
			Barramento barramento;
			if (processoOutorgaDeclaracaoUso.getDeclaracaoUso().getPontoInterferencia() instanceof Barramento) {
				barramento = (Barramento) processoOutorgaDeclaracaoUso
						.getDeclaracaoUso().getPontoInterferencia();
				if(barramento.getArmazenamentoAgua() != null && barramento.getArmazenamentoAgua() == true){
					List<ConfiguracaoUsoOutorga> results = dao.<ConfiguracaoUsoOutorga> runNamedQuery("ConfiguracaoUsoOutorga.findConfiguracaoUsoByAtributosSemFinalidade")
							.setParam("tipoProcessoOutorga", (TipoProcessoOutorga)processoOutorgaDeclaracaoUso.getProcessoOutorga().getTipoProcesso())
							.setParam("usaAgua", processoOutorgaDeclaracaoUso.getDeclaracaoUso().getPontoInterferencia().getUsaAgua())
							.setParam("possuiLicencaAutorizacaoParaUsoDeAgua", processoOutorgaDeclaracaoUso.getDeclaracaoUso().getPontoInterferencia().getPossuiLicensaAutorizacao())
							.setParam("tipoPontoInterferencia", processoOutorgaDeclaracaoUso.getDeclaracaoUso().getTipoPontoInterferencia())
							.getResultList();

					if(results != null && !results.isEmpty()){
						return results.get(0);
					}
					return null;
				}
			}
				List<ConfiguracaoUsoOutorga> list = dao.<ConfiguracaoUsoOutorga> runNamedQuery("ConfiguracaoUsoOutorga.findConfiguracaoUsoByAtributos")
					.setParam("tipoProcessoOutorga", (TipoProcessoOutorga)processoOutorgaDeclaracaoUso.getProcessoOutorga().getTipoProcesso())
					.setParam("usaAgua", processoOutorgaDeclaracaoUso.getDeclaracaoUso().getPontoInterferencia().getUsaAgua())
					.setParam("possuiLicencaAutorizacaoParaUsoDeAgua", processoOutorgaDeclaracaoUso.getDeclaracaoUso().getPontoInterferencia().getPossuiLicensaAutorizacao())
					.setParam("tipoPontoInterferencia", processoOutorgaDeclaracaoUso.getDeclaracaoUso().getTipoPontoInterferencia())
					.setParam("tipoFinalidadeUso", processoOutorgaDeclaracaoUso.getDeclaracaoUso().getTipoFinalidadeUso())
					.getResultList();

				if(list != null && !list.isEmpty()){
					return list.get(0);
				}

				return null;
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}


	@Override
	public ConfiguracaoOutorgaPonto getConfiguracaoOutorgaPontoByAtributos(ProcessoOutorgaDeclaracaoUso processoOutorgaDeclaracaoUso) throws SGIException{
		try {
			if(processoOutorgaDeclaracaoUso.getProcessoOutorga().getTipoProcesso() == null){
				throw new SGIException("Tipo de Processo - Preenchimento Obrigatório.",Level.ERROR);
			}

			List<ConfiguracaoOutorgaPonto> list =  dao.<ConfiguracaoOutorgaPonto> runNamedQuery("ConfiguracaoOutorgaPonto.findConfiguracaoOutorgaPontoByAtributos")
				.setParam("tipoProcessoOutorga", (TipoProcessoOutorga)processoOutorgaDeclaracaoUso.getProcessoOutorga().getTipoProcesso())
				.setParam("tipoPontoInterferencia", processoOutorgaDeclaracaoUso.getDeclaracaoUso().getTipoPontoInterferencia())
				.getResultList();

			if(list != null && !list.isEmpty()){
				return list.get(0);
			}

			return null;

		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}

	@Override
	public ConfiguracaoPontoFinalidade getConfiguracaoPontoFinalidadeByAtributos(ProcessoOutorgaDeclaracaoUso processoOutorgaDeclaracaoUso) throws SGIException{
		try {
			if(processoOutorgaDeclaracaoUso.getProcessoOutorga().getTipoProcesso() == null){
				throw new SGIException("Tipo de Processo - Preenchimento Obrigatório.",Level.ERROR);
			}

			ConfiguracaoOutorgaPonto configuracaoOutorgaPonto = getConfiguracaoOutorgaPontoByAtributos(processoOutorgaDeclaracaoUso);

			return dao.<ConfiguracaoPontoFinalidade> runNamedQuery("ConfiguracaoPontoFinalidade.findConfiguracaoPontoFinalidadeByAtributos")
				.setParam("configuracaoOutorgaPonto", configuracaoOutorgaPonto)
				.setParam("tipoFinalidadeUso", processoOutorgaDeclaracaoUso.getDeclaracaoUso().getTipoFinalidadeUso())
				.getSingleResult();
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}

	@Override
	public List<GrupoPontoOutorga> getGruposPontoOutorgaByTipoProcesso(TipoProcessoOutorga tipoProcessoOutorga) throws SGIException{
		return dao.<GrupoPontoOutorga> runNamedQuery("GrupoPontoOutorga.findAllByTipoProcessoOutorga")
				.setParam("tipoProcessoOutorga", tipoProcessoOutorga)
				.getResultList();
	}

	@Override
	public List<Outorga> findFiltered(Class<Outorga> clazz, Integer startingAt, Integer maxPerPage, Map<String, Object> filters, String order, String... orderBy) throws SGIException {
		String sql = "Select po From Outorga po "
				+ " JOIN po.processoAdministrativoParticipes pap "
				+ " LEFT JOIN po.outorgaDeclaracoesUso pod "
				+ " Where po.situacaoOutorga != br.gov.ms.imasul.siriema.domain.SituacaoOutorga.EXCLUIDO"
				+ " And Exists( Select p From ProcessoAdministrativoParticipe p "
				+ " 			Where p.pessoa = :pessoa "
				+ " 			And p.processoAdministrativo = po "
				+ " 			And p.papel.codigo IN ('requerente','procurador','requerente_transferencia')) ";
		sql += getSqlFiltered(filters);

		sql += " GROUP BY po Order By po.numero Desc";

		TypedQuery<Outorga> query = dao.createQuery(sql, Outorga.class, new DefaultPaging(startingAt, maxPerPage));

		setParameterFiltered(filters, query);

		return query.getResultList();
	}

	@Override
	public Long getRowCountFiltered(Map<String, Object> filters, Class<Outorga> clazz) throws ClassNotFoundException {

		try {
			String sql = "Select Count(DISTINCT po) From Outorga po"
					+ " JOIN po.processoAdministrativoParticipes pap "
					+ " LEFT JOIN po.outorgaDeclaracoesUso pod "
					+ " Where po.situacaoOutorga != br.gov.ms.imasul.siriema.domain.SituacaoOutorga.EXCLUIDO "
					+ " And Exists( Select p From ProcessoAdministrativoParticipe p "
		            + " 			Where p.pessoa = :pessoa "
		            + "   			And p.processoAdministrativo = po "
		            + "   			And p.papel.codigo IN ('requerente','procurador','requerente_transferencia')) ";

			sql += getSqlFiltered(filters);

			Query query = dao.createQuery(sql);

			setParameterFiltered(filters, query);

			return (Long) query.getSingleResult();
		} catch (SGIException e) {
			logger.debug(e);
		}
		return null;
	}

	private String getSqlFiltered(Map<String, Object> filters) {
		String sql = "";
		for (Map.Entry<String, Object> filter : filters.entrySet()) {
			if (filter.getValue() != null && filter.getValue() != "") {

				String attName = filter.getKey();
				String paramName = ":"+attName.replace(".", "");

					if(attName.equals("numero")){
						sql += "And po.numero LIKE "+paramName;
					}else if(attName.equals("nomeRequerente")){
						sql += " And ((pap.pessoa.id In (Select pf.id From PessoaFisica pf WHERE pf.nome LIKE :nomeRequerente)"
								+ "Or pap.pessoa.id In (Select pj.id From PessoaJuridica pj WHERE pj.razaoSocial LIKE :nomeRequerente)) And pap.papel.codigo = 'requerente')";
					}else if(attName.equals("identificacao")){
						sql += " And (pap.pessoa.id In (Select pf.id From PessoaFisica pf WHERE pf.cpf LIKE :identificacao)"
						+ "Or pap.pessoa.id In (Select pj.id From PessoaJuridica pj WHERE pj.cnpj LIKE :identificacao))";
					}else if(attName.equals("numeroDurh")){
						sql += " And pod.declaracaoUso.numero LIKE "+paramName;
					}else if(attName.equals("tipoProcesso")){
						sql += " And po.tipoProcesso = :tipoProcesso";
					}else if(attName.equals("tipoPontoInterferencia")){
						sql += " And pod.declaracaoUso.tipoPontoInterferencia = "+paramName;
					}else if(attName.equals("tipoFinalidadeUso")){
						sql += " And pod.declaracaoUso.tipoFinalidadeUso = "+paramName;
					}else if(attName.equals("etapa")){
						sql += " And po.tramitacaoAtual.etapa = "+paramName;
					}
				}
			}
		return sql;
	}

	private void setParameterFiltered(Map<String, Object> filters, Query query) {
		for (Map.Entry<String, Object> filter : filters.entrySet()) {
			if (filter.getValue() != null && filter.getValue() != "") {

				String attName = filter.getKey();
				String paramName = attName.replace(".", "");
				Object value = filter.getValue();
					if(value instanceof String){
						query.setParameter(paramName, "%"+value+"%");
					}else{
						query.setParameter(paramName, value);
					}
			}
		}
	}

	@Override
	public List<Outorga> findByPessoa(Pessoa pessoa, QueryPaging paging) throws SGIException {
		try {
			 return dao.<Outorga> createNamedQuery("Outorga.findByPessoa", Outorga.class, paging)
					 				.setParameter("pessoa", pessoa)
					 				.setParameter("situacao", SituacaoOutorga.EXCLUIDO)
					 				.setParameter("situacaoRetificado", SituacaoOutorga.RETIFICADO)
					 					.getResultList();
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}

	@Override
	public List<Outorga> findByPessoa(Pessoa pessoa, QueryPaging paging, String sorting, String sortOrder) throws SGIException {
		try {

			String sql = "Select DISTINCT(o) From Outorga o JOIN o.processoAdministrativoParticipes pap "
					+ " Where o.situacaoOutorga != :situacao And o.situacaoOutorga != :situacaoRetificado "
            		+ " And Exists( Select p From ProcessoAdministrativoParticipe p "
            		+ " Where p.pessoa = :pessoa "
                    + "   And p.processoAdministrativo = o "
                    + "   And p.papel.codigo IN ('requerente','procurador','requerente_transferencia')) ";

			if (sorting !=null && !sorting.equals("") && !sorting.contains("tipoProcesso") && !sorting.contains("tramitacaoAtual") && !sorting.contains("situacaoOutorga")) {
				sql += " Order By "+sorting+ " "+sortOrder;
			}

			TypedQuery<Outorga> query = dao.createQuery(sql, Outorga.class, paging);
			query.setParameter("pessoa", pessoa)
				.setParameter("situacao", SituacaoOutorga.EXCLUIDO)
				.setParameter("situacaoRetificado", SituacaoOutorga.RETIFICADO);

			return query.getResultList();

		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}

	@Override
	public Long countByPessoa(Pessoa pessoa) throws SGIException {
		try {
			 return (Long) dao.createNamedQuery("Outorga.countByPessoa")
					 			.setParameter("pessoa", pessoa)
					 			.setParameter("situacao", SituacaoOutorga.EXCLUIDO)
					 			.setParameter("situacaoRetificado", SituacaoOutorga.RETIFICADO)
					 				.getSingleResult();
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}

	@Override
	public Pessoa getRequerente(Outorga model) throws SGIException {
		try {
			 return (Pessoa) dao.createNamedQuery("Outorga.getRequerente")
					 			.setParameter("outorga", model)
					 				.getSingleResult();

		} catch (NoResultException e) {
			return null;
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}

	@Override
	public void delete(Outorga model) throws SGIException {
		try {
			model = super.save(model);
			if(model.getSituacaoProcesso().equals(SituacaoProcesso.PRE_PROCESSO)){
				if (model.getSituacaoPagamentoProcesso() == null
						|| model.getSituacaoPagamentoProcesso().equals(SituacaoPagamentoProcesso.PENDENTE)
						|| model.getSituacaoPagamentoProcesso().equals(SituacaoPagamentoProcesso.ISENTO)) {
					model.setSituacaoOutorga(SituacaoOutorga.EXCLUIDO);
					verificarAlterarDURHsParaCancelada(model, MotivoCancelamentoDeclaracaoUso.EXCLUSAO_PROCESSO);
				} else{
					throw new SGIErrorException("Um processo que já foi PAGO, ou FORMALIZADO, não pode ser excluído.");
				}
			}else{
				throw new SGIErrorException("Somente os processos com a situação PR&Eacute;-PROCESSO podem ser excluídos.");
			}
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}

	@Override
	public void verificarAlterarDURHsParaCancelada(Outorga outorga, MotivoCancelamentoDeclaracaoUso motivo) {
		for (ProcessoOutorgaDeclaracaoUso processoOutorgaDeclaracaoUso : getProcessoOutorgaDeclaracaoUso(outorga)) {
			if (SituacaoDeclaracaoUso.EM_SOLICITACAO.equals(processoOutorgaDeclaracaoUso.getDeclaracaoUso().getSituacao()) ||
					(processoOutorgaDeclaracaoUso.getDeclaracaoUso().getSituacaoAnterior() != null &&
							SituacaoDeclaracaoUso.EM_SOLICITACAO.equals(processoOutorgaDeclaracaoUso.getDeclaracaoUso().getSituacaoAnterior()))) {
				DeclaracaoUso declaracaoUso = processoOutorgaDeclaracaoUso.getDeclaracaoUso();
				declaracaoUso.setSituacao(SituacaoDeclaracaoUso.CANCELADA);
				declaracaoUso.setJustificativa("CANCELAMENTO DA DECLARAÇÃO DE USO DE RECURSOS HÍDRICOS POR " + motivo.getValor() + " DE " + outorga.getTipoProcesso().getDescricao());
				declaracaoUsoBO.save(declaracaoUso);
			}
		}
	}


	@Override
	public List<Outorga> findAllProcessosOutorgasComPortariaVencida(Date dataAtual, SituacaoPortariaOutorga situacaoPortaria, SituacaoOutorga situacaoOutorga) {
    	try{
    		return dao.<Outorga> runNamedQuery("Outorga.findAllProcessosOutorgasComPortariaVencida")
					.setParam("dataAtual", new Date())
					.setParam("situacaoPortaria", SituacaoPortariaOutorga.EMITIDA)
					.setParam("situacaoOutorga", SituacaoOutorga.DEFERIDO)
					.getResultList();
		}catch (Exception e) {
    		throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}

	@Override
	public Outorga findByNumero(String numero) throws SGIException {
		try {
			return dao.<Outorga> runNamedQuery("Outorga.findByNumero")
					.setParam("numero", numero)
					.getSingleResult();
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}

	@Override
	public Outorga findProcessoOutorgaDeferidoByNumero(String numero) throws SGIException {
		try {
			return dao.<Outorga> runNamedQuery("Outorga.findProcessoOutorgaDeferidoByNumero")
					.setParam("numero", numero)
					.getSingleResult();
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}

	@Override
	public Outorga findByNumeroAndNotCanceladoOrRetificadoOrVencida(String numero) throws SGIException {
		try {
			return dao.<Outorga> runNamedQuery("Outorga.findByNumeroAndNotCanceladoOrRetificadoOrVencida")
					.setParam("numero", numero)
					.getSingleResult();
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}

	@Override
	public List<DeclaracaoUso> getDeclaracoesUsoByProcessoOutorga(Outorga model){
		Map<String, Object> filters = new HashMap<String, Object>();
		List<DeclaracaoUso> listDURHs = new ArrayList<DeclaracaoUso>();

		if(model.getProcessoOutorgaTransferido() != null){
			filters.put("processoOutorga",model.getProcessoOutorgaTransferido());
		}else if(model.getProcessoOutorgaRenovacao() != null){
			filters.put("processoOutorga",model.getProcessoOutorgaRenovacao());
		}else if(model.getProcessoOutorgaPreventiva() != null){
			filters.put("processoOutorga",model.getProcessoOutorgaPreventiva());
		}else{
			filters.put("processoOutorga",model);
		}

		List<ProcessoOutorgaDeclaracaoUso> list = dao.findAllByFilter(ProcessoOutorgaDeclaracaoUso.class, filters, new DefaultSorting(), new DefaultPaging());
		for(ProcessoOutorgaDeclaracaoUso podu : list){
			listDURHs.add(podu.getDeclaracaoUso());
		}

		return listDURHs;
	}

	@Override
	public List<DeclaracaoUso> findAllDeclaracaoUsoBySituacaoAprovado() throws SGIException {
		try {
			return dao.<DeclaracaoUso> runNamedQuery("DeclaracaoUso.findAllDeclaracaoUsoBySituacaoAprovado").getResultList();
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}

	@Override
	public void validaPrerequisitosProcesso(Outorga model, DeclaracaoUso durh) throws SGIException {
		Map<String, Object> filters = new HashMap<String, Object>();
		filters.put("processoOutorga.situacaoOutorga", SituacaoOutorga.DEFERIDO);
		filters.put("declaracaoUso", durh);

		//Pega todos os processos da DURH que será inserida
		List<ProcessoOutorgaDeclaracaoUso> solicitacoes = dao.findAllByFilter(ProcessoOutorgaDeclaracaoUso.class, filters, new DefaultSorting(), new DefaultPaging());

		//Pega as dependencias do processo, configuradas na aba relação do Tipo de Processo de Outorga
		List<DependenciaTipoProcessoOutorga> dependencias = model.getTipoProcesso().<TipoProcessoOutorga>self().getDependenciaTipoProcessoOutorgas();

		if(dependencias == null || dependencias.isEmpty()){
			return;
		}

		//Separa todos os tipos de processo
		List<TipoProcessoOutorga> tiposDeProcessoRequisitos = new ArrayList<TipoProcessoOutorga>();
		for(DependenciaTipoProcessoOutorga dtpo: dependencias){
			tiposDeProcessoRequisitos.add(dtpo.getTipoProcessoOutorgaDependente());
		}

		boolean test = false;

		/*
		 * Verifica se a DURH possui algum processo que seja compativel com
		 * os tipos de processo configurado como dependencia, caso não exista nenhum processo compativel,
		 * uma mensagem de erro será retornada.
		 */
		for(ProcessoOutorgaDeclaracaoUso podu: solicitacoes){

			Outorga processo = podu.getProcessoOutorga();

			if(!hasPortariaEmitida(processo)){
				continue;
			}

			if(tiposDeProcessoRequisitos.contains(podu.getProcessoOutorga().getTipoProcesso())){
				test = true;
				break;
			}
		}

		if(!test){
			throw new SGIErrorException("Para  esta Declaração de Uso e Tipo de Processo de Outorga, necessita ter solicitado antes um Processo de Outorga Pré-Requisito para que este seja solicitado.");
		}
	}

	public boolean hasPortariaEmitida(Outorga model){
		List<PortariaOutorga> portariasOutorga = portariaOutorgaBO.findAllByProcessoOutorga(model);
 		for(PortariaOutorga po: portariasOutorga){
			if(po.getSituacao().equals(SituacaoPortariaOutorga.EMITIDA)){
				return true;
			}
		}

		return false;
	}

	@Override
	public void saveRelatorioFotografico(Outorga model,
			ProcessoAdministrativoDocumento relatorioFotografico, Pessoa pessoa) {
		List<ProcessoAdministrativoDocumento> lst = model.getProcessoAdministrativoDocumentos();
		Documento documento = documentoBO.findByProperty("RELATORIO_FOTOGRAFICO");
		ProcessoAdministrativoDocumento toDelete=null;
		for (ProcessoAdministrativoDocumento pad  : lst) {
			if(pad.getDocumento().equals(documento)){
				toDelete=pad;
			}
		}
		if(toDelete!=null){
			lst.remove(toDelete);
			processoAdministrativoDocumentoBO.delete(toDelete);
			relatorioFotografico.setId(null);
		}

		relatorioFotografico.setDocumento(documento);
		relatorioFotografico.setTipoDocumentoComplementar(TipoDocumentoComplementar.RELATORIO);
		relatorioFotografico.setDataEnvio(new Date());
		relatorioFotografico.setPessoa(pessoa);
		relatorioFotografico.setProcessoAdministrativo(model);
		model.getProcessoAdministrativoDocumentos().add(relatorioFotografico);
		int prazoCumprimento = ((TipoProcessoOutorga)model.getTipoProcesso()).getPrazoCumprimento();
		if(DateUtil.compare(DateUtil.add(model.getDataAprovacao(), prazoCumprimento, Calendar.DAY_OF_YEAR), new Date()) < 0){
			model.setSituacaoRelatorioOutorga(SituacaoRelatorioOutorga.ENTREGUE_FORA_DO_PRAZO);
		}else{
			model.setSituacaoRelatorioOutorga(SituacaoRelatorioOutorga.ENTREGUE_NO_PRAZO);
		}
		processoAdministrativoBO.save(model);
	}


	@Override
	public List<Outorga> findAllProcessosOutorgasPreRequisitoDeferidoComPortariaEmitida(TipoProcessoAdministrativo tipoProcessoOutorga, Pessoa pessoa, CentroInformacao centroInformacao, boolean requerente) {
		Papel papel;

		 if (requerente) {
			 papel = papelBO.getRequerente();
		 } else {
			 papel = papelBO.getProcurador();
		 }

		return new ProcessoOutorgaRepository(dao.getEntityManager())
				.findAllProcessosOutorgasPreRequisitoDeferidoComPortariaEmitida(tipoProcessoOutorga, pessoa, centroInformacao, papel);
	}

	@Override
	public List<Outorga> findProcessosPreRequisitosByTipoProcessoAndUsuarioLogado(TipoProcessoAdministrativo tipoProcesso, Pessoa pessoa, boolean requerente)
			throws ProcessosDePreRequisitosException {
		List<Outorga> processosPreRequisitos = new ArrayList<>();

		if(tipoProcessoOutorgaBO.tipoProcessoPossuiDependencia(tipoProcesso)){
			processosPreRequisitos = findAllProcessosOutorgasPreRequisitoDeferidoComPortariaEmitida(tipoProcesso, pessoa, getCentroInformacaoCAT(), requerente);
			notificaUsuarioSeNaoPossuiProcessosDePreRequisito(processosPreRequisitos);
		}

		return processosPreRequisitos;
	}

	@Override
	public boolean contemProcessoOutorgaPreRequisito(Outorga model) {
		return model.getProcessoOutorgaPreventiva() != null;
	}

	@Override
	public boolean contemProcessoOutorgaTransferido(Outorga model) {
		return model.getProcessoOutorgaTransferido() != null;
	}

	private void notificaUsuarioSeNaoPossuiProcessosDePreRequisito(List<Outorga> listProcessosPreRequisitos) throws ProcessosDePreRequisitosException {
		if(listProcessosPreRequisitos.isEmpty()){
			throw new ProcessosDePreRequisitosException("Não foi encontrado Processo de Outorga Deferido Anteriormente para este tipo de Processo.");
		}
	}

	/**
	 *
	 * @param declaracaoUso
	 * @return retorna true se a DURH está vinculado a um Processo de Outorga em ativo, ou seja, não pode Cancelar a DURH.
	 * retorna false se a DURH está vinculada somente a processos com situação igual a Cancelado ou Excluído, ou seja, pode Cancelar a DURH.
	 */

	public boolean existeProcessoVinculadoPermiteCancelarEstaDeclaracaoUso(DeclaracaoUso declaracaoUso) throws SGIException {
		try {
			List<ProcessoOutorgaDeclaracaoUso> processoOutorgaDeclaracaoUsos =
					dao.<ProcessoOutorgaDeclaracaoUso> runNamedQuery("ProcessoOutorgaDeclaracaoUso.findAllByDeclaracaoUso")
							.setParam("declaracaoUso", declaracaoUso).getResultList();

			if(processoOutorgaDeclaracaoUsos.isEmpty()){
				return false;
			}

			boolean naoPermiteCancelar = false;
			boolean permiteCancelar = true;

			for (ProcessoOutorgaDeclaracaoUso processoOutorgaDeclaracaoUso : processoOutorgaDeclaracaoUsos) {
				switch (processoOutorgaDeclaracaoUso.processoOutorga.getSituacaoOutorga()) {
					case CANCELADO:
					case EXCLUIDO:
					case RETIFICADO:
						permiteCancelar = true;
						if(naoPermiteCancelar == true)
							return false;
						break;

					default:
						naoPermiteCancelar = true;
						if(naoPermiteCancelar)
						return naoPermiteCancelar;
				}
			}
			return false;

		} catch (Exception e) {
			throw new SGIErrorException(e.getMessage());
		}

	}

	@Override
	public boolean possuiProcessoOutorgaVinculadoAEstaDurhQuePermiteEdicaoDestaDeclaracaoUso(DeclaracaoUso declaracaoUso) {
		return existeProcessoVinculado(declaracaoUso);
	}

	public boolean existeProcessoVinculado(DeclaracaoUso declaracaoUso)
			throws SGIException {
		try {
			List<ProcessoOutorgaDeclaracaoUso> processoOutorgaDeclaracaoUsos =
					dao.<ProcessoOutorgaDeclaracaoUso> runNamedQuery("ProcessoOutorgaDeclaracaoUso.findAllByDeclaracaoUso")
					.setParam("declaracaoUso", declaracaoUso).getResultList();

            if(processoOutorgaDeclaracaoUsos.isEmpty()){
                return false;
            }
            
            if (validaSituacoesOutorgaNosProcessosOutorgaDeclaracaoUso(processoOutorgaDeclaracaoUsos)) return true;

            if (validaSituacoesOutorgaPermitemEdicaoDeclaracaoUso(processoOutorgaDeclaracaoUsos)) return true;


            return false;

        } catch (Exception e) {
            throw new SGIErrorException(e.getMessage());
        }

    }

	private List<ProcessoOutorgaDeclaracaoUso> getProcessosOutorgaDeclaracaoUsoValidandoSeProcessosTemPreRequisito(List<ProcessoOutorgaDeclaracaoUso> processoOutorgaDeclaracaoUsos) {
		boolean removePreRequisito = false;
		List<ProcessoOutorgaDeclaracaoUso> processoOutorgaDeclaracaoUsoPreventiva = new ArrayList<>();
		for (ProcessoOutorgaDeclaracaoUso  processoOutorgaDeclaracaoUso : processoOutorgaDeclaracaoUsos) {
			if (processoOutorgaDeclaracaoUso.getProcessoOutorga() != null &&
					processoOutorgaDeclaracaoUso.getProcessoOutorga().getProcessoOutorgaPreventiva() != null){
				removePreRequisito = true;
			} else {
				processoOutorgaDeclaracaoUsoPreventiva.add(processoOutorgaDeclaracaoUso);
			}
		}

		if (removePreRequisito && !processoOutorgaDeclaracaoUsoPreventiva.isEmpty()) {
			processoOutorgaDeclaracaoUsos.removeAll(processoOutorgaDeclaracaoUsoPreventiva);
		}
		return processoOutorgaDeclaracaoUsos;
	}

	private boolean validaSituacoesOutorgaPermitemEdicaoDeclaracaoUso(List<ProcessoOutorgaDeclaracaoUso> processoOutorgaDeclaracaoUsos) {
		processoOutorgaDeclaracaoUsos = getProcessosOutorgaDeclaracaoUsoValidandoSeProcessosTemPreRequisito(processoOutorgaDeclaracaoUsos);
		for (ProcessoOutorgaDeclaracaoUso processoOutorgaDeclaracaoUso : processoOutorgaDeclaracaoUsos) {
			if(processoOutorgaDeclaracaoUso.processoOutorga != null &&
					processoOutorgaDeclaracaoUso.processoOutorga.getSituacaoOutorga() != null) {
				switch (processoOutorgaDeclaracaoUso.processoOutorga.getSituacaoOutorga()) {
					case CRIADO:
					case DEFERIDO:
					case INDEFERIDO:
					case RECUSADO:
						return true;
				}
			}
		}
		return false;
	}

    private boolean validaSituacoesOutorgaNosProcessosOutorgaDeclaracaoUso(List<ProcessoOutorgaDeclaracaoUso> processoOutorgaDeclaracaoUsos) {
        boolean excluido = false;
        boolean tipoSituacaoDiferenteSerValidado = false;
        for (ProcessoOutorgaDeclaracaoUso processoOutorgaDeclaracaoUso : processoOutorgaDeclaracaoUsos) {
			if(processoOutorgaDeclaracaoUso.processoOutorga != null &&
					processoOutorgaDeclaracaoUso.processoOutorga.getSituacaoOutorga() != null) {
				switch (processoOutorgaDeclaracaoUso.processoOutorga.getSituacaoOutorga()) {
					case EXCLUIDO:
						excluido = true;
						if (tipoSituacaoDiferenteSerValidado)
							return true;
						break;
					case RECUSADO:
					case CRIADO:
						tipoSituacaoDiferenteSerValidado = true;
						if (excluido)
							return true;

				}
			}
        }
        return false;
    }

   	private boolean estaComPortariaEmitida(Outorga model) {
        for (PortariaOutorga portariaOutorga : model.getPortariasOutorga()){
            if (SituacaoPortariaOutorga.EMITIDA.equals(portariaOutorga.getSituacao())) {
                return true;
            }
        }
        return false;
    }

	private void configureParticipesToPersiste(Outorga model){
		if(model.isPersistent()) {
			List<ProcessoAdministrativoParticipe> participes = processoAdministrativoBO.getProcessoAdministrativoParticipes(model);
			model.setProcessoAdministrativoParticipes(participes);
		}
	}

    public boolean hasCopyDocumentsRequired(Outorga newModel){
		if (newModel.getProcessoOutorgaPreventiva() != null && (newModel.getArquivosCopiado() == null || !newModel.getArquivosCopiado())){
			return true;
		}
		return false;
	}

	private void copyAndSaveDadosParticipesDeProcessoAnteriorSePossuiPreRequisito(Outorga model, List<ProcessoAdministrativoParticipe> participesProcessoOutorga){
		if (!model.isPersistent() && tipoProcessoOutorgaBO.tipoProcessoPossuiDependencia(model.getTipoProcesso()) && model.getProcessoOutorgaPreventiva() != null) {

			List<ProcessoAdministrativoParticipe> participesProcessoPreRequisito = model.getProcessoOutorgaPreventiva().getProcessoAdministrativoParticipes();

			for (ProcessoAdministrativoParticipe processoAdministrativoParticipe : participesProcessoPreRequisito) {
				if (!participesProcessoOutorga.contains(processoAdministrativoParticipe)) {
					participesProcessoOutorga.add(processoAdministrativoParticipe);
				}

			}

			processoAdministrativoBO.save(model, participesProcessoPreRequisito);
		}
	}

	private void copyAndSaveDadosParticipesDeProcessoAnteriorSeForTransferencia(Outorga model, List<ProcessoAdministrativoParticipe> participesProcessoOutorga){
		if(!model.isPersistent() && tipoProcessoOutorgaBO.tipoProcessoPossuiDependencia(model.getTipoProcesso()) && model.getProcessoOutorgaTransferido() != null) {

			List<ProcessoAdministrativoParticipe> participesProcessoASerTransferido = model.getProcessoOutorgaTransferido().getProcessoAdministrativoParticipes();

			participesProcessoOutorga.addAll(participesProcessoASerTransferido);

			processoAdministrativoBO.save(model, participesProcessoOutorga);
		}
	}

	@Override
	public Outorga addParticipe(Outorga model, Pessoa pessoa, Papel papel) {
		ProcessoAdministrativoParticipe processoAdministrativoParticipe = new ProcessoAdministrativoParticipe(model, pessoa, papel);

		if (!model.getProcessoAdministrativoParticipes().contains(processoAdministrativoParticipe)) {
			model.getProcessoAdministrativoParticipes().add(processoAdministrativoParticipe);
		}

		return model;
	}

	@Override
	public ProcessoAdministrativoDocumento checkClonedFile(ProcessoAdministrativoDocumento processoDocumento, Outorga model) {
		if (processoDocumento.isPersistent() && contemProcessoOutorgaPreRequisito(model)){
			if (processoDocumento.getAnexoClonado() != null && processoDocumento.getAnexoClonado()){
				processoDocumento.setAnexoOriginalAlterado(true);
				processoAdministrativoDocumentoBO.save(processoDocumento);
			}
		}
		return processoDocumento;
	}

	@Override
	public List<ProcessoAdministrativoDocumento> filterDocumentsCloned(List<ProcessoAdministrativoDocumento> listProcessoOutorgaDocumentos,
																	   boolean ordered, List<Documento> typeDocumentsOutorgaRequired) {
		List<ProcessoAdministrativoDocumento> documents = new ArrayList<>();
		for (ProcessoAdministrativoDocumento doc: listProcessoOutorgaDocumentos) {
			if (typeDocumentsOutorgaRequired.contains(doc.getDocumento())){
				documents.add(doc);
			}
		}
		if (!ordered){
			Collections.sort(documents, new DocumentsComparable());
		}
		return documents;
	}

	@Override
	public List<ProcessoAdministrativoDocumento> filterDocuments(List<ProcessoAdministrativoDocumento> listProcessoOutorgaDocumentos,
																 boolean ordered, List<Documento> typeDocumentsOutorgaRequired) {
		List<ProcessoAdministrativoDocumento> documents = new ArrayList<>();
		for (ProcessoAdministrativoDocumento doc: listProcessoOutorgaDocumentos) {
			if (!typeDocumentsOutorgaRequired.contains(doc.getDocumento())){
				documents.add(doc);
			}
		}
		if (!ordered){
			Collections.sort(documents, new DocumentsComparable());
		}
		return documents;
	}

	@Override
	public boolean todosOsProcessosOutorgaVinculadosAEssaDurhEstaoComSituacaoDeferida(DeclaracaoUso declaracaoUso) {
		List<ProcessoOutorgaDeclaracaoUso> processoOutorgaDeclaracaoUsos = findAllProcessoOutorgaDeclaracaoUsoByDeclaracaoUso(declaracaoUso);
		int deferido = 0;
		for (ProcessoOutorgaDeclaracaoUso processoOutorgaDeclaracaoUso : processoOutorgaDeclaracaoUsos) {
			if(processoOutorgaDeclaracaoUso.getProcessoOutorga() != null && processoOutorgaDeclaracaoUso.getProcessoOutorga().getSituacaoOutorga() != null) {
				switch (processoOutorgaDeclaracaoUso.getProcessoOutorga().getSituacaoOutorga()) {
					case DEFERIDO:
					case RETIFICADO:
						deferido++;
				}
			}
		}
		if (deferido > 0 && processoOutorgaDeclaracaoUsos.size() == deferido) return true;
		return false;
	}

	@Override
	public boolean durhEmSolicitacaoEstaVinculadoAUmProcessoIncompletoEmRetificacaoOuPendente(DeclaracaoUso declaracaoUso) {
		List<ProcessoOutorgaDeclaracaoUso> processosOutorgaDeclaracaoUso = findAllProcessoOutorgaDeclaracaoUsoByDeclaracaoUso(declaracaoUso);
		for (ProcessoOutorgaDeclaracaoUso processoOutorgaDeclaracaoUso : processosOutorgaDeclaracaoUso ) {

			if (processoOutorgaDeclaracaoUso.getProcessoOutorga().getProcessoOutorgaPreventiva() != null &&
					Arrays.asList(SituacaoOutorga.INCOMPLETO, SituacaoOutorga.EM_RETIFICACAO, SituacaoOutorga.PENDENTE).
							contains(processoOutorgaDeclaracaoUso.getProcessoOutorga().getSituacaoOutorga())) {
				return true;
			}
		}
		return false;
	}


	private List<ProcessoOutorgaDeclaracaoUso> findAllProcessoOutorgaDeclaracaoUsoByDeclaracaoUso(DeclaracaoUso declaracaoUso) {
		return dao.<ProcessoOutorgaDeclaracaoUso> runNamedQuery("ProcessoOutorgaDeclaracaoUso.findAllByDeclaracaoUso")
				.setParam("declaracaoUso", declaracaoUso).getResultList();
	}

    public CentroInformacao getCentroInformacaoCAT() {
        if (centroInformacaoCAT == null) {
            centroInformacaoCAT = centroInformacaoBO.findBySigla("CAT");
        }
        return centroInformacaoCAT;
    }

    public void setCentroInformacaoCAT(CentroInformacao centroInformacaoCAT) {
        this.centroInformacaoCAT = centroInformacaoCAT;
    }

    private boolean validarAlterarSituacaoDURHsParaOutorgado(Outorga model) {
        if ((model.getTramitacaoAtual().getCentroInformacao().equals(this.getCentroInformacaoCAT()))
                && (TipoEtapa.ARQUIVO_DEFERIDO.equals(model.getTramitacaoAtual().getEtapa().getTipo()))
                && (estaComPortariaEmitida(model))) {
            return true;
        } else {
            return false;
        }
    }


    @Override
	public void alterarSituacaoDURHsParaOutorgado(Outorga model) {
	    if (validarAlterarSituacaoDURHsParaOutorgado(model)) {

			//Durh's do pré-requisito
			for (ProcessoOutorgaDeclaracaoUso processoOutorgaDeclaracaoUso : getProcessoOutorgaDeclaracaoUso(model.getProcessoOutorgaPreventiva())) {

				DeclaracaoUso declaracaoUso = processoOutorgaDeclaracaoUso.getDeclaracaoUso();

				//Vencer Declaracao de Uso da Preventiva
				declaracaoUsoBO.vencerDeclaracaoUso(declaracaoUso);
			}
	    	//Durh's do processo
            for (ProcessoOutorgaDeclaracaoUso processoOutorgaDeclaracaoUso : model.getOutorgaDeclaracoesUso()) {

            	DeclaracaoUso declaracaoUso = processoOutorgaDeclaracaoUso.getDeclaracaoUso();

				//Outorgar Declaracao de Uso do Processo
				if (!SituacaoDeclaracaoUso.OUTORGADO.equals(declaracaoUso.getSituacao()) ) {
					declaracaoUsoBO.deferirDeclaracaoUsoOutorgada(declaracaoUso);
				}
            }
        }
    }

	@Override
	public List<Outorga> findAllProcessosOutorgasByPreRequisito (Outorga preRequisito) {
		return new ProcessoOutorgaRepository(dao.getEntityManager()).findAllProcessosOutorgasByPreRequisito(preRequisito);
	}

	@Override
	public List<Outorga> findAllProcessosOutorgasByProcessoTransferido(Outorga processoTransferido) {
		return new ProcessoOutorgaRepository(dao.getEntityManager()).findAllProcessosOutorgasByProcessoTransferido(processoTransferido);
	}

	@Override
	public List<Outorga> findAllProcessosOutorgaComDurhsAnexadas(Outorga model, List<DeclaracaoUso> declaracaoUsos) {
		return processoOutorgaRepository.findAllProcessosOutorgaComDurhsAnexadas(model, declaracaoUsos);
	}

	@Override
	public List<DeclaracaoUso> findAllDURHsASeremAdicionadasAUmProcessoOutorga(Pessoa requerente, SituacaoDeclaracaoUso situacao) throws SGIException {
		if (requerente != null) {
			try {
				StringBuilder sql = new StringBuilder();
				sql.append("SELECT durh FROM DeclaracaoUso durh WHERE durh.requerente  = :requerente ");
				sql.append(" AND durh.situacao = :situacaoDURH ");
				sql.append(" AND ( ");
				//Condição que filtra DURHs não vinculadas a processo de outorga, ou não vinculados a processos com as situações parametrizada
				sql.append("		( ");
				sql.append("			NOT EXISTS (SELECT podu FROM ProcessoOutorgaDeclaracaoUso podu ");
				sql.append("				JOIN podu.processoOutorga po WHERE podu.declaracaoUso = durh ");
				sql.append("				AND po.situacaoOutorga IN :situacoesProcessosQueNaoPodeSolicitarDURHNovamente)");
				sql.append("		) ");
				sql.append(" 	 ) ");

				BaseQuery<DeclaracaoUso> query = dao.<DeclaracaoUso> runQuery(sql.toString());
				query.setParam("requerente", requerente)
						.setParam("situacaoDURH", situacao)
						.setParam("situacoesProcessosQueNaoPodeSolicitarDURHNovamente", Arrays.asList(
								SituacaoOutorga.INCOMPLETO,
								SituacaoOutorga.CRIADO,
								SituacaoOutorga.DEFERIDO,
								SituacaoOutorga.PENDENTE,
								SituacaoOutorga.RECUSADO,
								SituacaoOutorga.EM_RETIFICACAO,
								SituacaoOutorga.INDEFERIDO,
								SituacaoOutorga.VENCIDA));

				return query.getResultList();
			} catch (SGIException e) {
				e.printStackTrace();
				throw new SGIException("Falha na consulta de declarações de uso não solicitadas ou vinculadas apenas a processos incompletos/retificados/excluídos.",Level.INFO);
			}

		} else {
			return null;
		}
	}

	@Override
	public boolean isProcessoTransferenciaOutorga(Outorga model) {
		return (model != null && model.getProcessoOutorgaTransferido() != null);
	}

	@Override
	public Outorga findLastOutorgaTransferidaByReferencia(Outorga model) throws SGIException {
		try {
			Query query = dao.getEntityManager()
					.createNamedQuery("Outorga.findLastOutorgaTransferidaByReferencia");
			query.setParameter("referencia", model);
			query.setFirstResult(0);
			query.setMaxResults(1);

			return (Outorga) query.getSingleResult();
		} catch (NoResultException e) {
			return null;

		}
	}

	@Override
	public List<Outorga> findAllProcessoOutorgaDeferidoByTipoProcesso() {
		try{
			return dao.<Outorga> runNamedQuery("Outorga.findAllProcessoOutorgaDeferidoByTipoProcesso")
					.getResultList();
		}catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}

	@Override
	public Long calculaDiferencaEntreDatas(Date dataFinalizacao) throws ParseException {
		SimpleDateFormat formato = new SimpleDateFormat("dd/MM/yyyy");

		Date dataInicial = new Date();

		String inicio = formato.format(dataInicial);
		String finalizacao = formato.format(dataFinalizacao);

		dataInicial = formato.parse(inicio);
		dataFinalizacao = formato.parse(finalizacao);

		return ((dataFinalizacao.getTime() - dataInicial.getTime()) + 3600000) / 86400000L;
	}


	@Override
	public Long calculaDiferencaEntreDataInicioAteDataAtual(Date dataCriacao) throws ParseException {
		SimpleDateFormat formato = new SimpleDateFormat("dd/MM/yyyy");

		String inicio = formato.format(dataCriacao);
		String atual = formato.format(new Date());

		Date dataAtual = formato.parse(atual);
		dataCriacao = formato.parse(inicio);

		return ((dataAtual.getTime() - dataCriacao.getTime()) + 3600000) / 86400000L;
	}

	@Override
	public Outorga findProcessoPreRequisitoRenovacao(Outorga outorga) {
		try{
			Query query = dao.getEntityManager()
					.createNamedQuery("Outorga.findAllProcessoRenovacaoByPreRequisito");
			query.setParameter("processoOutorgaRenovacao", outorga);
			query.setFirstResult(0);
			query.setMaxResults(1);

			return (Outorga) query.getSingleResult();
		} catch (NoResultException e) {
			return null;
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}

	@Override
	public List<Outorga> findAllProcessoRenovacao(Outorga outorga) {
		try{
			return dao.<Outorga> runNamedQuery("Outorga.findAllProcessoRenovacaoByPreRequisito")
					.setParam("processoOutorgaRenovacao",outorga)
					.getResultList();
		} catch (NoResultException e) {
			return null;
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}
}

