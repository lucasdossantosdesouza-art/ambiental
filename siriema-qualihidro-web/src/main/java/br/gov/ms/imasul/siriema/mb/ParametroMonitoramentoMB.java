package br.gov.ms.imasul.siriema.mb;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import javax.ejb.EJB;
import javax.enterprise.context.ConversationScoped;
import javax.inject.Named;

import org.primefaces.event.TransferEvent;
import org.primefaces.model.DualListModel;

import br.gov.ms.imasul.siriema.bo.IParametroMonitoramentoBO;
import br.gov.ms.imasul.siriema.bo.IRecipienteAmostraBO;
import br.gov.ms.imasul.siriema.bo.ITipoPreservacaoAmostraBO;
import br.gov.ms.imasul.siriema.domain.Operador;
import br.gov.ms.imasul.siriema.entity.ParametroMonitoramento;
import br.gov.ms.imasul.siriema.entity.ParametroMonitoramentoRecipiente;
import br.gov.ms.imasul.siriema.entity.ParametroMonitoramentoTipoPreservacao;
import br.gov.ms.imasul.siriema.entity.RecipienteAmostra;
import br.gov.ms.imasul.siriema.entity.TipoPreservacaoAmostra;
import br.gov.ms.imasul.siriema.entity.ValorReferenciaParametroMonitoramento;
import br.gov.ms.imasul.siriema.entity.VariavelAnaliseParametroMonitoramento;
import br.gov.ms.sgi.crud.exception.SGIException;
import br.gov.ms.sgi.crud.view.mb.BaseMB;

/**
 *
 */
@Named
@ConversationScoped
public class ParametroMonitoramentoMB extends BaseMB<ParametroMonitoramento> {

	/**
	 *
	 */
	private static final long serialVersionUID = 1L;

	private DualListModel<TipoPreservacaoAmostra> tipoPreservacaoAmostrasDualList = new DualListModel<TipoPreservacaoAmostra>();
	private List<TipoPreservacaoAmostra> tipoPreservacaoAmostraSourceList = new ArrayList<TipoPreservacaoAmostra>();
	private List<TipoPreservacaoAmostra> tipoPreservacaoAmostraTargetList = new ArrayList<TipoPreservacaoAmostra>();

	private DualListModel<RecipienteAmostra> recipienteAmostrasDualList = new DualListModel<RecipienteAmostra>();
	private List<RecipienteAmostra> recipienteAmostraSourceList = new ArrayList<RecipienteAmostra>();
	private List<RecipienteAmostra> recipienteAmostraTargetList = new ArrayList<RecipienteAmostra>();

	private VariavelAnaliseParametroMonitoramento variavelAnalise = new VariavelAnaliseParametroMonitoramento();
	
	private List<VariavelAnaliseParametroMonitoramento> variaveisAnalise  = new ArrayList<VariavelAnaliseParametroMonitoramento>() ;
	private List<String> listaString;

	private ValorReferenciaParametroMonitoramento valorReferencia = new ValorReferenciaParametroMonitoramento();
	private List<ValorReferenciaParametroMonitoramento> valoresReferencia = new ArrayList<ValorReferenciaParametroMonitoramento>();
	
	/**
	 * @return the listaString
	 */
	public List<String> getListaString() {
		return listaString;
	}

	/**
	 * @param listaString the listaString to set
	 */
	public void setListaString(List<String> listaString) {
		this.listaString = listaString;
	}

	@EJB
	private IParametroMonitoramentoBO parametroMonitoramentoBO;
	@EJB
	private IRecipienteAmostraBO recipienteAmostraBO;
	@EJB
	private ITipoPreservacaoAmostraBO tipoPreservacaoAmostraBO;
	
	/**
	 * Atributo para habilita o campo determinação ao incluir um parâmetro de monitoramento
	 */
	private Boolean disabledDeterminacao = false;

	@Override
	public List<ParametroMonitoramento> getList() {
		super.orderListBy = "nome";
		return super.getList();
	}

	@Override
	public String viewNew() {
		if (getConversation().isTransient()) {
			getConversation().begin();
		}
		this.setDisabledDeterminacao(false);
		return super.viewNew();
	}

