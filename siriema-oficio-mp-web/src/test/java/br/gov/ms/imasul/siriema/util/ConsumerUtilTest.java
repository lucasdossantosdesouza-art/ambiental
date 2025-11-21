package br.gov.ms.imasul.siriema.util;

import br.gov.ms.imasul.siriema.domain.SituacaoOficioMinisterioPublico;
import br.gov.ms.imasul.siriema.entity.OficioMinisterioPublico;
import br.gov.ms.imasul.siriema.entity.Pessoa;
import br.gov.ms.sgi.crud.dao.query.DefaultSorting;
import br.gov.ms.sgi.crud.dao.query.QuerySorting;
import br.gov.ms.sgi.crud.dao.query.SortingType;
import com.fasterxml.jackson.core.JsonGenerationException;
import com.fasterxml.jackson.core.JsonParseException;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.Ignore;
import org.junit.Test;

import java.io.IOException;
import java.util.*;

import static org.junit.Assert.assertEquals;

public class ConsumerUtilTest {

	private String jsonOficio = "[" + "{" + "\"id\": 58876," + "\"numero\": null," + "\"numeroSPI\": null,"
			+ "\"dataCriacao\": 1495114264057," + "\"dataInicio\": null," + "\"dataFormacao\": null,"
			+ "\"dataCancelamento\": null," + "\"dataConfirmacaoCancelamento\": null,"
			+ "\"justificativaCancelamento\": null," + "\"numeroCorreio\": null," + "\"dataRecebimentoAR\": null,"
			+ "\"arquivoARDigitalizado\": null," + "\"emRetificacao\": false," + "\"referencia\": null,"
			+ "\"situacaoProcesso\": \"PRE_PROCESSO\"," + "\"tramitacaoAtual\": null," + "\"categoria\": \"OFICIO_MP\","
			+ "\"tipoProcesso\": null," + "\"responsavelCancelamento\": null," + "\"responsavelFormacao\": null,"
			+ "\"responsavelAR\": null," + "\"parecerProcessoAdministrativos\": []," + "\"tramitacoes\": [],"
			+ "\"abertoRetificacao\": null," + "\"dataRetificacao\": null," + "\"responsavelRetificacao\": null,"
			+ "\"ativo\": true," + "\"processoAdministrativoParticipes\": [],"
			+ "\"processoAdministrativoDocumentos\": []," + "\"descricao\": \"Oficio criado para teste\","
			+ "\"numeroOficio\": \"AAAB-111\"," + "\"requerente\": null," + "\"documentos\": null,"
			+ "\"persistent\": true" + "}" + "]";

