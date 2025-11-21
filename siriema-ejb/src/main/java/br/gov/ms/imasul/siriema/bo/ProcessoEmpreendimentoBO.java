package br.gov.ms.imasul.siriema.bo;

import br.gov.ms.imasul.siriema.entity.Empreendimento;
import br.gov.ms.imasul.siriema.entity.Processo;
import br.gov.ms.imasul.siriema.entity.ProcessoEmpreendimento;
import br.gov.ms.sgi.crud.bo.BaseBO;
import br.gov.ms.sgi.crud.exception.SGIException;

import javax.ejb.Stateless;
import java.util.Iterator;
import java.util.List;

@Stateless(name = "ProcessoEmpreendimentoBO")
public class ProcessoEmpreendimentoBO extends BaseBO<ProcessoEmpreendimento> {

    public ProcessoEmpreendimentoBO() {
    }

    public List<ProcessoEmpreendimento> getProcessosVinculados(Empreendimento model) throws SGIException {
        try {
            return dao.<ProcessoEmpreendimento> runNamedQuery("ProcessoEmpreendimento.findAllByEmpreendimento")
                    .setParam("empreendimento", model)
                    .getResultList();
        }catch (Exception e){
            throw  new SGIException(e.getMessage(), SGIException.Level.ERROR);
        }

    }

    public List<ProcessoEmpreendimento> findProcessosVinculadosByCar(Empreendimento model) throws SGIException {
        try {
            return dao.<ProcessoEmpreendimento> runNamedQuery("ProcessoEmpreendimento.findProcessosVinculadosByCar")
                    .setParam("car", model.getCar())
                    .getResultList();
        }catch (Exception e){
            throw  new SGIException(e.getMessage(), SGIException.Level.ERROR);
        }

    }

    public List<ProcessoEmpreendimento> getProcessosVinculadosByCar(Empreendimento model) {
        List<ProcessoEmpreendimento> processosVinculado = findProcessosVinculadosByCar(model);

        Iterator<ProcessoEmpreendimento> iterator = processosVinculado.iterator();
        while (iterator.hasNext()) {
            ProcessoEmpreendimento processoEmpreendimento = iterator.next();
            if (processoEmpreendimento.getEmpreendimento().getId().equals(model.getId())) {
                iterator.remove();
            }
        }

        return processosVinculado;
    }

}
