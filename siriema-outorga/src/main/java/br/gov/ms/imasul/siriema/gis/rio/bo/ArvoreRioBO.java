package br.gov.ms.imasul.siriema.gis.rio.bo;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Stack;

import javax.persistence.EntityManager;

import org.apache.log4j.Logger;
import org.jfree.util.Log;
import org.opengis.feature.Feature;

import br.gov.ms.imasul.siriema.bo.PontoInterferenciaBO;
import br.gov.ms.imasul.siriema.domain.TipoAproveitamento;
import br.gov.ms.imasul.siriema.domain.TipoPontoInterferencia;
import br.gov.ms.imasul.siriema.dto.CalculoDisHidricaDTO;
import br.gov.ms.imasul.siriema.entity.Barramento;
import br.gov.ms.imasul.siriema.entity.CorpoDagua;
import br.gov.ms.imasul.siriema.entity.DeclaracaoUso;
import br.gov.ms.imasul.siriema.entity.FinalidadeUso;
import br.gov.ms.imasul.siriema.entity.Hidreletrica;
import br.gov.ms.imasul.siriema.entity.Projecao;
import br.gov.ms.imasul.siriema.gis.rio.entity.Aresta;
import br.gov.ms.imasul.siriema.gis.rio.entity.TrechoRio;
import br.gov.ms.imasul.siriema.gis.rio.exception.BarramentoNaoFioDaguaEncontradoException;
import br.gov.ms.imasul.siriema.gis.rio.repository.ArvoreRioRepository;

public class ArvoreRioBO implements Serializable{
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	private ArvoreRioRepository repository = new ArvoreRioRepository();
	
	private EntityManager emGis;
	
	private EntityManager emSiriema;
	
	public ArvoreRioBO(EntityManager emGis, EntityManager emSiriema) {
		this.emGis = emGis;
		this.emSiriema = emSiriema;
	}
	
	public ArvoreRioBO(CalculoDisHidricaDTO disHidricaDTO) {
		this.emGis = disHidricaDTO.getEmGis();
		this.emSiriema = disHidricaDTO.getEmSiriema();
	}
	
	/**
	 *	Recebe uma ï¿½rea de drenagem e a DURH sendo analisada e retorna um Map com as declaraï¿½ï¿½es que estï¿½o contida dentro da ï¿½rea de drenagem e a distancia
	 *	de cada uma atï¿½ a DURH sendo analisada
	 * 
	 * @param featuresAreaDrenagem
	 * @param projecao 
	 * @param declaracaoSendoAnalisada
	 * @return
	 * @throws Exception 
	 */
	public Map<DeclaracaoUso, Double> getDeclaraoesUsoDistancia(
				Feature featuresAreaDrenagem, Projecao projecaoAreaDrenagem, 
				DeclaracaoUso declaracaoSendoAnalisada, DeclaracaoUso declaracaoUsoJusante, 
				boolean ignoreBarramento, List<String> numerosDeclaracoesDoProcesso) throws Exception{
		try {
			List<String> numeroDasDeclaracoesNoGis = repository.findDeclaracoesByAreaDeDrenagem(emGis, featuresAreaDrenagem, projecaoAreaDrenagem);
			
			List<DeclaracaoUso> listDeclaracoesNoSiriema = repository.getDeclaracoesDoSiriemaByNumeros(emSiriema, declaracaoSendoAnalisada, numeroDasDeclaracoesNoGis, numerosDeclaracoesDoProcesso);
			
			List<DeclaracaoUso> declaracoesQueEstaoDentroDaAreaDeDrenagem = repository.removeDeclaracoesForaDaAreaDeDrenagem(emGis, listDeclaracoesNoSiriema, featuresAreaDrenagem, projecaoAreaDrenagem);
			
			if(declaracaoUsoJusante != null){
				declaracoesQueEstaoDentroDaAreaDeDrenagem.add(declaracaoUsoJusante);
			}
			
			Map<DeclaracaoUso, Double> declaracaoUsoDistancia = new HashMap<DeclaracaoUso, Double>();
			
			validaSeTemBarramentoNaoFioDaguaNoRio(declaracaoSendoAnalisada, declaracoesQueEstaoDentroDaAreaDeDrenagem, numerosDeclaracoesDoProcesso);
			
			for(DeclaracaoUso durhEncontrada: declaracoesQueEstaoDentroDaAreaDeDrenagem){
				if(!durhEncontrada.equals(declaracaoSendoAnalisada) && durhEncontrada.getPontoInterferencia().getCorpoDagua().getGeometry() != null){
					try {
						declaracaoUsoDistancia.put(durhEncontrada, processaDistanciaEntreDeclaracoesDescendoRio(durhEncontrada, declaracaoSendoAnalisada, ignoreBarramento));
					} catch (BarramentoNaoFioDaguaEncontradoException e) {
						Logger.getLogger(getClass()).error(e.getMessage(), e);
					}
				}
			}
			
			return declaracaoUsoDistancia;
		} catch (Exception e) {
			e.printStackTrace();
			throw new Exception("Ocorreu um erro ao recuperar as distancias entre as DURHs: "+e.getMessage());
		}
		
	}
	
