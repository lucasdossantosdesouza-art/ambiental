package br.gov.ms.imasul.siriema.domain;

import com.vividsolutions.jts.geom.Geometry;
import com.vividsolutions.jts.geom.Lineal;
import com.vividsolutions.jts.geom.Polygonal;
import com.vividsolutions.jts.geom.Puntal;

import java.util.ArrayList;
import java.util.EnumSet;
import java.util.List;

public enum ClasseAreaImovel {
	/*0 ok*/	SEM_DEFINICAO(0, "Sem Definição", null, 0.0, Geometry.class, "SEM_DEFINICAO"),
	/*1 ok*/	AREA_TOTAL_DO_IMOVEL(101, "Área Total do Imóvel", GrupoAreaImovel.AREAS_DO_IMOVEL, 0.0, Polygonal.class, "AREA_TOTAL_DO_IMOVEL"),
	/*2 ok*/	REMANESCENTE_DE_VEGETACAO_NATIVA(103, "Remanescente de vegetação nativa", GrupoAreaImovel.COBERTURA_DO_SOLO, 0.0, Polygonal.class, "REMANESCENTE_DE_VEGETACAO_NATIVA"),
	/*3 ok*/	UTILIDADE_PUBLICA(118, "Utilidade pública", GrupoAreaImovel.SERVIDAO_ADMINISTRATIVA, 0.0, Polygonal.class, "UTILIDADE_PUBLICA"),
	/*4 ok*/	RESERVATORIO_PARA_ABASTECIMENTO_OU_GERACAO_DE_ENERGIA(119, "Reservatório para abastecimento ou geração de energia", GrupoAreaImovel.SERVIDAO_ADMINISTRATIVA, 0.0, Polygonal.class, "RESERVATORIO_PARA_ABASTECIMENTO_OU_GERACAO_DE_ENERGIA"),
	/*5 ok*/	AREA_CONSOLIDADA(104, "Área consolidada", GrupoAreaImovel.COBERTURA_DO_SOLO, 0.0, Polygonal.class, "AREA_CONSOLIDADA"),

	/*6*/	AREA_DE_OCUPACAO_POR_OUTRAS_ATIVIDADES(105, "Área de Ocupação por Outras Atividades", GrupoAreaImovel.SERVIDAO_ADMINISTRATIVA, 0.0, Polygonal.class, "AREA_DE_OCUPACAO_POR_OUTRAS_ATIVIDADES"),
	/*7*/	AREA_DO_CURSO_DAGUA_NATURAL_PERENE_OU_INTERMITENTE_COM_LARGURA_INFERIOR_A_10_M(121, "Curso d'Água de até 10m", GrupoAreaImovel.APP_USO_RESTRITO, 30.0, Lineal.class, "AREA_DO_CURSO_DAGUA_NATURAL_PERENE_OU_INTERMITENTE_COM_LARGURA_INFERIOR_A_10_M", true),

	/*8 ok*/	LAGO_OU_LAGOA_NATURAL(126, "Lago ou lagoa natural", GrupoAreaImovel.APP_USO_RESTRITO, 30.0, Polygonal.class, "LAGO_OU_LAGOA_NATURAL"),
	/*9 ok*/	RESERVATORIO_ARTIFICIAL_DECORRENTE_DE_BARRAMENTO_OU_REPRESAMENTO_DE_CURSOS_DAGUA_NATURAIS(127, "Reservatório artificial decorrente de barramento ou represamento de cursos d'Água naturais", GrupoAreaImovel.APP_USO_RESTRITO, 0.0, Polygonal.class, "RESERVATORIO_ARTIFICIAL_DECORRENTE_DE_BARRAMENTO_OU_REPRESAMENTO_DE_CURSOS_DAGUA_NATURAIS"),

	/*10*/	APP_DO_RESERVATORIO_DAGUA_ARTIFICIAL_DECORRENTE_DE_BARRAMENTO_OU_REPRESAMENTO_DE_CURSOS_DAGUA_NATURAIS(135, "APP do Reservatório d'Água Artificial decorrente de Barramento ou Represamento de cursos d'Água naturais", GrupoAreaImovel.APP, 0.0, Polygonal.class, "APP_RESERVATORIO_ARTIFICIAL_DECORRENTE_BARRAMENTO"),
	/*11*/	AREA_DO_RESERVATORIO_DAGUA_ARTIFICIAL_DESTINADO_A_GERACAO_DE_ENERGIA_OU_ABASTECIMENTO_PUBLICO(128, "Área do Reservatório D\'água Artificial destinado a Geração de Energia ou Abastecimento Público", GrupoAreaImovel.SERVIDAO_ADMINISTRATIVA, 0.0, Polygonal.class, ""),
	/*12*/	APP_DO_RESERVATORIO_DAGUA_ARTIFICIAL_DESTINADO_A_GERACAO_DE_ENERGIA_OU_ABASTECIMENTO_PUBLICO(136, "APP do Reservatório d'Água Artificial destinado a Geração de Energia ou Abastecimento Público", GrupoAreaImovel.APP, 0.0, Polygonal.class, ""),

