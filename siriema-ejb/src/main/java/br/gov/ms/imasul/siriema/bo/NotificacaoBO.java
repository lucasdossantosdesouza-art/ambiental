package br.gov.ms.imasul.siriema.bo;

import java.sql.Connection;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import javax.inject.Inject;
import javax.persistence.Persistence;

import br.gov.ms.imasul.siriema.domain.StatusNotificacao;
import net.sf.jasperreports.engine.JRException;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.util.JRFontNotFoundException;
import br.gov.ms.imasul.siriema.entity.Notificacao;
import br.gov.ms.imasul.siriema.entity.PessoaProcesso;
import br.gov.ms.imasul.siriema.entity.Processo;
import br.gov.ms.imasul.siriema.entity.Relatorio;
import br.gov.ms.imasul.siriema.util.JasperUtil;
import br.gov.ms.sgi.crud.bo.BaseNonEjbBO;
import br.gov.ms.sgi.crud.exception.SGIErrorException;
import br.gov.ms.sgi.crud.exception.SGIException;
import br.gov.ms.sgi.crud.exception.SGIException.Level;

/**
 *
 */
public class NotificacaoBO extends BaseNonEjbBO<Notificacao>{
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public NotificacaoBO() {
	}
	
	
	@Inject RelatorioBO relatorioBO;
	
	public List<Notificacao> findAll() {
		try {
			List<Notificacao> list = dao.<Notificacao> runNamedQuery("Notificacao.findAll").getResultList();
			return list; 
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}		
	}
	
	public List<Notificacao> findAllByProcessoAndStatusNotificacao(Processo proceso, EnumSet<StatusNotificacao> statusNotificacao) {
		List<Notificacao> list = dao.<Notificacao> runNamedQuery("Notificacao.findAllByProcessoAndStatusNotificacao")
				.setParam("processo", proceso)
				.setParam("statusNotificacao", statusNotificacao)
				.getResultList();
		return list;
	}

	public JasperPrint imprimirDespacho(String caminhoRelatorio,
			String caminhoSubRelatorio, Notificacao notificacao, Connection conn)
			throws SGIException, JRException {
		
		Map<String,Object> params = new HashMap<String,Object>();
		if (notificacao != null) {
			try {
				params.put("pkNotificacaoProcesso", notificacao.getId().toString());
				params.put("REPORT_PATH", caminhoSubRelatorio);
				Relatorio report = relatorioBO.findByName("Despacho");
				String fullCaminho = caminhoRelatorio + "/" + report.getFileName().replace(JasperUtil.PREFIX, "");
				return JasperFillManager.fillReport(fullCaminho, params, conn);
			} catch (JRFontNotFoundException e) {
				String s = "";
				Pattern p = Pattern.compile("Font\\s+'([^']*)'");
				Matcher m = p.matcher(e.getMessage());
				if (m.find()) {
					s = " O tipo de fonte ["+m.group(1)+"] não está disponível, modifique sua formatação ou tente a opção <em>Colar como texto</em> para remover a formatação original.";
				}
				e.printStackTrace();
				throw new SGIErrorException("Não foi possível imprimir o Despacho."+s);
			} catch (Exception e) {
				e.printStackTrace();
				throw new SGIErrorException("Não foi possível imprimir o Despacho");
			}
		} else {
			throw new SGIException("Despacho obrigatório.", Level.ERROR);
		}
	}
	
	public void evictCache(Object primaryKey) throws SGIException {
		dao.getEntityManager().getEntityManagerFactory().getCache()
				.evict(PessoaProcesso.class, primaryKey);
		dao.getEntityManager().getEntityManagerFactory().getCache()
		.evict(Processo.class, null);
	}

	public void evictPersistenceCache(Integer id) {
		Object primaryKey = id;
		dao.getEntityManager().getEntityManagerFactory().getCache().evict(Notificacao.class, primaryKey);
		Persistence.createEntityManagerFactory("xfweb").getCache().evict(br.com.nexen.florestal.model.Notificacao.class);
	}

}