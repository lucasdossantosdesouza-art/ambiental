package br.com.nexen.florestal.facade;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.ListIterator;

import br.com.nexen.florestal.model.Documento;
import br.com.nexen.florestal.model.Pessoa;
import br.com.nexen.florestal.model.PessoaFisica;
import br.com.nexen.florestal.model.Processo;
import br.com.nexen.florestal.model.ProcessoDocumento;
import br.com.nexen.xfweb.exception.FacadeErrorException;
import br.com.nexen.xfweb.exception.FacadeException;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.exception.FacadeWarnException;
import br.com.nexen.xfweb.facade.FacadeUpdate;
import br.com.nexen.xfweb.facade.XFacadeContext;

public class FacadeReceberProcessoDocumentoTodos extends FacadeUpdate {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public void beforeExecute(XFacadeContext facadeContext)
			throws FacadeInfoException, FacadeErrorException, FacadeException,
			FacadeWarnException {

		try {
			SimpleDateFormat toDate = new SimpleDateFormat("dd/MM/yyyy");
			Date dataRecebimento = toDate.parse(facadeContext.getFields()
					.get("dataRecebimento").toString());
			Date dataAtual = new Date();
			if (dataRecebimento.after(dataAtual)) {
				throw new FacadeInfoException(
						"Escolha uma data anterior ou igual a data atual.");
			}
		} catch (ParseException e) {
			throw new FacadeInfoException(
					"Ocorreu um erro no cálculo da data. "
							+ "Favor contactar o administrador do sistema.");
		}
	}

	public void afterExecute(XFacadeContext facadeContext)
			throws FacadeInfoException, FacadeErrorException, FacadeException,FacadeWarnException {
//		ProcessoDocumento processoDocumento = (ProcessoDocumento) facadeContext.getAttribute(FacadeUpdate.PERSISTED_MODEL);
//		Integer pkProcesso = processoDocumento.getProcesso().getPkProcesso();
//		List<ProcessoDocumento> processoDocumentos = processoDocumento.findAllByProcesso(Processo.findByPrimaryKey(pkProcesso));
		Date dataRecebimento;
		try {
			SimpleDateFormat toDate = new SimpleDateFormat("dd/MM/yyyy");
		    dataRecebimento = toDate.parse(facadeContext.getFields().get("dataRecebimento").toString());
		} catch (ParseException e) {
			throw new FacadeInfoException(
					"Ocorreu um erro no cálculo da data. "
							+ "Favor contactar o administrador do sistema.");
		}
		
		Integer pkProcesso = facadeContext.getRequest().getXOId();
		Processo processo = Processo.findByPrimaryKey(pkProcesso);
		List<ProcessoDocumento> processoDocumentos = ProcessoDocumento.findAllByProcesso(processo);
		Pessoa pessoa = (Pessoa) facadeContext.getRequest().getSession().getAttribute("FLORESTAL.PESSOA");
		for (ListIterator<ProcessoDocumento> iter = processoDocumentos.listIterator(); iter.hasNext();) {
			ProcessoDocumento processoDocumento = (ProcessoDocumento) iter.next();
			if (processoDocumento.getStatus().equals(0)) {
				processoDocumento.setStatus(Documento.SIM);
				processoDocumento.setDataRecebimento(dataRecebimento);
				if (pessoa.isTecnico()) {
					PessoaFisica tecnico = (PessoaFisica) pessoa;
					processoDocumento.setTecnico(tecnico);
				}
				processoDocumento = facadeContext.getEntityManager().merge(processoDocumento);
				facadeContext.getEntityManager().persist(processoDocumento);
			} 
		}
	}
}
