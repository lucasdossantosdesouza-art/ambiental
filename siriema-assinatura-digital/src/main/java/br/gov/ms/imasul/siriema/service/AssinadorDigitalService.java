package br.gov.ms.imasul.siriema.service;

import br.com.nexen.xfweb.model.Module;
import br.com.nexen.xfweb.model.ModuleConfiguration;
import br.gov.ms.imasul.siriema.bo.*;
import br.gov.ms.imasul.siriema.domain.SituacaoTramitacao;
import br.gov.ms.imasul.siriema.domain.TipoDocumentoAssinaturaDigital;
import br.gov.ms.imasul.siriema.domain.TipoTramitacao;
import br.gov.ms.imasul.siriema.entity.*;
import br.gov.ms.sgi.crud.dao.query.DefaultPaging;
import com.google.gson.Gson;
import org.apache.axis.encoding.Base64;
import org.codehaus.jettison.json.JSONException;
import org.codehaus.jettison.json.JSONObject;

import javax.ejb.EJB;
import javax.ejb.LocalBean;
import javax.ejb.Stateless;
import javax.inject.Inject;
import javax.persistence.Persistence;
import java.io.Serializable;
import java.util.Date;
import java.util.List;

@Stateless
@LocalBean
public class AssinadorDigitalService implements Serializable {

    @EJB
    private AssinaturaDigitalBO assinaturaDigitalBO;

    @EJB
    private IPessoaBO pessoaBO;

    @EJB
    IPortariaOutorgaBO portariaOutorgaBO;

    @EJB
    ILicencaBO licencaBO;

    @EJB
    ITipoProcessoAdministrativoBO tipoProcessoAdministrativoBO;

    @Inject
    TipoEmpreendimentoBO tipoEmpreendimentoBO;

    @Inject
    private CaminhoBO caminhoBO;

    @EJB
    IEtapaBO etapaBO;

    @Inject
    ProcessoBO processoBO;

    @EJB
    ITramitacaoBO tramitacaoBO;

    @EJB IAnaliseOutorgaBO analiseOutorgaBO;

    @EJB
    private ICentroInformacaoBO centroInformacaoBO;

    public List<AssinaturaDigital> getAssinaturasDigitals(Integer firstResult, Integer maxResults, boolean somentePortarias, Integer tecnicoLogado) {
        return assinaturaDigitalBO.getAssinaturasDigitais(new DefaultPaging(firstResult, maxResults), somentePortarias, tecnicoLogado);
    }

    public Integer getAssinaturasDigitalsCount(boolean somentePortarias, Integer tecnicoLogado) {
        return assinaturaDigitalBO.getAssinaturasDigitaisCount(somentePortarias, tecnicoLogado);
    }

    public IPessoaBO getPessoaBO() {
        return pessoaBO;
    }

    public AssinaturaDigital save(JSONObject licencaAssinadaJsonObject, Pessoa tecnicoLogado) throws JSONException, Exception {
        boolean isAssinaturaLicenca = false;
        AssinaturaDigital assinaturaDigital = montaAssinaturaDigital(licencaAssinadaJsonObject);
        assinaturaDigital.setTecnicoResponsavel(tecnicoLogado);

        if(isAssinaturaLicenca = assinaturaDigital.getAssinaturaDigitalLicenca() != null){
            tramitaLicencaAssinada(assinaturaDigital.getHost(), assinaturaDigital.getAssinaturaDigitalLicenca());
        } else {
            tramitaPortariaOutorgaAssinada(assinaturaDigital.getHost(), assinaturaDigital.getAssinaturaDigitalPortariaOutorga());
        }

        assinaturaDigital = assinaturaDigitalBO.save(assinaturaDigital);

        if(isAssinaturaLicenca){
            //limpar cache para o legado ser atualizado
            processoBO.evictPersistenceCache(assinaturaDigital.getAssinaturaDigitalLicenca().getLicenca().getProcesso().getPkProcesso());
            Persistence.createEntityManagerFactory("xfweb").getCache().evict(br.com.nexen.florestal.model.Processo.class);
        }

        return assinaturaDigital;
    }

    private void tramitaPortariaOutorgaAssinada(String remoteAddress, AssinaturaDigitalPortariaOutorga assinaturaDigitalPortariaOutorga) throws Exception {
        Date novaData = new Date();
        Outorga processo = assinaturaDigitalPortariaOutorga.getPortariaOutorga().getOutorga();
        Tramitacao tramitacaoAnterior = processo.getTramitacaoAtual();
        tramitacaoAnterior.setDataSaida( novaData );

        Tramitacao tramitacao = new Tramitacao();

        tramitacao.setComentario( "Assinado Digitalmente." );
        tramitacao.setAntecessora(tramitacaoAnterior);
        tramitacao.setPublico( true );
        tramitacao.setDataCriacao(novaData);
        tramitacao.setDataAceite(novaData);
        tramitacao.setTipo(TipoTramitacao.NORMAL);
        tramitacao.setSituacao(SituacaoTramitacao.ACEITO);
        tramitacao.setProcessoAdministrativo(processo);

        tramitacao.setEtapa(
            etapaBO.findEtapaByNomeAndFluxo(findConfiguration("ETAPA.TRAMITACAO.POS.ASSINATURA.PORTARIA"), tramitacaoAnterior.getProcessoAdministrativo().getTipoProcesso().getFluxo().getPkFluxo()));
        tramitacao.setCentroInformacao(centroInformacaoBO.findBySigla(findConfiguration("SETOR.TRAMITACAO.POS.ASSINATURA.PORTARIA"))); //setor

        atualizaTecnicoDaTramitacaoDaPortaria(tramitacao);

        processo.setTramitacaoAtual(tramitacaoBO.save(tramitacao));
        analiseOutorgaBO.save(processo);

    }

