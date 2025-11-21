package br.gov.ms.imasul.siriema.mb;

import java.util.ArrayList;
import java.util.List;

import javax.ejb.EJB;
import javax.enterprise.context.ConversationScoped;
import javax.inject.Inject;
import javax.inject.Named;

import br.gov.ms.imasul.siriema.bo.IPendenciaBO;
import br.gov.ms.imasul.siriema.client.imp.CeurhServiceClientImp;
import br.gov.ms.imasul.siriema.dto.request.blockchain.*;
import br.gov.ms.imasul.siriema.dto.response.blockchain.BlockchainResponseDTO;
import br.gov.ms.imasul.siriema.entity.Pendencia;
import br.gov.ms.sgi.crud.exception.SGIException;
import br.gov.ms.sgi.crud.view.mb.BaseMB;

@Named
@ConversationScoped
public class PendenciaMB extends BaseMB<Pendencia> {
	
	@Inject
	private DeclaracaoUsoMB declaracaoUsoMB;
	
	@EJB
	private IPendenciaBO pendenciaBO;

	private List<Pendencia> listPendencias;
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Override
	public String viewNew() {
		this.model = getModelInstance();
		model.setDeclaracaoUso(declaracaoUsoMB.getModel());
		return "/ceurh/pendencia/new?faces-redirect=true";
	}
	
	@Override
	public String viewEdit() {
		if (model == null || !model.isPersistent()) {
			this.facesUtil.addWarningMessage(null, "Favor selecionar um item para essa operação.");
			return null;
		}
		return "/ceurh/pendencia/edit?faces-redirect=true";
	}

	
	@Override
	public String viewDetail() {
		if (model == null || !model.isPersistent()) {
			this.facesUtil.addWarningMessage(null, "Favor selecionar um item para essa operação.");
			return null;
		}
		return "/ceurh/pendencia/detail?faces-redirect=true";
	}

	@Override
	public String cancel() {
		return "/ceurh/declaracaouso/interno/validar?faces-redirect=true";
	}

	@Override
	public String save() {
		try {
			model.setTecnicoAtualizacao(declaracaoUsoMB.getSessionTecnico());
			pendenciaBO.save(model);
			facesUtil.addInfoMessage(null, "Pendência inserida com sucesso.");

			//registra blockchain validação
			/*BlockchainResponseDTO response = registraBlockchain(model, true);

			if ((!response.getHttpPStatus().equals("200")) && (!response.getHttpPStatus().equals("201"))) {
				throw new SGIException("Erro ao registrar blockchain na pendência da declaração: "+response.getMessage(), SGIException.Level.ERROR);
			}*/
		} catch (SGIException e) {
			facesUtil.addMessage(e);
			return null;
		}
		return "/ceurh/declaracaouso/interno/validar?faces-redirect=true";
	}

