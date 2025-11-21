package br.gov.ms.imasul.siriema.dao;

import br.gov.ms.sgi.crud.dao.BaseDAO;
import org.apache.log4j.Logger;

import javax.ejb.LocalBean;
import javax.ejb.Stateless;
import javax.enterprise.inject.Alternative;

@Stateless
@LocalBean
@Alternative
public class RelatorioQualihidroDAO extends BaseDAO {

    private static final long serialVersionUID = 1L;
    private static final Logger logger = Logger.getRootLogger();

}
