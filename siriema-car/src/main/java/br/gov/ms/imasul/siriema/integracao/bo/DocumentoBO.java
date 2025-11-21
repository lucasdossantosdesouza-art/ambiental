package br.gov.ms.imasul.siriema.integracao.bo;

import java.io.Serializable;

import br.gov.ms.imasul.siriema.domain.TipoRelacaoPosse;
import br.gov.ms.imasul.siriema.entity.CAR;
import br.gov.ms.imasul.siriema.entity.Documento;
import br.gov.ms.imasul.siriema.entity.DocumentoPropriedadeImovel;
import br.gov.ms.imasul.siriema.integracao.wrapper.DetalheDocPosseWrapper;
import br.gov.ms.imasul.siriema.integracao.wrapper.DetalheDocPropWrapper;
import br.gov.ms.imasul.siriema.integracao.wrapper.DocumentoWrapper;
import br.gov.ms.imasul.siriema.integracao.wrapper.enums.TipoDocConcessionarioEnum;
import br.gov.ms.imasul.siriema.integracao.wrapper.enums.TipoDocumentoPosseEnum;
import br.gov.ms.imasul.siriema.integracao.wrapper.enums.TipoDocumentoPropriedadeEnum;
import br.gov.ms.imasul.siriema.util.DateUtil;

public class DocumentoBO implements Serializable{
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public DocumentoWrapper getDocumentoWrapper(CAR car,
			DocumentoPropriedadeImovel dpi) {
		
		DocumentoWrapper documentoWrapper = new DocumentoWrapper();
		documentoWrapper.setTipo(dpi.getRelacaoPosse().getTipo());
		documentoWrapper.setDenominacao(car.getImovel().getNome());
		documentoWrapper.setArea(dpi.getAreaTotal());
		documentoWrapper.setCcir(dpi.getNumeroCCIR());
		documentoWrapper.setCertificacaoIncra(dpi.getNumeroCertificacao());
		
		Documento documento = dpi.getRelacaoPosse().getModeloDocumento();
		if(dpi.getRelacaoPosse().getTipo().equals(TipoRelacaoPosse.PROPRIEDADE)){
			DetalheDocPropWrapper detalheDocPropWrapper = getDetalheDocumentoPropriedade(dpi);
			documentoWrapper.setTipoDocumentoPropriedade(TipoDocumentoPropriedadeEnum.getTipoByDocumento(documento));
			documentoWrapper.setDetalheDocumentoPropriedade(detalheDocPropWrapper);
		}else if(dpi.getRelacaoPosse().getTipo().equals(TipoRelacaoPosse.POSSE)){
			DetalheDocPosseWrapper detalheDocPosseWrapper = getDetalheDocumentoPosse(dpi);
			documentoWrapper.setTipoDocumentoPosse(TipoDocumentoPosseEnum.getTipoDocumentoByDocumento(documento));
			documentoWrapper.setDetalheDocumentoPosse(detalheDocPosseWrapper);
		}else if(dpi.getRelacaoPosse().getTipo().equals(TipoRelacaoPosse.CONCESSAO)){
			documentoWrapper.setTipoDocumentoConcessao(TipoDocConcessionarioEnum.getTipoByDocumento(documento));
		}
		
		/*Reserva Legal ainda não está sendo enviada*/
		documentoWrapper.setReservaLegal(null);
		
		return documentoWrapper;
	}
	
	private DetalheDocPosseWrapper getDetalheDocumentoPosse(
			DocumentoPropriedadeImovel dpi) {
		DetalheDocPosseWrapper detalheDocPosseWrapper = new DetalheDocPosseWrapper();
		detalheDocPosseWrapper.setEmissorDocumento(dpi.getOrgao().getNome());
		detalheDocPosseWrapper.setDataDocumento(DateUtil.format(dpi.getData(), IntegracaoBO.SIMPLE_DATE_FORMAT));
		return detalheDocPosseWrapper;
	}

	private DetalheDocPropWrapper getDetalheDocumentoPropriedade(
			DocumentoPropriedadeImovel dpi) {
		DetalheDocPropWrapper detalheDocPropWrapper = new DetalheDocPropWrapper();
		detalheDocPropWrapper.setNumeroMatricula(dpi.getMatriculaCartorio());
		detalheDocPropWrapper.setDataRegistro(DateUtil.format(dpi.getData(), IntegracaoBO.SIMPLE_DATE_FORMAT));
		detalheDocPropWrapper.setFolha(dpi.getFolhaCartorio());
		detalheDocPropWrapper.setLivro(dpi.getLivroCartorio());
		detalheDocPropWrapper.setMunicipioCartorio(Integer.valueOf(dpi.getMunicipioCartorio().getCodigoIBGE()));
		return detalheDocPropWrapper;
	}
}
