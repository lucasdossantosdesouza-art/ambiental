package br.com.nexen.florestal.facade.insert;

import java.util.ArrayList;
import java.util.Collection;

import org.apache.log4j.Logger;

import br.com.nexen.florestal.model.Essencia;
import br.com.nexen.florestal.model.detalhe.AproveitamentoLenhosoPequenoVolumeQtdeExploravel;
import br.com.nexen.florestal.util.SessionCollectionUtil;
import br.com.nexen.xfweb.exception.FacadeErrorException;
import br.com.nexen.xfweb.exception.FacadeException;
import br.com.nexen.xfweb.exception.FacadeInfoException;
import br.com.nexen.xfweb.exception.FacadeWarnException;
import br.com.nexen.xfweb.facade.EmptyFacade;
import br.com.nexen.xfweb.facade.XFacadeContext;
import br.com.nexen.xfweb.util.FacadeUtil;
import br.com.nexen.xfweb.util.NumberUtil;
import br.com.nexen.xfweb.util.Validator;

public class FacadeAdicionaEssenciaAproveitamentoLenhosoPequenoVolume extends
		EmptyFacade {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	@SuppressWarnings("unused")
	private static final Logger logger = Logger.getLogger(FacadeAdicionaEssenciaAproveitamentoLenhosoPequenoVolume.class);

	@SuppressWarnings("unchecked")
	@Override
	public void execute(XFacadeContext facadeContext) throws FacadeException,
			FacadeErrorException, FacadeWarnException, FacadeInfoException {

		if (Validator.isEmpty(facadeContext.getFields().get(
				"AproveitamentoLenhosoPequenoVolumeQtdeExploravel_essencia"))) {
			FacadeUtil.sendAjaxMessage(facadeContext,
					"Favor informar a Espécie.");
		}

		Integer fk = Integer
				.valueOf(facadeContext
						.getFields()
						.get("AproveitamentoLenhosoPequenoVolumeQtdeExploravel_essencia")
						.toString());
		Essencia essencia = Essencia.findByPrimaryKey(fk);
		essencia = facadeContext.getEntityManager().merge(essencia);
		Double volumeExploravel = 0.0;
		Double totalGeral = 0.0;

		if (!facadeContext
				.getFields()
				.get("AproveitamentoLenhosoPequenoVolumeQtdeExploravel_volumeExploravel")
				.equals("")) {
			volumeExploravel = NumberUtil
					.convertToDouble(facadeContext
							.getFields()
							.get("AproveitamentoLenhosoPequenoVolumeQtdeExploravel_volumeExploravel")
							.toString());
		}

		SessionCollectionUtil session = new SessionCollectionUtil(facadeContext);
		Collection<AproveitamentoLenhosoPequenoVolumeQtdeExploravel> col = (Collection<AproveitamentoLenhosoPequenoVolumeQtdeExploravel>) session
				.get("essencias");

		if (col == null) {
			col = new ArrayList<AproveitamentoLenhosoPequenoVolumeQtdeExploravel>(
					10);
			session.put("essencias", col);
		}

		if (col != null) {
			boolean existe = false;
			for (AproveitamentoLenhosoPequenoVolumeQtdeExploravel item : col) {
				totalGeral = totalGeral + item.getVolumeExploravel();

				if (item.getEssencia().getPkEssencia().equals(fk)) {
					FacadeUtil.sendAjaxMessage(facadeContext,
							"Essa Espécie já foi adicionada.");
					existe = true;

					break;
				}
				if (volumeExploravel == 0) {
					FacadeUtil.sendAjaxMessage(facadeContext,
							"Você não digitou os Volumes das Espécies");
					existe = true;
					break;
				}

				if (totalGeral > 20) {
					FacadeUtil.sendAjaxMessage(facadeContext,
							"Volume Máximo é de 20 m3");
					existe = true;
					break;
				}
			}

			if (totalGeral + volumeExploravel > 20) {
				FacadeUtil.sendAjaxMessage(facadeContext,
						"Volume Máximo é de 20 m3");
				existe = true;
			}
			if (!existe) {
				AproveitamentoLenhosoPequenoVolumeQtdeExploravel obj = new AproveitamentoLenhosoPequenoVolumeQtdeExploravel();
				obj.setEssencia(essencia);
				obj.setVolumeExploravel(volumeExploravel);
				col.add(obj);
			}
		}
	//	facadeContext.getRequest().setXDestiny("externo/BlocoDetalhamento/AproveitamentoLenhosoPequenoVolume/Essencia.jsp");
	}

}
