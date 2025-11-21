package br.gov.ms.imasul.siriema.bo;

import br.com.common.util.CollectionUtil;
import br.gov.ms.imasul.siriema.annotation.PessoaLoggedIn;
import br.gov.ms.imasul.siriema.domain.SituacaoLicenca;
import br.gov.ms.imasul.siriema.domain.SituacaoProcessoDocumento;
import br.gov.ms.imasul.siriema.domain.TipoEtapa;
import br.gov.ms.imasul.siriema.entity.*;
import br.gov.ms.imasul.siriema.util.ObjectUtil;
import br.gov.ms.sgi.crud.bo.BaseNonEjbBO;
import br.gov.ms.sgi.crud.exception.SGIErrorException;
import br.gov.ms.sgi.crud.exception.SGIException;
import org.apache.commons.collections.CollectionUtils;

import javax.ejb.EJB;
import javax.ejb.Stateless;
import javax.enterprise.inject.Default;
import javax.inject.Inject;
import javax.persistence.Persistence;
import java.util.Date;
import java.util.EnumSet;
import java.util.List;
import java.util.Map;

/**
 *
 */
@Default
@Stateless(name = "ProcessoBO")
public class ProcessoBO extends BaseNonEjbBO<Processo>{

	@Inject
	private ProcessoDocumentoBO processoDocumentoBO;

	@Inject
	private CaminhoBO caminhoBO;

	@EJB
	IDocumentoPropriedadeImovelBO documentoPropriedadeImovelBO;

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	public ProcessoBO() {
	}

	@Inject @PessoaLoggedIn IPessoa pessoaLoggedIn;
	@Inject PendenciaProcessoBO pendenciaProcessoBO;

	@EJB IImovelBO imovelBO;
	