	@Override
	public String viewEdit() {
		setupModel();
//		desabilitar o campo determinação para a edição do parametro
		this.setDisabledDeterminacao(true);
		populateRecipienteAmostrasDualList();
		populateTipoPreservacaoAmostrasDualList();
		return super.viewEdit();
	}

	@Override
	public String viewDetail() {
		setupModel();
		populateRecipienteAmostrasDualList();
		populateTipoPreservacaoAmostrasDualList();
		return super.viewDetail();
	}

	public String viewLocalizar() {
		beginConversation();
		return "localizar?faces-redirect=true";
	}

	@Override
	public String save(Boolean endConversation) {
		try {
			// set ordem variaveis de analise
			if (!variaveisAnalise.isEmpty()) {
				Integer ordem = variaveisAnalise.size();
				for (VariavelAnaliseParametroMonitoramento variavel : variaveisAnalise) {
					variavel.setOrdem(ordem--);
				}
			}
			
			parametroMonitoramentoBO.save(
				model,
				variaveisAnalise,
				valoresReferencia,
				tipoPreservacaoAmostrasDualList.getTarget(),
				recipienteAmostrasDualList.getTarget());
			if (!getConversation().isTransient() && endConversation) {
				getConversation().end();
			}
		} catch (SGIException e) {
			this.facesUtil.addMessage(e);
			return null;
		}
		return viewDefaultRedirect();
	}

	public DualListModel<RecipienteAmostra> getRecipienteAmostrasDualList() {
		try {

			recipienteAmostraSourceList = recipienteAmostraBO.findAll(RecipienteAmostra.class, "nome");

			recipienteAmostraSourceList.removeAll(recipienteAmostraTargetList);

			recipienteAmostrasDualList.setSource(recipienteAmostraSourceList);

		} catch (SGIException e) {
			facesUtil.addMessage(e);
		}

		return recipienteAmostrasDualList;
	}

	/**
	 * @param recipienteAmostrasDualList the recipienteAmostras to set
	 */
	public void setRecipienteAmostrasDualList(DualListModel<RecipienteAmostra> recipienteAmostrasDualList) {
		this.recipienteAmostrasDualList = recipienteAmostrasDualList;
	}

	public void onTransferRecipienteAmostra(TransferEvent event) {
		for(Object item : event.getItems()) {
			if (!recipienteAmostraTargetList.contains(item)) {
				recipienteAmostraTargetList.add((RecipienteAmostra) item);
			} else {
				recipienteAmostraTargetList.remove((RecipienteAmostra) item);
			}
        }

		recipienteAmostrasDualList.setTarget(recipienteAmostraTargetList);
    }

	private void populateRecipienteAmostrasDualList() {
		try {

			recipienteAmostraSourceList = recipienteAmostraBO.findAll(RecipienteAmostra.class, "nome");

			List<ParametroMonitoramentoRecipiente> listaRecipientes = parametroMonitoramentoBO.getParametroMonitoramentoRecipientes(this.getModel());
			for (ParametroMonitoramentoRecipiente pmr : listaRecipientes) {
				recipienteAmostraTargetList.add(pmr.getRecipienteAmostra());
			}

			recipienteAmostraSourceList.removeAll(recipienteAmostraTargetList);
			recipienteAmostrasDualList = new DualListModel<RecipienteAmostra>(recipienteAmostraSourceList, recipienteAmostraTargetList);

		} catch (SGIException e) {
			facesUtil.addMessage(e);
		}
	}

	public DualListModel<TipoPreservacaoAmostra> getTipoPreservacaoAmostrasDualList() {
		try {

			tipoPreservacaoAmostraSourceList = tipoPreservacaoAmostraBO.findAll(TipoPreservacaoAmostra.class, "nome");

			tipoPreservacaoAmostraSourceList.removeAll(tipoPreservacaoAmostraTargetList);

			tipoPreservacaoAmostrasDualList.setSource(tipoPreservacaoAmostraSourceList);

		} catch (SGIException e) {
			facesUtil.addMessage(e);
		}

		return tipoPreservacaoAmostrasDualList;
	}

