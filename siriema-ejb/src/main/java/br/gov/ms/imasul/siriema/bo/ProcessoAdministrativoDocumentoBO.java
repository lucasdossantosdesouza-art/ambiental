
package br.gov.ms.imasul.siriema.bo;

import br.gov.ms.imasul.siriema.client.Imp.BlockchainOutorgaServiceClientImp;
import br.gov.ms.imasul.siriema.domain.CodigoDocumentoTCRAE;
import br.gov.ms.imasul.siriema.domain.DocumentoReferente;
import br.gov.ms.imasul.siriema.dto.request.blockchain.ProcessoAdministrativoDocumentoRequestDTO;
import br.gov.ms.imasul.siriema.dto.response.blockchain.BlockchainMiltecResponseDTO;
import br.gov.ms.imasul.siriema.dto.response.blockchain.BlockchainResponseDTO;
import br.gov.ms.imasul.siriema.entity.*;
import br.gov.ms.imasul.siriema.exception.ProcessoAdministrativoDocumentoException;
import br.gov.ms.imasul.siriema.util.ObjectUtil;
import br.gov.ms.imasul.siriema.wrapper.ProcessoAdministrativoDocumentoWrapper;
import br.gov.ms.sgi.crud.bo.BaseBO;
import br.gov.ms.sgi.crud.dao.query.DefaultSorting;
import br.gov.ms.sgi.crud.dao.query.QueryPaging;
import br.gov.ms.sgi.crud.dao.query.QuerySorting;
import br.gov.ms.sgi.crud.entity.IBaseEntity;
import br.gov.ms.sgi.crud.exception.SGIException;

import javax.ejb.*;
import javax.enterprise.inject.Default;
import javax.validation.ConstraintViolationException;
import java.util.*;

/**
 *
 */
@Default
@Stateless(name = "ProcessoAdministrativoDocumentoBO")
@Local(IProcessoAdministrativoDocumentoBO.class)
public class ProcessoAdministrativoDocumentoBO extends BaseBO<ProcessoAdministrativoDocumento> implements IProcessoAdministrativoDocumentoBO {
	

	@EJB
	IDocumentoBO documentoBO;

	@EJB
	IProcessoAdministrativoDocumentoBO processoAdministrativoDocumentoBO;

	@TransactionAttribute(TransactionAttributeType.REQUIRES_NEW)
	@Override
	public <E extends IBaseEntity> E saveAndCommit(E model) throws SGIException, ConstraintViolationException {
		return (E) super.save((ProcessoAdministrativoDocumento) model);
	}


	@Override
	public List<ProcessoAdministrativoDocumento> 
							findAllByProcessoAdministrativo(ProcessoAdministrativo processoAdministrativo, 
														QuerySorting sorting, QueryPaging paging) throws SGIException {
		Map<String, Object> filters = new HashMap<String, Object>();
		filters.put("processoAdministrativo", processoAdministrativo);
		
		return dao.findAllByFilter(ProcessoAdministrativoDocumento.class, filters, new DefaultSorting(), paging);
	}
	
	@Override
	public Long getRowCount(ProcessoAdministrativo processoAdministrativo) throws SGIException {
		Map<String, Object> filters = new HashMap<String, Object>();
		filters.put("processoAdministrativo", processoAdministrativo);
		
		return dao.countAllByFilter(ProcessoAdministrativoDocumento.class, filters);
	}

	@Override
	public List<ProcessoAdministrativoDocumento> findAllByProcessoAndPessoa(
			ProcessoAdministrativo processoAdministrativo, Pessoa pessoa) throws SGIException {
		
		List<ProcessoAdministrativoDocumento> processoAdministrativoDocumentos = findAllByProcessoAdministrativoAndExistsDocumentos(processoAdministrativo, EnumSet.of(DocumentoReferente.PESSOA));
		
		List<ProcessoAdministrativoDocumento> documentoDaPessoa = new ArrayList<ProcessoAdministrativoDocumento>();
		
		if(processoAdministrativoDocumentos != null && !processoAdministrativoDocumentos.isEmpty()){
			for(ProcessoAdministrativoDocumento p: processoAdministrativoDocumentos){
				if(p.getPessoa().equals(pessoa)){
					documentoDaPessoa.add(p);
				}
			}
		}
		
		return documentoDaPessoa;
	}
	
