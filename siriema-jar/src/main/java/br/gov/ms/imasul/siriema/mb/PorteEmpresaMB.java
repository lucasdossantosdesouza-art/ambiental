package br.gov.ms.imasul.siriema.mb;

import static br.gov.ms.imasul.siriema.domain.PorteEmpresa.DEMAIS;
import java.util.EnumSet;
import javax.inject.Named;
import br.gov.ms.imasul.siriema.domain.PorteEmpresa;
import br.gov.ms.sgi.crud.view.mb.BaseEnumMB;

@Named
public class PorteEmpresaMB extends BaseEnumMB<PorteEmpresa> {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Override
	public PorteEmpresa[] getList() {
		EnumSet<PorteEmpresa> listTipo = EnumSet.allOf(PorteEmpresa.class);
		listTipo.remove(DEMAIS);
		return listTipo.toArray(new PorteEmpresa[listTipo.size()]);
	}
	
	

}