	/*13 ok*/	NASCENTE_OU_OLHO_DAGUA_PERENE(129, "Nascente ou olho d'Água perene", GrupoAreaImovel.APP_USO_RESTRITO, 50.0, Puntal.class, "NASCENTE_OU_OLHO_DAGUA_PERENE"),
	/*14 ok*/	AREA_COM_DECLIVIDADE_MAIOR_QUE_45_GRAUS(130, "Área com declividade maior que 45 graus", GrupoAreaImovel.APP_USO_RESTRITO, 0.0, Polygonal.class, "AREA_COM_DECLIVIDADE_MAIOR_QUE_45_GRAUS"),
	/*15 ok*/	BORDA_DE_CHAPADA(131, "Borda de chapada", GrupoAreaImovel.APP_USO_RESTRITO, 0.0, Polygonal.class, "BORDA_DE_CHAPADA"),
	/*16 ok*/	AREA_DO_TOPO_DE_MORRO(132, "Área de Topo de Morro", GrupoAreaImovel.APP_USO_RESTRITO, 0.0, Polygonal.class, "AREA_DO_TOPO_DE_MORRO"),
	/*17 ok*/	AREA_COM_ALTITUDE_SUPERIOR_A_1800M(133, "Área com altitude superior a 1.800m", GrupoAreaImovel.APP_USO_RESTRITO, 0.0, Polygonal.class, "AREA_COM_ALTITUDE_SUPERIOR_A_1800M"),
	/*18 ok*/	VEREDA(134, "Vereda", GrupoAreaImovel.APP_USO_RESTRITO, 50.0, Polygonal.class, "VEREDA"),
	/*19 ok*/	AREA_DE_USO_RESTRITO_DE_DECLIVIDADE_DE_25_A_45_GRAUS(137, "Área de uso restrito de declividade de 25 a 45 graus", GrupoAreaImovel.APP_USO_RESTRITO, 0.0, Polygonal.class, "AREA_DE_USO_RESTRITO_DE_DECLIVIDADE_DE_25_A_45_GRAUS"),

	/*20*/	AREA_DE_USO_RESTRITO_DE_PANTANAL_OU_PLANICIE_PANTANEIRA(138, "Área de Uso Restrito de Pantanal ou Planície Pantaneira", GrupoAreaImovel.SERVIDAO_ADMINISTRATIVA, 0.0, Polygonal.class, "AREA_USO_RESTRITO_PANTANEIRA"),

	/*21 ok*/	RESERVA_LEGAL_PROPOSTA(140, "Reserva legal proposta", GrupoAreaImovel.RESERVA_LEGAL, 0.0, Polygonal.class, "RESERVA_LEGAL_PROPOSTA"),
	/*22 ok*/	RESERVA_LEGAL_A_RECOMPOR(141, "Área de Reserva Legal a Recompor", GrupoAreaImovel.RESERVA_LEGAL, 0.0, Polygonal.class, ""),
	/*23 ok*/	RESERVA_LEGAL_AVERBADA(142, "Reserva legal averbada", GrupoAreaImovel.RESERVA_LEGAL, 0.0, Polygonal.class, "RESERVA_LEGAL_AVERBADA"),

	/*24*/	AREA_PARA_CONSTITUICAO_DE_RESERVA_LEGAL_EM_CONDOMINIO(143, "Área para Constituição de Reserva Legal em Condomínio", GrupoAreaImovel.SERVIDAO_ADMINISTRATIVA, 0.0, Polygonal.class, "AREA_PARA_CONSTITUICAO_DE_RESERVA_LEGAL_EM_CONDOMINIO"),
	/*25*/	AREA_PARA_CONSTITUICAO_DE_CRAE(144, "Área para Constituição de CRAE", GrupoAreaImovel.SERVIDAO_ADMINISTRATIVA, 0.0, Polygonal.class, ""),
	/*26*/	AREA_DE_RESERVA_PARTICULAR_DE_PATRIMONIO_NATURAL(111, "Área de Reserva Particular de Patrimônio Natural", GrupoAreaImovel.SERVIDAO_ADMINISTRATIVA, 0.0, Polygonal.class, ""),

