package br.com.nexen.florestal.facade;

import java.io.File;
import java.io.IOException;
import java.net.MalformedURLException;
import java.util.Collection;
import java.util.List;
import java.util.ListIterator;

import org.apache.log4j.Logger;
import org.geotools.feature.FeatureIterator;
import org.opengis.feature.Feature;
import org.opengis.feature.Property;
import org.opengis.feature.simple.SimpleFeature;

import br.com.nexen.florestal.model.Bacia;
import br.com.nexen.florestal.model.Empreendimento;
import br.com.nexen.florestal.model.EmpreendimentoBacia;
import br.com.nexen.florestal.model.EmpreendimentoImovel;
import br.com.nexen.florestal.model.EmpreendimentoMunicipio;
import br.com.nexen.florestal.model.Municipio;
import br.com.nexen.florestal.model.PessoaEmpreendimento;
import br.com.nexen.florestal.model.TipoEmpreendimento;
import br.com.nexen.florestal.util.SessionCollectionUtil;
import br.com.nexen.florestal.util.ShapeUtil;
import br.com.nexen.florestal.webservice.ClienteSISLA;
import br.com.nexen.florestal.webservice.IClienteSISLA;
import br.com.nexen.xfweb.exception.FacadeErrorException;
import br.com.nexen.xfweb.exception.FacadeException;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.exception.FacadeWarnException;
import br.com.nexen.xfweb.facade.FacadeUpdate;
import br.com.nexen.xfweb.facade.FacadeUpdateUniqueName;
import br.com.nexen.xfweb.facade.XFacadeContext;
import br.com.nexen.xfweb.util.Validator;
import br.com.nexen.xfweb.util.XContext;

public class FacadeUpdateEmpreendimento extends FacadeUpdateUniqueName {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private ShapeUtil shapeUtil = new ShapeUtil();
	private static final Logger logger = Logger.getLogger(FacadeUpdateEmpreendimento.class);

	@Override
	public void beforeExecute(XFacadeContext facadeContext) throws FacadeInfoException, FacadeErrorException, FacadeException {
		SessionCollectionUtil session = new SessionCollectionUtil(facadeContext);
		Validator.assertRequired(facadeContext.getFields().get("tipoEmpreendimento.pkTipoEmpreendimento"),
				"Favor informar o Tipo de Empreendimento que deseja realizar.");

		Empreendimento empreendimento = Empreendimento.findByPrimaryKey(facadeContext.getRequest().getXOId());

		if (empreendimento.getShapeFileSHP() == null) {
			TipoEmpreendimento tipoEmpreendimento = TipoEmpreendimento.findByPrimaryKey(Integer.valueOf(facadeContext.getFields()
					.get("tipoEmpreendimento.pkTipoEmpreendimento").toString()));

			if (tipoEmpreendimento.isShapefile()) {
				Validator.assertRequiredAllOf("Favor informar um arquivo Shape válido para o seu empreendimento.",
						facadeContext.getFields().get("shapeFileSHP"), facadeContext.getFields().get("shapeFileDBF"),
						facadeContext.getFields().get("shapeFileSHX"));
			}
		} else {
			TipoEmpreendimento tipoEmpreendimento = TipoEmpreendimento.findByPrimaryKey(Integer.valueOf(facadeContext.getFields()
					.get("tipoEmpreendimento.pkTipoEmpreendimento").toString()));
			if (tipoEmpreendimento.isShapefile()) {
				boolean umFoiInformado = (facadeContext.getFields().get("shapeFileSHP") != null)
						|| (facadeContext.getFields().get("shapeFileDBF") != null) || (facadeContext.getFields().get("shapeFileSHX") != null);
				if(umFoiInformado){
					Validator.assertRequiredAllOf("Somente é permitida a alteração de todos os arquivos que compõe o ShapeFile de uma vez, favor informar o .SHP, .DBF e .SHX.",
							facadeContext.getFields().get("shapeFileSHP"), facadeContext.getFields().get("shapeFileDBF"),
							facadeContext.getFields().get("shapeFileSHX"));
				}
			}
		}

		Validator.assertRequired(session.get("listPessoaEmpreendimento"), "Responsável pelo empreendimento obrigatório!");

		@SuppressWarnings("unchecked")
		List<PessoaEmpreendimento> listPessoaEmpreendimento = (List<PessoaEmpreendimento>) session.get("listPessoaEmpreendimento");
		if (listPessoaEmpreendimento.size() <= 0) {
			throw new FacadeErrorException("Pelo menos 1 responsável pelo empreendimento deve ser preenchido!");
		}

		facadeContext.getFields().remove("cpf");
		facadeContext.getFields().remove("cnpj");
		facadeContext.getFields().remove("tipoResponsavel");

		/** Realiza o tratamento de nomes do shapefile **/
		shapeUtil.treatShape(facadeContext, "shapeFileSHP", "shapeFileDBF", "shapeFileSHX");

		String[] aMunicipios = facadeContext.getRequest().getParameterValues("municipios");

		if (aMunicipios == null) {
			throw new FacadeInfoException("O Empreendimento deve estar em pelo menos um Município.");
		}
	}

