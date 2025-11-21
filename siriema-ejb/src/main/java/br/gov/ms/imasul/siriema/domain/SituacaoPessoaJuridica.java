package br.gov.ms.imasul.siriema.domain;

public enum SituacaoPessoaJuridica {

		ATIVA (0, "Ativa"), BAIXADA (1,"Baixada"), CANCELADA (2, "Cancelada"),
		PROVISORIA (3, "Provisória"), SUSPENSA (4, "Suspensa");
	
		private Integer id;
		private String valor;
		
		private SituacaoPessoaJuridica(int id, String valor){
			this.setId(id);
			this.setValor(valor);
		}

		public Integer getId() {
			return id;
		}

		public void setId(Integer id) {
			this.id = id;
		}

		public String getValor() {
			return valor;
		}

		public void setValor(String valor) {
			this.valor = valor;
		}
}