	/*27 ok*/	SERVIDAO_AMBIENTAL(112, "Servidão ambiental", GrupoAreaImovel.RESERVA_LEGAL, 0.0, Polygonal.class, "SERVIDAO_AMBIENTAL"),

	/*28*/	APP_DE_AREA_DO_CURSO_DAGUA_NATURAL_PERENE_OU_INTERMITENTE(28, "APP de Área do Curso d'Água Natural Perene ou Intermitente", GrupoAreaImovel.APP, 0.0, Polygonal.class, ""),
	/*29*/	APP_DE_AREA_DO_LAGO_E_LAGOA_NATURAL(29, "APP de Área do Lago e Lagoa Natural", GrupoAreaImovel.APP, 0.0, Polygonal.class, "APP_DE_AREA_DO_LAGO_E_LAGOA_NATURAL"),
	/*30*/	APP_DE_AREA_DA_NASCENTE_E_OLHO_DAGUA_PERENE(30, "APP de Área da Nascente e Olho d'Água Perene", GrupoAreaImovel.APP, 0.0, Polygonal.class, "APP_DE_AREA_DA_NASCENTE_E_OLHO_DAGUA_PERENE"),
	/*31*/	APP_DE_AREA_DA_ENCOSTA_COM_DECLIVIDADE_SUPERIOR_A_45_GRAUS(31, "APP de Área da Encosta com declividade superior a 45 graus", GrupoAreaImovel.APP, 0.0, Polygonal.class, "APP_DE_AREA_DA_ENCOSTA_COM_DECLIVIDADE_SUPERIOR_A_45_GRAUS"),
	/*32*/	APP_DE_AREA_DA_BORDA_DE_TABULEIROS_E_CHAPADAS(32, "APP de Área da Borda de Tabuleiros e Chapadas", GrupoAreaImovel.APP, 0.0, Polygonal.class, "APP_DE_AREA_DA_BORDA_DE_TABULEIROS_E_CHAPADAS"),
	/*33*/	APP_DE_AREA_DO_TOPO_DE_MORRO(33, "APP de Área do Topo de Morro", GrupoAreaImovel.APP, 0.0, Polygonal.class, "APP_DE_AREA_DO_TOPO_DE_MORRO"),
	/*34*/	APP_DE_AREA_SUPERIOR_A_1800_METROS(34, "APP de Área superior a 1.800 metros", GrupoAreaImovel.APP, 0.0, Polygonal.class, "APP_DE_AREA_SUPERIOR_A_1800_METROS"),
	/*35*/	APP_DE_AREA_DA_VEREDA(35, "APP de Área da Vereda", GrupoAreaImovel.APP, 0.0, Polygonal.class, "APP_DE_AREA_DA_VEREDA"),

	/*36 ok*/	CURSO_DAGUA_DE_10_A_50M(122, "Curso d'Água de 10 a 50m", GrupoAreaImovel.APP_USO_RESTRITO, 50.0, Polygonal.class, "CURSO_DAGUA_DE_10_A_50M", true),
	/*37 ok*/	CURSO_DAGUA_DE_50_A_200M(123, "Curso d'Água de 50 a 200m", GrupoAreaImovel.APP_USO_RESTRITO, 100.0, Polygonal.class, "CURSO_DAGUA_DE_50_A_200M", true),
	/*38 ok*/	CURSO_DAGUA_DE_200_A_600M(124, "Curso d'Água de 200 a 600m", GrupoAreaImovel.APP_USO_RESTRITO, 200.0, Polygonal.class, "CURSO_DAGUA_DE_200_A_600M", true),
	/*39 ok*/	CURSO_DAGUA_ACIMA_DE_600M(125, "Curso d'Água acima de 600m", GrupoAreaImovel.APP_USO_RESTRITO, 500.0, Polygonal.class, "CURSO_DAGUA_ACIMA_DE_600M", true),
	/*40 ok*/	AREA_DE_POUSIO(113, "Área de Pousio", GrupoAreaImovel.COBERTURA_DO_SOLO, 0.0, Polygonal.class, "AREA_DE_POUSIO"),

