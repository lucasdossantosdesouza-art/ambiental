package br.gov.ms.imasul.siriema.bo;

import br.gov.ms.imasul.siriema.entity.PessoaEnderecoCorrespondencia;
import br.gov.ms.sgi.crud.bo.IBaseBO;

import javax.ejb.Local;

@Local
public interface IPessoaEnderecoCorrespondenciaBO extends IBaseBO<PessoaEnderecoCorrespondencia>{
    PessoaEnderecoCorrespondencia findContatoAtivoByNumeroDeIdentificacao(String numeroIdentificacao);

}
