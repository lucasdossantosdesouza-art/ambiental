package br.gov.ms.imasul.siriema.mb;

import java.util.ArrayList;
import java.util.List;

import javax.ejb.EJB;
import javax.enterprise.context.ConversationScoped;
import javax.inject.Named;

import br.gov.ms.imasul.siriema.bo.ITipoProcessoAdministrativoBO;
import br.gov.ms.imasul.siriema.entity.TipoProcessoAdministrativo;
import br.gov.ms.imasul.siriema.entity.TipoProcessoAdministrativoDocumento;
import br.gov.ms.sgi.crud.exception.SGIException;
import br.gov.ms.sgi.crud.view.mb.BaseMB;

@Named
@ConversationScoped
public class TipoProcessoAdministrativoMB extends BaseMB<TipoProcessoAdministrativo> {
	
	@EJB ITipoProcessoAdministrativoBO tipoProcessoAdministrativoBO;
	
	TipoProcessoAdministrativoDocumento tipoProcessoAdministrativoDocumento = new TipoProcessoAdministrativoDocumento();
	List<TipoProcessoAdministrativoDocumento> listTipoProcessoAdministrativoDocumento = new ArrayList<TipoProcessoAdministrativoDocumento>();
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	@Override
	public String viewNew() {
		beginConversation();
		return super.viewNew();
	}
	
	@Override
	public String viewEdit() {
		listTipoProcessoAdministrativoDocumento.addAll(this.model.getTipoProcessoAdministrativoDocumentos());
		return super.viewEdit();
	}

	@Override
	public String viewDetail() {
		listTipoProcessoAdministrativoDocumento.addAll(this.model.getTipoProcessoAdministrativoDocumentos());
		return super.viewDetail();
	}

	@Override
	public String save() {
		try {
			validacaoUtil.assertRequired(this.model.getNome(), "Nome - Preenchimento obrigatório")
				.assertRequired(this.model.getSigla(), "Sigla - Preenchimento obrigatório")
				.assertRequired(this.model.getCategoria(), "Categoria do Processo - Preenchimento obrigatório")
				.assertRequired(this.model.getFluxo(), "Fluxo - Preenchimento obrigatório")
				.assertRequired(this.model.getPrazo(), "Prazo para cumprimento do Ofício de Pendência (dias) - Preenchimento obrigatório")
				.assertRequired(this.model.getPrazoConfirmacaoEmail(), "Prazo para confirmação do recebimento de e-mail (dias) - Preenchimento obrigatório")
				.assertRequired(this.model.getLimiteOficio(), "Limite para criação de Ofícios de Pendência - Preenchimento obrigatório");
			
			if(this.listTipoProcessoAdministrativoDocumento.isEmpty()){
				validacaoUtil.assertRequired(this.model.getNome(), "É obrigatório adicionar pelo menos um Documento.");
			}

			if (!validacaoUtil.isValid()){
				return null;
			}
			
			model = tipoProcessoAdministrativoBO.save(model, listTipoProcessoAdministrativoDocumento);
		} catch (SGIException e) {
			e.printStackTrace();
			facesUtil.addMessage(e);
			return null;
		}
		return super.save();
	}
	
	public void addDocumentoTipoProcessoAdministrativo() {
		validacaoUtil.assertRequired(tipoProcessoAdministrativoDocumento.getDocumento(), "Documento - Preenchimento obrigatório")
		.assertRequired(tipoProcessoAdministrativoDocumento.getObrigatorio(), "Documento obrigatório - Preenchimento obrigatório");
		
		if (!validacaoUtil.isValid()) return;
		
		for(TipoProcessoAdministrativoDocumento documento : listTipoProcessoAdministrativoDocumento) {
			if(documento.getDocumento().equals(this.tipoProcessoAdministrativoDocumento.getDocumento())) {
				this.facesUtil.addErrorMessage(null, "Documento ja foi adicionado.");
				return;
			}
		}
		
		listTipoProcessoAdministrativoDocumento.add(this.tipoProcessoAdministrativoDocumento);
		tipoProcessoAdministrativoDocumento = new TipoProcessoAdministrativoDocumento();
	}
	
	public void deleteDocumentoTipoProcessoAdministrativo(TipoProcessoAdministrativoDocumento tipoProcessoAdministrativoDocumento){
		this.listTipoProcessoAdministrativoDocumento.remove(tipoProcessoAdministrativoDocumento);
	}
	
	public TipoProcessoAdministrativoDocumento getTipoProcessoAdministrativoDocumento() {
		return tipoProcessoAdministrativoDocumento;
	}

	public void setTipoProcessoAdministrativoDocumento(
			TipoProcessoAdministrativoDocumento tipoProcessoAdministrativoDocumento) {
		this.tipoProcessoAdministrativoDocumento = tipoProcessoAdministrativoDocumento;
	}

	public List<TipoProcessoAdministrativoDocumento> getListTipoProcessoAdministrativoDocumento() {
		return listTipoProcessoAdministrativoDocumento;
	}

	public void setListTipoProcessoAdministrativoDocumento(
			List<TipoProcessoAdministrativoDocumento> listTipoProcessoAdministrativoDocumento) {
		this.listTipoProcessoAdministrativoDocumento = listTipoProcessoAdministrativoDocumento;
	}
}
