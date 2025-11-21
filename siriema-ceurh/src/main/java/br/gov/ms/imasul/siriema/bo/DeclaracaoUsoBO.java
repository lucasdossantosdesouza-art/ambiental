package br.gov.ms.imasul.siriema.bo;

import br.com.nexen.xfweb.mail.XMail;
import br.com.nexen.xfweb.util.XContext;
import br.gov.ms.imasul.client.sisla.*;
import br.gov.ms.imasul.siriema.client.MicroServiceGeoPontoInterferenciaClient;
import br.gov.ms.imasul.siriema.client.imp.CeurhServiceClientImp;
import br.gov.ms.imasul.siriema.domain.*;
import br.gov.ms.imasul.siriema.dto.response.blockchain.BlockchainMiltecResponseDTO;
import br.gov.ms.imasul.siriema.dto.response.blockchain.BlockchainResponseDTO;
import br.gov.ms.imasul.siriema.dto.response.blockchain.historico.HistoricoBlockchain;
import br.gov.ms.imasul.siriema.entity.*;
import br.gov.ms.imasul.siriema.entity.PontoInterferencia;
import br.gov.ms.imasul.siriema.exception.FalhaEnvioEmailException;
import br.gov.ms.imasul.siriema.mail.MailSenderUtil;
import br.gov.ms.imasul.siriema.model.CoordenadaDMS;
import br.gov.ms.imasul.siriema.repository.DocumentoDeclaracaoUsoRepository;
import br.gov.ms.imasul.siriema.util.DateUtil;
import br.gov.ms.imasul.siriema.util.GeoUtil;
import br.gov.ms.imasul.siriema.util.ObjectUtil;
import br.gov.ms.sgi.crud.annotation.Audited;
import br.gov.ms.sgi.crud.bo.BaseBO;
import br.gov.ms.sgi.crud.bo.IBaseBO;
import br.gov.ms.sgi.crud.dao.query.BaseQuery;
import br.gov.ms.sgi.crud.dao.query.DefaultPaging;
import br.gov.ms.sgi.crud.dao.query.DefaultSorting;
import br.gov.ms.sgi.crud.entity.IBaseEntity;
import br.gov.ms.sgi.crud.exception.SGIErrorException;
import br.gov.ms.sgi.crud.exception.SGIException;
import br.gov.ms.sgi.crud.exception.SGIException.Level;
import br.gov.ms.sgi.crud.exception.SGIWarnException;
import net.sf.jasperreports.engine.JRException;
import org.apache.commons.beanutils.BeanToPropertyValueTransformer;
import org.apache.commons.collections.CollectionUtils;

import javax.ejb.*;
import javax.enterprise.inject.Default;
import javax.inject.Inject;
import javax.persistence.NoResultException;
import javax.persistence.Query;
import javax.persistence.TypedQuery;
import javax.validation.ConstraintViolationException;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.*;

import br.gov.ms.imasul.siriema.dto.request.blockchain.*;

/**
 *
 */
@Default
@Local(IDeclaracaoUsoBO.class)
@Stateless(name = "DeclaracaoUsoBO")
public class DeclaracaoUsoBO extends BaseBO<DeclaracaoUso> implements IDeclaracaoUsoBO {

    @Inject
    GeoUtil geoUtil;

    @EJB
    IPendenciaBO pendenciaBO;
    @EJB
    ISequenciaBO sequenciaBO;
    @EJB
    IPontoInterferenciaBO pontoInterferenciaBO;
    @EJB
    ICorpoDaguaBO corpoDaguaBO;
    @EJB
    ITipoCorpoDaguaBO tipoCorpoDaguaBO;
    @EJB
    IIrrigacaoBO irrigacaoBO;
    @EJB
    IConfiguracaoVazaoCaptacaoBO configuracaoVazaoCaptacaoBO;
    @EJB
    ILimiteVazaoAcumulacaoBO limiteVazaoAcumulacaoBO;
    @EJB
    IBaseBO<FinalidadeUso> finalidadeUsoBO;
    @EJB
    IDeclaracaoUsoBO interfaceAnaliseTecnicaOutorgaBO;


    @TransactionAttribute(TransactionAttributeType.REQUIRES_NEW)
    @Override
    public <E extends IBaseEntity> E saveAndCommit(E model) throws SGIException, ConstraintViolationException {
        return (E) super.save((DeclaracaoUso) model);
    }

    //Classe responsável por setar os valores dos atributos usados nos parametros do serviço
    static class ServiceParam extends ParameterValue {
        public ServiceParam(String paramName, String paramValue) {
            super();
            this.setName(paramName);
            this.setValue(paramValue);
        }
    }

    @Override
    public List<DeclaracaoUso> findAllInterno() throws SGIException {
        return findAllInterno(0, Integer.MAX_VALUE);
    }

    @Override
    public List<DeclaracaoUso> findAllInterno(Integer startingAt, Integer maxPerPage) throws SGIException {
        try {
            return dao.<DeclaracaoUso>runNamedQuery("DeclaracaoUso.findAllInterno")
                    .setFirstResult(startingAt)
                    .setMaxResults(maxPerPage)
                    .getResultList();
        } catch (Exception e) {
            e.printStackTrace();
            throw new SGIErrorException(e.getMessage());
        }
    }

    @Override
    public Long countAllInterno() throws SGIException {
        try {
            return (Long) dao.getEntityManager()
                    .createNamedQuery("DeclaracaoUso.countAllInterno")
                    .getSingleResult();
        } catch (Exception e) {
            e.printStackTrace();
            throw new SGIErrorException(e.getMessage());
        }
    }

    @Override
    public List<DeclaracaoUso> findAllExterno(Pessoa requerente) throws SGIException {
        return findAllExterno(requerente, 0, Integer.MAX_VALUE);
    }

    @Override
    public List<DeclaracaoUso> findAllExterno(Pessoa requerente, Integer startingAt, Integer maxPerPage) throws SGIException {
        try {
            return dao.<DeclaracaoUso>runNamedQuery("DeclaracaoUso.findAllExterno")
                    .setParam("requerenteId", requerente.getId())
                    .setFirstResult(startingAt)
                    .setMaxResults(maxPerPage)
                    .getResultList();
        } catch (Exception e) {
            e.printStackTrace();
            throw new SGIErrorException(e.getMessage());
        }
    }

    @Override
    public Long countAllExterno(Pessoa requerente) throws SGIException {
        try {
            return (Long) dao.getEntityManager()
                    .createNamedQuery("DeclaracaoUso.countAllExterno")
                    .setParameter("requerenteId", requerente.getId())
                    .getSingleResult();
        } catch (Exception e) {
            e.printStackTrace();
            throw new SGIErrorException(e.getMessage());
        }
    }

    @Override
    @Audited
    public void cancelarDeclaracaoUso(DeclaracaoUso model) throws SGIException {
        try {
            model.setSituacao(SituacaoDeclaracaoUso.CANCELADA);
            //Chamando serviço para atualizar o status do ponto de interferencia para false (inativo)
            if (model.getPontoInterferencia() != null && model.getPontoInterferencia().getGeometry() != null) {
                pontoInterferenciaBO.ativarDesativarPontoInterferencia(model.getPontoInterferencia(), false);
            }
            dao.update(model);
        } catch (Exception e) {
            throw new SGIErrorException("Não foi possível cancelar a Declaração de Uso.");
        }
    }

    @Override
    @Audited
    public void vencerDeclaracaoUso(DeclaracaoUso model) throws SGIException {
        model.setSituacao(SituacaoDeclaracaoUso.VENCIDA);
        dao.update(model);
    }

    @Override
    @Audited
    public void enviarDeclaracaoUso(DeclaracaoUso model) throws SGIException, FalhaEnvioEmailException {

        if (model != null) {

            TipoPontoInterferencia tipoPonto = model.getTipoPontoInterferencia();
            PontoInterferencia pontoInterferencia = model.getPontoInterferencia();

            boolean enviaSemFinalidade = false;

            if (TipoPontoInterferencia.BARRAMENTO.equals(tipoPonto)) {
                if (((Barramento) pontoInterferencia).getArmazenamentoAgua()) {
                    model.setFinalidadeUso(null);
                    model.setTipoFinalidadeUso(null);
                    enviaSemFinalidade = true;
                }
            }

            if (!enviaSemFinalidade) {
                if (model.getFinalidadeUso() == null) {
                    throw new SGIException("Não é possivel enviar a declaração sem uma finalidade de uso associada.", Level.WARNING);
                }
            }

            if (pontoInterferencia != null) {
                pontoInterferencia.setGeometry(
                        pontoInterferenciaBO.insertPontoInterferenciaGIS(pontoInterferencia, model.getNumero(), false));
                dao.update(pontoInterferencia);
            } else {
                throw new SGIErrorException("Não foi possível atualizar os dados georreferenciados da Declaração de Uso.");
            }

            model.setDataEnvio(new Date());

            if (model.getDeclaracaoAntecessora() != null) {
                DeclaracaoUso declaracaoRetificada = model.getDeclaracaoAntecessora();
                declaracaoRetificada.setSituacao(SituacaoDeclaracaoUso.RETIFICADA);
                super.save(declaracaoRetificada);
            }

            processaSujeitaOutorga(model);

            model = saveAndCommit(model);

            if (SituacaoDeclaracaoUso.SUJEITA_A_OUTORGA.equals(model.getSituacao())
                    && model.getPontoInterferencia().getCorpoDagua() == null) {
                enviaEmailCorpoDagua(model);
            }

            enviaEmailConclusaoDURH(model);

            //envia model para outorga para registrar blockchain
            BlockchainMiltecResponseDTO response = registraBlockchain(model, true);

            if ((response.getHTTPStatus() != 200) && (response.getHTTPStatus() != 201)) {
               throw new SGIException("Erro ao registrar blockchain: " + response.getMessage(), SGIException.Level.ERROR);
            }

        } else {
            throw new SGIException("Não foi possível recuperar declaração de uso.", SGIException.Level.ERROR);
        }
    }


