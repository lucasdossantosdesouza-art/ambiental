package br.gov.ms.sgi.crud.startup;

import java.net.URL;

import javax.annotation.PostConstruct;
import javax.annotation.PreDestroy;
import javax.ejb.Singleton;
import javax.ejb.Startup;

import org.apache.log4j.Logger;
import org.apache.log4j.xml.DOMConfigurator;

import br.com.nexen.xfweb.jpa.JPAUtil;

@Singleton
@Startup
public class SystemStartup {

	private static final String LOG4J_XML = "/META-INF/log4j.xml";
	private Logger logger = null;

	private void initializeLog4j(String xml) {
		URL url = this.getClass().getResource(LOG4J_XML);

		if (url == null || url.getFile().length() == 0) {
			throw new RuntimeException("Log4j config file [" + LOG4J_XML + "] not found.");
		}

		DOMConfigurator.configure(url.getFile());
		logger = Logger.getLogger(this.getClass());
		logger.info("Log4j was initialized with [" + LOG4J_XML + "] config file.");
		
		if (logger.isDebugEnabled()) {
			System.setProperty("com.sun.xml.ws.transport.http.client.HttpTransportPipe.dump", "true");
		}
	}

	@PostConstruct
	public void startup() {
		this.initializeLog4j(LOG4J_XML);
	}
	
	@PreDestroy
	private void shutdown() { 
		JPAUtil.close();
	}

}