	/*41*/	AREA_DO_CURSO_DAGUA_EFEMERO(120, "Área do Curso D\'água Efêmero", GrupoAreaImovel.SERVIDAO_ADMINISTRATIVA, 0.0, Lineal.class, ""),
	/*42*/	AREA_DE_USO_RESTRITO_COBERTA_PERIODICAMENTE_POR_AGUA_FORA_DO_PANTANAL(139, "Área de Uso Restrito Coberta Periodicamente por Água fora do Pantanal", GrupoAreaImovel.SERVIDAO_ADMINISTRATIVA, 0.0, Polygonal.class, ""),
	/*43*/	AREA_DE_ATIVIDADE_AGROSILVOPASTORIL_NO_PERIODO_DE_22_07_2008_A_28052012(106, "Área de Atividade Agrosilvopastoril no periodo de 22/07/2008 a 28/05/2012", GrupoAreaImovel.SERVIDAO_ADMINISTRATIVA, 0.0, Polygonal.class, ""),
	/*44*/	AREA_DE_ATIVIDADE_DE_MANEJO_FLORESTAL_ANTERIOR_A_28_05_2012(107, "Área de Atividade de Manejo Florestal anterior a 28/05/2012", GrupoAreaImovel.SERVIDAO_ADMINISTRATIVA, 0.0, Polygonal.class, ""),

	/*45 ok*/	AREA_DE_ATIVIDADE_DE_BAIXO_IMPACTO_INDICADA_NA_ALINEA_A_INCISO_X_ARTIGO_3_DA_LEI_12651(108, "Área de atividade de baixo impacto indicada na alinea A, inciso X, artigo 3º da Lei 12651", GrupoAreaImovel.USO_DO_SOLO_AREA_EMBARGADA, 0.0, Polygonal.class, "AREA_DE_ATIVIDADE_DE_BAIXO_IMPACTO_INDICADA_NA_ALINEA_A_INCISO_X_ARTIGO_3_DA_LEI_12651"),

	/*46*/	AREA_DE_INTERESSE_SOCIAL_INDICADA_NO_INCISO_11_DO_ART_2_DO_DECRETO_ESTADUAL_OU_EM_DELIBERACAO_CECA(109, "Área de Interesse Social indicada no inciso 11 do Art. 2º do Decreto Estadual ou em Deliberação CECA", GrupoAreaImovel.SERVIDAO_ADMINISTRATIVA, 0.0, Polygonal.class, ""),
	/*47*/	AREA_DE_UTILIDADE_PUBLICA_INDICADA_NO_INCISO_12_DO_ART_2_DO_DECRETO_ESTADUAL_OU_EM_DELIBERACAO_CECA(110, "Área de Utilidade Pública indicada no inciso 12 do Art. 2º do Decreto Estadual ou em Deliberação CECA", GrupoAreaImovel.SERVIDAO_ADMINISTRATIVA, 0.0, Polygonal.class, ""),
	/*48*/	AREA_DO_IMOVEL_CERTIFICADA_PELO_INCRA(102, "Área do Imóvel Certificada pelo INCRA", GrupoAreaImovel.SERVIDAO_ADMINISTRATIVA, 0.0, Polygonal.class, ""),
	/*49*/	AREA_DE_PASTAGEM_NATIVA(114, "Área de Pastagem Nativa", GrupoAreaImovel.SERVIDAO_ADMINISTRATIVA, 0.0, Polygonal.class, ""),

	/*50 - ok*/	SEDE_DO_IMOVEL(115, "Sede do Imóvel", GrupoAreaImovel.AREAS_DO_IMOVEL, 0.0, Puntal.class, "SEDE_DO_IMOVEL"),

	/*51*/	BENFEITORIAS_DO_IMOVEL(116, "Benfeitorias do Imóvel", GrupoAreaImovel.SERVIDAO_ADMINISTRATIVA, 0.0, Polygonal.class, "BENFEITORIAS_DO_IMOVEL"),
	/*52*/	VIAS_INTERNAS_NAO_REGISTRADAS_COMO_AREA_DE_SERVIDAO_ADMINISTRATIVA(117, "Vias Internas Não Registradas como Área de Servidão Administrativa", GrupoAreaImovel.SERVIDAO_ADMINISTRATIVA, 0.0, Geometry.class, ""),
	/*53*/  AREA_DO_PERIMETRO_DAS_MATRICULAS_INDIVIDUALIZADAS(145,"Área do Perímetro das Matrículas Individualizadas",GrupoAreaImovel.SERVIDAO_ADMINISTRATIVA, 0.0, Polygonal.class, ""),
	/*54*/  AREA_DE_VEGETACAO_REMANESCENTE_A_SER_INCORPORADA_A_RESERVA_LEGAL_DO_IMOVEL_DECORRENTE_A_ACORDOS_DE_COMPENSACAO_POR_DANOS_AMBIENTAIS(146,"Área de Vegetação Remanescente a ser Incorporada a Reserva Legal do Imóvel, Decorrente a Acordos de Compensação por Infrações Ambientais e TACs",GrupoAreaImovel.SERVIDAO_ADMINISTRATIVA, 0.0, Polygonal.class, ""),

