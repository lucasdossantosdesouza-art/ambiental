package br.gov.ms.imasul.siriema.mb;

import java.util.ArrayList;
import java.util.List;

import javax.inject.Named;

import br.gov.ms.imasul.siriema.domain.SituacaoAmostra;
import br.gov.ms.sgi.crud.view.mb.BaseEnumMB;

/**
 * 
 */
@Named
public class SituacaoAmostraMB extends BaseEnumMB<SituacaoAmostra> {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public List<SituacaoAmostra> getListSituacoesSelecionaveis(){
		List<SituacaoAmostra> situacoes = new ArrayList<SituacaoAmostra>();
		situacoes.add(SituacaoAmostra.RECEBIDA);
		situacoes.add(SituacaoAmostra.JUSTIFICADA);
		return situacoes;
	}
}