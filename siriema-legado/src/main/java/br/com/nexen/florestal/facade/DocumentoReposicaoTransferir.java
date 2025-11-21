package br.com.nexen.florestal.facade;

import java.util.Calendar;
import java.util.Date;

import javax.persistence.Query;

import br.com.nexen.florestal.model.DocumentoReposicao;
import br.com.nexen.florestal.model.Pessoa;
import br.com.nexen.florestal.util.DataUtil;
import br.com.nexen.xfweb.exception.FacadeException;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.exception.FacadeWarnException;
import br.com.nexen.xfweb.facade.EmptyFacade;
import br.com.nexen.xfweb.facade.XFacadeContext;
import br.com.nexen.xfweb.util.NumberUtil;
import br.com.nexen.xfweb.util.Validator;

public class DocumentoReposicaoTransferir extends EmptyFacade {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public void execute(XFacadeContext facadeContext)
			throws FacadeInfoException, FacadeException, FacadeWarnException {

		DocumentoReposicao documento = DocumentoReposicao
				.findByPrimaryKey(facadeContext.getRequest().getXOId());

		DocumentoReposicao transferencia = new DocumentoReposicao();
		transferencia.setAutor(facadeContext.getRequest().getLoginUser());
		transferencia.setEssencia(documento.getEssencia());
		transferencia.setImovel(documento.getImovel());
		transferencia.setOrgao(documento.getOrgao());
		transferencia.setDocumentoReposicao(documento);
		transferencia.setStatus(DocumentoReposicao.Status.Aprovado);

		/**
		 * Valida a existência da pessoa
		 */
		Validator.assertRequired(
				facadeContext.getRequest().getParameter("tipoIdentificacao"),
				"Favor informar o campo [Tipo de Identificação].");
		Integer tipoIdentificacao = new Integer(facadeContext.getRequest().getParameter("tipoIdentificacao"));

		Validator.assertRequired(
				facadeContext.getRequest().getParameter("numeroIdentificacao"),
				"Favor informar o campo [Número de Identificação].");
		String numeroIdentificacao = facadeContext.getRequest().getParameter("numeroIdentificacao");

		Pessoa pessoa = Pessoa.findByIdentificacao(numeroIdentificacao,tipoIdentificacao.intValue());

		if (pessoa != null) {
			transferencia.setPessoa(pessoa);
		} else {
			throw new FacadeWarnException("O número de identificação  ["
					+ numeroIdentificacao + "] não está cadastrado.");
		}

		/**
		 * Valida a data da emissão 
		 */
		Validator.assertRequired(
				facadeContext.getFields().get("dataEmissao"),
				"Favor informar o campo [Data Emissão].");
		Date data = DataUtil.getData(
				facadeContext.getFields().get("dataEmissao").toString());
		
		Calendar cal1 = Calendar.getInstance(); // Data Emissao
		cal1.setTime(data);
		
		Calendar cal2 = Calendar.getInstance(); // Data Atual
		cal2.set(cal2.get(Calendar.YEAR),
				 cal2.get(Calendar.MONTH),
				 cal2.get(Calendar.DAY_OF_MONTH),
				  0,   // Hora
				  0,   // Minuto
				  0);  // Segundo

		if (cal1.compareTo(cal2) <= 0) {
			transferencia.setDataEmissao(data);
		} else {
			throw new FacadeWarnException(
					"A data para emissão deve ser superior à data atual volume especificado.");
		}
		
		/**
		 * Valida o volume da transferência
		 */
		Validator.assertRequired(
				facadeContext.getFields().get("volume"),
				"Favor informar o campo [Volume].");
		Double volume = NumberUtil.convertToDouble(
				facadeContext.getFields().get("volume").toString());

		if (volume <= documento.getVolumeDisponivel()) {
			transferencia.setVolume(volume);
		} else {
			throw new FacadeWarnException("O volume especificado  [" + volume
					+ "] é superior ao volume disponível para transferência ["
					+ documento.getVolumeDisponivel() + "].");
		}

		/**
		 * Define o número da transferência
		 */
		String sql = "Select count(d) From DocumentoReposicao d Where documentoReposicao.pkDocumentoReposicao = :pkDocumentoReposicao";
		Query qry = facadeContext.getEntityManager().createQuery(sql);
		qry.setParameter("pkDocumentoReposicao", 
				documento.getPkDocumentoReposicao());
		
		Integer indice = new Integer(qry.getSingleResult().toString());
		String numero = documento.getNumero() + "/" + (indice.intValue()+1);
		transferencia.setNumero(numero);

		facadeContext.getEntityManager().persist(transferencia);
		facadeContext.getEntityManager().flush();

	}
}