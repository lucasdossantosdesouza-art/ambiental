/**
 * 
 */
package br.gov.ms.imasul.siriema.mb;

import java.util.ArrayList;
import java.util.List;

import javax.annotation.PostConstruct;
import javax.enterprise.context.ConversationScoped;
import javax.faces.component.UIComponent;
import javax.faces.event.ValueChangeEvent;
import javax.inject.Inject;
import javax.inject.Named;

import br.gov.ms.imasul.siriema.bo.EstadoBO;
import br.gov.ms.imasul.siriema.bo.MunicipioBO;
import br.gov.ms.imasul.siriema.bo.PaisBO;
import br.gov.ms.imasul.siriema.entity.Estado;
import br.gov.ms.imasul.siriema.entity.Municipio;
import br.gov.ms.imasul.siriema.entity.Pais;
import br.gov.ms.sgi.crud.exception.SGIException;
import br.gov.ms.sgi.crud.view.mb.BaseMB;

/**
 * 
 * 
 * @author Helton M. Leite
 * @since 07/03/2012
 * @version 1.0
 */

@Named
@ConversationScoped
public class PaisMB extends BaseMB<Pais> {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	private Pais paisSelecionado;
	
	@Inject PaisBO paisBO;
	@Inject EstadoBO estadoBO;
	@Inject MunicipioBO municipioBO;
	
	private UIComponent combo;
	
	private List<Estado> listaEstado = new ArrayList<Estado>();
	private List<Municipio> listaMunicipio = new ArrayList<Municipio>();
	
	
	public PaisMB() {
		paisSelecionado = new Pais();
		paisSelecionado.setPkPais(new Integer(0));
	}
	
	@PostConstruct
	public void init() {
		try {
			if (this.getListaEstado().isEmpty()) {
				this.setListaEstado(estadoBO.findAll(Estado.class, "nome"));
			}
			if (this.getListaMunicipio().isEmpty()) {
				this.setListaMunicipio(municipioBO.findAll(Municipio.class, "nome"));
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	public Pais getPaisSelecionado() {
		return paisSelecionado;
	}
	
	public Boolean isEmptyEstados() {
		if (this.getListaEstado() != null) {
			return this.getListaEstado().isEmpty() ;
		} else {
			return true;
		}
	}

	/**
	 * @return the listaEstado
	 */
	public List<Estado> getListaEstado() {
		return listaEstado;
	}

	/**
	 * @param listaEstado the listaEstado to set
	 */
	public void setListaEstado(List<Estado> listaEstado) {
		this.listaEstado = listaEstado;
	}

	/**
	 * @return the listaMunicipio
	 */
	public List<Municipio> getListaMunicipio() {
		return listaMunicipio;
	}

	/**
	 * @param listaMunicipio the listaMunicipio to set
	 */
	public void setListaMunicipio(List<Municipio> listaMunicipio) {
		this.listaMunicipio = listaMunicipio;
	}

	/**
	 * @return the comboPais
	 */
	public UIComponent getCombo() {
		return combo;
	}

	/**
	 * @param comboPais the comboPais to set
	 */
	public void setCombo(UIComponent combo) {
		this.combo = combo;
	}
	
	public List<Pais> getPaisSelecionado(String nome) {
		List<Pais> listaPaisSelecionado = new ArrayList<Pais>();
		try {
			if (nome != null && !nome.equals("")) {
				paisSelecionado = paisBO.findByNome(nome);
				listaPaisSelecionado.add(paisSelecionado);
				this.setListaEstado(estadoBO.findAllByPais(paisSelecionado));
			}
		} catch (SGIException e) {
			facesUtil.addMessage(e);
		}
		return listaPaisSelecionado;
	}

	public void setPaisSelecionado(Pais paisSelecionado) {
		this.paisSelecionado = paisSelecionado;
	}
	
	public List<String> complete(String texto) {
        List<String> results = new ArrayList<String>();
    	
    	try {
            List<Pais> listaPais = bo.autocomplete(Pais.class, "nome", texto); 
            if (listaPais != null && !listaPais.isEmpty()) {
                for (Pais pais : listaPais) {
        			results.add(pais.getNome());
        		}
            }
		} catch (SGIException e) {
			facesUtil.addMessage(e);
		}
        return results;  
    }
	
	public void listEstados(ValueChangeEvent event) {
        if(event.getNewValue() != null) { 
        	try {
        		this.listaEstado.clear();
        		this.listaMunicipio.clear();
        		this.setListaEstado(estadoBO.findAllByPais((Pais)event.getNewValue()));
			} catch (Exception e) {
				this.facesUtil.addErrorMessage(null, "Não foi possível efetuar a consulta de estado pela lista de países.");
			}
        } 
    }
	
	public List<Estado> findAllEstadoByPais(String nome) {
		try {
			Pais pais = paisBO.findByNome(nome);
			this.setListaEstado(estadoBO.findAllByPais(pais));
			this.setListaMunicipio(municipioBO.findAll(Municipio.class, "nome"));
			return this.getListaEstado();
		} catch (Exception e) {
			e.printStackTrace();
			this.facesUtil.addErrorMessage(null, "Não foi possível efetuar consulta de estados por pais!");
		}
		return null;
	}
	
	@SuppressWarnings("unchecked")
	public List<Estado> findEstadoByUf(String uf) {
		try {
			this.setListaEstado((List<Estado>) estadoBO.findByEstadoUf(uf));
			return this.getListaEstado(); 
		} catch (SGIException e) {
			this.facesUtil.addErrorMessage(null, "Não foi possível efetuar consulta de estados por uf!");
		}
		return null;
	}
	
	public void ListMunicipios(ValueChangeEvent event) {
        if(event.getNewValue() != null) { 
        	try {
        		this.listaMunicipio.clear();
        		this.setListaMunicipio(municipioBO.findAllByEstado((Estado) event.getNewValue()));
			} catch (Exception e) {
				this.facesUtil.addErrorMessage(null, "Não foi possível efetuar a consulta de município.");
			}
        } 
	}

	/**
	 * @param pais para verificar se possui Estados
	 */
	public boolean hasEstados(Pais pais) {
		if (pais != null) {
			return estadoBO.findAllByPais(pais).size() > 0;
		}
		return false;
	}

}