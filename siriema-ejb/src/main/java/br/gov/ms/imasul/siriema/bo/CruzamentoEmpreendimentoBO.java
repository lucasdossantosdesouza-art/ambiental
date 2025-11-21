package br.gov.ms.imasul.siriema.bo;

import br.gov.ms.imasul.siriema.client.*;
import br.gov.ms.imasul.siriema.domain.ClasseAreaImovel;
import br.gov.ms.imasul.siriema.entity.CruzamentoEmpreendimento;
import br.gov.ms.imasul.siriema.wrapper.EmpreendimentoWrapper;
import br.gov.ms.sgi.crud.bo.BaseBO;
import br.gov.ms.sgi.crud.exception.SGIException;

import javax.ejb.Local;
import javax.ejb.Stateless;
import java.util.ArrayList;
import java.util.List;

@Stateless(name = "CruzamentoEmpreendimentoBO")
@Local(ICruzamentoEmpreendimentoBO.class)
public class CruzamentoEmpreendimentoBO extends BaseBO<CruzamentoEmpreendimento> implements ICruzamentoEmpreendimentoBO {

    private static final long serialVersionUID = 1L;

    @Override
    public void salvar(List<CruzamentoEmpreendimento> cruzamentosEmpreendimentos, Integer emp) throws SGIException {
        List<CruzamentoEmpreendimento> cruzamentoEmpreendimentosDel = new ArrayList<>(  );

        cruzamentoEmpreendimentosDel = buscarCruzamentos( emp);
        for (CruzamentoEmpreendimento cruzamentoEmpreendimento: cruzamentoEmpreendimentosDel) {
            super.delete( cruzamentoEmpreendimento );
        }

        for (CruzamentoEmpreendimento cruzamentoEmpreendimento: cruzamentosEmpreendimentos) {
            super.save( cruzamentoEmpreendimento );
        }
        dao.flush();

    }

    @Override
    public List<CruzamentoEmpreendimento> buscarCruzamentos(Integer emp){
        return dao.<CruzamentoEmpreendimento> runNamedQuery("CruzamentoEmpreendimento.findByEmpreendimento")
                .setParam("emp", emp).getResultList();
    }

    @Override
    public List<CruzamentoEmpreendimento> processaCruzamentosEmpreendimentos(Integer idCar, Integer idImovel, String geom,
                                                                             Integer projecao, Integer idEmpreendimento)
            throws Exception{

        List<CruzamentoEmpreendimento> cruzamentoEmpreendimentos = new ArrayList<>(  );

        geraCruzamentoEmpreendimentoCarImovel( geom, projecao, idEmpreendimento, cruzamentoEmpreendimentos, idCar,idImovel );

        geraCruzamentoTerrasIndigenas( geom, projecao, idEmpreendimento, cruzamentoEmpreendimentos );

        geraCruzamentoUCS( geom, projecao, idEmpreendimento, cruzamentoEmpreendimentos );

        geraCruzamentoZAS( geom, projecao, idEmpreendimento, cruzamentoEmpreendimentos );

        geraCruzamentoRioTaquari( geom, projecao, idEmpreendimento, cruzamentoEmpreendimentos );

        geraCruzamentoBaciaPrataFormoso( geom, projecao, idEmpreendimento, cruzamentoEmpreendimentos );

        geraCruzamentoBioma( geom, projecao, idEmpreendimento, cruzamentoEmpreendimentos );

        geraCruzamentoBiomaMataAtlantica( geom, projecao, idEmpreendimento, cruzamentoEmpreendimentos );

        geraCruzamentoAreaUsoRestrito( geom, projecao, idEmpreendimento, cruzamentoEmpreendimentos );

        geraCruzamentoAreaEmbargada( geom, projecao, idEmpreendimento, cruzamentoEmpreendimentos );

        geraCruzamentoZasDoisKm( geom, projecao, idEmpreendimento, cruzamentoEmpreendimentos );

        geraCruzamentoZasTresKm( geom, projecao, idEmpreendimento, cruzamentoEmpreendimentos );

        geraCruzamentoAreaUsoRestritoPantanal( geom, projecao, idEmpreendimento, cruzamentoEmpreendimentos );

        geraCruzamentoSitioArqueologicoMsIphan( geom, projecao, idEmpreendimento, cruzamentoEmpreendimentos );

        return cruzamentoEmpreendimentos;
    }

