package br.gov.ms.imasul.siriema.bo;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.opengis.feature.Feature;

import br.gov.ms.imasul.siriema.domain.TipoAproveitamento;
import br.gov.ms.imasul.siriema.dto.CalculoDisHidricaDTO;
import br.gov.ms.imasul.siriema.entity.DeclaracaoUso;
import br.gov.ms.imasul.siriema.entity.FinalidadeUso;
import br.gov.ms.imasul.siriema.entity.Hidreletrica;
import br.gov.ms.imasul.siriema.entity.MemoriaCalculoCaptacaoSuperficial;
import br.gov.ms.imasul.siriema.entity.MemoriaCalculoDisponibilidadeHidrica;
import br.gov.ms.imasul.siriema.entity.MemoriaCalculoLancamento;
import br.gov.ms.imasul.siriema.entity.MemoriaCalculoSuperficial;
import br.gov.ms.imasul.siriema.entity.ProcessoOutorgaDeclaracaoUso;
import br.gov.ms.imasul.siriema.entity.Projecao;
import br.gov.ms.imasul.siriema.gis.rio.repository.CalculoDispHidricaRepository;
import br.gov.ms.imasul.siriema.util.FileSystemUtil;
import br.gov.ms.imasul.siriema.util.GeoUtil;
import br.gov.ms.sgi.crud.exception.SGIErrorException;
import br.gov.ms.sgi.crud.exception.SGIException;

