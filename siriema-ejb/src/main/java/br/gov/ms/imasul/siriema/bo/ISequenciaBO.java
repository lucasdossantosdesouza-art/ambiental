package br.gov.ms.imasul.siriema.bo;

import br.gov.ms.imasul.siriema.entity.Sequencia;
import br.gov.ms.sgi.crud.exception.SGIException;

public interface ISequenciaBO {

	Sequencia findByName(String name)
			throws SGIException;

	String getNextValue(String sequenceName, char padChar, int maxChar)
			throws SGIException;

	Sequencia findByNameAndYear(String name, String year)
			throws SGIException;

	String getNextValueWithYear(String sequenceName, String sequenceYear, char padChar, int maxChar)
			throws SGIException;

	Sequencia getInstance(String sequenceName, char padChar, int maxChar)
			throws SGIException;

	Sequencia getInstance(String sequenceName, String sequenceYear,	char padChar, int maxChar)
			throws SGIException;

	Sequencia updateSequenciaProcessoOutorga(Sequencia sequencia)
			throws SGIException;

	String getNext(Sequencia sequencia)
			throws SGIException;

	Integer sequenciaNotificacaoFiscal();

	Integer sequenciaTermoFiscalizacao();

	Integer sequenciaTituloDeCotas();

}
