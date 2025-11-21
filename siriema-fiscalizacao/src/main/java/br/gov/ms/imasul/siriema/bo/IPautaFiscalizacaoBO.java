package br.gov.ms.imasul.siriema.bo;

import br.gov.ms.imasul.siriema.entity.PautaFiscalizacao;
import br.gov.ms.sgi.crud.bo.IBaseBO;
import br.gov.ms.sgi.crud.dao.query.QueryPaging;
import br.gov.ms.sgi.crud.exception.SGIException;

import javax.ejb.Local;
import java.util.List;
import java.util.Map;


@Local
public interface IPautaFiscalizacaoBO extends IBaseBO<PautaFiscalizacao> {

	List<PautaFiscalizacao> findAll();

	List<PautaFiscalizacao> findAllPagination(Boolean nuloQuery, QueryPaging paging)
			throws SGIException;

	void cancelar(PautaFiscalizacao model) throws SGIException;

	PautaFiscalizacao save(PautaFiscalizacao model) throws SGIException;

	String gerarNumero();

	void setNumeroItemPautaFiscalizacao(PautaFiscalizacao pautaFiscalizacao);

    List<PautaFiscalizacao> findFiltered(Map<String, Object> filters);
	public List<PautaFiscalizacao> getOrderedList() throws SGIException;
	void delete(PautaFiscalizacao model) throws SGIException;

	void deleteCollection(PautaFiscalizacao model) throws SGIException;
}