	/**
	 * @param tipoPreservacaoAmostrasDualList the tipoPreservacaoAmostras to set
	 */
	public void setTipoPreservacaoAmostrasDualList(DualListModel<TipoPreservacaoAmostra> tipoPreservacaoAmostrasDualList) {
		this.tipoPreservacaoAmostrasDualList = tipoPreservacaoAmostrasDualList;
	}

	public void onTransferTipoPreservacaoAmostra(TransferEvent event) {
		for(Object item : event.getItems()) {
			if (!tipoPreservacaoAmostraTargetList.contains(item)) {
				tipoPreservacaoAmostraTargetList.add((TipoPreservacaoAmostra) item);
			} else {
				tipoPreservacaoAmostraTargetList.remove((TipoPreservacaoAmostra) item);
			}
        }

		tipoPreservacaoAmostrasDualList.setTarget(tipoPreservacaoAmostraTargetList);
    }

	private void populateTipoPreservacaoAmostrasDualList() {
		try {

			tipoPreservacaoAmostraSourceList = tipoPreservacaoAmostraBO.findAll(TipoPreservacaoAmostra.class, "nome");

			List<ParametroMonitoramentoTipoPreservacao> listaTipoPreservacaos = parametroMonitoramentoBO.getParametroMonitoramentoTipoPreservacoes(this.getModel());
			for (ParametroMonitoramentoTipoPreservacao pmtp : listaTipoPreservacaos) {
				tipoPreservacaoAmostraTargetList.add(pmtp.getTipoPreservacaoAmostra());
			}

			tipoPreservacaoAmostraSourceList.removeAll(tipoPreservacaoAmostraTargetList);
			tipoPreservacaoAmostrasDualList = new DualListModel<TipoPreservacaoAmostra>(tipoPreservacaoAmostraSourceList, tipoPreservacaoAmostraTargetList);

		} catch (SGIException e) {
			facesUtil.addMessage(e);
		}
	}

	public void addVariavelAnalise() {
		validacaoUtil.assertRequired(getVariavelAnalise().getNomeFormatado(), "Nome da Variável - Preenchimento obrigatório");
		getVariavelAnalise();
		
		if (!validacaoUtil.isValid()) {
			return;
		}
			
		try {
			// set valor default ordem
			variavelAnalise.setOrdem(0);
			parametroMonitoramentoBO.validateAddVariavelAnaliseParametroMonitoramentos(getVariavelAnalise(), variaveisAnalise);
			variaveisAnalise.add(getVariavelAnalise());
			variavelAnalise = new VariavelAnaliseParametroMonitoramento();
			
		} catch (SGIException e) {
			facesUtil.addMessage(e);
		}
	}
	
	public void removeVariavel(VariavelAnaliseParametroMonitoramento variavel){
		variaveisAnalise.remove(variavel);
	}
	
	public void limparVariavelDeAnalise(){
		variaveisAnalise.clear();
	}

	public void addValorReferencia() {
		validacaoUtil.assertRequired(getValorReferencia().getPadraoQualidade(), "Padrão de Qualidade - Preenchimento obrigatório");
		validacaoUtil.assertRequired(getValorReferencia().getOperador(), "Operador - Preenchimento obrigatório");
		if(getValorReferencia().getOperador() != null){
			if(getValorReferencia().getOperador().equals(Operador.ENTRE)){
				validacaoUtil.assertRequired(getValorReferencia().getValorReferenciaMinimo(), "Valor de Referência Mínimo - Preenchimento obrigatório");
				validacaoUtil.assertRequired(getValorReferencia().getValorReferenciaMaximo(), "Valor de Referência Máximo - Preenchimento obrigatório");
			}else{
				validacaoUtil.assertRequired(getValorReferencia().getValorReferencia(), "Valor de Referência - Preenchimento obrigatório");
			}
		}

		if (!validacaoUtil.isValid()) return;

		try {
			parametroMonitoramentoBO.validateAddValorReferenciaParametroMonitoramentos(getValorReferencia(), valoresReferencia);
			valoresReferencia.add(getValorReferencia());
			valorReferencia = new ValorReferenciaParametroMonitoramento();
		} catch (SGIException e) {
			facesUtil.addMessage(e);
		}
	}

	public void removeValorReferencia(ValorReferenciaParametroMonitoramento valorReferenciaAnaliseRemover){
		valoresReferencia.remove(valorReferenciaAnaliseRemover);
	}

