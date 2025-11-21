package br.gov.ms.imasul.siriema.integracao.bo;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import br.gov.ms.imasul.siriema.entity.CAR;
import br.gov.ms.imasul.siriema.entity.DocumentoPropriedadeImovel;
import br.gov.ms.imasul.siriema.entity.DocumentoPropriedadePessoa;
import br.gov.ms.imasul.siriema.entity.Pessoa;
import br.gov.ms.imasul.siriema.entity.PessoaFisica;
import br.gov.ms.imasul.siriema.entity.PessoaJuridica;
import br.gov.ms.imasul.siriema.integracao.wrapper.DocumentoWrapper;
import br.gov.ms.imasul.siriema.integracao.wrapper.PropPossConcWrapper;
import br.gov.ms.imasul.siriema.integracao.wrapper.enums.TipoPessoaEnum;

public class PropPossConcBO implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private IntegracaoBO integracaoBO = new IntegracaoBO();
	
	public Map<DocumentoWrapper, List<PropPossConcWrapper>> getListPropPossConc(CAR car) {
		
		Map<DocumentoWrapper, List<PropPossConcWrapper>> map = new HashMap<DocumentoWrapper, List<PropPossConcWrapper>>(); 
		
		DocumentoBO documentoWrapperBO = new DocumentoBO();
		
		for(DocumentoPropriedadeImovel dpi : car.getDocumentoPropriedadeImoveis()){
			
			DocumentoWrapper documentoWrapper = documentoWrapperBO.getDocumentoWrapper(car, dpi);
			
			List<PropPossConcWrapper> listPropPossConcWrappers = new ArrayList<PropPossConcWrapper>();
			List<String> documentos = new ArrayList<String>();
			for(DocumentoPropriedadePessoa dpp: dpi.getDocumentoPropriedadePessoas()){
				PropPossConcWrapper propPossConcWrapper = new PropPossConcWrapper();
				Pessoa proprietario = dpp.getPessoa();
				String cpfCnpj = integracaoBO.removeMasks(proprietario.getNumeroIdentificacao());
				propPossConcWrapper.setCpfCnpj(cpfCnpj);
				documentos.add(cpfCnpj);
				if(proprietario.isFisica()){
					PessoaFisica proprietarioPF = proprietario.<PessoaFisica>self(); 
					Pessoa conjuge = proprietarioPF.getConjuge();
					if(conjuge != null){
						propPossConcWrapper.setCpfConjuge(integracaoBO.removeMasks(conjuge.getNumeroIdentificacao()));
						propPossConcWrapper.setNomeConjuge(conjuge.getNomePessoa());
					}
					propPossConcWrapper.setDataNascimento(IntegracaoBO.getDataNascimento(proprietarioPF));
					propPossConcWrapper.setNomeMae(new IntegracaoBO().getNomeMae(proprietarioPF));
					propPossConcWrapper.setNome(proprietarioPF.getNome());
				}
				if(proprietario.isJuridica()){
					propPossConcWrapper.setNomeFantasia(proprietario.<PessoaJuridica>self().getNomeFantasia());
				}
				propPossConcWrapper.setTipo(TipoPessoaEnum.getTipoByTipoPessoa(proprietario.getTipo()));
				listPropPossConcWrappers.add(propPossConcWrapper);
			}
			documentoWrapper.setProprietariosPosseirosConcessionarios(documentos);
			map.put(documentoWrapper, listPropPossConcWrappers);
		}
		return map;
	}
}
