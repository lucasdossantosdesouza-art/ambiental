package br.gov.ms.imasul.siriema.interceptor;

import javax.persistence.PostPersist;
import javax.persistence.PostUpdate;

import org.apache.log4j.Logger;

import br.gov.ms.sgi.crud.entity.IBaseEntity;

public class AuditListener {
	
	private static final Logger log = Logger.getRootLogger();
	
    @PostPersist
    @PostUpdate
    public void audit(IBaseEntity e) {
    	log.debug("####### AUDIT -> "+e);
    }

}
