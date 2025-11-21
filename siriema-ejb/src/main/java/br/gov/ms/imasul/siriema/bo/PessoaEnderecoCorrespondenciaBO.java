package br.gov.ms.imasul.siriema.bo;

import br.gov.ms.imasul.siriema.entity.PessoaEnderecoCorrespondencia;
import br.gov.ms.sgi.crud.bo.BaseBO;
import br.gov.ms.sgi.crud.exception.SGIErrorException;

import javax.ejb.Local;
import javax.ejb.Stateless;
import javax.enterprise.inject.Default;

@Default
@Local(IPessoaEnderecoCorrespondenciaBO.class)
@Stateless(name="PessoaEnderecoCorrespondenciaBO")
public class PessoaEnderecoCorrespondenciaBO extends BaseBO<PessoaEnderecoCorrespondencia> implements IPessoaEnderecoCorrespondenciaBO{

    @Override
    public PessoaEnderecoCorrespondencia findContatoAtivoByNumeroDeIdentificacao(String numeroIdentificacao) {
        try {
            return this.dao.<PessoaEnderecoCorrespondencia> runNamedQuery("PessoaEnderecoCorrespondencia.findContatoAtivoByNumeroDeIdentificacao")
                    .setParam("numeroIdentificacao", numeroIdentificacao)
                    .getSingleResult();
        } catch (Exception e) {
            throw new SGIErrorException(e.getMessage());
        }
    }
}