	@Override
	@SuppressWarnings("unchecked")
	public void afterExecute(XFacadeContext facadeContext) throws FacadeException, FacadeErrorException, FacadeWarnException, FacadeInfoException {
		SessionCollectionUtil session = new SessionCollectionUtil(facadeContext);

		Empreendimento empreendimento = (Empreendimento) facadeContext.getAttribute(FacadeUpdate.PERSISTED_MODEL);

		/** ESTABELECE O RELACIONAMENTO ENTRE EMPREENDIMENTO E MUNICÍPIO * */

		String[] aMunicipios = facadeContext.getRequest().getParameterValues("municipios");

		String qry = "delete from EmpreendimentoMunicipio em where em.empreendimento.pkEmpreendimento = :fkEmpreendimento";
		facadeContext.getEntityManager().createQuery(qry).setParameter("fkEmpreendimento", empreendimento.getPkEmpreendimento()).executeUpdate();

		if (aMunicipios != null) {
			for (int i = 0; i < aMunicipios.length; i++) {
				Integer fkMunicipio = new Integer(aMunicipios[i]);
				EmpreendimentoMunicipio empreendimentoMunicipio = new EmpreendimentoMunicipio();
				empreendimentoMunicipio.setMunicipio(Municipio.findByPrimaryKey(fkMunicipio, facadeContext.getEntityManager()));
				empreendimentoMunicipio.setEmpreendimento(empreendimento);
				facadeContext.getEntityManager().persist(empreendimentoMunicipio);
			}
		}

		/** ESTABELECE O RELACIONAMENTO ENTRE EMPREENDIMENTO E BACIA * */

		String[] bacias = facadeContext.getRequest().getParameterValues("bacias");

		String qryB = "delete from EmpreendimentoBacia obj where obj.empreendimento.pkEmpreendimento = :fkEmpreendimento";
		facadeContext.getEntityManager().createQuery(qryB).setParameter("fkEmpreendimento", empreendimento.getPkEmpreendimento()).executeUpdate();

		if (bacias != null) {
			for (int i = 0; i < bacias.length; i++) {
				try {
					Integer fkBacia = new Integer(bacias[i]);
					EmpreendimentoBacia empreendimentoBacia = new EmpreendimentoBacia();
					empreendimentoBacia.setBacia(Bacia.findByPrimaryKey(fkBacia));
					empreendimentoBacia.setEmpreendimento(empreendimento);
					facadeContext.getEntityManager().persist(empreendimentoBacia);
				} catch (NumberFormatException e) {
					// do nothing
				}
			}
		}

		/** ESTABELECE O RELACIONAMENTO ENTRE EMPREENDIMENTO E IMÓVEL * */

		String qryC = "delete from EmpreendimentoImovel obj where obj.empreendimento.pkEmpreendimento = :fkEmpreendimento";
		facadeContext.getEntityManager().createQuery(qryC).setParameter("fkEmpreendimento", empreendimento.getPkEmpreendimento()).executeUpdate();

		List<EmpreendimentoImovel> imoveis = (List<EmpreendimentoImovel>) facadeContext.getRequest().getSession(true).getAttribute("imoveis");

		if (imoveis == null || !imoveis.listIterator().hasNext()) {
			throw new FacadeInfoException("Cadastre pelo menos um Imóvel para o Empreendimento!");
		}

		for (ListIterator<EmpreendimentoImovel> iter = imoveis.listIterator(); iter.hasNext();) {
			EmpreendimentoImovel empreendimentoImovel = iter.next();
			empreendimentoImovel.setEmpreendimento(empreendimento);
			// empreendimentoImovel =
			// facadeContext.getEntityManager().merge(empreendimentoImovel);
			facadeContext.getEntityManager().persist(empreendimentoImovel);
		}

		/**
		 * Excluir todos os responsáveis para adicionar os novos
		 */
		List<PessoaEmpreendimento> listPessoaEmpreendimento = (List<PessoaEmpreendimento>) session.get("listPessoaEmpreendimento");
		if (listPessoaEmpreendimento.size() > 0) {

			// Exclui todos os registros existentes no banco de dados
			List<PessoaEmpreendimento> listPessoaEmpreendimentoPersistido = PessoaEmpreendimento.findByEmpreendimento(
					empreendimento.getPkEmpreendimento(), facadeContext.getEntityManager());
			for (PessoaEmpreendimento pessoaEmpreendimento : listPessoaEmpreendimentoPersistido) {
				pessoaEmpreendimento = facadeContext.getEntityManager().merge(pessoaEmpreendimento);
				facadeContext.getEntityManager().remove(pessoaEmpreendimento);
			}

			// Salva todos os responsáveis contidos na sessão
			for (PessoaEmpreendimento pessoaEmpreendimento : listPessoaEmpreendimento) {
				pessoaEmpreendimento.setEmpreendimento(empreendimento);
				facadeContext.getEntityManager().persist(pessoaEmpreendimento);
			}
		}

		/**
		 * Limpa qq coisa da sessao
		 */
		session.cleanAll();

		/**
		 * Manda o Shape para o sisla
		 */
		String arquivoSHP = empreendimento.getShapeFileSHP();
		String arquivoDBF = empreendimento.getShapeFileDBF();
		String arquivoSHX = empreendimento.getShapeFileSHX();

		if (arquivoSHP != null && !arquivoSHP.equals("") && arquivoDBF != null && !arquivoDBF.equals("") && arquivoSHX != null
				&& !arquivoSHX.equals("")) {
			saveEmpreendimentoToSISLA(empreendimento);
		}

	}


