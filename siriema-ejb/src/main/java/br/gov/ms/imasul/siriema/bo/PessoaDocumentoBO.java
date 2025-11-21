
package br.gov.ms.imasul.siriema.bo;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.ejb.EJB;
import javax.ejb.Local;
import javax.ejb.Stateless;
import javax.enterprise.inject.Default;
import javax.validation.ConstraintViolationException;

import br.com.common.util.CollectionUtil;

import br.gov.ms.imasul.siriema.domain.DocumentoReferente;
import br.gov.ms.imasul.siriema.domain.TipoPessoa;
import br.gov.ms.imasul.siriema.entity.Documento;
import br.gov.ms.imasul.siriema.entity.Pessoa;
import br.gov.ms.imasul.siriema.entity.PessoaDocumento;
import br.gov.ms.imasul.siriema.entity.ReferenciaDocumento;
import br.gov.ms.sgi.crud.bo.BaseBO;
import br.gov.ms.sgi.crud.dao.query.DefaultPaging;
import br.gov.ms.sgi.crud.dao.query.DefaultSorting;
import br.gov.ms.sgi.crud.exception.SGIErrorException;
import br.gov.ms.sgi.crud.exception.SGIException;
import org.apache.commons.lang.StringUtils;

/**
 *
 */
@Default
@Stateless(name = "PessoaDocumentoBO")
@Local(IPessoaDocumentoBO.class)
public class PessoaDocumentoBO extends BaseBO<PessoaDocumento> implements IPessoaDocumentoBO {

	@EJB
	IProcessoAdministrativoParticipeBO processoAdministrativoParticipeBO;
	
	@EJB
	IDocumentoBO documentoBO;
	
	@EJB
	IPessoaBO pessoaBO;
	
	@Override
	public PessoaDocumento save(PessoaDocumento model) throws SGIException, ConstraintViolationException {
		try {
			model.setAtual(true);
			if(model.getDataDocumento() == null){				
				model.setDataDocumento(new Date());
			}
			atualizaDocumentoAntigo(model);
			return super.save(model);
		} catch (Exception e) {
			throw new SGIErrorException(e.getMessage());
		}
	}
	
	@Override
	public List<PessoaDocumento> getDocumentos(Pessoa pessoa){
		Map<String, Object> filters = new HashMap<String, Object>();
		filters.put("pessoa", pessoa);
		return dao.findAllByFilter(PessoaDocumento.class, filters, new DefaultSorting(), new DefaultPaging());
	}
	
	@Override
	public List<PessoaDocumento> getDocumentosAtuais(Pessoa pessoa){
		Map<String, Object> filters = new HashMap<String, Object>();
		filters.put("pessoa", pessoa);
		filters.put("atual", true);
		return dao.findAllByFilter(PessoaDocumento.class, filters, new DefaultSorting(), new DefaultPaging());
	}
	
	public void atualizaDocumentoAntigo(PessoaDocumento model) {
		List<PessoaDocumento> pessoaDocumentos = dao.<PessoaDocumento> runNamedQuery("PessoaDocumento.findDocumentoAtualByPessoa")
				.setParam("pessoa", model.getPessoa())
				.setParam("atual", true)
				.setParam("documento", model.getDocumento())
				.getResultList();

		if (!CollectionUtil.ehNuloOuVazio(pessoaDocumentos)) {
			for (PessoaDocumento pessoaDocumento : pessoaDocumentos) {
				pessoaDocumento.setAtual(false);
				dao.update(pessoaDocumento);
			}
		}
	}

	@Override
	
	/*
	 * Método que buscar quais documentos estao pendentes de preenchimento por parte de uma pessoa com base na Referencia Documento "Pessoa".
	 * O método, na verdade, faz sua busca criando a colecao de PessoaDocumento, caso nao existam as instancias previamente, dos PessoaDocumento que 
	 * nao foram preenchidos ainda e retornando com o atributo Arquivo vazio. 
	 * @see br.gov.ms.imasul.siriema.bo.IPessoaDocumentoBO#findDocumentosPendentes(br.gov.ms.imasul.siriema.entity.Pessoa)
	 */
	public List<PessoaDocumento> findDocumentosPendentes(Pessoa pessoa) {
		
		List<ReferenciaDocumento> referenciasDocumentos = dao.<ReferenciaDocumento> runNamedQuery("ReferenciaDocumento.findAllByDocumentoReferente").setParam("documentoReferente", DocumentoReferente.PESSOA).getResultList();
		List<PessoaDocumento> pessoaDocumentos = dao.<PessoaDocumento> runNamedQuery("PessoaDocumento.findAllByPessoa").setParam("pessoa", pessoa).getResultList();
		List<PessoaDocumento> faltantes = new ArrayList<PessoaDocumento>();
		boolean presente = false;
		
		for (ReferenciaDocumento referenciaDocumento : referenciasDocumentos) {
			Documento documento = referenciaDocumento.getDocumento();

			for (PessoaDocumento pessoaDocumento : pessoaDocumentos) {
				// tem que ja ter o pessoa documento criado e ter feito o upload senao o documento ainda nao foi anexado
				if(pessoaDocumento.getDocumento().getId().equals(documento.getId())){
					if(StringUtils.isEmpty(pessoaDocumento.getArquivo())){
						faltantes.add(pessoaDocumento);
						presente=true;
					}
					break;
				}
			}
			if(!presente){
				PessoaDocumento novoPessoaDocumento = new PessoaDocumento();
				novoPessoaDocumento.setDocumento(documento);
				novoPessoaDocumento.setPessoa(pessoa);
				novoPessoaDocumento.setAtual(true);
				novoPessoaDocumento.setDataDocumento(new Date());
				faltantes.add(novoPessoaDocumento);
			}
			presente=false;
		}
		
		return faltantes;
	}
	

