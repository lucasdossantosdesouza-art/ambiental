package br.gov.ms.imasul.siriema.util;

import br.gov.ms.sgi.crud.view.util.FacesUtil;
import org.primefaces.model.DefaultStreamedContent;

import javax.enterprise.context.ConversationScoped;
import javax.faces.context.FacesContext;
import javax.inject.Inject;
import javax.inject.Named;
import javax.servlet.ServletContext;
import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

@Named
@ConversationScoped
public class FileDownloadUtil implements Serializable {

    @Inject
    FacesUtil facesUtil;

    public InputStream getFileByPath(String file){
        try {

            return ((ServletContext) FacesContext.getCurrentInstance().getExternalContext().getContext()).getResourceAsStream(file);

        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public DefaultStreamedContent downloadFile(String file) throws IOException {
        Path path = Paths.get(file);
        try {
            DefaultStreamedContent defaultStreamedContent = new DefaultStreamedContent(getFileByPath(file), Files.probeContentType(path), path.getFileName().toString());
            return defaultStreamedContent;
        }catch (NullPointerException e){
            facesUtil.addErrorMessage(null, "Ocorreu um erro ao realizar o download do arquivo.");
            return null;
        }
    }

}