    @Override
    public void geraCruzamentoZAS(String geom, Integer projecao, Integer idEmpreendimento,
                                  List<CruzamentoEmpreendimento> cruzamentoEmpreendimentos) throws Exception {
        List< Object[] > zas = new MicroServiceGeoZonaAmortecimentoClient().getZonaAmortecimentoSobreImovelEmpreendimento(geom,  projecao);
        if(!zas.isEmpty()) {
            for (Object[] object : zas) {

                CruzamentoEmpreendimento cruzamentoEmpreendimento = new CruzamentoEmpreendimento( idEmpreendimento, null,
                        Double.parseDouble(String.valueOf(object[0]) ), Double.parseDouble( String.valueOf(object[1]) ),
                        "Zonas de Amortecimento", String.valueOf(object[2]), false,0.0000d, 0.0000d );
                cruzamentoEmpreendimentos.add( cruzamentoEmpreendimento );

            }
        }else{
            CruzamentoEmpreendimento cruzamentoEmpreendimento = new CruzamentoEmpreendimento( idEmpreendimento, null,
                    0.0000d, 0.0000d,
                    "Zonas de Amortecimento", "---", false,0.0000d, 0.0000d);
            cruzamentoEmpreendimentos.add( cruzamentoEmpreendimento );
        }
    }

    @Override
    public void geraCruzamentoBaciaPrataFormoso(String geom, Integer projecao, Integer idEmpreendimento,
                                                List<CruzamentoEmpreendimento> cruzamentoEmpreendimentos) throws Exception {
        List< Object[] > prataFormoso = new MicroServiceGeoBaciaPrataFormosoClient().getBaciaPrataFormosoSobreImovelEmpreendimento(geom,  projecao);

        /*
            PBI #3062
            Decreto estadual retirado da descricaoArea - "Área de Uso Restrito - Decreto Normativo 15.661 de 04 de maio de 2021"
         */
        if(!prataFormoso.isEmpty()) {
            for (Object[] object : prataFormoso) {

                CruzamentoEmpreendimento cruzamentoEmpreendimento = new CruzamentoEmpreendimento( idEmpreendimento, null,
                        Double.parseDouble(String.valueOf(object[0]) ), Double.parseDouble( String.valueOf(object[1]) ),
                        "Área de Uso Restrito", String.valueOf(object[2]), false,0.0000d, 0.0000d );
                cruzamentoEmpreendimentos.add( cruzamentoEmpreendimento );

            }
        }else{
            CruzamentoEmpreendimento cruzamentoEmpreendimento = new CruzamentoEmpreendimento( idEmpreendimento, null,
                    0.0000d, 0.0000d,
                    "Área de Uso Restrito", "---", false,0.0000d, 0.0000d);
            cruzamentoEmpreendimentos.add( cruzamentoEmpreendimento );
        }

    }

    @Override
    public void geraCruzamentoRioTaquari(String geom, Integer projecao, Integer idEmpreendimento,
                                         List<CruzamentoEmpreendimento> cruzamentoEmpreendimentos) throws Exception {
        List< Object[] > rioTaquari = new MicroServiceGeoRioTaquariClient().getRioTaquariSobreImovelEmpreendimento(geom,  projecao);
        if(!rioTaquari.isEmpty() ) {
            for (Object[] object : rioTaquari) {

                CruzamentoEmpreendimento cruzamentoEmpreendimento = new CruzamentoEmpreendimento( idEmpreendimento, null,
                        Double.parseDouble(String.valueOf(object[0] == null ? 0.0000d : object[0])), Double.parseDouble( String.valueOf(object[1] == null ? 0.0000d : object[1]) ),
                        "Área do Entorno do Rio Taquari 0-3 km", "", false,0.0000d, 0.0000d );
                cruzamentoEmpreendimentos.add( cruzamentoEmpreendimento );

            }
        }else{
            CruzamentoEmpreendimento cruzamentoEmpreendimento = new CruzamentoEmpreendimento( idEmpreendimento, null,
                    0.0000d, 0.0000d,
                    "Área do Entorno do Rio Taquari 0-3 km", "---", false,0.0000d, 0.0000d);
            cruzamentoEmpreendimentos.add( cruzamentoEmpreendimento );
        }
    }

