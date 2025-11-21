package br.gov.ms.imasul.siriema.integracao.wrapper;


public class EnderecoCorrespondenciaWrapper extends EnderecoSuperClassWrapper{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public EnderecoCorrespondenciaWrapper(String logradouro, String numero,
			String complemento, String bairro, String cep,
			Integer codigoMunicipio) {
		super(logradouro, complemento, cep, codigoMunicipio);
	}

	public EnderecoCorrespondenciaWrapper() {
		super();
	}
}
