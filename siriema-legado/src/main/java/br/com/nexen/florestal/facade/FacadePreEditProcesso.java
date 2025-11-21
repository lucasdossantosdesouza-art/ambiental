package br.com.nexen.florestal.facade;

import java.util.ArrayList;
import java.util.Hashtable;
import java.util.List;
import java.util.Map;

import br.com.nexen.florestal.model.*;
import br.com.nexen.florestal.model.Boleto.SituacaoBoleto;
import br.com.nexen.florestal.model.Licenca.Situacao;
import br.com.nexen.florestal.model.TipoProcesso.EmissaoLicenca;
import br.com.nexen.florestal.util.SessionCollectionUtil;
import br.com.nexen.xfweb.exception.FacadeErrorException;
import br.com.nexen.xfweb.exception.FacadeException;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.exception.FacadeWarnException;
import br.com.nexen.xfweb.facade.EmptyFacade;
import br.com.nexen.xfweb.facade.XFacadeContext;
import br.com.nexen.xfweb.util.FacadeUtil;

public class FacadePreEditProcesso extends EmptyFacade {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Override
	public void beforeExecute(XFacadeContext facadeContext) throws FacadeException, FacadeErrorException, FacadeWarnException, FacadeInfoException {
		/*
		 * Carrega a pessoa processo
		 */
		PessoaProcesso pessoaProcesso = carregaPessoaProcesso(facadeContext);
		List<Caminho> listCaminhos = Caminho.getCaminhosByProcesso(pessoaProcesso.getProcesso().getPkProcesso());
		
		boolean naoPodeAlterarBoletoEmitido= false;
		List<Boleto> boletos = Boleto.findByProcesso(pessoaProcesso.getProcesso().getNumero());
		
		if(boletos!=null && boletos.size()>0){
			Boleto boleto = boletos.get(0);
			if(boleto!=null && (SituacaoBoleto.EMITIDO.equals(boleto.getSituacaoBoleto()) || SituacaoBoleto.PAGO.equals(boleto.getSituacaoBoleto()))){
				naoPodeAlterarBoletoEmitido = true; 
			}
		}
		
		/**
		 * processo comum que já andou não pode ser alterado, mas o processo
		 * automatico pode
		 **/
		// caso esteja em uma etapa que não seja do tipo pre processo, ou seja,
		// já foi formado
		boolean naoPodeAlterar = pessoaProcesso.getProcesso().getCaminho().getEtapa().getTipo() != Etapa.PRE_PROCESSO;
		// caso esteja no pre-processo do imasul, porem foi encaminhado para
		// validacao antes da formacao formal
		naoPodeAlterar = naoPodeAlterar || (listCaminhos.size() > 1);
		// todas as anteriores só são consideráveis para processos de emissoa
		// manual, as licenças automaticas podem ser alteradas a qualquer
		// momento.
		if (pessoaProcesso.getProcesso().getTipoProcesso().getEmissaoLicenca() != null) {
			naoPodeAlterar = naoPodeAlterar && EmissaoLicenca.Manual.equals(pessoaProcesso.getProcesso().getTipoProcesso().getEmissaoLicenca());
		}
		
		boolean isProcessoAutomatico = EmissaoLicenca.Automatico.equals(pessoaProcesso.getProcesso().getTipoProcesso().getEmissaoLicenca());

		//O processo pode ser alterado sempre que houver uma pendencia em aberto
		boolean temPendencia =  PendenciaProcesso.temPendencia(pessoaProcesso.getProcesso().getPkProcesso(), 0);
		if(temPendencia){
			naoPodeAlterar = false;
		}
		if (naoPodeAlterar) {
			FacadeUtil.sendMessage(facadeContext, "O processo já foi encaminhado ao ÓRGÃO AMBIENTAL e não pode ser mais modificado.");
			return;
		}
		
		List<Licenca> listLicencas = Licenca.findAllByProcessoByPK(pessoaProcesso.getProcesso());
		Licenca ultimaLicenca = null;
		
		if(listLicencas != null && !listLicencas.isEmpty()) {
			ultimaLicenca = listLicencas.get(0);
		}
		
		if(naoPodeAlterarBoletoEmitido && isProcessoAutomatico){
			
			if(ultimaLicenca != null) {
				if((Situacao.Rascunho.equals(ultimaLicenca.getSituacao()) && listLicencas.size() == 1)) {
					FacadeUtil.sendMessage(facadeContext,"Esse processo já teve suas custas calculadas e não pode ser editado."
							+ " Para modifica-lo solicitar diretamente a CAT/ÓRGÃO AMBIENTAL o cancelamento da sua Licença.");
					return;
				} else {
					if(!Situacao.Cancelada.equals(ultimaLicenca.getSituacao()) && !Situacao.Rascunho.equals(ultimaLicenca.getSituacao())) {
						FacadeUtil.sendMessage(facadeContext,"Esse processo já teve suas custas calculadas e não pode ser editado."
								+ " Para modifica-lo solicitar diretamente a CAT/ÓRGÃO AMBIENTAL o cancelamento da sua Licença.");
						return;
					}
				}
			} else {
				FacadeUtil.sendMessage(facadeContext,"Esse processo já teve suas custas calculadas e não pode ser editado."
						+ " Para modifica-lo solicitar diretamente a CAT/ÓRGÃO AMBIENTAL o cancelamento do seu Boleto.");
				return;
			}
		} else  if(naoPodeAlterarBoletoEmitido && !isProcessoAutomatico && !temPendencia){
			FacadeUtil.sendMessage(facadeContext,"Esse processo já teve suas custas calculadas e não pode ser editado."
					+ " Para modifica-lo solicitar diretamente a CAT/ÓRGÃO AMBIENTAL o cancelamento do seu Boleto.");
			return;
		}
		
		Pessoa pessoa = (Pessoa) facadeContext.getRequest().getSession().getAttribute("FLORESTAL.PESSOA");
		if (!pessoa.getTipo().equals(Pessoa.TECNICO)) {

			// o processo, não importando se manual ou automático, só pode
			// ser alterado externamente se não possui licenca, ou caso possua pendencia
			List<Licenca> licencas = Licenca.findAllByProcesso(pessoaProcesso.getProcesso());
			if (licencas != null && !licencas.isEmpty()) {
				boolean licencaAtiva = false;
				for (Licenca licenca : licencas) {
					licencaAtiva = licencaAtiva || Licenca.Situacao.Emitida.equals(licenca.getSituacao());
				}
				if (licencaAtiva) {
					FacadeUtil.sendMessage(facadeContext, "O processo já possui uma licença ou informativo impresso e não pode ser alterado."
							+ " Para modifica-lo protocolarizar requerimento de cancelamento da sua Licença diretamente na CAT/ÓRGÃO AMBIENTAL.");
					return;
				} else if (!isProcessoAutomatico 
							&& (Situacao.Cancelada.equals(ultimaLicenca.getSituacao()) || Situacao.Rascunho.equals(ultimaLicenca.getSituacao()))
							&& !temPendencia) {
					FacadeUtil.sendMessage(facadeContext, "Para editar esse processo é necessario solicitar a abertura de pendência ao técnico responsável.");
					return;
				} else if(isProcessoAutomatico){
					FacadeUtil.sendMessage(facadeContext, "O processo já possui uma licença ou informativo impresso e não pode ser alterado."
							+ " Para modifica-lo protocolarizar requerimento de cancelamento da sua Licença diretamente na CAT/ÓRGÃO AMBIENTAL.");
					return;
				}
			}
			facadeContext.setAttribute("pessoaProcesso", pessoaProcesso);
		}

	}

