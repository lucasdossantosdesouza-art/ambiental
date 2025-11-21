
package br.gov.ms.imasul.siriema.mb;

import static br.gov.ms.imasul.siriema.domain.TipoFinalidadeUso.AQUICULTURA;
import static br.gov.ms.imasul.siriema.domain.TipoFinalidadeUso.DESSENDENTACAOANIMAL;
import static br.gov.ms.imasul.siriema.domain.TipoFinalidadeUso.GERACAODEENERGIATERMELETRICA;
import static br.gov.ms.imasul.siriema.domain.TipoFinalidadeUso.INDUSTRIA;
import static br.gov.ms.imasul.siriema.domain.TipoFinalidadeUso.INFRAESTRUTURA;
import static br.gov.ms.imasul.siriema.domain.TipoFinalidadeUso.OUTRASFINALIDADESDEUSO;
import static br.gov.ms.imasul.siriema.domain.TipoFinalidadeUso.ESGOTAMENTOSANITARIO;
import static br.gov.ms.imasul.siriema.domain.TipoFinalidadeUso.MINERACAO;

import java.util.EnumSet;
import java.util.Set;

import javax.inject.Named;

import br.gov.ms.imasul.siriema.domain.TipoFinalidadeUso;
import br.gov.ms.sgi.crud.view.mb.BaseEnumMB;

/**
 * 
 */
@Named
public class TipoFinalidadeUsoMB extends BaseEnumMB<TipoFinalidadeUso> {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	public Set<TipoFinalidadeUso> getTiposFinalidadeUsoToLancamento(){
		return EnumSet.of(
					DESSENDENTACAOANIMAL,
					INDUSTRIA,
					GERACAODEENERGIATERMELETRICA,
					ESGOTAMENTOSANITARIO,
					AQUICULTURA,
					OUTRASFINALIDADESDEUSO,
					MINERACAO
				);
	}

	@Override
	public TipoFinalidadeUso[] getList() {
		EnumSet<TipoFinalidadeUso> listTipo = EnumSet.allOf(TipoFinalidadeUso.class);
		listTipo.remove(INFRAESTRUTURA);
		listTipo.remove(ESGOTAMENTOSANITARIO);
		return listTipo.toArray(new TipoFinalidadeUso[listTipo.size()]);
	}
	
	public Set<TipoFinalidadeUso> getListAll() {
		EnumSet<TipoFinalidadeUso> listTipo = EnumSet.allOf(TipoFinalidadeUso.class);
		return listTipo;
	}
	
}
	