	/*55 ok*/  AREA_DE_INFRAESTRUTURA_FISICA_DIRETAMENTA_LIGADA_A_AGRICULTURA_PARAGRAFO_6_DO_ART_4_DA_LEI_12651(147,"Área de infraestrutura física diretamente ligada a aquicultura (parágrafo 6º do art. 4º da lei 12651)",GrupoAreaImovel.USO_DO_SOLO_AREA_EMBARGADA, 0.0, Polygonal.class, "AREA_DE_INFRAESTRUTURA_FISICA_DIRETAMENTA_LIGADA_A_AGRICULTURA_PARAGRAFO_6_DO_ART_4_DA_LEI_12651"),

	/*56*/  CINQUENTA_PORCENTO_DA_VEGETACAO_NATIVA_DE_FORMACOES_DE_CERRADO_EXISTENTES_NO_IMOVEL_DA_AREA_DE_USO_RESTRITO_DO_PANTANAL(148,"50% da Vegetação Nativa de Formações de Cerrado Existentes no Imóvel da Área de Uso Restrito do Pantanal",GrupoAreaImovel.SERVIDAO_ADMINISTRATIVA, 0.0, Polygonal.class, ""),
	/*57*/  QUARENTA_PORCENTO_DA_VEGETACAO_NATIVA_DE_FORMACOES_CAMPESTRES_EXISTENTES_NO_IMOVEL_DA_AREA_DE_USO_RESTRITO_DO_PANTANAL(149,"40% da Vegetação Nativa de Formações Campestres Existentes no Imóvel da Área de Uso Restrito do Pantanal",GrupoAreaImovel.SERVIDAO_ADMINISTRATIVA, 0.0, Polygonal.class, ""),
	/*58*/  AREAS_INDIGENAS(152,"Áreas Indígenas",GrupoAreaImovel.SERVIDAO_ADMINISTRATIVA, 0.0, Polygonal.class, ""),
	/*59*/  AREAS_QUILOMBOLAS(153,"Áreas Quilombolas",GrupoAreaImovel.SERVIDAO_ADMINISTRATIVA, 0.0, Polygonal.class, ""),
	/*60*/  AREAS_DE_UNIDADES_DE_CONSERVACAO_DE_DOMINIO_PUBLICO(154,"Áreas de Unidades de Conservação de Domínio Público",GrupoAreaImovel.SERVIDAO_ADMINISTRATIVA, 0.0, Polygonal.class, ""),
	/*61*/  AREA_EMBARGADA_POR_DECISAO_JUDICIAL_OU_POR_DETERMINACAO_DE_ORGAO_DO_SISNAMA(155,"Área Embargada por Decisão Judicial ou por Determinação de Órgão do Sisnama",GrupoAreaImovel.SERVIDAO_ADMINISTRATIVA, 0.0, Polygonal.class, ""),
	/*62*/  AREA_BREJOSA(156,"Área Brejosa",GrupoAreaImovel.SERVIDAO_ADMINISTRATIVA, 0.0, Polygonal.class, ""),
	/*63*/  AREA_CAMPO_DE_INUNDACAO(157,"Área Campo de Inundação",GrupoAreaImovel.SERVIDAO_ADMINISTRATIVA, 0.0, Polygonal.class, ""),

	/*64 ok*/  AREA_DE_SUPRESSAO_AUTORIZADA(151,"Área de supressão autorizada",GrupoAreaImovel.COBERTURA_DO_SOLO, 0.0, Polygonal.class, "AREA_DE_SUPRESSAO_AUTORIZADA"),

	/*65*/  AREA_INUNDADA(158,"Área Inundada",GrupoAreaImovel.SERVIDAO_ADMINISTRATIVA, 0.0, Polygonal.class, ""),
	/*66*/  AREA_INUNDADA_OU_A_SER_INUNDADA_POR_PCH(159,"Área Inundada ou a Ser Inundada por PCH", GrupoAreaImovel.SERVIDAO_ADMINISTRATIVA, 0.0, Polygonal.class, ""),
	/*67*/	AREA_CURSO_DAGUA_DA_APP_LEGISLACAO_ESPECIFICA(150, "Benfeitorias do Imóvel", GrupoAreaImovel.SERVIDAO_ADMINISTRATIVA, 0.0, Polygonal.class, "AREA_CURSO_DAGUA_DA_APP_LEGISLACAO_ESPECIFICA"),

