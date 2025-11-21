/**
 *
 */
package br.gov.ms.imasul.siriema.bo;

import br.gov.ms.imasul.siriema.entity.TipoCorpoDagua;
import br.gov.ms.imasul.siriema.util.Slugify;
import br.gov.ms.sgi.crud.annotation.Audited;
import br.gov.ms.sgi.crud.bo.BaseBO;
import br.gov.ms.sgi.crud.exception.SGIException;

import javax.ejb.Local;
import javax.ejb.Stateless;
import java.util.Arrays;
import java.util.List;

@Local(ITipoCorpoDaguaBO.class)
@Stateless(name="TipoCorpoDaguaBO")
public class TipoCorpoDaguaBO extends BaseBO<TipoCorpoDagua> implements ITipoCorpoDaguaBO {

	@Override
	public TipoCorpoDagua findBySlug(String slug) throws SGIException {
		List<TipoCorpoDagua> resultados = findTiposCorposDaguaBySlugs(Arrays.asList(slug));

		if (resultados != null && !resultados.isEmpty()) {
			return resultados.get(0);
		} else {
			return null;
		}
	}

	@Override
	public List<TipoCorpoDagua> findTiposCorposDaguaBySlugs(List<String> slugs) throws SGIException {
		return dao.<TipoCorpoDagua>runNamedQuery("TipoCorpoDagua.findBySlugs").setParam("slug", slugs).getResultList();
	}

	@Override
	@Audited
	public TipoCorpoDagua save(TipoCorpoDagua model) throws SGIException {
		/* slugify */
		if (model.getSlug() == null || "".equals(model.getSlug())) {
			String slug = Slugify.toSlug(model.getNome(), "");
			model.setSlug(slug);
		}
		return super.save(model);
	}




}
