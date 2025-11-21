
package br.gov.ms.imasul.siriema.mb;

import java.util.EnumSet;

import javax.inject.Named;

import br.gov.ms.imasul.siriema.domain.SituacaoDeclaracaoUso;
import br.gov.ms.sgi.crud.view.mb.BaseEnumMB;

/**
 * 
 */
@Named
public class SituacaoDeclaracaoUsoMB extends BaseEnumMB<SituacaoDeclaracaoUso> {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
    public EnumSet<SituacaoDeclaracaoUso> getListInterno() {
    	EnumSet<SituacaoDeclaracaoUso> situacoes  = EnumSet.allOf(SituacaoDeclaracaoUso.class);
    	situacoes.remove(SituacaoDeclaracaoUso.INCOMPLETA);
    	return situacoes;
    }

}
				