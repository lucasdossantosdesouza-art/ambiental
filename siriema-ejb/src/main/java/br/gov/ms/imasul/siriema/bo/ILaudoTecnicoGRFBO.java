package br.gov.ms.imasul.siriema.bo;

import br.gov.ms.imasul.siriema.domain.SituacaoLaudoTecnicoGRF;
import br.gov.ms.imasul.siriema.entity.ExploracaoVegetal;
import br.gov.ms.imasul.siriema.entity.LaudoTecnicoGRF;
import br.gov.ms.imasul.siriema.entity.SupressaoVegetal;
import br.gov.ms.imasul.siriema.wrapper.LaudoTecnicoGRFWrapper;
import br.gov.ms.sgi.crud.bo.IBaseBO;
import br.gov.ms.sgi.crud.exception.SGIException;

import javax.ejb.Local;
import java.util.EnumSet;
import java.util.List;

@Local
public interface ILaudoTecnicoGRFBO extends IBaseBO<LaudoTecnicoGRF> {

    void evictCache(Object primaryKey) throws SGIException ;
    SupressaoVegetal buscaFormacaoVegetal(Integer processoID);
    ExploracaoVegetal buscaFormacaoVegetalExploracao(Integer processoID);
    Integer maxNumero();
    List<LaudoTecnicoGRF> buscarLaudosPorProcesso(Integer processoID);
    void evictLaudoTecnicoCache(LaudoTecnicoGRF model);

    String gerarNumeroLaudo();

    void deletaRelatoriosFotograficos(LaudoTecnicoGRF model);
    void deletaDocumentosSatelite(LaudoTecnicoGRF model);

    LaudoTecnicoGRFWrapper setarDadosLaudoTecnico(Integer idLaudo);

    double obterVolumetriaMaterialLenhoso(LaudoTecnicoGRF model);

    String obterFitofisonomia(LaudoTecnicoGRF model);

    List<LaudoTecnicoGRF> buscarLaudosPorProcessoESituacoes(Integer processoID,
                                                            EnumSet<SituacaoLaudoTecnicoGRF> situacoes);

    byte[] obterZipLaudosDoProcesso(Integer processoID);
}