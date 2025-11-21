package br.gov.ms.imasul.siriema.wrapper;

public class RespostaConsultaWrapper {

    private Integer classe;
    private String erro;

    public RespostaConsultaWrapper(Integer classe, String erro) {
        this.classe = classe;
        this.erro = erro;
    }

    public RespostaConsultaWrapper() {
    }



    public Integer getClasse() {
        return classe;
    }

    public void setClasse(Integer classe) {
        this.classe = classe;
    }

    public String getErro() {
        return erro;
    }

    public void setErro(String erro) {
        this.erro = erro;
    }
}
