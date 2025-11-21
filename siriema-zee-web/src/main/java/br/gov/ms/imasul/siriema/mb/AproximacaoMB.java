
package br.gov.ms.imasul.siriema.mb;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.regex.Pattern;

import javax.ejb.EJB;
import javax.ejb.EJBException;
import javax.enterprise.context.ConversationScoped;
import javax.faces.event.PhaseId;
import javax.inject.Inject;
import javax.inject.Named;
import javax.transaction.RollbackException;

import org.primefaces.event.FileUploadEvent;
import org.primefaces.model.UploadedFile;

import br.gov.ms.imasul.siriema.bo.IAproximacaoBO;
import br.gov.ms.imasul.siriema.entity.Aproximacao;
import br.gov.ms.imasul.siriema.entity.AproximacaoMaterial;
import br.gov.ms.imasul.siriema.entity.AproximacaoProduto;
import br.gov.ms.imasul.siriema.entity.PessoaFisica;
import br.gov.ms.imasul.siriema.util.GeoUtil;
import br.gov.ms.sgi.crud.exception.SGIException;
import br.gov.ms.sgi.crud.view.mb.BaseMB;
import br.gov.ms.sgi.crud.view.mb.UploadMB;

/**
 * 
 */
@Named
@ConversationScoped
public class AproximacaoMB extends BaseMB<Aproximacao> {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private UploadedFile material;
	
	@EJB
	private IAproximacaoBO aproximacaoBO;
	
	private AproximacaoMaterial aproximacaoMaterial = new AproximacaoMaterial();
	
	private AproximacaoMaterial selectedMaterial = new AproximacaoMaterial();
	
	private List<AproximacaoMaterial> aproximacaoMateriais = new ArrayList<AproximacaoMaterial>();
	
	private List<AproximacaoMaterial> materiaisIncluidos = new ArrayList<AproximacaoMaterial>();
	
	private List<AproximacaoMaterial> materiaisExcluidos = new ArrayList<AproximacaoMaterial>();
	
	private AproximacaoProduto aproximacaoProduto = new AproximacaoProduto();
	
	private AproximacaoProduto selectedProduto = new AproximacaoProduto();
	
	private List<AproximacaoProduto> aproximacaoProdutos = new ArrayList<AproximacaoProduto>();
	
	@Inject
	private PessoaFisicaMB pessoaFisicaMB;
	
	@Inject
	private UploadMB uploadMB;
	
	@Inject
	private GeoUtil geoUtil;
	
	private Boolean editar = false;
	
	public String getViewMap(){
		String url = "";
		if(model.getId() != null){
			url = geoUtil.getTokenZee("cts", model.getId());
		}
		return "/sisla/ferramentas_sisla/webservices/visualiza_zee.php?token=" + url;
	}
	
	@Override
	public String save(Boolean endConversation) {
		
		int quantidadeMensagem = 0;
		
		try {
			// remove os arquivos dos materiais que foram excluidos na tela
			try {
				for (AproximacaoMaterial ap : materiaisExcluidos) {
					uploadMB.removeFile(ap.getMaterial());
				}
				
			} catch(Exception e) {}
			if(validarDatasInicioTermino()){
				aproximacaoBO.save(model, aproximacaoMateriais, aproximacaoProdutos);
				//Adicionando nova aproximação no SISLA
				if(model.getId() != null && model.getNumero() != null){
					geoUtil.removerAproximacao(model.getId());
					geoUtil.inserirAproximacao(model.getId(), model.getNumero());
				}
				endConversation();				
			}else{
				this.facesUtil.addWarningMessage(null, "Mês/Ano de Término não pode ser uma data anterior a Mês/Ano de Início");
				quantidadeMensagem++;
			}
		} catch (SGIException e) {
			this.facesUtil.addMessage(e);
			quantidadeMensagem++;
		}
		if(quantidadeMensagem > 0){
			return null;
		}else{
			return viewDefaultRedirect();			
		}
	}
	