	public List<Processo> findAllByNumero(String numero) {
		try {
			List<Processo> listaProcessos = dao.<Processo> runNamedQuery("Processo.findByNumero").setParam("numero", numero)
					.getResultList();
			return listaProcessos;
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}
	
	public Processo findByNumero(String numero) {
		try {
			Processo processo = dao.<Processo> runNamedQuery("Processo.findByNumero").setParam("numero", numero)
					.getSingleResult();
			return processo;
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}

	
	public List<Processo> findAllByEmpreendimento(Empreendimento empreendimento) {
		try {
			List<Processo> listaProcessos = dao.<Processo> runNamedQuery("Processo.findAllByEmpreendimento").setParam("empreendimento", empreendimento)
					.getResultList(); 
			return listaProcessos; 
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}
	
	
	public Processo findAllByNumeroLicenca(String numeroLicenca) {
		try {
			Processo processo = dao.<Processo> runNamedQuery("Processo.findAllByNumeroLicenca").setParam("numeroLicenca", numeroLicenca)
					.getSingleResult();
			return processo;
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}

	public List<Licenca> getLicencas(Processo model, EnumSet<SituacaoLicenca> situacoes) {
		try {
			List<Licenca> listaLicencas = dao.<Licenca> runNamedQuery("Licenca.findAllByProcessoAndSituacao")
											.setParam("processo", model)
											.setParam("situacoes", situacoes)
												.getResultList();
			return listaLicencas;
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}
	
	
	public Licenca getUltimaLicenca(Processo model, EnumSet<SituacaoLicenca> situacoes) {
		try {
			return dao.<Licenca> runNamedQuery("Licenca.findUltimaLicencaByProcesso")
											.setParam("processo", model)
											.setParam("situacoes", situacoes)
												.getSingleResult();
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}
	
	
	public List<Caminho> getCaminhos(Processo model, EnumSet<TipoEtapa> etapas) {
		try {
			if (etapas == null || etapas.isEmpty()) {
				etapas = EnumSet.allOf(TipoEtapa.class);
			}
			List<Caminho> listaCaminhos = dao.<Caminho> runNamedQuery("Caminho.findByProcessoAndTipoEtapa")
											.setParam("processo", model)
											.setParam("etapas", etapas)
												.getResultList();
			return listaCaminhos; 
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}

	
	public boolean validaCargaProcesso(Processo model, PessoaFisica tecnico) throws SGIException {
		if (tecnico.equals(model.getCaminho().getTecnico())) {
			return true;
		}
		
		return false;
	}
	
	
	public boolean validaRascunhoUnico(Processo model) throws SGIException {
		List<Licenca> rascunhos = getLicencas(model, EnumSet.of(SituacaoLicenca.RASCUNHO));
		if (rascunhos.isEmpty()) {
			return true;
		}
		
		return false;
	}
	
	
	public boolean validaEmitidaUnica(Processo model) throws SGIException {
		List<Licenca> emitidas = getLicencas(model, EnumSet.of(SituacaoLicenca.EMITIDA));
		if (emitidas.isEmpty()) {
			return true;
		}
		
		return false;
	}
	
	
	public boolean validaDadosPosseImovel(Processo model) throws SGIException {
		if(ObjectUtil.allNotNull(model,model.getEmpreendimento(),model.getEmpreendimento().getCar())){

			return CollectionUtils.isNotEmpty(documentoPropriedadeImovelBO
					.findAllByCAR(model.getEmpreendimento().getCar()));

		}else{
			boolean valido = false;
			List<Imovel> listaImoveis = imovelBO.findAllByEmpreendimento(model.getEmpreendimento());
			for (Imovel imovel : listaImoveis) {
				if (imovel.getOutrosDadosPosse() == null && imovel.getCartorioImoveis().isEmpty()) {
					valido = false;
					break;
				}
				valido = true;
			}

			return valido;

		}


	}
	
	
	public boolean validaConclusao(Processo model) throws SGIException {
		List<Caminho> listaCaminhos = getCaminhos(model, EnumSet.of(TipoEtapa.CONCLUIDO, TipoEtapa.UNICA));
		if (!listaCaminhos.isEmpty()) {
			return true;
		}
		
		return false;
	}
	
	
	public void evictPersistenceCache(Integer id) {
		Object primaryKey = id;
		dao.getEntityManager().getEntityManagerFactory().getCache().evict(Processo.class, primaryKey);
		Persistence.createEntityManagerFactory("xfweb").getCache().evict(br.com.nexen.florestal.model.Processo.class);
	}

	public Processo findByIdComEvictCache(Integer id) {
		try{
			evictPersistenceCache(id);
			return findById(Processo.class, id);
		}catch (Exception e){
			return null;
		}
	}

	public List<PessoaProcesso> getProcessoAdministrativoParticipes(Processo model) throws SGIException {
		try {
			return dao.<PessoaProcesso> runNamedQuery("PessoaProcesso.findAllByProcessoAdministrativo")
					.setParam("processo", model).getResultList();
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}

	public void validaFormar(Processo model)  throws SGIException {
		if(!TipoEtapa.PRE_PROCESSO.equals(model.getCaminho().getEtapa().getTipo())) {
			throw new SGIException("Somente pré processos podem ser formados.");
		}
	}

	public void formar(Processo model, CentroInformacao setor, PessoaFisica tecnicoLogado, Etapa etapa, List<ProcessoDocumento> processoDocumentos,
					  Map<PessoaProcesso, List<ProcessoDocumento>> mapDocumentosParticipe, String remoteAddress) throws SGIException {

		try {
			atualizaProcessoDocumentoParaFormar(model, tecnicoLogado, processoDocumentos);

			for(PessoaProcesso key : mapDocumentosParticipe.keySet()) {
				atualizaProcessoDocumentoParaFormar(model, tecnicoLogado, mapDocumentosParticipe.get(key));
			}

			dao.flush();

			if(!CollectionUtil.ehNuloOuVazio(caminhoBO.findCaminhoAtualByProcessoEStatusEncaminhamentoList(model, EnumSet.of(Caminho.StatusEncaminhamento.PENDENTE)))){
				throw new SGIException( "Você não Pode Formar esse Processo, pois o mesmo foi Encaminhado e está Pendente de Aceitação! Para Formá-lo, Favor CANCELAR o Encaminhamento Anterior através da opção CANCELAR ENCAMINHAMENTO" );
			}

			/**
			 * Salva o novo caminho
			 */
			Caminho caminho = new Caminho();
			caminho.setHost( remoteAddress );
			caminho.setComentario( "Processo formado." );
			caminho.setPublico( 1 );
			caminho.setTecnico( tecnicoLogado );
			caminho.setProcesso( model );
			caminho.setEtapa( etapa );
			caminho.setDataEntrada( new Date() );
			caminho.setStatusEncaminhamento( Caminho.StatusEncaminhamento.ACEITO );
			caminho.setCaminhoAnterior( model.getCaminho() );
			caminhoBO.save(caminho);

 			/**
			 * Atualiza o caminho anterior
			 */
			Caminho caminhoAnterior = model.getCaminho();
			caminhoAnterior.setDataSaida( new Date() );
			caminhoBO.save(caminhoAnterior);

			/**
			 * Atualiza o model
			 */
			model.setCaminho( caminho );
			model.setNumero( model.getNumero().replace( "PRE", "" ) );
			model.setDataFormacao( new Date() );
			model = save(model);


			/**
			 * Imprime a Etiqueta da Capa do Processo
			 */

//			Report report = Report.findByName( "Etiqueta" );
//			String reportPath = ReportUtil.getReportURLWithoutContext( report );
//
//			reportPath = reportPath + "&pkProcesso=" + processo.getPkProcesso();
//			facadeContext.getRequest().setXDestiny( reportPath );


		} catch (Exception e) {
			throw new SGIErrorException(e.getMessage());
		}
	}

	private void atualizaProcessoDocumentoParaFormar(Processo model, PessoaFisica tecnicoLogado, List<ProcessoDocumento> processoDocumentos) {
		for(ProcessoDocumento pad : processoDocumentos){
			pad.setStatus(SituacaoProcessoDocumento.APROVADO);
			pad.setDataRecebimento(new Date());
			pad.setTecnico(tecnicoLogado);
			if (!model.getProcessoAdministrativoDocumentos().contains(pad)){
				model.getProcessoAdministrativoDocumentos().add(processoDocumentoBO.save(pad));
			}else{
				model.getProcessoAdministrativoDocumentos().set(model.getProcessoAdministrativoDocumentos().indexOf(pad),processoDocumentoBO.save(pad));
			}

		}
	}

	public void recusarFormar(Processo model,
							  String motivoRecusa, PessoaFisica tecnicoLogado,  List<ProcessoDocumento> processoDocumentos,
							  Map<PessoaProcesso, List<ProcessoDocumento>> mapDocumentosParticipe) throws Exception {
		try {


			criaPendenciaNaFormalizacao(model, motivoRecusa, tecnicoLogado);
			preparaListaDeDocumentosDoProcesso(model, processoDocumentos, mapDocumentosParticipe);
			model = save(model);

		} catch (Exception e) {
			e.printStackTrace();
			throw new SGIErrorException("Não foi possível recusar formação do processo. Favor contactar o administrador do sistema. "+e.getMessage());
		}
	}

	private void preparaListaDeDocumentosDoProcesso(Processo model, List<ProcessoDocumento> processoDocumentos, Map<PessoaProcesso, List<ProcessoDocumento>> mapDocumentosParticipe) {
		atualizaProcessoDocumentoParaRecusar(model, processoDocumentos);
		for (PessoaProcesso key : mapDocumentosParticipe.keySet()) {
			atualizaProcessoDocumentoParaRecusar(model, mapDocumentosParticipe.get(key));
		}
	}

	private void atualizaProcessoDocumentoParaRecusar(Processo model, List<ProcessoDocumento> processoDocumentos) {
		for(ProcessoDocumento pad : processoDocumentos){
			int index = model.getProcessoAdministrativoDocumentos().indexOf(pad);
			if (index >= 0 ){
				model.getProcessoAdministrativoDocumentos().set(index,processoDocumentoBO.save(pad));
			}else{
				model.getProcessoAdministrativoDocumentos().add(processoDocumentoBO.save(pad));
			}


		}
	}
	private void criaPendenciaNaFormalizacao(Processo model, String motivoRecusa, PessoaFisica tecnicoLogado) {
		PendenciaProcesso pendenciaProcesso = new PendenciaProcesso();
		pendenciaProcesso.setData(new Date());
		pendenciaProcesso.setTecnico(tecnicoLogado);
		pendenciaProcesso.setTitulo("Pendência na Formalização do Processo.");
		pendenciaProcesso.setStatus(pendenciaProcesso.ABERTA);
		pendenciaProcesso.setDescricao(motivoRecusa);
		pendenciaProcesso.setProcesso(model);
		pendenciaProcessoBO.save(pendenciaProcesso);
	}

	public Processo save(Processo model) {
		if (model.getId() == null) {
			model = dao.insert(model);
			dao.flush();
		} else {
			model = dao.update(model);
			dao.flush();
		}
		return model;
	}

	public List<Processo> findProcessoByEmpreeendimento(Empreendimento empreendimento){
		try {
			return dao.<Processo> runNamedQuery("Processo.findProcessoByEmpreendimento")
					.setParam("empreendimento", empreendimento).getResultList();
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}

	}

    public List<Processo> findProcessoLicenciamentoByCar(CAR car) {
		try{
			return dao.<Processo> runNamedQuery("Processo.findProcessoLicenciamentoByCar").
					setParam("car", car).getResultList();
		}catch (Exception e){
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}

    }

	public List<Processo> findProcessosVinculadosByCar(Integer carId) throws SGIException {
		try {
			return dao.<Processo> runNamedQuery("Processo.findProcessosVinculadosByCar")
					.setParam("car", carId)
					.getResultList();
		}catch (Exception e){
			throw  new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}

	}

	public List<Processo> findProcessosConcluidosByCar(Integer carId) throws SGIException {
		try {
			return dao.<Processo> runNamedQuery("Processo.findProcessosConcluidosByCar")
					.setParam("car", carId)
					.getResultList();
		}catch (Exception e){
			throw  new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}

	}

	public List<Processo> findProcessosEmAndamentoByCar(Integer carId) throws SGIException {
		try {
			return dao.<Processo> runNamedQuery("Processo.findProcessosEmAndamentoByCar")
					.setParam("car", carId)
					.getResultList();
		}catch (Exception e){
			throw  new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}

	}

    public Caminho findCaminhoEEtapaByProcesso(Processo processo) throws SGIException {
        try {
            return dao.<Caminho> runNamedQuery("Etapa.findCaminhoEEtapaByProcesso")
                    .setParam("processo", processo)
                    .getSingleResult();
        }catch (Exception e){
            throw  new SGIException(e.getMessage(), SGIException.Level.ERROR);
        }

    }

	public Caminho findCaminhoByProcesso(Processo processo) throws SGIException {
		try {
			return dao.<Caminho> runNamedQuery("Caminho.findCaminhoByProcesso")
					.setParam("processo", processo)
					.getSingleResult();
		}catch (Exception e){
			throw  new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}

	}

	public void updateProcessoComEvictCache(Processo model) {
		if (model == null) {
			throw new SGIErrorException("Erro ao atualizar processo com EvictCache");
		}
		save(model);
		findByIdComEvictCache(model.getPkProcesso());
	}
}
