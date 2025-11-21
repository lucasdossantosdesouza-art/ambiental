package br.gov.ms.imasul.siriema.mb;

import java.util.*;

import javax.ejb.EJB;
import javax.enterprise.context.ConversationScoped;
import javax.faces.application.FacesMessage;
import javax.faces.context.FacesContext;
import javax.inject.Inject;
import javax.inject.Named;

import br.gov.ms.imasul.siriema.entity.*;
import org.primefaces.model.SortOrder;

import br.gov.ms.imasul.siriema.bo.IPessoaBO;
import br.gov.ms.imasul.siriema.bo.IPessoaFisicaBO;
import br.gov.ms.imasul.siriema.bo.ITecnicoBO;
import br.gov.ms.imasul.siriema.domain.TipoIdentificacaoPessoa;
import br.gov.ms.imasul.siriema.domain.TipoPessoa;
import br.gov.ms.sgi.crud.exception.SGIException;
import br.gov.ms.sgi.crud.exception.SGIInfoException;
import br.gov.ms.sgi.crud.view.mb.BaseMB;
import br.gov.ms.sgi.crud.view.model.BaseLazyDataModel;

import org.primefaces.event.SelectEvent;

@Named
@ConversationScoped
public class TecnicoMB extends BaseMB<PessoaFisica> {

	private static final long serialVersionUID = 1L;

	@EJB
	private IPessoaBO pessoaBO;

	@EJB
	private IPessoaFisicaBO pessoaFisicaBO;

	@EJB
	private ITecnicoBO tecnicoBO;

	@Inject
	private RamoAtividadeMB ramoAtividadeMB;

	@Inject
	private CentroInformacaoMB centroInformacaoMB;

	private TipoIdentificacaoPessoa tipoIdentificacaoPessoa;

	@SuppressWarnings("unused")
	private TipoIdentificacaoPessoa tipoIdentificacaoTecnico;

	private PessoaRamoAtividade pessoaRamoAtividade = new PessoaRamoAtividade();

	private List<PessoaRamoAtividade> ramoAtividades = new ArrayList<PessoaRamoAtividade>();

	private Municipio mun;

	private Integer id = 0;

	private String cpfSelecionado;

	private String passaporteSelecionado;

	private PessoaFisica pessoaSelecionada;

	public void reiniciarCadastroPorTipo() {
		// Se quiser reusar o mesmo objeto:
		this.model = getModelInstance();

		model.setPropriedadesTecnico(new PropriedadesTecnico());
		if (this.getTipoIdentificacaoPessoa().equals("CPF")) {
			tipoIdentificacaoPessoa = TipoIdentificacaoPessoa.CPF;
		} else {
			tipoIdentificacaoPessoa = TipoIdentificacaoPessoa.PASSAPORTE;
		}

		this.model.setTipo(TipoPessoa.TECNICO);


	}


	public String labelPessoaPassaporte(Object o) {
		if (o instanceof PessoaFisica) {
			PessoaFisica pf = (PessoaFisica) o;
			String num = (pf.getPassaporte() == null ? "-" : pf.getPassaporte());
			String nome = (pf.getNome() == null ? "" : pf.getNome());
			String data = "-";
			try {
				if (pf.getDataPassaporte() != null) {
					data = new java.text.SimpleDateFormat("dd/MM/yyyy").format(pf.getDataPassaporte());
					this.getModel().setDataPassaporte(pf.getDataPassaporte());
				}
			} catch (Exception ignore) {}
			return num + " — " + nome + " — " + data;

		}
		return (o == null ? "-" : o.toString());
	}

	public java.util.List<PessoaFisica> autoCompletePassaporte(String query) {
		if (query == null || (query = query.trim()).isEmpty()) return java.util.Collections.emptyList();

		java.util.Date dataExp = (this.getModel() != null ? this.getModel().getDataPassaporte() : null);
		String numero = query.trim();

		try {
			// Se houver data, pesquisar pela chave composta (exato):
			if (dataExp != null) {

			}
			java.util.List<PessoaFisica> list = pessoaFisicaBO.findByPassaporteLike(numero);
			return (list);
		} catch (Exception e) {
			return java.util.Collections.emptyList();
		}
	}

