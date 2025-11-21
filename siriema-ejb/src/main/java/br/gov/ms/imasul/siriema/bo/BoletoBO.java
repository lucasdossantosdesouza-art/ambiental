/**
 *
 */
package br.gov.ms.imasul.siriema.bo;

import java.text.NumberFormat;
import java.text.ParseException;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;

import javax.persistence.Persistence;

import br.com.nexen.xfweb.util.QueryUtil;
import br.com.nexen.xfweb.util.XContext;
import br.gov.ms.imasul.siriema.entity.Boleto;
import br.gov.ms.imasul.siriema.entity.MovimentoBoleto;
import br.gov.ms.sgi.crud.bo.BaseNonEjbBO;
import br.gov.ms.sgi.crud.exception.SGIException;
import br.gov.ms.sgi.crud.exception.SGIException.Level;

/**
 * @author helton
 *
 */
public class BoletoBO extends BaseNonEjbBO<Boleto>{
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public BoletoBO() {
	
	}
	
	private static NumberFormat nf = NumberFormat.getNumberInstance(new Locale(
			"pt", "BR"));

	public Double getValorUfermsAtual() throws SGIException, ParseException {
		nf.setMinimumFractionDigits(2);
		nf.setMaximumFractionDigits(2);

		String stringVariavelValorUferms = XContext.VariableModule
				.getVariableByName("VALOR.UFERMS");

		if (stringVariavelValorUferms != null && !stringVariavelValorUferms.equals("")) {

			try {
				return nf.parse(stringVariavelValorUferms).doubleValue();
			} catch (ParseException ex) {
				throw new SGIException("O valor "+stringVariavelValorUferms+" não pode ser recuperado", Level.ERROR);
			}
		}

		return null;
	}
	
	public void evictPersistenceCache(Boleto model) {
		Object primaryKey = model.getId();
		dao.getEntityManager().getEntityManagerFactory().getCache().evict(Boleto.class, primaryKey);
		Persistence.createEntityManagerFactory("xfweb").getCache().evict(br.com.nexen.florestal.model.Boleto.class);
	}

	@SuppressWarnings("unchecked")
	public List<MovimentoBoleto> getMovimentoBoletos(Boleto model) throws SGIException {
		try {
			return (List<MovimentoBoleto>) dao.createNamedQuery("MovimentoBoleto.findByBoleto")
						.setParameter("boleto", model).getResultList();
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}
	
	
	@SuppressWarnings("unchecked")
	public List<Boleto> findBoletosBySPI(String spi) throws SGIException {
		try {
			return (List<Boleto>) dao.createNamedQuery("Boleto.findBoletosBySPI")
						.setParameter("spi", spi).getResultList();
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}

	public List<Boleto> findBoletoByNumeroProcesso(String numeroProcesso) {
        return dao.<Boleto>runNamedQuery("Boleto.findBoletoByNumeroProcesso")
                .setParam("numeroProcesso", numeroProcesso)
                .getResultList();
	}

}