	@Override
	public void execute(XFacadeContext facadeContext) throws FacadeException, FacadeErrorException, FacadeWarnException, FacadeInfoException {

		PessoaProcesso pessoaProcesso = (PessoaProcesso) facadeContext.getAttribute("pessoaProcesso");

		if (pessoaProcesso != null) {
			/*
			 * Carrega o requerente do processo
			 */
			PessoaProcesso requerenteProcesso = getRequerente(facadeContext, pessoaProcesso);

			if (requerenteProcesso == null) {
				return;
			}

			/*
			 * Carrega o empreendimento
			 */
			carregaEmpreendimento(facadeContext, requerenteProcesso, pessoaProcesso);

			/*
			 * Carrega a lista de participes
			 */
			carregaParticipes(facadeContext, pessoaProcesso);

			/*
			 * Carrega os tipos de processo
			 */
			carregaTiposProcesso(facadeContext, pessoaProcesso);

            carregaDocumentos(facadeContext, pessoaProcesso);

			facadeContext.getRequest().getHttpRequest().setAttribute("ModId", facadeContext.getRequest().getXModId());

		}
	}

	/**
	 * Carrega o requerente do processo para exibicao no formulario de edicao
	 * 
	 * @param facadeContext
	 * @param pessoaProcesso
	 * @return
	 */
	private PessoaProcesso getRequerente(XFacadeContext facadeContext, PessoaProcesso pessoaProcesso) {
		/*
		 * Coloca o papel requerente na requisicao, vai ser necessario na pagina
		 */
		Papel requerente = Papel.findByCodigo(Papel.REQUERENTE);
		facadeContext.getRequest().getHttpRequest().setAttribute("papelRequerente", requerente);

		PessoaProcesso requerenteProcesso = null;

		List<PessoaProcesso> pessoasProcesso = PessoaProcesso.findByProcessoPapel(pessoaProcesso.getProcesso(), requerente);
		if (pessoasProcesso.size() > 1 || pessoasProcesso.isEmpty()) {
            FacadeUtil.sendMessage(facadeContext, "Ocorreu um erro na edição do processo, favor procurar um administrador do sistema.");
			return null;
		} else {
			requerenteProcesso = pessoasProcesso.iterator().next();
			facadeContext.getRequest().getHttpRequest().setAttribute("pessoaProcesso", requerenteProcesso);
			facadeContext.getRequest().getSession().setAttribute("reqProcesso", requerenteProcesso);
			facadeContext.getRequest().getHttpRequest().setAttribute("pessoa", requerenteProcesso.getPessoa());

			return requerenteProcesso;
		}
	}

