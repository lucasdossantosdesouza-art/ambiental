/**
 * 
 */
package br.gov.ms.sgi.crud.view.mb;

import java.io.IOException;
import java.io.Serializable;

import br.gov.ms.sgi.crud.entity.IBaseEntity;
import br.gov.ms.sgi.crud.exception.SGIException;

import javax.xml.bind.PropertyException;

/**
 * @author Helton M. Leite
 *
 */
public interface IBaseMB<E extends IBaseEntity> extends Serializable {

	public String viewNew();
	public void beginConversation();
	public void beginConversation(long timeout);
	public void endConversation();
	public String viewEdit() throws IOException, PropertyException;
	public String viewDelete();
	public String viewDefault();
	public String viewDetail();
	public String save() throws SGIException;
	public String cancel();
	public String delete();
}