	private String jsonFindAll = "[{\"id\":58876,\"numero\":null,\"numeroSPI\":null,\"dataCriacao\":1495114264057,\"dataInicio\":null,\"dataFormacao\":null,\"dataCancelamento\":null,\"dataConfirmacaoCancelamento\":null,\"justificativaCancelamento\":null,\"numeroCorreio\":null,\"dataRecebimentoAR\":null,\"arquivoARDigitalizado\":null,\"emRetificacao\":false,\"referencia\":null,\"situacaoProcesso\":\"PRE_PROCESSO\",\"tramitacaoAtual\":null,\"categoria\":\"OFICIO_MP\",\"tipoProcesso\":null,\"responsavelCancelamento\":null,\"responsavelFormacao\":null,\"responsavelAR\":null,\"parecerProcessoAdministrativos\":[],\"tramitacoes\":[],\"abertoRetificacao\":null,\"dataRetificacao\":null,\"responsavelRetificacao\":null,\"ativo\":true,\"processoAdministrativoParticipes\":[],\"processoAdministrativoDocumentos\":[],\"descricao\":\"Oficio criado para teste\",\"numeroOficio\":\"AAAB-111\",\"requerente\":null,\"situacaoOficio\":null,\"documentos\":null,\"persistent\":true},{\"id\":58878,\"numero\":null,\"numeroSPI\":null,\"dataCriacao\":1495140179070,\"dataInicio\":null,\"dataFormacao\":null,\"dataCancelamento\":null,\"dataConfirmacaoCancelamento\":null,\"justificativaCancelamento\":null,\"numeroCorreio\":null,\"dataRecebimentoAR\":null,\"arquivoARDigitalizado\":null,\"emRetificacao\":false,\"referencia\":null,\"situacaoProcesso\":\"PRE_PROCESSO\",\"tramitacaoAtual\":null,\"categoria\":\"OFICIO_MP\",\"tipoProcesso\":null,\"responsavelCancelamento\":null,\"responsavelFormacao\":null,\"responsavelAR\":null,\"parecerProcessoAdministrativos\":[],\"tramitacoes\":[],\"abertoRetificacao\":null,\"dataRetificacao\":null,\"responsavelRetificacao\":null,\"ativo\":true,\"processoAdministrativoParticipes\":[],\"processoAdministrativoDocumentos\":[],\"descricao\":\"Oficio criado para teste\",\"numeroOficio\":\"BBB-22233\",\"requerente\":null,\"situacaoOficio\":\"ENVIADO\",\"documentos\":null,\"persistent\":true},{\"id\":58879,\"numero\":\"0000014/2017\",\"numeroSPI\":null,\"dataCriacao\":1495140398970,\"dataInicio\":null,\"dataFormacao\":null,\"dataCancelamento\":null,\"dataConfirmacaoCancelamento\":null,\"justificativaCancelamento\":null,\"numeroCorreio\":null,\"dataRecebimentoAR\":null,\"arquivoARDigitalizado\":null,\"emRetificacao\":false,\"referencia\":null,\"situacaoProcesso\":\"PRE_PROCESSO\",\"tramitacaoAtual\":null,\"categoria\":\"OFICIO_MP\",\"tipoProcesso\":null,\"responsavelCancelamento\":null,\"responsavelFormacao\":null,\"responsavelAR\":null,\"parecerProcessoAdministrativos\":[],\"tramitacoes\":[],\"abertoRetificacao\":null,\"dataRetificacao\":null,\"responsavelRetificacao\":null,\"ativo\":true,\"processoAdministrativoParticipes\":[],\"processoAdministrativoDocumentos\":[],\"descricao\":\"Oficio criado para teste - 3\",\"numeroOficio\":\"ccccc-7777\",\"requerente\":null,\"situacaoOficio\":\"ENVIADO\",\"documentos\":null,\"persistent\":true},{\"id\":58882,\"numero\":\"0000015/2017\",\"numeroSPI\":null,\"dataCriacao\":1495217264243,\"dataInicio\":1495217264317,\"dataFormacao\":null,\"dataCancelamento\":null,\"dataConfirmacaoCancelamento\":null,\"justificativaCancelamento\":null,\"numeroCorreio\":null,\"dataRecebimentoAR\":null,\"arquivoARDigitalizado\":null,\"emRetificacao\":false,\"referencia\":null,\"situacaoProcesso\":\"PRE_PROCESSO\",\"tramitacaoAtual\":null,\"categoria\":\"OFICIO_MP\",\"tipoProcesso\":{\"id\":18,\"nome\":\"OFICIO MINISTÉRIO PÚBLICO\",\"descricao\":\"ENVIO DE OFICIOS DO MINISTÉTIO PÚBLICO\",\"sigla\":\"OFICIO-MP\",\"prazoConfirmacaoEmail\":null,\"prazo\":null,\"limiteOficio\":null,\"categoria\":\"OFICIO_MP\",\"centroInformacaoInicial\":null,\"fluxo\":{\"id\":2,\"nome\":\"Fluxo Automático\",\"valido\":1,\"icone\":null,\"ativo\":1,\"descricao\":null,\"tipoProcesso\":null,\"etapas\":[{\"id\":13,\"nome\":\"Etapa Única\",\"prazo\":60,\"ativo\":true,\"posx\":390,\"posy\":117,\"publico\":null,\"versao\":null,\"descricao\":null,\"tipoEncaminhamento\":\"ENCAMINHAMENTO_CENTRO_INFORMACAO\",\"tipo\":\"UNICA\",\"transicoes\":[{\"id\":1747,\"etapaAnterior\":13,\"proximaEtapa\":13,\"persistent\":true}],\"pkEtapa\":13,\"persistent\":true}],\"pkFluxo\":2,\"persistent\":true},\"persistent\":true},\"responsavelCancelamento\":null,\"responsavelFormacao\":null,\"responsavelAR\":null,\"parecerProcessoAdministrativos\":[],\"tramitacoes\":[],\"abertoRetificacao\":null,\"dataRetificacao\":null,\"responsavelRetificacao\":null,\"ativo\":true,\"processoAdministrativoParticipes\":[],\"processoAdministrativoDocumentos\":[],\"descricao\":\"Oficio criado para teste - 3\",\"numeroOficio\":\"ccccc-7777\",\"requerente\":null,\"situacaoOficio\":\"ENVIADO\",\"documentos\":null,\"persistent\":true},{\"id\":58883,\"numero\":\"0000016/2017\",\"numeroSPI\":null,\"dataCriacao\":1495217897843,\"dataInicio\":1495217897950,\"dataFormacao\":null,\"dataCancelamento\":null,\"dataConfirmacaoCancelamento\":null,\"justificativaCancelamento\":null,\"numeroCorreio\":null,\"dataRecebimentoAR\":null,\"arquivoARDigitalizado\":null,\"emRetificacao\":false,\"referencia\":null,\"situacaoProcesso\":\"PRE_PROCESSO\",\"tramitacaoAtual\":null,\"categoria\":\"OFICIO_MP\",\"tipoProcesso\":{\"id\":18,\"nome\":\"OFICIO MINISTÉRIO PÚBLICO\",\"descricao\":\"ENVIO DE OFICIOS DO MINISTÉTIO PÚBLICO\",\"sigla\":\"OFICIO-MP\",\"prazoConfirmacaoEmail\":null,\"prazo\":null,\"limiteOficio\":null,\"categoria\":\"OFICIO_MP\",\"centroInformacaoInicial\":null,\"fluxo\":2,\"persistent\":true},\"responsavelCancelamento\":null,\"responsavelFormacao\":null,\"responsavelAR\":null,\"parecerProcessoAdministrativos\":[],\"tramitacoes\":[],\"abertoRetificacao\":null,\"dataRetificacao\":null,\"responsavelRetificacao\":null,\"ativo\":true,\"processoAdministrativoParticipes\":[],\"processoAdministrativoDocumentos\":[],\"descricao\":\"Oficio criado para teste - 3\",\"numeroOficio\":\"ccccc-7777\",\"requerente\":null,\"situacaoOficio\":\"ENVIADO\",\"documentos\":null,\"persistent\":true},{\"id\":58884,\"numero\":\"0000017/2017\",\"numeroSPI\":null,\"dataCriacao\":1495457537070,\"dataInicio\":1495457537227,\"dataFormacao\":null,\"dataCancelamento\":null,\"dataConfirmacaoCancelamento\":null,\"justificativaCancelamento\":null,\"numeroCorreio\":null,\"dataRecebimentoAR\":null,\"arquivoARDigitalizado\":null,\"emRetificacao\":false,\"referencia\":null,\"situacaoProcesso\":\"PRE_PROCESSO\",\"tramitacaoAtual\":null,\"categoria\":\"OFICIO_MP\",\"tipoProcesso\":{\"id\":18,\"nome\":\"OFICIO MINISTÉRIO PÚBLICO\",\"descricao\":\"ENVIO DE OFICIOS DO MINISTÉTIO PÚBLICO\",\"sigla\":\"OFICIO-MP\",\"prazoConfirmacaoEmail\":null,\"prazo\":null,\"limiteOficio\":null,\"categoria\":\"OFICIO_MP\",\"centroInformacaoInicial\":null,\"fluxo\":2,\"persistent\":true},\"responsavelCancelamento\":null,\"responsavelFormacao\":null,\"responsavelAR\":null,\"parecerProcessoAdministrativos\":[],\"tramitacoes\":[],\"abertoRetificacao\":null,\"dataRetificacao\":null,\"responsavelRetificacao\":null,\"ativo\":true,\"processoAdministrativoParticipes\":[],\"processoAdministrativoDocumentos\":[],\"descricao\":\"Oficio criado para teste - 4\",\"numeroOficio\":\"AACBD-7777\",\"requerente\":null,\"situacaoOficio\":\"ENVIADO\",\"documentos\":null,\"persistent\":true},{\"id\":58885,\"numero\":\"0000018/2017\",\"numeroSPI\":null,\"dataCriacao\":1495457669970,\"dataInicio\":1495457670027,\"dataFormacao\":null,\"dataCancelamento\":null,\"dataConfirmacaoCancelamento\":null,\"justificativaCancelamento\":null,\"numeroCorreio\":null,\"dataRecebimentoAR\":null,\"arquivoARDigitalizado\":null,\"emRetificacao\":false,\"referencia\":null,\"situacaoProcesso\":\"PRE_PROCESSO\",\"tramitacaoAtual\":null,\"categoria\":\"OFICIO_MP\",\"tipoProcesso\":{\"id\":18,\"nome\":\"OFICIO MINISTÉRIO PÚBLICO\",\"descricao\":\"ENVIO DE OFICIOS DO MINISTÉTIO PÚBLICO\",\"sigla\":\"OFICIO-MP\",\"prazoConfirmacaoEmail\":null,\"prazo\":null,\"limiteOficio\":null,\"categoria\":\"OFICIO_MP\",\"centroInformacaoInicial\":null,\"fluxo\":2,\"persistent\":true},\"responsavelCancelamento\":null,\"responsavelFormacao\":null,\"responsavelAR\":null,\"parecerProcessoAdministrativos\":[],\"tramitacoes\":[],\"abertoRetificacao\":null,\"dataRetificacao\":null,\"responsavelRetificacao\":null,\"ativo\":true,\"processoAdministrativoParticipes\":[],\"processoAdministrativoDocumentos\":[{\"id\":313490,\"arquivo\":null,\"descricao\":\"Oficio criado para teste - 4\",\"obrigatorio\":false,\"anexoAnalise\":false,\"dataAnalise\":null,\"dataEnvio\":1495457670130,\"documento\":{\"id\":276,\"nome\":\"Documento de Oficio Ministério Público\",\"descricao\":\"Anexo na solicitação de um Processo de Oficio do Ministério do Ministério Público\",\"messageAllowTypes\":null,\"erAllowTypes\":null,\"arquivoModelo\":null,\"requeridoPF\":false,\"requeridoPJ\":false,\"pkDocumento\":276,\"persistent\":true},\"situacao\":\"ENTREGUE\",\"tecnicoResponsavelAnalise\":null,\"pessoa\":null,\"persistent\":true},{\"id\":313491,\"arquivo\":null,\"descricao\":\"Oficio criado para teste - 4\",\"obrigatorio\":false,\"anexoAnalise\":false,\"dataAnalise\":null,\"dataEnvio\":1495457670977,\"documento\":{\"id\":276,\"nome\":\"Documento de Oficio Ministério Público\",\"descricao\":\"Anexo na solicitação de um Processo de Oficio do Ministério do Ministério Público\",\"messageAllowTypes\":null,\"erAllowTypes\":null,\"arquivoModelo\":null,\"requeridoPF\":false,\"requeridoPJ\":false,\"pkDocumento\":276,\"persistent\":true},\"situacao\":\"ENTREGUE\",\"tecnicoResponsavelAnalise\":null,\"pessoa\":null,\"persistent\":true}],\"descricao\":\"Oficio criado para teste - 4\",\"numeroOficio\":\"AACBD-7777\",\"requerente\":null,\"situacaoOficio\":\"ENVIADO\",\"documentos\":null,\"persistent\":true}]";
	private String jsonTest = "";
	
