package br.gov.ms.imasul.siriema.bo;

import java.util.List;

import javax.ejb.Local;

import br.gov.ms.imasul.siriema.entity.Aproximacao;
import br.gov.ms.imasul.siriema.entity.AproximacaoMaterial;
import br.gov.ms.imasul.siriema.entity.AproximacaoProduto;
import br.gov.ms.sgi.crud.bo.IBaseBO;
import br.gov.ms.sgi.crud.exception.SGIException;

/**
 *
 */
@Local
public interface IAproximacaoBO extends IBaseBO<Aproximacao> {
	
	List<AproximacaoMaterial> getAproximacaoMateriais(Aproximacao model) throws SGIException;
		
	List<AproximacaoProduto> getAproximacaoProdutos(Aproximacao model) throws SGIException;
		
	Aproximacao save(Aproximacao model,
		List<AproximacaoMaterial> aproximacaoMateriais,
		List<AproximacaoProduto> aproximacaoProdutos) throws SGIException;
	
}