package br.com.nexen.florestal.facade.insert;

import java.util.Collection;
import java.util.Hashtable;
import java.util.Map;

import br.com.nexen.florestal.model.detalhe.BateriaForno;
import br.com.nexen.florestal.model.detalhe.CarvoariaFonteMateriaPrimaCarvoaria;
import br.com.nexen.florestal.model.detalhe.CarvoariaTipoForno;
import br.com.nexen.florestal.util.SessionCollectionUtil;
import br.com.nexen.xfweb.exception.FacadeErrorException;
import br.com.nexen.xfweb.exception.FacadeException;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.exception.FacadeWarnException;
import br.com.nexen.xfweb.facade.EmptyFacade;
import br.com.nexen.xfweb.facade.XFacadeContext;
import br.com.nexen.xfweb.util.NumberUtil;
import br.com.nexen.xfweb.util.Validator;

public class FacadeAdicionaBateriaForno extends EmptyFacade{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	
	@SuppressWarnings("unchecked")
	public void beforeExecute( XFacadeContext facadeContext ) throws FacadeException, FacadeErrorException, FacadeWarnException, FacadeInfoException {

		Map<String, Object>	blocosDetalhamento = facadeContext.getFields();

		Validator.assertRequired(
				blocosDetalhamento.get("distanciaColecaoHidrica"),
				"Distância Mínima de Coleção Hídrica Obrigatória.");
		Validator.assertRequired(
				blocosDetalhamento.get("distanciaRodovia"),
				"Distância Mínima de Rodovias Obrigatória.");
		Validator
				.assertRequired(
						blocosDetalhamento
								.get("distanciaPerimetroUrbano"),
						"Distância Mínima de Perímetro Urbano ou Concentração Habitacional Obrigatória.");

		// Validação das distâncias mínimas
		Double distanciaColecaoHidrica = NumberUtil
				.convertToDouble(blocosDetalhamento.get(
						"distanciaColecaoHidrica").toString());
		Double distanciaRodovia = NumberUtil.convertToDouble(blocosDetalhamento
				.get("distanciaRodovia").toString());
		Double distanciaPerimetroUrbano = NumberUtil
				.convertToDouble(blocosDetalhamento.get(
						"distanciaPerimetroUrbano").toString());
		if (distanciaColecaoHidrica < 0.2) {
			throw new FacadeInfoException(
					"A distância mínima de Coleção Hídrica deve ser maior que 200 metros.");
		}
		if (distanciaRodovia < 0.5) {
			throw new FacadeInfoException(
					"A distância mínima de Rodovias deve ser maior que 500 metros.");
		}
		if (distanciaPerimetroUrbano < 3) {
			throw new FacadeInfoException(
					"A distância mínima de Perímetro Urbano ou Concentração Habitacional deve ser maior que 3 km.");
		}
		
		SessionCollectionUtil session = new SessionCollectionUtil( facadeContext );
		Collection<CarvoariaFonteMateriaPrimaCarvoaria> fontes = (Collection<CarvoariaFonteMateriaPrimaCarvoaria>)session.get("fontesMateriaPrima");
		Collection<CarvoariaTipoForno> tipos = (Collection<CarvoariaTipoForno>)session.get("tipoFornos");
		if(tipos==null || tipos.isEmpty()){
			throw new FacadeInfoException(
					"Você deve adicionar ao menos um tipo de forno a sua bateria.");
		}
		if(fontes == null || fontes.isEmpty()){
			throw new FacadeInfoException(
					"Você deve adicionar ao menos uma fontes de materia prima a sua bateria.");
		}
	}
	
	@SuppressWarnings("unchecked")
	@Override
	public void execute(XFacadeContext facadeContext) throws FacadeException,
			FacadeErrorException, FacadeWarnException, FacadeInfoException {
		
		Map<String, Object> fields = facadeContext.getFields();
		
		SessionCollectionUtil session = new SessionCollectionUtil( facadeContext );
		Map<String, BateriaForno> col = (Map<String, BateriaForno>) session.get( "baterias" );
		
		if(col==null){
			col = new Hashtable<String, BateriaForno>();
			session.put("baterias", col);
		} else {
			if(col.containsKey(fields.get("nome").toString())){
				throw new FacadeInfoException("Já existe uma bateria com esse nome para essa carvoaria, favor informar um nome diferente.");
			}
		}
		
		BateriaForno bateriaForno = new BateriaForno();
		bateriaForno.setDestinoCarvao(BateriaForno.DestinoCarvao.values()[Integer.valueOf(fields.get("destinoCarvao").toString())]);
		bateriaForno.setDistanciaColecaoHidrica(NumberUtil.convertToDouble(fields.get("distanciaColecaoHidrica").toString()));
		bateriaForno.setDistanciaPerimetroUrbano(NumberUtil.convertToDouble(fields.get("distanciaPerimetroUrbano").toString()));
		bateriaForno.setDistanciaRodovia(NumberUtil.convertToDouble(fields.get("distanciaRodovia").toString()));
		bateriaForno.setMaoObraAdm(Integer.valueOf(fields.get("maoObraAdm").toString()));
		bateriaForno.setMaoObraOutro(Integer.valueOf(fields.get("maoObraOutro").toString()));
		bateriaForno.setMaoObraProducao(Integer.valueOf(fields.get("maoObraProducao").toString()));
		bateriaForno.setOutrosDestino(fields.get("outrosDestino").toString());
		bateriaForno.setNome(fields.get("nome").toString());
		bateriaForno.setAreaBateria(NumberUtil.convertToDouble(fields.get("areaBateria").toString()));
		bateriaForno.setLocalizacaoForno(BateriaForno.LocalizacaoForno.values()[Integer.valueOf(fields.get("localizacaoForno").toString())]);
		col.put(bateriaForno.getNome(), bateriaForno);

		//Salva a colecao na bateria da sessao
		bateriaForno.setCarvoariaFontesMateriaPrimaCarvoaria((Collection<CarvoariaFonteMateriaPrimaCarvoaria>)session.get("fontesMateriaPrima"));
		bateriaForno.setCarvoariaTiposFornos((Collection<CarvoariaTipoForno>)session.get("tipoFornos"));
		
		//Limpa a colecao geral
		session.clean("fontesMateriaPrima");
		session.clean("tipoFornos");
		
	}
	
	
	

	
	
}