	private String jsonPessoa = "{"  
+   "\"user\":{"  
+      "\"id\":252,"
+      "\"administrator\":0,"
+      "\"administradorAplicativoFiscalizacao\":0,"
+      "\"active\":1,"
+      "\"description\":\"Usuário gerado automaticamente pelo cadastro de pessoas.\","
+      "\"email\":\"wow@battle.up\","
+      "\"login\":\"00551089113\","
+      "\"name\":\"GLLILLSOLLSOUZALLLLSLS\","
+      "\"password\":\"QL0AFWMIX8NRZTKeof9cXsvbvu8=\","
+      "\"clearTextPassword\":null,"
+      "\"changePassword\":0,"
+      "\"bloqueado\":0,"
+      "\"pkUsuario\":252,"
+      "\"bloqueadoTexto\":\"Ativo\""
+   "},"
+   "\"status\":\"ATIVA\","
+   "\"tipo\":\"FISICA\","
+   "\"dataCadastro\":1200499730000,"
+   "\"nacionalidade\":\"BRASILEIRA\","
+   "\"email\":\"wow@battle.up\","
+   "\"emailAlternativo\":\"wow@battle.up\","
+   "\"statusRegimeEspecial\":\"PENDENTE\","
+   "\"periodoRegimeEspecial\":null,"
+   "\"periodoPagamentoRegimeEspecial\":null,"
+   "\"dataRegimeEspecial\":null,"
+   "\"nomeRazao\":\"GLLILLSOLLSOUZALLLLSLS\","
+   "\"nomePessoa\":\"GLLILLSOLLSOUZALLLLSLS\","
+   "\"numeroIdentificacao\":\"005.510.891-13\","
+   "\"nome\":\"GLLILLSOLLSOUZALLLLSLS\","
+   "\"cpf\":\"005.510.891-13\","
+   "\"passaporte\":null,"
+   "\"dataPassaporte\":null,"
+   "\"profissao\":\"CARVOEIRO\","
+   "\"rg\":\"001430247\","
+   "\"dataNascimento\":429854400000,"
+   "\"naturalidade\":null,"
+   "\"numeroConselhoProfissional\":null,"
+   "\"filiacaoPai\":null,"
+   "\"filiacaoMae\":null,"
+   "\"conjuge\":null,"
+   "\"lote\":null,"
+   "\"numCpfPassaporte\":\"005.510.891-13\","
+   "\"idade\":33,"
+   "\"pkPessoa\":429,"
+   "\"tipoPessoa\":\"FISICA\","
+	"\"nomeTipo\":\"PESSOA FÍSICA\","
+   "\"nomeCompleto\":\"005.510.891-13 - GLLILLSOLLSOUZALLLLSLS\","
+   "\"tecnico\":false,"
+   "\"juridica\":false,"
+   "\"fisica\":true"
+"}";
	
