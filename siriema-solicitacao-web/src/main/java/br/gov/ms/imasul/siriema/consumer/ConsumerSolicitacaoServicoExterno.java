package br.gov.ms.imasul.siriema.consumer;

import br.gov.ms.imasul.siriema.annotation.EnableClientResponseInterceptor;
import br.gov.ms.imasul.siriema.bo.BaseConsumer;
import br.gov.ms.imasul.siriema.domain.wrapper.*;
import br.gov.ms.imasul.siriema.util.ConsumerUtil;
import br.gov.ms.sgi.crud.exception.SGIInfoException;

import javax.annotation.PostConstruct;
import javax.inject.Inject;
import javax.inject.Named;
import java.io.Serializable;
import java.util.List;

@Named
public class ConsumerSolicitacaoServicoExterno extends BaseConsumer<SolicitacaoWrapper> implements Serializable{

    @Inject
    private ConsumerUtil<DocumentoSolicitacaoWrapper> consumerUtilDocumento;
    @Inject
    private ConsumerUtil<CategoriaServicoWrapper> consumerUtilCategoria;
    @Inject
    private ConsumerUtil<TipoProcessoSolicitacaoServicoWrapper> consumerUtilTipoSolicitcao;
    @Inject
    private ConsumerUtil<SolicitacaoWrapper> consumerUtilSolicitacao;

    @Inject
    private ConsumerUtil<PessoaFisicaWrapper> consumerPessoaFisica;

    public ConsumerSolicitacaoServicoExterno() {
        super("solicitacao/externo");
    }

    @PostConstruct
    public void init(){
        setConsumerUtil(consumerUtilSolicitacao);
        consumerUtil.setClasse(SolicitacaoWrapper.class);
        consumerUtilDocumento.setClasse(DocumentoSolicitacaoWrapper.class);
        consumerUtilCategoria.setClasse(CategoriaServicoWrapper.class);
        consumerUtilTipoSolicitcao.setClasse(TipoProcessoSolicitacaoServicoWrapper.class);
        consumerPessoaFisica.setClasse(PessoaFisicaWrapper.class);
        setPorta("9062");
    }

    @Override
    public SolicitacaoWrapper save(SolicitacaoWrapper model) {
        String url  = model.getId() != null ? getUrlEditSolicitacao() : getUrlSaveSolicitacao();
        try {
            return getConsumerUtil().getSingleResultByExecutePostJson(getJsonModel(model), url, getPorta());
        } catch (Exception e) {
            throw new SGIInfoException(e.getMessage());
        }
    }

    @EnableClientResponseInterceptor
    public SolicitacaoWrapper getDetalhesSolicitacao(SolicitacaoWrapper solicitacaoWrapper) throws Exception {
        return consumerUtil.getSingleResultByExecuteGetPathVariable(solicitacaoWrapper.getId(), getUrlDetalhesSolicitacao(), getPorta());
    }

    @EnableClientResponseInterceptor
    public List<DocumentoSolicitacaoWrapper> getDocumentosSolicitacaoBySolicitacao(SolicitacaoWrapper solicitacaoWrapper)
            throws Exception  {
        String url = getUrlFindDocumentosSolicitacao();
        return consumerUtilDocumento.getListResultByExecuteGetPathVariable(solicitacaoWrapper.getId(), url, getPorta());
    }

    @EnableClientResponseInterceptor
    public List<CategoriaServicoWrapper> getCategoriaByAreaInteresse(SolicitacaoWrapper solicitacaoWrapper)
            throws Exception  {
        String url = getUrlFindCategoria();
        return consumerUtilCategoria.getListResultByExecuteGetPathVariable(solicitacaoWrapper.getAreaInteresse().getId(), url, getPorta());
    }

    @EnableClientResponseInterceptor
    public List<TipoProcessoSolicitacaoServicoWrapper> getTipoSolicitacaoByCategoria(SolicitacaoWrapper solicitacaoWrapper)
            throws Exception  {
        String url = getUrlfindTiposSolicitcao();
        return consumerUtilTipoSolicitcao.getListResultByExecuteGetPathVariable(solicitacaoWrapper.getCategoriaServicoWrapper().getId(), url, getPorta());
    }

    public CategoriaServicoWrapper findCategoriaById(Integer idCategoria) throws Exception {
        String url = getUrlfindByIdCategoria();
        return consumerUtilCategoria.getSingleResultByExecuteGetPathVariable(idCategoria, url, getPorta());
    }

    public TipoProcessoSolicitacaoServicoWrapper findTipoSolicitacaoById(Integer idTipoSolicitacao) throws Exception {
        String url = getUrlfindByIdTipoSolicitacao();
        return consumerUtilTipoSolicitcao.getSingleResultByExecuteGetPathVariable(idTipoSolicitacao, url, getPorta());
    }

    public TipoProcessoSolicitacaoServicoWrapper findTipoSolicitacaoBySigla(String siglaTipoSolicitacao) throws Exception {
        String url = getUrlfindBySiglaTipoSolicitacao();
        return consumerUtilTipoSolicitcao.getSingleResultByExecuteGetPathVariable(siglaTipoSolicitacao, url, getPorta());
    }

    @EnableClientResponseInterceptor
    public PessoaFisicaWrapper findPessoaFisicaById(Integer id) throws Exception {
        String url = getUrlFindPessoaFisicaById();
        return consumerPessoaFisica.getSingleResultByExecuteGetPathVariable(id, url, getPorta());
    }

    private String getUrlFindPessoaFisicaById() {
        return getUrlRoot() + getController() + "/" + getConsumerUtil().getConsumerBundle().getString("url.findPessoaFisicaById");
    }

    public String getUrlFindDocumentosSolicitacao(){
        return getUrlRoot() + getController() + "/" + getConsumerUtil().getConsumerBundle().getString("url.findDocumentosSolicitacao");
    }

    public String getUrlSaveSolicitacao(){
        return getUrlRoot() + getController() + "/" + getConsumerUtil().getConsumerBundle().getString("url.saveSolicitacao");
    }

    public String getUrlEditSolicitacao(){
        return getUrlRoot() + getController() + "/" + getConsumerUtil().getConsumerBundle().getString("url.editSolicitacao");
    }

    public String getUrlFindCategoria() {
        return getUrlRoot() + getController() + "/" + getConsumerUtil().getConsumerBundle().getString("url.findCategoriaSolicitacao");
    }

    public String getUrlfindTiposSolicitcao() {
        return getUrlRoot() + getController() + "/" + getConsumerUtil().getConsumerBundle().getString("url.findTiposSolicitcao");
    }

    public String getUrlfindByIdCategoria() {
        return getUrlRoot() + getController() + "/" + getConsumerUtil().getConsumerBundle().getString("url.findCategoriaById");
    }

    public String getUrlfindByIdTipoSolicitacao() {
        return getUrlRoot() + getController() + "/" + getConsumerUtil().getConsumerBundle().getString("url.findTipoSolicitacaoById");
    }

    public String getUrlfindBySiglaTipoSolicitacao() {
        return getUrlRoot() + getController() + "/" + getConsumerUtil().getConsumerBundle().getString("url.findTipoSolicitacaoBySigla");
    }

    public String getUrlDetalhesSolicitacao(){
        return getUrlRoot() + getController() + "/" + getConsumerUtil().getConsumerBundle().getString("url.detalhesSolicitacao");
    }

}
