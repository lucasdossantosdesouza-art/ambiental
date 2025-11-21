package br.gov.ms.imasul.siriema.interceptor;

import java.io.Serializable;

import javax.enterprise.inject.Instance;
import javax.inject.Inject;
import javax.interceptor.AroundInvoke;
import javax.interceptor.Interceptor;
import javax.interceptor.InvocationContext;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;

import org.apache.log4j.Logger;

import br.gov.ms.imasul.siriema.entity.AuditEntry;
import br.gov.ms.imasul.xfweb.controller.UserController;
import br.gov.ms.sgi.crud.annotation.Audited;
import br.gov.ms.sgi.crud.entity.Auditable;

@Audited
@Interceptor
public class AuditInterceptor implements Serializable {

	/**
	 *
	 */
	private static final long serialVersionUID = 1L;
	
	private static final Logger log = Logger.getRootLogger();
	
	@PersistenceContext(unitName = "siriema")
	private EntityManager em;
	
	@Inject Instance<UserController> userSource;
	
	/**
	 *
	 */
	public AuditInterceptor() {
	}
	
	@AroundInvoke
	public Object audit(InvocationContext invocation) throws Exception {
		UserController userData = userSource.get();
		
		AuditEntry audit = new AuditEntry();
		audit.setUsuario(userData != null && userData.getUser() != null ? userData.getUser().getPkUser() : 1); // 1 = Administrador
		audit.setHost(userData.getHost());
		audit.setBo(invocation.getTarget().getClass().getSimpleName()
				+ "." + invocation.getMethod().getName());
		
		for (Object param : invocation.getParameters()) {
			if (param instanceof Auditable) {
				audit.setObjectId(((Auditable) param).getId());
				audit.setModel(param.getClass().getSimpleName());
				audit.setParameters(((Auditable) param).toString());
				break;
			}
		}
		
		try {
			return invocation.proceed();
		} catch (Exception ex) {
			audit.setComment("ERRO -> " + ex.getMessage());
			throw ex;
		} finally {
			log.debug(audit);
			em.persist(audit);
		}
	}
	
}
