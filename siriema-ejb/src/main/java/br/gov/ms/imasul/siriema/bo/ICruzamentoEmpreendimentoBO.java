package br.gov.ms.imasul.siriema.bo;

import br.gov.ms.imasul.siriema.entity.CruzamentoEmpreendimento;
import br.gov.ms.sgi.crud.bo.IBaseBO;
import br.gov.ms.sgi.crud.exception.SGIException;

import javax.ejb.Local;
import java.util.List;

@Local
public interface ICruzamentoEmpreendimentoBO extends IBaseBO<CruzamentoEmpreendimento> {

    void salvar(List<CruzamentoEmpreendimento> cruzamentosEmpreendimento,Integer emp) throws SGIException;

    List<CruzamentoEmpreendimento> processaCruzamentosEmpreendimentos(Integer idCar, Integer idImovel, String geom,
                                                                       Integer projecao, Integer idEmpreendimento)
            throws Exception;
    void geraCruzamentoZAS(String geom, Integer projecao, Integer idEmpreendimento, List<CruzamentoEmpreendimento> cruzamentoEmpreendimentos) throws Exception;

    void geraCruzamentoBioma(String geom, Integer projecao, Integer idEmpreendimento, List<CruzamentoEmpreendimento> cruzamentoEmpreendimentos) throws Exception;

    void geraCruzamentoBiomaMataAtlantica(String geom, Integer projecao, Integer idEmpreendimento, List<CruzamentoEmpreendimento> cruzamentoEmpreendimentos) throws Exception;

    void geraCruzamentoRioTaquari(String geom, Integer projecao, Integer idEmpreendimento, List<CruzamentoEmpreendimento> cruzamentoEmpreendimentos) throws Exception;

    void geraCruzamentoBaciaPrataFormoso(String geom, Integer projecao, Integer idEmpreendimento, List<CruzamentoEmpreendimento> cruzamentoEmpreendimentos) throws Exception;

    void geraCruzamentoUCS(String geom, Integer projecao, Integer idEmpreendimento, List<CruzamentoEmpreendimento> cruzamentoEmpreendimentos) throws Exception;

    void geraCruzamentoTerrasIndigenas(String geom, Integer projecao, Integer idEmpreendimento, List<CruzamentoEmpreendimento> cruzamentoEmpreendimentos) throws Exception;

    void geraCruzamentoEmpreendimentoCarImovel(String geom, Integer projecao, Integer idEmpreendimento, List<CruzamentoEmpreendimento> cruzamentoEmpreendimentos,
                                               Integer idCar, Integer idImovel) throws Exception;

    void geraCruzamentoAreaUsoRestrito(String geom, Integer projecao, Integer idEmpreendimento, List<CruzamentoEmpreendimento> cruzamentoEmpreendimentos) throws Exception;

    void geraCruzamentoAreaEmbargada(String geom, Integer projecao, Integer idEmpreendimento, List<CruzamentoEmpreendimento> cruzamentoEmpreendimentos) throws Exception;

    void geraCruzamentoZasDoisKm(String geom, Integer projecao, Integer idEmpreendimento, List<CruzamentoEmpreendimento> cruzamentoEmpreendimentos) throws Exception;

    void geraCruzamentoZasTresKm(String geom, Integer projecao, Integer idEmpreendimento, List<CruzamentoEmpreendimento> cruzamentoEmpreendimentos) throws Exception;

    void geraCruzamentoAreaUsoRestritoPantanal(String geom, Integer projecao, Integer idEmpreendimento, List<CruzamentoEmpreendimento> cruzamentoEmpreendimentos) throws Exception;

    void geraCruzamentoSitioArqueologicoMsIphan(String geom, Integer projecao, Integer idEmpreendimento, List<CruzamentoEmpreendimento> cruzamentoEmpreendimentos) throws Exception;

    List<CruzamentoEmpreendimento> buscarCruzamentos(Integer emp);
}
