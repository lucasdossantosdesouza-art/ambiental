package br.gov.ms.imasul.siriema.bo;

import br.gov.ms.imasul.siriema.entity.CAR;
import br.gov.ms.imasul.siriema.entity.DocumentoPropriedadeImovel;
import br.gov.ms.imasul.siriema.entity.PessoaFisica;
import br.gov.ms.sgi.crud.bo.IBaseBO;
import br.gov.ms.sgi.crud.exception.SGIException;

import javax.ejb.Local;
import java.util.List;

@Local
public interface IRetificacaoCARBO extends IBaseBO<CAR> {

	public CAR snapshot(CAR model, PessoaFisica pessoaLogada) throws SGIException;

    void snapshotGeorreferenciamento(CAR model, CAR car);

    CAR snapshotTrocaDocumentoMatricula(CAR model, PessoaFisica pessoaLogada, List<DocumentoPropriedadeImovel> documentoPropriedadeImovelList) throws SGIException;
}
