package br.gov.ms.imasul.siriema.view;

import java.util.List;

import javax.inject.Named;
import javax.naming.Context;
import javax.naming.InitialContext;
import javax.naming.NamingException;

import org.richfaces.model.TreeNodeImpl;

import br.gov.ms.imasul.siriema.bo.ICentroInformacaoBO;
import br.gov.ms.imasul.siriema.entity.CentroInformacao;
import br.gov.ms.sgi.crud.exception.SGIException;

import com.google.common.collect.Lists;

@Named
public class CentroInformacaoNode extends TreeNodeImpl {

	private ICentroInformacaoBO centroInformacaoBO;

	private List<CentroInformacaoNode> children;
	private CentroInformacao centroInformacao;

	private String type;

	private Integer childrenCount = null;

	public CentroInformacaoNode(CentroInformacao centroInformacao, String type) throws NamingException {
		Context ctx;
		try {
			if (this.centroInformacaoBO == null) {
				ctx = new InitialContext();
				this.centroInformacaoBO = (ICentroInformacaoBO) ctx.lookup("java:app/siriema-ejb/CentroInformacaoBO!br.gov.ms.imasul.siriema.bo.ICentroInformacaoBO");
			}

			this.setCentroInformacao(centroInformacao);
			this.setType(type);

		} catch (NamingException e) {
			e.printStackTrace();
		}
	}

	public synchronized List<CentroInformacaoNode> getChildren() throws SGIException, NamingException {
		if (children == null) {
			children = Lists.newArrayList();
			List<CentroInformacao> filhos = centroInformacaoBO.getNodes(this.centroInformacao.getId());
			for(CentroInformacao filho : filhos) {
				children.add(new CentroInformacaoNode(filho, "corpo"));
			}
		}
		return children;
	}

	public CentroInformacao getCentroInformacao() {
		return centroInformacao;
	}

	public void setCentroInformacao(CentroInformacao centroInformacao) {
		this.centroInformacao = centroInformacao;
	}

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	@Override
	public boolean isLeaf() {
		try {
			if (childrenCount ==  null) {
				childrenCount = centroInformacaoBO.getNodesCount(this.centroInformacao.getId());
			}
		} catch (SGIException e) {
			e.printStackTrace();
		}
		return (childrenCount == 0 ? true : false);
	}
}