	private void saveEmpreendimentoToSISLA(Empreendimento empreendimento) throws FacadeInfoException {
		IClienteSISLA cliente = new ClienteSISLA();

		File file = new File(XContext.getRealUploadedPath(empreendimento.getShapeFileSHP()));
		FeatureIterator<SimpleFeature> iterator;
		try {
			String the_geom = "";
			iterator = shapeUtil.getFeatureIterator(file);
			Integer projecao = Integer.valueOf(empreendimento.getProjecao().getCodigo());
			cliente.removerEmpreendimento(empreendimento.getPkEmpreendimento());
			while (iterator.hasNext()) {
				Feature feature = iterator.next();
				the_geom = feature.getProperty("the_geom").getValue().toString();
				the_geom = shapeUtil.normalizaWKT(the_geom);

				Collection<Property> properties = feature.getProperties();

				String classe = "";
				for (Property property : properties) {
					if (property.getName().toString().matches(".*[cC][lL][aA][sS][sS][eE].*")) {
						classe = property.getValue().toString();
					}
				}

				cliente.validarShapeFile(projecao, the_geom);

				cliente.inserirEmpreendimento(empreendimento.getPkEmpreendimento(), classe.toString(), true, projecao, the_geom);

			}
			iterator.close();

		} catch (MalformedURLException e) {
			logger.error("URL mal definida.", e);
			throw new FacadeInfoException("Ocorreu um erro ao salvar o Shape File, favor verificar seu arquivo e tentar novamente.");
		} catch (IOException e) {
			logger.error("Erro de I/O ao processar o arquivo Shape File .", e);
			throw new FacadeInfoException("Ocorreu um erro ao salvar o Shape File, favor verificar seu arquivo e tentar novamente.");
		} catch (NullPointerException e) {
			logger.error("Ocorreu um erro ao acessar uma propriedade ao processar o arquivo Shape File .", e);
			throw new FacadeInfoException("A arquivo .DBF do shape não possui a propriedade CLASSE, ou a mesma não está em letras maisculas.");
		}

	}
}