	/**
	 * Carrega os participes e os coloca como atributos da requisicao
	 * 
	 * @param facadeContext
	 * @param pessoaProcesso
	 */
	private void carregaParticipes(XFacadeContext facadeContext, PessoaProcesso pessoaProcesso) {
		SessionCollectionUtil session = new SessionCollectionUtil(facadeContext);
		List<PessoaProcesso> participes = new ArrayList<>();
		participes = PessoaProcesso.findPessoaProcessoByPkProcesso(pessoaProcesso.getProcesso().getPkProcesso());
		session.clean("participes");
		facadeContext.getRequest().getHttpRequest().setAttribute("participes", participes);
		facadeContext.getRequest().getHttpRequest().setAttribute("pessoas", participes);
		session.put("participes", participes);
	}

	/**
	 * Carrega a pessoaProcesso selecionada pelo usuario e coloca na requisicao
	 * 
	 * @param facadeContext
	 * @return
	 */
	private PessoaProcesso carregaPessoaProcesso(XFacadeContext facadeContext) {
		SessionCollectionUtil session = new SessionCollectionUtil(facadeContext);

		Integer oid = facadeContext.getRequest().getXOId();
		if (oid != null) {
			PessoaProcesso pessoaProcesso = PessoaProcesso.findByPrimaryKey(oid);
			session.put("processo", pessoaProcesso.getProcesso());

			List<PessoaProcesso> pessoaProcessos = PessoaProcesso.findPessoaProcessoByProcesso(pessoaProcesso.getProcesso());
			List<Integer> pessoasProcessosPKExistentesJaFormadas = new ArrayList<Integer>();
			for (PessoaProcesso pessoaProcessoFormada : pessoaProcessos ){
				pessoasProcessosPKExistentesJaFormadas.add(pessoaProcessoFormada.getPessoa().getPkPessoa());
			}
			session.put("pessoasProcessosPKExistentesJaFormadas", pessoasProcessosPKExistentesJaFormadas);

			return pessoaProcesso;
		} else {
			Processo processo = (Processo) session.get("processo");
			Pessoa pessoa = (Pessoa) facadeContext.getRequest().getSession(true).getAttribute("FLORESTAL.PESSOA");
			if (session.get("pessoa") == null) {
				facadeContext.getRequest().getHttpRequest().setAttribute("pessoa", pessoa);
			} else {
				facadeContext.getRequest().getHttpRequest().setAttribute("pessoa", session.get("pessoa"));
			}
			PessoaProcesso pessoaProcesso = PessoaProcesso.findByPessoaProcesso(pessoa, processo);

			List<PessoaProcesso> pessoaProcessos = PessoaProcesso.findPessoaProcessoByProcesso(pessoaProcesso.getProcesso());
			List<Integer> pessoasProcessosPKExistentesJaFormadas = new ArrayList<Integer>();
			for (PessoaProcesso pessoaProcessoFormada : pessoaProcessos ){
				pessoasProcessosPKExistentesJaFormadas.add(pessoaProcessoFormada.getPessoa().getPkPessoa());
			}
			session.put("pessoasProcessosPKExistentesJaFormadas", pessoasProcessosPKExistentesJaFormadas);

			return pessoaProcesso;
		}
	}

