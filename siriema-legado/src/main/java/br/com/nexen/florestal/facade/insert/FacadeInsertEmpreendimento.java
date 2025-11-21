package br.com.nexen.florestal.facade.insert;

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
import br.com.nexen.florestal.model.Papel;
import br.com.nexen.florestal.model.Pessoa;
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
import br.com.nexen.xfweb.facade.FacadeInsert;
import br.com.nexen.xfweb.facade.FacadeInsertUniqueName;
import br.com.nexen.xfweb.facade.XFacadeContext;
import br.com.nexen.xfweb.util.Validator;
import br.com.nexen.xfweb.util.XContext;

public class FacadeInsertEmpreendimento extends FacadeInsertUniqueName {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private ShapeUtil shapeUtil = new ShapeUtil();
	private static final Logger logger = Logger
			.getLogger(FacadeInsertEmpreendimento.class);

	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * br.com.nexen.xfweb.facade.FacadeInsertUniqueName#beforeExecute(br.com
	 * .nexen.xfweb.facade.XFacadeContext)
	 */
	@Override
	public void beforeExecute(XFacadeContext facadeContext)
			throws FacadeException, FacadeErrorException, FacadeWarnException,
			FacadeInfoException {
		SessionCollectionUtil session = new SessionCollectionUtil(facadeContext);

		Validator.assertRequired(facadeContext.getFields().get("tipoEmpreendimento.pkTipoEmpreendimento"),
				"Favor informar o Tipo de Empreendimento que deseja realizar.");

		TipoEmpreendimento tipoEmpreendimento = TipoEmpreendimento.findByPrimaryKey(Integer.valueOf(facadeContext.getFields()
				.get("tipoEmpreendimento.pkTipoEmpreendimento").toString()));

		if (tipoEmpreendimento.isShapefile()) {
			Validator.assertRequiredAllOf("Favor informar um arquivo Shape válido para o seu empreendimento.",
					facadeContext.getFields().get("shapeFileSHP"), facadeContext.getFields().get("shapeFileDBF"),
					facadeContext.getFields().get("shapeFileSHX"));
		}

		@SuppressWarnings("unchecked")
		List<PessoaEmpreendimento> listPessoaEmpreendimento = (List<PessoaEmpreendimento>) session
				.get("listPessoaEmpreendimento");
		boolean possuiResponsavel = false, logadoComoResponsavel = false;
		Pessoa pessoa = (Pessoa) facadeContext.getRequest().getSession()
				.getAttribute("FLORESTAL.PESSOA");
		if (listPessoaEmpreendimento == null
				|| listPessoaEmpreendimento.isEmpty()) {
			throw new FacadeErrorException(
					"Pelo menos um requerente pelo empreendimento deve ser preenchido!");
		}

		for (PessoaEmpreendimento pessoaEmpreendimento : listPessoaEmpreendimento) {
			if (pessoaEmpreendimento.getPapel().getNome()
					.equalsIgnoreCase("REQUERENTE")) {
				possuiResponsavel = true;
			}
			if (pessoaEmpreendimento.getPessoa().getPkPessoa()
					.equals(pessoa.getPkPessoa())) {
				logadoComoResponsavel = true;
			}
		}

		if (!possuiResponsavel) {
			throw new FacadeErrorException(
					"Pelo menos um requerente pelo empreendimento deve ser preenchido!");
		}
		if (!logadoComoResponsavel) {
			PessoaEmpreendimento pessoaEmpreendimento = new PessoaEmpreendimento();
			pessoaEmpreendimento.setPessoa(pessoa);
			pessoaEmpreendimento.setPapel(Papel.findByCodigo("PROCURADOR"));
			listPessoaEmpreendimento.add(pessoaEmpreendimento);
		}

		facadeContext.getFields().remove("cpf");
		facadeContext.getFields().remove("cnpj");
		facadeContext.getFields().remove("tipoResponsavel");
		
		/** Realiza o tratamento de nomes do shapefile **/
		shapeUtil.treatShape(facadeContext, "shapeFileSHP", "shapeFileDBF", "shapeFileSHX");
	}

	@Override
	@SuppressWarnings("unchecked")
	public void afterExecute(XFacadeContext facadeContext)
			throws FacadeException, FacadeErrorException, FacadeWarnException,
			FacadeInfoException {
		SessionCollectionUtil session = new SessionCollectionUtil(facadeContext);

		Empreendimento empreendimento = (Empreendimento) facadeContext
				.getAttribute(FacadeInsert.PERSISTED_MODEL);

		/** ESTABELECE O RELACIONAMENTO ENTRE EMPREENDIMENTO E MUNICÍPIO * */

		String[] aMunicipios = facadeContext.getRequest().getParameterValues(
				"municipios");

		if (aMunicipios != null) {
			for (int i = 0; i < aMunicipios.length; i++) {
				if (!aMunicipios[i].equalsIgnoreCase("null")) {
					Integer fkMunicipio = new Integer(aMunicipios[i]);
					Municipio municipio = Municipio
							.findByPrimaryKey(fkMunicipio);
					municipio = facadeContext.getEntityManager().merge(
							municipio);
					EmpreendimentoMunicipio empreendimentoMunicipio = new EmpreendimentoMunicipio();
					empreendimentoMunicipio.setMunicipio(municipio);
					empreendimentoMunicipio.setEmpreendimento(empreendimento);
					empreendimentoMunicipio = facadeContext.getEntityManager()
							.merge(empreendimentoMunicipio);
					facadeContext.getEntityManager().persist(
							empreendimentoMunicipio);
				}
			}
		}

		/** ESTABELECE O RELACIONAMENTO ENTRE EMPREENDIMENTO E BACIA * */

		String[] bacias = facadeContext.getRequest().getParameterValues(
				"bacias");

		if (bacias != null && bacias.length > 0) {
			for (int i = 0; i < bacias.length; i++) {
				if (!bacias[i].equalsIgnoreCase("null")) {
					Integer fkBacia = new Integer(bacias[i]);
					EmpreendimentoBacia empreendimentoBacia = new EmpreendimentoBacia();
					empreendimentoBacia.setBacia(Bacia
							.findByPrimaryKey(fkBacia));
					empreendimentoBacia.setEmpreendimento(empreendimento);
					empreendimentoBacia = facadeContext.getEntityManager()
							.merge(empreendimentoBacia);
					facadeContext.getEntityManager().persist(
							empreendimentoBacia);
				}
			}
		}

		/** ESTABELECE O RELACIONAMENTO ENTRE EMPREENDIMENTO E IMÓVEL * */

		List<EmpreendimentoImovel> imoveis = (List<EmpreendimentoImovel>) facadeContext
				.getRequest().getSession(true).getAttribute("imoveis");

		if (imoveis == null || !imoveis.listIterator().hasNext()) {
			throw new FacadeInfoException(
					"Cadastre pelo menos um Imóvel para o Empreendimento!");
		}

		for (ListIterator<EmpreendimentoImovel> iter = imoveis.listIterator(); iter
				.hasNext();) {

			EmpreendimentoImovel empreendimentoImovel = iter.next();
			empreendimentoImovel.setEmpreendimento(empreendimento);
			empreendimentoImovel = facadeContext.getEntityManager().merge(
					empreendimentoImovel);
			facadeContext.getEntityManager().persist(empreendimentoImovel);
		}

		empreendimento = facadeContext.getEntityManager().merge(empreendimento);
		facadeContext.getEntityManager().persist(empreendimento);

		// Inclusão do vínculo Pessoa/Empreendimento
		List<PessoaEmpreendimento> listPessoaEmpreendimento = (List<PessoaEmpreendimento>) session
				.get("listPessoaEmpreendimento");
		for (PessoaEmpreendimento pessoaEmpreendimento : listPessoaEmpreendimento) {
			PessoaEmpreendimento pessoaEmpreendimentoInsert = new PessoaEmpreendimento();
			pessoaEmpreendimentoInsert.setPkPessoaEmpreendimento(null);
			pessoaEmpreendimentoInsert.setEmpreendimento(empreendimento);
			Pessoa pessoa = facadeContext.getEntityManager().merge(
					pessoaEmpreendimento.getPessoa());
			pessoaEmpreendimentoInsert.setPessoa(pessoa);
			Papel papel = facadeContext.getEntityManager().merge(
					pessoaEmpreendimento.getPapel());
			pessoaEmpreendimentoInsert.setPapel(papel);
			facadeContext.getEntityManager()
					.persist(pessoaEmpreendimentoInsert);
		}

		/**
		 * Manda o Shape para o sisla
		 */
		String arquivoSHP = empreendimento.getShapeFileSHP();
		String arquivoDBF = empreendimento.getShapeFileDBF();
		String arquivoSHX = empreendimento.getShapeFileSHX();

		if (arquivoSHP != null && !arquivoSHP.equals("") && arquivoDBF != null
				&& !arquivoDBF.equals("") && arquivoSHX != null
				&& !arquivoSHX.equals("")) {
			saveEmpreendimentoToSISLA(empreendimento);
		}

	}

	private void saveEmpreendimentoToSISLA(Empreendimento empreendimento)
			throws FacadeInfoException {
		IClienteSISLA cliente = new ClienteSISLA();

		File file = new File(XContext.getRealUploadedPath(empreendimento
				.getShapeFileSHP()));
		FeatureIterator<SimpleFeature> iterator;
		try {
			String the_geom = "";
			iterator = shapeUtil.getFeatureIterator(file);
			Integer projecao = Integer.valueOf(empreendimento.getProjecao()
					.getCodigo());
			while (iterator.hasNext()) {
				Feature feature = iterator.next();
				the_geom = feature.getProperty("the_geom").getValue()
						.toString();
				the_geom = shapeUtil.normalizaWKT(the_geom);

				Collection<Property> properties = feature.getProperties();

				String classe = "";
				for (Property property : properties) {
					if (property.getName().toString().matches(".*[cC][lL][aA][sS][sS][eE].*")) {
						classe = property.getValue().toString();
					}
				}

				cliente.validarShapeFile(projecao, the_geom);

				
				cliente.inserirEmpreendimento(
						empreendimento.getPkEmpreendimento(),
						classe.toString(), true, projecao, the_geom);
				
			}
			iterator.close();

		} catch (MalformedURLException e) {
			logger.error("URL mal definida.",e);
			throw new FacadeInfoException(
					"Ocorreu um erro ao salvar o Shape File, favor verificar seu arquivo e tentar novamente.");
		} catch (IOException e) {
			logger.error("Erro de I/O ao processar o arquivo Shape File .",e);
			throw new FacadeInfoException(
					"Ocorreu um erro ao salvar o Shape File, favor verificar seu arquivo e tentar novamente.");
		} catch (NullPointerException e) {
			logger.error("Ocorreu um erro ao acessar uma propriedade ao processar o arquivo Shape File .", e);
			throw new FacadeInfoException("Ocorreu um erro inesperado no seu arquivo Shape e o SIRIEMA não pode processá-lo. Favor entrar em contato com o nosso suporte.");
		}

	}

}
