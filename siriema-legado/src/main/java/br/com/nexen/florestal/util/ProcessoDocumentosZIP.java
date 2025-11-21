package br.com.nexen.florestal.util;

import br.com.nexen.florestal.model.Processo;
import br.com.nexen.florestal.model.ProcessoDocumento;
import org.apache.commons.io.FilenameUtils;
import org.apache.log4j.Logger;

import javax.naming.Context;
import javax.naming.InitialContext;
import javax.naming.NamingException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.*;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

public class ProcessoDocumentosZIP {

    private String zipName = null;
    private File zip = null;
    private String LOCAL_DIR;//"/home/btoledo/git/siriema/siriema-web/src/main/webapp/data";

    private String path;// = "/home/btoledo/tmp";

    private final static Logger logger = Logger.getRootLogger();

    public ProcessoDocumentosZIP(Integer idProcesso){
        Processo processo = Processo.findByPrimaryKey(idProcesso);
        List<ProcessoDocumento> processoDocumento = ProcessoDocumento.findAllByProcesso(processo);
        try {
            getRootPath();
            createZipFile(processo, processoDocumento);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void getRootPath() {
        Context ctx;
        try {
            ctx = new InitialContext();
            LOCAL_DIR = (String) ctx.lookup("java:app/data/root");
            path = (String) ctx.lookup("java:app/data/temp");
        } catch (NamingException e) {
            logger.error(e.getMessage(),e);
        }
    }

    public void createZipFile(Processo processo, List<ProcessoDocumento> processoDocumentos) throws Exception {

        try {
            FileOutputStream fileOutputStream = new FileOutputStream(path +"/"+buildZipName(processo));
            ZipOutputStream zipOutputStream = new ZipOutputStream(fileOutputStream);
            List<File> fileDocumentos = new ArrayList<>();

            Iterator<ProcessoDocumento> iterator = processoDocumentos.iterator();
            while(iterator.hasNext()){
                ProcessoDocumento pd = iterator.next();
                if(pd.getArquivo()==null){
                    iterator.remove();
                }
            }
            fileDocumentos.addAll(getArquivos(processoDocumentos));

            for(File arq : fileDocumentos){

                final String nameWithouExtensionFile = FilenameUtils.removeExtension(arq.getName());
                final String extensionFile = FilenameUtils.getExtension(arq.getName());

                zipOutputStream.putNextEntry(new ZipEntry( nameWithouExtensionFile + "_" + DataUtil.getDataArquivo(new Date()) + "." +extensionFile));
                FileInputStream fileInputStream = new FileInputStream(LOCAL_DIR + arq );

                int content;
                while ((content = fileInputStream.read()) != -1) {
                    zipOutputStream.write( content );
                }

                zipOutputStream.closeEntry();

            }
            zipOutputStream.closeEntry();
            zipOutputStream.close();

            zip = new File(path +"/"+zipName);

        } catch (Exception e) {
            e.printStackTrace();
            throw new Exception("Ocorreu um erro durante a criação do arquivo .zip");
        }

    }

    private String buildZipName(Processo processo) {
        zipName = processo.getNumero().replace("/","-");
        zipName += ".zip";

        return zipName;
    }

    private List<File> getArquivos(List<ProcessoDocumento> processoDocumentos) {
        List<File> fileDocumentos = new ArrayList<>();
        List<String> documentoProcesso = montaListaDeArquivos(processoDocumentos);
        for (String arq :documentoProcesso) {
            fileDocumentos.add(new File(arq));
        }
        return fileDocumentos;
    }

    public List<String> montaListaDeArquivos(List<ProcessoDocumento> processoDocumentos){
        List<String> arquivosProcesso = new ArrayList<>();
        for (ProcessoDocumento processoDocumento : processoDocumentos) {
            arquivosProcesso.add(processoDocumento.getArquivo());
        }
        return arquivosProcesso;
    }

    public File getZip() {
        return zip;
    }

    public void setZip(File zip) {
        this.zip = zip;
    }
}
