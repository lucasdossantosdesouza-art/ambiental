package br.gov.ms.imasul.siriema.integracao.wrapper;


public class EnderecoDeclaranteWrapper extends EnderecoSuperClassWrapper{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public EnderecoDeclaranteWrapper(String logradouro, String numero,
			String complemento, String bairro, String cep,
			Integer codigoMunicipio) {
		super(logradouro, complemento, cep, codigoMunicipio);
	}
}
