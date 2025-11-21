package br.gov.ms.imasul.siriema.mb;

import java.util.ArrayList;
import java.util.List;

import javax.ejb.EJB;
import javax.enterprise.context.ConversationScoped;
import javax.inject.Inject;
import javax.inject.Named;

import br.gov.ms.imasul.siriema.annotation.PessoaLoggedIn;
import br.gov.ms.imasul.siriema.bo.IIndustriaBO;
import br.gov.ms.imasul.siriema.bo.IPessoaBO;
import br.gov.ms.imasul.siriema.bo.IRamoAtividadeBO;
import br.gov.ms.imasul.siriema.domain.MesesAno;
import br.gov.ms.imasul.siriema.domain.TipoPessoa;
import br.gov.ms.imasul.siriema.entity.IPessoa;
import br.gov.ms.imasul.siriema.entity.Industria;
import br.gov.ms.imasul.siriema.entity.IndustriaProdutoUnidade;
import br.gov.ms.imasul.siriema.entity.Pessoa;
import br.gov.ms.imasul.siriema.entity.PessoaRamoAtividade;
import br.gov.ms.imasul.siriema.entity.RamoAtividade;
import br.gov.ms.sgi.crud.exception.SGIException;
import br.gov.ms.sgi.crud.view.mb.BaseMB;

/**
 * @author lcmaia
 *
 */
@Named
@ConversationScoped
public class IndustriaMB extends BaseMB<Industria> {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private List<IndustriaProdutoUnidade> listCollector = new ArrayList<IndustriaProdutoUnidade>();
	
	private IndustriaProdutoUnidade industriaProdutoUnidade = new IndustriaProdutoUnidade();
	
	private List<MesesAno> mesesAno = new ArrayList<MesesAno>();
	
	@EJB
	private IIndustriaBO bo;
	
	@EJB IRamoAtividadeBO ramoAtividadeBO;
	
	@EJB
	private IPessoaBO pessoaBO;
	
	@Inject
	private RamoAtividadeMB ramoAtividadeMB;
	
	private RamoAtividade ramoAtividadePJ = new RamoAtividade();
	
	@Inject @PessoaLoggedIn IPessoa pessoaLoggedIn;
	
	@Inject DeclaracaoUsoMB declaracaoUsoMB;

	/**
	 * 
	 */
	public List<MesesAno> getMesesAno() {
		return mesesAno;
	}

	/**
	 * 
	 */
	public void setMesesAno(List<MesesAno> mesesAno) {
		this.mesesAno = mesesAno;
	}
	
	/* (non-Javadoc)
	 * @see br.gov.ms.sgi.crud.view.bean.BaseMB#viewNew()
	 */
	@Override
	public String viewNew() {
		if(getConversation().isTransient()){
			getConversation().begin();
		}
		return super.viewNew();
	}

	/* (non-Javadoc)
	 * @see br.gov.ms.sgi.crud.view.bean.BaseMB#viewEdit()
	 */
	@Override
	public String viewEdit() {
		try {
			listCollector = bo.getIndustriaProdutoUnidades(model);
			ramoAtividadeMB.setRamoAtividade(model.getRamoAtividade());
			ramoAtividadePJ = model.getRamoAtividade();
		} catch (SGIException e) {
			facesUtil.addMessage(e);
		}
		return super.viewEdit();
	}
	
	/* (non-Javadoc)
	 * @see br.gov.ms.sgi.crud.view.bean.BaseMB#save()
	 */
	@Override
	public String save(Boolean endConversation) {
		try {
			handleUpload();
			if (this.model == null) {
				this.model = new Industria();
			}
			if (pessoaLoggedIn.getTipoPessoa().equals(TipoPessoa.JURIDICA)) {
				model.setRamoAtividade(getRamoAtividadePJ());
				validacaoUtil.assertRequired(model.getRamoAtividade(),
						"Ramo de Atividade - Preenchimento obrigatório");
			}else {
				model.setRamoAtividade(ramoAtividadeMB.getRamoAtividade());
				validacaoUtil.assertRequired(model.getRamoAtividade(),
						"Ramo de Atividade - Preenchimento obrigatório");
				
			}
			if (!validacaoUtil.isValid()) {
				return null;
			}
			bo.deleteIndustriaProdutoUnidades(model);
			bo.save(model, getListCollector(), declaracaoUsoMB.getModel());

			if (!getConversation().isTransient()) {
				getConversation().end();
			}
		} catch (SGIException e) {
			this.facesUtil.addMessage(e);
			return null;
		}		
		return viewDefault();
	}
	