	/*68 ok*/	AREA_ANTROPIZADA(160, "Área Antropizada", GrupoAreaImovel.COBERTURA_DO_SOLO, 0.0, Polygonal.class, "AREA_ANTROPIZADA"),
	/*69 ok*/	INFRAESTRUTURA_PUBLICA(161, "Infraestrutura pública", GrupoAreaImovel.SERVIDAO_ADMINISTRATIVA, 0.0, Polygonal.class, "INFRAESTRUTURA_PUBLICA"),
	/*70 ok*/	AREA_DE_USO_RESTRITO_PARA_REGIOES_PANTANEIRAS(162, "Área de uso restrito para regiões pantaneiras", GrupoAreaImovel.APP_USO_RESTRITO, 0.0, Polygonal.class, "AREA_DE_USO_RESTRITO_PARA_REGIOES_PANTANEIRAS"),
	/*71 ok*/	CURSO_DAGUA_DE_ATE_10M(163, "Curso d'Água de até 10m", GrupoAreaImovel.SERVIDAO_ADMINISTRATIVA, 0.0, Polygonal.class, "CURSO_DAGUA_DE_ATE_10M", true),
	/*72 ok*/	RESERVATORIO_DE_GERACAO_DE_ENERGIA_ELETRICA_CONSTRUIDO_ATE_24082011(164, "Reservatório de geração de energia elétrica construído ate 24/08/2011", GrupoAreaImovel.APP_USO_RESTRITO, 0.0, Polygonal.class, "RESERVATORIO_DE_GERACAO_DE_ENERGIA_ELETRICA_CONSTRUIDO_ATE_24082011"),
	/*73 ok*/	MANGUEZAL(165, "Manguezal", GrupoAreaImovel.APP_USO_RESTRITO, 0.0, Polygonal.class, "MANGUEZAL"),
	/*74 ok*/	RESERVA_LEGA_APROVADA_E_NAO_AVERBADA(166, "Reserva legal aprovada e não averbada", GrupoAreaImovel.RESERVA_LEGAL, 0.0, Polygonal.class, "RESERVA_LEGA_APROVADA_E_NAO_AVERBADA"),
	/*75 ok*/	RESERVA_LEGAL_VINCULADA_A_COMPENSACAO_DE_OUTRO_IMOVEL(167, "Reserva legal vinculada à compensação de outro imóvel", GrupoAreaImovel.RESERVA_LEGAL, 0.0, Polygonal.class, "RESERVA_LEGAL_VINCULADA_A_COMPENSACAO_DE_OUTRO_IMOVEL"),
	/*76 ok*/	AUTO_DE_INFRACAO(169, "Auto de infração ", GrupoAreaImovel.USO_DO_SOLO_AREA_EMBARGADA, 0.0, Polygonal.class, "AUTO_DE_INFRACAO"),
	/*77 ok*/	OUTRAS(170, "Outras", GrupoAreaImovel.USO_DO_SOLO_AREA_EMBARGADA, 0.0, Polygonal.class, "OUTRAS"),
	/*78 ok*/  SERVIDAO_AMBIENTAL_AVERBADA(168, "Servidão ambiental averbada", GrupoAreaImovel.RESERVA_LEGAL, 0.0, Polygonal.class, "SERVIDAO_AMBIENTAL_AVERBADA");

	private ClasseAreaImovel(Integer codigo, String valor, GrupoAreaImovel grupo, Double buffer,
							 Class<?> geometria, String codigoSICAR) {
		this(codigo, valor, grupo, buffer, geometria, codigoSICAR, false);
	}

	// Construtor com flag explícito
	private ClasseAreaImovel(Integer codigo, String valor, GrupoAreaImovel grupo, Double buffer,
							 Class<?> geometria, String codigoSICAR, boolean larguraRequired) {
		this.codigo = codigo;
		this.valor = valor;
		this.grupo = grupo;
		this.buffer = buffer;
		this.geometria = geometria;
		this.codigoSICAR = codigoSICAR;
		this.larguraRequired = larguraRequired;
	}

	/**
	 * 
	 */
	private final Integer codigo;
	
	private final String valor;
	
	private final GrupoAreaImovel grupo;
	
	private final Double buffer;
	
	private final Class<?> geometria;
	
	private final String codigoSICAR;

	private final boolean larguraRequired;

	/**
	 * 
	 */
	public String getValor() {
		return valor;
	}

	public Integer getCodigo() {
		return codigo;
	}

	public GrupoAreaImovel getGrupo() {
		return grupo;
	}
	
	public Double getBuffer() {
		return buffer;
	}
	
	public Class<?> getGeometria() {
		return geometria;
	}

	public String getDescricao() {
		return getValor();
	}
	
	public String getCodigoSICAR() {
		return codigoSICAR;
	}

	public boolean isLarguraRequired() { return larguraRequired; }
	
	public static ClasseAreaImovel findByCodigo(Integer codigo){
		for (ClasseAreaImovel classe : ClasseAreaImovel.values()) {
			if ( ! classe.equals(SEM_DEFINICAO)
				&& classe.codigo.equals(codigo)) {
				return classe;
			}
		}
		return null;
	}