	public String getCpfSelecionado() {
		// Lazy-restore: se o input estiver vazio mas o model tem CPF, preenche
		if ((cpfSelecionado == null || cpfSelecionado.trim().isEmpty()) && getModel() != null) {
			cpfSelecionado = getModel().getCpf();
		}
		return cpfSelecionado;
	}

	public void setCpfSelecionado(String cpfSelecionado) {
		this.cpfSelecionado = cpfSelecionado;
	}


	private static String onlyDigits(String s) {
		return (s == null) ? "" : s.replaceAll("\\D", "");
	}

	public void onPessoaSelecionadaByPassport(SelectEvent event) {
		String numeroSelecionado = (String) event.getObject();
		Date data = (this.getModel() != null ? this.getModel().getDataPassaporte() : null);
		List<PessoaFisica> list = pessoaFisicaBO.findByPassaporteAndData(numeroSelecionado, data);
		if (list == null || list.isEmpty()) {
			return;
		}
		PessoaFisica pf = list.get(0);

		this.getModel().setNome(pf.getNome());
		this.getModel().setEstadoEmissor(pf.getEstadoEmissor());
		this.getModel().setPassaporte(pf.getPassaporte());
		this.getModel().setDataPassaporte(pf.getDataPassaporte());
		this.getModel().setDataNascimento(pf.getDataNascimento());
		this.getModel().setSexo(pf.getSexo());
		this.getModel().setEmail(pf.getEmail());
		this.getModel().setTelefone(pf.getTelefone());

		this.getModel().setPropriedadesTecnico(new PropriedadesTecnico());
		this.setTipoIdentificacaoPessoa(TipoIdentificacaoPessoa.CPF);
		this.getModel().setTipo(TipoPessoa.TECNICO);

		this.getModel().setNaturalidade(pf.getNaturalidade());
		this.getModel().setNacionalidade(pf.getNacionalidade());
		this.getModel().setEstadoCivil(pf.getEstadoCivil());

		this.getModel().setProfissao(pf.getProfissao());
		this.getModel().setCargo(pf.getCargo());

		this.getModel().setTelefoneAlternativo1(pf.getTelefoneAlternativo1());
		this.getModel().setTelefoneAlternativo2(pf.getTelefoneAlternativo2());

		this.getModel().setEmailAlternativo(pf.getEmailAlternativo());

		this.getModel().setFax(pf.getFax());
		this.getModel().setFaxAlternativo(pf.getFaxAlternativo());

		this.getModel().setEndereco(pf.getEndereco());
		this.getModel().setComplemento(pf.getComplemento());
		this.getModel().setCaixaPostal(pf.getCaixaPostal());
		this.getModel().setCidade(pf.getCidade());
		this.getModel().setCep(pf.getCep());

		this.getModel().setPessoaRamoAtividades(pf.getPessoaRamoAtividades());


		this.setTipoIdentificacaoPessoa(
				(pf.getCpf() != null && !pf.getCpf().trim().isEmpty())
						? TipoIdentificacaoPessoa.CPF
						: TipoIdentificacaoPessoa.PASSAPORTE
		);
	}