	/**
	 * Carrega a lista de Empreendimentos com base no tipo de empreendimento
	 * 
	 * @param facadeContext
	 * @param requerenteProcesso
	 * @param pessoaProcesso
	 */
	private void carregaEmpreendimento(XFacadeContext facadeContext, PessoaProcesso requerenteProcesso, PessoaProcesso pessoaProcesso) {
		List<Empreendimento> empreendimentos = Empreendimento.findByPessoaTipoEmpreendimento(requerenteProcesso.getPessoa().getPkPessoa(), pessoaProcesso.getProcesso().getEmpreendimento()
				.getTipoEmpreendimento().getPkTipoEmpreendimento());
		facadeContext.getRequest().getHttpRequest().setAttribute("empreendimento", pessoaProcesso.getProcesso().getEmpreendimento());
		facadeContext.getRequest().getHttpRequest().setAttribute("empreendimentos", empreendimentos);

		facadeContext.getRequest().getHttpRequest().setAttribute("tipoEmpreendimento", pessoaProcesso.getProcesso().getEmpreendimento().getTipoEmpreendimento());

	}

	private void carregaTiposProcesso(XFacadeContext facadeContext, PessoaProcesso pessoaProcesso) {
		/*
		 * Carrega a lista de tipos de processo com base no tipo de
		 * empreendimento
		 */
		List<TipoProcesso> tiposProcesso = TipoProcesso.findByTipoEmpreendimento(pessoaProcesso.getProcesso().getEmpreendimento().getTipoEmpreendimento());

		facadeContext.getRequest().getHttpRequest().setAttribute("tiposProcesso", tiposProcesso);
		facadeContext.getRequest().getHttpRequest().setAttribute("tipoProcesso", pessoaProcesso.getProcesso().getTipoProcesso());

	}

	private void carregaDocumentos(XFacadeContext facadeContext, PessoaProcesso pessoaProcesso) {
		List<ProcessoDocumento> processoDocumentos = ProcessoDocumento.findAllByProcesso(pessoaProcesso.getProcesso());
		Map<String, ProcessoDocumento> map = new Hashtable<String, ProcessoDocumento>();
		for (ProcessoDocumento processoDocumento : processoDocumentos) {

			processoDocumento.setDocObrigatorio(validaObrigatoriedade(processoDocumento));

			map.put(processoDocumento.getKeyDocumentoParticipante(), processoDocumento);
		}
		SessionCollectionUtil session = new SessionCollectionUtil(facadeContext);
		session.put("documentos", map);
	}

	private boolean validaObrigatoriedade(ProcessoDocumento processoDocumento){
		if(processoDocumento.getProcesso()!=null && processoDocumento.getProcesso()!=null && processoDocumento.getProcesso().getTipoProcesso()!=null){

			Integer fkTipoProcesso = processoDocumento.getProcesso().getTipoProcesso().getPkTipoProcesso();

			if(processoDocumento.getProcesso().getEmpreendimento()!=null){
				Integer fkTipoEmpreendimento = processoDocumento.getProcesso().getEmpreendimento().getTipoEmpreendimento().getPkTipoEmpreendimento();
				TipoProcessoTipoEmpreendimentoDocumento tipoProcessoTipoEmpreendimentoDocumento = TipoProcessoTipoEmpreendimentoDocumento.
						findByTipoProcessoTipoEmpreendimentobyDocumento(fkTipoProcesso, fkTipoEmpreendimento, processoDocumento.getDocumento().getPkDocumento());
				if(tipoProcessoTipoEmpreendimentoDocumento!=null){
					return tipoProcessoTipoEmpreendimentoDocumento.isDocObrigatorio();
				}
			}

			if(processoDocumento.getDocumento()!=null && processoDocumento.getDocumento().getPkDocumento()!=null){
				TipoProcessoDocumento tipoProcessoDocumento = TipoProcessoDocumento.findTipoProcessoDocumentoByTipoProcessoAndDocumento(fkTipoProcesso, processoDocumento.getDocumento().getPkDocumento());
				return tipoProcessoDocumento != null ? tipoProcessoDocumento.isDocObrigatorio() : false;
			}

		}
		return false;

	}
}
