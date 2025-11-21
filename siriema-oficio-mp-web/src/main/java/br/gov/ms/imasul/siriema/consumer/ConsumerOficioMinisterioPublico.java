package br.gov.ms.imasul.siriema.consumer;


import br.gov.ms.imasul.siriema.annotation.EnableClientResponseInterceptor;
import br.gov.ms.imasul.siriema.bo.BaseConsumer;
import br.gov.ms.imasul.siriema.entity.DocumentoOficioMinisterioPublico;
import br.gov.ms.imasul.siriema.entity.OficioMinisterioPublico;
import br.gov.ms.imasul.siriema.util.ConsumerUtil;

import javax.annotation.PostConstruct;
import javax.inject.Inject;
import javax.inject.Named;
import java.io.Serializable;
import java.util.List;

@Named
public class ConsumerOficioMinisterioPublico extends BaseConsumer<OficioMinisterioPublico> implements Serializable{

	@Inject
	private ConsumerUtil<OficioMinisterioPublico> consumerUtilOficio;

	@Inject
	private ConsumerUtil<DocumentoOficioMinisterioPublico> consumerUtilDocumento;

	public ConsumerOficioMinisterioPublico() {
		super("oficio-mp/externo");
	}

	@PostConstruct
	public void init(){
		setConsumerUtil(consumerUtilOficio);
		consumerUtil.setClasse(OficioMinisterioPublico.class);
		consumerUtilOficio.setClasse(OficioMinisterioPublico.class);
		consumerUtilDocumento.setClasse(DocumentoOficioMinisterioPublico.class);
		setPorta("9057");
	}

	@EnableClientResponseInterceptor
	public List<DocumentoOficioMinisterioPublico> getDocumentosOficioByOficio(OficioMinisterioPublico oficio)
			throws Exception  {
		String url = getUrlFindDocumentosOficio();
		return consumerUtilDocumento.getListResultByExecuteGetPathVariable(oficio.getId(), url, getPorta());
	}

	@EnableClientResponseInterceptor
	public OficioMinisterioPublico getOficioSituacaoEmRetificacao (OficioMinisterioPublico oficio)
			throws Exception {
			String url = getUrlAlterarSituacaoOficio();
				 return  consumerUtilOficio.getSingleResultByExecutePutPathVariable(oficio.getId(), url, getPorta());

	}

	@Override
	public OficioMinisterioPublico save(OficioMinisterioPublico model) {
		try {
			return consumerUtil.getSingleResultByExecutePostJson(getJsonModel(model), getUrlSave(), getPorta());
		} catch (Exception e) {
			e.printStackTrace();
			return null;
		}
	}

	@EnableClientResponseInterceptor
	public OficioMinisterioPublico setSituacaoCriadoAfterCancel (OficioMinisterioPublico oficio)
			throws Exception {
		String url = getCancelarEdicao();
			return consumerUtilOficio.getSingleResultByExecutePutPathVariable(oficio.getId(),url, getPorta());
	}

	private String getCancelarEdicao() {
		return getUrlRoot() + getController() + "/" + getConsumerUtil().getConsumerBundle().getString("url.setSituacaoEmCriado");
	}

	private String getUrlAlterarSituacaoOficio() {
		return getUrlRoot() + getController() + "/" + getConsumerUtil().getConsumerBundle().getString("url.setSituacaoEmRetificacao");
	}

	public String getUrlFindDocumentosOficio(){
		return getUrlRoot() + getController() + "/" + getConsumerUtil().getConsumerBundle().getString("url.findDocumentos");
	}

}
