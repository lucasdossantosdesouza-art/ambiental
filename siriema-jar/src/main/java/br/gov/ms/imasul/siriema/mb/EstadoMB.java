/**
 * 
 */
package br.gov.ms.imasul.siriema.mb;

import java.util.ArrayList;
import java.util.List;

import javax.enterprise.context.ConversationScoped;
import javax.faces.event.ValueChangeEvent;
import javax.inject.Inject;
import javax.inject.Named;

import org.apache.log4j.Logger;

import br.gov.ms.imasul.siriema.bo.EstadoBO;
import br.gov.ms.imasul.siriema.bo.MunicipioBO;
import br.gov.ms.imasul.siriema.bo.PaisBO;
import br.gov.ms.imasul.siriema.entity.Estado;
import br.gov.ms.imasul.siriema.entity.Pais;
import br.gov.ms.sgi.crud.exception.SGIException;
import br.gov.ms.sgi.crud.view.mb.BaseMB;

/**
 * @author Helton M. Leite
 * @since 09/03/2012
 * @version 1.0
 */
@Named("estadoMB")
@ConversationScoped
public class EstadoMB extends BaseMB<Estado> {

	private static final long serialVersionUID = 1L;
	private static final Logger logger = Logger.getRootLogger();
	
	private Estado estadoSelecionado;
	
	private List<Estado> listaEstados;

	@Inject MunicipioBO municipioBO;

	@Inject
	private MunicipioMB municipioMB;
	
	@Inject PaisBO paisBO;
	
	@Inject EstadoBO estadoBO;
	
	/**
	 * @return the estadoSelecionado
	 */
	public Estado getEstadoSelecionado() {
		return estadoSelecionado;
	}
	/**
	 * @param estadoSelecionado the estadoSelecionado to set
	 */
	public void setEstadoSelecionado(Estado estadoSelecionado) {
		this.estadoSelecionado = estadoSelecionado;
	}
	
	/**
	 * @return the municipioMB
	 */
	public MunicipioMB getMunicipioMB() {
		return municipioMB;
	}
	/**
	 * @param municipioMB the municipioMB to set
	 */
	public void setMunicipioMB(MunicipioMB municipioMB) {
		this.municipioMB = municipioMB;
	}
	
	public List<Estado> getEstadoSelecionado(String Uf) {
		List<Estado> listaEstadoSelecionado = new ArrayList<Estado>();
		try {
			if (Uf != null && !Uf.equals("")) {
				logger.debug("$$$$$$$$$$$$$$$$ metodo getEstadoSelecionado <--"); 
				estadoSelecionado = estadoBO.findByEstadoUf(Uf);
				listaEstadoSelecionado.add(estadoSelecionado);
				municipioMB.getListMunicipioByEstado(estadoSelecionado);
			}
		} catch (SGIException e) {
			this.facesUtil.addMessage(e);
			return null;
		}
		return listaEstadoSelecionado;
	}

	/**
	 * @param listaEstados the listaEstados to set
	 */
	public void setListaEstados(List<Estado> listaEstados) {
		this.listaEstados = listaEstados;
	}

	/**
	 * @return the listaEstados
	 * @throws SefazException 
	 */
	public List<Estado> getListaEstados() {
		return listaEstados;
	}

	/**
	 * @return the listaEstados
	 * @throws SefazException 
	 */
	public List<Estado> getListaEstadosPais(Pais pais) {
		try {
			listaEstados = estadoBO.findAllByPais(pais); 
		} catch (SGIException e) {
			e.printStackTrace();
		}
		return listaEstados;
	}
	
	
	public List<Estado> findAllEstado() {
		try {
			listaEstados = bo.findAll(Estado.class, "nome"); 
		} catch (SGIException e) {
			e.printStackTrace();
		}
		return listaEstados;
	}	
	
	@SuppressWarnings("unchecked")
	public List<Estado> findEstadoByUf(String uf) {
		try {
			listaEstados = (List<Estado>) estadoBO.findByEstadoUf(uf); 
		} catch (SGIException e) {
			e.printStackTrace();
		}
		return listaEstados;
	}		
	
	public List<Estado> findAllEstadoByPais(String nome) {
		try {
			Pais pais = paisBO.findByNome(nome);
			listaEstados = estadoBO.findAllByPais(pais);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return listaEstados;
	}

	public void ListMunicipios(ValueChangeEvent event) throws SGIException {
		try {
			if (event.getNewValue() != null) {
	        	logger.debug("estado "+((Estado)event.getNewValue()).getNome());
				municipioMB.getListMunicipioByEstado(((Estado)event.getNewValue()));
	        }
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public List<Estado> listByPais(Pais pais) {
		List<Estado> listByPais = new ArrayList<Estado>();
		try {
			listByPais = estadoBO.findAllByPais(pais);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return listByPais;
	}

	public List<Estado> listByPaisDefault(String nomePais) {
		return listByPais(paisBO.findByNome(nomePais));
	}
	
	public boolean hasMunicipios(Estado estado) {
		if (estado != null) {
			return municipioBO.findAllByEstado(estado).size() > 0;
		}
		return false;
	}

}
