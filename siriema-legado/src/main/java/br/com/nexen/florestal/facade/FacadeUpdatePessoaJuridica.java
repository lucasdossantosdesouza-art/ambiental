package br.com.nexen.florestal.facade;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.HashMap;
import java.util.Map;
import java.util.StringTokenizer;

import org.apache.log4j.Logger;

import br.com.nexen.florestal.model.Estado;
import br.com.nexen.florestal.model.Municipio;
import br.com.nexen.florestal.model.NaturezaJuridica;
import br.com.nexen.florestal.model.Pais;
import br.com.nexen.florestal.model.Pessoa;
import br.com.nexen.florestal.model.PessoaFisica;
import br.com.nexen.florestal.model.PessoaJuridica;
import br.com.nexen.florestal.model.PessoaRamoAtividade;
import br.com.nexen.florestal.model.RamoAtividade;
import br.com.nexen.florestal.model.RelacaoPessoa;
import br.com.nexen.xfweb.exception.FacadeErrorException;
import br.com.nexen.xfweb.exception.FacadeException;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.exception.FacadeWarnException;
import br.com.nexen.xfweb.facade.EmptyFacade;
import br.com.nexen.xfweb.facade.XFacadeContext;
import br.com.nexen.xfweb.model.User;
import br.com.nexen.xfweb.util.QueryUtil;

public class FacadeUpdatePessoaJuridica extends EmptyFacade {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private static final Logger logger = Logger
			.getLogger(FacadeUpdatePessoaJuridica.class);

