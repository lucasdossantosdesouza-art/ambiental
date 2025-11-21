package br.gov.ms.imasul.siriema.util;

import br.gov.ms.imasul.siriema.bo.IProcessoAdministrativoDocumentoBO;
import br.gov.ms.imasul.siriema.bo.IProcessoOutorgaBO;
import br.gov.ms.imasul.siriema.entity.*;
import br.gov.ms.sgi.crud.exception.SGIException;
import br.gov.ms.sgi.crud.view.util.UploadUtil;

import javax.ejb.EJB;
import javax.inject.Inject;
import javax.inject.Named;
import java.io.File;
import java.io.Serializable;
import java.lang.reflect.Field;
import java.util.List;

@Named
public class OutorgaCopyUtil implements Serializable{

    @Inject UploadUtil uploadUtil;

    @EJB IProcessoAdministrativoDocumentoBO processoAdministrativoDocumentoBO;

    @EJB IProcessoOutorgaBO processoOutorgaBO;

    private Object builObjectClean(Object obj) {
        Class<?> classe = obj.getClass();
        Field[] fields = classe.getDeclaredFields();

        obj = cleanObject(obj, fields);


        Class<?> superclass = classe;

        while (superclass != null){

            if (superclass != null){
                obj = cleanObject(obj, superclass.getDeclaredFields());
            }

            superclass = superclass.getSuperclass();
        }

        return obj;
    }

    private Object cleanObject(Object obj, Field[] fields){
        String nameField = "";
        for (Field field : fields){
            nameField = field.getName();
            field.setAccessible(true);
            try {

                field.set(obj, null);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return obj;
    }

    public List<ProcessoAdministrativoDocumento> copyDocumentsOutorgaRequired(List<ProcessoAdministrativoDocumento> docsNew, Outorga newOutorga) throws CloneNotSupportedException {
        copyDocuments(newOutorga.getProcessoOutorgaPreventiva().getProcessoAdministrativoDocumentos(), docsNew);
        newOutorga.setArquivosCopiado(true);
        processoOutorgaBO.save(newOutorga);
        return docsNew;
    }

    public List<ProcessoAdministrativoDocumento> copyDocuments(List<ProcessoAdministrativoDocumento> documentsOldOutorga, List<ProcessoAdministrativoDocumento> documentsNewOutorga) throws CloneNotSupportedException {

        for (ProcessoAdministrativoDocumento docOld: documentsOldOutorga) {
            for (ProcessoAdministrativoDocumento docNew : documentsNewOutorga) {
                if (docOld.getDocumento().getId() == docNew.getDocumento().getId()){
                    docNew = clearValuesOldProcessoAdmDocumento(docNew);
                    docNew = setNewValues(docOld, docNew);
                    processoAdministrativoDocumentoBO.save(docNew);
                }
            }
        }
        return documentsNewOutorga;
    }

    private Documento cloneDocumento(Documento documento) throws CloneNotSupportedException {
        return (Documento) documento.clone();
    }

    private ProcessoAdministrativoDocumento cloneProcessoAdministrativoDocumento(ProcessoAdministrativoDocumento documento)
            throws CloneNotSupportedException {
        return (ProcessoAdministrativoDocumento) documento.clone();
    }

    private ProcessoAdministrativoDocumento setNewValues(ProcessoAdministrativoDocumento processoDocOld, ProcessoAdministrativoDocumento processoDocNew) {
        processoDocNew = cloneArquivoProcessoOutorga(processoDocOld, processoDocNew);
        processoDocNew.setAnexoClonado(true);
        processoDocNew.setAnexoOriginalAlterado(false);
        return processoDocNew;
    }

    private ProcessoAdministrativoDocumento clearValuesOldProcessoAdmDocumento(ProcessoAdministrativoDocumento processoDoc) {
        processoDoc.setId(null);
        return processoDoc;
    }

    private void clearValuesOldDocumento(Documento documento) {
        documento.setId(null);
    }

    public Outorga buildNewOutorgaBasingOld(Outorga oldOutorga) throws CloneNotSupportedException {
        Outorga newOutorga = (Outorga) oldOutorga.clone();
        return newOutorga;
    }

    public ProcessoAdministrativoDocumento cloneArquivoProcessoOutorga(ProcessoAdministrativoDocumento processoDocumentoOld, ProcessoAdministrativoDocumento processoDocumentoNew) throws SGIException {
        try{
            String path = processoDocumentoOld.getArquivo();
            if (path != null){
                path = uploadUtil.save(getFileByNameArq(path));
                processoDocumentoNew.setArquivo(path);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return processoDocumentoNew;
    }

    private File getFileByNameArq(String arq){
        return new File(uploadUtil.getDataPath()+ arq);
    }
}
