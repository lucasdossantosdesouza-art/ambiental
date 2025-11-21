package br.gov.ms.imasul.siriema.bo;

import br.gov.ms.imasul.siriema.domain.ClasseAreaImovel;
import br.gov.ms.imasul.siriema.domain.Wrapper.AreaImovelLicenciamentoWrapper;
import br.gov.ms.imasul.siriema.entity.AreaImovelLicenciamento;
import br.gov.ms.imasul.siriema.entity.Imovel;
import br.gov.ms.sgi.crud.bo.BaseBO;
import org.apache.commons.collections.CollectionUtils;

import javax.ejb.LocalBean;
import javax.ejb.Stateless;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Stateless
@LocalBean
public class AreaImovelLicenciamentoBO extends BaseBO<AreaImovelLicenciamento> {

    public Map<ClasseAreaImovel,AreaImovelLicenciamento> convertListAreaImovelLicenciamentoByImovelToMapClasseAndAreaImovelLicenciamento(Imovel imovel){
        Map<ClasseAreaImovel, AreaImovelLicenciamento> feicoes = new HashMap<ClasseAreaImovel, AreaImovelLicenciamento>();

        for (AreaImovelLicenciamento area : imovel.getAreaImoveisLicenciamento()) {
            feicoes.put(area.getClasse(), area);
        }

        return feicoes;

    }

    public List<AreaImovelLicenciamento> convertWrapperToAreaImovelLicenciamento(List<AreaImovelLicenciamentoWrapper> areaImovelLicenciamentoWrappers) {
        List<AreaImovelLicenciamento> areasImovelLicenciamento = new ArrayList<AreaImovelLicenciamento>();
        AreaImovelLicenciamento areaImovelLicenciamento = null;

        if (CollectionUtils.isNotEmpty(areaImovelLicenciamentoWrappers)) {
            for (AreaImovelLicenciamentoWrapper areaImovelLicenciamentoWrapper : areaImovelLicenciamentoWrappers) {
                areaImovelLicenciamento = new AreaImovelLicenciamento();
                areaImovelLicenciamento.setId(areaImovelLicenciamento.getId());
                areaImovelLicenciamento.setImovelLicenciamento(areaImovelLicenciamento.getImovelLicenciamento());
                areaImovelLicenciamento.setGeometry(areaImovelLicenciamento.getGeometry());
                areaImovelLicenciamento.setCl(areaImovelLicenciamento.getClasse().getCodigo());
                areaImovelLicenciamento.setProjecao(areaImovelLicenciamento.getProjecao());
                areasImovelLicenciamento.add(areaImovelLicenciamento);
            }
        }
        return areasImovelLicenciamento;


    }

}