	private void validaSeTemBarramentoNaoFioDaguaNoRio(
			DeclaracaoUso declaracaoSendoAnalisada,
			List<DeclaracaoUso> declaracoesDentroDaAreaDrenagem,
			List<String> numerosDeclaracoesDoProcesso) {
		
		CorpoDagua corpoDagua = declaracaoSendoAnalisada.getPontoInterferencia().getCorpoDagua();
		
		if(corpoDagua != null && corpoDagua.getGeometry() != null){
			
			List<DeclaracaoUso> declaracoesNoRioDaDeclaracaoEmAnalise = repository.getDeclaracoesByCorpoDagua(emSiriema, emGis, corpoDagua.getGeometry(), declaracaoSendoAnalisada, null, false, numerosDeclaracoesDoProcesso);
			
			/**
			 * Caso exista Barramento que nï¿½o seja Fio D'agua no Rio da declaraï¿½ï¿½o em analise
			 * o que estiver acima dele serï¿½ desconsiderado
			 */
			List<DeclaracaoUso> novasDeclaracoes = new ArrayList<DeclaracaoUso>();
			
			if(declaracoesNoRioDaDeclaracaoEmAnalise == null) {
				return;
			}
			
			for(int i = declaracoesNoRioDaDeclaracaoEmAnalise.size() - 1 ; i >= 0; --i){
				DeclaracaoUso durh = declaracoesNoRioDaDeclaracaoEmAnalise.get(i);
				if(ehBarramentoNaoFioDagua(durh)){
					break;
				}
				novasDeclaracoes.add(durh);
			}
			if(novasDeclaracoes.size() == declaracoesNoRioDaDeclaracaoEmAnalise.size()){
				return;
			}else{
				declaracoesDentroDaAreaDrenagem.clear();
				if(!novasDeclaracoes.isEmpty()){
					declaracoesDentroDaAreaDrenagem.addAll(novasDeclaracoes);
				}
			}
		}
	}
	
	private boolean ehBarramentoNaoFioDagua(DeclaracaoUso declaracaoUso){
		if(declaracaoUso.getPontoInterferencia() instanceof Barramento){
			Barramento barramento = (Barramento) declaracaoUso.getPontoInterferencia();
			
			if(barramento.getArmazenamentoAgua() != null && barramento.getArmazenamentoAgua()){
				return true;
			}
			
			if(declaracaoUso.getFinalidadeUso() != null && declaracaoUso.getFinalidadeUso() instanceof Hidreletrica){
				return !((Hidreletrica)declaracaoUso.getFinalidadeUso()).getTipoAproveitamento().equals(TipoAproveitamento.FIODAGUA);
			}
		}
		
		return false;
	}

