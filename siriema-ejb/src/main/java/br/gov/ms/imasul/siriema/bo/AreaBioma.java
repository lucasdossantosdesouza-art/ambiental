package br.gov.ms.imasul.siriema.bo;

import br.gov.ms.imasul.siriema.client.MicroServiceGeoCarAreaImovelClient;
import br.gov.ms.imasul.siriema.entity.AreaImovel;
import br.gov.ms.imasul.siriema.entity.Bioma;
import br.gov.ms.imasul.siriema.entity.CAR;
import br.gov.ms.imasul.siriema.entity.ImovelBioma;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Created by japsantos on 14/12/17.
 */
public class AreaBioma {

    public static Map<Bioma, Double> calculaAreaPorBiomas(AreaImovel areaImovel) throws Exception {

        Map<Bioma, Double> biomaArea = new HashMap<>();
        String biomas = "";
        Integer i = 0;

        for(ImovelBioma imovelBioma: areaImovel.getCAR().getImovel().getImovelBiomas()){
           biomas += imovelBioma.getBioma().getNome();

           if((i+1) < areaImovel.getCAR().getImovel().getImovelBiomas().size()) {
               biomas += ",";
           }

           i++;
        }

       Map<String, Double> resultCliente = new MicroServiceGeoCarAreaImovelClient().findIntersectionAreaImovelByBioma(areaImovel.getCAR().getId(),
               areaImovel.getId(),biomas);

        biomaArea = buildMapBiomaArea(resultCliente, areaImovel.getCAR());
        return biomaArea;
    }

    private static Map<Bioma, Double> buildMapBiomaArea(Map<String, Double> resultCliente, CAR car) {

        Map<Bioma, Double> biomaArea = new HashMap<Bioma, Double>();
        Map<String, Double> nomeDoBiomaComArea = resultCliente;
        List<Bioma> biomas = getBiomasByCar(car);
        for(Bioma b: biomas){
            Double area = nomeDoBiomaComArea.get(b.getNome());
            if(area != null && area > 0.0d){
                biomaArea.put(b, area);
            }
        }

        return biomaArea;
    }


    private static List<Bioma> getBiomasByCar(CAR car) {
        List<Bioma> list = new ArrayList<Bioma>();
        for(ImovelBioma ib: car.getImovel().getImovelBiomas()){
            list.add(ib.getBioma());
        }

        return list;
    }
}
