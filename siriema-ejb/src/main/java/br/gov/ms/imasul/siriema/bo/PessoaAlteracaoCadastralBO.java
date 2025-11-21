
package br.gov.ms.imasul.siriema.bo;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.ejb.EJB;
import javax.ejb.Local;
import javax.ejb.Stateless;
import javax.enterprise.inject.Default;
import javax.persistence.Persistence;
import javax.validation.ConstraintViolationException;

import br.gov.ms.imasul.siriema.domain.DocumentoReferente;
import br.gov.ms.imasul.siriema.domain.SituacaoLicenca;
import br.gov.ms.imasul.siriema.entity.Licenca;
import br.gov.ms.imasul.siriema.entity.Pessoa;
import br.gov.ms.imasul.siriema.entity.PessoaAlteracaoCadastral;
import br.gov.ms.imasul.siriema.entity.PessoaDocumento;
import br.gov.ms.imasul.siriema.entity.PessoaProcesso;
import br.gov.ms.imasul.siriema.entity.ReferenciaDocumento;
import br.gov.ms.imasul.siriema.entity.Usuario;
import br.gov.ms.imasul.siriema.util.DateUtil;
import br.gov.ms.sgi.crud.annotation.Audited;
import br.gov.ms.sgi.crud.bo.BaseBO;
import br.gov.ms.sgi.crud.exception.SGIException;

/**
 *
 */
@Default
@Stateless(name = "PessoaAlteracaoCadastralBO")
@Local(IPessoaAlteracaoCadastralBO.class)
public class PessoaAlteracaoCadastralBO extends BaseBO<PessoaAlteracaoCadastral> implements IPessoaAlteracaoCadastralBO {
	
	@EJB IPessoaBO pessoaBO;
	
	@EJB ILicencaBO licencaBO;
	
	@EJB IUsuarioBO usuarioBO;
	
	@EJB IPessoaDocumentoBO pessoaDocumentoBO;
	
