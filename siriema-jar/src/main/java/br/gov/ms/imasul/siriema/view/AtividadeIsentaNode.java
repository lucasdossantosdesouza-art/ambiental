package br.gov.ms.imasul.siriema.view;

import java.util.List;

import javax.ejb.EJB;
import javax.inject.Named;
import javax.naming.Context;
import javax.naming.InitialContext;
import javax.naming.NamingException;

import org.richfaces.model.TreeNodeImpl;

import br.gov.ms.imasul.siriema.bo.IAtividadeIsentaBO;
import br.gov.ms.imasul.siriema.entity.AtividadeIsentas;
import br.gov.ms.sgi.crud.exception.SGIException;

import com.google.common.collect.Lists;

@Named
public class AtividadeIsentaNode extends TreeNodeImpl {
	
	@EJB IAtividadeIsentaBO atividadeIsentaBO;
	
	private List<AtividadeIsentaNode> children;
	private AtividadeIsentas atividadeIsenta;
	
	private String type;

	private Integer childrenCount = null;
	
	private Boolean expande = true;
	
	public AtividadeIsentaNode(AtividadeIsentas atividadeIsenta, String type) throws NamingException {
		Context ctx;
		try {
			if (atividadeIsentaBO == null) {
				ctx = new InitialContext();
				atividadeIsentaBO = (IAtividadeIsentaBO) ctx.lookup("java:app/siriema-ejb/AtividadeIsentaBO!br.gov.ms.imasul.siriema.bo.IAtividadeIsentaBO");
			}
			
			this.setAtividadeIsenta(atividadeIsenta);
			this.setType(type);
			
		} catch (NamingException e) {
			e.printStackTrace();
		}
	}

	public synchronized List<AtividadeIsentaNode> getChildren(Boolean tipoFilho) throws SGIException, NamingException {
			children = Lists.newArrayList();
			List<AtividadeIsentas> filhos = atividadeIsentaBO.getNodes(atividadeIsenta.getId(), tipoFilho);
			for(AtividadeIsentas filho : filhos) {
				children.add(new AtividadeIsentaNode(filho, "corpo"));
		}
		return children;
	}
	
	public synchronized List<AtividadeIsentaNode> getChildren() throws SGIException, NamingException {
		if (children == null) {
			children = Lists.newArrayList();
			List<AtividadeIsentas> filhos = atividadeIsentaBO.getNodes(atividadeIsenta.getId(), true);
			for(AtividadeIsentas filho : filhos) {
				children.add(new AtividadeIsentaNode(filho, "corpo"));
				
				
			}
		}
		return children;
	}
	
	public AtividadeIsentas getAtividadeIsenta() {
		return atividadeIsenta;
	}

	public void setAtividadeIsenta(AtividadeIsentas atividadeIsenta) {
		this.atividadeIsenta = atividadeIsenta;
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
				childrenCount = atividadeIsentaBO.getNodesCount(atividadeIsenta.getId());
			}
		} catch (SGIException e) {
			
		}
		return (childrenCount == 0 ? true : false);
	}

	public Boolean getExpande() {
		return expande;
	}

	public void setExpande(Boolean expande) {
		this.expande = expande;
	}
}