	public Double processaDistanciaEntreDeclaracoesDescendoRio(DeclaracaoUso declaracaoUsoAcima, DeclaracaoUso declaracaoUsoAbaixo, boolean ignoreBarramento) throws BarramentoNaoFioDaguaEncontradoException, Exception{
		try { 
			TrechoRio trechoRioDaDeclaracaoUsoAcima = repository.getTrechoDeRioByDeclaracao(emGis, declaracaoUsoAcima);
			TrechoRio trechoRioDaDeclaracaoUsoAbaixo = repository.getTrechoDeRioByDeclaracao(emGis, declaracaoUsoAbaixo);
			
			Aresta arestaRioDeclaracaoUsoAcima = repository.getArestaByCorpoDagua(emGis, trechoRioDaDeclaracaoUsoAcima);
			Aresta arestaRioDeclaracaoUsoAbaixo = repository.getArestaByCorpoDagua(emGis, trechoRioDaDeclaracaoUsoAbaixo);
			
			///calcula a distancia do ponto da declaracao de uso para o no de origem do rio
			Double distanciaDaDeclaracaoAbaixoParaAOrigem = calculaDistanciaDaDURHDoNoDeOrigem(declaracaoUsoAbaixo, arestaRioDeclaracaoUsoAbaixo);
			
			//calcula a distancia do ponto da declaracao de uso para o no de destino do rio
			Double distanciaDaDeclaracaoAbaixoParaODestino = calculaDistanciaDaDURHDoNoDeDestino(declaracaoUsoAcima, arestaRioDeclaracaoUsoAcima);
			
			/**
			 * Inicia o calculo da distancia com a soma da distancia do ponto da primeira declaracao para o no de origem e o ponto da
			 * segunda declaracao para o no de destino. Exemplo: Se o ponto da declaracao que esta abaixo esta no meio do Rio e a
			 * declaracao que esta acima tambem esta no meio do Rio, a distancia calculada sera a soma das duas metades do comprimento de cada Rio.
			 */
			Double distanciaCalculada = distanciaDaDeclaracaoAbaixoParaAOrigem + distanciaDaDeclaracaoAbaixoParaODestino;
			
			//caso as duas declaracoes estao no mesmo trecho de rio
			if(trechoRioDaDeclaracaoUsoAbaixo.getId().equals(trechoRioDaDeclaracaoUsoAcima.getId())){
				return getComprimento(trechoRioDaDeclaracaoUsoAbaixo) - distanciaCalculada;
			}
			
			
			distanciaCalculada += calculaDistanciaDescendoArvoreDeRios(trechoRioDaDeclaracaoUsoAcima, trechoRioDaDeclaracaoUsoAbaixo, ignoreBarramento);
			
			
			return distanciaCalculada;
		} catch (BarramentoNaoFioDaguaEncontradoException e) {
			throw new BarramentoNaoFioDaguaEncontradoException("Barramento Encontrado, distancia para essa DURH foi desconsiderada: "+declaracaoUsoAcima.getNumero());
		} catch (Exception e) {
			e.printStackTrace();
			throw new Exception("Ocorreu um erro ao calcular a distancia entre as DURHs (Acima: " + declaracaoUsoAcima.getNumero() + ", Abaixo: " + declaracaoUsoAbaixo.getNumero()+") encontradas na área de Drenagem\nVerifique se o rio encontrado tem mais de uma linha dentro da area de drenagem, isso gera erro na leitura/conversão no cálculo da distância dos pontos (nodos da aresta do trecho do rio)\n"+e.getMessage());
		}
	}