	public String addRow() {
		
		validacaoUtil.assertRequired(industriaProdutoUnidade.getTipoProduto(), "Tipo de Produto - Preenchimento obrigatório");
		validacaoUtil.assertRequired(industriaProdutoUnidade.getProduto(), "Produto - Preenchimento obrigatório");
		validacaoUtil.assertRequired(industriaProdutoUnidade.getProducaoDiaria(), "Produção Diária - Preenchimento obrigatório");
		validacaoUtil.assertRequired(industriaProdutoUnidade.getUnidadeProducaoDiaria(), "Unidade de Medida (Produção Diária) - Preenchimento obrigatório");
		validacaoUtil.assertRequired(industriaProdutoUnidade.getProducaoMensal(), "Produção Mensal - Preenchimento obrigatório");
		validacaoUtil.assertRequired(industriaProdutoUnidade.getUnidadeProducaoMensal(), "Unidade de Medida (Produção Mensal) - Preenchimento obrigatório");
		validacaoUtil.assertRequired(mesesAno, "Meses do Ano - Preenchimento obrigatório");
		
		if (!validacaoUtil.isValid()) return null;	
		
		for(MesesAno ma : mesesAno) {
			IndustriaProdutoUnidade obj = new IndustriaProdutoUnidade();
			obj.setTipoProduto(industriaProdutoUnidade.getTipoProduto());
			obj.setProduto(industriaProdutoUnidade.getProduto());
			obj.setProducaoDiaria(industriaProdutoUnidade.getProducaoDiaria());
			obj.setUnidadeProducaoDiaria(industriaProdutoUnidade.getUnidadeProducaoDiaria());
			obj.setProducaoMensal(industriaProdutoUnidade.getProducaoMensal());
			obj.setUnidadeProducaoMensal(industriaProdutoUnidade.getUnidadeProducaoMensal());
			obj.setMesesAno(ma);
			listCollector.add(obj);
		}

		industriaProdutoUnidade = new IndustriaProdutoUnidade();
		
		mesesAno.clear();
		return null;
	}
	
	public String deleteRow(IndustriaProdutoUnidade object) {
		listCollector.remove(object);
		return null;
	}

	/**
	 * @return the listCollector
	 */
	public List<IndustriaProdutoUnidade> getListCollector() {
		return listCollector;
	}

	/**
	 * @param listCollector the listCollector to set
	 */
	public void setListCollector(List<IndustriaProdutoUnidade> listCollector) {
		this.listCollector = listCollector;
	}

	/**
	 * @return the infraEstruturaTipoIntervencao
	 */
	public IndustriaProdutoUnidade getIndustriaProdutoUnidade() {
		return industriaProdutoUnidade;
	}

	/**
	 * @param infraEstruturaTipoIntervencao the infraEstruturaTipoIntervencao to set
	 */
	public void setIndustriaProdutoUnidade(
			IndustriaProdutoUnidade industriaProdutoUnidade) {
		this.industriaProdutoUnidade = industriaProdutoUnidade;
	}
	
	public List<RamoAtividade> getRamoAtividade(){
		List<PessoaRamoAtividade> pessoaRamoAtividades = new ArrayList<>();
		List<RamoAtividade> ramoAtividades = new ArrayList<>();
		pessoaRamoAtividades = pessoaBO.getPessoaRamoAtividades((Pessoa) pessoaLoggedIn);
		for (PessoaRamoAtividade pessoaRamoAtividade : pessoaRamoAtividades) {
			ramoAtividades.add(pessoaRamoAtividade.getRamoAtividade());
		}
	
		return ramoAtividades;
		
	}
	
	public Boolean isPessoaFisicaOuJuridica(){
		if (pessoaLoggedIn.getTipoPessoa().equals(TipoPessoa.JURIDICA)) {
			return true;
		}else {
			return false;
		}
	}

	public RamoAtividade getRamoAtividadePJ() {
		return ramoAtividadePJ;
	}

	public void setRamoAtividadePJ(RamoAtividade ramoAtividadePJ) {
		this.ramoAtividadePJ = ramoAtividadePJ;
	}
}
	