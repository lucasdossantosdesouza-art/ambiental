package br.gov.ms.imasul.siriema.integracao.bo;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.EnumSet;
import java.util.List;

import org.apache.commons.lang.BooleanUtils;
import org.javers.common.collections.Lists;

import br.gov.ms.imasul.siriema.bo.ICarBO;
import br.gov.ms.imasul.siriema.domain.ClasseAreaImovel;
import br.gov.ms.imasul.siriema.domain.TipoAlternativaCompensacaoCar;
import br.gov.ms.imasul.siriema.domain.TipoAreaDocumentoComprobatorio;
import br.gov.ms.imasul.siriema.entity.AlternativaCompensacaoCar;
import br.gov.ms.imasul.siriema.entity.AreaImovel;
import br.gov.ms.imasul.siriema.entity.CAR;
import br.gov.ms.imasul.siriema.entity.DocumentoComprobatorioCar;
import br.gov.ms.imasul.siriema.entity.PradeCar;
import br.gov.ms.imasul.siriema.integracao.wrapper.InformacaoWrapper;
import br.gov.ms.imasul.siriema.integracao.wrapper.enums.CodRespEnum;
import br.gov.ms.imasul.siriema.util.DateUtil;

public class InformacaoBO implements Serializable{
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private ICarBO carBO;
	
	public InformacaoBO(ICarBO carBO) {
		this.carBO = carBO;
	}
	
	public List<InformacaoWrapper> getListInformacaoWrapper(CAR car) {
		
		List<InformacaoWrapper> list = new ArrayList<InformacaoWrapper>();
		list.add(newInformacaoWrapper(CodRespEnum.DESEJA_ADERIR_PRA, car.getAceitoTermoAdesaoPRA()));
		
		getInformacaoDeficitReservaLegal(car, list);
		
		getInformacaoTAC(car, list);
		
		list.add(newInformacaoWrapper(CodRespEnum.EXISTE_INFRACAO, car.getPossuiMultasEmAberto()));
		
		getInformacaoAreaRemanescente(car, list);
		
		//getInformacaoAreaRPPN(car, list);
		
		list.add(newInformacaoWrapper(CodRespEnum.POSSUI_CRF, car.getPossuiTituloCotaReservaLegal()));
		
		getInformacaoReservaLegalTemporalidade(car, list);
		
		list.add(newInformacaoWrapper(CodRespEnum.TAMANHO_ALTERADO_APOS_2008, car.getImovel().getAreaTotalDiferenteAnteriorMarco()));
		if(BooleanUtils.isTrue(car.getImovel().getAreaTotalDiferenteAnteriorMarco())){
			list.add(newInformacaoWrapper(CodRespEnum.TAMANHO_ALTERADO_APOS_2008_AREA, car.getImovel().getAreaTotalAnteriorMarco().toString()));
		}
		
		getInformacaoPrada(car, list);
		
		return list;
	}

	private void getInformacaoPrada(CAR car, List<InformacaoWrapper> list) {
		List<PradeCar> pradeCars = carBO.getPradesCar(car);
		
		if(pradeCars != null && !pradeCars.isEmpty()){
			list.add(newInformacaoWrapper(CodRespEnum.EXISTE_PRAD, true));

			list.add(newInformacaoWrapper(CodRespEnum.EXISTE_PRAD_ORGAO, false));
			list.add(newInformacaoWrapper(CodRespEnum.EXISTE_PRAD_DATA_ASSINATURA, false));
			list.add(newInformacaoWrapper(CodRespEnum.EXISTE_PRAD_DATA_ENCERRAMENTO, false));
		}else{
			list.add(newInformacaoWrapper(CodRespEnum.EXISTE_PRAD, false));
		}
	}

	private void getInformacaoReservaLegalTemporalidade(CAR car,
			List<InformacaoWrapper> list) {
		InformacaoWrapper informacaoWrapper = new InformacaoWrapper(CodRespEnum.RL_TEMPORALIDADE);
		String resposta = car.getImovel().getPeriodoReservaLegal() != null ? car.getImovel().getPeriodoReservaLegal().getCodigoSICAR() : "NAO_INFORMADO";
		informacaoWrapper.getRespostas().add(resposta);
		list.add(informacaoWrapper);
	}

	private void getInformacaoDeficitReservaLegal(CAR car,
			List<InformacaoWrapper> list) {
		if(car.getRegularizacaoPassivoRL()!= null && car.getRegularizacaoPassivoRL().getPossuiPassivoRL()){
			list.add(newInformacaoWrapper(CodRespEnum.POSSUI_DEFICIT_RL, true));
			InformacaoWrapper info = new InformacaoWrapper(CodRespEnum.POSSUI_DEFICIT_RL_REGULARIZAR);
			InformacaoWrapper informacaoWrapperCompesacao = new InformacaoWrapper(CodRespEnum.POSSUI_DEFICIT_RL_COMPENSAR);
			if(BooleanUtils.isTrue(car.getRegularizacaoPassivoRL().getCompensacao())){
				info.getRespostas().add("COMPENSAR_RL");
				for(AlternativaCompensacaoCar acc: car.getAlternativasCompensacaoCar()){
					if(acc.getTipoAlternativaCompensacaoCar().equals(TipoAlternativaCompensacaoCar.AQUISICAO_DE_COTA_DE_RESERVA_AMBIENTAL_ESTADUAL_CRAE)){
						informacaoWrapperCompesacao.getRespostas().add("ADQUIRIR_CRA");
					}else if(acc.getTipoAlternativaCompensacaoCar().equals(TipoAlternativaCompensacaoCar.DOACAO_DE_AREA_LOCALIZADA_EM_UNIDADE_DE_CONSERVACAO)){
						informacaoWrapperCompesacao.getRespostas().add("DOAR_INTERIOR_UNIDADE_CONSERVACAO ");
					}
				}
			}
			
			if(informacaoWrapperCompesacao.getRespostas().isEmpty()){
				informacaoWrapperCompesacao.getRespostas().add("SEM_COMPENSACAO");
			}
			
			if(BooleanUtils.isTrue(car.getRegularizacaoPassivoRL().getRecomposicao())){
				info.getRespostas().add("RECOMPOR_RL");
			}
			
			if(BooleanUtils.isTrue(car.getRegularizacaoPassivoRL().getRegeracaoVegetacaoNativa())){
				info.getRespostas().add("PERMITIR_REGENERACAO");
			}
			list.add(informacaoWrapperCompesacao);
			
			list.add(info);
		}else{
			list.add(newInformacaoWrapper(CodRespEnum.POSSUI_DEFICIT_RL, false));
		}
	}

