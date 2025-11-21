/**
 * 
 */
package br.com.nexen.florestal.facade.update;

import br.com.nexen.florestal.util.ProcessoDocumentosZIP;
import br.com.nexen.xfweb.exception.FacadeException;
import br.com.nexen.xfweb.facade.EmptyFacade;
import br.com.nexen.xfweb.facade.XFacadeContext;
import org.apache.commons.io.IOUtils;

import javax.servlet.ServletOutputStream;
import java.io.FileInputStream;
import java.io.IOException;

public class FacadeZipProcesso extends EmptyFacade {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;


	@Override
	public void execute(XFacadeContext facadeContext) throws FacadeException {
		try {
			final ProcessoDocumentosZIP processoDocumentosZIP = new ProcessoDocumentosZIP(facadeContext.getRequest().getXOId());
			final byte[] b = IOUtils.toByteArray(new FileInputStream(processoDocumentosZIP.getZip().getAbsolutePath()));

			ServletOutputStream out = facadeContext.getResponse().getOutputStream();
			facadeContext.getResponse().reset();
			facadeContext.getResponse().setHeader("Content-Disposition", "attachment;filename="+processoDocumentosZIP.getZip().getName());
			facadeContext.getResponse().setContentType("application/octet-stream");
			facadeContext.getResponse().setContentLength(b.length);
			out.write(b);
			out.flush();
			out.close();
		} catch (IOException e) {
			e.printStackTrace();
		}
	}
}