	public void onPessoaSelecionada(SelectEvent event) {
		Object obj = event.getObject();
		PessoaFisica pf = null;

		if (!(obj instanceof PessoaFisica)) {
			String cpf = (obj == null ? null : obj.toString());
			this.cpfSelecionado = cpf;
			if (cpf != null && !cpf.trim().isEmpty()) {
				String digits = onlyDigits(cpf);
				Pessoa pessoa = pessoaFisicaBO.findByCPF(digits);
				if (!(pessoa instanceof PessoaFisica) || pessoa == null) {
					pessoa = pessoaFisicaBO.findByCPF(maskCpf(digits));
				}
				if (pessoa instanceof PessoaFisica) pf = (PessoaFisica) pessoa;
			} else {
				// Se o autocomplete est  com itemValue="#{p}" (objeto):
				pf = (PessoaFisica) obj;
				this.cpfSelecionado = pf.getCpf();
			}
		}

		if (pf != null) {

			try {
				PessoaFisica full = pessoaFisicaBO.findByIdFetchContatos(pf.getId());
				if (full != null) pf = full;
			} catch (SGIException ignore) {}

			setModel(pf);
			setId(pf.getId());// fonte  nica p/ outras abas
			this.getModel().setId(pf.getId());
			this.pessoaSelecionada = pf;
			// Copia os dados essenciais:

			this.getModel().setCpf(pf.getCpf());
			this.getModel().setNome(pf.getNome());
			this.getModel().setDataNascimento(pf.getDataNascimento());

			this.getModel().setRg(pf.getRg());
			this.getModel().setEstadoEmissor(pf.getEstadoEmissor());
			this.getModel().setOrgaoEmissor(pf.getOrgaoEmissor());
			this.getModel().setSexo(pf.getSexo());
			this.getModel().setEmail(pf.getEmail());
			this.getModel().setTelefone(pf.getTelefone());

			this.getModel().setPropriedadesTecnico(new PropriedadesTecnico());
			this.setTipoIdentificacaoPessoa(TipoIdentificacaoPessoa.CPF);
			this.getModel().setTipo(TipoPessoa.TECNICO);

			this.getModel().setNaturalidade(pf.getNaturalidade());
			this.getModel().setNacionalidade(pf.getNacionalidade());
			this.getModel().setEstadoCivil(pf.getEstadoCivil());

			this.getModel().setProfissao(pf.getProfissao());
			this.getModel().setCargo(pf.getCargo());

			this.getModel().setTelefoneAlternativo1(pf.getTelefoneAlternativo1());
			this.getModel().setTelefoneAlternativo2(pf.getTelefoneAlternativo2());

			this.getModel().setEmailAlternativo(pf.getEmailAlternativo());

			this.getModel().setFax(pf.getFax());
			this.getModel().setFaxAlternativo(pf.getFaxAlternativo());

			this.getModel().setEndereco(pf.getEndereco());
			this.getModel().setComplemento(pf.getComplemento());
			this.getModel().setCaixaPostal(pf.getCaixaPostal());
			this.getModel().setCidade(pf.getCidade());
			this.getModel().setCep(pf.getCep());

			this.getModel().setPessoaRamoAtividades(pf.getPessoaRamoAtividades());

		}

	}

	private static String maskCpf(String digits) {
		if (digits == null) return null;
		String d = digits.replaceAll("\\D", "");
		if (d.length() != 11) return digits; // devolve como veio se n o for 11
		return d.substring(0,3) + "." + d.substring(3,6) + "." + d.substring(6,9) + "-" + d.substring(9);
	}

	public List<PessoaFisica> autoCompletePessoaFisica(String query) {
		if (query == null || (query = query.trim()).isEmpty()) return Collections.emptyList();
		String q = query.trim();
		if (q.isEmpty()) return java.util.Collections.emptyList();

		String digits = onlyDigits(q);

		try {
			// 1) CPF completo -> tente SEM m scara e depois COM m scara
			if (digits.length() == 11) {
				Pessoa pessoa = pessoaFisicaBO.findByCPF(digits); // seu BO atual
				if (pessoa == null) {
					pessoa = pessoaFisicaBO.findByCPF(maskCpf(digits));
				}
				PessoaFisica pf = (pessoa instanceof PessoaFisica) ? (PessoaFisica) pessoa : null;
				return java.util.Collections.singletonList(pf);
			}
			return java.util.Collections.emptyList();

		} catch (Exception e) {
			return java.util.Collections.emptyList();
		}

	}

	public String labelPessoa(Object o){
		if (o instanceof PessoaFisica){
			PessoaFisica pf = (PessoaFisica)o;
			String cpf = (pf.getCpf()==null? "-" : pf.getCpf());
			String nome = (pf.getNome()==null? "" : pf.getNome());
			return cpf + " - " + nome;
		}

		return (o==null? "-" : o.toString());
	}