    private void atualizaTecnicoDaTramitacaoDaPortaria(Tramitacao tramitacao) {
        final String documentoTecnico = findConfiguration("TECNICO.TRAMITACAO.POS.ASSINATURA.PORTARIA");
        if(documentoTecnico != null) {
            tramitacao.setTecnico((PessoaFisica) pessoaBO.findByDocumento(documentoTecnico));
        } else {
            tramitacao.setTecnico(null);
        }
    }

    private void tramitaLicencaAssinada(String remoteAddress, AssinaturaDigitalLicenca assinaturaDigitalLicenca) throws Exception {
        Date novaData = new Date();
        Processo processo = assinaturaDigitalLicenca.getLicenca().getProcesso();
        Caminho caminhoAnterior = processo.getCaminho();
        caminhoAnterior.setDataSaida( novaData );

        Caminho caminho = new Caminho();

        caminho.setHost( remoteAddress );
        caminho.setComentario( "Assinado Digitalmente." );
        caminho.setPublico( 1 );
        caminho.setProcesso( processo );
        caminho.setEtapa(
            etapaBO.findEtapaByNomeAndFluxo(findConfiguration("ETAPA.TRAMITACAO.POS.ASSINATURA.LICENCA"), caminhoAnterior.getProcesso().getTipoProcesso().getFluxo().getPkFluxo()) );
        caminho.setDataEntrada( novaData );
        caminho.setStatusEncaminhamento( Caminho.StatusEncaminhamento.ACEITO );
        caminho.setCaminhoAnterior( caminhoAnterior );

        atualizaTecnicoDoCaminhoDaLicenca(caminho);

        caminhoBO.save(caminho);

        processo.setCaminho(caminho);
        processoBO.save(processo);
    }

    private void atualizaTecnicoDoCaminhoDaLicenca(Caminho caminho) {
        final String documentoTecnico = findConfiguration("TECNICO.TRAMITACAO.POS.ASSINATURA.LICENCA");
        if(documentoTecnico != null) {
            caminho.setTecnico((PessoaFisica) pessoaBO.findByDocumento(documentoTecnico));
            caminho.setCentroInformacao(null);
        } else {
            caminho.setTecnico(null);
            caminho.setCentroInformacao(centroInformacaoBO.findBySigla(findConfiguration("SETOR.TRAMITACAO.POS.ASSINATURA.LICENCA"))); //setor
        }
    }

    public AssinaturaDigital montaAssinaturaDigital(JSONObject licencaAssinada) throws JSONException {
        Gson gson = new Gson();
        Pessoa requerente;
        AssinaturaDigital assinaturaDigital;
        Integer idPessoa = licencaAssinada.getJSONObject("requerente").getInt("id");
        requerente = getPessoaBO().findById(Pessoa.class, idPessoa);

        licencaAssinada.remove("requerente");

        assinaturaDigital = gson.fromJson(licencaAssinada.toString(), AssinaturaDigital.class);
        assinaturaDigital.setRequerente(requerente);

        assinaturaDigital.setDataAssinatura(new Date());
        byte[] base64 = Base64.decode((licencaAssinada.get("base64")).toString()).clone();

        if(TipoDocumentoAssinaturaDigital.PORTARIA.equals(assinaturaDigital.getTipoDocumentoAssinaturaDigital())){
            final PortariaOutorga portaria = portariaOutorgaBO.findById(PortariaOutorga.class, assinaturaDigital.getIdLicencaOuPortaria());
            assinaturaDigital.getAssinaturaDigitalPortariaOutorga().setPortariaOutorga(portaria);
            assinaturaDigital.getAssinaturaDigitalPortariaOutorga().setArquivoLicenca(base64);

            final TipoProcessoAdministrativo tipoProcesso = tipoProcessoAdministrativoBO.findById(TipoProcessoAdministrativo.class, assinaturaDigital.getAssinaturaDigitalPortariaOutorga().getTipoProcessoAdministrativo().getId());
            assinaturaDigital.getAssinaturaDigitalPortariaOutorga().setTipoProcessoAdministrativo(tipoProcesso);

        } else{
            final Licenca licenca = licencaBO.findById(Licenca.class, assinaturaDigital.getIdLicencaOuPortaria());
            assinaturaDigital.getAssinaturaDigitalLicenca().setLicenca(licenca);
            assinaturaDigital.getAssinaturaDigitalLicenca().setArquivoLicenca(base64);

            final TipoEmpreendimento tipoEmpreendimento = tipoEmpreendimentoBO.findById(TipoEmpreendimento.class, assinaturaDigital.getAssinaturaDigitalLicenca().getTipoEmpreendimento().getId());
            assinaturaDigital.getAssinaturaDigitalLicenca().setTipoEmpreendimento(tipoEmpreendimento);
        }

        return assinaturaDigital;
    }

    private String findConfiguration(String variavelConfiguracaoGeral){
        Module modulo = Module.findByCode("#8");
        if(variavelConfiguracaoGeral == null) return null;
        return ModuleConfiguration.findByModuleAndName(modulo, variavelConfiguracaoGeral).getValue();
    }

}