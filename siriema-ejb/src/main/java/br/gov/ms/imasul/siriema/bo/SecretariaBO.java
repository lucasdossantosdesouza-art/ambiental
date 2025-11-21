package br.gov.ms.imasul.siriema.bo;

import javax.ejb.Local;
import javax.ejb.Stateless;
import javax.enterprise.inject.Default;
import javax.persistence.Query;

import br.gov.ms.sgi.crud.bo.BaseBO;
import br.gov.ms.sgi.crud.entity.BaseEntity;

@Default
@Local(ISecretariaBO.class)
@Stateless(name = "SecretariaBO")
public class SecretariaBO extends BaseBO<BaseEntity> implements ISecretariaBO{

	@Override
	public String getSecretaria() {
		Query query = dao.getEntityManager().createNativeQuery(
				"SELECT x_mod_cfg.value "
				+ "FROM x_sys_cfg, x_mod_cfg "
				+ "WHERE x_sys_cfg.name = 'NOME.SECRETARIA' "
				+ "AND x_sys_cfg.pk_x_sys_cfg = x_mod_cfg.fk_x_sys_cfg ");
		
		return (String) query.getSingleResult();
	}

}