	public static EnumSet<ClasseAreaImovel> getLicenciamento(){
		return EnumSet.of(
		SEM_DEFINICAO,
	/*1*/	AREA_TOTAL_DO_IMOVEL,
	/*2*/	REMANESCENTE_DE_VEGETACAO_NATIVA,
//	/*51*/	BENFEITORIAS_DO_IMOVEL,
	/*28*/	APP_DE_AREA_DO_CURSO_DAGUA_NATURAL_PERENE_OU_INTERMITENTE,
	/*29*/	APP_DE_AREA_DO_LAGO_E_LAGOA_NATURAL,
	/*30*/	APP_DE_AREA_DA_NASCENTE_E_OLHO_DAGUA_PERENE,
	/*31*/	APP_DE_AREA_DA_ENCOSTA_COM_DECLIVIDADE_SUPERIOR_A_45_GRAUS,
	/*32*/	APP_DE_AREA_DA_BORDA_DE_TABULEIROS_E_CHAPADAS,
	/*33*/	APP_DE_AREA_DO_TOPO_DE_MORRO,
	/*34*/	APP_DE_AREA_SUPERIOR_A_1800_METROS,
	/*35*/	APP_DE_AREA_DA_VEREDA);
	}

	public static ClasseAreaImovel getAPP(ClasseAreaImovel classeAreaProtegida) {
		if (EnumSet.of(
				AREA_DO_CURSO_DAGUA_NATURAL_PERENE_OU_INTERMITENTE_COM_LARGURA_INFERIOR_A_10_M,
				CURSO_DAGUA_DE_10_A_50M,
				CURSO_DAGUA_DE_50_A_200M,
				CURSO_DAGUA_DE_200_A_600M,
				CURSO_DAGUA_ACIMA_DE_600M
//				AREA_CURSO_DAGUA_DA_APP_LEGISLACAO_ESPECIFICA
				)
						.contains(classeAreaProtegida)) {
			return APP_DE_AREA_DO_CURSO_DAGUA_NATURAL_PERENE_OU_INTERMITENTE;
		} else {
			switch (classeAreaProtegida) {

			case LAGO_OU_LAGOA_NATURAL:
				return APP_DE_AREA_DO_LAGO_E_LAGOA_NATURAL;
			case NASCENTE_OU_OLHO_DAGUA_PERENE:
				return APP_DE_AREA_DA_NASCENTE_E_OLHO_DAGUA_PERENE;
			case AREA_COM_DECLIVIDADE_MAIOR_QUE_45_GRAUS:
				return APP_DE_AREA_DA_ENCOSTA_COM_DECLIVIDADE_SUPERIOR_A_45_GRAUS;
			case BORDA_DE_CHAPADA:
				return APP_DE_AREA_DA_BORDA_DE_TABULEIROS_E_CHAPADAS;
			case AREA_DO_TOPO_DE_MORRO:
				return APP_DE_AREA_DO_TOPO_DE_MORRO;
			case AREA_COM_ALTITUDE_SUPERIOR_A_1800M:
				return APP_DE_AREA_SUPERIOR_A_1800_METROS;
			case VEREDA:
				return APP_DE_AREA_DA_VEREDA;
			case RESERVATORIO_ARTIFICIAL_DECORRENTE_DE_BARRAMENTO_OU_REPRESAMENTO_DE_CURSOS_DAGUA_NATURAIS:
				return APP_DO_RESERVATORIO_DAGUA_ARTIFICIAL_DECORRENTE_DE_BARRAMENTO_OU_REPRESAMENTO_DE_CURSOS_DAGUA_NATURAIS;
//			case AREA_DO_RESERVATORIO_DAGUA_ARTIFICIAL_DESTINADO_A_GERACAO_DE_ENERGIA_OU_ABASTECIMENTO_PUBLICO: //substituida essa por RESERVATORIO_PARA_ABASTECIMENTO_OU_GERACAO_DE_ENERGIA
			case RESERVATORIO_PARA_ABASTECIMENTO_OU_GERACAO_DE_ENERGIA:
				return APP_DO_RESERVATORIO_DAGUA_ARTIFICIAL_DESTINADO_A_GERACAO_DE_ENERGIA_OU_ABASTECIMENTO_PUBLICO;

			default:
				return null;
			}
		}
		
	}
	