    public BlockchainMiltecResponseDTO registraBlockchain(DeclaracaoUso model, boolean desconectar) {
        try {
            DeclaracaoUsoRequestDTO declaracaoUsoRequestDTO = new DeclaracaoUsoRequestDTO();
            declaracaoUsoRequestDTO.setCodigoSeguranca(model.getCodigoSeguranca());
            declaracaoUsoRequestDTO.setDataCriacao(model.getDataCriacao());
            declaracaoUsoRequestDTO.setDataEnvio(model.getDataEnvio());
            declaracaoUsoRequestDTO.setDataRetificacao(model.getDataRetificacao());
            declaracaoUsoRequestDTO.setDataValidacao(model.getDataValidacao());

            FinalidadeUsoRequestDTO finalidadeUsoRequestDTO = new FinalidadeUsoRequestDTO();
            finalidadeUsoRequestDTO.setAnteriorADataDaResolucaoCERHMSQuarentaEQuatro(model.getFinalidadeUso().getAnteriorADataDaResolucaoCERHMSQuarentaEQuatro());
            finalidadeUsoRequestDTO.setDbo(model.getFinalidadeUso().getDbo());
            finalidadeUsoRequestDTO.setDescricaoTipoTratamento(model.getFinalidadeUso().getDescricaoTipoTratamento());
            finalidadeUsoRequestDTO.setFosforoTotal(model.getFinalidadeUso().getFosforoTotal());
            finalidadeUsoRequestDTO.setMediaDbo(model.getFinalidadeUso().getMediaDbo());
            finalidadeUsoRequestDTO.setMediaFosforoTotal(model.getFinalidadeUso().getMediaFosforoTotal());
            finalidadeUsoRequestDTO.setMediaNitrogenioAmoniacalTotal(model.getFinalidadeUso().getMediaNitrogenioAmoniacalTotal());
            finalidadeUsoRequestDTO.setMediaTemperatura(model.getFinalidadeUso().getMediaTemperatura());
            finalidadeUsoRequestDTO.setNitrogenioAmoniacalTotal(model.getFinalidadeUso().getNitrogenioAmoniacalTotal());
            finalidadeUsoRequestDTO.setReusoAgua(model.getFinalidadeUso().getReusoAgua());
            finalidadeUsoRequestDTO.setTemperatura(model.getFinalidadeUso().getTemperatura());

            declaracaoUsoRequestDTO.setFinalidadeUso(finalidadeUsoRequestDTO);

            declaracaoUsoRequestDTO.setJustificativa(model.getJustificativa());
            declaracaoUsoRequestDTO.setNumero(model.getNumero());
            declaracaoUsoRequestDTO.setObservacoes(model.getObservacoes());
            declaracaoUsoRequestDTO.setSituacao(model.getSituacao());
            declaracaoUsoRequestDTO.setTipoFinalidadeUso(model.getTipoFinalidadeUso());
            declaracaoUsoRequestDTO.setTipoPontoInterferencia(model.getTipoPontoInterferencia());
            declaracaoUsoRequestDTO.setId(model.getId());

            List<ConfiguracaoVazaoCaptacaoRequestDTO> listConfiguracaoVazaoCaptacaoRequestDTO = new ArrayList<ConfiguracaoVazaoCaptacaoRequestDTO>();
            for (int g = 0; g < model.getConfiguracaoVazaoCaptacoes().size(); g++) {

                ConfiguracaoVazaoCaptacaoRequestDTO configuracaoVazaoCaptacaoRequestDTO = new ConfiguracaoVazaoCaptacaoRequestDTO();
                configuracaoVazaoCaptacaoRequestDTO.setAnoFim(model.getConfiguracaoVazaoCaptacoes().get(g).getAnoFim());
                configuracaoVazaoCaptacaoRequestDTO.setAnoInicio(model.getConfiguracaoVazaoCaptacoes().get(g).getAnoInicio());
                configuracaoVazaoCaptacaoRequestDTO.setCapacidade(model.getConfiguracaoVazaoCaptacoes().get(g).getCapacidade());

                List<ConfiguracaoVazaoCaptacaoMesesAnoRequestDTO> listConfiguracaoVazaoCaptacaoMesesAnoRequestDTO = new ArrayList<ConfiguracaoVazaoCaptacaoMesesAnoRequestDTO>();
                for (int k = 0; k < model.getConfiguracaoVazaoCaptacoes().get(g).getConfiguracaoVazaoCaptacaoMesesAnos().size(); k++) {

                    ConfiguracaoVazaoCaptacaoMesesAnoRequestDTO configuracaoVazaoCaptacaoMesesAnoRequestDTO = new ConfiguracaoVazaoCaptacaoMesesAnoRequestDTO();
                    configuracaoVazaoCaptacaoMesesAnoRequestDTO.setId(model.getConfiguracaoVazaoCaptacoes().get(g).getConfiguracaoVazaoCaptacaoMesesAnos().get(k).getId());
                    configuracaoVazaoCaptacaoMesesAnoRequestDTO.setMesesAno(model.getConfiguracaoVazaoCaptacoes().get(g).getConfiguracaoVazaoCaptacaoMesesAnos().get(k).getMesesAno());

                    listConfiguracaoVazaoCaptacaoMesesAnoRequestDTO.add(k, configuracaoVazaoCaptacaoMesesAnoRequestDTO);
                }

                configuracaoVazaoCaptacaoRequestDTO.setConfiguracaoVazaoCaptacaoMesesAnos(listConfiguracaoVazaoCaptacaoMesesAnoRequestDTO);

                configuracaoVazaoCaptacaoRequestDTO.setDiaMes(model.getConfiguracaoVazaoCaptacoes().get(g).getDiaMes());
                configuracaoVazaoCaptacaoRequestDTO.setHorasDia(model.getConfiguracaoVazaoCaptacoes().get(g).getHorasDia());
                configuracaoVazaoCaptacaoRequestDTO.setId(model.getConfiguracaoVazaoCaptacoes().get(g).getId());
                configuracaoVazaoCaptacaoRequestDTO.setMinutosDia(model.getConfiguracaoVazaoCaptacoes().get(g).getMinutosDia());
                configuracaoVazaoCaptacaoRequestDTO.setUnidadeVazaoCaptacao(model.getConfiguracaoVazaoCaptacoes().get(g).getUnidadeVazaoCaptacao());
                configuracaoVazaoCaptacaoRequestDTO.setVazaoMedia(model.getConfiguracaoVazaoCaptacoes().get(g).getVazaoMedia());

                listConfiguracaoVazaoCaptacaoRequestDTO.add(g, configuracaoVazaoCaptacaoRequestDTO);
            }

            declaracaoUsoRequestDTO.setConfiguracaoVazaoCaptacoes(listConfiguracaoVazaoCaptacaoRequestDTO);


            PontoInterferenciaRequestDTO pontoInterferenciaRequestDTO = new PontoInterferenciaRequestDTO();
            pontoInterferenciaRequestDTO.setAltimetria(model.getPontoInterferencia().getAltimetria());

            if (model.getPontoInterferencia().getCorpoDagua() != null) {
                CorpoDaguaRequestDTO corpoDaguaRequestDTO = new CorpoDaguaRequestDTO();
                corpoDaguaRequestDTO.setAltimetria(model.getPontoInterferencia().getCorpoDagua().getAltimetria());
                corpoDaguaRequestDTO.setCodigoOtto(model.getPontoInterferencia().getCorpoDagua().getCodigoOtto());
                corpoDaguaRequestDTO.setDominioCorpoDagua(model.getPontoInterferencia().getCorpoDagua().getDominioCorpoDagua());
                corpoDaguaRequestDTO.setExtensao(model.getPontoInterferencia().getCorpoDagua().getExtensao());
                corpoDaguaRequestDTO.setGeometry(model.getPontoInterferencia().getCorpoDagua().getGeometry());
                corpoDaguaRequestDTO.setNome(model.getPontoInterferencia().getCorpoDagua().getNome());

                if (model.getPontoInterferencia().getCorpoDagua().getPadraoQualidade() != null) {
                    PadraoQualidadeRequestDTO padraoQualidadeRequestDTO = new PadraoQualidadeRequestDTO();
                    padraoQualidadeRequestDTO.setDboLim(model.getPontoInterferencia().getCorpoDagua().getPadraoQualidade().getDboLim());
                    padraoQualidadeRequestDTO.setId(model.getPontoInterferencia().getCorpoDagua().getPadraoQualidade().getId());
                    padraoQualidadeRequestDTO.setNome(model.getPontoInterferencia().getCorpoDagua().getPadraoQualidade().getNome());

                    corpoDaguaRequestDTO.setPadraoQualidade(padraoQualidadeRequestDTO);
                }

                corpoDaguaRequestDTO.setReservaTotalExplotavel(model.getPontoInterferencia().getCorpoDagua().getReservaTotalExplotavel());
                corpoDaguaRequestDTO.setShapeFileDBF(model.getPontoInterferencia().getCorpoDagua().getShapeFileDBF());
                corpoDaguaRequestDTO.setShapeFileSHP(model.getPontoInterferencia().getCorpoDagua().getShapeFileSHP());
                corpoDaguaRequestDTO.setShapeFileSHX(model.getPontoInterferencia().getCorpoDagua().getShapeFileSHX());
                corpoDaguaRequestDTO.setTipoCorpoDagua(model.getPontoInterferencia().getCorpoDagua().getTipoCorpoDagua());
                corpoDaguaRequestDTO.setUnidadeVazao(model.getPontoInterferencia().getCorpoDagua().getUnidadeVazao());
                corpoDaguaRequestDTO.setVazao(model.getPontoInterferencia().getCorpoDagua().getVazao());
                corpoDaguaRequestDTO.setVolumeExplotavelAtual(model.getPontoInterferencia().getCorpoDagua().getVolumeExplotavelAtual());

                pontoInterferenciaRequestDTO.setCorpoDagua(corpoDaguaRequestDTO);
            }


            if (model.getPontoInterferencia() != null) {
                pontoInterferenciaRequestDTO.setDescricaoCorpoDagua(model.getPontoInterferencia().getDescricaoCorpoDagua());
                pontoInterferenciaRequestDTO.setGeometry(model.getPontoInterferencia().getGeometry());
                pontoInterferenciaRequestDTO.setLatitude(model.getPontoInterferencia().getLatitude());
                pontoInterferenciaRequestDTO.setLongitude(model.getPontoInterferencia().getLongitude());
                pontoInterferenciaRequestDTO.setMunicipioPonto(model.getPontoInterferencia().getMunicipioPonto());
                pontoInterferenciaRequestDTO.setPossuiLicensaAutorizacao(model.getPontoInterferencia().getPossuiLicensaAutorizacao());
                pontoInterferenciaRequestDTO.setProjecaoLocalizacaoPonto(model.getPontoInterferencia().getProjecaoLocalizacaoPonto());
                pontoInterferenciaRequestDTO.setReferencia(model.getPontoInterferencia().getReferencia());
                pontoInterferenciaRequestDTO.setShapeFileDBF(model.getPontoInterferencia().getShapeFileDBF());
                pontoInterferenciaRequestDTO.setShapeFileSHP(model.getPontoInterferencia().getShapeFileSHP());
                pontoInterferenciaRequestDTO.setShapeFileSHX(model.getPontoInterferencia().getShapeFileSHX());

                CorpoDaguaRequestDTO corpoDaguaRequest = new CorpoDaguaRequestDTO();
                corpoDaguaRequest.setAltimetria(model.getPontoInterferencia().getSubBacia().getAltimetria());
                corpoDaguaRequest.setCodigoOtto(model.getPontoInterferencia().getSubBacia().getCodigoOtto());
                corpoDaguaRequest.setDominioCorpoDagua(model.getPontoInterferencia().getSubBacia().getDominioCorpoDagua());
                corpoDaguaRequest.setExtensao(model.getPontoInterferencia().getSubBacia().getExtensao());
                corpoDaguaRequest.setGeometry(model.getPontoInterferencia().getSubBacia().getGeometry());
                corpoDaguaRequest.setNome(model.getPontoInterferencia().getSubBacia().getNome());

                if (model.getPontoInterferencia().getSubBacia().getPadraoQualidade() != null) {
                    PadraoQualidadeRequestDTO padraoQualidadeRequest = new PadraoQualidadeRequestDTO();
                    padraoQualidadeRequest.setDboLim(model.getPontoInterferencia().getSubBacia().getPadraoQualidade().getDboLim());
                    padraoQualidadeRequest.setId(model.getPontoInterferencia().getSubBacia().getPadraoQualidade().getId());
                    padraoQualidadeRequest.setNome(model.getPontoInterferencia().getSubBacia().getPadraoQualidade().getNome());

                    corpoDaguaRequest.setPadraoQualidade(padraoQualidadeRequest);
                }

                corpoDaguaRequest.setReservaTotalExplotavel(model.getPontoInterferencia().getSubBacia().getReservaTotalExplotavel());
                corpoDaguaRequest.setShapeFileDBF(model.getPontoInterferencia().getSubBacia().getShapeFileDBF());
                corpoDaguaRequest.setShapeFileSHP(model.getPontoInterferencia().getSubBacia().getShapeFileSHP());
                corpoDaguaRequest.setShapeFileSHX(model.getPontoInterferencia().getSubBacia().getShapeFileSHX());
                corpoDaguaRequest.setTipoCorpoDagua(model.getPontoInterferencia().getSubBacia().getTipoCorpoDagua());
                corpoDaguaRequest.setUnidadeVazao(model.getPontoInterferencia().getSubBacia().getUnidadeVazao());
                corpoDaguaRequest.setVazao(model.getPontoInterferencia().getSubBacia().getVazao());
                corpoDaguaRequest.setVolumeExplotavelAtual(model.getPontoInterferencia().getSubBacia().getVolumeExplotavelAtual());

                pontoInterferenciaRequestDTO.setSubBacia(corpoDaguaRequest);
            }

            pontoInterferenciaRequestDTO.setUsaAgua(model.getPontoInterferencia().getUsaAgua());

            declaracaoUsoRequestDTO.setPontoInterferencia(pontoInterferenciaRequestDTO);


            if (model.getRequerente() != null) {
                PessoaRequestDTO requerenteDTO = new PessoaRequestDTO();
                requerenteDTO.setCaixaPostal(model.getRequerente().getCaixaPostal());
                requerenteDTO.setCep(model.getRequerente().getCep());
                requerenteDTO.setCidade(model.getRequerente().getCidade());
                requerenteDTO.setComplemento(model.getRequerente().getComplemento());
                requerenteDTO.setDataCadastro(model.getRequerente().getDataCadastro());
                requerenteDTO.setDataRegimeEspecial(model.getRequerente().getDataRegimeEspecial());
                requerenteDTO.setEmailAlternativo(model.getRequerente().getEmailAlternativo());
                requerenteDTO.setEndereco(model.getRequerente().getEndereco());
                requerenteDTO.setEstado(model.getRequerente().getEstado());
                requerenteDTO.setFaxAlternativo(model.getRequerente().getFaxAlternativo());
                requerenteDTO.setFax(model.getRequerente().getFax());
                requerenteDTO.setMunicipio(model.getRequerente().getMunicipio());
                requerenteDTO.setNacionalidade(model.getRequerente().getNacionalidade());
                requerenteDTO.setNomePessoa(model.getRequerente().getNomePessoa());
                requerenteDTO.setNomeRazao(model.getRequerente().getNomeRazao());
                requerenteDTO.setNumeroIdentificacao(model.getRequerente().getNumeroIdentificacao());
                requerenteDTO.setPais(model.getRequerente().getPais());
                requerenteDTO.setPeriodoPagamentoRegimeEspecial(model.getRequerente().getPeriodoPagamentoRegimeEspecial());
                requerenteDTO.setPeriodoRegimeEspecial(model.getRequerente().getPeriodoRegimeEspecial());
                requerenteDTO.setPermitirVerCarRT(model.getRequerente().isPermitirVerCarRT());
                requerenteDTO.setPorte(model.getRequerente().getPorte());
                requerenteDTO.setProvincia(model.getRequerente().getProvincia());
                requerenteDTO.setStatus(model.getRequerente().getStatus());
                requerenteDTO.setStatusRegimeEspecial(model.getRequerente().getStatusRegimeEspecial());
                requerenteDTO.setTelefoneAlternativo1(model.getRequerente().getTelefoneAlternativo1());
                requerenteDTO.setTelefone(model.getRequerente().getTelefone());
                requerenteDTO.setTelefoneAlternativo2(model.getRequerente().getTelefoneAlternativo2());
                requerenteDTO.setTipo(model.getRequerente().getTipo());

                if (model.getRequerente().getUser() != null) {
                    UsuarioRequestDTO usuarioRequest = new UsuarioRequestDTO();
                    usuarioRequest.setPassword(model.getRequerente().getUser().getPassword());
                    usuarioRequest.setName(model.getRequerente().getUser().getName());

                    if (model.getRequerente().getUser().getModule() != null) {
                        ModuloRequestDTO moduloRequest = new ModuloRequestDTO();
                        moduloRequest.setSystem(model.getRequerente().getUser().getModule().getSystem());
                        moduloRequest.setName(model.getRequerente().getUser().getModule().getName());
                        moduloRequest.setDescription(model.getRequerente().getUser().getModule().getDescription());
                        moduloRequest.setCode(model.getRequerente().getUser().getModule().getCode());
                        moduloRequest.setActive(model.getRequerente().getUser().getModule().getActive());

                        usuarioRequest.setModule(moduloRequest);
                    }

                    usuarioRequest.setLogin(model.getRequerente().getUser().getLogin());
                    usuarioRequest.setGroup(model.getRequerente().getUser().getGroup());
                    usuarioRequest.setEmail(model.getRequerente().getUser().getEmail());
                    usuarioRequest.setDescription(model.getRequerente().getUser().getDescription());
                    usuarioRequest.setChangePassword(model.getRequerente().getUser().getChangePassword());
                    usuarioRequest.setBloqueado(model.getRequerente().getUser().getBloqueado());
                    usuarioRequest.setAdministrator(model.getRequerente().getUser().getAdministrator());
                    usuarioRequest.setAdministradorAplicativoFiscalizacao(model.getRequerente().getUser().getAdministradorAplicativoFiscalizacao());
                    usuarioRequest.setActive(model.getRequerente().getUser().getActive());

                    requerenteDTO.setUser(usuarioRequest);
                }

                declaracaoUsoRequestDTO.setRequerente(requerenteDTO);
            }


            if (model.getTecnicoUsoInsignificante() != null) {
                PessoaFisicaRequestDTO tecnicoUsoInsignificante = new PessoaFisicaRequestDTO();
                tecnicoUsoInsignificante.setCargo(model.getTecnicoUsoInsignificante().getCargo());
                tecnicoUsoInsignificante.setSexo(model.getTecnicoUsoInsignificante().getSexo());
                tecnicoUsoInsignificante.setRg(model.getTecnicoUsoInsignificante().getRg());

                if (model.getTecnicoUsoInsignificante().getPropriedadesTecnico() != null) {

                    PropriedadesTecnicoRequestDTO propriedadesTecnicoRequestDTO = new PropriedadesTecnicoRequestDTO();
                    propriedadesTecnicoRequestDTO.setMatricula(model.getTecnicoUsoInsignificante().getPropriedadesTecnico().getMatricula());

                    if (model.getTecnicoUsoInsignificante().getPropriedadesTecnico().getCentroInformacao() != null) {
                        CentroInformacaoRequestDTO centroInformacaoPropTec = new CentroInformacaoRequestDTO();
                        centroInformacaoPropTec.setGerente(model.getTecnicoUsoInsignificante().getPropriedadesTecnico().getCentroInformacao().getGerente());
                        centroInformacaoPropTec.setId(model.getTecnicoUsoInsignificante().getPropriedadesTecnico().getCentroInformacao().getId());
                        centroInformacaoPropTec.setNome(model.getTecnicoUsoInsignificante().getPropriedadesTecnico().getCentroInformacao().getNome());
                        centroInformacaoPropTec.setSigla(model.getTecnicoUsoInsignificante().getPropriedadesTecnico().getCentroInformacao().getSigla());
                        propriedadesTecnicoRequestDTO.setCentroInformacao(centroInformacaoPropTec);
                    }

                    tecnicoUsoInsignificante.setPropriedadesTecnico(propriedadesTecnicoRequestDTO);
                }

                tecnicoUsoInsignificante.setProfissao(model.getTecnicoUsoInsignificante().getProfissao());
                tecnicoUsoInsignificante.setPassaporte(model.getTecnicoUsoInsignificante().getPassaporte());
                tecnicoUsoInsignificante.setOrgaoEmissor(model.getTecnicoUsoInsignificante().getOrgaoEmissor());
                tecnicoUsoInsignificante.setNumeroConselhoProfissional(model.getTecnicoUsoInsignificante().getNumeroConselhoProfissional());
                tecnicoUsoInsignificante.setNome(model.getTecnicoUsoInsignificante().getNome());
                tecnicoUsoInsignificante.setNaturalidade(model.getTecnicoUsoInsignificante().getNaturalidade());
                tecnicoUsoInsignificante.setFiliacaoPai(model.getTecnicoUsoInsignificante().getFiliacaoPai());
                tecnicoUsoInsignificante.setFiliacaoMae(model.getTecnicoUsoInsignificante().getFiliacaoMae());
                tecnicoUsoInsignificante.setEstadoEmissorConselhoProfissional(model.getTecnicoUsoInsignificante().getEstadoEmissorConselhoProfissional());
                tecnicoUsoInsignificante.setEstadoCivil(model.getTecnicoUsoInsignificante().getEstadoCivil());
                tecnicoUsoInsignificante.setDataPassaporte(model.getTecnicoUsoInsignificante().getDataPassaporte());
                tecnicoUsoInsignificante.setDataNascimento(model.getTecnicoUsoInsignificante().getDataNascimento());
                tecnicoUsoInsignificante.setCpf(model.getTecnicoUsoInsignificante().getCpf());
                tecnicoUsoInsignificante.setConselhoProfissional(model.getTecnicoUsoInsignificante().getConselhoProfissional());


                if (model.getTecnicoUsoInsignificante().getConjuge() != null) {
                    PessoaFisicaConjugeRequestDTO conjuge = new PessoaFisicaConjugeRequestDTO();
                    conjuge.setCargo(model.getTecnicoUsoInsignificante().getConjuge().getCargo());
                    conjuge.setSexo(model.getTecnicoUsoInsignificante().getConjuge().getSexo());
                    conjuge.setRg(model.getTecnicoUsoInsignificante().getConjuge().getRg());
                    conjuge.setProfissao(model.getTecnicoUsoInsignificante().getConjuge().getProfissao());
                    conjuge.setPassaporte(model.getTecnicoUsoInsignificante().getConjuge().getPassaporte());
                    conjuge.setOrgaoEmissor(model.getTecnicoUsoInsignificante().getConjuge().getOrgaoEmissor());
                    conjuge.setNumeroConselhoProfissional(model.getTecnicoUsoInsignificante().getConjuge().getNumeroConselhoProfissional());
                    conjuge.setNome(model.getTecnicoUsoInsignificante().getConjuge().getNome());
                    conjuge.setNaturalidade(model.getTecnicoUsoInsignificante().getConjuge().getNaturalidade());
                    conjuge.setFiliacaoPai(model.getTecnicoUsoInsignificante().getConjuge().getFiliacaoPai());
                    conjuge.setFiliacaoMae(model.getTecnicoUsoInsignificante().getConjuge().getFiliacaoMae());
                    conjuge.setEstadoEmissorConselhoProfissional(model.getTecnicoUsoInsignificante().getConjuge().getEstadoEmissorConselhoProfissional());
                    conjuge.setEstadoCivil(model.getTecnicoUsoInsignificante().getConjuge().getEstadoCivil());
                    conjuge.setDataPassaporte(model.getTecnicoUsoInsignificante().getConjuge().getDataPassaporte());
                    conjuge.setDataNascimento(model.getTecnicoUsoInsignificante().getConjuge().getDataNascimento());
                    conjuge.setCpf(model.getTecnicoUsoInsignificante().getConjuge().getCpf());
                    conjuge.setConselhoProfissional(model.getTecnicoUsoInsignificante().getConjuge().getConselhoProfissional());
                    tecnicoUsoInsignificante.setConjuge(conjuge);
                }

                declaracaoUsoRequestDTO.setTecnicoUsoInsignificante(tecnicoUsoInsignificante);
            }


            CeurhServiceClientImp ceurhServiceClient = new CeurhServiceClientImp();
            //BlockchainResponseDTO response = ceurhServiceClient.registrarBlockchain(declaracaoUsoRequestDTO, desconectar);

            BlockchainMiltecResponseDTO responseMiltec = ceurhServiceClient.registrarBlockchainMiltec(declaracaoUsoRequestDTO);

            return responseMiltec;
        } catch (Exception e) {
            throw new SGIException("Não foi possível registrar blockchain: " + e.getMessage(), SGIException.Level.ERROR);
        }
    }


