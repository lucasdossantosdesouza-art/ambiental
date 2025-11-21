package br.gov.ms.imasul.siriema.mb;

import java.util.List;

import javax.ejb.EJB;
import javax.ejb.EJBException;
import javax.enterprise.context.ConversationScoped;
import javax.inject.Inject;
import javax.inject.Named;
import javax.transaction.RollbackException;

import org.primefaces.model.UploadedFile;

import br.gov.ms.imasul.siriema.bo.IAproximacaoBO;
import br.gov.ms.imasul.siriema.bo.IInformacaoComplementarBO;
import br.gov.ms.imasul.siriema.entity.Aproximacao;
import br.gov.ms.imasul.siriema.entity.InformacaoComplementar;
import br.gov.ms.sgi.crud.exception.SGIException;
import br.gov.ms.sgi.crud.view.mb.BaseMB;
import br.gov.ms.sgi.crud.view.mb.UploadMB;

/**
 * 
 */
@Named
@ConversationScoped
public class InformacaoComplementarMB extends BaseMB<InformacaoComplementar> {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	@EJB
	private IInformacaoComplementarBO informacaoComplementarBO;
	
	private UploadedFile shapeFileSHP;
	private UploadedFile shapeFileDBF;
	private UploadedFile shapeFileSHX;
	
	@EJB
	private IAproximacaoBO aproximacaoBO;
	
	@Inject
	private UploadMB uploadMB;
	
	@Override
	public String viewNew() {
		beginConversation();
		
		//Pega a primeira aproximação
		List<Aproximacao> aproximacoes = aproximacaoBO.findAll(Aproximacao.class, "numero");
		//Caso não existam aproximações, não deixa criar Informações Complementares
		if(aproximacoes == null || aproximacoes.size() < 1){
			this.facesUtil.addInfoMessage(null, "Impossível criar Informação Complementar sem nenhuma Aproximação cadastrada.");
			return viewDefault(true);
		}
		
		return super.viewNew();
	}
	
	@Override
	public List<InformacaoComplementar> getList() {
		try {
			if (list == null) {
				list = informacaoComplementarBO.getOrderedList();
			}
		} catch (SGIException e) {
			facesUtil.addMessage(e);
		}
		return list;		
	}
	
	public String save() {
		String shapeFileSHP = model.getShapeFileSHP();
		String shapeFileDBF = model.getShapeFileDBF();
		String shapeFileSHX = model.getShapeFileSHX();
		try {
			handleUpload();
			informacaoComplementarBO.save(model);
			//Apagando arquivos antigos de upload
			removeOldUploas(shapeFileSHP, shapeFileDBF, shapeFileSHX);
			endConversation();
		} catch (SGIException e) {
			removeOldUploas(shapeFileSHP, shapeFileDBF, shapeFileSHX);
			this.facesUtil.addMessage(e);
			return null;
		}
		return viewDefaultRedirect();
	}
	
	/**
	 * Método para remover arquivos antigos do upload após subir um novo arquivo
	 * @param shapeFileSHP
	 * @param shapeFileDBF
	 * @param shapeFileSHX
	 * @param shapeFilePRJ
	 */
	private void removeOldUploas(String shapeFileSHP, String shapeFileDBF, String shapeFileSHX){
		if(shapeFileSHP != null && !shapeFileSHP.equals(model.getShapeFileSHP())){
			uploadMB.removeFile(shapeFileSHP);
		}
		if(shapeFileDBF != null && !shapeFileDBF.equals(model.getShapeFileDBF())){
			uploadMB.removeFile(shapeFileDBF);
		}
		if(shapeFileSHX != null && !shapeFileSHX.equals(model.getShapeFileSHX())){
			uploadMB.removeFile(shapeFileSHX);
		}
	}
	
	@Override
	public String delete() {
		try {
			String shapeFileSHP = model.getShapeFileSHP();
			String shapeFileDBF = model.getShapeFileDBF();
			String shapeFileSHX = model.getShapeFileSHX();
			
			informacaoComplementarBO.delete(model);
			
			//Caso tenha deletado com sucesso, remove os arquivos em anexo
			if (shapeFileSHP != null)
				uploadMB.removeFile(shapeFileSHP);
			if (shapeFileDBF != null)
				uploadMB.removeFile(shapeFileDBF);
			if (shapeFileSHX != null)
				uploadMB.removeFile(shapeFileSHX);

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

	/**
	 * @return the shapeFileSHP
	 */
	public UploadedFile getShapeFileSHP() {
		return shapeFileSHP;
	}

	/**
	 * @param shapeFileSHP the shapeFileSHP to set
	 */
	public void setShapeFileSHP(UploadedFile shapeFileSHP) {
		this.shapeFileSHP = shapeFileSHP;
	}

	/**
	 * @return the shapeFileDBF
	 */
	public UploadedFile getShapeFileDBF() {
		return shapeFileDBF;
	}

	/**
	 * @param shapeFileDBF the shapeFileDBF to set
	 */
	public void setShapeFileDBF(UploadedFile shapeFileDBF) {
		this.shapeFileDBF = shapeFileDBF;
	}

	/**
	 * @return the shapeFileSHX
	 */
	public UploadedFile getShapeFileSHX() {
		return shapeFileSHX;
	}

	/**
	 * @param shapeFileSHX the shapeFileSHX to set
	 */
	public void setShapeFileSHX(UploadedFile shapeFileSHX) {
		this.shapeFileSHX = shapeFileSHX;
	}

}