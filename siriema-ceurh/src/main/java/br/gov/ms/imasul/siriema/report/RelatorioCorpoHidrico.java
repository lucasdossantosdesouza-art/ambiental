package br.gov.ms.imasul.siriema.report;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import br.gov.ms.imasul.siriema.domain.TipoFinalidadeUso;
import br.gov.ms.imasul.siriema.util.Util;

public class RelatorioCorpoHidrico {
	 
	private static Connection connection = null;

	
	public static void main(String[] args) throws Exception {
		connectEnv("prod");
    	String env="prod-eixo2";
    	boolean debug=false;
    	
    	File fileout = new File("C:\\Users\\fcorrea\\Documents\\Relatorio\\RelatorioCorpoHidrico-"+env+".csv");
		BufferedWriter bw = new BufferedWriter(new FileWriter(fileout));
		
		 
		String sql = "   SELECT f_DeclaracaoUso.id as durh,dbo.f_PontoInterferencia.subbacia_id as subbacia, * FROM dbo.f_DeclaracaoUso INNER JOIN dbo.f_PontoInterferencia"+
				" ON f_PontoInterferencia.id = f_DeclaracaoUso.pontoInterferencia_id"+
				" INNER JOIN dbo.f_CorpoDagua ON f_CorpoDagua.id = f_PontoInterferencia.corpoDagua_id"+
				" WHERE dbo.f_PontoInterferencia.subbacia_id IN (10,9,15,17,8)  and f_DeclaracaoUso.situacao_id not in (4,0) order by tipoPontoInterferencia_id";
		
				PreparedStatement pst = connection.prepareStatement(sql);
				ResultSet rs =  pst.executeQuery();
				if(debug){
					bw.write("id;");
				}
				bw.write("Numero da DURH; Requerente; Tipo de Ponto de Interferencia; Latitude; Longitude; Sub-bacia;Finalidade de Uso;Curso Hídrico;"
						+ "Vazão de Captação Anual (m³/h); Vazão máxima instantânea (m³/h);Vazão maxima de Lançamento (m³/h);Capacidade máxima de acumulação (m³);Área do Reservatório (m²);"
						+ "Sistema aquífero\n");
				while(rs.next()){
					int durh = rs.getInt("durh");
					String numero = rs.getString("numero");
					String subbacia = subBaciaTxt(rs.getInt("subbacia"));
				
					int requerenteId = rs.getInt("requerente_id");
					if(durh==2152){
						System.out.println("RelatorioCorpoHidrico.main()");
					}
					String requerente = findRequerente(requerenteId);
					
					String cursoHidrico ="\"\"";
					
					int finUso = rs.getInt("tipoFinalidadeUso_id");
					int tipoPonto = rs.getInt("tipoPontoInterferencia_id");
					
					String tipoPontoInterferencia=pontoInterferencia(tipoPonto);
					String finalidadeUso=finalidadeUso(finUso);
					String VMI="\"\"";
					String VAC="\"\"";
					if(tipoPonto == 1 || tipoPonto == 2){
						VMI = vazaoMaximaInstantanea(durh);
						VAC = vazaoAnualCaptacao(durh);
					}
					String VML="\"\"";
					if(tipoPonto == 3){
						VML=  vazaoMaximaLancamento(durh);
					}
					String CMA="\"\"";
					String areaReservatorio="\"\"";
					StringBuffer latitude;
					StringBuffer longitude; 
					latitude  = new StringBuffer();
					longitude = new StringBuffer();
					if(tipoPonto == 0){
						CMA=  capacidadeMaximaAcumulacao(durh);
						areaReservatorio = areaReservatorio(durh);
						latitudeLongitudeEixo(durh,latitude,longitude);
					}else{
						latitude.append(rs.getString("latitude"));
						longitude.append(rs.getString("longitude"));
					}
					
					String aquifero="\"\"";
					if(tipoPonto == 1){
						aquifero=findAquifero(rs.getInt("corpoDagua_id"));
					}else{
						cursoHidrico = findCursoHidrico(durh);
					}
					if(debug){
						bw.write(durh+";");
					}
					bw.write(numero+";"+requerente+";"+tipoPontoInterferencia+";"+latitude+";"+longitude+";"+subbacia+";"+finalidadeUso+";"+cursoHidrico+";"+VAC+";"+VMI+";"+VML+";"+CMA+";"+areaReservatorio+";"+aquifero+"\n");
				}
				bw.flush();
				bw.close();
	}
	