public class CalculoDispHidricaAMontanteBO implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	public List<String> getNumerosDeclaracaoUsoAndNotDeclaracaoAnalisada(
			List<DeclaracaoUso> declaracoesDoProcesso,
			DeclaracaoUso declaracaoSendoAnalisada) {
		List<String> numeros = new ArrayList<String>();

		for (DeclaracaoUso durh : declaracoesDoProcesso) {
			if (!durh.equals(declaracaoSendoAnalisada)) {
				numeros.add(durh.getNumero());
			}
		}

		return numeros;
	}
	
	public Map<MemoriaCalculoLancamento, Double> construirMapMontanteLancamento(CalculoDisHidricaDTO disHidricaDTO) throws SGIException {
		
		Map<MemoriaCalculoLancamento, Double> mapLancamentosMontante = new HashMap<MemoriaCalculoLancamento, Double>();
		
		for (Map.Entry<DeclaracaoUso, Double> entry : disHidricaDTO.getMapMontante().entrySet()) {
		    if(entry.getKey().isLancamento()) {
		    	
		    	MemoriaCalculoDisponibilidadeHidrica mcdh = disHidricaDTO.getCalculoDispHidricaRepository()
		    							.findMemoriaCalculoByDeclaracaoUso(disHidricaDTO.getEmSiriema(), entry.getKey());
		    	if(mcdh != null){
		    		MemoriaCalculoLancamento mcl = (MemoriaCalculoLancamento) mcdh;
		    		
		    		if(mcl.isReprovada()) {
		    			mapLancamentosMontante.put((MemoriaCalculoLancamento) mcl.getMemoriaCalculoManual(), entry.getValue());
		    		} else {
		    			mapLancamentosMontante.put(mcl, entry.getValue());
		    		}
		    	}
		    }
		}
		
		return mapLancamentosMontante;
	}
	
	public List<MemoriaCalculoCaptacaoSuperficial> construirListMontanteCapSuperficial(CalculoDisHidricaDTO disHidricaDTO) throws SGIException {
		
		List<MemoriaCalculoCaptacaoSuperficial> list = new ArrayList<MemoriaCalculoCaptacaoSuperficial>();
		
		for (Map.Entry<DeclaracaoUso, Double> entry : disHidricaDTO.getMapMontante().entrySet()) {
		    if(entry.getKey().isCaptacaoSuperficial()) {
		    	MemoriaCalculoDisponibilidadeHidrica mcdh = disHidricaDTO.getCalculoDispHidricaRepository()
		    							.findMemoriaCalculoByDeclaracaoUso(disHidricaDTO.getEmSiriema(), entry.getKey());
		    	if(mcdh != null){
		    		MemoriaCalculoCaptacaoSuperficial mccs = (MemoriaCalculoCaptacaoSuperficial) mcdh;
		    		
		    		if(mccs.isReprovada()) {
		    			list.add((MemoriaCalculoCaptacaoSuperficial) mccs.getMemoriaCalculoManual());
		    		} else {
		    			list.add(mccs);
		    		}
		    	}
		    }
		}
		
		return list;
	}
	
	public List<ProcessoOutorgaDeclaracaoUso> construirListProcessoOutorgaDeclaracaoUsoByMap(CalculoDisHidricaDTO disHidricaDTO) throws SGIException {
		
		List<ProcessoOutorgaDeclaracaoUso> list = new ArrayList<ProcessoOutorgaDeclaracaoUso>();
		ProcessoOutorgaDeclaracaoUso podu;
		
		for (Map.Entry<DeclaracaoUso, Double> entry : disHidricaDTO.getMapMontante().entrySet()) {
			
			if(disHidricaDTO.existeBackupMemoriaCalculoAndDeclaracaoOriginal() 
					&& entry.getKey().equals(disHidricaDTO.getDeclaracaoUsoOriginal())) {
				podu = new ProcessoOutorgaDeclaracaoUso(
						disHidricaDTO.getDeclaracaoUsoOriginal(),
						disHidricaDTO.getProcessoOutorga(),
						disHidricaDTO.getMemoriaCalculoOriginal());
			} else {
				podu = disHidricaDTO.getCalculoDispHidricaRepository()
						.findProcessoOutorgaDeclaracaoUsoByDeclaracao(
								disHidricaDTO.getEmSiriema(), entry.getKey(),
								disHidricaDTO.getNumerosDeclaracaoesDoProcesso());
			}
			
			if(podu != null){
    			list.add(podu);
    		}
		}
		
		return list;
	}
	
	public List<ProcessoOutorgaDeclaracaoUso> construirListMontanteBarramentoNaoFioDagua(CalculoDisHidricaDTO disHidricaDTO) throws Exception {
		disHidricaDTO.setIgnoreBarramento(true);
		Map<DeclaracaoUso, Double> mapMontante = getMapMontante(disHidricaDTO);

		removerDeclaracaoUsoQueEstaoNoProcessoDePreRequisito(disHidricaDTO, mapMontante);

		List<ProcessoOutorgaDeclaracaoUso> list = new ArrayList<ProcessoOutorgaDeclaracaoUso>();
		
		for (Map.Entry<DeclaracaoUso, Double> entry : mapMontante.entrySet()) {
		    if(entry.getKey().isBarramento()) {
		    	
		    	FinalidadeUso finalidadeUso = entry.getKey().getFinalidadeUso();
		    	
		    	if((finalidadeUso instanceof Hidreletrica) && !finalidadeUso.<Hidreletrica> self().getTipoAproveitamento().equals(TipoAproveitamento.FIODAGUA)){
					ProcessoOutorgaDeclaracaoUso podu = new CalculoDispHidricaRepository()
							.findProcessoOutorgaDeclaracaoUsoByDeclaracao(disHidricaDTO.getEmSiriema(), entry.getKey(), disHidricaDTO.getNumerosDeclaracaoesDoProcesso());
		    		if(podu != null){
		    			list.add(podu);
		    		}
		    	}
		    }
		}
		
		return list;
	}
	
	private Map<DeclaracaoUso, Double> getMapMontante(
			CalculoDisHidricaDTO disHidricaDTO) throws SGIErrorException, Exception{
		try {
			Feature feature = getFeaturesAreaDrenagem(disHidricaDTO.getMemoriaCalculoAnalisada(), disHidricaDTO.getGeoUtil());
			
			return disHidricaDTO.getArvoreRioBO().getDeclaraoesUsoDistancia(feature,
					disHidricaDTO.getMemoriaCalculoAnalisada().getProjecaoArquivoAreaDrenagem(),
					disHidricaDTO.getDeclaracaoAnalisada(),
					disHidricaDTO.getDeclaracaoAJusante(),
					disHidricaDTO.getIgnoreBarramento(),
					disHidricaDTO.getNumerosDeclaracaoesDoProcesso());
		} catch (FileNotFoundException e) {
			e.printStackTrace();
			throw new SGIErrorException("Erro ao processar o arquivo da Área de Drenagem para a Declaração "+disHidricaDTO.getDeclaracaoAnalisada().getNumero() +": "+e.getMessage());
		} 
	}
	
	public void carregaDeclaracoesUsoAMontante(CalculoDisHidricaDTO calculoDisHidricaDTO) throws Exception {
		calculoDisHidricaDTO.setIgnoreBarramento(false);
		Map<DeclaracaoUso, Double> mapMontante = getMapMontante(calculoDisHidricaDTO);
		removerDeclaracaoUsoQueEstaoNoProcessoDePreRequisito(calculoDisHidricaDTO, mapMontante);
		calculoDisHidricaDTO.setMapMontante(mapMontante);
		
	}

	private void removerDeclaracaoUsoQueEstaoNoProcessoDePreRequisito(CalculoDisHidricaDTO calculoDisHidricaDTO, Map<DeclaracaoUso, Double> mapMontante) {
		for(DeclaracaoUso declaracaoUso : calculoDisHidricaDTO.getDeclaracoesUsoQueEstaoNoProcessoDePreRequisito()){
			if(mapMontante.containsKey(declaracaoUso)){
				mapMontante.remove(declaracaoUso);
			}
		}
	}

	protected void construirListasAndMapsParaCalculosDeDispHidrica(CalculoDisHidricaDTO calculoDisHidricaDTO) throws Exception {
		calculoDisHidricaDTO.setMapMontanteLancamento(construirMapMontanteLancamento(calculoDisHidricaDTO));
		calculoDisHidricaDTO.setListMontanteCaptacaoSuperficial(construirListMontanteCapSuperficial(calculoDisHidricaDTO));
		calculoDisHidricaDTO.setListDURHMontante(construirListProcessoOutorgaDeclaracaoUsoByMap(calculoDisHidricaDTO));
		calculoDisHidricaDTO.setListMontanteBarramentoNaoFioDagua(construirListMontanteBarramentoNaoFioDagua(calculoDisHidricaDTO));
	}
	
	private Feature getFeaturesAreaDrenagem(MemoriaCalculoSuperficial mccs, GeoUtil geoUtil) throws SGIException, FileNotFoundException {
		List<Feature> features = getFeicoesFromArquivo(mccs.getArquivoAreaDrenagem(), mccs.getProjecaoArquivoAreaDrenagem(), geoUtil);
		
		if(features.size() > 1) {
			throw new SGIErrorException("O Arquivo Shape informado tem mais de uma camada.");
		}
		return features.get(0);
	}
	
	private List<Feature> getFeicoesFromArquivo(String arquivo, Projecao projecaoShape, GeoUtil geoUtil) throws SGIException, FileNotFoundException {
		try {
			File arquivoShape = FileSystemUtil.getFileFromURL(arquivo);

			if (projecaoShape == null || projecaoShape.getWkt() == null) {
				throw new SGIErrorException("A projeção não foi informada ou não possui uma definição associada.");
			}
			
			List<Feature> features = geoUtil.listFeatures(geoUtil.getZipDataStore(arquivoShape));
			return features;

		} catch (FileNotFoundException e) {
			throw new FileNotFoundException("Não foi possível carregar seu arquivo shape, ele pode ter sido substituído e não ter sido processado. É necessário anexá-lo novamente antes de um novo processamento.");
		} catch (IOException e) {
			e.printStackTrace();
			throw new SGIErrorException("Ocorreu um erro durante a fase de processamento do arquivo ZIP. É possível que o formato seja inválido ou o arquivo esteja corrompido.");
		} catch (Exception e) {
			e.printStackTrace();
			throw new SGIErrorException("Não foi possível carregar as feções a partir de seus arquivos shape. Certifique-se de que o formato é válido e que não esteja corrompido.");
		}
	}
}
