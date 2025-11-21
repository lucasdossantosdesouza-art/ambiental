package br.gov.ms.imasul.siriema.bo;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import javax.persistence.EntityManager;

import br.com.common.util.logger.Logger;
import br.gov.ms.imasul.siriema.domain.SituacaoOutorga;
import br.gov.ms.imasul.siriema.dto.CalculoDisHidricaDTO;
import br.gov.ms.imasul.siriema.entity.DeclaracaoUso;
import br.gov.ms.imasul.siriema.entity.DeclaracaoUsoImpeditivaCalculoAjusante;
import br.gov.ms.imasul.siriema.entity.MemoriaCalculoCaptacaoSuperficial;
import br.gov.ms.imasul.siriema.entity.MemoriaCalculoLancamento;
import br.gov.ms.imasul.siriema.entity.MemoriaCalculoSuperficial;
import br.gov.ms.imasul.siriema.entity.ProcessoOutorgaDeclaracaoUso;
import br.gov.ms.imasul.siriema.gis.rio.bo.ArvoreRioBO;
import br.gov.ms.imasul.siriema.gis.rio.repository.CalculoDispHidricaRepository;
import br.gov.ms.imasul.siriema.util.NumberUtil;
import br.gov.ms.sgi.crud.exception.SGIException;

public class CalculoDispHidricaAJusanteBO implements Serializable {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	public static final Logger logger =  Logger.getLogger(AnaliseOutorgaBO.class);
	
	CalculoDispHidricaRepository calculoDispHidricaRepository = new CalculoDispHidricaRepository();
	MemoriaCalculoCaptacaoSuperficial memoriaCalculoCaptacaoSuperficial;
	MemoriaCalculoLancamento memoriaCalculoLancamento;
	List<DeclaracaoUso> declaracoesImpeditivas = new ArrayList<DeclaracaoUso>();
	ProcessoOutorgaDeclaracaoUso processoOutorgaDeclaracaoUso;
	
	public MemoriaCalculoSuperficial calculoColetivoAJusante(CalculoDisHidricaDTO disHidricaDTO) throws Exception {
		
		disHidricaDTO.setArvoreRioBO(new ArvoreRioBO(disHidricaDTO));
		disHidricaDTO.setIgnoreBarramento(false);
		
		/*
		 * Buscando todas as declarações que estão A Justante do Ponto Sendo analisado.
		 */
		List<DeclaracaoUso> declaracoesAJusante = disHidricaDTO.getArvoreRioBO().getDeclaracoesAndDistanciaJusantesAoPonto(disHidricaDTO);

		removerDeclaracaoUsoQueEstaoNoProcessoDePreRequisito(disHidricaDTO, declaracoesAJusante);

		printDeclaracoesAJusante(declaracoesAJusante, disHidricaDTO);

		/*
		 * Guardando a memoria de calculo de declaração de uso Analisadas para 
		 * o reaproveiramento do codigo do calculo A montante utilizando o DTO.
		 */
		disHidricaDTO.backupMemoriaCalculoAndDeclaracaoOriginal();

		/*
		 * O calculo coletivo A jusante executa o calculo A montante para todas as 
		 * declarações encontradas A Jusante. Para que possamos reutilizar o 
		 * codigo a montante ja escrito e o seu DTO a declaração 
		 * Originalmente sendo analisada se torna a Declaração A Jusante e mais abaixo 
		 * realizamos um loop nas declarações encontradas a Jusante passando a mesma como 
		 * sendo a Analisada para o calculo a Montante.
		 */
		disHidricaDTO.setDeclaracaoAJusante(disHidricaDTO.getDeclaracaoAnalisada());
		
		for (DeclaracaoUso declaracaoAJusante : declaracoesAJusante) {
			disHidricaDTO.setDeclaracaoAnalisada(declaracaoAJusante);

			logger.debug("\n DURH a Jusante " + declaracaoAJusante.getNumero() + " " + declaracaoAJusante.getTipoPontoInterferencia().getValor());
			disHidricaDTO.getMemoriaCalculoOriginal().getLogBuilder().append("\n DURH a Jusante " + declaracaoAJusante.getNumero() + " " + declaracaoAJusante.getTipoPontoInterferencia().getValor());

			if (declaracaoAJusante.isCaptacaoSuperficial()) {
				calculoColetivoCaptacaoSuperficialAJusante(disHidricaDTO);
				if(disHidricaDTO.getMemoriaCalculoCaptacaoSuperficial() != null && disHidricaDTO.getMemoriaCalculoCaptacaoSuperficial().getArquivoAreaDrenagem() != null) {
					logger.debug(disHidricaDTO.getMemoriaCalculoCaptacaoSuperficial().getArquivoAreaDrenagem());
				}
			} else if(declaracaoAJusante.isLancamento()) {
				calculoColetivoLancamentoAJusante(disHidricaDTO);
				if(disHidricaDTO.getMemoriaCalculoLancamento() != null && disHidricaDTO.getMemoriaCalculoLancamento().getArquivoAreaDrenagem() != null) {
					logger.debug(disHidricaDTO.getMemoriaCalculoLancamento().getArquivoAreaDrenagem());
				}
			}
		}

		saveDeclaracaoUsoImpeditivaCalculoAjusante(disHidricaDTO.getEmSiriema(), disHidricaDTO.getMemoriaCalculoOriginal());
		
		return disHidricaDTO.getMemoriaCalculoOriginal();
	}