	@Override
	public List<Documento> findDocumentosAtuaisPreenchidosByPessoa(Pessoa pessoa) throws SGIException{
		List<PessoaDocumento> listPessoaDocumento =  dao.<PessoaDocumento> runNamedQuery("PessoaDocumento.findAtuaisByPessoa")
														.setParam("pessoa", pessoa)
														.getResultList();
		
		List<Documento> documentos = new ArrayList<Documento>();
		
		for(PessoaDocumento pessoaDocumento : listPessoaDocumento){
			if(pessoaDocumento.getArquivo() != null){
				documentos.add(pessoaDocumento.getDocumento());
			}
		}
		
		return documentos;
	}
	
	@Override
	public List<PessoaDocumento> findAtuaisByPessoa(Pessoa pessoa)
			throws SGIException {
		return dao
				.<PessoaDocumento> runNamedQuery(
						"PessoaDocumento.findAtuaisByPessoa")
				.setParam("pessoa", pessoa).getResultList();
	}
	
	@Override
	public List<PessoaDocumento> findDocumentosPendentesByPessoa(Pessoa participe) throws SGIException {
		final List<PessoaDocumento> documentosParticipe = this.findAtuaisByPessoa(participe);
		List<PessoaDocumento> documentosPendentes = new ArrayList<PessoaDocumento>();

		if (TipoPessoa.FISICA.equals(participe.getTipo()) || TipoPessoa.TECNICO.equals(participe.getTipo())) {
			documentosPendentes = findDocumentosPendentesByDocumentosRequeridos(documentoBO.getDocumentosRequeridosPF(), participe, documentosParticipe);
		}
		else  {
			documentosPendentes = findDocumentosPendentesByDocumentosRequeridos(documentoBO.getDocumentosRequeridosPJ() , participe, documentosParticipe);
		}

		return documentosPendentes;
	}

	private List<PessoaDocumento> findDocumentosPendentesByDocumentosRequeridos(List<Documento> documentosRequeridos, Pessoa participe,
																				List<PessoaDocumento> documentosParticipe) {
		Boolean contemDocumentoRequerido = false;
		List<PessoaDocumento> documentosPendentes = new ArrayList<PessoaDocumento>();

		if(!CollectionUtil.ehNuloOuVazio(documentosRequeridos)) {
			for (Documento documentoRequerido : documentosRequeridos) {
				if(!CollectionUtil.ehNuloOuVazio(documentosParticipe)) {
					for (PessoaDocumento pessoaDocumento : documentosParticipe) {
						if (contemDocumentoRequerido = pessoaDocumento.getDataDocumento()!= null && pessoaDocumento.getDocumento().equals(documentoRequerido)) {
							if (pessoaDocumento.getArquivo() == null) {
								documentosPendentes.add(pessoaDocumento);
							}
							break;
						}
					}
				}
				if (!contemDocumentoRequerido) {
					documentosPendentes.add(new PessoaDocumento(participe,documentoRequerido,true));
				}

			}
		}

		return documentosPendentes;
	}

	/**
	 * 
	 */
	@Override
	public void deletePessoaDocumentos(Pessoa pessoa) throws SGIException {
		try {
			dao.deleteCollection(pessoa, PessoaDocumento.class);
		} catch (Exception e) {
			e.printStackTrace();
			throw new SGIErrorException(e.getMessage());
		}
	}
	
	/**
	 * 
	 */
	private void insertPessoaDocumentos(Pessoa pessoa, List<PessoaDocumento> list) throws SGIException {
		deletePessoaDocumentos(pessoa);
		pessoa.getPessoaDocumentos().clear();
		for (PessoaDocumento item : list) {
			if (item.getArquivo() != null) {
				item.setPessoa(pessoa);
				item.setId(null);
				item = super.save(item);
			}
		}
	}
	
	/**
	 * 
	 */
	@Override
	public Pessoa save(Pessoa pessoa, List<PessoaDocumento> pessoaDocumentos) throws SGIException {
		try {
			for (PessoaDocumento pessoaDocumento : pessoaDocumentos) {
				if(pessoaDocumento.getArquivo() != null){
					save(pessoaDocumento);
				}
			}
			return pessoa;
		} catch (Exception e) {
			e.printStackTrace();
			throw new SGIErrorException(e.getMessage());
		}
	}
	
}
			