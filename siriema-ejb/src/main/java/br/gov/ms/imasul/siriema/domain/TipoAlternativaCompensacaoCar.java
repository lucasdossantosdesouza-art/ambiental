
package br.gov.ms.imasul.siriema.domain;

/**
 * Enum que a alternativas de compensação de Reserva Legal pretendidas para sanar Déficit
 */
public enum TipoAlternativaCompensacaoCar {
	AQUISICAO_DE_COTA_DE_RESERVA_AMBIENTAL_ESTADUAL_CRAE("Cota de Reserva Ambiental Estadual - CRAE", 
			"Solicitação de utilização de Cotas de Reserva Ambiental Estadual - CRAE",
			"Pendência gerada automaticamente pelo sistema: A confirmação da "
			+ "solicitação de utilização de reserval ambiental estadual está pendente até que o"
			+ "proprietário do imóvel detentor de Título de Cotas de Reserva Ambiental Estadual - TCRAE "
			+ "e o proprietário do imóvel a ser beneficiado pela compensação, indiquem respectivamente em cada um "
			+"dos seus cadastros a quantidade de cotas a serem utilizadas, o bioma, o prazo da compensação."),
	DOACAO_DE_AREA_LOCALIZADA_EM_UNIDADE_DE_CONSERVACAO("Doação de Área localizada em Unidade de Conservação","",""),
	TITULO_DE_RESERVA_LEGAL_EM_CONDOMINIO_OU_COLETIVO("Reserva Legal em Condomínio ou Coletiva",
			"Transação de Reserva Legal em Condomínio ou Coletiva",
			"Pendência gerada automaticamente pelo sistema: A confirmação da "
			+ "transação de Reserva Legal em Condomínio ou Coletiva está pendente até que "
			+ "doador e beneficiário indiquem um ao outro com seus respectivos papéis e/ou "
			+ "as quantidades de áreas informadas sejam as mesmas.");
	
	 

	private TipoAlternativaCompensacaoCar(String valor, String tituloPendencia,
			String descricaoPendencia) {
		this.valor = valor;
		this.tituloPendencia = tituloPendencia;
		this.descricaoPendencia = descricaoPendencia;
	}

	/**
	 * 
	 */
	private final String valor;
	
	private final String tituloPendencia;
	
	private final String descricaoPendencia;

	public String getTituloPendencia() {
		return tituloPendencia;
	}

	public String getDescricaoPendencia() {
		return descricaoPendencia;
	}

	/**
	 * 
	 */
	public String getValor() {
		return valor;
	}

	public TipoPendenciaProcessoAdministrativo getTipoPendencia() {
		switch (this) {
		case DOACAO_DE_AREA_LOCALIZADA_EM_UNIDADE_DE_CONSERVACAO:
			return null;
		case TITULO_DE_RESERVA_LEGAL_EM_CONDOMINIO_OU_COLETIVO:
			return TipoPendenciaProcessoAdministrativo.TRANSACAO_TCRLC;
		default:
			return null;
		}
	}

	public String getValorName() {
		switch (this) {
			case AQUISICAO_DE_COTA_DE_RESERVA_AMBIENTAL_ESTADUAL_CRAE:
				return "AQUISIÇÃO DE COTA DE RESERVA AMBIENTAL ESTADUAL CRAE";
			case DOACAO_DE_AREA_LOCALIZADA_EM_UNIDADE_DE_CONSERVACAO:
				return "DOAÇÃO DE ÁREA LOCALIZADA EM UNIDADE DE CONSERVAÇÃO";
			case TITULO_DE_RESERVA_LEGAL_EM_CONDOMINIO_OU_COLETIVO:
				return "RESERVA LEGAL EM CONDOMÍNIO OU COLETIVA";
			default:
				return null;
		}
	}
}
		