	private void printDeclaracoesAJusante(List<DeclaracaoUso> declaracoesAJusante, CalculoDisHidricaDTO disHidricaDTO) {
		if (!declaracoesAJusante.isEmpty()) {
			logger.debug("\n******************************* DURHs a Jusante consideradas no cálculo *******************************");
			disHidricaDTO.getMemoriaCalculoAnalisada().getLogBuilder().append("********** DURHs a Jusante consideradas no cálculo **********");
		} else {
			logger.debug("Não há declarações de Uso a Jusante");
			disHidricaDTO.getMemoriaCalculoAnalisada().getLogBuilder().append("\nNão há declarações de Uso a Jusante");
		}
		for (DeclaracaoUso declaracaoAJusante : declaracoesAJusante) {
			logger.debug("\n" + declaracaoAJusante.getNumero() + " " + declaracaoAJusante.getTipoPontoInterferencia().getValor());
			disHidricaDTO.getMemoriaCalculoAnalisada().getLogBuilder().append("\n" + declaracaoAJusante.getNumero() + " " + declaracaoAJusante.getTipoPontoInterferencia().getValor());
		}
	}

	private void removerDeclaracaoUsoQueEstaoNoProcessoDePreRequisito(CalculoDisHidricaDTO calculoDisHidricaDTO, List<DeclaracaoUso> declaracoesAJusante) {
		String durhsDesconsideradas = "";
		Iterator<DeclaracaoUso> declaracoesUso = declaracoesAJusante.iterator();
		while(declaracoesUso.hasNext()){
			DeclaracaoUso declaracaoUso = declaracoesUso.next();
			if(calculoDisHidricaDTO.getDeclaracoesUsoQueEstaoNoProcessoDePreRequisito().contains(declaracaoUso)){
				durhsDesconsideradas.concat("\n 	" + declaracaoUso.getNumero());
				declaracoesUso.remove();
			}
		}
		if (!durhsDesconsideradas.isEmpty()) {
			calculoDisHidricaDTO.getMemoriaCalculoAnalisada().getLogBuilder().append("\n	-- Declarações de Uso que constam no processo de pré-requisito, desconsideradas: " + durhsDesconsideradas);
		}
	}
	
	public void calculoColetivoCaptacaoSuperficialAJusante(CalculoDisHidricaDTO disHidricaDTO) throws Exception {
		
		memoriaCalculoCaptacaoSuperficial = (MemoriaCalculoCaptacaoSuperficial) 
				calculoDispHidricaRepository.findMemoriaCalculoByDeclaracaoUsoToCalculoAjusante(disHidricaDTO);
		
		if(memoriaCalculoCaptacaoSuperficial == null){
			return;
		}
		
		if(memoriaCalculoCaptacaoSuperficial.getMemoriaCalculoReprovada() != null &&
				memoriaCalculoCaptacaoSuperficial.getMemoriaCalculoReprovada()) {
			return;
		}
		
		disHidricaDTO.setMemoriaCalculoCaptacaoSuperficial(memoriaCalculoCaptacaoSuperficial);
		disHidricaDTO.setMemoriaCalculoLancamento(null);
		
		new CalculoDispHidricaCaptacaoSuperficialAMontanteBO().calculoColetivoAMontanteCaptacaoSuperficial(disHidricaDTO);

		if(!qualitativoColetivoIsSuficiente(memoriaCalculoCaptacaoSuperficial) || !quantitativoColetivoIsSuficiente(memoriaCalculoCaptacaoSuperficial) ) {
			declaracoesImpeditivas.add(disHidricaDTO.getDeclaracaoAnalisada());
		}
	}
	