	private static void latitudeLongitudeEixo(int durh, StringBuffer latitude, StringBuffer longitude) throws SQLException {
		String sql = "SELECT * FROM dbo.f_DeclaracaoUso INNER JOIN dbo.f_Barramento ON dbo.f_DeclaracaoUso.pontoInterferencia_id = "+
				"dbo.f_Barramento.id WHERE dbo.f_DeclaracaoUso.id = "+	durh;

		PreparedStatement pst = connection.prepareStatement(sql);
		ResultSet rs =  pst.executeQuery();
		while(rs.next()){
			latitude  .append(rs.getString("latitudeEixo"));
			longitude.append(rs.getString("longitudeEixo"));
		}

	}

	private static String findCursoHidrico(int durh) throws Exception {
		String sql = "SELECT cd.nome as cursoHidrico FROM dbo.f_PontoInterferencia INNER JOIN "
				+ "f_declaracaouso ON f_DeclaracaoUso.pontoInterferencia_id = f_PontoInterferencia.id INNER "
				+ "JOIN dbo.f_CorpoDagua cd ON cd.id = f_PontoInterferencia.corpoDagua_id "
				+ "WHERE dbo.f_DeclaracaoUso.id = " + durh;
		PreparedStatement pst = connection.prepareStatement(sql);
		ResultSet rs = pst.executeQuery();
		String cursoHidrico = "";
		while (rs.next()) {
			cursoHidrico = rs.getString("cursoHidrico");
		}
		return cursoHidrico;
	}

	private static String subBaciaTxt(int int1) {
		if(int1==9)
			return "Ivinhema";
		if(int1==10)
			return "Miranda";
		if(int1==15)
			return "Santana";
		if(int1==17)
			return "Taquari";
		if(int1==8)
			return "Iguatemi";
		
		return "n/a";
	}
	
	private static String vazaoAnualCaptacao(int id) throws Exception {
		String sql = "SELECT *,(CASE"+
				" WHEN cvc.unidadeVazaoCaptacao_id = 0 THEN (cvc.capacidade)"+
				" WHEN cvc.unidadeVazaoCaptacao_id = 1 THEN (cvc.capacidade*3.6)"+
			" END) AS capacidade,  (SELECT COUNT(*) FROM dbo.f_ConfiguracaoVazaoCaptacaoMesesAno WHERE"
			+ " configuracaoVazaoCaptacao_id=cvc.id) AS	 quantiaMeses FROM f_ConfiguracaoVazaoCaptacao cvc where declaracaoUso_id ="+
			id;
			PreparedStatement pst = connection.prepareStatement(sql);
			ResultSet rs =  pst.executeQuery();
			Double capacidadeAnual=0d;
			Double maxCapacidade=0d;
			while(rs.next()){
				Double mesesAno = rs.getDouble("quantiaMeses");
				Double capacidade = rs.getDouble("capacidade");
				Double horasDia = rs.getDouble("horasDia");
				Double minutosDia = rs.getDouble("minutosDia");
				Double diaMes = rs.getDouble("diaMes");
				capacidadeAnual = ((horasDia)+(minutosDia/60))*diaMes*mesesAno*capacidade;  
				if(capacidadeAnual>maxCapacidade){
					maxCapacidade=capacidadeAnual;
				}
			}
			return  Util.formatNumber(maxCapacidade);
	}

	private static String areaReservatorio(int id) throws Exception {
		String sql = "SELECT * FROM dbo.f_DeclaracaoUso INNER JOIN dbo.f_Barramento ON dbo.f_DeclaracaoUso.pontoInterferencia_id = "+
				"dbo.f_Barramento.id WHERE dbo.f_DeclaracaoUso.id = "+	id;
		
			PreparedStatement pst = connection.prepareStatement(sql);
			ResultSet rs =  pst.executeQuery();
			String capacidade="";
			while(rs.next()){
				capacidade = Util.formatNumber(rs.getDouble("areaReservatorio"));
			}
			return capacidade;
	}

	private static String findRequerente(int int1) throws Exception {
		String sql = "   SELECT * FROM f_pessoa where pkPessoa = " + int1;
		PreparedStatement pst = connection.prepareStatement(sql);
		ResultSet rs = pst.executeQuery();
		String nome = "";
		while (rs.next()) {
			int tipo = rs.getInt("tipo");
			if(tipo==0 || tipo==2){
				nome = rs.getString("nomePessoa") + " - ";
				nome+= rs.getString("cpf");
			}else if(tipo==1){
				String nomeFantasia = rs.getString("nomeFantasia");
				if(nomeFantasia!=null)
					nome = rs.getString("nomeFantasia") + " - ";
				else
					nome = rs.getString("razaosocial") + " - ";
				nome+=rs.getString("cnpj");
			}else{
				throw new Exception("Tipo nao encontrado");
			}
			//nome+=" - tipo:"  + tipo;
			return nome;
		}
		return "no";
	}

