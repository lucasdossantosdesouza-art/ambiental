package br.gov.ms.imasul.siriema.bo;

import java.sql.Connection;
import java.util.List;
import java.util.Map;

import javax.ejb.Local;

import net.sf.jasperreports.engine.JRException;
import net.sf.jasperreports.engine.JasperPrint;
import br.gov.ms.imasul.siriema.domain.StatusDeclaracaoAtividadeIsenta;
import br.gov.ms.imasul.siriema.entity.AtividadeIsentas;
import br.gov.ms.imasul.siriema.entity.DeclaracaoAtividadeIsentas;
import br.gov.ms.imasul.siriema.entity.Pessoa;
import br.gov.ms.sgi.crud.bo.IBaseBO;
import br.gov.ms.sgi.crud.exception.SGIException;

/**
 *
 */
@Local
public interface IDeclaracaoAtividadeIsentasBO extends IBaseBO<DeclaracaoAtividadeIsentas> {
	
	public List<DeclaracaoAtividadeIsentas> findAll();
	
	public DeclaracaoAtividadeIsentas findDeclaracaoByCodigoSeguranca(String codigoSeguranca);
	
	public JasperPrint imprimirDeclaracaoAmbiental(String caminhoRelatorio, String caminhoSubRelatorio, DeclaracaoAtividadeIsentas declaracao, Connection conn) throws SGIException, JRException;

	public List<DeclaracaoAtividadeIsentas> findAllByPessoa(Pessoa pessoa);

	public List<DeclaracaoAtividadeIsentas> findAllByPessoa(Pessoa pessoa, Integer startingAt, Integer maxPerPage, String sortField, String order);

	public int countFindAllByPessoa(Pessoa pessoa);

	public List<DeclaracaoAtividadeIsentas> findFilteredDeclaracao(Map<String, Object> filters, StatusDeclaracaoAtividadeIsenta status, String numeroDeclaracao, AtividadeIsentas atividadeIsenta) throws SGIException, ClassNotFoundException;

	public JasperPrint imprimirDeclaracaoAtividadeIsenta(String caminhoRelatorio,
			DeclaracaoAtividadeIsentas declaracao, Connection conn)
			throws SGIException, JRException;

	public String geraCodigoSeguranca();
}