	private Double calculaDistanciaDescendoArvoreDeRios(
			TrechoRio trechoRioDaDeclaracaoUsoAcima,
			TrechoRio trechoRioDaDeclaracaoUsoAbaixo, boolean ignoreBarramento) throws BarramentoNaoFioDaguaEncontradoException, Exception {
		
		Double distanciaAteOEncontroDoRio = 0.0;
		int quantidadeAPercorrer = 5;
		
		Stack<TrechoRio> proximosRiosAbaixoAPartirDaDURHAcima = new Stack<>();
		
		TrechoRio trechoAtualAcima = trechoRioDaDeclaracaoUsoAcima;
		
		boolean achouEncontroRios = false;
		
		while (!achouEncontroRios) {
			
			for(int i = 0; i < quantidadeAPercorrer ; i++){
				proximosRiosAbaixoAPartirDaDURHAcima.add(trechoAtualAcima);
				trechoAtualAcima = repository.getProximo(emGis, trechoAtualAcima);
				if(trechoAtualAcima == null){
					Log.error("O Trecho de rio "+trechoRioDaDeclaracaoUsoAbaixo.getId()+" não encontrou o trecho de rio "+trechoRioDaDeclaracaoUsoAcima.getId()+" que está acima");
					return 0.0;
				}
			}
			
			TrechoRio trechoAtualAbaixo = trechoRioDaDeclaracaoUsoAbaixo;
			distanciaAteOEncontroDoRio = 0.0d;
			for(int i = 0 ; i < quantidadeAPercorrer; i++){
				if(proximosRiosAbaixoAPartirDaDURHAcima.contains(trechoAtualAbaixo)){
					achouEncontroRios = true;
					while(!proximosRiosAbaixoAPartirDaDURHAcima.lastElement().equals(trechoAtualAbaixo)){
						proximosRiosAbaixoAPartirDaDURHAcima.pop();
					}
					
					//Nï¿½o ï¿½ necessï¿½rio utilizar o comprimento do rio onde os laï¿½os se encontram
					TrechoRio ultimoRio = proximosRiosAbaixoAPartirDaDURHAcima.pop();
					
					if(distanciaAteOEncontroDoRio > 0){
						distanciaAteOEncontroDoRio -= getComprimento(ultimoRio);
					}
					
					for(TrechoRio trecho: proximosRiosAbaixoAPartirDaDURHAcima){
						
						if(!ignoreBarramento){
							if(repository.temBarramentoNaoFioDaguaNoRio(emSiriema, trecho)){
								throw new BarramentoNaoFioDaguaEncontradoException();
							}
						}
						
						//Somente serï¿½ somada a partir do segundo trecho de Rio
						if(!trecho.equals(trechoRioDaDeclaracaoUsoAcima)){
							distanciaAteOEncontroDoRio += getComprimento(trecho);
						}
					}
					
					break;
				}
				
				trechoAtualAbaixo = repository.getProximo(emGis, trechoAtualAbaixo);
				distanciaAteOEncontroDoRio += getComprimento(trechoAtualAbaixo);
			}
			quantidadeAPercorrer += quantidadeAPercorrer;
		}
		
		return distanciaAteOEncontroDoRio;
	}

	private Double getComprimento(TrechoRio trechoRio) {
		if(trechoRio == null || trechoRio.getComprimento() == null){
			return 0.0;
		}
		return trechoRio.getComprimento();
	}
	
	private Double calculaDistanciaDaDURHDoNoDeOrigem(DeclaracaoUso declaracaoUso, Aresta aresta){
		Float stLocale1 = repository.getStLineLocatePoint(emGis, aresta.getRio().getThe_geom(), aresta.getOrigem().getCoordenada());
		Float stLocale2 = repository.getStLineLocatePoint(emGis, aresta.getRio().getThe_geom(), getPontoByDURH(declaracaoUso));
		
			Double distanciaDoNoOrigem = repository.getDistanceByPoints(emGis, aresta.getRio().getThe_geom(), stLocale1, stLocale2);
			
			distanciaDoNoOrigem -= aresta.getRio().getComprimento();
			
			if(distanciaDoNoOrigem < 0){
				distanciaDoNoOrigem *= -1;
			}
			
		return distanciaDoNoOrigem;
	}
	
