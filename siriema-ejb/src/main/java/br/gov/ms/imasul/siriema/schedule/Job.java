package br.gov.ms.imasul.siriema.schedule;

import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.URL;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Properties;

import javax.annotation.Resource;
import javax.ejb.EJB;
import javax.ejb.LocalBean;
import javax.ejb.Schedule;
import javax.ejb.Stateless;

import br.com.nexen.xfweb.mail.XMail;
import br.gov.ms.imasul.siriema.mail.MailSenderUtil;
import br.gov.ms.imasul.siriema.util.JasperUtil;
import br.gov.ms.sgi.crud.dao.IBaseDAO;
import br.gov.ms.sgi.crud.exception.SGIInfoException;
import br.gov.ms.sgi.crud.exception.SGIWarnException;

@Stateless
@LocalBean
public class Job{
	
	@Resource(lookup="java:app/data/temp")
	private String path = null;
	
	private String caminhoRelatorio = null;
	
	@EJB IBaseDAO dao;
	
	private final static String filename = "META-INF/smtp.properties";
	
	private Properties prop = new Properties();

	/**
	 * Agendador anual que filtra todas as Pessoas que possuem TFM não pagos até R$5000 e os notifica através de e-mail
	 * enviando uma mensagem e um PDF com as informações da dívida.
	 * Esse verificador foi criado para ser rodado anualemnte porém não deve ser mais executado a partir de 2019.
	 *
	 */
//	@Schedule(year="*", month = "Dec", dayOfMonth = "30" ,hour = "10", minute = "45",info="AvisoTMF-verificarPendenciaVencida")
	@SuppressWarnings("unchecked")
	public void avisoTMF(){
		
		StringBuilder sql = new StringBuilder();
		
		sql.append("SELECT pd.pkpessoa, pd.nomePessoa, pd.email FROM dbo.f_estado INNER JOIN ")
			.append("dbo.f_pessoa AS pd ON dbo.f_estado.pkestado = pd.fkestado INNER JOIN ")
			.append("dbo.f_municipio ON pd.fkmunicipio = dbo.f_municipio.pkmunicipio RIGHT OUTER JOIN ")
			.append("dbo.f_tmf AS t INNER JOIN ")
			.append("dbo.f_caf AS cd ON cd.pkcaf = t.fkdestinatario INNER JOIN ")
			.append("dbo.f_caf AS cr ON cr.pkcaf = t.fkremetente ON pd.pkpessoa = cd.fkpessoa LEFT OUTER JOIN ")
			.append("dbo.f_pessoa AS pr ON cr.fkpessoa = pr.pkpessoa ")
			.append("WHERE(t.statusimpressao = 2 OR ")
			.append("t.statusimpressao = 3) AND (t.statuspagamento = 0) AND (t.valordevido < 5000) AND (t.dataimpressao IS NOT NULL) ")
			.append("GROUP BY pd.pkpessoa,pd.nomePessoa,pd.email");
		
		try{
			List<Object[]> results = dao.getEntityManager().createNativeQuery(sql.toString()).getResultList();
			
			Map<String,Object> params = new HashMap<String,Object>();
			
			URL url = getClass().getClassLoader().getResource("/reports/TMFNot.jasper");
			
			InputStream input = getClass().getClassLoader().getResourceAsStream(filename);
			prop.load(input);
		
			String hostname = prop.getProperty("hostname");
			
			path = path.replace("data/temp","");
		
			String imageDir = hostname+"/resources/img";
			params.put("IMAGE_DIR",imageDir);
								
			String report = url.getPath();
			
			for(Object[] object:results){
				
				Integer id = Integer.valueOf(object[0].toString());
				
				params.put("idPessoa",id);
				
				File pdfFile = pdfGenerate(JasperUtil.export(report,params),id.toString());
				
				enviaEmail(object[1].toString(),object[2].toString(),"gpla/templates/avisotmf.html",pdfFile);
			}
		}catch(Exception e){
			e.printStackTrace();
		}
	}
	
	
	private File pdfGenerate(byte[] pdf,String fileprefix)
			throws FileNotFoundException,IOException{
		
		String pdfName=fileprefix.concat(".pdf");
		buildCaminhoRelatorio(pdfName);
		
		File pdfPath = new File(path);
		
		if(!pdfPath.exists()){
			pdfPath.mkdirs();
		}
		
		File pdfFile=new File(path,pdfName);
		
		if(!pdfFile.exists()){
			pdfFile.createNewFile();
		}
		
		FileOutputStream fileOutputStream = new FileOutputStream(pdfFile);
		OutputStream stream = new BufferedOutputStream(fileOutputStream);
		stream.write(pdf);
		stream.close();
		
		return pdfFile;
	}
	
	private void buildCaminhoRelatorio(String pdfName){
		setCaminhoRelatorio(path+"/".concat(pdfName));
	}


	private void setCaminhoRelatorio(String caminho){
		caminhoRelatorio=caminho;
	}
	
	public String getCaminhoRelatorio(){
		return caminhoRelatorio;
	}
	
	private void enviaEmail(String nomePessoa,String email,String path,File pdf)throws SGIInfoException{
		try{
			MailSenderUtil mail = new MailSenderUtil("","");
			
			String messageTemplate = mail.templateFromFile(path);
			
			Map<String,Object> map = new HashMap<String,Object>();
			map.put("PESSOA.NOME",nomePessoa);
			map.put("PESSOA.EMAIL",email);
			map.put("SERVER.HOST",mail.getHostName());

			//Prepara o texto e template do e-mail
			String messageBody = XMail.transformMailTemplate(messageTemplate,map);
			
			mail.addEmail(email);
			mail.addFile(pdf);
			mail.setSubject("ÓRGÃO AMBIENTAL-AMBIENTAL");
			mail.setMessage(messageBody);
			mail.send();
		}catch(Exception e){
			e.printStackTrace();
			throw new SGIWarnException(
					"Ocorreu um erro durante o envio do e-mail de confirmação para o endereço"
					+"<"+(nomePessoa!=null?email:"INCORRETO")+">.");
		}
	}
}