	public void setId(Integer id){
		this.id = id;
		this.model = pessoaFisicaBO.findById(PessoaFisica.class, id);
		if(model != null && model.isPersistent()){
			this.getTipoIdentificacaoTecnico(this.getModel());
		}
	}

	public Integer getId(){
		return this.id;
	}

	public TipoIdentificacaoPessoa getTipoIdentificacaoTecnico(PessoaFisica pessoaFisica) {
		if (pessoaFisica.getCpf() != null) {
			this.setTipoIdentificacaoPessoa(TipoIdentificacaoPessoa.CPF) ;
		} else {
			this.setTipoIdentificacaoTecnico(TipoIdentificacaoPessoa.PASSAPORTE);
		}
		return tipoIdentificacaoPessoa;
	}

	/**
	 * @param tipoIdentificacaoTecnico the tipoIdentificacaoTecnico to set
	 */
	public void setTipoIdentificacaoTecnico(
			TipoIdentificacaoPessoa tipoIdentificacaoTecnico) {
		this.tipoIdentificacaoTecnico = tipoIdentificacaoTecnico;
	}

	public TecnicoMB() {
		orderListBy = "nome";
	}

	@Override
	public String viewNew() {
		String result = super.viewNew();
		//super.beginConversation();
		//model = new PessoaFisica();
		model.setPropriedadesTecnico(new PropriedadesTecnico());
		tipoIdentificacaoPessoa = TipoIdentificacaoPessoa.CPF;
		this.model.setTipo(TipoPessoa.TECNICO);
		return result;
	}

	@Override
	public String viewEdit() {
		String result = super.viewEdit();

		ramoAtividades = pessoaBO.getPessoaRamoAtividades(model);
		centroInformacaoMB.setCentroInformacao(this.getModel().getPropriedadesTecnico().getCentroInformacao());

		if (this.getModel().getCpf() != null) {
			this.setTipoIdentificacaoPessoa(TipoIdentificacaoPessoa.CPF) ;
		} else {
			this.setTipoIdentificacaoPessoa(TipoIdentificacaoPessoa.PASSAPORTE);
		}

		return result;
	}

	@Override
	public String viewDetail() {
		if(model != null){
			ramoAtividades = pessoaBO.getPessoaRamoAtividades(model);

			if (this.getModel().getCpf() != null) {
				this.setTipoIdentificacaoPessoa(TipoIdentificacaoPessoa.CPF) ;
			} else {
				this.setTipoIdentificacaoPessoa(TipoIdentificacaoPessoa.PASSAPORTE);
			}
		}
		return super.viewDetail();
	}

	@Override
	public String save() {
		try {

			boolean novoCadastro = false;
			if(this.getModel().getId() == null){
				novoCadastro = true;
			}
			this.getModel().getPropriedadesTecnico().setCentroInformacao(centroInformacaoMB.getCentroInformacao());

			model.setPessoaRamoAtividades(ramoAtividades);
			this.setModel(tecnicoBO.save(this.model, model.getPessoaRamoAtividades(), this.getTipoIdentificacaoPessoa()));

			return viewDefaultRedirect();
		} catch (SGIInfoException e) {
			FacesContext.getCurrentInstance().addMessage(null,
					new FacesMessage(FacesMessage.SEVERITY_ERROR,
							e.getMessage(),
							""));
			this.facesUtil.addMessage(e);
			return viewDefault(true);
		} catch (SGIException e) {
			FacesContext.getCurrentInstance().addMessage(null,
					new FacesMessage(FacesMessage.SEVERITY_ERROR,
							e.getMessage(),
							""));
			this.facesUtil.addMessage(e);
			return null;
		} catch (Exception e) {
			FacesContext.getCurrentInstance().addMessage(null,
					new FacesMessage(FacesMessage.SEVERITY_ERROR,
							"Erro ao salvar dados: "+e.getMessage(),
							""));
			e.printStackTrace();
			this.facesUtil.addErrorMessage(null, "Erro ao salvar dados.");
			return null;
		}
	}

