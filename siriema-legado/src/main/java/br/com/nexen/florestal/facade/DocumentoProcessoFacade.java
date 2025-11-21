package br.com.nexen.florestal.facade;

import br.com.nexen.florestal.model.*;
import br.com.nexen.florestal.util.SessionCollectionUtil;
import br.com.nexen.xfweb.exception.FacadeErrorException;
import br.com.nexen.xfweb.exception.FacadeException;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.exception.FacadeWarnException;
import br.com.nexen.xfweb.facade.EmptyFacade;
import br.com.nexen.xfweb.facade.XFacadeContext;
import br.com.nexen.xfweb.servlet.XRequest;
import br.com.nexen.xfweb.util.FacadeUtil;

import java.util.Date;
import java.util.Hashtable;
import java.util.Map;

public class DocumentoProcessoFacade extends EmptyFacade {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@SuppressWarnings("unchecked")
	@Override
	public void execute(XFacadeContext facadeContext) throws FacadeException, FacadeErrorException, FacadeWarnException, FacadeInfoException {
		
		Map<String, Object> fields = facadeContext.getFields();
		
		if(fields.get("pkDocumento")==null){
			FacadeUtil.sendAjaxMessage(facadeContext, "Favor informar o documento que está sendo entregue.");
		}
		
		if(fields.get("arquivo")==null){
			FacadeUtil.sendAjaxMessage(facadeContext, "Favor informar o arquivo digital do documento que está sendo entregue.");
		}

		Documento documento = null;
		Pessoa pessoaGRF = null;
		ProcessoDocumento processoDocumento = null;

		if(fields.get("pkDocumento") != null){
			if(fields.get("pkDocumento").toString().contains("_")){
				String[] values = fields.get("pkDocumento").toString().split("_");
				documento = Documento.findByPrimaryKey(Integer.valueOf(values[1])); //0 é pkpessoa, 1 pkdocumento
                pessoaGRF = Pessoa.findPessoaByPrimaryKey(Integer.valueOf(values[0]));
			} else if (fields.get("pkDocumento").toString().contains("-")) {
				String[] values = fields.get("pkDocumento").toString().split("-");
				documento = Documento.findByPrimaryKey(Integer.valueOf(values[1])); //0 é pkprocessoDocumento, 1 pkdocumento
				processoDocumento = ProcessoDocumento.findByPrimaryKey(Integer.valueOf(values[0]));
			}else{
				documento = Documento.findByPrimaryKey(Integer.valueOf(fields.get("pkDocumento").toString()));
			}
		}

		// Pega o processo
		Processo processo = (Processo) facadeContext.getRequest().getSession().getAttribute("processo");
		
		// Pega a colecao de documentos na memoria
		SessionCollectionUtil session = new SessionCollectionUtil(facadeContext);
		Map<String, ProcessoDocumento> processoDocumentos =(Map<String, ProcessoDocumento>) session.get("documentos");
		if(processoDocumentos==null){
			processoDocumentos = new Hashtable<String, ProcessoDocumento>();
			session.put("documentos",processoDocumentos);
		}
		
		ProcessoDocumento pd = new ProcessoDocumento();
		if (processoDocumento != null) {
			pd.setPkProcessoDocumento(processoDocumento.getPkProcessoDocumento());
		}
		pd.setDataRecebimento(processo.getTipoProcesso().getEmissaoLicenca().equals(TipoProcesso.EmissaoLicenca.Automatico) ? new Date() : null);
		pd.setDocumento(documento);
		pd.setStatus(ProcessoDocumento.PENDENTE);
		pd.setProcesso(processo);
		pd.setArquivo(fields.get("arquivo").toString());
		pd.setPessoaGRF(pessoaGRF);
		pd.setPrioritarioOrdenacao(processoDocumentos.get(pd.getKeyDocumentoParticipante()).isPrioritarioOrdenacao());

		if(pd.getDocumento() != null && processoDocumentos.get(pd.getDocumento().getPkDocumento()) != null){
			pd.setDocObrigatorio(processoDocumentos.get(pd.getDocumento().getPkDocumento()).isDocObrigatorio());
		}

		processoDocumentos.put(pd.getKeyDocumentoParticipante(), pd);
		facadeContext.getRequest().setRedirectType(XRequest.DISPATCH);
		FacadeUtil.sendAjaxMessage(facadeContext, fields.get("arquivo").toString());
	}
	
}
