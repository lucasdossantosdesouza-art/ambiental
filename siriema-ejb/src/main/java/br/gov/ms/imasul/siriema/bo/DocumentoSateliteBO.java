/**
 * 
 */
package br.gov.ms.imasul.siriema.bo;

import br.gov.ms.imasul.siriema.entity.DocumentoSatelite;
import br.gov.ms.sgi.crud.bo.BaseBO;

import javax.ejb.Local;
import javax.ejb.Stateless;



@Local(IDocumentoSateliteBO.class)
@Stateless(name="DocumentoSateliteBO")
public class DocumentoSateliteBO extends BaseBO<DocumentoSatelite> implements IDocumentoSateliteBO {

}