package br.gov.ms.imasul.siriema.filter;

import org.apache.log4j.Logger;

import java.io.IOException;

import javax.enterprise.context.BusyConversationException;
import javax.enterprise.context.NonexistentConversationException;
import javax.servlet.Filter;
import javax.servlet.FilterChain;
import javax.servlet.FilterConfig;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebFilter;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * 
 */
@WebFilter(filterName = "RootFilter", urlPatterns = {"/*"})
public class RootFilter implements Filter {
	
	FilterConfig config;

	protected static Logger logger = Logger.getRootLogger();

	@Override
	public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) throws IOException, ServletException {
		try {
			HttpServletResponse res = (HttpServletResponse) response;
			HttpServletRequest req = (HttpServletRequest) request;

			res.setHeader("Expires", "0");

			chain.doFilter(req, res);
		}catch (NonexistentConversationException | BusyConversationException e){
			logger.warn("Sessão expirada, reiniciando conversação!");
		}
	}
	
	@Override
	public void init(FilterConfig filterConfig) throws ServletException {
		this.config = filterConfig;
	}
	
	@Override
	public void destroy() {
		this.config = null;
	}
	
}