    @Override
    public void geraCruzamentoUCS(String geom, Integer projecao, Integer idEmpreendimento, List<CruzamentoEmpreendimento>
            cruzamentoEmpreendimentos) throws Exception {
        List<Object[]> ucs = new MicroServiceGeoUnidadeConservacaoClient().findSobreposicaoUCComImovelEmprendimento(geom,  projecao);
        if(!ucs.isEmpty()) {
            for (Object[] object : ucs) {

                CruzamentoEmpreendimento cruzamentoEmpreendimento = new CruzamentoEmpreendimento( idEmpreendimento,
                        null, Double.parseDouble( String.valueOf(object[0] == null ? 0.0000d : object[0]) ),
                        Double.parseDouble( String.valueOf(object[1] == null ? 0.0000d : object[1]) ),
                        "Unidades de Conservação", String.valueOf(object[2]), false, 0.0000d, 0.0000d );
                cruzamentoEmpreendimentos.add( cruzamentoEmpreendimento );

            }
        }else{
            CruzamentoEmpreendimento cruzamentoEmpreendimento = new CruzamentoEmpreendimento( idEmpreendimento,
                    null, 0.0000d, 0.0000d,
                    "Unidades de Conservação", "---", false, 0.0000d, 0.0000d );
            cruzamentoEmpreendimentos.add( cruzamentoEmpreendimento );
        }
    }

    @Override
    public void geraCruzamentoTerrasIndigenas(String geom, Integer projecao, Integer idEmpreendimento, List<CruzamentoEmpreendimento>
            cruzamentoEmpreendimentos) throws Exception {
        List<Object[]> indigenas = new MicroServiceGeoIndigenaClient().getTerrasIndigenasSobreImovelEmpreendimento(geom,  projecao);

        if(!indigenas.isEmpty()) {
            for (Object[] object : indigenas) {
                CruzamentoEmpreendimento cruzamentoEmpreendimento = new CruzamentoEmpreendimento( idEmpreendimento, null,
                        Double.parseDouble( String.valueOf(object[0]) ), Double.parseDouble( String.valueOf(object[1]) ),
                        "Terras Indígenas", String.valueOf(object[2]), false, 0.0000d, 0.0000d );
                cruzamentoEmpreendimentos.add( cruzamentoEmpreendimento );
            }
        }else{
            CruzamentoEmpreendimento cruzamentoEmpreendimento = new CruzamentoEmpreendimento( idEmpreendimento, null,
                    0.0000d, 0.0000d,
                    "Terras Indígenas", "---", false, 0.0000d, 0.0000d );
            cruzamentoEmpreendimentos.add( cruzamentoEmpreendimento );
        }
    }