    private void enviaEmailConclusaoDURH(DeclaracaoUso model) throws FalhaEnvioEmailException {
        try {
            if (model.getRequerente() == null) {
                throw new SGIErrorException("Pessoa não encontrada!");
            }

            if (model.getRequerente().getEmail() == null || model.getRequerente().getEmail().isEmpty()) {
                logger.error("E-mail não encontrado!");
                return;
            }
            MailSenderUtil mail = new MailSenderUtil("", "");

            String messageTemplate = mail.templateFromFile("public/email/declaracaouso/conclusaoDURH.html");

            Map<String, Object> map = new HashMap<>();
            map.put("DURH.NOMEPESSOA", model.getRequerente().getNomePessoa());
            map.put("DURH.NUMEROIDENTIFICACAO", model.getRequerente().getNumeroIdentificacao());
            map.put("DURH.NUMERO", model.getNumero());
            map.put("SERVER.HOST", mail.getHostName());

            // Prepara o texto e template do e-mail
            String messageBody = XMail.transformMailTemplate(messageTemplate, map);

            mail.addEmail(model.getRequerente().getEmail());
            mail.setSubject("ÓRGÃO AMBIENTAL - DURH");
            mail.setMessage(messageBody);
            mail.send();
        } catch (Exception e) {
            e.printStackTrace();
            throw new FalhaEnvioEmailException(
                    "Não foi possível enviar o e-mail de confirmação. Favor contactar o administrador do sistema.");
        }

    }

    private void enviaEmailCorpoDagua(DeclaracaoUso model) throws FalhaEnvioEmailException {
        try {

            MailSenderUtil mail = new MailSenderUtil("", "");

            String messageTemplate = mail.templateFromFile("public/email/declaracaouso/corpodaguadurh.html");

            Map<String, Object> map = new HashMap<>();
            map.put("DURH.NOMEPESSOA", model.getRequerente().getNomePessoa());
            map.put("DURH.NUMEROIDENTIFICACAO", model.getRequerente().getNumeroIdentificacao());
            map.put("DURH.NUMERO", model.getNumero());
            map.put("SERVER.HOST", mail.getHostName());

            // Prepara o texto e template do e-mail
            String messageBody = XMail.transformMailTemplate(messageTemplate, map);

            mail.addEmail(XContext.VariableModule.getVariableByName("EMAIL.GRH.DOCUMENTO.DURH"));
            mail.setSubject("ÓRGÃO AMBIENTAL - DURH");
            mail.setMessage(messageBody);
            mail.send();
        } catch (Exception e) {
            e.printStackTrace();
            throw new FalhaEnvioEmailException(
                    "Não foi possível enviar o e-mail de confirmação. Favor contactar o administrador do sistema.");
        }

    }

    @Override
    @Audited
    public void outorgarDeclaracaoUso(DeclaracaoUso model) throws SGIException {
        model.setSituacao(SituacaoDeclaracaoUso.SUJEITA_A_OUTORGA);
        dao.update(model);

        //registra blockchain validação
        BlockchainMiltecResponseDTO response = registraBlockchain(model, true);

        if ((response.getHTTPStatus() != 200) && (response.getHTTPStatus() !=201)) {
            throw new SGIException("Erro ao registrar blockchain, declaração outorgavel: "+response.getMessage(), SGIException.Level.ERROR);
        }
    }

    @Override
    @Audited
    public void validarDeclaracaoUso(DeclaracaoUso model, PessoaFisica sessionTecnico) throws SGIException {


        if (!EnumSet.of(SituacaoDeclaracaoUso.ENVIADA, SituacaoDeclaracaoUso.SUJEITA_A_OUTORGA).contains(model.getSituacao())) {
            throw new SGIErrorException("Só é possível validar declarações de uso com status Enviada ou Sujeita a Outorga.");
        }

        // verifica se tem alguma pendencia aberta
        List<Pendencia> pendencias = pendenciaBO.findAllByDeclaracaoUsoId(model.getId());
        if (pendencias.size() > 0) {
            boolean valido = true;
            for (Pendencia obj : pendencias) {
                if (obj.getSituacao().equals(SituacaoPendencia.ABERTA)) {
                    valido = false;
                }
            }
            if (!valido)
                throw new SGIErrorException("Não foi possível validar a declaração pois a mesma possui pendências em aberto");
        }

        model.setDataValidacao(new Date());
        if (!SituacaoDeclaracaoUso.SUJEITA_A_OUTORGA.equals(model.getSituacao())) {
            model.setSituacao(SituacaoDeclaracaoUso.VALIDADA);
        }
        model.setTecnicoAtualizacao(sessionTecnico);
        dao.update(model);

        try {
            if(!SituacaoDeclaracaoUso.SUJEITA_A_OUTORGA.equals(model.getSituacao())) {
                pontoInterferenciaBO.ativarDesativarPontoInterferencia(model.getPontoInterferencia(), true);

                if (model.getDeclaracaoAntecessora() != null) {
                    DeclaracaoUso declaracaoRetificada = model.getDeclaracaoAntecessora();
                    if (declaracaoRetificada.getPontoInterferencia() != null && declaracaoRetificada.getPontoInterferencia().getGeometry() != null) {
                        pontoInterferenciaBO.ativarDesativarPontoInterferencia(declaracaoRetificada.getPontoInterferencia(), false);
                    }
                }
            }
        } catch (Exception e) {
            logger.error(e);
            throw new SGIErrorException("Erro ao atualizar dados georreferenciados.");
        }

        //registra blockchain validação
        BlockchainMiltecResponseDTO response = registraBlockchain(model, true);

        if ((response.getHTTPStatus() != 200) && (response.getHTTPStatus() != 201)) {
            throw new SGIException("Erro ao registrar blockchain na validação da declaração: "+response.getMessage(), SGIException.Level.ERROR);
        }
    }

