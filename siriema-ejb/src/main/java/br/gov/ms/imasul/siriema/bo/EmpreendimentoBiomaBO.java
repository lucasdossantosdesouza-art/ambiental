package br.gov.ms.imasul.siriema.bo;

import br.gov.ms.imasul.siriema.entity.Bioma;
import br.gov.ms.sgi.crud.bo.BaseNonEjbBO;

public class EmpreendimentoBiomaBO extends BaseNonEjbBO<Bioma>{

    private Bioma pantanal;

    private Bioma cerrado;

    private Bioma mataAtlantica;

    public Bioma getBiomaPantanal(){
        if(pantanal == null){
            pantanal = (Bioma) dao.runNamedQuery("Bioma.getPantanal").getSingleResult();
        }
        return pantanal;
    }

    public Bioma getBiomaCerrado(){
        if(cerrado == null){
            cerrado = (Bioma) dao.runNamedQuery("Bioma.getCerrado").getSingleResult();
        }
        return cerrado;
    }

    public Bioma getBiomaMataAtlantica(){
        if(mataAtlantica == null){
            mataAtlantica = (Bioma) dao.runNamedQuery("Bioma.getMataAtlantica").getSingleResult();
        }
        return mataAtlantica;
    }

}
