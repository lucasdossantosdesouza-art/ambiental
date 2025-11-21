package br.gov.ms.imasul.siriema.repository;


import br.gov.ms.imasul.siriema.entity.TipoEmpreendimento;
import br.gov.ms.sgi.crud.exception.SGIErrorException;
import br.gov.ms.sgi.crud.repository.BaseRepository;

import java.util.List;

public class TipoEmpreendimentoRepository extends BaseRepository {

    public List<TipoEmpreendimento> findTiposEmpreendimentoAtivo() {
        try {
            return this.<TipoEmpreendimento>runNamedQuery("TipoEmpreendimento.findAllAtivos")
                    .getResultList();

        } catch (Exception e) {
            logger.error(e);
            throw new SGIErrorException(e.getMessage());
        }

    }

    public TipoEmpreendimento findTipoEmpreendimento(String tipo) {
        try {
            return (TipoEmpreendimento) runNamedQuery("TipoEmpreendimento.findByTipo").
                    setParam( "item",tipo )
                    .getSingleResult();

        } catch (Exception e) {
            logger.error(e);
            throw new SGIErrorException(e.getMessage());
        }
    }


}