	public List<PessoaFisica> autoCompleteByNome(String nomeTecnico) {
		try {
			if (nomeTecnico.length() > 2) {
				List<PessoaFisica> listTecnicos = tecnicoBO.autoCompleteByNome(nomeTecnico);

				if (listTecnicos != null && listTecnicos.size() > 0) {
					return listTecnicos;
				} else {
					FacesContext.getCurrentInstance().addMessage(null,
							new FacesMessage(FacesMessage.SEVERITY_ERROR,
									"T cnico n o encontrado no sistema.",
									""));
					this.facesUtil.addInfoMessage(null, "T cnico n o encontrado no sistema.");
					return null;
				}
			} else {
				return null;
			}
		} catch (Exception e) {
			FacesContext.getCurrentInstance().addMessage(null,
					new FacesMessage(FacesMessage.SEVERITY_ERROR,
							"Erro ao consultar cadastro de t cnicos: "+e.getMessage(),
							""));
			this.facesUtil.addErrorMessage(null, "Erro ao consultar cadastro de t cnicos.");
			return null;
		}
	}

	public String reenviaSenha(){
		try {
			tecnicoBO.reenviaSenha(this.model);
			FacesContext.getCurrentInstance().addMessage(null,
					new FacesMessage(FacesMessage.SEVERITY_ERROR,
							"Uma nova senha foi gerada e enviada ao seu e-mail. Verifique-o dentro de alguns minutos.",
							""));
			this.facesUtil.addInfoMessage(null, "Uma nova senha foi gerada e enviada ao seu e-mail. Verifique-o dentro de alguns minutos.");
		}catch (SGIInfoException e) {
			FacesContext.getCurrentInstance().addMessage(null,
					new FacesMessage(FacesMessage.SEVERITY_INFO,
							e.getMessage(),
							""));
			this.facesUtil.addMessage(e);
		}catch (SGIException e) {
			FacesContext.getCurrentInstance().addMessage(null,
					new FacesMessage(FacesMessage.SEVERITY_ERROR,
							e.getMessage(),
							""));
			this.facesUtil.addMessage(e);
		}catch (Exception e) {
			FacesContext.getCurrentInstance().addMessage(null,
					new FacesMessage(FacesMessage.SEVERITY_ERROR,
							"Erro ao enviar email."+e.getMessage(),
							""));
			e.printStackTrace();
			this.facesUtil.addErrorMessage(null, "Erro ao enviar email.");
		}
		return null;
	}

	public String destituirTecnico(){
		try {
			tecnicoBO.destituirTecnico(this.model);
			FacesContext.getCurrentInstance().addMessage(null,
					new FacesMessage(FacesMessage.SEVERITY_INFO,
							"T cnico destitu do com sucesso!",
							""));
			this.facesUtil.addInfoMessage(null, "T cnico destitu do com sucesso!");
		}catch (SGIException e) {
			FacesContext.getCurrentInstance().addMessage(null,
					new FacesMessage(FacesMessage.SEVERITY_ERROR,
							e.getMessage(),
							""));
			this.facesUtil.addMessage(e);
		}catch (Exception e) {
			FacesContext.getCurrentInstance().addMessage(null,
					new FacesMessage(FacesMessage.SEVERITY_ERROR,
							"Erro ao destituir t cnico: "+e.getMessage(),
							""));
			e.printStackTrace();
			this.facesUtil.addErrorMessage(null, "Erro ao destituir t cnico.");
		}
		return null;
	}

	public void addPessoaRamoAtividade() {
		//pega o ramo atividade setado pelo componente
		validacaoUtil.assertRequired(ramoAtividadeMB.getRamoAtividade(), "Selecione um Ramo de Atividade.");

		if (!validacaoUtil.isValid()) return;

		pessoaRamoAtividade.setRamoAtividade(ramoAtividadeMB.getRamoAtividade());
		pessoaRamoAtividade.setPessoa(model);
		ramoAtividades.add(pessoaRamoAtividade);

		pessoaRamoAtividade = new PessoaRamoAtividade();

		ramoAtividadeMB.setRamoAtividade(null);
	}