    @Override
    @Audited
    public void recusarDeclaracaoUso(DeclaracaoUso model, PessoaFisica sessionTecnico) throws SGIException {

        // busca todas as pendencias que estao em situacao Aberta
        List<Pendencia> pendencias = pendenciaBO.findAllAbertasByDeclaracaoUsoId(model.getId());

        // caso nao haja nenhuma pendencia aberta, não permitir recusar a declaração
        if (pendencias.size() == 0)
            throw new SGIErrorException("Não foi possível recusar pois a declaração não possui pendências em aberto");

        model.setDataValidacao(new Date());
        model.setSituacao(SituacaoDeclaracaoUso.PENDENTE);
        model.setTecnicoAtualizacao(sessionTecnico);
        dao.update(model);

        //registra blockchain da recusa da declaração
        BlockchainMiltecResponseDTO response = registraBlockchain(model, true);

        if ((response.getHTTPStatus() != 200) && (response.getHTTPStatus() != 201)) {
            throw new SGIException("Erro ao registrar blockchain na recusa da declaração: "+response.getMessage(), SGIException.Level.ERROR);
        }
    }

    private String geraNumeroDeclaracaoUso(DeclaracaoUso model) throws SGIException {
        return "DURH" + sequenciaBO.getNextValue("DeclaracaoUso.numero", '0', 6);
    }

    /* (non-Javadoc)
     * @see br.gov.ms.imasul.siriema.bo.IDeclaracaoUsoBO#duplicateDeclaracaoUso(br.gov.ms.imasul.siriema.entity.DeclaracaoUso)
     */
    @Override
    public DeclaracaoUso duplicateDeclaracaoUso(DeclaracaoUso declaracaoUso) throws SGIException {
        if (declaracaoUso != null) {
            declaracaoUso.setId(null);
            declaracaoUso.setNumero(null);
//			duplicação do ponto de interferencia associado a declaração de uso que será duplicada
            if (declaracaoUso.getPontoInterferencia() != null) {
                PontoInterferencia newPontoInterferencia = dao.duplicate(declaracaoUso.getPontoInterferencia());
                newPontoInterferencia.setGeometry(null);
                declaracaoUso.setPontoInterferencia(newPontoInterferencia);
            }
//			duplicação da finalidade de uso associada a declaração de uso que será duplicada
            if (declaracaoUso.getFinalidadeUso() != null) {
                if (declaracaoUso.getFinalidadeUso() instanceof Irrigacao) {
                    Irrigacao irrigacao = (Irrigacao) declaracaoUso.getFinalidadeUso();
                    irrigacao = duplicaDadosDeclaracaoUsoTipoIrrigacao(irrigacao);
                    declaracaoUso.setFinalidadeUso(irrigacao);
                }
                FinalidadeUso newFinalidadeUso = dao.duplicate(declaracaoUso.getFinalidadeUso());
                declaracaoUso.setFinalidadeUso(newFinalidadeUso);

            }

            DeclaracaoUso novaDeclaracaoUso = dao.duplicate(declaracaoUso);

//			duplicação dos empreendimentos associados a declaração de uso que será duplicada
            if (declaracaoUso.getDeclaracaoUsoEmpreendimentos() != null) {
                for (DeclaracaoUsoEmpreendimento due : declaracaoUso.getDeclaracaoUsoEmpreendimentos()) {
                    dao.duplicate(due);
                }
            }

            if (declaracaoUso.getConfiguracaoVazaoCaptacoes() != null) {
                for (ConfiguracaoVazaoCaptacao cvc : declaracaoUso.getConfiguracaoVazaoCaptacoes()) {
                    dao.duplicate(cvc);
                }
            }

            if (dao.isPersistent(novaDeclaracaoUso)) {
                save(novaDeclaracaoUso);
                return novaDeclaracaoUso;
            } else {
                throw new SGIException("Erro ao copiar a declaração de uso: " + declaracaoUso.getNumero(), Level.ERROR);
            }
        } else {
            throw new SGIException("Entidade declaração de uso obrigatória!", Level.ERROR);
        }
    }

    public Irrigacao duplicaDadosDeclaracaoUsoTipoIrrigacao(Irrigacao irrigacao) throws SGIException {
        for (IrrigacaoSistemasIrrigacao isi : irrigacao.getIrrigacaoSistemasIrrigacoes()) {
            SistemaIrrigacao newSistema = dao.duplicate(isi.getSistemaIrrigacao());
            isi.setSistemaIrrigacao(newSistema);
        }
        return irrigacao;
    }