	@Override
	public List<ProcessoAdministrativoDocumento> findAllDocumentosComplementares(ProcessoAdministrativo processoAdministrativo) throws SGIException {
		try {
			return dao.<ProcessoAdministrativoDocumento> runNamedQuery("ProcessoAdministrativoDocumento.findAllDocumentosComplementares")
						.setParam("processoAdministrativo", processoAdministrativo).getResultList();
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}

	@Override
	public List<ProcessoAdministrativoDocumento> findAllByProcessoAdministrativoAndExistsDocumentos(
			ProcessoAdministrativo processoAdministrativo,
			EnumSet<DocumentoReferente> documentoReferente, boolean anexoClonado, boolean anexoOriginalAlterado) {
		try {
            return dao.<ProcessoAdministrativoDocumento> runNamedQuery(
					"ProcessoAdministrativoDocumento.findAllByProcessoAdministrativoAndExistsDocumentosAndAnexoClonadoAndAnexoOriginalAlterado")
					.setParam("processoAdministrativo", processoAdministrativo)
					.setParam("documentoReferente", documentoReferente)
					.setParam("anexoClonado", anexoClonado)
					.setParam("anexoOriginalAlterado",anexoOriginalAlterado)
					.getResultList();
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}

	@Override
	public List<ProcessoAdministrativoDocumento> findAllByProcessoAdministrativoAndExistsDocumentos(
			ProcessoAdministrativo processoAdministrativo,
			EnumSet<DocumentoReferente> documentoReferente) {
		try {
			return dao.<ProcessoAdministrativoDocumento> runNamedQuery(
					"ProcessoAdministrativoDocumento.findAllByProcessoAdministrativoAndExistsDocumentos")
					.setParam("processoAdministrativo", processoAdministrativo)
					.setParam("documentoReferente", documentoReferente)
					.getResultList();
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}

	@Override
	public void removeAllProcessoAdministrativoDocumentos(List<ProcessoAdministrativoDocumento> processoAdministrativoDocumentos) {
		dao.deleteFromList(processoAdministrativoDocumentos);
	}

	@Override
	public List<ProcessoAdministrativoDocumento> findAllByProcessoAdministrativoAndDocumento(ProcessoAdministrativo processoAdministrativo, Documento documento) {
		try {
			return dao.createNamedQuery(
					"ProcessoAdministrativoDocumento.findAllByProcessoAdministrativoAndDocumento")
					.setParameter("processoAdministrativo", processoAdministrativo)
					.setParameter("documento", documento)
					.getResultList();
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}

	@Override
	public ProcessoAdministrativoDocumentoWrapper buildProcessoAdministrativoDocumento(ProcessoAdministrativo processoAdministrativo, String caminhoArquivo, CodigoDocumentoTCRAE codigoDocumentoTCRAE) {
        Documento documento = documentoBO.findByCodigo(codigoDocumentoTCRAE.getCodigo());
        ProcessoAdministrativoDocumentoWrapper processoAdministrativoDocumentoWrapper = new ProcessoAdministrativoDocumentoWrapper(
                processoAdministrativo,
                documento,
                new Date(),
                caminhoArquivo,
                codigoDocumentoTCRAE);
        return processoAdministrativoDocumentoWrapper;
    }

	@Override
	public ProcessoAdministrativoDocumento insertProcessoAdministrativoDocumentoTCRAE(ProcessoAdministrativoDocumentoWrapper processoAdministrativoDocumentoWrapper) {
		if (validaInserirProcessoAdministrativoDocumentoTCRAE(processoAdministrativoDocumentoWrapper)) {
			try {
				ProcessoAdministrativoDocumento processoAdministrativoDocumento = new ProcessoAdministrativoDocumento(processoAdministrativoDocumentoWrapper);

				ProcessoAdministrativoDocumento processoAdministrativoDocumentoResult = save(processoAdministrativoDocumento);

				//envia dados para registrar blockchain
				/*BlockchainMiltecResponseDTO response = registraBlockchainDocumento(processoAdministrativoDocumentoResult, true);

				if ((response.getHTTPStatus() != 200) && (response.getHTTPStatus() != 201)) {
					throw new SGIException("Erro ao registrar blockchain: "+response.getMessage(), SGIException.Level.ERROR);
				}*/

				return processoAdministrativoDocumentoResult;
			} catch (Exception e) {
				throw new ProcessoAdministrativoDocumentoException("Ocorreu um erro ao gravar o Documento do TCRAE no CAR, contacte a equipe de suporte.");
			}
		} else {
			throw new ProcessoAdministrativoDocumentoException("Ocorreu um erro nos parâmentros ao gravar o Documento do TCRAE no CAR, contacte a equipe de suporte.");
		}
	}


	public void registraBlockchainDocumento(ProcessoAdministrativoDocumento model, boolean desconectar) {
		try
		{
			ProcessoAdministrativoDocumentoRequestDTO processoAdministrativoDocumentoRequestDTO = new ProcessoAdministrativoDocumentoRequestDTO();
			processoAdministrativoDocumentoRequestDTO.setAnexoAnalise(model.getAnexoAnalise());
			processoAdministrativoDocumentoRequestDTO.setAnexoClonado(model.getAnexoClonado());
			processoAdministrativoDocumentoRequestDTO.setAnexoOriginalAlterado(model.getAnexoOriginalAlterado());
			processoAdministrativoDocumentoRequestDTO.setArquivo(model.getArquivo());
			processoAdministrativoDocumentoRequestDTO.setDataAnalise(model.getDataAnalise());
			processoAdministrativoDocumentoRequestDTO.setDataEnvio(model.getDataEnvio());
			processoAdministrativoDocumentoRequestDTO.setDescricao(model.getDescricao());
			//processoAdministrativoDocumentoRequestDTO.setDocumento(model.getDocumento());
			processoAdministrativoDocumentoRequestDTO.setHashBlockchain(model.getHashBlockchain());
			processoAdministrativoDocumentoRequestDTO.setId(model.getId().longValue());
			processoAdministrativoDocumentoRequestDTO.setObrigatorio(model.getObrigatorio());
			//processoAdministrativoDocumentoRequestDTO.setPessoa(model.getPessoa());
			//processoAdministrativoDocumentoRequestDTO.setProcessoAdministrativo(model.getProcessoAdministrativo());
			//processoAdministrativoDocumentoRequestDTO.setSituacao(model.getSituacao());
			//processoAdministrativoDocumentoRequestDTO.setTecnicoResponsavelAnalise(model.getTecnicoResponsavelAnalise());
			//processoAdministrativoDocumentoRequestDTO.setTipoDocumentoComplementar(model.getTipoDocumentoComplementar());

			//BlockchainOutorgaServiceClientImp blockchainOutorgaServiceClientImp = new BlockchainOutorgaServiceClientImp();
			//BlockchainResponseDTO response = blockchainOutorgaServiceClientImp.registrarBlockchainDocumento(processoAdministrativoDocumentoRequestDTO, desconectar);

			//return response;
		}
		catch (Exception e)
		{
			throw new SGIException("Não foi possível registrar blockchain: "+e.getMessage(), SGIException.Level.ERROR);
		}
	}


	private boolean validaInserirProcessoAdministrativoDocumentoTCRAE(ProcessoAdministrativoDocumentoWrapper processoAdministrativoDocumentoWrapper) {
		return (ObjectUtil.allNotNull(processoAdministrativoDocumentoWrapper.getProcessoAdministrativo(), processoAdministrativoDocumentoWrapper.getCodigoDocumentoTCRAE())) ? true : false;
	}
}
			