	public void calculoColetivoLancamentoAJusante(CalculoDisHidricaDTO disHidricaDTO) throws Exception {
		
		logger.debug("\n------ Cálculo Disponibilidade Hídrica A Jusante da {0} ------", disHidricaDTO.getDeclaracaoAJusante().getNumero());
		if (disHidricaDTO.getMemoriaCalculoOriginal() != null) disHidricaDTO.getMemoriaCalculoOriginal().getLogBuilder().append("\n********** Cálculo Disponibilidade Hidrica A Jusante da " + disHidricaDTO.getDeclaracaoAJusante().getNumero() + " **********");
		
		memoriaCalculoLancamento = (MemoriaCalculoLancamento) 
				calculoDispHidricaRepository.findMemoriaCalculoByDeclaracaoUsoToCalculoAjusante(disHidricaDTO);
		
		if (memoriaCalculoLancamento == null) {
			return;
		}
		
		if(memoriaCalculoLancamento.isReprovada()) {
			return;
		}
		
		disHidricaDTO.setMemoriaCalculoLancamento(memoriaCalculoLancamento);
		disHidricaDTO.setMemoriaCalculoCaptacaoSuperficial(null);
		
		new CalculoDispHidricaLancamentoAMontanteBO().calculoColetivoAMontanteLancamento(disHidricaDTO);
		
		if(!qualitativoColetivoIsSuficiente(memoriaCalculoLancamento) || !quantitativoColetivoIsSuficiente(memoriaCalculoLancamento) ) {
			declaracoesImpeditivas.add(disHidricaDTO.getDeclaracaoAnalisada());
		}
	}
	
	public boolean quantitativoColetivoIsSuficiente(MemoriaCalculoSuperficial mcs) {
		if(mcs != null) {
			double Q95 = NumberUtil.getDoubleOrZero(mcs.getVazaoReferencia());
			double resultadoColetivo = NumberUtil.getDoubleOrZero(mcs.getComprometimentoColetivoQuantitativo());
			
			return resultadoColetivo <= ((Q95 / 100) * 70);
		}
		
		return false;
	}
	
	public boolean qualitativoColetivoIsSuficiente(MemoriaCalculoSuperficial mcs) {
		if(mcs == null){
			return false;
		}
		if(mcs.getVazaoRemanescente() == null || mcs.getSomaVazaoIndisponivelMontante() == null){
			return false;
		}
		return(mcs.getVazaoRemanescente() > mcs.getSomaVazaoIndisponivelMontante());
	}
	
	public void saveDeclaracaoUsoImpeditivaCalculoAjusante(EntityManager emSiriema, MemoriaCalculoSuperficial memoriaCalculoSuperficial) {
		List<DeclaracaoUsoImpeditivaCalculoAjusante> declaracoesImpeditivasCalculoAjusante =  new ArrayList<DeclaracaoUsoImpeditivaCalculoAjusante>();
		for (DeclaracaoUso declaracaoUso : declaracoesImpeditivas) {
            processoOutorgaDeclaracaoUso = calculoDispHidricaRepository.findMemoriaProcessoOutorgaDeclaracaoUsoByCalculoAndDeclaracaoUso(emSiriema, declaracaoUso);
            addDeclaracaoUsoImpeditiva(emSiriema, memoriaCalculoSuperficial, declaracoesImpeditivasCalculoAjusante, declaracaoUso);

		}
			deleteAndinsertNewDeclaracaoUsoImpeditivaCalculoAjusante(
					emSiriema, memoriaCalculoSuperficial, declaracoesImpeditivasCalculoAjusante, processoOutorgaDeclaracaoUso);

	}

	private void addDeclaracaoUsoImpeditiva(
			EntityManager emSiriema,
			MemoriaCalculoSuperficial memoriaCalculoSuperficial,
			List<DeclaracaoUsoImpeditivaCalculoAjusante> declaracoesImpeditivas,
			DeclaracaoUso declaracaoUso) {

		ProcessoOutorgaDeclaracaoUso processoOutorgaDeclaracaoUso = 
				new CalculoDispHidricaRepository().findProcessoOutorgaDeclaracaoUsoByDeclaracaoAndSituacaoProcesso(
							emSiriema, SituacaoOutorga.DEFERIDO, declaracaoUso);
		
		DeclaracaoUsoImpeditivaCalculoAjusante declaracaoUsoImpeditivaCalculoAjusante = 
				new DeclaracaoUsoImpeditivaCalculoAjusante(memoriaCalculoSuperficial, processoOutorgaDeclaracaoUso);

		declaracoesImpeditivas.add(declaracaoUsoImpeditivaCalculoAjusante);
	}
	
	private void deleteAndinsertNewDeclaracaoUsoImpeditivaCalculoAjusante(
			EntityManager emSiriema, MemoriaCalculoSuperficial mcs,
			List<DeclaracaoUsoImpeditivaCalculoAjusante> list,
			ProcessoOutorgaDeclaracaoUso processoOutorgaDeclaracaoUso)
			throws SGIException {
		calculoDispHidricaRepository.deleteCollection(emSiriema, mcs, DeclaracaoUsoImpeditivaCalculoAjusante.class);
		mcs.getDeclaracaoUsoImpeditivaCalculoAjusantes().clear();
		
		for (DeclaracaoUsoImpeditivaCalculoAjusante item : list) {
			item.setId(null);
			item.setMemoriaCalculoSuperficial(mcs);
			item.setProcessoOutorgaDeclaracaoUso(processoOutorgaDeclaracaoUso);

	        calculoDispHidricaRepository.insert(emSiriema, item);
		}
	}
}