    @Override
    public List<DeclaracaoUso> findFiltered(Class<DeclaracaoUso> clazz, Integer startingAt, Integer maxPerPage, Map<String, Object> filters, String order, String... orderBy) throws ClassNotFoundException {
        try {
            List<Integer> pontosCorpoDagua = new ArrayList<Integer>();
            List<Integer> pontosCoordenada = new ArrayList<Integer>();

            String sql = "Select obj from DeclaracaoUso obj Where obj.situacao != br.gov.ms.imasul.siriema.domain.SituacaoDeclaracaoUso.INCOMPLETA ";

            /**
             *  Itera o HashMap para a criação do sql com as cláusulas de filtro.
             */
            sql += getSqlFiltered(filters, pontosCorpoDagua, pontosCoordenada);

            if (orderBy.length > 0) {
                sql += " Order By";

                for (int i = 0; i < orderBy.length; i++) {
                    sql += " obj." + orderBy[i] + " " + order;
                    if (i < orderBy.length - 1) {
                        sql += ",";
                    }
                }
            }

            TypedQuery<DeclaracaoUso> query = dao.createQuery(sql, DeclaracaoUso.class, new DefaultPaging(startingAt, maxPerPage));

            /**
             *  Itera o HashMap para a definição dos parâmetros.
             */
            List<DeclaracaoUso> declaracoes = new ArrayList<>();

            if (pontosCorpoDagua.size() > 2000) {
                int index = 0;
                int fim = 0;
                do {
                    if (fim + 2000 > pontosCorpoDagua.size()) {
                        fim = pontosCorpoDagua.size();
                    } else {
                        fim += 2000;
                    }
                    setParameterFiltered(filters, pontosCorpoDagua.subList(index, fim), pontosCoordenada, query);
                    declaracoes.addAll(query.getResultList());
                    index = fim;
                } while (fim < pontosCorpoDagua.size());

            } else {
                setParameterFiltered(filters, pontosCorpoDagua, pontosCoordenada, query);
                declaracoes.addAll(query.getResultList());
            }
            return declaracoes;

        } catch (SGIException e) {
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public Long getRowCountFiltered(Map<String, Object> filters, Class<DeclaracaoUso> clazz) throws ClassNotFoundException {
        try {
            List<Integer> pontosCorpoDagua = new ArrayList<Integer>();
            List<Integer> pontosCoordenada = new ArrayList<Integer>();

            String sql = "Select count(obj) from DeclaracaoUso obj Where obj.situacao != br.gov.ms.imasul.siriema.domain.SituacaoDeclaracaoUso.INCOMPLETA ";
            sql += getSqlFiltered(filters, pontosCorpoDagua, pontosCoordenada);

            Query query = dao.createQuery(sql);

            Long count = 0l;

            if (pontosCorpoDagua.size() > 2000) {
                int index = 0;
                int fim = 0;
                do {
                    if (fim + 2000 > pontosCorpoDagua.size()) {
                        fim = pontosCorpoDagua.size();
                    } else {
                        fim += 2000;
                    }
                    setParameterFiltered(filters, pontosCorpoDagua.subList(index, fim), pontosCoordenada, query);
                    count += (Long) query.getSingleResult();
                    index = fim;
                } while (fim < pontosCorpoDagua.size());

            } else {
                setParameterFiltered(filters, pontosCorpoDagua, pontosCoordenada, query);
                count = (Long) query.getSingleResult();
            }

            return count;

        } catch (SGIException e) {
            logger.error(e);
        }
        return null;
    }

    private String getSqlFiltered(Map<String, Object> filters, List<Integer> pontosCorpoDagua, List<Integer> pontosCoordenada) {
        String sql = "";
        for (Map.Entry<String, Object> filter : filters.entrySet()) {
            if (filter.getValue() != null) {
                if (filter.getKey().equals("numero")) {
                    sql += " AND obj.numero LIKE :numero";

                } else if (filter.getKey().equals("aquifero")) {
                    sql += " AND obj.pontoInterferencia.corpoDagua = :aquifero";

                } else if (filter.getKey().equals("altimetriaInicio")) {
                    sql += " AND obj.pontoInterferencia.altimetria >= :altimetriaInicio";

                } else if (filter.getKey().equals("altimetriaFim")) {
                    sql += " AND obj.pontoInterferencia.altimetria <= :altimetriaFim";

                } else if (filter.getKey().equals("dataCriacaoInicio")) {
                    sql += " AND obj.dataCriacao >= :dataCriacaoInicio";

                } else if (filter.getKey().equals("dataCriacaoFim")) {
                    sql += " AND obj.dataCriacao <= :dataCriacaoFim";

                } else if (filter.getKey().equals("dataEnvioInicio")) {
                    sql += " AND obj.dataEnvio >= :dataEnvioInicio";

                } else if (filter.getKey().equals("dataEnvioFim")) {
                    sql += " AND obj.dataEnvio <= :dataEnvioFim";

                } else if (filter.getKey().equals("dataValidacaoInicio")) {
                    sql += " AND obj.dataValidacao >= :dataValidacaoInicio";

                } else if (filter.getKey().equals("dataValidacaoFim")) {
                    sql += " AND obj.dataValidacao <= :dataValidacaoFim";

                } else if (filter.getKey().equals("tecnicoAtualizacao")) {
                    sql += " AND obj.tecnicoAtualizacao.nome LIKE  :tecnicoAtualizacao";

                } else if (filter.getKey().equals("corpoDaguaPonto")) {
                    pontosCorpoDagua.addAll(getPontosPorCorpoDagua((CorpoDagua) filter.getValue()));
                    if (pontosCorpoDagua.size() > 0) {
                        sql += " AND obj.pontoInterferencia.geometry IN :corpoDaguaPonto";
                    } else {
                        sql += " AND obj.pontoInterferencia.geometry = :corpoDaguaPonto";
                    }

                } else if (filter.getKey().equals("coordenadaPonto")) {
                    Integer[] pontos = geoUtil.pesquisaPontosPorCoordenada((CoordenadaDMS) filter.getValue());
                    if (pontos != null) {
                        pontosCoordenada.addAll(Arrays.asList(pontos));
                    }
                    if (pontosCoordenada.size() > 0) {
                        sql += " AND obj.pontoInterferencia.geometry IN :coordenadaPonto";
                    } else {
                        sql += " AND obj.pontoInterferencia.geometry = :coordenadaPonto";
                    }
                } else if (filter.getKey().equals("existeDocumento")) {
                    boolean b = Boolean.parseBoolean(String.valueOf(filter.getValue()));
                    if (b == true) {
                        sql += " AND EXISTS(SELECT ddu FROM DocumentoDeclaracaoUso ddu WHERE ddu.declaracaoUso = obj )";
                    } else {
                        sql += " AND NOT EXISTS(SELECT ddu  FROM DocumentoDeclaracaoUso ddu WHERE ddu.declaracaoUso = obj)";
                    }
                } else {
                    sql += " AND obj." + filter.getKey() + " = :" + filter.getKey().replace(".", "");
                }
            }
        }
        return sql;
    }

    private void setParameterFiltered(Map<String, Object> filters, List<Integer> pontosCorpoDagua, List<Integer> pontosCoordenada, Query query) {
        for (Map.Entry<String, Object> filter : filters.entrySet()) {
            if (filter.getValue() != null && filter.getValue() != "") {
                if (filter.getKey().equals("numero")) {
                    query.setParameter("numero", "%" + filter.getValue() + "%");

                } else if (filter.getKey().equals("tecnicoAtualizacao")) {
                    query.setParameter("tecnicoAtualizacao", "%" + filter.getValue() + "%");
                } else if (filter.getKey().equals("corpoDaguaPonto")) {
                    if (pontosCorpoDagua.size() > 0) {
                        query.setParameter("corpoDaguaPonto", pontosCorpoDagua);
                    } else {
                        query.setParameter("corpoDaguaPonto", 0);
                    }

                } else if (filter.getKey().equals("coordenadaPonto")) {
                    if (pontosCoordenada.size() > 0) {
                        query.setParameter("coordenadaPonto", pontosCoordenada);
                    } else {
                        query.setParameter("coordenadaPonto", 0);
                    }

                } else if (filter.getKey().equals("dataCriacaoFim")) {
                    query.setParameter("dataCriacaoFim", DateUtil.add(DateUtil.add((Date) filters.get("dataCriacaoFim"), 23, Calendar.HOUR), 59, Calendar.MINUTE));
                } else if (filter.getKey().equals("dataEnvioFim")) {
                    query.setParameter("dataEnvioFim", DateUtil.add(DateUtil.add((Date) filters.get("dataEnvioFim"), 23, Calendar.HOUR), 59, Calendar.MINUTE));
                } else if (filter.getKey().equals("dataValidacaoFim")) {
                    query.setParameter("dataValidacaoFim", DateUtil.add(DateUtil.add((Date) filters.get("dataValidacaoFim"), 23, Calendar.HOUR), 59, Calendar.MINUTE));
                } else if (filter.getKey().equals("existeDocumento")) {

                } else {
                    query.setParameter(filter.getKey().replace(".", ""), filter.getValue());
                }
            }
        }
    }

    private List<Integer> getPontosPorCorpoDagua(CorpoDagua corpoDagua) {
        List<CorpoDagua> listCorposDagua = new ArrayList<CorpoDagua>();
        listCorposDagua.add(corpoDagua);

        TipoCorpoDagua tipo = corpoDagua.getTipoCorpoDagua();
        Integer margemErro;
        if (tipoCorpoDaguaBO.findTiposCorposDaguaBySlugs(Arrays.asList("bacia", "subbacia", "aquifero")).contains(tipo)) {
            margemErro = 0;
        } else {
            margemErro = 1000;
            if (tipoCorpoDaguaBO.findBySlug("rio").equals(tipo)) {
                listCorposDagua.addAll(corpoDaguaBO.getNodes(corpoDagua.getId()));
            }
        }

        Integer[] arrayCorposDagua = new Integer[listCorposDagua.size()];
        for (int i = 0; i < arrayCorposDagua.length; i++) {
            arrayCorposDagua[i] = listCorposDagua.get(i).getId();
        }

        return geoUtil.pesquisaPontosPorCorposDagua(arrayCorposDagua, margemErro);
    }

    @Override
    @Audited
    public DeclaracaoUso retificarDeclaracaoUso(Integer idDeclaracaoUsoAntecessora, DeclaracaoUso declaracaoUso) throws SGIException {
        try {
            if (this.findAllDeclaracoesGeradas(declaracaoUso) == null) {
                duplicateDeclaracaoUso(declaracaoUso);
                declaracaoUso.setDeclaracaoAntecessora(dao.findById(DeclaracaoUso.class, idDeclaracaoUsoAntecessora));
                declaracaoUso.setSituacao(SituacaoDeclaracaoUso.INCOMPLETA);
                declaracaoUso.setDataCriacao(new Date());
                save(declaracaoUso);
                return declaracaoUso;
            } else {
                throw new SGIException("Esta declaração de uso já possui uma retificação!", Level.INFO);
            }
        } catch (SGIException e) {
            throw new SGIException("Não foi possível retificar a declaração de uso. " + e.getMessage(), Level.ERROR);
        }
    }

    @SuppressWarnings("rawtypes")
    @Override
    @Audited
    public Map<String, Object> imprimeCertificadoDeclaracaoUso(String caminhoRelatorio, DeclaracaoUso model) throws JRException {
//		ReportUtil reportUtil = new ReportUtil();
        Boolean renderedRegime = true;
        Boolean isLancamento = false;

        Map<String, Object> params = new HashMap<String, Object>();
        try {

            //Carrega as listas de valores de Finalidade de uso no relatório.
            List listaValoresFinalidade = null;

            if (model.getFinalidadeUso() instanceof Aquicultura) {
                listaValoresFinalidade = dao.<AquiculturaCultura>runNamedQuery("AquiculturaCultura.findAllByAquicultura").setParam("aquicultura", model.getFinalidadeUso()).getResultList();
            } else if (model.getFinalidadeUso() instanceof AbastecimentoPublico) {
                listaValoresFinalidade = dao.<AbastecimentoPublicoMunicipio>runNamedQuery("AbastecimentoPublicoMunicipio.findAllByAbastecimentoPublico").setParam("abastecimentoPublico", model.getFinalidadeUso()).getResultList();
            } else if (model.getFinalidadeUso() instanceof ConsumoHumano) {
                listaValoresFinalidade = dao.<PopulacaoAtendida>runNamedQuery("PopulacaoAtendida.findAllByConsumoHumano").setParam("consumoHumano", model.getFinalidadeUso()).getResultList();
            } else if (model.getFinalidadeUso() instanceof DessedentacaoAnimal) {
                listaValoresFinalidade = dao.<DessedentacaoAnimalTipoEspecie>runNamedQuery("DessedentacaoAnimalTipoEspecie.findAllByDessedentacaoAnimal").setParam("dessedentacaoAnimal", model.getFinalidadeUso()).getResultList();
            } else if (model.getFinalidadeUso() instanceof Hidreletrica) {
                listaValoresFinalidade = dao.<PrevisaoGeracaoHidreletrica>runNamedQuery("PrevisaoGeracaoHidreletrica.findAllByHidreletrica").setParam("hidreletrica", model.getFinalidadeUso()).getResultList();
            } else if (model.getFinalidadeUso() instanceof Termeletrica) {
                listaValoresFinalidade = dao.<PrevisaoGeracaoTermeletrica>runNamedQuery("PrevisaoGeracaoTermeletrica.findAllByTermeletrica").setParam("termeletrica", model.getFinalidadeUso()).getResultList();
            } else if (model.getFinalidadeUso() instanceof Industria) {
                listaValoresFinalidade = dao.<IndustriaProdutoUnidade>runNamedQuery("IndustriaProdutoUnidade.findAllByIndustria").setParam("industria", model.getFinalidadeUso()).getResultList();
            } else if (model.getFinalidadeUso() instanceof InfraEstrutura) {
                listaValoresFinalidade = dao.<InfraEstruturaTipoIntervencao>runNamedQuery("InfraEstruturaTipoIntervencao.findAllByInfraEstrutura").setParam("infraEstrutura", model.getFinalidadeUso()).getResultList();
            } else if (model.getFinalidadeUso() instanceof Irrigacao) {
                listaValoresFinalidade = irrigacaoBO.getSistemaIrrigacoes((Irrigacao) model.getFinalidadeUso());
            } else if (model.getFinalidadeUso() instanceof Mineracao) {
                listaValoresFinalidade = dao.<MineracaoSubstanciaMineral>runNamedQuery("MineracaoSubstanciaMineral.findAllByMineracao").setParam("mineracao", model.getFinalidadeUso()).getResultList();
            }

            if (listaValoresFinalidade != null) {
                params.put("listaValoresFinalidade", listaValoresFinalidade);
            }

            if (model.getDeclaracaoUsoEmpreendimentos() != null) {
                params.put("listaDeclaracaoUsoEmpreendimentos", model.getDeclaracaoUsoEmpreendimentos());
            }

            if (model.getTipoPontoInterferencia() == TipoPontoInterferencia.BARRAMENTO
                    || model.getTipoPontoInterferencia() == TipoPontoInterferencia.OUTROSUSOS) {
                renderedRegime = false;
            }

            if (model.getTipoPontoInterferencia() == TipoPontoInterferencia.LANCAMENTOTRANSPORTEEDISPOSICAOFINALDEEFLUENTES) {
                isLancamento = true;
            }

            params.put("isLancamento", isLancamento);
            params.put("renderedRegime", renderedRegime);
            params.put("id", model.getId());
        } catch (Exception e) {
            e.printStackTrace();
        }

        return params;
    }


    @Override
    public DeclaracaoUso duplicarDeclaracaoUso(DeclaracaoUso declaracaoUso) throws SGIException {
        duplicateDeclaracaoUso(declaracaoUso);
        declaracaoUso.setSituacao(SituacaoDeclaracaoUso.INCOMPLETA);
        declaracaoUso.setDataCriacao(new Date());
        save(declaracaoUso);
        return declaracaoUso;
    }

    @Override
    public DeclaracaoUso findAllDeclaracoesGeradas(DeclaracaoUso model) throws SGIException {
        if (model != null) {
            try {
                return dao.<DeclaracaoUso>runNamedQuery("DeclaracaoUso.findAllDeclaracoesGeradas").setParam("antecessora", model).getSingleResult();
            } catch (SGIException e) {
                throw new SGIException("Falha na consulta de declarações geradas.", Level.INFO);
            }

        } else {
            throw new SGIException("Declaração de Uso obrigatória!", Level.INFO);
        }
    }


    @Override
    @Audited
    public void delete(DeclaracaoUso model) throws SGIException {
        if (SituacaoDeclaracaoUso.INCOMPLETA.equals(model.getSituacao())) {
            model.getConfiguracaoVazaoCaptacoes().clear();
            deleteAllConfiguracaoVazaoCaptacao(model);
            PontoInterferencia ponto = model.getPontoInterferencia();
            dao.deleteCollection(model, Pendencia.class);
            dao.delete(model);
            pontoInterferenciaBO.delete(ponto);
        } else {
            throw new SGIException("Declaração de Uso com situação diferente de Incompleta não pode ser excluída.", Level.ERROR);
        }
    }

    @Override
    public List<DeclaracaoUso> findByPontosInterferencia(List<Integer> pontos) throws SGIException {
        if (pontos != null) {
            try {
                String sql = "SELECT a FROM DeclaracaoUso a, PontoInterferencia b WHERE (a.pontoInterferencia = b) AND b.geometry IN (";
                for (Integer i = 0; i < pontos.size(); i++) {
                    if (i > 0)
                        sql += ",";
                    sql += pontos.get(i);
                }
                sql += ")";
                BaseQuery<DeclaracaoUso> query = dao.<DeclaracaoUso>runQuery(sql);
                return query.getResultList();
            } catch (SGIException e) {
                throw new SGIException("Falha na consulta de declarações.", Level.INFO);
            }

        } else {
            return null;
        }
    }

    public List<DeclaracaoUso> findByRequerente(Integer[] pontos, Pessoa requerente) throws SGIException {
        if (pontos != null) {
            try {
                String sql = "SELECT a FROM DeclaracaoUso a, PontoInterferencia b WHERE a.requerente = :requerente AND a.pontoInterferencia = b AND b.corpoDagua IN (";
                for (Integer i = 0; i < pontos.length; i++) {
                    if (i > 0)
                        sql += ",";
                    sql += pontos[i];
                }
                sql += ")";
                BaseQuery<DeclaracaoUso> query = dao.<DeclaracaoUso>runQuery(sql);
                query.setParam("requerente", requerente);
                return query.getResultList();
            } catch (SGIException e) {
                throw new SGIException("Falha na consulta de declarações.", Level.INFO);
            }
        } else {
            return null;
        }
    }

    public List<DeclaracaoUso> findByPontosInterferencia(DeclaracaoUso model, Integer[] pontos) throws SGIException {
        if (pontos != null) {
            try {
                String sql = "SELECT a FROM DeclaracaoUso a, PontoInterferencia b WHERE (a.pontoInterferencia = b) AND b.geometry IN (";
                for (Integer i = 0; i < pontos.length; i++) {
                    if (i > 0)
                        sql += ",";
                    sql += pontos[i];
                }
                sql += ") And a.situacao IN :situacao and a.tipoPontoInterferencia = :tipoPontoInterferencia";
                BaseQuery<DeclaracaoUso> query = dao.<DeclaracaoUso>runQuery(sql);
                query.setParam("tipoPontoInterferencia", model.getTipoPontoInterferencia());
                query.setParam("situacao", EnumSet.of(SituacaoDeclaracaoUso.ENVIADA, SituacaoDeclaracaoUso.PENDENTE, SituacaoDeclaracaoUso.VALIDADA, SituacaoDeclaracaoUso.SUJEITA_A_OUTORGA));
                return query.getResultList();
            } catch (SGIException e) {
                throw new SGIException("Falha na consulta de declarações.", Level.INFO);
            }

        } else {
            return null;
        }
    }

//	TRATAMENTO DE DeclaracaoUsoEmpreendimento

    /**
     *
     */
    @Override
    public List<DeclaracaoUsoEmpreendimento> getDeclaracaoUsoEmpreendimentos(DeclaracaoUso model) throws SGIException {
        try {
            return dao.<DeclaracaoUsoEmpreendimento>runNamedQuery("DeclaracaoUsoEmpreendimento.findAllByDeclaracaoUso")
                    .setParam("declaracaoUso", model).getResultList();
        } catch (Exception e) {
            throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
        }
    }

    /**
     *
     */
    @Override
    public List<Empreendimento> getEmpreendimentos(DeclaracaoUso model) throws SGIException {
        try {
            List<Empreendimento> pairs = new ArrayList<Empreendimento>();
            for (DeclaracaoUsoEmpreendimento item : getDeclaracaoUsoEmpreendimentos(model)) {
                pairs.add(item.getEmpreendimento());
            }
            return pairs;
        } catch (Exception e) {
            throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
        }
    }

    /**
     *
     */
    private void deleteDeclaracaoUsoEmpreendimentos(DeclaracaoUso model) throws SGIException {
        try {
            dao.deleteCollection(model, DeclaracaoUsoEmpreendimento.class);
        } catch (Exception e) {
            throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
        }
        model.getDeclaracaoUsoEmpreendimentos().clear();
    }

    /**
     *
     */
    private void insertDeclaracaoUsoEmpreendimentos(DeclaracaoUso model, List<DeclaracaoUsoEmpreendimento> list) throws SGIException {
        deleteDeclaracaoUsoEmpreendimentos(model);

        for (DeclaracaoUsoEmpreendimento item : list) {
            item.setDeclaracaoUso(model);
            if (!model.getDeclaracaoUsoEmpreendimentos().contains(item)) {
                model.getDeclaracaoUsoEmpreendimentos().add(item);
            }
        }
    }

    @Override
    @Audited
    public DeclaracaoUso save(DeclaracaoUso model) throws SGIException {
        try {

            if (model.getFinalidadeUso() != null) {
                finalidadeUsoBO.save(model.getFinalidadeUso());
            }

            pontoInterferenciaBO.save(model.getPontoInterferencia());

            model = super.save(model);

            if (model.getNumero() == null) {
                model.setNumero(this.geraNumeroDeclaracaoUso(model));
            }

        } catch (Exception e) {
            throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
        }
        return model;
    }

    @Override
    @Audited
    public DeclaracaoUso save(DeclaracaoUso model,
                              List<DeclaracaoUsoEmpreendimento> listDeclaracaoUsoEmpreendimentos) throws SGIException {
        try {

            model = super.save(model);
            insertDeclaracaoUsoEmpreendimentos(model, listDeclaracaoUsoEmpreendimentos);

            return model;
        } catch (Exception e) {
            throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
        }
    }


    @Override
    public DeclaracaoUso saveDeclaracaoVazaoCaptacao(DeclaracaoUso model, List<ConfiguracaoVazaoCaptacao> configuracoesVazaoCaptacao)
            throws SGIException {
        try {

            model.getConfiguracaoVazaoCaptacoes().clear();
            deleteAllConfiguracaoVazaoCaptacao(model);

            ObjectUtil.deepResetIDList(configuracoesVazaoCaptacao);

            //Salva as novas Configuracoes Vazao Captacao.
            configuracoesVazaoCaptacao = configuracaoVazaoCaptacaoBO.save(configuracoesVazaoCaptacao);

            return model;
        } catch (Exception e) {
            throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
        }
    }

    private void deleteAllConfiguracaoVazaoCaptacao(DeclaracaoUso model) {
        List<ConfiguracaoVazaoCaptacao> list = this.getConfiguracaoVazaoCaptacoes(model);

        //Deleta todas as ConfiguracoesVazaoCaptacaoMesesAnos
        configuracaoVazaoCaptacaoBO.deleteConfiguracaoVazaoCaptacaoMesesAnos(list);

        //Deleta todas as ConfiguracoesVazaoCaptacao
        dao.deleteFromList(list);
    }

    /**
     *
     */
    @Override
    public List<ConfiguracaoVazaoCaptacao> getConfiguracaoVazaoCaptacoes(DeclaracaoUso model) throws SGIException {
        try {
            return dao.<ConfiguracaoVazaoCaptacao>runNamedQuery("ConfiguracaoVazaoCaptacao.findAllByDeclaracaoUso")
                    .setParam("declaracaoUso", model).getResultList();
        } catch (Exception e) {
            e.printStackTrace();
            throw new SGIErrorException(e.getMessage());
        }
    }

    private void processaSujeitaOutorga(DeclaracaoUso model) throws SGIException {
        try {
            LimiteVazaoAcumulacao limite = findLimiteVazaoAcumulacao(model);
            boolean passivelOutorga = false;

            if (limite == null) {
                validaDURHOutorgadaInsignificante(model);
                model.setSituacao(SituacaoDeclaracaoUso.ENVIADA);
                return;
            }

            List<DeclaracaoUso> declaracoes = findAllByRequerenteAndCorpoDaguaAndLimite(model, limite);

            //Retira do cálculo a declaração que acabou de ser retificada.
            if (model.getDeclaracaoAntecessora() != null) {
                if (declaracoes.contains(model.getDeclaracaoAntecessora())) {
                    declaracoes.remove(model.getDeclaracaoAntecessora());
                }
            }

            if (!declaracoes.contains(model)) {
                declaracoes.add(model);
            }
            List<ConfiguracaoVazaoCaptacao> configuracoesMaximas = getAllMaxConfiguracaoVazaoCaptacaoByManyDeclaracoes(declaracoes);
            Double somaVazao = 0.0, somaRegime = 0.0;

            // verifica se a captacaosubterranea é passivel de outorga
            passivelOutorga = isCaptacaoSubterraneaPassivelOutorga(model, passivelOutorga);


            if (EnumSet.of(TipoPontoInterferencia.CAPTACAOSUPERFICIAL, TipoPontoInterferencia.LANCAMENTOTRANSPORTEEDISPOSICAOFINALDEEFLUENTES).contains(model.getTipoPontoInterferencia())) {
                somaVazao = getSomaVazaoCaptacao(configuracoesMaximas);
                somaRegime = getSomaRegimeCaptacao(configuracoesMaximas);
                if (ehCaminhaoPipa(model.getPontoInterferencia())) {
                    passivelOutorga = false;
                } else if (somaVazao > getLimiteVazaoEmLitrosPorSegundo(limite)) {
                    passivelOutorga = true;

                } else if ((somaRegime * somaVazao) > (getLimiteVazaoEmLitrosPorSegundo(limite) * limite.getRegimeBombeamento())) {
                    passivelOutorga = true;

                } else if (TipoPontoInterferencia.CAPTACAOSUBTERRANEA.equals(model.getTipoPontoInterferencia())) {
                    CaptacaoSubterranea captacaoSubterranea = (CaptacaoSubterranea) model.getPontoInterferencia();

                    if (EnumSet.of(FonteCaptacaoSubterranea.POCOTUBULAR, FonteCaptacaoSubterranea.POCOCACIMBA)
                            .contains(captacaoSubterranea.getFonteCaptacaoSubterranea())) {

                        if (captacaoSubterranea.getProfundidade() != null && captacaoSubterranea.getDiametroPoco() != null) {
                            if (captacaoSubterranea.getProfundidade() > limite.getProfundidade()
                                    || captacaoSubterranea.getDiametroPoco() > limite.getDiametroPoco()) {
                                passivelOutorga = true;
                            }
                        }
                    }
                }

            } else if (TipoPontoInterferencia.BARRAMENTO.equals(model.getTipoPontoInterferencia())) {
                somaVazao = getSomaVazaoBarramento(declaracoes);

                if (somaVazao > limite.getLimiteAcumulacao()) {
                    passivelOutorga = true;
                }
            }

            if (passivelOutorga) {

                SituacaoDeclaracaoUso novaSituacaoDURH = SituacaoDeclaracaoUso.SUJEITA_A_OUTORGA;

                if (model.getSituacaoAnterior() != null) {
                    switch (model.getSituacaoAnterior()) {
                        case OUTORGADO:
                        case EM_SOLICITACAO:
                            novaSituacaoDURH = model.getSituacaoAnterior();
                    }
                    model.setSituacaoAnterior(null);
                }

                model.setSituacao(novaSituacaoDURH);

                if (!TipoPontoInterferencia.CAPTACAOSUBTERRANEA.equals(model.getTipoPontoInterferencia())) {
                    declaracoes.remove(model);
                    for (DeclaracaoUso declaracaoUso : declaracoes) {
                        declaracaoUso.setSituacao(novaSituacaoDURH);
                        declaracaoUso.setSituacaoAnterior(null);
                        dao.update(declaracaoUso);
                    }
                }

            } else {
                validaDURHOutorgadaInsignificante(model);
                model.setSituacao(SituacaoDeclaracaoUso.ENVIADA);

            }

        } catch (Exception e) {
            logger.error(e);
            throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
        }
    }

    private void validaDURHOutorgadaInsignificante(DeclaracaoUso model) {
        if (EnumSet.of(SituacaoDeclaracaoUso.OUTORGADO, SituacaoDeclaracaoUso.EM_SOLICITACAO).contains(model.getSituacaoAnterior())) {
            throw new SGIException("Devido é atualização do cálculo de vazão/captação, e segundo critérios de outorga, sua DURH se enquadra como " +
                    "<span style=\"font-style:italic\">Uso Insignificante</span>." +
                    " Entre em contato com a Gerência de Recursos Hídricos para solicitar o cancelamento do processo de Outorga.", SGIException.Level.ERROR);
        }
    }

    public boolean ehCaminhaoPipa(PontoInterferencia ponto) {
        if (ponto instanceof CaptacaoSuperficial) {
            CaptacaoSuperficial captacao = (CaptacaoSuperficial) ponto;
            if (captacao.getFormaCaptacao() != null) {
                return FormaCaptacao.CAMINHAO_PIPA.equals(captacao.getFormaCaptacao());
            }
        }
        return false;
    }

    private boolean isCaptacaoSubterraneaPassivelOutorga(DeclaracaoUso model, boolean passivelOutorga) {

        if (EnumSet.of(TipoPontoInterferencia.CAPTACAOSUBTERRANEA).contains(model.getTipoPontoInterferencia())) {
            double limiteVazaoInsiguinificante = ConstantSiriemaCeurh.VAZAO_INSIGUINIFICANTE;

            CaptacaoSubterranea captacaoSubterranea = (CaptacaoSubterranea) model.getPontoInterferencia();

            if (EnumSet.of(FonteCaptacaoSubterranea.POCOTUBULAR).contains(captacaoSubterranea.getFonteCaptacaoSubterranea())) {

                if (!isVazaoInsiguinificante(model, limiteVazaoInsiguinificante)) {
                    passivelOutorga = true;
                }

            } else if (EnumSet.of(FonteCaptacaoSubterranea.POCOCACIMBA).contains(captacaoSubterranea.getFonteCaptacaoSubterranea())) {
                passivelOutorga = false;

            } else if (EnumSet.of(FonteCaptacaoSubterranea.NASCENTE).contains(captacaoSubterranea.getFonteCaptacaoSubterranea())) {
                passivelOutorga = true;

            }
        }

        return passivelOutorga;
    }


    private Double getLimiteVazaoEmLitrosPorSegundo(LimiteVazaoAcumulacao limite) {
        if (UnidadeVazao.LITROS_POR_SEGUNDO.equals(limite.getUnidadeMedidaLimiteVazao())) {
            return limite.getLimiteVazao();
        } else {
            return (limite.getLimiteVazao() * UnidadeVazao.LITROS_POR_SEGUNDO.getFator());
        }
    }

    public LimiteVazaoAcumulacao findLimiteVazaoAcumulacao(DeclaracaoUso model) throws SGIException {
        PontoInterferencia ponto = model.getPontoInterferencia();
        TipoPontoInterferencia tipoPonto = model.getTipoPontoInterferencia();

        StringBuffer sql = new StringBuffer();
        sql.append("SELECT lim ");
        sql.append("FROM LimiteVazaoAcumulacao lim ");
        sql.append("WHERE ");

        String condicaoFormaCaptacao = "Select lv.limiteVazaoAcumulacao.id from LimiteVazaoAcumulacaoFormaCaptacao lv "
                + "where lv.limiteVazaoAcumulacao = lim and lv.formaCaptacao = :formaCaptacao";

        sql.append("lim.tipoPontoInterferencia = :tipoPontoInterferencia");
        sql.append(" And lim.corpoDagua = :corpoDagua");
        if (TipoPontoInterferencia.CAPTACAOSUPERFICIAL.equals(tipoPonto)) {
            sql.append(" And lim.id in (" + condicaoFormaCaptacao + ")");
        } else if (TipoPontoInterferencia.CAPTACAOSUBTERRANEA.equals(tipoPonto)) {
            sql.append(" And lim.fonteCaptacao = :fonteCaptacao");
            if (FonteCaptacaoSubterranea.NASCENTE.equals(((CaptacaoSubterranea) ponto).getFonteCaptacaoSubterranea())) {
                sql.append(" And lim.id in (" + condicaoFormaCaptacao + ")");
            }
        }

        TypedQuery<LimiteVazaoAcumulacao> query = dao.createQuery(sql.toString(), LimiteVazaoAcumulacao.class, new DefaultPaging());
        query.setParameter("tipoPontoInterferencia", tipoPonto);
        query.setParameter("corpoDagua", ponto.getSubBacia());
        if (TipoPontoInterferencia.CAPTACAOSUPERFICIAL.equals(tipoPonto)) {
            query.setParameter("formaCaptacao", ((CaptacaoSuperficial) ponto).getFormaCaptacao());
        } else if (TipoPontoInterferencia.CAPTACAOSUBTERRANEA.equals(tipoPonto)) {
            query.setParameter("fonteCaptacao", ((CaptacaoSubterranea) ponto).getFonteCaptacaoSubterranea());
            if (FonteCaptacaoSubterranea.NASCENTE.equals(((CaptacaoSubterranea) ponto).getFonteCaptacaoSubterranea())) {
                query.setParameter("formaCaptacao", ((CaptacaoSubterranea) ponto).getFormaCaptacao());
            }
        }

        try {
            return query.getSingleResult();
        } catch (NoResultException e) {
            return null;
        } catch (Exception e) {
            logger.error(e);
            throw new SGIErrorException("Não foi possível recuperar corretamente o Limite de Vazão/Acumulação.");
        }
    }

    public List<DeclaracaoUso> findAllByRequerenteAndCorpoDaguaAndLimite(DeclaracaoUso model, LimiteVazaoAcumulacao limite) {
        if (model.getPontoInterferencia().getCorpoDagua() != null) {
            PontoInterferencia ponto = model.getPontoInterferencia();
            TipoPontoInterferencia tipoPontoLimite = model.getTipoPontoInterferencia();

            StringBuffer sql = new StringBuffer();
            sql.append("SELECT d ");
            sql.append("FROM DeclaracaoUso d ");
            sql.append("WHERE ");

            sql.append(" d.tipoPontoInterferencia = :tipoPontoInterferencia");

            if (TipoPontoInterferencia.CAPTACAOSUPERFICIAL.equals(tipoPontoLimite)) {
                sql.append(" And TYPE(d.pontoInterferencia) = CaptacaoSuperficial ");
                sql.append(" And EXISTS(SELECT c1 FROM CaptacaoSuperficial c1 WHERE c1.id = d.pontoInterferencia.id AND c1.formaCaptacao in :formaCaptacao) ");
            }
            if (TipoPontoInterferencia.CAPTACAOSUBTERRANEA.equals(tipoPontoLimite)) {
                sql.append(" And TYPE(d.pontoInterferencia) = CaptacaoSubterranea ");
                sql.append(" And EXISTS(SELECT c2 FROM CaptacaoSubterranea c2 WHERE c2.id = d.pontoInterferencia.id AND c2.fonteCaptacaoSubterranea = :fonteCaptacao) ");
                if (FonteCaptacaoSubterranea.NASCENTE.equals(((CaptacaoSubterranea) ponto).getFonteCaptacaoSubterranea())) {
                    sql.append(" And EXISTS(SELECT c1 FROM CaptacaoSubterranea c1 WHERE c1.id = d.pontoInterferencia.id AND c1.formaCaptacao in :formaCaptacao) ");
                }
            }
            sql.append(" And d.requerente = :requerente");
            sql.append(" And d.pontoInterferencia.corpoDagua = :corpoDagua");
            sql.append(" And d.situacao in :situacao ");

            TypedQuery<DeclaracaoUso> query = dao.createQuery(sql.toString(), DeclaracaoUso.class, new DefaultPaging());
            query.setParameter("tipoPontoInterferencia", tipoPontoLimite);
            if (TipoPontoInterferencia.CAPTACAOSUPERFICIAL.equals(tipoPontoLimite)) {
                query.setParameter("formaCaptacao", limiteVazaoAcumulacaoBO.getFormaCaptacoes(limite));
            }
            if (TipoPontoInterferencia.CAPTACAOSUBTERRANEA.equals(tipoPontoLimite)) {
                query.setParameter("fonteCaptacao", limite.getFonteCaptacao());
                if (FonteCaptacaoSubterranea.NASCENTE.equals(((CaptacaoSubterranea) ponto).getFonteCaptacaoSubterranea())) {
                    query.setParameter("formaCaptacao", limiteVazaoAcumulacaoBO.getFormaCaptacoes(limite));
                }
            }
            query.setParameter("requerente", model.getRequerente());
            query.setParameter("corpoDagua", ponto.getCorpoDagua());
            query.setParameter("situacao", EnumSet.of(SituacaoDeclaracaoUso.ENVIADA, SituacaoDeclaracaoUso.PENDENTE, SituacaoDeclaracaoUso.VALIDADA, SituacaoDeclaracaoUso.SUJEITA_A_OUTORGA));

            return query.getResultList();
        } else {
            List<DeclaracaoUso> declaracoes = new ArrayList<DeclaracaoUso>();
            declaracoes.add(model);
            return declaracoes;
        }
    }

    private Double getSomaVazaoCaptacao(List<ConfiguracaoVazaoCaptacao> configuracoes) throws SGIException {
        try {
            Double soma = 0.0;

            if (!configuracoes.isEmpty()) {
                for (ConfiguracaoVazaoCaptacao configuracaoVazaoCaptacao : configuracoes) {
                    if (configuracaoVazaoCaptacao != null) {
                        dao.refresh(configuracaoVazaoCaptacao);

                        if (UnidadeVazao.LITROS_POR_SEGUNDO.equals(configuracaoVazaoCaptacao.getUnidadeVazaoCaptacao())) {
                            soma += configuracaoVazaoCaptacao.getCapacidade();
                        } else {
                            soma += configuracaoVazaoCaptacao.getCapacidade() * UnidadeVazao.LITROS_POR_SEGUNDO.getFator();
                        }
                    }
                }
            }
            return soma;
        } catch (Exception e) {
            throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
        }
    }

    private Double getSomaVazaoBarramento(List<DeclaracaoUso> declaracoes) throws SGIException {
        try {
            Double soma = 0.0;

            for (DeclaracaoUso d : declaracoes) {
                Barramento barramento = (Barramento) d.getPontoInterferencia();

                soma += barramento.getCapacidadeAcumulacao();
            }

            return soma;
        } catch (Exception e) {
            throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
        }
    }

    private Double getSomaRegimeCaptacao(List<ConfiguracaoVazaoCaptacao> configuracoes) throws SGIException {
        try {
            Double somaRegime = 0.0;

            for (ConfiguracaoVazaoCaptacao configuracaoVazaoCaptacao : configuracoes) {
                if (configuracaoVazaoCaptacao != null) {
                    somaRegime += configuracaoVazaoCaptacao.getHorasDia();
                }
            }

            return somaRegime;
        } catch (Exception e) {
            throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
        }
    }

    @Override
    public Integer[] getPontosPorWKT(DeclaracaoUso model) {
        try {
            Integer[] pontos = null;
            Integer i = 0;
            List<br.gov.ms.imasul.siriema.domain.PontoInterferencia> pontoInterferencias = null;
            String wkt = pontoInterferenciaBO.getPontoInterferenciaWKT(model.getPontoInterferencia());
            br.gov.ms.imasul.siriema.domain.PontoInterferencia pontoInterferencia = new br.gov.ms.imasul.siriema.domain.PontoInterferencia
                    (null, null, null, null, null, null,
                            null,
                            null, null, wkt, 20);
            try {
                pontoInterferencias = new MicroServiceGeoPontoInterferenciaClient().findPontoInterferenciaByDistance(pontoInterferencia);
            } catch (IOException e) {
                e.printStackTrace();
            }
            if (CollectionUtils.isNotEmpty(pontoInterferencias)) {
                pontos = new Integer[pontoInterferencias.size()];
                for (br.gov.ms.imasul.siriema.domain.PontoInterferencia interferencia : pontoInterferencias) {
                    pontos[i] = interferencia.getId();
                    i++;
                }
            }
            return pontos;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public List<DeclaracaoUso> findAllByRequerente(Pessoa requerente) throws SGIException {
        if (requerente != null) {
            try {
                String sql = "SELECT a FROM DeclaracaoUso a WHERE a.requerente = :requerente";
                BaseQuery<DeclaracaoUso> query = dao.<DeclaracaoUso>runQuery(sql);
                query.setParam("requerente", requerente);
                return query.getResultList();
            } catch (SGIException e) {
                throw new SGIException("Falha na consulta de declarações.", Level.INFO);
            }

        } else {
            return null;
        }
    }

    @Override
    public List<DeclaracaoUso> findAllByRequerenteAndSituacao(Pessoa requerente, SituacaoDeclaracaoUso situacao, EnumSet<TipoEtapa> tipoEtapa) throws SGIException {
        if (requerente != null) {
            try {

                String processoCriado = "SELECT b.processoOutorga FROM ProcessoOutorgaDeclaracaoUso b WHERE b.declaracaoUso = a and a.requerente = :requerente "
                        + "And b.processoOutorga.situacaoOutorga != "
                        + "br.gov.ms.imasul.siriema.domain.SituacaoOutorga.EXCLUIDO "
                        + "And b.processoOutorga.situacaoOutorga != "
                        + "br.gov.ms.imasul.siriema.domain.SituacaoOutorga.CANCELADO "
                        + "And b.processoOutorga.situacaoOutorga != "
                        + "br.gov.ms.imasul.siriema.domain.SituacaoOutorga.RETIFICADO ";

                String etapaNaoArquivoDeferidoIndeferido = " FROM ProcessoOutorgaDeclaracaoUso pd, Etapa e, Tramitacao t "
                        + "WHERE pd.processoOutorga.tramitacaoAtual = t "
                        + "And a.requerente = :requerente "
                        + "And pd.declaracaoUso = a "
                        + "And pd.processoOutorga.situacaoOutorga != "
                        + "br.gov.ms.imasul.siriema.domain.SituacaoOutorga.EXCLUIDO "
                        + "And pd.processoOutorga.situacaoOutorga != "
                        + "br.gov.ms.imasul.siriema.domain.SituacaoOutorga.CANCELADO "
                        + "And pd.processoOutorga.situacaoOutorga != "
                        + "br.gov.ms.imasul.siriema.domain.SituacaoOutorga.RETIFICADO "
                        + "And e = t.etapa "
                        + "And e.tipo not in :tipoEtapa";

                String sql = "SELECT a FROM DeclaracaoUso a WHERE a.requerente  = :requerente "
                        + "And a.situacao = :situacao "
                        + "And NOT EXISTS(" + processoCriado + ") "
                        + "OR (EXISTS (" + processoCriado + ") "
                        + "AND NOT EXISTS(select pd" + etapaNaoArquivoDeferidoIndeferido + "))";


                BaseQuery<DeclaracaoUso> query = dao.<DeclaracaoUso>runQuery(sql);
                query.setParam("requerente", requerente).setParam("situacao", situacao).setParam("tipoEtapa", tipoEtapa);
                return query.getResultList();
            } catch (SGIException e) {
                e.printStackTrace();
                throw new SGIException("Falha na consulta de declarações.", Level.INFO);
            }

        } else {
            return null;
        }
    }

    @Override
    public List<DeclaracaoUso> findAllByRequerenteAndTipoPontoInterferencia(Pessoa requerente, TipoPontoInterferencia tipoPonto) throws SGIException {
        if (requerente != null) {
            try {
                String sql = "SELECT a FROM DeclaracaoUso a WHERE a.requerente = :requerente "
                        + "And a.tipoPontoInterferencia = :tipoPontoInterferencia And a.situacao != :situacao1 And a.situacao != :situacao2";
                BaseQuery<DeclaracaoUso> query = dao.<DeclaracaoUso>runQuery(sql);
                query.setParam("requerente", requerente)
                        .setParam("tipoPontoInterferencia", tipoPonto)
                        .setParam("situacao1", SituacaoDeclaracaoUso.CANCELADA)
                        .setParam("situacao2", SituacaoDeclaracaoUso.INCOMPLETA);
                return query.getResultList();
            } catch (SGIException e) {
                throw new SGIException("Falha na consulta de declarações.", Level.INFO);
            }

        } else {
            return null;
        }
    }

    @Override
    public List<DeclaracaoUso> findAllByRequerenteAndTipoFinalidadeAndNotTipoPonto(Pessoa requerente, DeclaracaoUso model) throws SGIException {
        try {
            return dao.<DeclaracaoUso>runNamedQuery("DeclaracaoUso.findAllByRequerenteAndTipoFinalidadeAndNotTipoPonto")
                    .setParam("requerente", requerente)
                    .setParam("tipoFinalidadeUso", model.getTipoFinalidadeUso())
                    .setParam("tipoPontoInterferencia", TipoPontoInterferencia.LANCAMENTOTRANSPORTEEDISPOSICAOFINALDEEFLUENTES)
                    .getResultList();
        } catch (SGIException e) {
            throw new SGIException("Falha na consulta de declarações geradas.", Level.INFO);
        }

    }

    @Override
    public List<DeclaracaoUso> findDeclaracaoUsoByNumero(String numero) throws SGIException {
        try {
            String sql = "SELECT a FROM DeclaracaoUso a WHERE a.numero like :numero";
            BaseQuery<DeclaracaoUso> query = dao.<DeclaracaoUso>runQuery(sql);
            query.setParam("numero", numero.trim().toUpperCase());
            return query.getResultList();
        } catch (SGIException e) {
            throw new SGIException("Falha na consulta de declarações.", Level.INFO);
        }
    }

    @Override
    public List<DeclaracaoUso> findDeclaracaoUsoByNumeroAndTipoPontoInterferencia(String numero, TipoPontoInterferencia tipoPonto) throws SGIException {
        try {
            String sql = "SELECT a FROM DeclaracaoUso a WHERE a.numero like :numero AND a.tipoPontoInterferencia = :tipoPontoInterferencia";
            BaseQuery<DeclaracaoUso> query = dao.<DeclaracaoUso>runQuery(sql);
            query.setParam("numero", numero.trim().toUpperCase()).setParam("tipoPontoInterferencia", tipoPonto);
            return query.getResultList();
        } catch (SGIException e) {
            throw new SGIException("Falha na consulta de declarações.", Level.INFO);
        }
    }

    @Override
    public List<DeclaracaoUso> findDeclaracaoUsoByNumeroAndRequerente(Pessoa requerente, String numero) throws SGIException {
        try {
            String sql = "SELECT a FROM DeclaracaoUso a WHERE a.requerente = :requerente And a.numero like :numero";
            BaseQuery<DeclaracaoUso> query = dao.<DeclaracaoUso>runQuery(sql);
            query.setParam("numero", numero.trim().toUpperCase());
            query.setParam("requerente", requerente);
            return query.getResultList();
        } catch (SGIException e) {
            throw new SGIException("Falha na consulta de declarações.", Level.INFO);
        }
    }

    @Override
    public List<DeclaracaoUso> findDeclaracaoUsoByNumeroRequerenteAndTipoPontoInterferencia(Pessoa requerente, String numero, TipoPontoInterferencia tipoPonto) throws SGIException {
        try {
            String sql = "SELECT a FROM DeclaracaoUso a WHERE a.requerente = :requerente And a.numero like :numero AND a.tipoPontoInterferencia = :tipoPontoInterferencia";
            BaseQuery<DeclaracaoUso> query = dao.<DeclaracaoUso>runQuery(sql);
            query.setParam("numero", numero.trim().toUpperCase());
            query.setParam("requerente", requerente).setParam("tipoPontoInterferencia", tipoPonto);
            return query.getResultList();
        } catch (SGIException e) {
            throw new SGIException("Falha na consulta de declarações.", Level.INFO);
        }
    }

    /**
     *
     */
    @Override
    public void deleteConfiguracaoVazaoCaptacoes(DeclaracaoUso model) throws SGIException {
        try {
            dao.deleteCollection(model, ConfiguracaoVazaoCaptacao.class);
        } catch (Exception e) {
            e.printStackTrace();
            throw new SGIErrorException(e.getMessage());
        }
        model.getConfiguracaoVazaoCaptacoes().clear();
    }

    /**
     *
     */
    @Override
    public ConfiguracaoVazaoCaptacao getMaxConfiguracaoVazaoCaptacaoByDeclaracaoUso(DeclaracaoUso model) throws SGIException {
        try {
            return dao.<ConfiguracaoVazaoCaptacao>runNamedQuery("ConfiguracaoVazaoCaptacao.findMaxVazaoCaptacaoByDeclaracaoUso")
                    .setParam("declaracaoUso", model).setMaxResults(1).getSingleResult();
        } catch (Exception e) {
            e.printStackTrace();
            throw new SGIErrorException(e.getMessage());
        }
    }

    public List<ConfiguracaoVazaoCaptacao> getAllMaxConfiguracaoVazaoCaptacaoByManyDeclaracoes(List<DeclaracaoUso> declaracaoes) throws SGIException {
        try {
            List<ConfiguracaoVazaoCaptacao> list = new ArrayList<>();
            for (DeclaracaoUso declaracaoUso : declaracaoes) {
                list.add(getMaxConfiguracaoVazaoCaptacaoByDeclaracaoUso(declaracaoUso));
            }
            return list;
        } catch (Exception e) {
            throw new SGIErrorException(e.getMessage());
        }
    }

    @Override
    public DeclaracaoUso findByFinalidadeUso(FinalidadeUso finalidade) throws SGIException {
        Map<String, Object> filters = new HashMap<String, Object>();
        filters.put("finalidadeUso", finalidade);
        List<DeclaracaoUso> list = dao.findAllByFilter(DeclaracaoUso.class, filters, new DefaultSorting(), new DefaultPaging());
        if (list.size() > 1) {
            return null;
        }
        return list.get(0);
    }

    @Override
    public boolean hasPendencia(DeclaracaoUso model) {
        try {
            List<Pendencia> notificacoesPendencia = new ArrayList<Pendencia>();
            for (Pendencia pendencia : pendenciaBO.findAllByDeclaracaoUsoId(model.getId())) {
                if (SituacaoPendencia.ABERTA.equals(pendencia.getSituacao())) {
                    notificacoesPendencia.add(pendencia);
                }
            }

            return (!notificacoesPendencia.isEmpty());
        } catch (Exception e) {
            e.printStackTrace();
            throw new SGIErrorException(e.getMessage());
        }
    }

    @SuppressWarnings("unchecked")
    @Override
    public List<DeclaracaoUso> findAllDURHsInsignificantes(Set<SituacaoDeclaracaoUso> situacoes,
                                                           List<TipoPontoInterferencia> tipos, List<CorpoDagua> subBacias) throws SGIException {
        try {
            List<Integer> idsSubBacias = (List<Integer>) CollectionUtils.collect(
                    (List<CorpoDagua>) subBacias, new BeanToPropertyValueTransformer("id"));

            Set<TipoPontoInterferencia> listPontos = EnumSet.copyOf(tipos);

            return dao.<DeclaracaoUso>runNamedQuery("DeclaracaoUso.findAllDURHsInsignificantes")
                    .setParam("situacoes", situacoes)
                    .setParam("tiposPontoInterferencia", listPontos)
                    .setParam("subBacias", idsSubBacias)
                    .getResultList();
        } catch (Exception e) {
            throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
        }
    }

    @SuppressWarnings("unchecked")
    @Override
    public List<DeclaracaoUso> findAllSujeitaAOutorgaAndUsaAgua(List<TipoPontoInterferencia> tipos, List<CorpoDagua> subBacias) throws SGIException {
        try {
            List<Integer> idsSubBacias = (List<Integer>) CollectionUtils.collect(
                    (List<CorpoDagua>) subBacias, new BeanToPropertyValueTransformer("id"));

            Set<TipoPontoInterferencia> listPontos = EnumSet.copyOf(tipos);

            return dao.<DeclaracaoUso>runNamedQuery("DeclaracaoUso.findAllSujeitaAOutorgaAndUsaAgua")
                    .setParam("situacao", SituacaoDeclaracaoUso.SUJEITA_A_OUTORGA)
                    .setParam("tiposPontoInterferencia", listPontos)
                    .setParam("subBacias", idsSubBacias)
                    .setParam("usaAgua", true)
                    .getResultList();
        } catch (Exception e) {
            throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
        }
    }


    public List<HistoricoBlockchain> recuperaHistoricoBlockchainDeclaracaoUso(Integer declaracaoUsoId) throws SGIException {
        try {
            CeurhServiceClientImp ceurhServiceClient = new CeurhServiceClientImp();
            List<HistoricoBlockchain> response = ceurhServiceClient.findHistoricoBlockchainPorDeclaracaoUso(declaracaoUsoId);
            return response;
        } catch (Exception e) {
            throw new SGIException("Não foi possível consultar o histórico do blockchain de declaração de uso: " + e.getMessage(), SGIException.Level.ERROR);
        }
    }

    public List<HistoricoBlockchain> recuperaHistoricoBlockchainPendencia(Integer declaracaoUsoId) throws SGIException {
        try {
            CeurhServiceClientImp ceurhServiceClient = new CeurhServiceClientImp();
            List<HistoricoBlockchain> response = ceurhServiceClient.findHistoricoBlockchainPorPendencia(declaracaoUsoId);
            return response;
        } catch (Exception e) {
            throw new SGIException("Não foi possível consultar o histórico do blockchain de pendência: " + e.getMessage(), SGIException.Level.ERROR);
        }
    }


    @Override
    public List<DeclaracaoUso> recuperaRefereciaDeclaracaoUso(DeclaracaoUso model) throws SGIException {

        try {

            return dao.<DeclaracaoUso>runNamedQuery("DeclaracaoUso.findAllReferenciasDURH")
                    .setParam("durh", model)
                    .getResultList();

        } catch (Exception e) {
            throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
        }

    }

    @Override
    public boolean isValid(FinalidadeUso finalidadeUso, boolean realizadoEmBarramento) {
        return new ValidaCamposObrDEURHLancBO().isValid(finalidadeUso, realizadoEmBarramento);
    }

    @SuppressWarnings("unchecked")
    @Override
    public void validaSeEstaComProcessoOutorgaCancelado(DeclaracaoUso model) {
        try {
            Query query = dao.getEntityManager()
                    .createNamedQuery("ProcessoOutorgaDeclaracaoUso.findByDeclaracaoUsoComProcessoOutorgaCancelado");

            query.setParameter("declaracaoUso", model);

            List<DeclaracaoUso> declaracoes = query.getResultList();

			/*
             * Se a Lista estiver vazia é porque existem processos vinculados a Declaração de Uso que estáo com situação Diferente de Cancelado
			 */
            if (declaracoes.isEmpty()) {
                throw new SGIErrorException("Não é possível cancelar DURH vinculado a um Processo de Outorga.");
            }
        } catch (NoResultException e) {
            return;
        }
    }

    @SuppressWarnings("unchecked")
    @Override
    public boolean possuiProcessoVinculado(DeclaracaoUso model) {
        try {
            Query query = dao.getEntityManager()
                    .createNamedQuery("ProcessoOutorgaDeclaracaoUso.findAllByDeclaracaoUsoWithAllSituacoes");
            query.setParameter("declaracaoUso", model);

            List<DeclaracaoUso> declaracoes = query.getResultList();
            return !declaracoes.isEmpty();
        } catch (NoResultException e) {
            return false;
        }
    }

    @Override
    public List<DocumentoDeclaracaoUso> findAllDocumentosByDeclaracaoUso(DeclaracaoUso declaracaoUso)
            throws SGIException {
        DocumentoDeclaracaoUsoBO bo = new DocumentoDeclaracaoUsoBO(
                dao.getEntityManager(), new DocumentoDeclaracaoUsoRepository());
        return bo.buscarPorDeclaracaoUso(declaracaoUso);
    }

    @Override
    public void adicionarDocumentoDeclaracaoUso(DocumentoDeclaracaoUso documento,
                                                List<DocumentoDeclaracaoUso> documentos, DeclaracaoUso declaracao, Pessoa pessoa) throws SGIException, FalhaEnvioEmailException {
        try {

            DocumentoDeclaracaoUsoBO bo = new DocumentoDeclaracaoUsoBO(
                    dao.getEntityManager(), new DocumentoDeclaracaoUsoRepository());
            bo.adicionarDocumento(documento, documentos, declaracao, pessoa);
            try {
                for (int i = 0; i < 2; i++) {
                    String path = "public/email/declaracaouso/declaracaoDocumentos.html";
                    if (i == 0) {
                        //é - &eacute;
                        enviarEmailDocumentoDeclaracaoUso(documento, declaracao, "t&eacute;cnico",
                                XContext.VariableModule.getVariableByName("EMAIL.GRH.DOCUMENTO.DURH"), path);
                    } else {
                        enviarEmailDocumentoDeclaracaoUso(documento, declaracao, "requerente",
                                declaracao.getRequerente().getEmail(), path);
                    }
                }
            } catch (FalhaEnvioEmailException fe) {
                throw new FalhaEnvioEmailException(fe);
            }
        } catch (SGIException e) {
            e.printStackTrace();
            throw new SGIException(e.getMessage(), Level.WARNING);
        }
    }

    private void enviarEmailDocumentoDeclaracaoUso(DocumentoDeclaracaoUso documento, DeclaracaoUso declaracao,
                                                   String destinatarioTipo, String email, String path) throws FalhaEnvioEmailException {
        try {
            if (declaracao.getRequerente() == null) {
                throw new SGIErrorException("Pessoa não encontrada!");
            }

            if (declaracao.getRequerente().getEmail() == null || declaracao.getRequerente().getEmail().isEmpty()) {
                logger.error("E-mail não encontrado!");
                return;
            }
            MailSenderUtil mail = new MailSenderUtil("", "");
            String messageTemplate = mail.templateFromFile(path);

            Map<String, Object> map = new HashMap<>();
            map.put("RESPONSAVEL.NOME", documento.getPessoaResponsavel().getNomePessoa());
            map.put("RESPONSAVEL.NUMEROIDENTIFICACAO", documento.getPessoaResponsavel().getNumeroIdentificacao());
            map.put("DESCRICAO", documento.getDescricao());
            map.put("CEURH", declaracao.getNumero());
            map.put("DESTINATARIO.TIPO", destinatarioTipo);
            map.put("SERVER.HOST", mail.getHostName());

            // Prepara o texto e template do e-mail
            String messageBody = XMail.transformMailTemplate(messageTemplate,
                    map);

            mail.addEmail(email);
            mail.setSubject("ÓRGÃO AMBIENTAL - Cadastro de Recursos Hidricos");
            mail.setMessage(messageBody);
            mail.send();
        } catch (FalhaEnvioEmailException e) {
            e.printStackTrace();
            logger.error("Não foi possível enviar o e-mail de aviso. Favor contactar o administrador do sistema.", e);
            throw new FalhaEnvioEmailException("Não foi possível enviar o e-mail de aviso. Favor contactar o administrador do sistema.");
        } catch (Exception e) {
            e.printStackTrace();
            throw new SGIWarnException("Ocorreu um erro ao enviar email. Favor contactar o administrador do sistema.");
        }
    }

    @Override
    public void removerDocumentoDeclaracaoUso(DocumentoDeclaracaoUso documento,
                                              List<DocumentoDeclaracaoUso> documentos) {
        DocumentoDeclaracaoUsoBO bo = new DocumentoDeclaracaoUsoBO(
                dao.getEntityManager(), new DocumentoDeclaracaoUsoRepository());
        bo.removerDocumento(documento, documentos);
    }


    public Boolean isVazaoInsiguinificante(DeclaracaoUso model, double limiteVazaoInsiguinificante) {
        List<ConfiguracaoVazaoCaptacao> configuracoes = new ArrayList<>();

        configuracoes = model.getConfiguracaoVazaoCaptacoes();
        double total = 0.0;

        try {
            if (!configuracoes.isEmpty()) {
                for (ConfiguracaoVazaoCaptacao configuracaoVazaoCaptacao : configuracoes) {

                    if (UnidadeVazao.METROS_CUBICOS_POR_HORA.equals(configuracaoVazaoCaptacao.getUnidadeVazaoCaptacao())) {
                        total += ConversorVolume(configuracaoVazaoCaptacao, UnidadeVazao.METROS_CUBICOS_POR_HORA);

                    } else {
                        total += ConversorVolume(configuracaoVazaoCaptacao, UnidadeVazao.LITROS_POR_SEGUNDO);
                    }
                }
            }
            //arredonda para 2 casas decimais
            total = round(total, 2);

            if (total <= limiteVazaoInsiguinificante) {
                return true;
            } else {
                return false;
            }

        } catch (Exception e) {
            throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
        }
    }


    private double ConversorVolume(ConfiguracaoVazaoCaptacao configuracaoVazaoCaptacao, UnidadeVazao unidadeVazao) {
        double total = 0.0;
        double vazao = 0.0;
        double volume = 0.0;

        volume = totalVolumeDiarioEmMetrosCubicosHora(configuracaoVazaoCaptacao) * configuracaoVazaoCaptacao.getDiaMes();
        vazao = configuracaoVazaoCaptacao.getCapacidade();

        // a vazao deve ser informada
        if (vazao > 0.0) {
            if (UnidadeVazao.LITROS_POR_SEGUNDO.equals(unidadeVazao)) {
                // conversao CAPACIDADE DE VAZAO de L/s para m3/h
                if (volume > 0.0 && vazao > 0.0) {
                    vazao = vazao * UnidadeVazao.METROS_CUBICOS_POR_HORA.getFator();
                    total = vazao * volume;

                } else if (volume > 0.0 && vazao == 0.0) {
                    total = volume;

                } else {
                    total = vazao * UnidadeVazao.METROS_CUBICOS_POR_HORA.getFator();
                }

            } else if (UnidadeVazao.METROS_CUBICOS_POR_HORA.equals(unidadeVazao)) {

                if (volume > 0.0 && vazao > 0.0) {
                    total = vazao * volume;
                } else {
                    total = vazao;
                }
            }
        }

        return total;

    }

    private double totalVolumeDiarioEmMetrosCubicosHora(ConfiguracaoVazaoCaptacao configuracaoVazaoCaptacao) {
        double volumeDiario = 0.0;

        volumeDiario = (configuracaoVazaoCaptacao.getHorasDia() + (configuracaoVazaoCaptacao.getMinutosDia() / 60.0));

        if (volumeDiario > 0.0) {
            return volumeDiario;
        } else {
            return volumeDiario;
        }

    }


    public static double round(double value, int scale) {
        BigDecimal bd1 = new BigDecimal(value);
        BigDecimal bd2 = bd1.setScale(scale, BigDecimal.ROUND_DOWN);
        return bd2.doubleValue();
    }

    @Override
    @Audited
    public void deferirDeclaracaoUsoOutorgada(DeclaracaoUso model) throws SGIException {
        model.setSituacao(SituacaoDeclaracaoUso.OUTORGADO);
        dao.update(model);
    }

    @Override
    public DeclaracaoUso findLastDURHTransferidaByReferencia(DeclaracaoUso model) throws SGIException {
        try {
            Query query = dao.getEntityManager()
                    .createNamedQuery("DeclaracaoUso.findLastDURHTransferidaByReferencia");
            query.setParameter("declaracaoUso", model);
            query.setFirstResult(0);
            query.setMaxResults(1);

            return (DeclaracaoUso) query.getSingleResult();
        } catch (NoResultException e) {
            return null;
        }
    }

}