	private void getInformacaoTAC(CAR car, List<InformacaoWrapper> list) {
		if(BooleanUtils.isTrue(car.getExisteTermoAjusteConduta())){
			list.add(newInformacaoWrapper(CodRespEnum.EXISTE_TAC, true));
			list.add(newInformacaoWrapper(CodRespEnum.EXISTE_TAC_ORGAO, car.getTermoAjusteConduta().getOrgao().getNome()));
			list.add(newInformacaoWrapper(CodRespEnum.EXISTE_TAC_DATA_ASSINATURA, getData(car.getTermoAjusteConduta().getDataAssinatura())));
			list.add(newInformacaoWrapper(CodRespEnum.EXISTE_TAC_DATA_ENCERRAMENTO, getData(car.getTermoAjusteConduta().getDataEncerramento())));
		}else{
			list.add(newInformacaoWrapper(CodRespEnum.EXISTE_TAC, false));
		}
	}

	private String getData(Date data) {
		return data != null ? DateUtil.format(data, IntegracaoBO.SIMPLE_DATE_FORMAT) : ""; 
	}

	private void getInformacaoAreaRemanescente(CAR car,
			List<InformacaoWrapper> list) {
		List<AreaImovel> areasImoveis = carBO.getAreaImovelByClasseAndCar(car, EnumSet.of(ClasseAreaImovel.REMANESCENTE_DE_VEGETACAO_NATIVA));
		
		Boolean possuiExcedente = false;
		if(!areasImoveis.isEmpty()){
			possuiExcedente = areasImoveis.get(0).getArea() > carBO.getAreaReservaLegalExigidaLei(car.getImovel());
		}
		
		list.add(newInformacaoWrapper(CodRespEnum.POSSUI_EXCEDENTE_VEGETACAO_NATIVA, possuiExcedente));
		if(BooleanUtils.isTrue(possuiExcedente)){
			InformacaoWrapper informacaoWrapperServidao = new InformacaoWrapper(CodRespEnum.POSSUI_EXCEDENTE_VEGETACAO_NATIVA_FAZER);
			if(carBO.getAreaImovelByClasseAndCar(car, EnumSet.of(ClasseAreaImovel.SERVIDAO_AMBIENTAL)).isEmpty()){
				informacaoWrapperServidao.getRespostas().add("CONSTITUIR_SERVIDAO_AMBIENTAL");
			}
			
//			if(carBO.getAreaImovelByClasseAndCar(car, EnumSet.of(ClasseAreaImovel.AREA_PARA_CONSTITUICAO_DE_CRAE)).isEmpty()){
//				informacaoWrapperServidao.getRespostas().add("EMITIR_CRA");
//			}
			
			if(informacaoWrapperServidao.getRespostas().isEmpty()){
				informacaoWrapperServidao.getRespostas().add("UTILIZAR_OUTROS_FINS");
			}
			list.add(informacaoWrapperServidao);
		}
	}

	private void getInformacaoAreaRPPN(CAR car, List<InformacaoWrapper> list) {
//		List<AreaImovel> areaRPPN = carBO.getAreaImovelByClasseAndCar(car, EnumSet.of(ClasseAreaImovel.AREA_DE_RESERVA_PARTICULAR_DE_PATRIMONIO_NATURAL));
//		if(!areaRPPN.isEmpty()){
//			list.add(newInformacaoWrapper(CodRespEnum.EXISTE_RPPN, true));
//			for (DocumentoComprobatorioCar documento : car.getDocumentoComprobatorioCares()) {
//				if(documento.getTipoArea().equals(TipoAreaDocumentoComprobatorio.RESERVA_PARTICULAR_DE_PATRIMONIO_NATURAL_RPPN)){
//					list.add(newInformacaoWrapper(CodRespEnum.EXISTE_RPPN_DATA_PUBLICACAO, DateUtil.format(documento.getDataPublicacaoRPPN(), IntegracaoBO.SIMPLE_DATE_FORMAT)));
//					list.add(newInformacaoWrapper(CodRespEnum.EXISTE_RPPN_AREA, areaRPPN.get(0).getArea().toString()));
//					list.add(newInformacaoWrapper(CodRespEnum.EXISTE_RPPN_NUMERO, documento.getNumeroDecretoPortariaRPPN()));
//				}
//			}
//
//		}else{
			//list.add(newInformacaoWrapper(CodRespEnum.EXISTE_RPPN, false));
//		}
	}
	
	private InformacaoWrapper newInformacaoWrapper(CodRespEnum codResp, Boolean resposta) {
		String resp = BooleanUtils.isTrue(resposta) ? "Sim" : "Não";
		return new InformacaoWrapper(codResp, Lists.asList(resp));
	}
	
	private InformacaoWrapper newInformacaoWrapper(CodRespEnum codResp, String... resposta) {
		return new InformacaoWrapper(codResp, Lists.asList(resposta));
	}
}
