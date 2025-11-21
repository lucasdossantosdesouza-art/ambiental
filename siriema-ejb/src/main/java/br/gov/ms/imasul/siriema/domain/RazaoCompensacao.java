
package br.gov.ms.imasul.siriema.domain;

/**
 * Enum que representa qual a razão do movimento
 */
public enum RazaoCompensacao {
/*0*/	PROCESSAMENTO("Processamento"),
/*1*/	PEDIDO("Pedido"),
/*2*/	DOACAO("Doacao"),
/*3*/	VENCIMENTO("Vencimento");

	RazaoCompensacao(String valor) {
		this.valor = valor;
	}

	/**
	 * 
	 */
	private final String valor;

	private final String TITULO_PENDENCIA_PEDIDO = "Apresentação da Solicitação de Compensação de Reserva Legal";
	private final String TITULO_PENDENCIA_DOACAO = "Apresentação do Termo de Compromisso de Instituição de Cotas de Reserva Ambiental Estadual";

	/**
	 * 
	 */
	public String getValor() {
		return valor;
	}

	public String getTituloPendenciaDocumentalTCRAEByRazaoCompensacao(RazaoCompensacao razaoCompensacao) {
		switch(razaoCompensacao){
			case PEDIDO:
				return TITULO_PENDENCIA_PEDIDO;
			case DOACAO:
				return TITULO_PENDENCIA_DOACAO;
			default : return "NÃO APLICADO";
		}
	}

	public String getDescricaoPendenciaDocumentalTCRAEByRazaoCompensacao(RazaoCompensacao razaoCompensacao) {
		switch(razaoCompensacao){
			case PEDIDO:
				return "A análise técnica desse CAR está condicionada a apresentação da " +
						"Solicitação de Compensação de Reserva Legal " +
						"devidamente assinada, com reconhecimento em cartório. " +
						"Baixe e insira a solicitação na tela \"Compensações\".";
			case DOACAO:
				return "A análise técnica desse CAR está condicionada a apresentação do " +
						"Termo de Compromisso de Instituição de Título de Cotas de Reserva " +
						"Ambiental Estadual devidamente assinado, com reconhecimento em cartório. " +
						"Baixe e insira o termo no módulo Título de Cotas de Reserva Ambiental " +
						"Estadual, na tela \"Documentação\".";
			default : return "NÃO APLICADO";
		}
	}

	public String getDescricaoPendenciaDocumentalTCRAEComPrazoByRazaoCompensacao(RazaoCompensacao razaoCompensacao) {
		switch(razaoCompensacao){
			case PEDIDO:
				return "Pendência gerada automaticamente pelo sistema. A validade do seu " +
						"Termo de Compensação de Reserva Legal está condicionada a apresentação do  termo " +
						"assinado (com firma reconhecida), e à apresentação da matrícula do imóvel atualizada, com a devida " +
						"averbação. Os documentos devem ser inseridos na tela \"Compensações\" do CAR. Em caso de não atendimento " +
						"do prazo, as compensações serão canceladas.";
			case DOACAO:
				return "Pendência gerada automaticamente pelo sistema. A validade do seu Título de Cotas de Reserva Ambiental " +
						"Estadual está condicionada a apresentação do título assinado (com firma reconhecida), e à apresentação " +
						"da matrícula do imóvel atualizada, com a devida averbação. Os documentos devem ser inseridos  no módulo " +
						"Título de Cotas de Reserva Ambiental Estadual, na tela \"Documentação\". Em caso de não atendimento do " +
						"prazo, o TCRAE e todas as transações vinculadas a ele serão cancelados.";
			default : return "NÃO APLICADO";
		}
	}

	public boolean isPedidoByTituloPendencia(String tituloPendencia) {
		return TITULO_PENDENCIA_PEDIDO.equals(tituloPendencia);
	}

	public boolean isDoacaoByTituloPendencia(String tituloPendencia) {
		return TITULO_PENDENCIA_DOACAO.equals(tituloPendencia);
	}

}