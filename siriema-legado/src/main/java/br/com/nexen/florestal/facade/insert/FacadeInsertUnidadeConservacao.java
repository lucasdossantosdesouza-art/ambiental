
package br.com.nexen.florestal.facade.insert;

import java.io.File;
import java.util.StringTokenizer;

import br.com.nexen.florestal.model.Municipio;
import br.com.nexen.florestal.model.UnidadeConservacao;
import br.com.nexen.florestal.model.UnidadeConservacaoMunicipio;
import br.com.nexen.florestal.util.AcentoUtil;
import br.com.nexen.florestal.util.ShapeUtil;
import br.com.nexen.xfweb.exception.FacadeErrorException;
import br.com.nexen.xfweb.exception.FacadeException;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.facade.FacadeInsert;
import br.com.nexen.xfweb.facade.FacadeInsertUniqueName;
import br.com.nexen.xfweb.facade.XFacadeContext;
import br.com.nexen.xfweb.util.XContext;


public class FacadeInsertUnidadeConservacao extends FacadeInsertUniqueName{
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;


	public void beforeExecute(XFacadeContext facadeContext
			)
			throws FacadeInfoException, FacadeErrorException, FacadeException {
		
		String arquivoSHP = (String) facadeContext.getFields().get("shapeFileSHP");
		String arquivoDBF = (String) facadeContext.getFields().get("shapeFileDBF");
		String arquivoSHX = (String) facadeContext.getFields().get("shapeFileSHX");
		ShapeUtil shapeUtil = new ShapeUtil();
		
		/**
		 * Retira os acentos do nome dos arquivos
		 */
		
		if (arquivoSHP != null){
			StringTokenizer tk1 = new StringTokenizer(shapeUtil.getFileName(arquivoSHP), ".");
			tk1.nextToken();
			if (!tk1.nextToken().equals("shp")){
				throw new FacadeInfoException(
				"No campo Arquivo Shape .shp, informe o arquivo shape com extensão .shp.");
			}
			
			File file = new File(XContext.getRealUploadedPath(arquivoSHP));
			String novoNomeArquivo = AcentoUtil.RemoveAcento(arquivoSHP);
			file.renameTo(new File(XContext.getRealUploadedPath(novoNomeArquivo)));
			facadeContext.getFields().remove("shapeFileSHP");
			facadeContext.getFields().put("shapeFileSHP", novoNomeArquivo);
		}
		
		
		if (arquivoDBF != null){
			StringTokenizer tk2 = new StringTokenizer(shapeUtil.getFileName(arquivoDBF), ".");
			tk2.nextToken();
			if (!tk2.nextToken().equals("dbf")){
				throw new FacadeInfoException(
				"No campo Arquivo Shape .dbf, informe o arquivo shape com extensão .dbf.");
			}
			
			File file = new File(XContext.getRealUploadedPath(arquivoDBF));
			String novoNomeArquivo = AcentoUtil.RemoveAcento(arquivoDBF);
			file.renameTo(new File(XContext.getRealUploadedPath(novoNomeArquivo)));
			facadeContext.getFields().remove("shapeFileDBF");
			facadeContext.getFields().put("shapeFileDBF", novoNomeArquivo);
		}		

		if (arquivoSHX != null){
			StringTokenizer tk3 = new StringTokenizer(shapeUtil.getFileName(arquivoSHX), ".");
			tk3.nextToken();
			if (!tk3.nextToken().equals("shx")){
				throw new FacadeInfoException(
				"No campo Arquivo Shape .shx, informe o arquivo shape com extensão .shx.");
			}
			
			File file = new File(XContext.getRealUploadedPath(arquivoSHX));
			String novoNomeArquivo = AcentoUtil.RemoveAcento(arquivoSHX);
			file.renameTo(new File(XContext.getRealUploadedPath(novoNomeArquivo)));
			facadeContext.getFields().remove("shapeFileSHX");
			facadeContext.getFields().put("shapeFileSHX", novoNomeArquivo);
		}
		
		String[] aMunicipios = facadeContext.getRequest().getParameterValues("municipios");
		
		if (aMunicipios == null){
			throw new FacadeInfoException(
					"A Unidade de Conservação deve estar em pelo menos um Município.");
		}
	}
	
	
	public void afterExecute(XFacadeContext facadeContext
			)
			throws FacadeInfoException, FacadeErrorException, FacadeException {
		
		try{
			
			UnidadeConservacao unidadeConservacao = (UnidadeConservacao) facadeContext.getAttribute(FacadeInsert.PERSISTED_MODEL);
			System.out.println(unidadeConservacao);
			/** ESTABELECE O RELACIONAMENTO ENTRE UNIDADE DE CONSERVAÇÃO E MUNICÍPIO * */
			
			String[] aMunicipios = facadeContext.getRequest().getParameterValues("municipios");

			if (aMunicipios != null) {
				for (int i = 0; i < aMunicipios.length; i++) {
					Integer fkMunicipio = new Integer(aMunicipios[i]);
					Municipio municipio = Municipio.findByPrimaryKey(fkMunicipio, facadeContext.getEntityManager());
					UnidadeConservacaoMunicipio unidadeConservacaoMunicipio = new UnidadeConservacaoMunicipio();
					unidadeConservacaoMunicipio.setMunicipio(municipio);
					unidadeConservacaoMunicipio.setUnidadeConservacao(unidadeConservacao);
					facadeContext.getEntityManager().persist(unidadeConservacaoMunicipio); 
				}
			}
			
			String arquivoSHP = unidadeConservacao.getShapeFileSHP();
			if(arquivoSHP != null){
				
				/** RENOMEANDO O NOME DO ARQUIVO DBF PARA O MESMO DO SHP*/
				StringTokenizer nomeSHP = new StringTokenizer(arquivoSHP, "}");
				String nomeDBF = nomeSHP.nextToken()+"}.dbf";
				File file = new File(XContext.getRealUploadedPath(unidadeConservacao.getShapeFileDBF()));
				file.renameTo(new File(XContext.getRealUploadedPath(nomeDBF)));
				unidadeConservacao.setShapeFileDBF(nomeDBF);
	
				/** RENOMEANDO O NOME DO ARQUIVO SHX PARA O MESMO DO SHP*/
				nomeSHP = new StringTokenizer(arquivoSHP, "}");
				String nomeSHX = nomeSHP.nextToken()+"}.shx";
				file = new File(XContext.getRealUploadedPath(unidadeConservacao.getShapeFileSHX()));
				file.renameTo(new File(XContext.getRealUploadedPath(nomeSHX)));
				unidadeConservacao.setShapeFileSHX(nomeSHX);
	
				
				
				/** CONVERTER SHAPEFILE PARA STRING*/
			//	String stringShape = ShapeUtil.shapeFileToString(XContext.getRealUploadedPath(arquivoSHP));
				
				//Double perimetro = ShapeUtil.getPerimeterFromShapeFile(stringShape);
				
				/** ENVIANDO PARA O GEOMS*/
			//	ClienteGeoMS cliente = new ClienteGeoMS();
				String the_geom = null;
		//		Double area = NumberUtil.convertToDouble(unidadeConservacao.getArea());
				
					
				/** VERIFICA SE É TERRA INDIGENA*/
	//			if (unidadeConservacao.getTerraIndigena().equals(1)){
	//				String municipios = ShapeUtil.municipiosFromShapeFile(XContext.getRealUploadedPath(arquivoSHP));
	//				the_geom = cliente.inserirTi(unidadeConservacao.getNome(), area, perimetro, 
	//						unidadeConservacao.getNomeSitaucaoTI(),municipios,stringShape);
	//			}else{
	//				the_geom = cliente.inserirUC(area, perimetro, unidadeConservacao.getNome(), 
	//						unidadeConservacao.getTipoUnidadeConservacao().getNome(),stringShape);
	//			}
	//			
				unidadeConservacao.setThe_geom(the_geom);
			}
			
			facadeContext.getEntityManager().persist(unidadeConservacao);
			
		}catch(Exception e){ 
			e.printStackTrace();
			throw new FacadeInfoException(
				"Devido a problemas na conexão com o banco de dados georeferenciado, não foi possível realizar a criação " +
				"da Unidade de Conservação. Favor tentar novamente em alguns instantes.  ");
		}
		
	}
}