	private static String findAquifero(int int2) throws Exception {
		String sql = "   SELECT * FROM f_corpoDagua where id = " + int2;
		PreparedStatement pst = connection.prepareStatement(sql);
		ResultSet rs =  pst.executeQuery();
		String nome="";
		while(rs.next()){
			nome = rs.getString("nome");
			return nome;
		}
		return "Aquifero S/N";
	}
	
	private static String vazaoMaximaLancamento(int id) throws SQLException
	{
		String sql = "SELECT (CASE"+
			" WHEN cvc.unidadeVazaoCaptacao_id = 0 THEN (cvc.capacidade)"+
			" WHEN cvc.unidadeVazaoCaptacao_id = 1 THEN ((cvc.capacidade*3.6))"+
		" END) AS capacidade FROM f_ConfiguracaoVazaoCaptacao cvc where declaracaoUso_id ="+
		id;
		PreparedStatement pst = connection.prepareStatement(sql);
		ResultSet rs =  pst.executeQuery();
		String capacidade="";
		while(rs.next()){
			capacidade = Util.formatNumber(rs.getDouble("capacidade"));
		}
		return capacidade;
		
	}
	
	private static String vazaoMaximaInstantanea(int id) throws SQLException
	{
		String sql = "SELECT (CASE"+
			" WHEN cvc.unidadeVazaoCaptacao_id = 0 THEN (cvc.capacidade)"+
			" WHEN cvc.unidadeVazaoCaptacao_id = 1 THEN ((cvc.capacidade*3.6))"+
		" END) AS capacidade FROM f_ConfiguracaoVazaoCaptacao cvc where declaracaoUso_id ="+
		id;
		PreparedStatement pst = connection.prepareStatement(sql);
		ResultSet rs =  pst.executeQuery();
		String capacidade="";
		while(rs.next()){
			capacidade = Util.formatNumber(rs.getDouble("capacidade"));
		}
		return capacidade;
		
	}
	
	private static String capacidadeMaximaAcumulacao(int id) throws SQLException
	{
		String sql = "SELECT b.unidadeVazao_id as unidadeVazao, "+
				"(CASE "+
				"WHEN b.unidadeVazao_id = 0 THEN b.capacidadeAcumulacao "+
				"WHEN b.unidadeVazao_id = 1 THEN b.capacidadeAcumulacao * 1  "+
				"END) AS capacidade FROM dbo.f_Barramento b INNER JOIN dbo.f_DeclaracaoUso d ON d.pontoInterferencia_id = b.id "+
				" WHERE d.id = "+	id;
		PreparedStatement pst = connection.prepareStatement(sql);
		ResultSet rs =  pst.executeQuery();
		String capacidade="";
		while(rs.next()){
			capacidade = Util.formatNumber(rs.getDouble("capacidade"));
			System.out.println(id +"-"+ rs.getInt("unidadeVazao"));
		}
		return capacidade;
		
	}
	 

	private static String finalidadeUso(int int1) {
		for(int i=0;i<TipoFinalidadeUso.values().length;i++)
		{
			if(TipoFinalidadeUso.values()[i].getId()==int1)
				return TipoFinalidadeUso.values()[i].getValor();
		}
		return "";
	}

	private static String pontoInterferencia(int int1) {
		switch(int1){
			case 0:
				return "Barramento";
			case 1:
				return "Captação Subterrânea";
			case 2: 
				return "Captação Superficial";
			case 3:
				return "Lançamento";
			case 4:
				return "Outros Usos";
		}
		return "unkown";
	}

 
	
	private static void connectEnv(String string) throws Exception {
		if(string.equals("prod")){
			connection = DriverManager.getConnection("jdbc:sqlserver://10.2.11.14:1436;databaseName=siriema","Siriema", "fl0r3st4l");
		}else{
			if(string.equals("test")){
				connection = DriverManager.getConnection("jdbc:sqlserver://s0458.ms\\homitc002:1432;databaseName=siriema-test","SiriemaTest", "siriemaT04");;	
			}
			if(string.equals("dev")){
				connection = DriverManager.getConnection("jdbc:sqlserver://s0458.ms\\homitc002:1432;databaseName=siriema-dev","SiriemaDev", "siriemaD04");;	
			}
			if(string.equals("live")){
				connection = DriverManager.getConnection("jdbc:sqlserver://s0458.ms\\homitc002:1432;databaseName=siriema-live","SiriemaLive", "siriemaL04");;	
			}
			if(string.equals("show")){
				connection = DriverManager.getConnection("jdbc:sqlserver://s0458.ms\\homitc002:1432;databaseName=siriema-show","SiriemaShow", "siriemaS04");;
			}
		}
		
	}
	
}
