package br.gov.ms.imasul.siriema.mb;

import java.util.ArrayList;
import java.util.List;

import javax.enterprise.context.ConversationScoped;
import javax.inject.Inject;
import javax.inject.Named;

import br.gov.ms.imasul.siriema.bo.EstadoBO;
import br.gov.ms.imasul.siriema.bo.MunicipioBO;
import br.gov.ms.imasul.siriema.entity.Estado;
import br.gov.ms.imasul.siriema.entity.Municipio;
import br.gov.ms.sgi.crud.exception.SGIException;
import br.gov.ms.sgi.crud.view.mb.BaseMB;

@Named
@ConversationScoped
public class MunicipioMB extends BaseMB<Municipio> {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Inject MunicipioBO municipioBO;
	
	@Inject EstadoBO estadoBO;

	private Municipio municipioSelecionado;
	
	private List<Municipio> listaMunicipios;
	
	private Estado estadoBusca;

	/**
	 * @return the municipioSelecionado
	 */
	public Municipio getMunicipioSelecionado() {
		return municipioSelecionado;
	}

	/**
	 * @param municipioSelecionado the municipioSelecionado to set
	 */
	public void setMunicipioSelecionado(Municipio municipioSelecionado) {
		this.municipioSelecionado = municipioSelecionado;
	}

	/**
	 * @return the listaMunicipios
	 */
	public List<Municipio> getListaMunicipios() {
		return listaMunicipios;
	}

	public List<Municipio> getListaMunicipiosByEstado(String uf) {
		try {
			listaMunicipios = municipioBO.findAllByEstadoUf(uf);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return listaMunicipios;
	}

	/**
	 * @param listaMunicipios the listaMunicipios to set
	 */
	public void setListaMunicipios(List<Municipio> listaMunicipios) {
		this.listaMunicipios = listaMunicipios;
	}

	public List<Municipio> getListMunicipioByEstado(Estado estado) {
		try {
			listaMunicipios = municipioBO.findAllByEstado(estado);
		} catch (SGIException e) {
			e.printStackTrace();
			facesUtil.addMessage(e);
		}
		return listaMunicipios;
	}

	public MunicipioMB() {
		municipioSelecionado = new Municipio();
		municipioSelecionado.setPkMunicipio(new Integer(0));
	}

	@Override
	public List<Municipio> getList() {
		this.orderListBy = "nome";
		return super.getList();
	}

	public List<Municipio> listByEstado(Estado estado) {
		List<Municipio> listByEstado = new ArrayList<Municipio>();
		try {
			listByEstado = municipioBO.findAllByEstado(estado);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return listByEstado;
	}

	public List<Municipio> listByEstadoDefault(String uf) {
		return listByEstado(estadoBO.findByEstadoUf(uf));
	}

	@Override
	public String lazySearch() {
		if(estadoBusca != null){
			filters.put("estado.uf", estadoBusca.getUf());
		}else{
			filters.remove("estado.uf");
		}
		estadoBusca = null;
		return super.lazySearch();
	}

	public Estado getEstadoBusca() {
		return estadoBusca;
	}

	public void setEstadoBusca(Estado estadoBusca) {
		this.estadoBusca = estadoBusca;
	}
	
	public List<Municipio> autoCompleteMunicipios(String nome){
		if(nome == null){
			return new ArrayList<Municipio>();
		}
		return municipioBO.findAllByNomeAndEstado(nome, estadoBO.findByEstadoUf("MS"));
	}
}
