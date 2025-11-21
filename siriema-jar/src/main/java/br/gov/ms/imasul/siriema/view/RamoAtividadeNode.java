package br.gov.ms.imasul.siriema.view;

import java.util.List;

import javax.ejb.EJB;
import javax.inject.Named;
import javax.naming.Context;
import javax.naming.InitialContext;
import javax.naming.NamingException;

import org.richfaces.model.TreeNodeImpl;

import br.gov.ms.imasul.siriema.bo.IRamoAtividadeBO;
import br.gov.ms.imasul.siriema.entity.RamoAtividade;
import br.gov.ms.sgi.crud.exception.SGIException;

import com.google.common.collect.Lists;

@Named
public class RamoAtividadeNode extends TreeNodeImpl {
	
	@EJB IRamoAtividadeBO ramoAtividadeBO;

	private List<RamoAtividadeNode> children;
	private RamoAtividade ramoAtividade;
	
	private String type;

	private Integer childrenCount = null;
	
	public RamoAtividadeNode(RamoAtividade ramoAtividade, String type) throws NamingException {
		Context ctx;
		try {
			if (ramoAtividadeBO == null) {
				ctx = new InitialContext();
				ramoAtividadeBO = (IRamoAtividadeBO) ctx.lookup("java:app/siriema-ejb/RamoAtividadeBO!br.gov.ms.imasul.siriema.bo.IRamoAtividadeBO");
			}
			
			this.setRamoAtividade(ramoAtividade);
			this.setType(type);
			
		} catch (NamingException e) {
			e.printStackTrace();
		}
	}

	public synchronized List<RamoAtividadeNode> getChildren() throws SGIException, NamingException {
		if (children == null) {
			children = Lists.newArrayList();
			List<RamoAtividade> filhos = ramoAtividadeBO.getNodes(ramoAtividade.getId());
			for(RamoAtividade filho : filhos) {
				children.add(new RamoAtividadeNode(filho, "corpo"));
			}
		}
		return children;
	}

	public RamoAtividade getRamoAtividade() {
		return ramoAtividade;
	}

	public void setRamoAtividade(RamoAtividade ramoAtividade) {
		this.ramoAtividade = ramoAtividade;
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
				childrenCount = ramoAtividadeBO.getNodesCount(ramoAtividade.getId());
			}
		} catch (SGIException e) {
			
		}
		return (childrenCount == 0 ? true : false);
	}
	
	


}