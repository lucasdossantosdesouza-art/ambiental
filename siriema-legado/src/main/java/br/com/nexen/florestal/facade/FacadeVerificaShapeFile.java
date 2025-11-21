package br.com.nexen.florestal.facade;

import java.util.List;
import java.util.StringTokenizer;

import br.com.nexen.florestal.util.ShapeUtil;
import br.com.nexen.xfweb.exception.FacadeErrorException;
import br.com.nexen.xfweb.exception.FacadeException;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.facade.EmptyFacade;
import br.com.nexen.xfweb.facade.XFacadeContext;
import br.com.nexen.xfweb.util.XContext;

public class FacadeVerificaShapeFile extends EmptyFacade{
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public void beforeExecute(XFacadeContext facadeContext
			)
			throws FacadeInfoException, FacadeErrorException, FacadeException {
		
		String arquivoSHP = (String) facadeContext.getFields().get("shapeFileSHP");
		String arquivoDBF = (String) facadeContext.getFields().get("shapeFileDBF");
		ShapeUtil shapeUtil = new ShapeUtil();
		StringTokenizer tk1 = new StringTokenizer(shapeUtil.getFileName(arquivoSHP), ".");
		tk1.nextToken();
		if (!tk1.nextToken().equals("shp")){
			throw new FacadeInfoException(
			"No campo Arquivo Shape .shp, informe o arquivo shape com extensão .shp.");
		}
		
		StringTokenizer tk2 = new StringTokenizer(shapeUtil.getFileName(arquivoDBF), ".");
		tk2.nextToken();
		if (!tk2.nextToken().equals("dbf")){
			throw new FacadeInfoException(
			"No campo Arquivo Shape .dbf, informe o arquivo shape com extensão .dbf.");
		}
		
		/** ESTABELECE O RELACIONAMENTO ENTRE EMPREENDIMENTO E IMÓVEL * */
		
		List<?> imoveis = (List<?>) facadeContext.getRequest().getSession(true).getAttribute("imoveis");
		
		if (imoveis == null){
			throw new FacadeInfoException(
					"O Empreendimento deve possuir pelo menos um Imóvel.");
		}
		
		String[] aMunicipios = facadeContext.getRequest().getParameterValues("municipios");
		
		if (aMunicipios == null){
			throw new FacadeInfoException(
					"O Empreendimento deve estar em pelo menos um Município.");
		}		
		
		
	}

	public void execute(XFacadeContext facadeContext
			)
			throws FacadeInfoException, FacadeErrorException, FacadeException {
		
		String arquivoSHP = (String) facadeContext.getFields().get("shapeFileSHP");
		String arquivoDBF = (String) facadeContext.getFields().get("shapeFileDBF");
		
		String areaInformada = (String) facadeContext.getFields().get("areaInformada");
		String perimetroInformado = (String) facadeContext.getFields().get("perimetroInformado");
		ShapeUtil shapeUtil = new ShapeUtil();
		
		if (((arquivoSHP != null && !arquivoSHP.equals("")) && 
				(arquivoDBF != null) && !arquivoSHP.equals("")) &&
		    ((areaInformada != null && !areaInformada.equals("")) && 
				(perimetroInformado != null) && !perimetroInformado.equals(""))){
		
			/** CONVERTER SHAPEFILE PARA STRING*/
			
			String stringShape = shapeUtil.shapeFileToString(XContext.getRealUploadedPath(arquivoSHP));
			
			Double areaCalculada = shapeUtil.getAreaFromShapeFile(stringShape); 
			Double perimetroCalculado = shapeUtil.getPerimeterFromShapeFile(stringShape);
			
			if ((new Double(areaInformada)).doubleValue() != areaCalculada.doubleValue()){
				facadeContext.getRequest().setXDestiny("florestal/Empreendimento/FalseArea.txt");
			}else if ((new Double(perimetroInformado)).doubleValue() != perimetroCalculado.doubleValue()){
				facadeContext.getRequest().setXDestiny("florestal/Empreendimento/FalsePerimetro.txt");
			}else{
				facadeContext.getRequest().setXDestiny("florestal/Empreendimento/Ok.txt");
			}
		}
	}

}
