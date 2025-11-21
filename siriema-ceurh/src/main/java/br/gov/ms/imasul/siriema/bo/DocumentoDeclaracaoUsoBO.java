package br.gov.ms.imasul.siriema.bo;

import java.io.Serializable;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.persistence.EntityManager;

import br.gov.ms.imasul.siriema.annotation.PessoaLoggedIn;
import br.gov.ms.imasul.siriema.entity.DeclaracaoUso;
import br.gov.ms.imasul.siriema.entity.DocumentoDeclaracaoUso;
import br.gov.ms.imasul.siriema.entity.Pessoa;
import br.gov.ms.imasul.siriema.repository.DocumentoDeclaracaoUsoRepository;
import br.gov.ms.sgi.crud.dao.query.DefaultPaging;
import br.gov.ms.sgi.crud.dao.query.DefaultSorting;
import br.gov.ms.sgi.crud.exception.SGIErrorException;
import br.gov.ms.sgi.crud.exception.SGIException;

public class DocumentoDeclaracaoUsoBO implements Serializable {

	private DocumentoDeclaracaoUsoRepository repository;
	private EntityManager em;
	private static final String NEWLINE = System.getProperty("line.separator");
	
	public DocumentoDeclaracaoUsoBO(EntityManager em, DocumentoDeclaracaoUsoRepository repository) {
		super();
		this.repository = repository;
		this.em = em;
	}

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	public void adicionarDocumento(DocumentoDeclaracaoUso documento,
								   List<DocumentoDeclaracaoUso> documentos, DeclaracaoUso declaracao, Pessoa pessoa) throws SGIException {
		validaCamposObrigatorios(documento);


			documento.setDataDeAnexo(new Date());
			documento.setDeclaracaoUso(declaracao);
			documento.setPessoaResponsavel(pessoa);
			repository.save(em, documento);
			documentos.add(documento);


	}
	
	public void removerDocumento(DocumentoDeclaracaoUso documento, 
			List<DocumentoDeclaracaoUso> documentos) throws SGIException {
		repository.delete(em, documento);
		documentos.remove(documento);
	}
	
	public List<DocumentoDeclaracaoUso> buscarPorDeclaracaoUso(DeclaracaoUso declaracaoUso) throws SGIException {
		Map<String, Object> filters = new HashMap<String, Object>();
		filters.put("declaracaoUso", declaracaoUso);
		
		return repository.findAllByFilter(em, DocumentoDeclaracaoUso.class,
				filters, new DefaultSorting(), new DefaultPaging());
	}
	
	public void validaCamposObrigatorios(DocumentoDeclaracaoUso documento) throws SGIException {
		StringBuilder msgErro = new StringBuilder();
		
		if(documento.getDescricao() == null 
				|| documento.getDescricao().isEmpty()) {
			msgErro.append("Descrição - Preenchimento Obrigatório."+NEWLINE);
		} if (documento.getArquivo() == null) {
			msgErro.append("Arquivo - Preenchimento Obrigatório."+NEWLINE);
		}
		
		if(msgErro.length() > 1) {
			throw new SGIErrorException(msgErro.toString());
		}
	}
}