	public static boolean validaLargura(ClasseAreaImovel classeAreaImovel, Double largura){
		
		if(largura == null){
			return false;
		}
		
		switch (classeAreaImovel) {

		case AREA_DO_CURSO_DAGUA_NATURAL_PERENE_OU_INTERMITENTE_COM_LARGURA_INFERIOR_A_10_M:
			return largura > 0 && largura < 10;
		case CURSO_DAGUA_DE_ATE_10M:
			return largura > 0 && largura < 10;
		case CURSO_DAGUA_DE_10_A_50M:
			return largura >= 10 && largura <= 50;
		case CURSO_DAGUA_DE_50_A_200M:
			return largura > 50 && largura <= 200;
		case CURSO_DAGUA_DE_200_A_600M:
			return largura > 200 && largura <= 600;
		case CURSO_DAGUA_ACIMA_DE_600M:
			return largura > 600;
//		case AREA_CURSO_DAGUA_DA_APP_LEGISLACAO_ESPECIFICA:
//			return true;
		default:
			return false;
		}
	}

	public static boolean validaLarguraELarguraApp(Double largura, Double larguraApp){
		return largura != null && largura > 0  && larguraApp != null && larguraApp > 0;
	}

	public static int getCategoriaLargura(Double largura) {
		int categoriaLargura = 0;

		if (largura < 10){			//CATEGORIA 1: Cursos d'água de menos de 10 (dez) metros de largura;
			categoriaLargura = 1;
		} else if(largura < 50){	//CATEGORIA 2: Cursos d'água que tenham de 10 (dez) a 50 (cinquenta) metros de largura;
			categoriaLargura = 2;
		} else if(largura < 200){	//CATEGORIA 3: Cursos d'água que tenham de 50 (cinquenta) a 200 (duzentos) metros de largura;
			categoriaLargura = 3;
		} else if(largura < 600){	//CATEGORIA 4: Cursos d'água que tenham de 200 (duzentos) a 600 (seiscentos) metros de largura;
			categoriaLargura = 4;
		}else if(largura >= 600){	//CATEGORIA 5: Cursos d'água que tenham largura superior a 600 (seiscentos) metros;
			categoriaLargura = 5;
		}
		return categoriaLargura;
	}

	public static boolean exigeLargura(ClasseAreaImovel classeAreaImovel) {
		return classeAreaImovel != null &&
				classeAreaImovel.isLarguraRequired();
	}	
	
//	public static boolean deveUnir(ClasseAreaImovel classeAreaImovel) {
//		EnumSet<ClasseAreaImovel> classeNaoDeveUnir =
//				EnumSet.of(
//						AREA_DO_PERIMETRO_DAS_MATRICULAS_INDIVIDUALIZADAS);
//
//		return !classeNaoDeveUnir.contains(classeAreaImovel);
//	}

	public static EnumSet<ClasseAreaImovel> getAreasByGrupo(GrupoAreaImovel grupo){
		List<ClasseAreaImovel> classes = new ArrayList<ClasseAreaImovel>();
		for (ClasseAreaImovel c : values()) {
			if(c.getGrupo() != null && c.getGrupo().equals(grupo)){
				classes.add(c);
			}
		}
		return EnumSet.copyOf(classes);
	}

	public static Integer getLarguraAppMinimaCasoLarguraInvalida(Double largura, Double larguraAPP) {

		int categoriaLargura = ClasseAreaImovel.getCategoriaLargura(largura);

		switch (categoriaLargura) {
			case 1:
				return larguraAPP <  30 ? 30 : null; //O rio CATEGORIA 1 não pode ter valor de APP menor do que 30m.
			case 2:
				return larguraAPP <  50 ? 50 : null; //O rio CATEGORIA 2 não pode ter valor de APP menor do que 50m.
			case 3:
				return larguraAPP < 100 ? 100 : null; //O rio CATEGORIA 3 não pode ter valor de APP menor do que 100m.
			case 4:
				return larguraAPP < 200 ? 200 : null; //O rio CATEGORIA 4 não pode ter valor de APP menor do que 200m.
			case 5:
				return larguraAPP < 500 ? 500 : null; //O rio CATEGORIA 5 não pode ter valor de APP menor do que 500m.
			default:
				return null;
		}
	}

	public static EnumSet<ClasseAreaImovel> getClassesRios() {
		return EnumSet.of(
				CURSO_DAGUA_DE_10_A_50M,
				AREA_DO_CURSO_DAGUA_NATURAL_PERENE_OU_INTERMITENTE_COM_LARGURA_INFERIOR_A_10_M,
				CURSO_DAGUA_DE_200_A_600M,
				CURSO_DAGUA_DE_50_A_200M,
				CURSO_DAGUA_ACIMA_DE_600M
//				,AREA_CURSO_DAGUA_DA_APP_LEGISLACAO_ESPECIFICA
		);
	}
}
		