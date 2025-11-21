package br.gov.ms.imasul.siriema.integracao.wrapper;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.io.Serializable;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

import org.apache.commons.io.FileUtils;
import org.codehaus.jackson.JsonParseException;

import com.google.gson.GsonBuilder;

public class IntegracaoSicarWrapper implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	public IntegracaoSicarWrapper() {
	}
	
	public IntegracaoSicarWrapper(Double versao, OrigemWrapper origem,
			CadastranteWrapper cadastrante, ImovelWrapper imovel,
			List<PropPossConcWrapper> proprietariosPosseirosConcessionarios,
			List<DocumentoWrapper> documentos, List<InformacaoWrapper> informacoes,
			List<GeoWrapper> geo) {
		super();
		this.versao = versao;
		this.origem = origem;
		this.cadastrante = cadastrante;
		this.imovel = imovel;
		this.proprietariosPosseirosConcessionarios = proprietariosPosseirosConcessionarios;
		this.documentos = documentos;
		this.informacoes = informacoes;
		this.geo = geo;
	}

	private Double versao;
	
	private OrigemWrapper origem;
	
	private CadastranteWrapper cadastrante;
	
	private ImovelWrapper imovel;
	
	private List<PropPossConcWrapper> proprietariosPosseirosConcessionarios;
	
	private List<DocumentoWrapper> documentos;
	
	private List<InformacaoWrapper> informacoes;
	
	private List<GeoWrapper> geo;

	public Double getVersao() {
		return versao;
	}

	public void setVersao(Double versao) {
		this.versao = versao;
	}

	public OrigemWrapper getOrigem() {
		return origem;
	}

	public void setOrigem(OrigemWrapper origem) {
		this.origem = origem;
	}

	public CadastranteWrapper getCadastrante() {
		return cadastrante;
	}

	public void setCadastrante(CadastranteWrapper cadastrante) {
		this.cadastrante = cadastrante;
	}

	public ImovelWrapper getImovel() {
		return imovel;
	}

	public void setImovel(ImovelWrapper imovel) {
		this.imovel = imovel;
	}

	public List<PropPossConcWrapper> getProprietariosPosseirosConcessionarios() {
		return proprietariosPosseirosConcessionarios;
	}

	public void setProprietariosPosseirosConcessionarios(
			List<PropPossConcWrapper> proprietariosPosseirosConcessionarios) {
		this.proprietariosPosseirosConcessionarios = proprietariosPosseirosConcessionarios;
	}

	public List<DocumentoWrapper> getDocumentos() {
		return documentos;
	}

	public void setDocumentos(List<DocumentoWrapper> documentos) {
		this.documentos = documentos;
	}

	public List<InformacaoWrapper> getInformacoes() {
		return informacoes;
	}
	
	public void setInformacoes(List<InformacaoWrapper> informacoes) {
		this.informacoes = informacoes;
	}

	public List<GeoWrapper> getGeo() {
		return geo;
	}
	
	public void setGeo(List<GeoWrapper> geo) {
		this.geo = geo;
	}
	
	public File getZipFileWithJson(String location, String numeroCAR) throws JsonParseException, IOException{
		String json = new GsonBuilder().create().toJson(this);
		
		String directory = location+"/INTEGRACAO_SICAR/"+numeroCAR+"/";
		File zip = new File(location+"/INTEGRACAO_SICAR/"+numeroCAR+"/"+numeroCAR+".car");
		
		File file = new File(directory);
		if(!file.exists()){
			file.mkdirs();
		}
		
		File jsonFileTempToTreat = new File(location+"/INTEGRACAO_SICAR/"+numeroCAR+"/"+numeroCAR+"temp");
		File jsonFileToSend = new File(location+"/INTEGRACAO_SICAR/"+numeroCAR+"/"+numeroCAR);
		
		if(!jsonFileTempToTreat.exists()){
			jsonFileTempToTreat.createNewFile();
		}
		
		if(!jsonFileToSend.exists()){
			jsonFileToSend.createNewFile();
		}
		
		FileOutputStream fos = new FileOutputStream(jsonFileTempToTreat);
		fos.write(json.getBytes());
		fos.close();
		
		String content = FileUtils.readFileToString(jsonFileTempToTreat, "UTF-8");
		FileUtils.write(jsonFileTempToTreat, content, "UTF-8");
		
		treatJsonFile(jsonFileTempToTreat, jsonFileToSend);
		
		
		FileInputStream in = new FileInputStream(jsonFileToSend);

	     // out put file 
        ZipOutputStream out = new ZipOutputStream(new FileOutputStream(zip));

        // name the file inside the zip  file 
        out.putNextEntry(new ZipEntry(numeroCAR)); 

        // buffer size
        byte[] b = new byte[1024];
        int count;

        while ((count = in.read(b)) > 0) {
            out.write(b, 0, count);
        }
        
        out.flush();
        out.close();
        in.close();
     
        jsonFileToSend.deleteOnExit();
        
		return zip;
	}

	/**
	 * O GeoJson estava vindo com uma ["] no inicio e outra no final e isso estava gerando um erro ao enviar para integração,
	 * para corrigir o problema foi concatenado uma string GEO[ no inicio e outra no final do geoJson (]GEO).
	 * */
	private File treatJsonFile(File jsonFileTemp, File newJsonFile) {
		 try {  
	            FileReader i = new FileReader(jsonFileTemp);  
	            FileWriter o = new FileWriter(newJsonFile);  
	            BufferedReader br = new BufferedReader(i);  
	            PrintWriter out = new PrintWriter(o);  
	            String linha;  
	            while ((linha = br.readLine()) != null){  
	                linha = linha.replace("\\", "")
	                			.replace("\"GEO[", "")
	                			.replace("]GEO\"", "");
	                out.println(linha);  
	            }  
	            out.flush();  
	            i.close();  
	            o.close();
	            jsonFileTemp.deleteOnExit();
	            return newJsonFile;
	        } catch (Exception e) {  
	            return null;  
	        }  
	}
}
