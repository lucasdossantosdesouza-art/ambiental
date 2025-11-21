package br.gov.ms.imasul.siriema.bo;


import br.gov.ms.imasul.siriema.entity.Empreendimento;
import br.gov.ms.imasul.siriema.entity.TipoEmpreendimento;
import br.gov.ms.imasul.siriema.repository.TipoEmpreendimentoRepository;
import br.gov.ms.sgi.crud.bo.BaseBO;
import br.gov.ms.sgi.crud.bo.BaseNonEjbBO;

import javax.inject.Inject;
import javax.inject.Named;
import java.io.Serializable;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

@Named
public class TipoEmpreendimentoBO extends BaseNonEjbBO<TipoEmpreendimento>{

    @Inject
    TipoEmpreendimentoRepository tipoEmpreendimentoRepository;

    public List<TipoEmpreendimento> findTiposEmpreendimentoAtivo(Empreendimento empreendimento) {
        List<TipoEmpreendimento> tiposEmpreendimento = tipoEmpreendimentoRepository.findTiposEmpreendimentoAtivo();
        if (empreendimento!= null && empreendimento.getId() != null && !empreendimento.getTipoEmpreendimento().isAtivo()){
            tiposEmpreendimento.add(empreendimento.getTipoEmpreendimento());
        }
        Collections.sort(tiposEmpreendimento, new Comparator<TipoEmpreendimento>() {
            public int compare(TipoEmpreendimento o1, TipoEmpreendimento o2)
            {
                return o1.getNome().compareTo(o2.getNome());
            }
        });
        return tiposEmpreendimento;
    }

    public TipoEmpreendimento findByTipo(String tipo){
        return tipoEmpreendimentoRepository.findTipoEmpreendimento(tipo);
    }
}
