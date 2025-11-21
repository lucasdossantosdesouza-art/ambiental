/**
 * 
 */
package br.gov.ms.imasul.siriema.mb;

import java.util.List;

import javax.enterprise.context.ConversationScoped;
import javax.inject.Inject;
import javax.inject.Named;

import br.gov.ms.imasul.siriema.bo.PessoaEmpreendimentoBO;
import br.gov.ms.imasul.siriema.entity.Empreendimento;
import br.gov.ms.imasul.siriema.entity.Papel;
import br.gov.ms.imasul.siriema.entity.Pessoa;
import br.gov.ms.imasul.siriema.entity.PessoaEmpreendimento;
import br.gov.ms.sgi.crud.exception.SGIException;
import br.gov.ms.sgi.crud.view.mb.BaseMB;

/**
 * @author Helton M. Leite
 *
 */
@Named
@ConversationScoped
public class PessoaEmpreendimentoMB extends BaseMB<PessoaEmpreendimento> {

	private static final long serialVersionUID = 1L;

	@Inject PessoaEmpreendimentoBO pessoaEmpreendimentoBO;
	
	private Integer codigoEmpreendimento;
	
	private PessoaEmpreendimento pessoaEmpreendimento;
	
	private List<PessoaEmpreendimento> listPessoaEmpreendimento;
	
	/**
	 * @return the codigoEmpreendimento
	 */
	public Integer getCodigoEmpreendimento() {
		return codigoEmpreendimento;
	}

	/**
	 * @param codigoEmpreendimento the codigoEmpreendimento to set
	 */
	public void setCodigoEmpreendimento(Integer codigoEmpreendimento) {
		this.codigoEmpreendimento = codigoEmpreendimento;
	}
	
	/**
	 * @return the listPessoaEmpreendimento
	 */
	public List<PessoaEmpreendimento> getListPessoaEmpreendimento() {
		return listPessoaEmpreendimento;
	}

	/**
	 * @param listPessoaEmpreendimento the listPessoaEmpreendimento to set
	 */
	public void setListPessoaEmpreendimento(
			List<PessoaEmpreendimento> listPessoaEmpreendimento) {
		this.listPessoaEmpreendimento = listPessoaEmpreendimento;
	}
	
	/**
	 * @return the pessoaEmpreendimento
	 */
	public PessoaEmpreendimento getPessoaEmpreendimento() {
		return pessoaEmpreendimento;
	}

	/**
	 * @param pessoaEmpreendimento the pessoaEmpreendimento to set
	 */
	public void setPessoaEmpreendimento(PessoaEmpreendimento pessoaEmpreendimento) {
		this.pessoaEmpreendimento = pessoaEmpreendimento;
	}

	/**
	 * 
	 */
	public void findAllByPapelPessoaEmpreendimento(Pessoa pessoa) {
		try {
			if (pessoa != null) {
								
				String papelPessoa = Papel.REQUERENTE.toString();
				this.listPessoaEmpreendimento = pessoaEmpreendimentoBO.findAllByPapelPessoaEmpreendimento(papelPessoa, pessoa);
			}
		} catch (SGIException e) {
			this.facesUtil.addMessage(e);
		}
	}
	
	public void findAllByRequerente(Pessoa pessoa) {
		try {
			if (pessoa != null) {
				this.listPessoaEmpreendimento = pessoaEmpreendimentoBO.findAllByRequerente(pessoa);
			}
		} catch (SGIException e) {
			this.facesUtil.addMessage(e);
		}
	}

	
	/**
	 * Método para recuperar a entity PessoaEmpreendimento por um Empreendimento
	 * @param empreendimento
	 * @return PessoaEmpreendimento
	 * @throws SGIException
	 */
	public PessoaEmpreendimento findByEmpreendimento(Empreendimento empreendimento) throws SGIException {
		return pessoaEmpreendimentoBO.findByEmpreendimento(empreendimento);
	}
	
	/**
	 * Método para carregar o model do MB de pessoa empreendimento por pessoa e empreendimento 
	 * @param pessoaEmpreendimento
	 */
	public void setPessoaEmpreendimentoMB(PessoaEmpreendimento pessoaEmpreendimento) {
		try {
			this.setPessoaEmpreendimento(pessoaEmpreendimentoBO.findByPessoaAndEmpreendimento(pessoaEmpreendimento));
		} catch (SGIException e) {			
			this.facesUtil.addMessage(e);
		}
	}
	
	public void changeSelectEmpreendimento() {
//		if (pessoaEmpreendimento != null && pessoaEmpreendimento.getEmpreendimento() != null) {
//		} else {
//			log.info("null listPessoaEmpreendimento!");
//		}
	}
}
