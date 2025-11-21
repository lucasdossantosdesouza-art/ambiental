package br.gov.ms.imasul.siriema.view;

import java.util.List;

import javax.inject.Named;
import javax.naming.Context;
import javax.naming.InitialContext;
import javax.naming.NamingException;

import org.richfaces.model.TreeNodeImpl;

import br.gov.ms.imasul.siriema.bo.IBaciaBO;
import br.gov.ms.imasul.siriema.entity.Bacia;
import br.gov.ms.sgi.crud.exception.SGIException;

import com.google.common.collect.Lists;

@Named
public class BaciaNode extends TreeNodeImpl {

	private IBaciaBO baciaBO;

	private List<BaciaNode> children;
	private Bacia bacia;

	private String type;

	private Integer childrenCount = null;

	public BaciaNode(Bacia bacia, String type) throws NamingException {
		Context ctx;
		try {
			if (this.baciaBO == null) {
				ctx = new InitialContext();
				this.baciaBO = (IBaciaBO) ctx.lookup("java:app/siriema-ejb/BaciaBO!br.gov.ms.imasul.siriema.bo.IBaciaBO");
			}

			this.setBacia(bacia);
			this.setType(type);

		} catch (NamingException e) {
			e.printStackTrace();
		}
	}

	public synchronized List<BaciaNode> getChildren() throws SGIException, NamingException {
		if (children == null) {
			children = Lists.newArrayList();
			List<Bacia> filhos = baciaBO.getNodes(this.bacia.getId());
			for(Bacia filho : filhos) {
				children.add(new BaciaNode(filho, "corpo"));
			}
		}
		return children;
	}

	public Bacia getBacia() {
		return bacia;
	}

	public void setBacia(Bacia bacia) {
		this.bacia = bacia;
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
				childrenCount = baciaBO.getNodesCount(this.bacia.getId());
			}
		} catch (SGIException e) {
			e.printStackTrace();
		}
		return (childrenCount == 0 ? true : false);
	}
}