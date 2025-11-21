package br.gov.ms.imasul.siriema.mb;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import javax.ejb.EJB;
import javax.enterprise.context.ConversationScoped;
import javax.inject.Named;

import org.primefaces.event.SelectEvent;

import br.gov.ms.imasul.siriema.bo.IPessoaBO;
import br.gov.ms.imasul.siriema.domain.TipoIdentificacaoPessoa;
import br.gov.ms.imasul.siriema.entity.Pessoa;
import br.gov.ms.imasul.siriema.entity.PessoaFisica;
import br.gov.ms.imasul.siriema.entity.PessoaJuridica;

@Named("searchPessoaMB")
@ConversationScoped
public class SearchPessoaMB extends SGIComponent {

	/**
	 *
	 */
	private static final long serialVersionUID = 1L;


	@EJB
	private IPessoaBO pessoaBO;

	private Pessoa autoCompleteSelected;

	private PessoaFisica pessoaFisica;

	private PessoaJuridica pessoaJuridica;

	private TipoIdentificacaoPessoa tipoIdentificacaoPessoa;


	/**
	 * Método para recuperar o responsável tecnico pela declaração
	 * @param numeroIdentificacao
	 * @return List<Pessoa>
	 */
	public List<PessoaFisica> autoComplete(String numeroIdentificacao) {
		try {
			if (numeroIdentificacao.trim().length() > 0) {
				List<Pessoa> listPessoa = pessoaBO.autoComplete(numeroIdentificacao);
				List<PessoaFisica> listPessoaFisica = new ArrayList<PessoaFisica>();
				for (Iterator<Pessoa> iterator = listPessoa.iterator(); iterator.hasNext();) {
					PessoaFisica pessoaFisica = (PessoaFisica) iterator.next();
					listPessoaFisica.add(pessoaFisica);
				}

				if (listPessoaFisica != null && listPessoaFisica.size() > 0) {
					return listPessoaFisica;
				} else {
					facesUtil.addWarningMessage("messagePessoaDialog", "Pessoa não cadastrada no sistema. Realize o cadastro antes de continuar.");
					return null;
				}
			} else {
				return null;
			}
		} catch (Exception e) {
			facesUtil.addErrorMessage("messagePessoaDialog", "Erro ao consultar pessoa.");
			return null;
		}
	}

	/**
	 * Método para setar o objeto pessoa na seleção do componente
	 * @param event
	 */
	public void handleSelectPessoaFisica(SelectEvent event) {
		if (event.getObject() != null && event.getObject() instanceof Pessoa) {
			autoCompleteSelected = (PessoaFisica) event.getObject();
		} else {
			facesUtil.addWarningMessage("messagePessoaDialog", "Não foi possivel associar a pessoa.");
		}
	}

	public void handleSelectPessoaJuridica(SelectEvent event) {
		if (event.getObject() != null && event.getObject() instanceof Pessoa) {
			autoCompleteSelected = (PessoaJuridica) event.getObject();
		} else {
			facesUtil.addWarningMessage("messagePessoaDialog", "Não foi possivel associar a pessoa.");
		}
	}



	public Pessoa getAutoCompleteSelected() {
		return autoCompleteSelected;
	}

	public void setAutoCompleteSelected(Pessoa autoCompleteSelected) {
		this.autoCompleteSelected = autoCompleteSelected;
	}

	public PessoaFisica getPessoaFisica() {
		return pessoaFisica;
	}

	public void setPessoaFisica(PessoaFisica pessoaFisica) {
		this.pessoaFisica = pessoaFisica;
	}

	public PessoaJuridica getPessoaJuridica() {
		return pessoaJuridica;
	}

	public void setPessoaJuridica(PessoaJuridica pessoaJuridica) {
		this.pessoaJuridica = pessoaJuridica;
	}

	public TipoIdentificacaoPessoa getTipoIdentificacaoPessoa() {
		return tipoIdentificacaoPessoa;
	}

	public void setTipoIdentificacaoPessoa(TipoIdentificacaoPessoa tipoIdentificacaoPessoa) {
		this.tipoIdentificacaoPessoa = tipoIdentificacaoPessoa;
	}

	public List<TipoIdentificacaoPessoa> getIdentificacaoPessoaFromString(String list) {
		String[] lista = list.split(",");

		List<TipoIdentificacaoPessoa> identificacoes = new ArrayList<TipoIdentificacaoPessoa>();

		for(int i = 0; i < lista.length; i++) {
			String nomeTipo = lista[i].trim();
			TipoIdentificacaoPessoa tipoIdentificacao = TipoIdentificacaoPessoa.valueOf(nomeTipo); 
			identificacoes.add(tipoIdentificacao);
			
			// Define o primeiro item da lista como propriedade do MB caso não tenha sido escolhido
			if (i == 0 && tipoIdentificacaoPessoa == null) {
				tipoIdentificacaoPessoa = tipoIdentificacao;
			}
		}

		return identificacoes;

	}

}
