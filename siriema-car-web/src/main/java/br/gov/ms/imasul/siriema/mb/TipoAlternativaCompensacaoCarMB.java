package br.gov.ms.imasul.siriema.mb;

import javax.inject.Named;

import br.gov.ms.imasul.siriema.domain.TipoAlternativaCompensacaoCar;
import br.gov.ms.sgi.crud.view.mb.BaseEnumMB;

/**
 * 
 */
@Named
public class TipoAlternativaCompensacaoCarMB extends
		BaseEnumMB<TipoAlternativaCompensacaoCar> {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Override
	public TipoAlternativaCompensacaoCar[] getList() {
			TipoAlternativaCompensacaoCar[] tipos = {
				TipoAlternativaCompensacaoCar.AQUISICAO_DE_COTA_DE_RESERVA_AMBIENTAL_ESTADUAL_CRAE,
				TipoAlternativaCompensacaoCar.DOACAO_DE_AREA_LOCALIZADA_EM_UNIDADE_DE_CONSERVACAO, 
				TipoAlternativaCompensacaoCar.TITULO_DE_RESERVA_LEGAL_EM_CONDOMINIO_OU_COLETIVO};
		return tipos;
	}

	public TipoAlternativaCompensacaoCar[] getListCompensacao() {
		TipoAlternativaCompensacaoCar[] tipos = {
				TipoAlternativaCompensacaoCar.AQUISICAO_DE_COTA_DE_RESERVA_AMBIENTAL_ESTADUAL_CRAE,
				TipoAlternativaCompensacaoCar.DOACAO_DE_AREA_LOCALIZADA_EM_UNIDADE_DE_CONSERVACAO};
		return tipos;
	}
	
}
