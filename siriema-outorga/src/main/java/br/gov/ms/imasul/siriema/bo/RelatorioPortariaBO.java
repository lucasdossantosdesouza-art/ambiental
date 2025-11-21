package br.gov.ms.imasul.siriema.bo;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

import javax.inject.Inject;
import javax.servlet.http.HttpServletRequest;

import br.gov.ms.imasul.siriema.domain.TipoRelatorioOutorga;
import br.gov.ms.imasul.siriema.entity.Outorga;
import br.gov.ms.imasul.siriema.entity.PortariaOutorga;
import br.gov.ms.imasul.siriema.entity.TipoProcessoOutorga;

public class RelatorioPortariaBO implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Inject CondicionanteOutorgaPortariaBO condicionanteOutorgaPortariaBO;
	
	public RelatorioPortariaBO() {
	}
	
	public Map<String, Object> geraParametrosPortaria(String pesssoaLogada,PortariaOutorga portariaOutorga, Outorga outorga, HttpServletRequest request, boolean portariaIndeferida){
		Map<String, Object> params = new HashMap<String, Object>();
		params.put("id", getIdParaGerarPortaria(portariaOutorga));
		params.put("usuarioImpressao", pesssoaLogada);
		params.put("outorgaId", outorga.getId());
		params.put("portaria_OutorgaId", portariaOutorga.getId());

		if(isRelatorioPortaria(outorga) && !portariaIndeferida){
			String portaria = condicionanteOutorgaPortariaBO.geraTextoCondicionantes(portariaOutorga, outorga);
			portaria = removeQuebraLinhaFinal(portaria);
			List<String> paragrafos = generateListPortaria(portaria);
			params = putParamsParagrafoList(params, paragrafos);	
		}
		String imageDir = request.getRequestURL().toString().replace(request.getRequestURI(), "/resources/img");
		params.put("IMAGE_DIR", imageDir);
		String port = String.valueOf(request.getServerPort());
		String serverName = request.getScheme() + "://" + request.getServerName();
		params.put("SERVER_NAME", serverName + (port.equals("80") ? "/" : ":" + port + "/"));

		params.put("REPORT_LOCALE", new Locale("pt", "BR"));
		return params;
	}		
	
	private Integer getIdParaGerarPortaria(PortariaOutorga po) {
		return isRelatorioPortaria(po.getOutorga()) ? po.getId() : po.getOutorga().getId();
	}
	
	public boolean isRelatorioPortaria(Outorga outorga) {
		return getTipoRelatorio(outorga).equals(TipoRelatorioOutorga.PORTARIADEOUTORGA);
	}
	
	private TipoRelatorioOutorga getTipoRelatorio(Outorga outorga) {
		return ((TipoProcessoOutorga)outorga.getTipoProcesso()).getTipoRelatorio();
	}
	
	public List<String> generateListPortaria(String portaria) {

		List<String> paragrafos = createArrayParagrafos(portaria);
		List<String> paragrafosDelete = new ArrayList<>(); 
		
		for (String texto : paragrafos) {
			if (texto == null || texto.isEmpty()) {
				paragrafosDelete.add(texto);
			}
		}
		
		paragrafos.removeAll(paragrafosDelete);
		
		return createArrayPut(paragrafos);
	}
	
	public Map<String, Object> putParamsParagrafoList(Map<String, Object> params, List<String> paragrafos){

		int numeroParagrafo = 1;
		
		for (String paragrafo : paragrafos) {
			params.put("paragrafo"+numeroParagrafo, paragrafo);
			numeroParagrafo++;
		}
		
		return params;
	}
	
	public List<String> createArrayPut(List<String> paragrafos){

		if (paragrafos.size() < 10) {
			return paragrafos;
		} else {
			List<String> arrayPut = new ArrayList<>();

			int dividendo = (paragrafos.size() / 6);
			
			int contadorDiv = dividendo;
			
			String paragrafo = "";
			for (int i = 0; i < paragrafos.size(); i++) {
				if (i == contadorDiv) {
					arrayPut.add(paragrafo);
					paragrafo = "";
					contadorDiv += dividendo;
				}
				if (paragrafo.isEmpty()) {
					paragrafo += paragrafos.get(i);
				}else{
					paragrafo += "\n" + paragrafos.get(i);
				}
			}
			if (!paragrafo.isEmpty()) {
				arrayPut.add(paragrafo);
			}
			
			return arrayPut;
		}
		
	}
	
	public List<String> createArrayParagrafos(String portaria){
		String[] arrayTexto = portaria.split("§");
		
		List<String> paragrafos = new ArrayList<>(); 
		
		for (String artigo : arrayTexto) {
			artigo = "§ " + artigo;
		}
		
		for (String artigo : arrayTexto) {
			String[] paragrafosTemp = artigo.split("\n");
			for (String paragrafo : paragrafosTemp) {
				paragrafos.add(paragrafo);
			}
		}
		
		return paragrafos;
	}
	
	public String removeQuebraLinhaFinal(String portaria) {
		Integer iterator; 
		if (portaria != null && portaria.length()>0) {
			Character ultimo;
			iterator = portaria.length();
			do {
				iterator--;
				ultimo = portaria.charAt(iterator);
			
			} while (ultimo.equals('\n') && iterator-1 > 0);
			
			if ((portaria.length() - iterator) > 0) {
				String replace = new String("");
				for (int i = ((portaria.length()) - (iterator+1)); i > 0; i--) {
					replace += "\n";
				}
				portaria = portaria + "fim";
				replace += "fim";
				portaria = portaria.replace(replace, "");
				portaria.trim();
				ultimo = portaria.charAt(portaria.length()-1);
				if (ultimo.equals('\r')) {
					portaria += "fim";
					portaria = portaria.replace("\rfim", "");
				}
			}
		}
		return portaria;
	}
}
