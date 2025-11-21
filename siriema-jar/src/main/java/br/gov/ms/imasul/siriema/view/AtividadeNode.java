package br.gov.ms.imasul.siriema.view;

import java.util.List;

import javax.inject.Named;
import javax.naming.Context;
import javax.naming.InitialContext;
import javax.naming.NamingException;

import org.richfaces.model.TreeNodeImpl;

import br.gov.ms.imasul.siriema.bo.IAtividadeBO;
import br.gov.ms.imasul.siriema.entity.Atividade;
import br.gov.ms.sgi.crud.exception.SGIException;

import com.google.common.collect.Lists;

@Named
public class AtividadeNode extends TreeNodeImpl {

	private IAtividadeBO atividadeBO;

	private List<AtividadeNode> children;
	private Atividade atividade;

	private String type;

	private Integer childrenCount = null;

	public AtividadeNode(Atividade atividade, String type) throws NamingException {
		Context ctx;
		try {
			if (this.atividadeBO == null) {
				ctx = new InitialContext();
				this.atividadeBO = (IAtividadeBO) ctx.lookup("java:app/siriema-ejb/AtividadeBO!br.gov.ms.imasul.siriema.bo.IAtividadeBO");
			}

			this.setAtividade(atividade);
			this.setType(type);

		} catch (NamingException e) {
			e.printStackTrace();
		}
	}

	public synchronized List<AtividadeNode> getChildren() throws SGIException, NamingException {
		if (children == null) {
			children = Lists.newArrayList();
			List<Atividade> filhos = atividadeBO.getNodes(this.atividade.getId());
			for(Atividade filho : filhos) {
				children.add(new AtividadeNode(filho, "corpo"));
			}
		}
		return children;
	}

	public Atividade getAtividade() {
		return atividade;
	}

	public void setAtividade(Atividade atividade) {
		this.atividade = atividade;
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
				childrenCount = atividadeBO.getNodesCount(this.atividade.getId());
			}
		} catch (SGIException e) {
			e.printStackTrace();
		}
		return (childrenCount == 0 ? true : false);
	}
}