	public void registraBlockchain(Pendencia model, boolean desconectar) {
		try {
			PendenciaRequestDTO pendenciaRequestDTO = new PendenciaRequestDTO();
			pendenciaRequestDTO.setDataCriacao(model.getDataCriacao());
			pendenciaRequestDTO.setDescricao(model.getDescricao());
			pendenciaRequestDTO.setId(model.getId());
			pendenciaRequestDTO.setSituacao(model.getSituacao());


			DeclaracaoUsoRequestDTO declaracaoUsoRequestDTO = new DeclaracaoUsoRequestDTO();
			declaracaoUsoRequestDTO.setCodigoSeguranca(model.getDeclaracaoUso().getCodigoSeguranca());
			declaracaoUsoRequestDTO.setDataCriacao(model.getDeclaracaoUso().getDataCriacao());
			declaracaoUsoRequestDTO.setDataEnvio(model.getDeclaracaoUso().getDataEnvio());
			declaracaoUsoRequestDTO.setDataRetificacao(model.getDeclaracaoUso().getDataRetificacao());
			declaracaoUsoRequestDTO.setDataValidacao(model.getDeclaracaoUso().getDataValidacao());

			FinalidadeUsoRequestDTO finalidadeUsoRequestDTO = new FinalidadeUsoRequestDTO();
			finalidadeUsoRequestDTO.setAnteriorADataDaResolucaoCERHMSQuarentaEQuatro(model.getDeclaracaoUso().getFinalidadeUso().getAnteriorADataDaResolucaoCERHMSQuarentaEQuatro());
			finalidadeUsoRequestDTO.setDbo(model.getDeclaracaoUso().getFinalidadeUso().getDbo());
			finalidadeUsoRequestDTO.setDescricaoTipoTratamento(model.getDeclaracaoUso().getFinalidadeUso().getDescricaoTipoTratamento());
			finalidadeUsoRequestDTO.setFosforoTotal(model.getDeclaracaoUso().getFinalidadeUso().getFosforoTotal());
			finalidadeUsoRequestDTO.setMediaDbo(model.getDeclaracaoUso().getFinalidadeUso().getMediaDbo());
			finalidadeUsoRequestDTO.setMediaFosforoTotal(model.getDeclaracaoUso().getFinalidadeUso().getMediaFosforoTotal());
			finalidadeUsoRequestDTO.setMediaNitrogenioAmoniacalTotal(model.getDeclaracaoUso().getFinalidadeUso().getMediaNitrogenioAmoniacalTotal());
			finalidadeUsoRequestDTO.setMediaTemperatura(model.getDeclaracaoUso().getFinalidadeUso().getMediaTemperatura());
			finalidadeUsoRequestDTO.setNitrogenioAmoniacalTotal(model.getDeclaracaoUso().getFinalidadeUso().getNitrogenioAmoniacalTotal());
			finalidadeUsoRequestDTO.setReusoAgua(model.getDeclaracaoUso().getFinalidadeUso().getReusoAgua());
			finalidadeUsoRequestDTO.setTemperatura(model.getDeclaracaoUso().getFinalidadeUso().getTemperatura());

			declaracaoUsoRequestDTO.setFinalidadeUso(finalidadeUsoRequestDTO);

			declaracaoUsoRequestDTO.setJustificativa(model.getDeclaracaoUso().getJustificativa());
			declaracaoUsoRequestDTO.setNumero(model.getDeclaracaoUso().getNumero());
			declaracaoUsoRequestDTO.setObservacoes(model.getDeclaracaoUso().getObservacoes());
			declaracaoUsoRequestDTO.setSituacao(model.getDeclaracaoUso().getSituacao());
			declaracaoUsoRequestDTO.setTipoFinalidadeUso(model.getDeclaracaoUso().getTipoFinalidadeUso());
			declaracaoUsoRequestDTO.setTipoPontoInterferencia(model.getDeclaracaoUso().getTipoPontoInterferencia());
			declaracaoUsoRequestDTO.setId(model.getDeclaracaoUso().getId());

			List<ConfiguracaoVazaoCaptacaoRequestDTO> listConfiguracaoVazaoCaptacaoRequestDTO = new ArrayList<ConfiguracaoVazaoCaptacaoRequestDTO>();
			for (int g = 0; g < model.getDeclaracaoUso().getConfiguracaoVazaoCaptacoes().size(); g++) {

				ConfiguracaoVazaoCaptacaoRequestDTO configuracaoVazaoCaptacaoRequestDTO = new ConfiguracaoVazaoCaptacaoRequestDTO();
				configuracaoVazaoCaptacaoRequestDTO.setAnoFim(model.getDeclaracaoUso().getConfiguracaoVazaoCaptacoes().get(g).getAnoFim());
				configuracaoVazaoCaptacaoRequestDTO.setAnoInicio(model.getDeclaracaoUso().getConfiguracaoVazaoCaptacoes().get(g).getAnoInicio());
				configuracaoVazaoCaptacaoRequestDTO.setCapacidade(model.getDeclaracaoUso().getConfiguracaoVazaoCaptacoes().get(g).getCapacidade());

				List<ConfiguracaoVazaoCaptacaoMesesAnoRequestDTO> listConfiguracaoVazaoCaptacaoMesesAnoRequestDTO = new ArrayList<ConfiguracaoVazaoCaptacaoMesesAnoRequestDTO>();
				for (int k = 0; k < model.getDeclaracaoUso().getConfiguracaoVazaoCaptacoes().get(g).getConfiguracaoVazaoCaptacaoMesesAnos().size(); k++) {

					ConfiguracaoVazaoCaptacaoMesesAnoRequestDTO configuracaoVazaoCaptacaoMesesAnoRequestDTO = new ConfiguracaoVazaoCaptacaoMesesAnoRequestDTO();
					configuracaoVazaoCaptacaoMesesAnoRequestDTO.setId(model.getDeclaracaoUso().getConfiguracaoVazaoCaptacoes().get(g).getConfiguracaoVazaoCaptacaoMesesAnos().get(k).getId());
					configuracaoVazaoCaptacaoMesesAnoRequestDTO.setMesesAno(model.getDeclaracaoUso().getConfiguracaoVazaoCaptacoes().get(g).getConfiguracaoVazaoCaptacaoMesesAnos().get(k).getMesesAno());

					listConfiguracaoVazaoCaptacaoMesesAnoRequestDTO.add(k, configuracaoVazaoCaptacaoMesesAnoRequestDTO);
				}

				configuracaoVazaoCaptacaoRequestDTO.setConfiguracaoVazaoCaptacaoMesesAnos(listConfiguracaoVazaoCaptacaoMesesAnoRequestDTO);

				configuracaoVazaoCaptacaoRequestDTO.setDiaMes(model.getDeclaracaoUso().getConfiguracaoVazaoCaptacoes().get(g).getDiaMes());
				configuracaoVazaoCaptacaoRequestDTO.setHorasDia(model.getDeclaracaoUso().getConfiguracaoVazaoCaptacoes().get(g).getHorasDia());
				configuracaoVazaoCaptacaoRequestDTO.setId(model.getDeclaracaoUso().getConfiguracaoVazaoCaptacoes().get(g).getId());
				configuracaoVazaoCaptacaoRequestDTO.setMinutosDia(model.getDeclaracaoUso().getConfiguracaoVazaoCaptacoes().get(g).getMinutosDia());
				configuracaoVazaoCaptacaoRequestDTO.setUnidadeVazaoCaptacao(model.getDeclaracaoUso().getConfiguracaoVazaoCaptacoes().get(g).getUnidadeVazaoCaptacao());
				configuracaoVazaoCaptacaoRequestDTO.setVazaoMedia(model.getDeclaracaoUso().getConfiguracaoVazaoCaptacoes().get(g).getVazaoMedia());

				listConfiguracaoVazaoCaptacaoRequestDTO.add(g, configuracaoVazaoCaptacaoRequestDTO);
			}

			declaracaoUsoRequestDTO.setConfiguracaoVazaoCaptacoes(listConfiguracaoVazaoCaptacaoRequestDTO);


			PontoInterferenciaRequestDTO pontoInterferenciaRequestDTO = new PontoInterferenciaRequestDTO();
			pontoInterferenciaRequestDTO.setAltimetria(model.getDeclaracaoUso().getPontoInterferencia().getAltimetria());

			if (model.getDeclaracaoUso().getPontoInterferencia().getCorpoDagua() != null) {
				CorpoDaguaRequestDTO corpoDaguaRequestDTO = new CorpoDaguaRequestDTO();
				corpoDaguaRequestDTO.setAltimetria(model.getDeclaracaoUso().getPontoInterferencia().getCorpoDagua().getAltimetria());
				corpoDaguaRequestDTO.setCodigoOtto(model.getDeclaracaoUso().getPontoInterferencia().getCorpoDagua().getCodigoOtto());
				corpoDaguaRequestDTO.setDominioCorpoDagua(model.getDeclaracaoUso().getPontoInterferencia().getCorpoDagua().getDominioCorpoDagua());
				corpoDaguaRequestDTO.setExtensao(model.getDeclaracaoUso().getPontoInterferencia().getCorpoDagua().getExtensao());
				corpoDaguaRequestDTO.setGeometry(model.getDeclaracaoUso().getPontoInterferencia().getCorpoDagua().getGeometry());
				corpoDaguaRequestDTO.setNome(model.getDeclaracaoUso().getPontoInterferencia().getCorpoDagua().getNome());

				if (model.getDeclaracaoUso().getPontoInterferencia().getCorpoDagua().getPadraoQualidade() != null) {
					PadraoQualidadeRequestDTO padraoQualidadeRequestDTO = new PadraoQualidadeRequestDTO();
					padraoQualidadeRequestDTO.setDboLim(model.getDeclaracaoUso().getPontoInterferencia().getCorpoDagua().getPadraoQualidade().getDboLim());
					padraoQualidadeRequestDTO.setId(model.getDeclaracaoUso().getPontoInterferencia().getCorpoDagua().getPadraoQualidade().getId());
					padraoQualidadeRequestDTO.setNome(model.getDeclaracaoUso().getPontoInterferencia().getCorpoDagua().getPadraoQualidade().getNome());

					corpoDaguaRequestDTO.setPadraoQualidade(padraoQualidadeRequestDTO);
				}

				corpoDaguaRequestDTO.setReservaTotalExplotavel(model.getDeclaracaoUso().getPontoInterferencia().getCorpoDagua().getReservaTotalExplotavel());
				corpoDaguaRequestDTO.setShapeFileDBF(model.getDeclaracaoUso().getPontoInterferencia().getCorpoDagua().getShapeFileDBF());
				corpoDaguaRequestDTO.setShapeFileSHP(model.getDeclaracaoUso().getPontoInterferencia().getCorpoDagua().getShapeFileSHP());
				corpoDaguaRequestDTO.setShapeFileSHX(model.getDeclaracaoUso().getPontoInterferencia().getCorpoDagua().getShapeFileSHX());
				corpoDaguaRequestDTO.setTipoCorpoDagua(model.getDeclaracaoUso().getPontoInterferencia().getCorpoDagua().getTipoCorpoDagua());
				corpoDaguaRequestDTO.setUnidadeVazao(model.getDeclaracaoUso().getPontoInterferencia().getCorpoDagua().getUnidadeVazao());
				corpoDaguaRequestDTO.setVazao(model.getDeclaracaoUso().getPontoInterferencia().getCorpoDagua().getVazao());
				corpoDaguaRequestDTO.setVolumeExplotavelAtual(model.getDeclaracaoUso().getPontoInterferencia().getCorpoDagua().getVolumeExplotavelAtual());

				pontoInterferenciaRequestDTO.setCorpoDagua(corpoDaguaRequestDTO);
			}


			if (model.getDeclaracaoUso().getPontoInterferencia() != null) {
				pontoInterferenciaRequestDTO.setDescricaoCorpoDagua(model.getDeclaracaoUso().getPontoInterferencia().getDescricaoCorpoDagua());
				pontoInterferenciaRequestDTO.setGeometry(model.getDeclaracaoUso().getPontoInterferencia().getGeometry());
				pontoInterferenciaRequestDTO.setLatitude(model.getDeclaracaoUso().getPontoInterferencia().getLatitude());
				pontoInterferenciaRequestDTO.setLongitude(model.getDeclaracaoUso().getPontoInterferencia().getLongitude());
				pontoInterferenciaRequestDTO.setMunicipioPonto(model.getDeclaracaoUso().getPontoInterferencia().getMunicipioPonto());
				pontoInterferenciaRequestDTO.setPossuiLicensaAutorizacao(model.getDeclaracaoUso().getPontoInterferencia().getPossuiLicensaAutorizacao());
				pontoInterferenciaRequestDTO.setProjecaoLocalizacaoPonto(model.getDeclaracaoUso().getPontoInterferencia().getProjecaoLocalizacaoPonto());
				pontoInterferenciaRequestDTO.setReferencia(model.getDeclaracaoUso().getPontoInterferencia().getReferencia());
				pontoInterferenciaRequestDTO.setShapeFileDBF(model.getDeclaracaoUso().getPontoInterferencia().getShapeFileDBF());
				pontoInterferenciaRequestDTO.setShapeFileSHP(model.getDeclaracaoUso().getPontoInterferencia().getShapeFileSHP());
				pontoInterferenciaRequestDTO.setShapeFileSHX(model.getDeclaracaoUso().getPontoInterferencia().getShapeFileSHX());

				CorpoDaguaRequestDTO corpoDaguaRequest = new CorpoDaguaRequestDTO();
				corpoDaguaRequest.setAltimetria(model.getDeclaracaoUso().getPontoInterferencia().getSubBacia().getAltimetria());
				corpoDaguaRequest.setCodigoOtto(model.getDeclaracaoUso().getPontoInterferencia().getSubBacia().getCodigoOtto());
				corpoDaguaRequest.setDominioCorpoDagua(model.getDeclaracaoUso().getPontoInterferencia().getSubBacia().getDominioCorpoDagua());
				corpoDaguaRequest.setExtensao(model.getDeclaracaoUso().getPontoInterferencia().getSubBacia().getExtensao());
				corpoDaguaRequest.setGeometry(model.getDeclaracaoUso().getPontoInterferencia().getSubBacia().getGeometry());
				corpoDaguaRequest.setNome(model.getDeclaracaoUso().getPontoInterferencia().getSubBacia().getNome());

				if (model.getDeclaracaoUso().getPontoInterferencia().getSubBacia().getPadraoQualidade() != null) {
					PadraoQualidadeRequestDTO padraoQualidadeRequest = new PadraoQualidadeRequestDTO();
					padraoQualidadeRequest.setDboLim(model.getDeclaracaoUso().getPontoInterferencia().getSubBacia().getPadraoQualidade().getDboLim());
					padraoQualidadeRequest.setId(model.getDeclaracaoUso().getPontoInterferencia().getSubBacia().getPadraoQualidade().getId());
					padraoQualidadeRequest.setNome(model.getDeclaracaoUso().getPontoInterferencia().getSubBacia().getPadraoQualidade().getNome());

					corpoDaguaRequest.setPadraoQualidade(padraoQualidadeRequest);
				}

				corpoDaguaRequest.setReservaTotalExplotavel(model.getDeclaracaoUso().getPontoInterferencia().getSubBacia().getReservaTotalExplotavel());
				corpoDaguaRequest.setShapeFileDBF(model.getDeclaracaoUso().getPontoInterferencia().getSubBacia().getShapeFileDBF());
				corpoDaguaRequest.setShapeFileSHP(model.getDeclaracaoUso().getPontoInterferencia().getSubBacia().getShapeFileSHP());
				corpoDaguaRequest.setShapeFileSHX(model.getDeclaracaoUso().getPontoInterferencia().getSubBacia().getShapeFileSHX());
				corpoDaguaRequest.setTipoCorpoDagua(model.getDeclaracaoUso().getPontoInterferencia().getSubBacia().getTipoCorpoDagua());
				corpoDaguaRequest.setUnidadeVazao(model.getDeclaracaoUso().getPontoInterferencia().getSubBacia().getUnidadeVazao());
				corpoDaguaRequest.setVazao(model.getDeclaracaoUso().getPontoInterferencia().getSubBacia().getVazao());
				corpoDaguaRequest.setVolumeExplotavelAtual(model.getDeclaracaoUso().getPontoInterferencia().getSubBacia().getVolumeExplotavelAtual());

				pontoInterferenciaRequestDTO.setSubBacia(corpoDaguaRequest);
			}

			pontoInterferenciaRequestDTO.setUsaAgua(model.getDeclaracaoUso().getPontoInterferencia().getUsaAgua());

			declaracaoUsoRequestDTO.setPontoInterferencia(pontoInterferenciaRequestDTO);


			if (model.getDeclaracaoUso().getRequerente() != null) {
				PessoaRequestDTO requerenteDTO = new PessoaRequestDTO();
				requerenteDTO.setCaixaPostal(model.getDeclaracaoUso().getRequerente().getCaixaPostal());
				requerenteDTO.setCep(model.getDeclaracaoUso().getRequerente().getCep());
				requerenteDTO.setCidade(model.getDeclaracaoUso().getRequerente().getCidade());
				requerenteDTO.setComplemento(model.getDeclaracaoUso().getRequerente().getComplemento());
				requerenteDTO.setDataCadastro(model.getDeclaracaoUso().getRequerente().getDataCadastro());
				requerenteDTO.setDataRegimeEspecial(model.getDeclaracaoUso().getRequerente().getDataRegimeEspecial());
				requerenteDTO.setEmailAlternativo(model.getDeclaracaoUso().getRequerente().getEmailAlternativo());
				requerenteDTO.setEndereco(model.getDeclaracaoUso().getRequerente().getEndereco());
				requerenteDTO.setEstado(model.getDeclaracaoUso().getRequerente().getEstado());
				requerenteDTO.setFaxAlternativo(model.getDeclaracaoUso().getRequerente().getFaxAlternativo());
				requerenteDTO.setFax(model.getDeclaracaoUso().getRequerente().getFax());
				requerenteDTO.setMunicipio(model.getDeclaracaoUso().getRequerente().getMunicipio());
				requerenteDTO.setNacionalidade(model.getDeclaracaoUso().getRequerente().getNacionalidade());
				requerenteDTO.setNomePessoa(model.getDeclaracaoUso().getRequerente().getNomePessoa());
				requerenteDTO.setNomeRazao(model.getDeclaracaoUso().getRequerente().getNomeRazao());
				requerenteDTO.setNumeroIdentificacao(model.getDeclaracaoUso().getRequerente().getNumeroIdentificacao());
				requerenteDTO.setPais(model.getDeclaracaoUso().getRequerente().getPais());
				requerenteDTO.setPeriodoPagamentoRegimeEspecial(model.getDeclaracaoUso().getRequerente().getPeriodoPagamentoRegimeEspecial());
				requerenteDTO.setPeriodoRegimeEspecial(model.getDeclaracaoUso().getRequerente().getPeriodoRegimeEspecial());
				requerenteDTO.setPermitirVerCarRT(model.getDeclaracaoUso().getRequerente().isPermitirVerCarRT());
				requerenteDTO.setPorte(model.getDeclaracaoUso().getRequerente().getPorte());
				requerenteDTO.setProvincia(model.getDeclaracaoUso().getRequerente().getProvincia());
				requerenteDTO.setStatus(model.getDeclaracaoUso().getRequerente().getStatus());
				requerenteDTO.setStatusRegimeEspecial(model.getDeclaracaoUso().getRequerente().getStatusRegimeEspecial());
				requerenteDTO.setTelefoneAlternativo1(model.getDeclaracaoUso().getRequerente().getTelefoneAlternativo1());
				requerenteDTO.setTelefone(model.getDeclaracaoUso().getRequerente().getTelefone());
				requerenteDTO.setTelefoneAlternativo2(model.getDeclaracaoUso().getRequerente().getTelefoneAlternativo2());
				requerenteDTO.setTipo(model.getDeclaracaoUso().getRequerente().getTipo());

				if (model.getDeclaracaoUso().getRequerente().getUser() != null) {
					UsuarioRequestDTO usuarioRequest = new UsuarioRequestDTO();
					usuarioRequest.setPassword(model.getDeclaracaoUso().getRequerente().getUser().getPassword());
					usuarioRequest.setName(model.getDeclaracaoUso().getRequerente().getUser().getName());

					if (model.getDeclaracaoUso().getRequerente().getUser().getModule() != null) {
						ModuloRequestDTO moduloRequest = new ModuloRequestDTO();
						moduloRequest.setSystem(model.getDeclaracaoUso().getRequerente().getUser().getModule().getSystem());
						moduloRequest.setName(model.getDeclaracaoUso().getRequerente().getUser().getModule().getName());
						moduloRequest.setDescription(model.getDeclaracaoUso().getRequerente().getUser().getModule().getDescription());
						moduloRequest.setCode(model.getDeclaracaoUso().getRequerente().getUser().getModule().getCode());
						moduloRequest.setActive(model.getDeclaracaoUso().getRequerente().getUser().getModule().getActive());

						usuarioRequest.setModule(moduloRequest);
					}

					usuarioRequest.setLogin(model.getDeclaracaoUso().getRequerente().getUser().getLogin());
					usuarioRequest.setGroup(model.getDeclaracaoUso().getRequerente().getUser().getGroup());
					usuarioRequest.setEmail(model.getDeclaracaoUso().getRequerente().getUser().getEmail());
					usuarioRequest.setDescription(model.getDeclaracaoUso().getRequerente().getUser().getDescription());
					usuarioRequest.setChangePassword(model.getDeclaracaoUso().getRequerente().getUser().getChangePassword());
					usuarioRequest.setBloqueado(model.getDeclaracaoUso().getRequerente().getUser().getBloqueado());
					usuarioRequest.setAdministrator(model.getDeclaracaoUso().getRequerente().getUser().getAdministrator());
					usuarioRequest.setAdministradorAplicativoFiscalizacao(model.getDeclaracaoUso().getRequerente().getUser().getAdministradorAplicativoFiscalizacao());
					usuarioRequest.setActive(model.getDeclaracaoUso().getRequerente().getUser().getActive());

					requerenteDTO.setUser(usuarioRequest);
				}

				declaracaoUsoRequestDTO.setRequerente(requerenteDTO);
			}


			if (model.getDeclaracaoUso().getTecnicoUsoInsignificante() != null) {
				PessoaFisicaRequestDTO tecnicoUsoInsignificante = new PessoaFisicaRequestDTO();
				tecnicoUsoInsignificante.setCargo(model.getDeclaracaoUso().getTecnicoUsoInsignificante().getCargo());
				tecnicoUsoInsignificante.setSexo(model.getDeclaracaoUso().getTecnicoUsoInsignificante().getSexo());
				tecnicoUsoInsignificante.setRg(model.getDeclaracaoUso().getTecnicoUsoInsignificante().getRg());

				if (model.getDeclaracaoUso().getTecnicoUsoInsignificante().getPropriedadesTecnico() != null) {

					PropriedadesTecnicoRequestDTO propriedadesTecnicoRequestDTO = new PropriedadesTecnicoRequestDTO();
					propriedadesTecnicoRequestDTO.setMatricula(model.getDeclaracaoUso().getTecnicoUsoInsignificante().getPropriedadesTecnico().getMatricula());

					if (model.getDeclaracaoUso().getTecnicoUsoInsignificante().getPropriedadesTecnico().getCentroInformacao() != null) {
						CentroInformacaoRequestDTO centroInformacaoPropTec = new CentroInformacaoRequestDTO();
						centroInformacaoPropTec.setGerente(model.getDeclaracaoUso().getTecnicoUsoInsignificante().getPropriedadesTecnico().getCentroInformacao().getGerente());
						centroInformacaoPropTec.setId(model.getDeclaracaoUso().getTecnicoUsoInsignificante().getPropriedadesTecnico().getCentroInformacao().getId());
						centroInformacaoPropTec.setNome(model.getDeclaracaoUso().getTecnicoUsoInsignificante().getPropriedadesTecnico().getCentroInformacao().getNome());
						centroInformacaoPropTec.setSigla(model.getDeclaracaoUso().getTecnicoUsoInsignificante().getPropriedadesTecnico().getCentroInformacao().getSigla());
						propriedadesTecnicoRequestDTO.setCentroInformacao(centroInformacaoPropTec);
					}

					tecnicoUsoInsignificante.setPropriedadesTecnico(propriedadesTecnicoRequestDTO);
				}

				tecnicoUsoInsignificante.setProfissao(model.getDeclaracaoUso().getTecnicoUsoInsignificante().getProfissao());
				tecnicoUsoInsignificante.setPassaporte(model.getDeclaracaoUso().getTecnicoUsoInsignificante().getPassaporte());
				tecnicoUsoInsignificante.setOrgaoEmissor(model.getDeclaracaoUso().getTecnicoUsoInsignificante().getOrgaoEmissor());
				tecnicoUsoInsignificante.setNumeroConselhoProfissional(model.getDeclaracaoUso().getTecnicoUsoInsignificante().getNumeroConselhoProfissional());
				tecnicoUsoInsignificante.setNome(model.getDeclaracaoUso().getTecnicoUsoInsignificante().getNome());
				tecnicoUsoInsignificante.setNaturalidade(model.getDeclaracaoUso().getTecnicoUsoInsignificante().getNaturalidade());
				tecnicoUsoInsignificante.setFiliacaoPai(model.getDeclaracaoUso().getTecnicoUsoInsignificante().getFiliacaoPai());
				tecnicoUsoInsignificante.setFiliacaoMae(model.getDeclaracaoUso().getTecnicoUsoInsignificante().getFiliacaoMae());
				tecnicoUsoInsignificante.setEstadoEmissorConselhoProfissional(model.getDeclaracaoUso().getTecnicoUsoInsignificante().getEstadoEmissorConselhoProfissional());
				tecnicoUsoInsignificante.setEstadoCivil(model.getDeclaracaoUso().getTecnicoUsoInsignificante().getEstadoCivil());
				tecnicoUsoInsignificante.setDataPassaporte(model.getDeclaracaoUso().getTecnicoUsoInsignificante().getDataPassaporte());
				tecnicoUsoInsignificante.setDataNascimento(model.getDeclaracaoUso().getTecnicoUsoInsignificante().getDataNascimento());
				tecnicoUsoInsignificante.setCpf(model.getDeclaracaoUso().getTecnicoUsoInsignificante().getCpf());
				tecnicoUsoInsignificante.setConselhoProfissional(model.getDeclaracaoUso().getTecnicoUsoInsignificante().getConselhoProfissional());


				if (model.getDeclaracaoUso().getTecnicoUsoInsignificante().getConjuge() != null) {
					PessoaFisicaConjugeRequestDTO conjuge = new PessoaFisicaConjugeRequestDTO();
					conjuge.setCargo(model.getDeclaracaoUso().getTecnicoUsoInsignificante().getConjuge().getCargo());
					conjuge.setSexo(model.getDeclaracaoUso().getTecnicoUsoInsignificante().getConjuge().getSexo());
					conjuge.setRg(model.getDeclaracaoUso().getTecnicoUsoInsignificante().getConjuge().getRg());
					conjuge.setProfissao(model.getDeclaracaoUso().getTecnicoUsoInsignificante().getConjuge().getProfissao());
					conjuge.setPassaporte(model.getDeclaracaoUso().getTecnicoUsoInsignificante().getConjuge().getPassaporte());
					conjuge.setOrgaoEmissor(model.getDeclaracaoUso().getTecnicoUsoInsignificante().getConjuge().getOrgaoEmissor());
					conjuge.setNumeroConselhoProfissional(model.getDeclaracaoUso().getTecnicoUsoInsignificante().getConjuge().getNumeroConselhoProfissional());
					conjuge.setNome(model.getDeclaracaoUso().getTecnicoUsoInsignificante().getConjuge().getNome());
					conjuge.setNaturalidade(model.getDeclaracaoUso().getTecnicoUsoInsignificante().getConjuge().getNaturalidade());
					conjuge.setFiliacaoPai(model.getDeclaracaoUso().getTecnicoUsoInsignificante().getConjuge().getFiliacaoPai());
					conjuge.setFiliacaoMae(model.getDeclaracaoUso().getTecnicoUsoInsignificante().getConjuge().getFiliacaoMae());
					conjuge.setEstadoEmissorConselhoProfissional(model.getDeclaracaoUso().getTecnicoUsoInsignificante().getConjuge().getEstadoEmissorConselhoProfissional());
					conjuge.setEstadoCivil(model.getDeclaracaoUso().getTecnicoUsoInsignificante().getConjuge().getEstadoCivil());
					conjuge.setDataPassaporte(model.getDeclaracaoUso().getTecnicoUsoInsignificante().getConjuge().getDataPassaporte());
					conjuge.setDataNascimento(model.getDeclaracaoUso().getTecnicoUsoInsignificante().getConjuge().getDataNascimento());
					conjuge.setCpf(model.getDeclaracaoUso().getTecnicoUsoInsignificante().getConjuge().getCpf());
					conjuge.setConselhoProfissional(model.getDeclaracaoUso().getTecnicoUsoInsignificante().getConjuge().getConselhoProfissional());
					tecnicoUsoInsignificante.setConjuge(conjuge);
				}

				declaracaoUsoRequestDTO.setTecnicoUsoInsignificante(tecnicoUsoInsignificante);
			}

			pendenciaRequestDTO.setDeclaracaoUso(declaracaoUsoRequestDTO);


			if (model.getTecnicoAtualizacao() != null) {
				PessoaFisicaRequestDTO tecnicoAtualizacao = new PessoaFisicaRequestDTO();
				tecnicoAtualizacao.setCargo(model.getTecnicoAtualizacao().getCargo());
				tecnicoAtualizacao.setSexo(model.getTecnicoAtualizacao().getSexo());
				tecnicoAtualizacao.setRg(model.getTecnicoAtualizacao().getRg());

				if (model.getTecnicoAtualizacao().getPropriedadesTecnico() != null) {
					PropriedadesTecnicoRequestDTO propriedadesTecnicoRequestDTO = new PropriedadesTecnicoRequestDTO();
					propriedadesTecnicoRequestDTO.setMatricula(model.getTecnicoAtualizacao().getPropriedadesTecnico().getMatricula());

					if (model.getTecnicoAtualizacao().getPropriedadesTecnico().getCentroInformacao() != null) {
						CentroInformacaoRequestDTO centroInformacaoPropTec = new CentroInformacaoRequestDTO();
						centroInformacaoPropTec.setGerente(model.getTecnicoAtualizacao().getPropriedadesTecnico().getCentroInformacao().getGerente());
						centroInformacaoPropTec.setId(model.getTecnicoAtualizacao().getPropriedadesTecnico().getCentroInformacao().getId());
						centroInformacaoPropTec.setNome(model.getTecnicoAtualizacao().getPropriedadesTecnico().getCentroInformacao().getNome());
						centroInformacaoPropTec.setSigla(model.getTecnicoAtualizacao().getPropriedadesTecnico().getCentroInformacao().getSigla());
						propriedadesTecnicoRequestDTO.setCentroInformacao(centroInformacaoPropTec);
					}

					tecnicoAtualizacao.setPropriedadesTecnico(propriedadesTecnicoRequestDTO);
				}

				tecnicoAtualizacao.setProfissao(model.getTecnicoAtualizacao().getProfissao());
				tecnicoAtualizacao.setPassaporte(model.getTecnicoAtualizacao().getPassaporte());
				tecnicoAtualizacao.setOrgaoEmissor(model.getTecnicoAtualizacao().getOrgaoEmissor());
				tecnicoAtualizacao.setNumeroConselhoProfissional(model.getTecnicoAtualizacao().getNumeroConselhoProfissional());
				tecnicoAtualizacao.setNome(model.getTecnicoAtualizacao().getNome());
				tecnicoAtualizacao.setNaturalidade(model.getTecnicoAtualizacao().getNaturalidade());
				tecnicoAtualizacao.setFiliacaoPai(model.getTecnicoAtualizacao().getFiliacaoPai());
				tecnicoAtualizacao.setFiliacaoMae(model.getTecnicoAtualizacao().getFiliacaoMae());
				tecnicoAtualizacao.setEstadoEmissorConselhoProfissional(model.getTecnicoAtualizacao().getEstadoEmissorConselhoProfissional());
				tecnicoAtualizacao.setEstadoCivil(model.getTecnicoAtualizacao().getEstadoCivil());
				tecnicoAtualizacao.setDataPassaporte(model.getTecnicoAtualizacao().getDataPassaporte());
				tecnicoAtualizacao.setDataNascimento(model.getTecnicoAtualizacao().getDataNascimento());
				tecnicoAtualizacao.setCpf(model.getTecnicoAtualizacao().getCpf());
				tecnicoAtualizacao.setConselhoProfissional(model.getTecnicoAtualizacao().getConselhoProfissional());


				if (model.getTecnicoAtualizacao().getConjuge() != null) {
					PessoaFisicaConjugeRequestDTO conjuge = new PessoaFisicaConjugeRequestDTO();
					conjuge.setCargo(model.getTecnicoAtualizacao().getConjuge().getCargo());
					conjuge.setSexo(model.getTecnicoAtualizacao().getConjuge().getSexo());
					conjuge.setRg(model.getTecnicoAtualizacao().getConjuge().getRg());
					conjuge.setProfissao(model.getTecnicoAtualizacao().getConjuge().getProfissao());
					conjuge.setPassaporte(model.getTecnicoAtualizacao().getConjuge().getPassaporte());
					conjuge.setOrgaoEmissor(model.getTecnicoAtualizacao().getConjuge().getOrgaoEmissor());
					conjuge.setNumeroConselhoProfissional(model.getTecnicoAtualizacao().getConjuge().getNumeroConselhoProfissional());
					conjuge.setNome(model.getTecnicoAtualizacao().getConjuge().getNome());
					conjuge.setNaturalidade(model.getTecnicoAtualizacao().getConjuge().getNaturalidade());
					conjuge.setFiliacaoPai(model.getTecnicoAtualizacao().getConjuge().getFiliacaoPai());
					conjuge.setFiliacaoMae(model.getTecnicoAtualizacao().getConjuge().getFiliacaoMae());
					conjuge.setEstadoEmissorConselhoProfissional(model.getTecnicoAtualizacao().getConjuge().getEstadoEmissorConselhoProfissional());
					conjuge.setEstadoCivil(model.getTecnicoAtualizacao().getConjuge().getEstadoCivil());
					conjuge.setDataPassaporte(model.getTecnicoAtualizacao().getConjuge().getDataPassaporte());
					conjuge.setDataNascimento(model.getTecnicoAtualizacao().getConjuge().getDataNascimento());
					conjuge.setCpf(model.getTecnicoAtualizacao().getConjuge().getCpf());
					conjuge.setConselhoProfissional(model.getTecnicoAtualizacao().getConjuge().getConselhoProfissional());
					tecnicoAtualizacao.setConjuge(conjuge);
				}

				pendenciaRequestDTO.setTecnicoAtualizacao(tecnicoAtualizacao);
			}

			pendenciaRequestDTO.setTitulo(model.getTitulo());

			//CeurhServiceClientImp ceurhServiceClient = new CeurhServiceClientImp();
			//BlockchainResponseDTO response = ceurhServiceClient.registrarBlockchainPendencia(pendenciaRequestDTO, desconectar);

			//return response;
		} catch (Exception e) {
			throw new SGIException("Não foi possível registrar blockchain: " + e.getMessage(), SGIException.Level.ERROR);
		}
	}

	public List<Pendencia> getListPendencias() {
		try {
			setListPendencias(pendenciaBO.findAllByDeclaracaoUsoId(declaracaoUsoMB.getModel().getId()));
		} catch (SGIException e) {
			facesUtil.addMessage(e);
			return null;
		}
		return listPendencias;		
	}	

	public void setListPendencias(List<Pendencia> listPendencias) {
		this.listPendencias = listPendencias;
	}
	
}
	