package br.gov.ms.imasul.siriema.bo;

import static org.junit.Assert.assertEquals;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import java.util.ArrayList;
import java.util.List;

import org.junit.Before;
import org.junit.Test;

import br.gov.ms.imasul.siriema.entity.DeclaracaoUso;
import br.gov.ms.imasul.siriema.entity.DocumentoDeclaracaoUso;
import br.gov.ms.imasul.siriema.repository.DocumentoDeclaracaoUsoRepository;
import br.gov.ms.sgi.crud.exception.SGIErrorException;

public class DocumentoDeclaracaoUsoBOTest {

	@Before
	public void init() {
		
	}
	
	@Test
	public void deveAdicionarDocumentoNaLista() {
		DocumentoDeclaracaoUsoRepository repository = mock(DocumentoDeclaracaoUsoRepository.class);
		when(repository.save(null, null)).thenReturn(new DocumentoDeclaracaoUso());
		DocumentoDeclaracaoUsoBO bo = new DocumentoDeclaracaoUsoBO(null, repository);
		
		List<DocumentoDeclaracaoUso> documentos = new ArrayList<>();
		DocumentoDeclaracaoUso documento = new DocumentoDeclaracaoUso("teste.txt", "Arquivo");
		
		bo.adicionarDocumento(documento, documentos, new DeclaracaoUso(), null);
		bo.adicionarDocumento(documento, documentos, new DeclaracaoUso(), null);
		
		assertEquals(2, documentos.size());
	}
	
	@Test
	public void deveRemoverDocumentoDaLista() {
		DocumentoDeclaracaoUsoRepository repository = mock(DocumentoDeclaracaoUsoRepository.class);
		when(repository.delete(null, null)).thenReturn(new DocumentoDeclaracaoUso());
		DocumentoDeclaracaoUsoBO bo = new DocumentoDeclaracaoUsoBO(null, repository);
		
		List<DocumentoDeclaracaoUso> documentos = new ArrayList<>();
		DocumentoDeclaracaoUso documento = new DocumentoDeclaracaoUso("teste.txt", "Arquivo");
		DocumentoDeclaracaoUso documento2 = new DocumentoDeclaracaoUso("teste.txt", "Arquivo");
		documentos.add(documento);
		documentos.add(documento2);
		
		bo.removerDocumento(documento, documentos);
		
		assertEquals(1, documentos.size());
	}
	
	@Test(expected = SGIErrorException.class)
	public void deveValidarCamposObrigatoriosERetornarException() {
		DocumentoDeclaracaoUsoBO bo = new DocumentoDeclaracaoUsoBO(null, null);
		DocumentoDeclaracaoUso documento = new DocumentoDeclaracaoUso();
		
		bo.validaCamposObrigatorios(documento);
	}
	
	@Test
	public void deveValidarCamposObrigatorios() {
		DocumentoDeclaracaoUsoBO bo = new DocumentoDeclaracaoUsoBO(null, null);
		DocumentoDeclaracaoUso documento = new DocumentoDeclaracaoUso("TEste.xhtml", "Teste");
		
		bo.validaCamposObrigatorios(documento);
	}
}