    @Override
    public void geraCruzamentoEmpreendimentoCarImovel(String geom, Integer projecao, Integer idEmpreendimento,
                                                      List<CruzamentoEmpreendimento> cruzamentoEmpreendimentos,
                                                      Integer idCar, Integer idImovel) throws Exception {

        EmpreendimentoWrapper wrapper = new EmpreendimentoWrapper();
        wrapper.setGeometry( geom );
        wrapper.setProjecao( projecao );
        if(idCar != null) {
            wrapper.setIdCar( idCar );
            List<EmpreendimentoWrapper> empreendimentoWrappers = new MicroServiceGeoCarAreaImovelClient().
                    verificaSobreposicaoCarEmpreendimento( wrapper );

            for (EmpreendimentoWrapper empreendimentoWrapper : empreendimentoWrappers) {

                ClasseAreaImovel classeAreaImovel = ClasseAreaImovel.findByCodigo( empreendimentoWrapper.getCarAreaImovel().getClasse().getClasse() );

                CruzamentoEmpreendimento cruzamentoEmpreendimento = new CruzamentoEmpreendimento( idEmpreendimento,
                        classeAreaImovel, empreendimentoWrapper.getAreaConflito() == null ? 0.00d : empreendimentoWrapper.getAreaConflito(),
                        empreendimentoWrapper.getPorcentagemAreaConflito() == null ? 0.00d : empreendimentoWrapper.getPorcentagemAreaConflito(),
                        classeAreaImovel.getValor(),
                        empreendimentoWrapper.getCarAreaImovel().getClasse().getConstante(),
                        empreendimentoWrapper.getImpeditivoLicenciamento(),
                        empreendimentoWrapper.getAreaConflitoAUC(), empreendimentoWrapper.getPorcentagemAreaConflitoAUC() );
                cruzamentoEmpreendimentos.add( cruzamentoEmpreendimento );
            }
        }else {
            wrapper.setIdImovel( idImovel );
            List<EmpreendimentoWrapper> empreendimentoWrappers = new MicroServiceGeoAreaImovelLicenciamentoClient().
                    verificaSobreposicaoImovelEmpreendimento( wrapper );

            for (EmpreendimentoWrapper empreendimentoWrapper : empreendimentoWrappers) {

                ClasseAreaImovel classeAreaImovel = ClasseAreaImovel.findByCodigo( empreendimentoWrapper.getAreaImovelLicenciamento().getClasse() );

                CruzamentoEmpreendimento cruzamentoEmpreendimento = new CruzamentoEmpreendimento(
                        idEmpreendimento, classeAreaImovel, empreendimentoWrapper.getAreaConflito() == null ? 0.00d : empreendimentoWrapper.getAreaConflito(),
                        empreendimentoWrapper.getPorcentagemAreaConflito() == null ? 0.00d : empreendimentoWrapper.getPorcentagemAreaConflito(),
                        classeAreaImovel.getValor(),
                        classeAreaImovel.getDescricao(), empreendimentoWrapper.getImpeditivoLicenciamento(),
                        empreendimentoWrapper.getAreaConflitoAUC(), empreendimentoWrapper.getPorcentagemAreaConflitoAUC() );
                cruzamentoEmpreendimentos.add( cruzamentoEmpreendimento );
            }
        }
    }

    @Override
    public void geraCruzamentoBioma(String geom, Integer projecao, Integer idEmpreendimento,
                                    List<CruzamentoEmpreendimento> cruzamentoEmpreendimentos) throws Exception {
        List<Object[]> biomas = new MicroServiceGeoBiomaClient().getBiomaSobreEmpreendimento(geom,  projecao);

        if(!biomas.isEmpty()) {
            for (Object[] object : biomas) {
                CruzamentoEmpreendimento cruzamentoEmpreendimento = new CruzamentoEmpreendimento( idEmpreendimento, null,
                        Double.parseDouble( String.valueOf(object[0]) ), Double.parseDouble( String.valueOf(object[1]) ),
                        "Biomas", String.valueOf(object[2]), false, 0.0000d, 0.0000d );
                cruzamentoEmpreendimentos.add( cruzamentoEmpreendimento );
            }
        }else{
            CruzamentoEmpreendimento cruzamentoEmpreendimento = new CruzamentoEmpreendimento( idEmpreendimento, null,
                    0.0000d, 0.0000d,
                    "Biomas", "---", false, 0.0000d, 0.0000d );
            cruzamentoEmpreendimentos.add( cruzamentoEmpreendimento );
        }
    }

    @Override
    public void geraCruzamentoBiomaMataAtlantica(String geom, Integer projecao, Integer idEmpreendimento,
                                                 List<CruzamentoEmpreendimento> cruzamentoEmpreendimentos) throws Exception {
        List<Object[]> biomas = new MicroServiceGeoBiomaClient().getBiomaMataAtlanticaSobreEmpreendimento(geom,  projecao);

        if(!biomas.isEmpty()) {
            for (Object[] object : biomas) {
                CruzamentoEmpreendimento cruzamentoEmpreendimento = new CruzamentoEmpreendimento( idEmpreendimento, null,
                        Double.parseDouble( String.valueOf(object[0]) ), Double.parseDouble( String.valueOf(object[1]) ),
                        "Bioma Mata Atlântica (Lei 11.428 de 12/2006)", "", false, 0.0000d, 0.0000d );
                cruzamentoEmpreendimentos.add( cruzamentoEmpreendimento );
            }
        }else{
            CruzamentoEmpreendimento cruzamentoEmpreendimento = new CruzamentoEmpreendimento( idEmpreendimento, null,
                    0.0000d, 0.0000d,
                    "Bioma Mata Atlântica (Lei 11.428 de 12/2006)", "---", false, 0.0000d, 0.0000d );
            cruzamentoEmpreendimentos.add( cruzamentoEmpreendimento );
        }
    }