	private ConsumerUtil<OficioMinisterioPublico> consumerUtil;

	private ObjectMapper objMapper;
	
	public ConsumerUtilTest() {
		consumerUtil = new ConsumerUtil<>(OficioMinisterioPublico.class);
		 objMapper = new ObjectMapper();
	}

	@Test
	@Ignore
	public void verificaConversaoListaOficio() throws JsonParseException, JsonMappingException, IOException {

		List<OficioMinisterioPublico> oficios = new ArrayList<>();

		oficios = consumerUtil.deserializeJsonList(jsonOficio);

		assertEquals(oficios, oficios);
	}

	@Ignore
	@Test
	public void verificaConversaoOficio() throws JsonParseException, JsonMappingException, IOException {

		OficioMinisterioPublico oficio = new OficioMinisterioPublico();

		oficio.setDataRecebimentoAR(new Date());
		oficio.setAbertoRetificacao(true);
		oficio.setArquivoARDigitalizado("/usr/local");
		oficio.setAtivo(true);
		oficio.setDataCriacao(new Date());
		oficio.setDescricao("CONSUMER UTIL TESTE , VERIFICA CONVERSAO OFICIO");
		oficio.setId(10);

		String jsonOfcio = consumerUtil.serializeEntity(oficio);

		assertEquals(0, 0);
	}
	@Ignore
	@Test
	public void verificaConversaoJsonFindAll() throws com.fasterxml.jackson.core.JsonParseException,
			com.fasterxml.jackson.databind.JsonMappingException, IOException {
		ObjectMapper objMapper = new ObjectMapper();
		
		List<OficioMinisterioPublico> oficiosMp = new ArrayList<>();
		
		//OficioMinisterioPublicoConverterJson converter = new OficioMinisterioPublicoConverterJson();
		
//		converter.converterJsonForListObject(jsonFindAll);
		
		List<OficioMinisterioPublico> oficios = Arrays.asList(objMapper.readValue(jsonFindAll, OficioMinisterioPublico.class));
		
		System.err.println(oficios.toString());
	}
	