	public void execute(XFacadeContext facadeContext) throws FacadeException,
			FacadeErrorException, FacadeWarnException, FacadeInfoException {

		/***********************************************************************
		 * VERIFICA, CASO A PESSOA TENHA ESCOLHIDO EMPRESA NACIONAL, SE A NACIONALIDADE
		 * INFORMADA FOI BRASILEIRA
		 **********************************************************************/

		if ((facadeContext.getFields().get("cnpj") != null)
				&& (!facadeContext.getFields().get("cnpj").equals(""))) {
			if (!facadeContext.getFields().get("nacionalidade").toString()
					.equalsIgnoreCase("BRASILEIRA")) {
				throw new FacadeWarnException(
						"Caso escolha Empresa Nacional, a nacionalidade escolhida deve ser BRASILEIRA.");
			}
		}

		/**
		 * VERIFICA SE O CPF DO PROCURADOR É IGUAL AO DOS REPRESENTANTES LEGAIS *
		 */

		Integer fkRepresentanteLegal;
		Integer fkRepresentanteLegal2;
		
		if (facadeContext.getRequest().getParameter("cpfRep2") == null || facadeContext.getRequest().getParameter("cpfRep2").equals("")){
			facadeContext.getFields().put("representanteLegal2.pkPessoa","");
		}

		if ((facadeContext.getFields().get("representanteLegal.pkPessoa") != null)
				&& (!facadeContext.getFields().get("representanteLegal.pkPessoa")
						.equals(""))
				&& (facadeContext.getFields().get("representanteLegal2.pkPessoa") != null)
				&& (!facadeContext.getFields().get("representanteLegal2.pkPessoa")
						.equals(""))) {
			fkRepresentanteLegal = new Integer(facadeContext.getFields()
					.get("representanteLegal.pkPessoa").toString());
			fkRepresentanteLegal2 = new Integer(facadeContext.getFields()
					.get("representanteLegal2.pkPessoa").toString());
			if ((PessoaFisica.findByPrimaryKey(fkRepresentanteLegal).getCpf() != null)
					&& (PessoaFisica.findByPrimaryKey(fkRepresentanteLegal2).getCpf() != null)) {
				if (PessoaFisica
						.findByPrimaryKey(fkRepresentanteLegal)
						.getCpf()
						.equals(PessoaFisica.findByPrimaryKey(fkRepresentanteLegal2)
								.getCpf())) {
					throw new FacadeWarnException(
							"O CPF do Representante Legal é igual ao do Representante Legal 2 escolhido.");
				}
			} else {
				if (PessoaFisica.findByPrimaryKey(fkRepresentanteLegal).getPassaporte() != null
						&& PessoaFisica
								.findByPrimaryKey(fkRepresentanteLegal)
								.getPassaporte()
								.equals(PessoaFisica.findByPrimaryKey(
										fkRepresentanteLegal2).getPassaporte())) {
					throw new FacadeWarnException(
							"O Passaporte do Representante Legal é igual ao do Representante Legal 2 escolhido.");
				}
			}
		}

		/**
		 * Verifica se a pessoa selecionou pelo menos um Ramo de Atividade
		 */
		String[] ramos = facadeContext.getRequest().getParameterValues("ramoAtividade");

		if (ramos == null || "".equals(ramos)) {
			throw new FacadeInfoException("Informe pelo menos um Ramo de Atividade.");
		}

		/**
		 * Valida se o tipo e o numero da identificação extrangeia ja existe
		 */
		if (facadeContext.getFields().get("identificacaoEstrangeira") != null
				&& facadeContext.getFields().get("tipoIdentificacaoEstrangeira") != null) {

			String identificacaoEstrangeira = facadeContext.getFields()
					.get("identificacaoEstrangeira").toString();
			String tipo = facadeContext.getFields().get("tipoIdentificacaoEstrangeira")
					.toString();
			StringBuilder qry = new StringBuilder();
			qry.append("select obj from PessoaJuridica obj ");
			qry.append("where obj.identificacaoEstrangeira = :identificacaoEstrangeira ");
			qry.append("and obj.tipoIdentificacaoEstrangeira = :tipoIdentificacaoEstrangeira ");
			qry.append("and obj.pkPessoa <> :pkPessoa");
			Map<String, Object> parametros = new HashMap<String, Object>();
			parametros.put("identificacaoEstrangeira", identificacaoEstrangeira);
			parametros.put("tipoIdentificacaoEstrangeira", tipo);
			parametros.put("pkPessoa", facadeContext.getRequest().getXOId());

			PessoaJuridica pessoaJuridica = (PessoaJuridica) QueryUtil.getSingleResult(
					qry.toString(), parametros);
			if (pessoaJuridica != null) {
				throw new FacadeInfoException(
						"Já existe Pessoa Jurídica cadastrada para o "
								+ "Tipo de Identificação Estrangeira /Identificação Estrangeira informado");
			}
		}

		PessoaJuridica pessoaJuridica = PessoaJuridica.findByPrimaryKey(facadeContext
				.getRequest().getXOId());
		User user = User.findByPrimaryKey(pessoaJuridica.getUser().getPkUser());

		/**
		 * validando se o CNPJ informado já existe no banco
		 */
		if (facadeContext.getFields().get("cnpj") != null) {
			StringBuilder qry = new StringBuilder();
			qry.append("select obj from PessoaJuridica obj ");
			qry.append("where obj.cnpj = :cnpj ");
			qry.append("and obj.pkPessoa <> :pkPessoa");
			Map<String, Object> parametros = new HashMap<String, Object>();
			parametros.put("cnpj", facadeContext.getFields().get("cnpj").toString());
			parametros.put("pkPessoa", facadeContext.getRequest().getXOId());
			PessoaJuridica pessoaJuridicaAuxiliar = (PessoaJuridica) QueryUtil
					.getSingleResult(qry.toString(), parametros);
			if (pessoaJuridicaAuxiliar != null
					&& pessoaJuridicaAuxiliar.getCnpj().equals(
							facadeContext.getFields().get("cnpj").toString())) {
				throw new FacadeInfoException("O CNPJ informado já está cadastrado.");
			}
			/**
			 * validando se a identificação estrangeira informada já existe no banco
			 */
		} else if (facadeContext.getFields().get("identificacaoEstrangeira") != null) {
			StringBuilder qry = new StringBuilder();
			qry.append("select obj from PessoaJuridica obj ");
			qry.append("where obj.identificacaoEstrangeira = :identificacaoEstrangeira ");
			qry.append("and obj.pkPessoa <> :pkPessoa");
			Map<String, Object> parametros = new HashMap<String, Object>();
			parametros.put("identificacaoEstrangeira",
					facadeContext.getFields().get("identificacaoEstrangeira").toString());
			parametros.put("pkPessoa", facadeContext.getRequest().getXOId());
			PessoaJuridica pessoaJuridicaAuxiliar = (PessoaJuridica) QueryUtil
					.getSingleResult(qry.toString(), parametros);

			if (pessoaJuridicaAuxiliar != null
					&& pessoaJuridicaAuxiliar.getIdentificacaoEstrangeira().equals(
							facadeContext.getFields().get("identificacaoEstrangeira")
									.toString())) {
				throw new FacadeInfoException(
						"A identificação estrangeira informada já está cadastrada.");
			}
		} else {
			throw new FacadeInfoException(
					"É necessário informar o CNPJ ou a identificação estrangeira da empresa.");
		}

		if (facadeContext.getFields().containsKey("razaoSocial")
				&& !facadeContext.getFields().get("razaoSocial").toString()
						.equalsIgnoreCase("")) {
			pessoaJuridica.setRazaoSocial(facadeContext.getFields().get("razaoSocial")
					.toString());
			if (user != null) {
				user.setName(facadeContext.getFields().get("razaoSocial").toString());
			}
		}
		
		if (facadeContext.getFields().containsKey("nomeFantasia")
				&& !facadeContext.getFields().get("nomeFantasia").toString()
						.equalsIgnoreCase("")) {
			pessoaJuridica.setNomeFantasia(facadeContext.getFields().get("nomeFantasia")
					.toString());
		}

		if (facadeContext.getFields().containsKey("cnpj")
				&& !facadeContext.getFields().get("cnpj").toString().equalsIgnoreCase("")) {
			pessoaJuridica.setCnpj(facadeContext.getFields().get("cnpj").toString());
			/**
			 * Validando login do usuario a partir do tipo de identificacao informado
			 */
			if (user != null) {

				String login = facadeContext.getFields().get("cnpj").toString();

				/** Elimina as barras do número* */
				StringTokenizer sTLogin = new StringTokenizer(login, "/");
				String t = "";
				while (sTLogin.hasMoreTokens()) {
					t += sTLogin.nextToken();
				}
				login = t;

				/** Elimina os pontos do número* */
				sTLogin = new StringTokenizer(login, ".");
				t = "";
				while (sTLogin.hasMoreTokens()) {
					t += sTLogin.nextToken();
				}
				login = t;

				/** Elimina os traços do número* */
				sTLogin = new StringTokenizer(login, "-");
				t = "";
				while (sTLogin.hasMoreTokens()) {
					t += sTLogin.nextToken();
				}
				login = t;
				user.setLogin(login);
			}
		}

		if (facadeContext.getFields().containsKey("ufInscricaoEstadual.pkEstado")
				&& !facadeContext.getFields().get("ufInscricaoEstadual.pkEstado")
						.toString().equalsIgnoreCase("")) {
			// pessoaJuridica.setUfInscricaoEstadual(Estado
			// .findByPrimaryKey(new
			// Integer(facadeContext.getFields().get("ufInscricaoEstadual.pkEstado")
			// .toString())));
			pessoaJuridica.setUfInscricaoEstadual(Estado.findByUF(facadeContext
					.getFields().get("ufInscricaoEstadual.pkEstado").toString()));
		}

		if (facadeContext.getFields().containsKey("inscricaoEstadual")
				&& !facadeContext.getFields().get("inscricaoEstadual").toString()
						.equalsIgnoreCase("")) {
			pessoaJuridica.setInscricaoEstadual(facadeContext.getFields()
					.get("inscricaoEstadual").toString());
		}

		if (facadeContext.getFields().containsKey("inscricaoMunicipal")
				&& !facadeContext.getFields().get("inscricaoMunicipal").toString()
						.equalsIgnoreCase("")) {
			pessoaJuridica.setInscricaoMunicipal(facadeContext.getFields()
					.get("inscricaoMunicipal").toString());
		}

		if (facadeContext.getFields().containsKey("naturezaJuridica.pkNaturezaJuridica")
				&& !facadeContext.getFields().get("naturezaJuridica.pkNaturezaJuridica")
						.toString().equalsIgnoreCase("")) {
			pessoaJuridica.setNaturezaJuridica(NaturezaJuridica
					.findByPrimaryKey(new Integer(facadeContext.getFields()
							.get("naturezaJuridica.pkNaturezaJuridica").toString())));
		}

		if (facadeContext.getFields().containsKey("nacionalidade")
				&& !facadeContext.getFields().get("nacionalidade").toString()
						.equalsIgnoreCase("")) {
			pessoaJuridica.setNacionalidade(facadeContext.getFields()
					.get("nacionalidade").toString());
		} else {
			pessoaJuridica.setNacionalidade(null);
		}

		if (facadeContext.getFields().containsKey("identificacaoEstrangeira")
				&& !facadeContext.getFields().get("identificacaoEstrangeira").toString()
						.equalsIgnoreCase("")) {
			pessoaJuridica.setIdentificacaoEstrangeira(facadeContext.getFields()
					.get("identificacaoEstrangeira").toString());
			/**
			 * Validando login do usuario a partir do tipo de identificacao informado
			 */
			if (user != null) {
				user.setLogin(facadeContext.getFields().get("identificacaoEstrangeira")
						.toString());
			}
		}

		if (facadeContext.getFields().containsKey("tipoIdentificacaoEstrangeira")
				&& !facadeContext.getFields().get("tipoIdentificacaoEstrangeira")
						.toString().equalsIgnoreCase("")) {
			pessoaJuridica.setTipoIdentificacaoEstrangeira(facadeContext.getFields()
					.get("tipoIdentificacaoEstrangeira").toString());
		}

		if (facadeContext.getFields().containsKey("telefone")
				&& !facadeContext.getFields().get("telefone").toString()
						.equalsIgnoreCase("")) {
			pessoaJuridica.setTelefone(facadeContext.getFields().get("telefone")
					.toString());
		} else {
			pessoaJuridica.setTelefone(null);
		}

		if (facadeContext.getFields().containsKey("telefoneAlternativo1")
				&& !facadeContext.getFields().get("telefoneAlternativo1").toString()
						.equalsIgnoreCase("")) {
			pessoaJuridica.setTelefoneAlternativo1(facadeContext.getFields()
					.get("telefoneAlternativo1").toString());
		}

		if (facadeContext.getFields().containsKey("telefoneAlternativo2")
				&& !facadeContext.getFields().get("telefoneAlternativo2").toString()
						.equalsIgnoreCase("")) {
			pessoaJuridica.setTelefoneAlternativo2(facadeContext.getFields()
					.get("telefoneAlternativo2").toString());
		}

		if (facadeContext.getFields().containsKey("email")
				&& !facadeContext.getFields().get("email").toString()
						.equalsIgnoreCase("")) {
			pessoaJuridica.setEmail(facadeContext.getFields().get("email").toString());
			if (user != null) {
				user.setEmail(facadeContext.getFields().get("email").toString());
			}
		}

		if (facadeContext.getFields().containsKey("emailAlternativo")
				&& !facadeContext.getFields().get("emailAlternativo").toString()
						.equalsIgnoreCase("")) {
			pessoaJuridica.setEmailAlternativo(facadeContext.getFields()
					.get("emailAlternativo").toString());
		}

		if (facadeContext.getFields().containsKey("fax")
				&& !facadeContext.getFields().get("fax").toString().equalsIgnoreCase("")) {
			pessoaJuridica.setFax(facadeContext.getFields().get("fax").toString());
		}

		if (facadeContext.getFields().containsKey("faxAlternativo")
				&& !facadeContext.getFields().get("faxAlternativo").toString()
						.equalsIgnoreCase("")) {
			pessoaJuridica.setFaxAlternativo(facadeContext.getFields()
					.get("faxAlternativo").toString());
		}

		if (facadeContext.getFields().containsKey("dataInicioAtividade")
				&& !facadeContext.getFields().get("dataInicioAtividade").toString()
						.equalsIgnoreCase("")) {
			SimpleDateFormat format = new SimpleDateFormat("dd/MM/yyyy");
			try {
				pessoaJuridica.setDataInicioAtividade(format.parse(facadeContext
						.getFields().get("dataInicioAtividade").toString()));
			} catch (ParseException e) {
				logger.error(
						"Ocorreu um erro no parsing da data de inicio de atividades.", e);
				throw new FacadeInfoException(
						"Ocorreu um erro no preenchimento da data de inicio das atividades, favor tentar novamente.");

			}
		} else {
			pessoaJuridica.setDataInicioAtividade(null);
		}

		if (facadeContext.getFields().containsKey("complemento")
				&& !facadeContext.getFields().get("complemento").toString()
						.equalsIgnoreCase("")) {
			pessoaJuridica.setComplemento(facadeContext.getFields().get("complemento")
					.toString());
		}

		if (facadeContext.getFields().containsKey("endereco")
				&& !facadeContext.getFields().get("endereco").toString()
						.equalsIgnoreCase("")) {
			pessoaJuridica.setEndereco(facadeContext.getFields().get("endereco").toString());
		}

		Integer fkPais = new Integer(facadeContext.getFields().get("pais.pkPais")
				.toString());
		if (facadeContext.getFields().containsKey("pais.pkPais")
				&& !facadeContext.getFields().get("pais.pkPais").toString()
						.equalsIgnoreCase("")) {
			Pais pais = Pais.findByPrimaryKey(fkPais, facadeContext.getEntityManager());
			pessoaJuridica.setPais(pais);

			if (pais.getNome().toUpperCase().equals("BRASIL")) {
				if (facadeContext.getFields().containsKey("estado.pkEstado")
						&& !facadeContext.getFields().get("estado.pkEstado").toString()
								.equalsIgnoreCase("")) {
					pessoaJuridica
							.setEstado(Estado.findByPrimaryKey(new Integer(facadeContext
									.getFields().get("estado.pkEstado").toString()), facadeContext.getEntityManager()));
				} else {
					throw new FacadeInfoException("É necessário informar o estado.");
				}

				if (facadeContext.getFields().containsKey("municipio.pkMunicipio")
						&& !facadeContext.getFields().get("municipio.pkMunicipio")
								.toString().equalsIgnoreCase("")) {
					pessoaJuridica.setMunicipio(Municipio.findByPrimaryKey(new Integer(
							facadeContext.getFields().get("municipio.pkMunicipio")
									.toString()),facadeContext.getEntityManager()));
				} else {
					throw new FacadeInfoException("É necessário informar o município.");
				}
				pessoaJuridica.setProvincia(null);
				pessoaJuridica.setCidade(null);
			} else {
				if (facadeContext.getFields().containsKey("provincia")
						&& !facadeContext.getFields().get("provincia").toString()
								.equalsIgnoreCase("")) {
					pessoaJuridica.setProvincia(facadeContext.getFields()
							.get("provincia").toString());
				} else {
					throw new FacadeInfoException("É necessário informar a província.");
				}

				if (facadeContext.getFields().containsKey("cidade")
						&& !facadeContext.getFields().get("cidade").toString()
								.equalsIgnoreCase("")) {
					pessoaJuridica.setCidade(facadeContext.getFields().get("cidade")
							.toString());
				} else {
					throw new FacadeInfoException("É necessário informar a cidade.");
				}
				pessoaJuridica.setEstado(null);
				pessoaJuridica.setMunicipio(null);
			}
		} else {
			throw new FacadeInfoException("É necessário informar o país.");
		}

		if (facadeContext.getFields().containsKey("cep")
				&& !facadeContext.getFields().get("cep").toString().equalsIgnoreCase("")) {
			pessoaJuridica.setCep(facadeContext.getFields().get("cep").toString());
		}

		if (facadeContext.getFields().containsKey("status")
				&& !facadeContext.getFields().get("status").toString()
						.equalsIgnoreCase("")) {
			pessoaJuridica.setStatus(new Integer(facadeContext.getFields().get("status")
					.toString()));
		}

		if (facadeContext.getFields().containsKey("tipo")
				&& !facadeContext.getFields().get("tipo").toString().equalsIgnoreCase("")) {
			pessoaJuridica.setTipo(new Integer(facadeContext.getFields().get("tipo")
					.toString()));
		}

		pessoaJuridica = facadeContext.getEntityManager().merge(pessoaJuridica);
		user = facadeContext.getEntityManager().merge(user);
		facadeContext.getEntityManager().persist(pessoaJuridica);
		facadeContext.getEntityManager().persist(user);

		facadeContext.getRequest().setXOId(pessoaJuridica.getPkPessoa());

		String qry = "delete from RelacaoPessoa rp where rp.representado.pkPessoa = :fkRepresentado";
		facadeContext.getEntityManager().createQuery(qry)
				.setParameter("fkRepresentado", pessoaJuridica.getPkPessoa())
				.executeUpdate();

		if (facadeContext.getFields().containsKey("representanteLegal.pkPessoa")
				&& !facadeContext.getFields().get("representanteLegal.pkPessoa")
						.toString().equalsIgnoreCase("")) {
			RelacaoPessoa relacao = new RelacaoPessoa();
			relacao.setRepresentado(pessoaJuridica);
			relacao.setRepresentante(PessoaFisica.findPessoaByPrimaryKey(new Integer(
					facadeContext.getFields().get("representanteLegal.pkPessoa")
							.toString())));
			relacao.setTipoRelacao(new Integer(RelacaoPessoa.REPRESENTANTE_LEGAL));
			facadeContext.getEntityManager().persist(relacao);
		} else {
			throw new FacadeInfoException("Favor preencher o campo representante legal.");
		}

		if (facadeContext.getFields().containsKey("representanteLegal2.pkPessoa")
				&& !facadeContext.getFields().get("representanteLegal2.pkPessoa")
						.toString().equalsIgnoreCase("")) {
			RelacaoPessoa relacao2 = new RelacaoPessoa();
			relacao2.setRepresentado(pessoaJuridica);
			relacao2.setRepresentante(PessoaFisica.findPessoaByPrimaryKey(new Integer(
					facadeContext.getFields().get("representanteLegal2.pkPessoa")
							.toString())));
			relacao2.setTipoRelacao(new Integer(RelacaoPessoa.REPRESENTANTE_LEGAL));
			facadeContext.getEntityManager().persist(relacao2);
		}

		if (facadeContext.getFields().containsKey("procurador.pkPessoa")
				&& !facadeContext.getFields().get("procurador.pkPessoa").toString()
						.equalsIgnoreCase("")) {
			RelacaoPessoa relacao3 = new RelacaoPessoa();
			relacao3.setRepresentado(pessoaJuridica);
			relacao3.setRepresentante(Pessoa.findPessoaByPrimaryKey(new Integer(
					facadeContext.getFields().get("procurador.pkPessoa").toString())));
			relacao3.setTipoRelacao(new Integer(RelacaoPessoa.PROCURADOR));
			facadeContext.getEntityManager().persist(relacao3);
		}

		/***********************************************************************
		 * Estabelece o relacionamento entre os ramos de atividade e a pessoa
		 */

		qry = "delete from PessoaRamoAtividade pra where pra.pessoa.pkPessoa = :fkPessoa ";
		facadeContext.getEntityManager().createQuery(qry)
				.setParameter("fkPessoa", pessoaJuridica.getPkPessoa()).executeUpdate();

		if (ramos != null) {
			for (int i = 0; i < ramos.length; i++) {
				Integer fkRamoAtividade = new Integer(ramos[i]);
				PessoaRamoAtividade pessoaRamoAtividade = new PessoaRamoAtividade();
				pessoaRamoAtividade.setPessoa(pessoaJuridica);
				RamoAtividade ramoAtividade = RamoAtividade
						.findByPrimaryKey(fkRamoAtividade);
				ramoAtividade = facadeContext.getEntityManager().merge(ramoAtividade);
				pessoaRamoAtividade.setRamoAtividade(ramoAtividade);
				facadeContext.getEntityManager().persist(pessoaRamoAtividade);
			}
		}

	}

}
