package br.gov.ms.imasul.siriema.bo;

import br.com.nexen.xfweb.util.XContext;
import br.gov.ms.imasul.siriema.domain.SituacaoPendencia;
import br.gov.ms.imasul.siriema.domain.TipoPendenciaProcessoAdministrativo;
import br.gov.ms.imasul.siriema.entity.CAR;
import br.gov.ms.imasul.siriema.entity.ProcessoAdministrativoPendencia;
import br.gov.ms.imasul.siriema.repository.PendenciaCarRepository;
import br.gov.ms.imasul.siriema.util.ObjectUtil;
import br.gov.ms.sgi.crud.bo.BaseBO;
import org.apache.log4j.Logger;

import javax.ejb.LocalBean;
import javax.ejb.Stateless;
import javax.ejb.TransactionAttribute;
import javax.ejb.TransactionAttributeType;
import javax.enterprise.inject.Default;
import javax.inject.Inject;
import java.util.Date;
import java.util.List;

@Default
@Stateless
@LocalBean
public class BasePendenciaCARBO  extends BaseBO<ProcessoAdministrativoPendencia> {

	private static final long serialVersionUID = 1L;
	
	Logger logger = Logger.getLogger(BasePendenciaCARBO.class);

	@Inject
	PendenciaCarRepository pendenciaCarRepository;

	@TransactionAttribute(value = TransactionAttributeType.REQUIRED)
	public void resolvePendenciaCar(CAR model,
									TipoPendenciaProcessoAdministrativo tipoPendencia) {
		List<ProcessoAdministrativoPendencia> pendencias = model.getProcessoAdministrativoPendencias();

		for(ProcessoAdministrativoPendencia pendencia : pendencias){
        	if (tipoPendencia.equals(pendencia.getTipo())
					&& SituacaoPendencia.ABERTA.equals(pendencia.getSituacao())) {
        		pendencia.setSituacao(SituacaoPendencia.RESOLVIDA);
    			pendencia.setDataFinalizacao(new Date());
    			//TODO: REFACTOR BUSINESS
    			save(pendencia);
			}
		}
	}
	
	public ProcessoAdministrativoPendencia createPendencia(CAR model,
			TipoPendenciaProcessoAdministrativo tipo) {
		ProcessoAdministrativoPendencia pendencia = new ProcessoAdministrativoPendencia(
				model, tipo);
		pendencia.setSituacao(SituacaoPendencia.ABERTA);

		// processo iniciado
		if (pendencia.getProcessoAdministrativo().getDataInicio() != null) {
			// data da criação das pendencias tera a mesma data de inicio do
			// processo administrativo
			pendencia.setDataCriacao(pendencia.getProcessoAdministrativo()
					.getDataInicio());

		} else {
			// data atual sera data de criacao da pendencia
			pendencia.setDataCriacao(new Date());
		}

		pendencia.setProcessoAdministrativo(model);

		return pendencia;
	}

	public String getPrazoAlternativaAPP(CAR model) {
		try {
			if (regularizacaoPassivoAppEstaPreenchida(model)) {
				if (ehRegeneracaoVegetacaoNativaApp(model)
						&& naoEhRecomposicaoApp(model)) {
					return getPrazoPradaRegeneracao();
				}

				if (ehRecomposicaoApp(model)) {
					return this.getPrazoPradaRecomposicao();
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
			logger.error(e);
		}
		return "";
	}

	public String getPrazoAlternativaRL(CAR model) {
		if (regularizacaoPassivoRLEstaPreenchida(model)) {
			if (ehRegeneracaoVegetacaoNativaRL(model)
					&& naoEhRecomposicaoRL(model)
					&& naoEhCompensacaoRL(model)) {
				return this.getPrazoPradaRegeneracao();
			}

			if (ehRecomposicaoRL(model)
					&& naoEhCompensacaoRL(model)) {
				return this.getPrazoPradaRecomposicao();
			}

			if (ehCompensacao(model)) {
				return this.getPrazoCompensacao();
			}

			if (!ehRegeneracaoVegetacaoNativaRL(model)
					&& naoEhRecomposicaoRL(model)
					&& ehCompensacao(model)) {
				return this.getPrazoCompensacao();
			}
		}

		return "";
	}

	private Boolean ehCompensacao(CAR model) {
		return ObjectUtil.allNotNull(model, model.getRegularizacaoPassivoRL(), model.getRegularizacaoPassivoRL().getCompensacao())
				&& model.getRegularizacaoPassivoRL().getCompensacao();
	}

	private Boolean ehRecomposicaoRL(CAR model) {
		return ObjectUtil.allNotNull(model,model.getRegularizacaoPassivoRL(), model.getRegularizacaoPassivoRL().getRecomposicao())
				&& model.getRegularizacaoPassivoRL().getRecomposicao();
	}

	private boolean naoEhCompensacaoRL(CAR model) {
		return !ehCompensacao(model);
	}

	private boolean naoEhRecomposicaoRL(CAR model) {
		return !ehRecomposicaoRL(model);
	}

	private Boolean ehRegeneracaoVegetacaoNativaRL(CAR model) {
		return ObjectUtil.allNotNull(model, model.getRegularizacaoPassivoRL(), model.getRegularizacaoPassivoRL().getRegeracaoVegetacaoNativa())
				&& model.getRegularizacaoPassivoRL().getRegeracaoVegetacaoNativa();
	}

	private boolean regularizacaoPassivoRLEstaPreenchida(CAR model) {
		return ObjectUtil.allNotNull(model, model.getRegularizacaoPassivoRL());
	}
	
	private boolean regularizacaoPassivoAppEstaPreenchida(CAR model) {
		return ObjectUtil.allNotNull(model, model.getRegularizacaoPassivoApp());
	}

	private boolean ehRecomposicaoApp(CAR model) {
		return ObjectUtil.allNotNull(model, model.getRegularizacaoPassivoApp(), model.getRegularizacaoPassivoApp().getRecomposicao())
				&& model.getRegularizacaoPassivoApp().getRecomposicao();
	}

	private boolean naoEhRecomposicaoApp(CAR model) {
		return ObjectUtil.allNotNull(model, model.getRegularizacaoPassivoApp())
				&& !model.getRegularizacaoPassivoApp().getRecomposicao();
	}

	private Boolean ehRegeneracaoVegetacaoNativaApp(CAR model) {
		return ObjectUtil.allNotNull(model, model.getRegularizacaoPassivoApp(), model.getRegularizacaoPassivoApp().getRegeracaoVegetacaoNativa())
				&& model.getRegularizacaoPassivoApp().getRegeracaoVegetacaoNativa();
	}
	
	public String getPrazoPradaRegeneracao() {
		return XContext.VariableModule
				.getVariableByName("PRAZO.PRADA.REGENERACAO");
	}

	public String getPrazoPradaRecomposicao() {
		return XContext.VariableModule
				.getVariableByName("PRAZO.PRADA.RECOMPOSICAO");
	}

	public String getPrazoCompensacao() {
		return XContext.VariableModule.getVariableByName("PRAZO.COMPENSACAO");
	}
}