	private Double calculaDistanciaDaDURHDoNoDeDestino(DeclaracaoUso declaracaoUso, Aresta aresta){
		Float stLocale1 = repository.getStLineLocatePoint(emGis, aresta.getRio().getThe_geom(), aresta.getDestino().getCoordenada());
		Float stLocale2 = repository.getStLineLocatePoint(emGis, aresta.getRio().getThe_geom(), getPontoByDURH(declaracaoUso));
		
		return repository.getDistanceByPoints(emGis, aresta.getRio().getThe_geom(), stLocale2, stLocale1);
	}
	
	/**
	 * Retorna um Map de declaraï¿½ï¿½es de uso subindo o rio, a partir da declaraï¿½ï¿½o de uso atual.
	 * 
	 * @param declaracaoUso declaraï¿½ï¿½o de uso que estï¿½ sendo analisada
	 * @param ignoreBarramento informa se irï¿½ ignorar os barramentos que nï¿½o seja do tipo Fio Dagua, caso seja <b>true</b> o mï¿½todo irï¿½ retornar todas as declaraï¿½ï¿½es subindo o rio
	 * @return  <code>Map</code>
	 */
	public List<DeclaracaoUso> getDeclaracoesAndDistanciaJusantesAoPonto(CalculoDisHidricaDTO disHidricaDTO) {
		
		List<DeclaracaoUso> listDeclaracoesJusante = new ArrayList<DeclaracaoUso>();
		TrechoRio trechoRio = repository.getTrechoDeRioByDeclaracao(emGis, disHidricaDTO.getDeclaracaoAnalisada());

		Aresta aresta = repository.getArestaByCorpoDagua(emGis, trechoRio);
		
		Boolean concluido = false;
		
		while(trechoRio != null && concluido == false) {
			
			concluido = processaDeclaracoesJusante(
					disHidricaDTO.getDeclaracaoAnalisada(),
					listDeclaracoesJusante, aresta,
					disHidricaDTO.getIgnoreBarramento(),
					disHidricaDTO.getNumerosDeclaracaoesDoProcesso());
			
			if(!concluido) {
				trechoRio = repository.getProximo(emGis, trechoRio);
				if(trechoRio != null) {
					aresta = repository.getArestaByCorpoDagua(emGis, trechoRio);
				}
			}
		}
		
		return listDeclaracoesJusante;
	}
	
	private Boolean processaDeclaracoesJusante(DeclaracaoUso declaracaoInicial, 
			List<DeclaracaoUso> listDeclaracoesJusante, Aresta aresta, 
			boolean ignoreBarramento, List<String> numerosDeclaracoesDoProcesso) {
		
		List<DeclaracaoUso> declaracoesByCorpoDagua = repository.getDeclaracoesByCorpoDagua(emSiriema, emGis, aresta.getRio().getId(), declaracaoInicial, null, true, numerosDeclaracoesDoProcesso);

		if(declaracoesByCorpoDagua == null){
			return false;
		}
		
		for (DeclaracaoUso declaracaoUso : declaracoesByCorpoDagua) {
			if(!declaracaoUso.equals(declaracaoInicial)){
				if(!ignoreBarramento && declaracaoUso.getTipoPontoInterferencia().equals(TipoPontoInterferencia.BARRAMENTO)){
					FinalidadeUso finalidadeUso = declaracaoUso.getFinalidadeUso();
					if(finalidadeUso instanceof Hidreletrica && !finalidadeUso.<Hidreletrica>self().getTipoAproveitamento().equals(TipoAproveitamento.FIODAGUA)){
						return true;
					}
				}
				
				if(!listDeclaracoesJusante.contains(declaracaoUso)) {
					listDeclaracoesJusante.add(declaracaoUso);
				}
			}
		}
		
		return false;
	}
	
	private String getPontoByDURH(DeclaracaoUso declaracaoUso) {
		return repository.getGeometry(emGis, new PontoInterferenciaBO().getPontoInterferenciaWKT(declaracaoUso.getPontoInterferencia()));
	}
}
