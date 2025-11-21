/**
 * 
 */
package br.gov.ms.imasul.siriema.bo;

import br.gov.ms.imasul.siriema.entity.RelatorioFotografico;
import br.gov.ms.sgi.crud.bo.BaseBO;

import javax.ejb.Local;
import javax.ejb.Stateless;


@Local(IRelatorioFotograficoBO.class)
@Stateless(name="RelatorioFotograficoBO")
public class RelatorioFotograficoBO extends BaseBO<RelatorioFotografico> implements IRelatorioFotograficoBO {

}