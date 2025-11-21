
package br.gov.ms.imasul.siriema.mb;

import javax.ejb.EJB;
import javax.enterprise.context.ConversationScoped;
import javax.inject.Named;

import br.gov.ms.imasul.siriema.bo.IConfiguracaoCobrancaCARBO;
import br.gov.ms.imasul.siriema.entity.ConfiguracaoCobrancaCAR;
import br.gov.ms.sgi.crud.exception.SGIErrorException;
import br.gov.ms.sgi.crud.exception.SGIException;
import br.gov.ms.sgi.crud.view.mb.BaseMB;

/**
 * 
 */
@Named
@ConversationScoped
public class ConfiguracaoCobrancaCARMB extends BaseMB<ConfiguracaoCobrancaCAR> {
	
	@EJB
	protected IConfiguracaoCobrancaCARBO configuracaoCobrancaCARBO;
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	@Override
	public String save() {
		try {
			
			if(model.getQuantidadeMinModulosFiscais() == null && model.getQuantidadeMaxModulosFiscais() == null){
				facesUtil.addErrorMessage(null, "Quantidade Mínima ou a Quantidade Máxima de Módulos Fiscais deve ser preenchida.");
			} else if(model.getQuantidadeMinModulosFiscais() == null) {
				validacaoUtil.assertRequired(model.getQuantidadeMaxModulosFiscais(), "Quantidade Máxima de Módulos Fiscais - Preenchimento obrigatório.");
			} else if(model.getQuantidadeMaxModulosFiscais() == null) {
				validacaoUtil.assertRequired(model.getQuantidadeMinModulosFiscais(), "Quantidade Mínima de Módulos Fiscais - Preenchimento obrigatório.");
			}
			
			validacaoUtil.assertRequired(model.getIsentoCustoAnalise(), "Isento do Custo de Análise? - Preenchimento obrigatório.");
			validacaoUtil.assertRequired(model.getIsentoCustoEmissaoTCRAE(), "Isento do Custo para Emissão do TCRAE? - Preenchimento obrigatório.");
			validacaoUtil.assertRequired(model.getIsentoCustoAdesaoPRA(), "Isento do Custo para Adesão ao PRA? - Preenchimento obrigatório.");
			
			if(model.getIsentoCustoAnalise() != null && !model.getIsentoCustoAnalise()){
				validacaoUtil.assertRequired(model.getCustoAnalise(), "Custo para Análise de CAR - Preenchimento obrigatório.");
				if(model.getCustoAnalise() != null && model.getCustoAnalise() <= 0)
					facesUtil.addErrorMessage(null, "O Custo para Análise de CAR deve ser maior que 0(zero).");
			}
			if(model.getIsentoCustoEmissaoTCRAE() != null && !model.getIsentoCustoEmissaoTCRAE()){
				validacaoUtil.assertRequired(model.getCustoEmissaoTCRAE(), "Custo para Emissão do TCRAE - Preenchimento obrigatório.");
				if(model.getCustoEmissaoTCRAE() != null && model.getCustoEmissaoTCRAE() <= 0)
					facesUtil.addErrorMessage(null, "O Custo para Emissão do TCRAE deve ser maior que 0(zero).");
			}
			if(model.getIsentoCustoAdesaoPRA() != null && !model.getIsentoCustoAdesaoPRA()){
				validacaoUtil.assertRequired(model.getCustoAdesaoPRA(), "Custo para Adesão ao PRA - Preenchimento obrigatório.");
				if(model.getCustoAdesaoPRA() != null && model.getCustoAdesaoPRA() <= 0)
					facesUtil.addErrorMessage(null, "O Custo para Adesão ao PRA deve ser maior que 0(zero).");
			}
			
			if(model.getQuantidadeMinModulosFiscais() != null && model.getQuantidadeMaxModulosFiscais() != null){
				if(model.getQuantidadeMaxModulosFiscais() <= model.getQuantidadeMinModulosFiscais()){
					facesUtil.addErrorMessage(null, "A Quantidade Máxima deve ser maior que a Quantidade Mínima de Módulos Fiscais.");
					return null;
				} else if(model.getQuantidadeMinModulosFiscais() >= model.getQuantidadeMaxModulosFiscais()){
					facesUtil.addErrorMessage(null, "A Quantidade Mínima deve ser menor que a Quantidade Máxima de Módulos Fiscais.");
					return null;
				}
			}
		
			if (!validacaoUtil.isValid()){ return null; }
			
			model = configuracaoCobrancaCARBO.save(model);
			return viewDefaultRedirect();
		} catch (NumberFormatException e){
			throw new SGIErrorException("Valor inválido para quantidade de Modulos Fiscais.");
		}
		catch (SGIException e) {
			this.facesUtil.addMessage(e);
			return null;
		}
	}

}
				