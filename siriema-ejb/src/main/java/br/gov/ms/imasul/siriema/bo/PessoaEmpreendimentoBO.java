/**
 *
 */
package br.gov.ms.imasul.siriema.bo;

import java.util.List;

import org.apache.log4j.Logger;

import br.gov.ms.imasul.siriema.entity.Empreendimento;
import br.gov.ms.imasul.siriema.entity.Pessoa;
import br.gov.ms.imasul.siriema.entity.PessoaEmpreendimento;
import br.gov.ms.sgi.crud.bo.BaseNonEjbBO;
import br.gov.ms.sgi.crud.exception.SGIException;
import br.gov.ms.sgi.crud.exception.SGIException.Level;

/**
 * @author Helton M. Leite
 * @since 03/05/2012
 * @version 1.0
*/

public class PessoaEmpreendimentoBO extends BaseNonEjbBO<PessoaEmpreendimento>{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	public PessoaEmpreendimentoBO() {
	}
	
	protected static final Logger log = Logger.getLogger(PessoaEmpreendimentoBO.class);

	public List<PessoaEmpreendimento> findAllByPapelPessoaEmpreendimento(
			String papelPessoa, Pessoa pessoa) throws SGIException {

		if (papelPessoa == null || papelPessoa.equals("")) {
			throw new SGIException("Papel pessoa requerido", Level.WARNING);
		}

		if  (pessoa == null || pessoa.getPkPessoa() == null || pessoa.getPkPessoa() <= 0 ) {
			throw new SGIException("Pessoa requerido", Level.WARNING);
		}

		List<PessoaEmpreendimento> listPessoaEmpreendimento = 
				dao.<PessoaEmpreendimento> runNamedQuery("PessoaEmpreendimento.findByRequerenteEmpreendimento")
												.setParam("papelPessoa", papelPessoa)
												.setParam("pkPessoa", pessoa.getPkPessoa())
													.getResultList();
		
		if (listPessoaEmpreendimento != null && listPessoaEmpreendimento.size() > 0) {
			return listPessoaEmpreendimento;
		} else {
			return null;
		}
	}

	public List<PessoaEmpreendimento> findAllByRequerente(Pessoa pessoa) throws SGIException {

		if  (pessoa == null || pessoa.getPkPessoa() == null || pessoa.getPkPessoa() <= 0 ) {
			log.debug("Pessoa requerido");
			throw new SGIException("Pessoa requerido", Level.WARNING);
		}

		List<PessoaEmpreendimento> listPessoaEmpreendimento = 
				dao.<PessoaEmpreendimento> runNamedQuery("PessoaEmpreendimento.findByRequerente")
												.setParam("pkPessoa", pessoa.getPkPessoa())
													.getResultList();
		
		if (listPessoaEmpreendimento != null && listPessoaEmpreendimento.size() > 0) {
			log.debug("envio do objeto carregado!");
			return listPessoaEmpreendimento;
		} else {
			log.debug("LIST pessoa empreendimento null!");
			return null;
		}
	}

	public PessoaEmpreendimento findByEmpreendimento(Empreendimento empreendimento) throws SGIException {
		if (empreendimento != null) {
			PessoaEmpreendimento pessoaEmpreendimento = this.dao.<PessoaEmpreendimento>runNamedQuery("PessoaEmpreendimento.findByEmpreendimento").setParam("pkEmpreendimento", empreendimento.getPkEmpreendimento()).getSingleResult();
			return pessoaEmpreendimento;
		} else {
			throw new SGIException("Empreendimento obrigatório!", Level.WARNING);
		}

	}

	/* (non-Javadoc)
	 * @see br.gov.ms.imasul.siriema.bo.IPessoaEmpreendimentoBO#findByPessoaAndEmpreendimento(br.gov.ms.imasul.siriema.entity.PessoaEmpreendimento)
	 */
	public PessoaEmpreendimento findByPessoaAndEmpreendimento(PessoaEmpreendimento pessoaEmpreendimento) throws SGIException {
		if  (pessoaEmpreendimento != null) {
			try {
				PessoaEmpreendimento pessoaEmpreendimentoReturn = this.dao.<PessoaEmpreendimento>runNamedQuery("PessoaEmpreendimento.findByPessoaAndEmpreendimento").setParam("pkPessoa", pessoaEmpreendimento.getPessoa().getId()).setParam("pkEmpreendimento", pessoaEmpreendimento.getEmpreendimento().getId()).getSingleResult();
				return pessoaEmpreendimentoReturn;
			} catch (Exception e) {
				e.printStackTrace();
			}
		} else {
			throw new SGIException("Objeto pessoa empreendimento requerido!", Level.WARNING);
		}
		return null;
	}

	public List<Pessoa> findPrimeiroRequerenteByEmpreendimentoId(Integer empreendimentoId) throws SGIException{
		if (empreendimentoId != null) {
			return dao.<Pessoa> runNamedQuery("PessoaEmpreendimento.findPessoaByEmpreendimentoIdAndPapel")
									.setParam("e_id", empreendimentoId)
									.setParam("pa_codigo", "requerente")
										.getResultList();
		} else {
			throw new SGIException("Empreendimento obrigatório!", Level.WARNING);
		}
	}
	
}