	private boolean validarDatasInicioTermino(){
		
		if( this.model.getMesAnoTermino() != null){
			
			String[] mesAnoTermino = this.model.getMesAnoTermino().split(Pattern.quote("/"));
			Integer mesTermino = Integer.valueOf(mesAnoTermino[0]);
			Integer anoTermino = Integer.valueOf(mesAnoTermino[1]);
			
			String[] mesAnoInicio = this.model.getMesAnoInicio().split(Pattern.quote("/"));
			Integer mesInicio = Integer.valueOf(mesAnoInicio[0]);
			Integer anoInicio = Integer.valueOf(mesAnoInicio[1]);
			
			if(anoTermino < anoInicio){
				return false;
			}else if(anoTermino.equals(anoInicio)){
				if(mesTermino < mesInicio){
					return false;
				}else{
					return true;
				}
			}else{
				return true;
			}
			
		}else{
			return true;	
		}
	}
	
	@Override
	public String viewNew() {
		beginConversation();
		return super.viewNew();
	}
	
	public void addAproximacaoMaterial() {
		if (!validacaoUtil.assertRequired(aproximacaoMaterial.getMaterial(), "Material Utilizado - Campo obrigatório.", "tabAproximacao:attr_arquivoMaterialUtilizado")
			.assertRequired(aproximacaoMaterial.getDescritivo(), "Descritivo - Campo obrigatório.", "tabAproximacao:attr_descritivoMaterial").isValid())
			return;
		
		aproximacaoMaterial.setDataInclusao(new Date());
		aproximacaoMaterial.setTecnicoInclusao(getSessionTecnico());
		
		aproximacaoMateriais.add(aproximacaoMaterial);
		
		materiaisIncluidos.add(aproximacaoMaterial);
		
		aproximacaoMaterial = new AproximacaoMaterial();
		
	}
	
	public void uploadMateriais(FileUploadEvent event) throws SGIException {
		if (!PhaseId.INVOKE_APPLICATION.equals(event.getPhaseId())) {
	        event.setPhaseId(PhaseId.INVOKE_APPLICATION);
	        event.queue();
		} else {
	    	if (this.aproximacaoMaterial != null) {
				String path = aproximacaoMaterial.getMaterial();
				if (path != null) {
					path = uploadMB.doUploadWithReplace(event, path);
				} else {
					path = uploadMB.doUpload(event);
				}
				aproximacaoMaterial.setMaterial(path);
	    	}
		}
	}
	
	public void removeAproximacaoMaterial(AproximacaoMaterial aproximacaoMaterial) {
		aproximacaoMateriais.remove(aproximacaoMaterial);
		materiaisExcluidos.add(aproximacaoMaterial);
	}
	
	public void addAproximacaoProduto() {
		if (!validacaoUtil.assertRequired(aproximacaoProduto.getTipoProdutoAproximacao(), "Tipo de produto - Campo obrigatório.", "tabAproximacao:attr_tipoProdutoAproximacao" )
			.assertRequired(aproximacaoProduto.getDescritivo(), "Descritivo - Campo obrigatório.", "tabAproximacao:attr_descritivo").isValid())
			return;	
		
		for(AproximacaoProduto ap : aproximacaoProdutos) {
			
			if (ap.getTipoProdutoAproximacao().equals(aproximacaoProduto.getTipoProdutoAproximacao())) {
				facesUtil.addErrorMessage(null,  "Tipo de Produto já inserido na lista.");
				return;
			}			
		}
		
		aproximacaoProdutos.add(aproximacaoProduto);		
		aproximacaoProduto = new AproximacaoProduto();
	}
	
	
	@Override
	public String cancel() {
		try {
			// remove os arquivos dos materiais incluídos na tela
			for (AproximacaoMaterial ap : materiaisIncluidos) {
				uploadMB.removeFile(ap.getMaterial());
			}
			
		} catch(Exception e) {}
		endConversation();
		return super.cancel();
	}

	@Override
	public String viewEdit() {
		setupModel();
		setEditar(true);
		return super.viewEdit();
	}
	
	@Override
	public String viewDetail() {
		setupModel();
		return super.viewDetail();
	}

	private void setupModel() {
		aproximacaoMateriais = aproximacaoBO.getAproximacaoMateriais(model);
		aproximacaoProdutos = aproximacaoBO.getAproximacaoProdutos(model);
	}
	
	

