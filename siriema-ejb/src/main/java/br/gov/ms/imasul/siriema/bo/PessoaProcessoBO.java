package br.gov.ms.imasul.siriema.bo;

import br.gov.ms.imasul.siriema.entity.PessoaProcesso;
import br.gov.ms.imasul.siriema.entity.Processo;
import br.gov.ms.sgi.crud.bo.BaseNonEjbBO;

import java.util.List;

public class PessoaProcessoBO extends BaseNonEjbBO<PessoaProcesso> {

    public List<PessoaProcesso> findPessoaProcessoByProcesso(Processo processo) {
        return dao.<PessoaProcesso>runNamedQuery("PessoaProcesso.findPessoasByProcesso").setParam("processo", processo).getResultList();

    }

}