	/**
	 * @return the variavelAnalise
	 */
	public VariavelAnaliseParametroMonitoramento getVariavelAnalise() {
		return variavelAnalise;
	}

	/**
	 * @param variavelAnalise the variavelAnalise to set
	 */
	public void setVariavelAnalise(VariavelAnaliseParametroMonitoramento variavelAnalise) {
		this.variavelAnalise = variavelAnalise;
	}

	/**
	 * @return the valorReferencia
	 */
	public ValorReferenciaParametroMonitoramento getValorReferencia() {
		return valorReferencia;
	}

	/**
	 * @param valorReferencia the valorReferencia to set
	 */
	public void setValorReferencia(ValorReferenciaParametroMonitoramento valorReferencia) {
		this.valorReferencia = valorReferencia;
	}

	/**
	 * @return the valoresReferencia
	 */
	public List<ValorReferenciaParametroMonitoramento> getValoresReferencia() {
		return valoresReferencia;
	}

	/**
	 * @param valoresReferencia the valoresReferencia to set
	 */
	public void setValoresReferencia(
			List<ValorReferenciaParametroMonitoramento> valoresReferencia) {
		this.valoresReferencia = valoresReferencia;
	}

	/**
	 * @return the variaveisAnalise
	 */
	public List<VariavelAnaliseParametroMonitoramento> getVariaveisAnalise() {
		return variaveisAnalise;
	}

	/**
	 * @param variaveisAnalise the variaveisAnalise to set
	 */
	public void setVariaveisAnalise(List<VariavelAnaliseParametroMonitoramento> variaveisAnalise) {
		this.variaveisAnalise = variaveisAnalise;
	}

	/**
	 * @return the disabledDeterminacao
	 */
	public Boolean getDisabledDeterminacao() {
		return disabledDeterminacao;
	}

	/**
	 * @param disabledDeterminacao the disabledDeterminacao to set
	 */
	public void setDisabledDeterminacao(Boolean disabledDeterminacao) {
		this.disabledDeterminacao = disabledDeterminacao;
	}
	
	/**
	 * Método para inicialização das variáveis, carregando seus valores a partir do model.
	 */
	private void setupModel(){
		try {
			variaveisAnalise = parametroMonitoramentoBO.getVariavelAnaliseParametroMonitoramentosOrderByOrdem(model);
			valoresReferencia = parametroMonitoramentoBO.getValorReferenciaParametroMonitoramentos(model);
		} catch (SGIException e) {
			e.printStackTrace();
		}
	}
	
	public List<ParametroMonitoramento> autoCompleteByNome(String nome) {
		try {
			if (nome.length() > 2) {
				List<ParametroMonitoramento> listParametros = parametroMonitoramentoBO.autoCompleteByNome(nome);

				if (listParametros != null && listParametros.size() > 0) {
					return listParametros;
				} else {
					this.facesUtil.addWarningMessage(null, "Parâmetro de Monitoramento não encontrado.");
					return null;
				}
			} else {
				return null;
			}
		} catch (Exception e) {
			this.facesUtil.addErrorMessage(null, "Erro ao consultar parâmetro de monitoramento técnico.");
			return null;
		}
	}
	
	public void loadListaVariaveisAnalise() {
		if (variaveisAnalise != null && !variaveisAnalise.isEmpty()) {
			listaString = new ArrayList<String>();
			for (VariavelAnaliseParametroMonitoramento variavel : variaveisAnalise) {
				listaString.add(variavel.getNome());
			}
		}
	}
	
	/**
	 * Método utilizado para efetuar o set do atributo ordem. Utilizando o tipo de Ordenação Descendente
	 * Ao final do método é utilizado Collections.sort com reverseOrder (ordenação Descendente)
	 */
	public void orderVariavelAnalise() {
		Integer ordem = variaveisAnalise.size();
		for (String itemString : listaString) {
			for (VariavelAnaliseParametroMonitoramento variavel : variaveisAnalise) {
				if (variavel.getNome().equals(itemString)) {
					variavel.setOrdem(ordem--);
				}
			}
		}
		Collections.sort(variaveisAnalise, Collections.reverseOrder());
	}
	
}