	/**
	 * 
	 */
	@Override
	public List<PessoaDocumento> getPessoaDocumentos(PessoaAlteracaoCadastral model) throws SGIException {
		try {
			return dao.<PessoaDocumento> runNamedQuery("PessoaDocumento.findAllByPessoaAlteracaoCadastral")
						.setParam("pessoaAlteracaoCadastral", model).getResultList();
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}

	/**
	 * 
	 */
	private void deletePessoaDocumentos(PessoaAlteracaoCadastral model) throws SGIException {
		try {
			dao.deleteCollection(model, PessoaDocumento.class);
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
		model.getPessoaDocumentos().clear();
	}

	/**
	 * 
	 */
	private void insertPessoaDocumentos(PessoaAlteracaoCadastral model, List<PessoaDocumento> list) throws SGIException {
		deletePessoaDocumentos(model);

		for (PessoaDocumento item : list) {
			item.setPessoaAlteracaoCadastral(model);
			pessoaDocumentoBO.save(item);
	        if (!model.getPessoaDocumentos().contains(item)) {
	        	model.getPessoaDocumentos().add(item);
	        }
		}
	}
	
	private void savePessoaDocumentoUpload(List<PessoaDocumento> list){
		for (PessoaDocumento item : list) {
			pessoaDocumentoBO.save(item);
		}
	}
	
	/**
	 * 
	 */
	@Audited
	@Override
	public PessoaAlteracaoCadastral save(PessoaAlteracaoCadastral model, 
		List<PessoaDocumento> pessoaDocumentos) throws SGIException {
		try {
			model = super.save(model);
			
			insertPessoaDocumentos(model, pessoaDocumentos);
    	
			return model;
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}
	
	@Override
	@Audited
	public PessoaAlteracaoCadastral save(PessoaAlteracaoCadastral model, List<PessoaDocumento> pessoaDocumentos, String nomeAtual)
			throws SGIException, ConstraintViolationException {
		try{
			Pessoa pessoa = model.getPessoa();
			//Obtem a lista dos documentos atuais da pessoa
			List<PessoaDocumento> documentosAtuais = pessoaBO.getDocumentosAtuais(pessoa);
			//Obtem os documentos que são referentes a alteração de nome ou razão social da pessoa
			List<PessoaDocumento> docsReferentePessoaAntesAlteracao = obterDocumentosAtuaisReferenteAletracaoNomeRazaoSocial(documentosAtuais);
			
			//Seta as propriedades na alteração cadastral
			model.setNomeAnterior(pessoa.getNomePessoa());
			pessoa.setNomePessoa(nomeAtual);
			model.setNomeAtual(nomeAtual);
			model.setData(new Date());
			model = super.save(model);
			//Altera o usuario para que a alteração de nome seja exibida na pagina de imediato
			Usuario us = pessoa.getUser();
			us.setName(nomeAtual);
			//Insere os documentos antigos na alteração para que vá para o histórico
			insertPessoaDocumentos(model, docsReferentePessoaAntesAlteracao);
			//Salva os documentos que acabaram de ser alterados
			savePessoaDocumentoUpload(pessoaDocumentos);
			
			alteraObservacaoLicenca(model);
			darCienciaAosProcessos(model);
			//Faz update na pessoa e no usuário
			dao.update(pessoa);
			dao.update(us);
			//Atualiza o cache
			Persistence.createEntityManagerFactory("xfweb").getCache().evict(br.com.nexen.florestal.model.Pessoa.class, pessoa.getPkPessoa());
		
		}catch(SGIException e){
			throw new SGIException(e.getMessage(),e.getLevel());
		}catch (ConstraintViolationException e) {
			throw new ConstraintViolationException(e.getMessage(),e.getConstraintViolations());
		}
		return model;
	}
	
	private List<PessoaDocumento> obterDocumentosAtuaisReferenteAletracaoNomeRazaoSocial(List<PessoaDocumento> documentosAtuais){
		
		boolean insere = false;
		List<PessoaDocumento> documentosReferentes = new ArrayList<>();
		
		for(PessoaDocumento doc : documentosAtuais){
			List<ReferenciaDocumento> referenciaDocumentos = doc.getDocumento().getReferenciaDocumentos();
			for(ReferenciaDocumento docReferente : referenciaDocumentos){
				if(docReferente.getDocumentoReferente().equals(DocumentoReferente.MUDANCA_DE_NOME_RAZAO_SOCIAL)){
					insere = true;
				}
			}
			if(insere){
				documentosReferentes.add(doc);				
			}
			insere = false;
		}
		
		return documentosReferentes;
	}
	
	@Override
	public void alteraObservacaoLicenca(PessoaAlteracaoCadastral pessoaAlteracaoCadastral){
		
		Pessoa pessoa = pessoaAlteracaoCadastral.getPessoa();
		
		List<Licenca> listLicencas = licencaBO.findAllByRequerente(pessoa);
		
		String tipoAlteracao = null;
		if(pessoa.isFisica() || pessoa.isTecnico()){
			tipoAlteracao = "Nome";
		}else{
			tipoAlteracao = "Razão Social";
		}
		
		String observacao = "- Por efeito de Alteração de "+tipoAlteracao+" em "+ DateUtil.format(pessoaAlteracaoCadastral.getData(), DateUtil.DEFAULT_DATE_FORMAT) 
				+", onde constava como requerente "+ pessoaAlteracaoCadastral.getNomeAnterior() +" passa a constar o requerente "
				+ pessoaAlteracaoCadastral.getNomeAtual();
		
		try {
			for(Licenca licenca: listLicencas){
				if(licenca.getSituacao().equals(SituacaoLicenca.EMITIDA)){
					if(licenca.getObservacoes() == null){
						licenca.setObservacoes(observacao);
					}else{
						licenca.setObservacoes(licenca.getObservacoes()+ "\n" + observacao);
					}
				}
				dao.update(licenca);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	@Override
	public void darCienciaAosProcessos(PessoaAlteracaoCadastral model){
		List<PessoaProcesso> listPessoaProcessos = dao.<PessoaProcesso> runNamedQuery("PessoaProcesso.findAllProcessosByPessoa").setParam("pessoa", model.getPessoa()).getResultList();
		
		try {
			for(PessoaProcesso pessoaProcesso : listPessoaProcessos){
				pessoaProcesso.getProcesso().setCienciaAlteracaoNome(true);
				dao.update(pessoaProcesso.getProcesso());
				evictProcessoLegadoCache(pessoaProcesso.getProcesso().getId());
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	private void evictProcessoLegadoCache(Object primaryKey) {
		Persistence.createEntityManagerFactory("xfweb").getCache()
				.evict(br.com.nexen.florestal.model.Processo.class, primaryKey);
	}
	
	@Override
	public Integer findLastId(PessoaAlteracaoCadastral model){
		Integer id = null;
		try {
			id = dao.<PessoaAlteracaoCadastral> runNamedQuery("PessoaAlteracaoCadastral.findLastByPessoa")
						.setParam("pessoa", model.getPessoa())
						.getSingleResult().getId();
		} catch (SGIException e) {
			e.printStackTrace();
		}catch (IllegalStateException e) {
			e.printStackTrace();
		}
		return id;
	}
}
			