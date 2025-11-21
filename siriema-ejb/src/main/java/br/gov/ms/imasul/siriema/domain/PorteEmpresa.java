package br.gov.ms.imasul.siriema.domain;

public enum PorteEmpresa {
	
	   MICROEMPRESA_ME(0, "Microempresa (ME)"),
	   MICROEMPREENDEDORINDIVIDUAL_MEI(1, "Microempreendedor Individual (MEI)"),
	   EMPRESADEPEQUENOPORTE_EPP(2,"Empresa de Pequeno Porte (EPP)"),
	   DEMAIS(3,"Demais"),
	   EMPRESADEMEDIOPORTE(4,"Empresa de Médio Porte"),
	   EMPRESADEGRANDEPORTE(5, "Empresa de Grande Porte");
	   
	   private PorteEmpresa(Integer id, String valor) {
			this.id = id;
			this.valor = valor;
		}

		private final Integer id;
		
		/**
		 * 
		 */
		private final String valor;

		/**
		 * 
		 */
		public String getValor() {
			return valor;
		}

		/**
		 * @return the id
		 */
		public Integer getId() {
			return id;
		}
}