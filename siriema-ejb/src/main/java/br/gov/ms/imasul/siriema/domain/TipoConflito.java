package br.gov.ms.imasul.siriema.domain;

public enum TipoConflito {

    CERTIFICADO_COM_CERTIFICADO(0, "CERTIFICADO COM CERTIFICADO"), 
    NAO_CERTIFICADO_COM_CERTIFICADO(1, "NAO CERTIFICADO COM CERTIFICADO"), 
    CERTIFICADO_COM_NAO_CERTIFICADO(2, "CERTIFICADO COM NAO CERTIFICADO"),
    NAO_CERTIFICADO_COM_NAO_CERTIFICADO(3, "NAO CERTIFICADO COM NAO CERTIFICADO");

    private Integer codigo;
    
    private String nome;
    
    private TipoConflito(Integer codigo, String nome) {
    	this.codigo = codigo;
    	this.nome = nome;
    }
    
    public Integer getCodigo() {
		return codigo;
	}
    
    public String getNome() {
		return nome;
	}

}
