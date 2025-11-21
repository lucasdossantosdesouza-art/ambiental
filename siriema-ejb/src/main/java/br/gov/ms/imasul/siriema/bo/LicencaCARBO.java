package br.gov.ms.imasul.siriema.bo;

import br.gov.ms.imasul.siriema.domain.ClasseAreaImovel;
import br.gov.ms.imasul.siriema.entity.CAR;
import br.gov.ms.imasul.siriema.entity.Licenca;
import br.gov.ms.imasul.siriema.entity.LicencaCAR;
import br.gov.ms.sgi.crud.bo.BaseNonEjbBO;
import br.gov.ms.sgi.crud.exception.SGIException;

import javax.inject.Inject;
import java.util.EnumSet;
import java.util.Iterator;
import java.util.List;

public class LicencaCARBO extends BaseNonEjbBO<LicencaCAR> {

    private static final long serialVersionUID = 1L;

    @Inject
    LicencaDadosCartoraisBO licencaDadosCartoraisBO;

    public LicencaCARBO() {
    }

    public void versiona(Licenca licenca){
        removeAllByLicenca(licenca.getId());
        saveAllByLicenca(licenca);
    }

    private void removeAllByLicenca(Integer licencaId){
        List<LicencaCAR> licencaCARS = findAllByLicencaId(licencaId);
        removeAllLicencaDadosCartoraisByLicencaCARList(licencaCARS);
        dao.deleteFromList(licencaCARS);
    }

    private void removeAllLicencaDadosCartoraisByLicencaCARList(List<LicencaCAR> licencaCARS){
        Iterator iteratorLicencaCAR = licencaCARS.iterator();
        while(iteratorLicencaCAR.hasNext()){
            LicencaCAR licencaCAR = (LicencaCAR) iteratorLicencaCAR.next();
            licencaDadosCartoraisBO.removeAllByLicencaCAR(licencaCAR.getId());
        }
    }

    private void saveAllByLicenca(Licenca licenca){
        LicencaCAR licencaCAR = new LicencaCAR(licenca);

        licencaCAR.setImovelAreaTotalReservaLegal( getSomaAreaByCarEClasse(licenca.getProcesso().getEmpreendimento().getCar(),
                EnumSet.of(ClasseAreaImovel.RESERVA_LEGAL_PROPOSTA, //140
                        ClasseAreaImovel.RESERVA_LEGAL_A_RECOMPOR,            //141
                        ClasseAreaImovel.RESERVA_LEGAL_AVERBADA//,                                  //142
//                        ClasseAreaImovel.AREA_PARA_CONSTITUICAO_DE_RESERVA_LEGAL_EM_CONDOMINIO //143
                )));

        dao.insert(licencaCAR);

        licencaDadosCartoraisBO.saveAllByLicenca(licenca, licencaCAR);
     }

    public List<LicencaCAR> findAllByLicencaId(Integer licencaId) {
        try {
            return dao.<LicencaCAR> runNamedQuery("LicencaCAR.findByLicenca")
                    .setParam("licencaId", licencaId).getResultList();
        } catch (Exception e) {
            throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
        }
    }

    public Double getSomaAreaByCarEClasse(CAR car, EnumSet<ClasseAreaImovel> setOfClasse) throws SGIException {
        try {
            Double soma = (Double) dao.getEntityManager()
                    .createNamedQuery("AreaImovel.SomaAreaByCarEClasse")
                    .setParameter("car", car)
                    .setParameter("classes", setOfClasse)
                    .getSingleResult();

            return (soma != null) ? soma : 0.0;
        } catch (Exception e) {
            throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
        }
    }


}
