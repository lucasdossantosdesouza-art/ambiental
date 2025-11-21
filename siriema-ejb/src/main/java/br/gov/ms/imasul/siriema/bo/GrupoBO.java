/**
 * 
 */
package br.gov.ms.imasul.siriema.bo;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import br.com.nexen.xfweb.util.XContext;
import br.gov.ms.imasul.siriema.entity.Grupo;
import br.gov.ms.imasul.siriema.entity.GrupoAlternativo;
import br.gov.ms.imasul.siriema.entity.Usuario;
import br.gov.ms.sgi.crud.bo.BaseNonEjbBO;
import br.gov.ms.sgi.crud.exception.SGIErrorException;

/**
 * @author helton
 *
 */
public class GrupoBO extends BaseNonEjbBO<Grupo>{
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public GrupoBO() {
	}
	
	public Grupo findGrupoPessoaFisica() {
		String var = XContext.VariableModule.getVariableByName("FLORESTAL.GRUPO.PF");
		if (var == null || var.isEmpty()) {
			logger.error("Não foi possível encontrar o grupo de segurança definido pela variável [FLORESTAL.GRUPO.PF].");
			throw new SGIErrorException("Não foi possível encontrar o grupo de segurança.");
		} else {
			return dao.findById(Grupo.class, Integer.parseInt(var));
		}
	}
	
	public Grupo findGrupoPessoaJuridica() {
		String var = XContext.VariableModule.getVariableByName("FLORESTAL.GRUPO.PJ");
		if (var == null || var.isEmpty()) {
			logger.error("Não foi possível encontrar o grupo de segurança definido pela variável [FLORESTAL.GRUPO.PJ].");
			throw new SGIErrorException("Não foi possível encontrar o grupo de segurança.");
		} else {
			return dao.findById(Grupo.class, Integer.parseInt(var));
		}
	}
	
	public List<Grupo> findAllGroups() {
		try {
			return dao.<Grupo>runNamedQuery("Grupo.findAllGroups").getResultList();
		} catch (Exception e) {
			throw new SGIErrorException("Ocorreu um erro ao consultar a base de dados.");
		}
	}
	
	public List<Grupo> findAllByUser(Usuario usuario){
		try {
			List<Grupo> grupos = new ArrayList<Grupo>();
			List<GrupoAlternativo> grupoAlternativos = dao.<GrupoAlternativo> runNamedQuery("GrupoAlternativo.findAllByUsuario").setParam("usuario", usuario).getResultList();
			for(GrupoAlternativo grupoAlternativo: grupoAlternativos){
				grupos.add(grupoAlternativo.getGrupo());
			}
			if(!grupos.contains(usuario.getGroup())){
				grupos.add(usuario.getGroup());
			}
			return grupos;
		} catch (Exception e) {
			throw new SGIErrorException("Ocorreu um erro ao consultar a base de dados.");
		}
	}

	public Grupo findGroupByName(String grupoNome) {
		try {
			return (Grupo) dao.<Grupo>runNamedQuery("Grupo.findGroupByName")
					.setParam("groupName", grupoNome)
					.getResultList();
		} catch (Exception e) {
			throw new SGIErrorException("Ocorreu um erro ao consultar a base de dados.");
		}
	}

	public List<Grupo> findAllGroupsByName(List<String> gruposNome) {
		try {
			return dao.<Grupo>runNamedQuery("Grupo.findAllGroupsByName")
					.setParam("groupNames", gruposNome)
					.getResultList();
		} catch (Exception e) {
			throw new SGIErrorException("Ocorreu um erro ao consultar a base de dados.");
		}
	}

	public boolean hasUserPermissionInGroup(Grupo grupo) {
		List<Grupo> grupos = (List<Grupo>) findGroupByName(grupo.getName());
		return grupos.contains(grupo);
	}

	public boolean hasUserPermissionInGroups(List<String> gruposNome, Usuario usuario) {
		List<Grupo> gruposEspecificos = findAllGroupsByName(gruposNome);
		List<Grupo> gruposUsuario = findAllByUser(usuario);
		for (Grupo grupoEspecifico : gruposEspecificos) {
			if (gruposUsuario.contains(grupoEspecifico)) {
				return true;
			}
		}
		return false;
	}

}
