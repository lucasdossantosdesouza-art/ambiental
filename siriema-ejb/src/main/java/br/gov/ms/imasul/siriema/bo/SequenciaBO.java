package br.gov.ms.imasul.siriema.bo;

import br.gov.ms.imasul.siriema.entity.Sequencia;
import br.gov.ms.imasul.siriema.util.DateUtil;
import br.gov.ms.sgi.crud.dao.IBaseDAO;
import br.gov.ms.sgi.crud.exception.SGIErrorException;
import br.gov.ms.sgi.crud.exception.SGIException;

import javax.ejb.EJB;
import javax.ejb.Local;
import javax.ejb.Singleton;
import javax.validation.ConstraintViolationException;
import java.util.Date;

@Singleton(name = "SequenciaBO")
@Local(ISequenciaBO.class)
public class SequenciaBO  implements ISequenciaBO {
	
	@EJB protected IBaseDAO dao; 

	@Override
	public Sequencia findByName(String name) throws SGIException {
		try {
			return dao.<Sequencia> runNamedQuery("Sequencia.findByName")
										.setParam("name", name)
											.getSingleResult();
		} catch (Exception e) {
			throw new SGIErrorException("Não foi possível recuperar objeto para geração da sequência.");
		}
	}

	@Override
	public Sequencia findByNameAndYear(String name, String year) throws SGIException {
		try {
			return dao.<Sequencia> runNamedQuery("Sequencia.findByNameAndYear")
										.setParam("name", name)
										.setParam("year", year)
											.getSingleResult();
		} catch (Exception e) {
			throw new SGIErrorException("Não foi possível recuperar objeto para geração da sequência.");
		}
	}
	
	private String formatSequenceValue(Sequencia sequencia) {
		Integer nextValue = 1;
		if (sequencia != null && sequencia.getValue() != null) {
			nextValue = Integer.parseInt(sequencia.getValue()) + 1;
		}
		String nextFormattedValue = String.format("%" + sequencia.getMaxChar() + "s", nextValue).replace(' ', sequencia.getPadChar());
		return nextFormattedValue;
	}

	@Override
	public String getNextValue(String sequenceName, char padChar, int maxChar) throws SGIException {
		Sequencia sequencia = getInstance(sequenceName, padChar, maxChar);
		return getNext(sequencia);
	}
	
	@Override
	public String getNextValueWithYear(String sequenceName, String sequenceYear, char padChar, int maxChar) throws SGIException {
		Sequencia sequencia = getInstance(sequenceName, sequenceYear, padChar, maxChar);
		return getNext(sequencia);
	}

	@Override
	public Sequencia getInstance(String sequenceName, char padChar, int maxChar) throws SGIException {
		Sequencia sequencia = findByName(sequenceName);
		if (sequencia == null) {
			sequencia = new Sequencia(sequenceName);
		} else {
			dao.refresh(sequencia);
		}
		sequencia.setPadChar(padChar);
		sequencia.setMaxChar(maxChar);
		return sequencia;
	}
	
	@Override
	public Sequencia getInstance(String sequenceName, String sequenceYear, char padChar, int maxChar) throws SGIException {
		Sequencia sequencia = findByNameAndYear(sequenceName, sequenceYear);
		if (sequencia == null) {
			sequencia = new Sequencia(sequenceName, sequenceYear);
		} else {
			dao.refresh(sequencia);
		}
		sequencia.setPadChar(padChar);
		sequencia.setMaxChar(maxChar);
		return sequencia;
	}

	@Override
	public Sequencia updateSequenciaProcessoOutorga(Sequencia sequenciaAtual) throws SGIException {
		if (sequenciaAtual != null){
			sequenciaAtual.setValue(null);
			sequenciaAtual.setPadChar('0');
			sequenciaAtual.setMaxChar(7);
			sequenciaAtual.setValue(String.format("%" + sequenciaAtual.getMaxChar() + "s", 0).replace(' ', sequenciaAtual.getPadChar()));
			sequenciaAtual.setYear(""+ DateUtil.getYear(new Date()));
			save(sequenciaAtual);
		}
		return sequenciaAtual;
	}

	@Override
	public String getNext(Sequencia sequencia) throws SGIException {
		if (sequencia != null) {
			sequencia.setValue(formatSequenceValue(sequencia));
			sequencia = save(sequencia);
			return sequencia.getValue();
		}
		return null;
	}
	
	private Sequencia save(Sequencia model) throws SGIException, ConstraintViolationException {
		Sequencia newModel = null;
		
		if (!model.isPersistent()) {
			newModel = dao.insert(model);
		} else {
			newModel = dao.update(model);
		}

		return newModel;
	}
	
    @Override
    public Integer sequenciaNotificacaoFiscal(){
        Long numeroSequencia = (Long) dao.getEntityManager().createNamedQuery("Sequencia.sequenciaNotificacaoFiscal").getSingleResult();
        return numeroSequencia.intValue();
    }
    
    @Override
    public Integer sequenciaTituloDeCotas(){
    	Long numeroSequencia = (Long) dao.getEntityManager().createNamedQuery("Sequencia.sequenciaTituloDeCotas").getSingleResult();
    	return numeroSequencia.intValue();
    }

	public Integer sequenciaTermoFiscalizacao(){
		Long numeroSequencia = (Long) dao.getEntityManager().createNamedQuery("Sequencia.sequenciaTermoFiscalizacao").getSingleResult();
		return numeroSequencia.intValue();
	}
}