	public void deletePessoaRamoAtividade(PessoaRamoAtividade ramoAtividade) {
		ramoAtividades.remove(ramoAtividade);
	}

	public List<PessoaFisica> getAllByCentroInformacao(CentroInformacao centroInformacao) {
		try {
			return tecnicoBO.getAllByCentroInformacao(centroInformacao);
		} catch (Exception e) {
			FacesContext.getCurrentInstance().addMessage(null,
					new FacesMessage(FacesMessage.SEVERITY_ERROR,
							e.getMessage(),
							""));
			e.printStackTrace();
			return null;
		}
	}

	/**
	 * @return the tipoIdentificacaoPessoa
	 */
	public TipoIdentificacaoPessoa getTipoIdentificacaoPessoa() {
		return tipoIdentificacaoPessoa;
	}

	/**
	 * @param tipoIdentificacaoPessoa the tipoIdentificacaoPessoa to set
	 */
	public void setTipoIdentificacaoPessoa(TipoIdentificacaoPessoa tipoIdentificacaoPessoa) {
		this.tipoIdentificacaoPessoa = tipoIdentificacaoPessoa;
	}

	/**
	 * @return the ramoAtividades
	 */
	public List<PessoaRamoAtividade> getRamoAtividades() {
		return ramoAtividades;
	}

	/**
	 * @param ramoAtividades the ramoAtividades to set
	 */
	public void setRamoAtividades(List<PessoaRamoAtividade> ramoAtividades) {
		this.ramoAtividades = ramoAtividades;
	}

	/**
	 * @return the pessoaRamoAtividade
	 */
	public PessoaRamoAtividade getPessoaRamoAtividade() {
		return pessoaRamoAtividade;
	}

	/**
	 * @param pessoaRamoAtividade the pessoaRamoAtividade to set
	 */
	public void setPessoaRamoAtividade(PessoaRamoAtividade pessoaRamoAtividade) {
		this.pessoaRamoAtividade = pessoaRamoAtividade;
	}

	public Municipio getMun() {
		return mun;
	}

	public void setMun(Municipio mun) {
		this.mun = mun;
	}

	@Override
	public void loadList() {
		list = pessoaFisicaBO.findAllByTipo(TipoPessoa.TECNICO);
	}

	@Override
	public void loadLazyList() throws Exception {
		lazyList = new BaseLazyDataModel<PessoaFisica>() {

			/**
			 *
			 */
			private static final long serialVersionUID = 1L;

			@Override
			public List<PessoaFisica> load(int startingAt, int maxPerPage, String sortField,
										   SortOrder sortOrder, Map<String, String> filters) {
				datasource = pessoaFisicaBO.findAllByTipo(TipoPessoa.TECNICO, startingAt, maxPerPage);
				if (getRowCount() == 0) {
					setRowCount(pessoaFisicaBO.countAllByTipo(TipoPessoa.TECNICO).intValue());
				}
				setPageSize(maxPerPage);
				return datasource;
			}

		};
	}

	@Override
	public String lazySearch() {
		filters.put("tipo", TipoPessoa.TECNICO);
		return super.lazySearch();
	}

	@Override
	public String viewFilter() {
		filters.put("tipo", TipoPessoa.TECNICO);
		return super.viewFilter();
	}

	@Override
	public void clearFilters() {
		super.clearFilters();
		filters.put("tipo", TipoPessoa.TECNICO);
	}

	public List<RelacaoPessoa> procuradoresPessoa(){
		try{
			getModel();
			return pessoaBO.getRelacaoPessoaByPessoaAndTipoProcurador(model);
		}catch(SGIException e){
			FacesContext.getCurrentInstance().addMessage(null,
					new FacesMessage(FacesMessage.SEVERITY_ERROR,
							e.getMessage(),
							""));
			facesUtil.addMessage(e);
		}
		return null;
	}

}