	@Override
	public String delete() {
		try {

			// pegar os paths de todos os arquivos para exclusao caso o delete de certo
			List<String> paths = new ArrayList<String>();
			
			for (AproximacaoMaterial am : model.getAproximacaoMateriais()) {
				paths.add(am.getMaterial());
			}
			
			Integer idAproximacao = model.getId();

			aproximacaoBO.delete(model);

			for (String p : paths) {
				uploadMB.removeFile(p);
			}
			
			if(idAproximacao != null){
				geoUtil.removerAproximacao(idAproximacao);
			}

		} catch (SGIException e) {
			this.facesUtil.addErrorMessage(null,e.getMessage());
			return viewDefault();
		} catch (EJBException e) {
			RollbackException re = (RollbackException) e.getCause();
			if (re !=null) {
				this.facesUtil.addErrorMessage(null, "Este registro não pode ser excluído, pois pode estar associado a outro cadastro.");
			} else {
				this.facesUtil.addErrorMessage(null,e.getMessage());
			}
			return viewDefault();
		}

		//Definindo o model como null para que o crudBar desabilite o botão de excluir.
		model = null;

		this.facesUtil.addInfoMessage(null, "Item excluído com sucesso.");
		return viewDefault();
	}

	public void removeAproximacaoProduto(AproximacaoProduto aproximacaoProduto) {
		aproximacaoProdutos.remove(aproximacaoProduto);		
	}

	public UploadedFile getMaterial() {
		return material;
	}

	public void setMaterial(UploadedFile material) {
		this.material = material;
	}

	public AproximacaoMaterial getAproximacaoMaterial() {
		return aproximacaoMaterial;
	}

	public void setAproximacaoMaterial(AproximacaoMaterial aproximacaoMaterial) {
		this.aproximacaoMaterial = aproximacaoMaterial;
	}

	public List<AproximacaoMaterial> getAproximacaoMateriais() {
		return aproximacaoMateriais;
	}

	public void setAproximacaoMateriais(List<AproximacaoMaterial> aproximacaoMateriais) {
		this.aproximacaoMateriais = aproximacaoMateriais;
	}

	public AproximacaoProduto getAproximacaoProduto() {
		return aproximacaoProduto;
	}

	public void setAproximacaoProduto(AproximacaoProduto aproximacaoProduto) {
		this.aproximacaoProduto = aproximacaoProduto;
	}

	public List<AproximacaoProduto> getAproximacaoProdutos() {
		return aproximacaoProdutos;
	}

	public void setAproximacaoProdutos(List<AproximacaoProduto> aproximacaoProdutos) {
		this.aproximacaoProdutos = aproximacaoProdutos;
	}

	public PessoaFisica getSessionTecnico() throws SGIException {
		return (PessoaFisica) pessoaFisicaMB.getSessionPessoaFisica();		
	}

	public List<AproximacaoMaterial> getMateriaisIncluidos() {
		return materiaisIncluidos;
	}

	public void setMateriaisIncluidos(List<AproximacaoMaterial> materiaisIncluidos) {
		this.materiaisIncluidos = materiaisIncluidos;
	}

	public List<AproximacaoMaterial> getMateriaisExcluidos() {
		return materiaisExcluidos;
	}

	public void setMateriaisExcluidos(List<AproximacaoMaterial> materiaisExcluidos) {
		this.materiaisExcluidos = materiaisExcluidos;
	}

	public AproximacaoMaterial getSelectedMaterial() {
		return selectedMaterial;
	}

	public void setSelectedMaterial(AproximacaoMaterial selectedMaterial) {
		this.selectedMaterial = selectedMaterial;
	}

	public AproximacaoProduto getSelectedProduto() {
		return selectedProduto;
	}

	public void setSelectedProduto(AproximacaoProduto selectedProduto) {
		this.selectedProduto = selectedProduto;
	}

	public Boolean getEditar() {
		return editar;
	}

	public void setEditar(Boolean editar) {
		this.editar = editar;
	}

	/* (non-Javadoc)
	 * @see br.gov.ms.sgi.crud.view.mb.BaseMB#getList()
	 */
	@Override
	public List<Aproximacao> getList() {
		orderListBy = "numero";
		return super.getList();
	}

	


}
				