    @Override
    public void geraCruzamentoAreaUsoRestrito(String geom, Integer projecao, Integer idEmpreendimento, List<CruzamentoEmpreendimento> cruzamentoEmpreendimentos) throws Exception {

        List<Object[]> areaUsoRestrito = new MicroServiceGeoAreaRestritaClient().getTerrasrestritasSobreImovelEmpreendimento(geom,  projecao);

        if(!areaUsoRestrito.isEmpty()) {
            for (Object[] object : areaUsoRestrito) {
                CruzamentoEmpreendimento cruzamentoEmpreendimento = new CruzamentoEmpreendimento( idEmpreendimento, null,
                        Double.parseDouble( String.valueOf(object[0]) ), Double.parseDouble( String.valueOf(object[1]) ),
                        "Uso Restrito", String.valueOf(object[2]), false, 0.0000d, 0.0000d );
                cruzamentoEmpreendimentos.add( cruzamentoEmpreendimento );
            }
        }else{
            CruzamentoEmpreendimento cruzamentoEmpreendimento = new CruzamentoEmpreendimento( idEmpreendimento, null,
                    0.0000d, 0.0000d,
                    "Uso Restrito", "---", false, 0.0000d, 0.0000d );
            cruzamentoEmpreendimentos.add( cruzamentoEmpreendimento );
        }
    }

    @Override
    public void geraCruzamentoAreaEmbargada(String geom, Integer projecao, Integer idEmpreendimento, List<CruzamentoEmpreendimento> cruzamentoEmpreendimentos) throws Exception {

        List<Object[]> areasEmbargadas = new MicroServiceGeoAreaEmbargadaClient().getAreasEmbargadasImovelEmpreendimento(geom,  projecao);

        if(!areasEmbargadas.isEmpty()) {
            for (Object[] object : areasEmbargadas) {
                CruzamentoEmpreendimento cruzamentoEmpreendimento = new CruzamentoEmpreendimento( idEmpreendimento, null,
                        Double.parseDouble( String.valueOf(object[0]) ), Double.parseDouble( String.valueOf(object[1]) ),
                        "Áreas Embargadas", String.valueOf(object[2]), false, 0.0000d, 0.0000d );
                cruzamentoEmpreendimentos.add( cruzamentoEmpreendimento );
            }
        }else{
            CruzamentoEmpreendimento cruzamentoEmpreendimento = new CruzamentoEmpreendimento( idEmpreendimento, null,
                    0.0000d, 0.0000d,
                    "Áreas Embargadas", "---", false, 0.0000d, 0.0000d );
            cruzamentoEmpreendimentos.add( cruzamentoEmpreendimento );
        }
    }

    @Override
    public void geraCruzamentoZasDoisKm(String geom, Integer projecao, Integer idEmpreendimento, List<CruzamentoEmpreendimento> cruzamentoEmpreendimentos) throws Exception {

        List<Object[]> zasDoisKm = new MicroServiceGeoZasDoisKmClient().getZasDoisKmImovelEmpreendimento(geom,  projecao);

        if(!zasDoisKm.isEmpty()) {
            for (Object[] object : zasDoisKm) {
                CruzamentoEmpreendimento cruzamentoEmpreendimento = new CruzamentoEmpreendimento( idEmpreendimento, null,
                        Double.parseDouble( String.valueOf(object[0]) ), Double.parseDouble( String.valueOf(object[1]) ),
                        "ZAs (Resol. Conama 428 0-2km)", String.valueOf(object[2]), false, 0.0000d, 0.0000d );
                cruzamentoEmpreendimentos.add( cruzamentoEmpreendimento );
            }
        }else{
            CruzamentoEmpreendimento cruzamentoEmpreendimento = new CruzamentoEmpreendimento( idEmpreendimento, null,
                    0.0000d, 0.0000d,
                    "ZAs (Resol. Conama 428 0-2km)", "---", false, 0.0000d, 0.0000d );
            cruzamentoEmpreendimentos.add( cruzamentoEmpreendimento );
        }
    }