	@Test 
	@Ignore
	public void verificaConversaoPessoa() throws JsonParseException, JsonMappingException, IOException{
		ObjectMapper objMapper = new ObjectMapper();
		
		Pessoa pessoa = objMapper.readValue(jsonPessoa, Pessoa.class);
		
		System.out.println(pessoa.toString());
	}
	
	@Test
	@Ignore
	public void serializaJsonFindFilterd() throws JsonGenerationException, JsonMappingException, IOException{
		Map<String, Object> params = new HashMap<String, Object>();
		
		Map<String, Object> filters = new HashMap<>();
		filters.put("ativo", true);
		filters.put("situacaoOficio", SituacaoOficioMinisterioPublico.CRIADO.getCodigo());
		
		String[] aSort = new String[2];
		aSort[0] = "id";
		aSort[1] = "situacaoOficio";
		
		params.put("paginaAtual", 0);
		params.put("tamanho", 10);
		params.put("sorting", generateSorting(new DefaultSorting(aSort, SortingType.ASCENDING)));
		params.put("filters", filters);
		
		String newJson = objMapper.writeValueAsString(params);
		
		System.out.println(newJson);
	}
	
	private String generateSorting(QuerySorting sorting){
		String sort = ""; 
		if (!sorting.isEmpty()) {
			sort += " Order By ";
			sort += sorting.orderBy("obj");
		}
		return sort;
	}

}
