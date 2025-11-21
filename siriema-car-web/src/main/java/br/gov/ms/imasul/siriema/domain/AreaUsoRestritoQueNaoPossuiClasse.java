package br.gov.ms.imasul.siriema.domain;

public enum AreaUsoRestritoQueNaoPossuiClasse {

    AREA_DE_USO_RESTRITO_DA_PLANICE_INUNDAVEL_DO_PANTANAL_EM_FRAGMENTO_DE_MATA_ATLANTICA("Área de Uso Restrito da Planície Inundável do Pantanal em fragmento de Mata Atlântica");

    String descricao;

    AreaUsoRestritoQueNaoPossuiClasse(String descricao){
        this.descricao = descricao;
    }

    public String getDescricao(){
        return descricao;
    }

}