    @Override
    public void geraCruzamentoZasTresKm(String geom, Integer projecao, Integer idEmpreendimento, List<CruzamentoEmpreendimento> cruzamentoEmpreendimentos) throws Exception {

        List<Object[]> zasTresKm = new MicroServiceGeoZasTresKmClient().getZasTresKmSobreImovelEmpreendimento(geom,  projecao);

        if(!zasTresKm.isEmpty()) {
            for (Object[] object : zasTresKm) {
                CruzamentoEmpreendimento cruzamentoEmpreendimento = new CruzamentoEmpreendimento( idEmpreendimento, null,
                        Double.parseDouble( String.valueOf(object[0]) ), Double.parseDouble( String.valueOf(object[1]) ),
                        "ZAs (Resol. Conama 428 0-3km)", String.valueOf(object[2]), false, 0.0000d, 0.0000d );
                cruzamentoEmpreendimentos.add( cruzamentoEmpreendimento );
            }
        }else{
            CruzamentoEmpreendimento cruzamentoEmpreendimento = new CruzamentoEmpreendimento( idEmpreendimento, null,
                    0.0000d, 0.0000d,
                    "ZAs (Resol. Conama 428 0-3km)", "---", false, 0.0000d, 0.0000d );
            cruzamentoEmpreendimentos.add( cruzamentoEmpreendimento );
        }
    }

    @Override
    public void geraCruzamentoAreaUsoRestritoPantanal(String geom, Integer projecao, Integer idEmpreendimento, List<CruzamentoEmpreendimento> cruzamentoEmpreendimentos) throws Exception {

        List<Object[]> areaUsoRestritoPantanal = new MicroServiceGeoPlaniciePantanalClient().getAreasRestritasPantanalImovelEmpreendimento(geom,  projecao);

        if(!areaUsoRestritoPantanal.isEmpty() && areaUsoRestritoPantanal.get(0)[0] != null) {
            for (Object[] object : areaUsoRestritoPantanal) {
                CruzamentoEmpreendimento cruzamentoEmpreendimento = new CruzamentoEmpreendimento( idEmpreendimento, null,
                        Double.parseDouble( String.valueOf(object[0]) ), Double.parseDouble( String.valueOf(object[1]) ),
                        "ÁREA DE USO RESTRITO DO PANTANAL", "", false, 0.0000d, 0.0000d );
                cruzamentoEmpreendimentos.add( cruzamentoEmpreendimento );
            }
        }else{
            CruzamentoEmpreendimento cruzamentoEmpreendimento = new CruzamentoEmpreendimento( idEmpreendimento, null,
                    0.0000d, 0.0000d,
                    "ÁREA DE USO RESTRITO DO PANTANAL", "---", false, 0.0000d, 0.0000d );
            cruzamentoEmpreendimentos.add( cruzamentoEmpreendimento );
        }
    }

    @Override
    public void geraCruzamentoSitioArqueologicoMsIphan(String geom, Integer projecao, Integer idEmpreendimento, List<CruzamentoEmpreendimento> cruzamentoEmpreendimentos) throws Exception {

        List<Object[]> sitioArqueologicoMsIphan = new MicroServiceGeoSitioArqueologicoMsIphanClient().getSitioArqueologicoMsIphanImovelEmpreendimento(geom,  projecao);

        if(!sitioArqueologicoMsIphan.isEmpty()) {
            for (Object[] object : sitioArqueologicoMsIphan) {
                CruzamentoEmpreendimento cruzamentoEmpreendimento = new CruzamentoEmpreendimento( idEmpreendimento, null,
                        Double.parseDouble( String.valueOf(object[0]) ), Double.parseDouble( String.valueOf(object[1]) ),
                        "Iphan", String.valueOf(object[2]), false, 0.0000d, 0.0000d );
                cruzamentoEmpreendimentos.add( cruzamentoEmpreendimento );
            }
        }else{
            CruzamentoEmpreendimento cruzamentoEmpreendimento = new CruzamentoEmpreendimento( idEmpreendimento, null,
                    0.0000d, 0.0000d,
                    "Iphan", "---", false, 0.0000d, 0.0000d );
            cruzamentoEmpreendimentos.add( cruzamentoEmpreendimento );
        }
    }
}
