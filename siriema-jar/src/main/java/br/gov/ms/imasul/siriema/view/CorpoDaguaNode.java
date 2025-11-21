package br.gov.ms.imasul.siriema.view;

import java.util.List;

import javax.inject.Named;
import javax.naming.Context;
import javax.naming.InitialContext;
import javax.naming.NamingException;

import org.richfaces.model.TreeNodeImpl;

import br.gov.ms.imasul.siriema.bo.ICorpoDaguaBO;
import br.gov.ms.imasul.siriema.entity.CorpoDagua;
import br.gov.ms.sgi.crud.exception.SGIException;

import com.google.common.collect.Lists;

@Named
public class CorpoDaguaNode extends TreeNodeImpl {
	
	private ICorpoDaguaBO corpoDaguaBO;

	private List<CorpoDaguaNode> children;
	private CorpoDagua corpoDagua;
	
	private String type;

	private Integer childrenCount = null;

	/** >>> Necessário para JSF/RichFaces (reflexão/serialização) */
	public CorpoDaguaNode() {
	}

	public CorpoDaguaNode(CorpoDagua corpoDagua, String type) throws NamingException {
		Context ctx;
		try {
			if (corpoDaguaBO == null) {
				ctx = new InitialContext();
				corpoDaguaBO = (ICorpoDaguaBO) ctx.lookup("java:app/siriema-ejb/CorpoDaguaBO!br.gov.ms.imasul.siriema.bo.ICorpoDaguaBO");
			}
			
			this.setCorpoDagua(corpoDagua);
			this.setType(type);
			
		} catch (NamingException e) {
			e.printStackTrace();
		}
	}

	// >>> helper
	private boolean isTipo(String t) { return t != null && t.equals(this.type); }
	private static boolean notEmpty(String s){ return s!=null && !s.trim().isEmpty(); }

	private boolean isUnidade() {
		return "unidade".equals(this.type);
	}
	private boolean hasNomeUnida() {
		return corpoDagua != null
				&& corpoDagua.getNomeUnida() != null
				&& !corpoDagua.getNomeUnida().trim().isEmpty();
	}

	private boolean hasClassificacao() {
		return corpoDagua != null && (
				notEmpty(corpoDagua.getUHeAfl()) ||
						notEmpty(corpoDagua.getClsStyle()) ||
						notEmpty(corpoDagua.getRotulo())
		);
	}

	/** Monta: U_HE_AFL > CLS_STYLE > ROTULO (omitindo vazios) */
	public String getClassificacaoLabel() {
		if (corpoDagua == null) return "-";
		String u = trimToNull(corpoDagua.getUHeAfl());
		String c = trimToNull(corpoDagua.getClsStyle());
		String r = trimToNull(corpoDagua.getRotulo());
		StringBuilder sb = new StringBuilder();
		if (u != null) sb.append(u);
		if (c != null) { if (sb.length() > 0) sb.append(" > "); sb.append(c); }
		if (r != null) { if (sb.length() > 0) sb.append(" > "); sb.append(r); }
		return sb.length() == 0 ? "-" : sb.toString();
	}

	private static String trimToNull(String s) {
		if (s == null) return null;
		s = s.trim();
		return s.isEmpty() ? null : s;
	}

	public synchronized List<CorpoDaguaNode> getChildren() throws SGIException, NamingException {
		if (corpoDagua == null) return java.util.Collections.emptyList();

		// "classificacao" é sempre folha
		if (isTipo("classificacao")) return java.util.Collections.emptyList();


		if (children == null) {
			children = Lists.newArrayList();
			if (isTipo("unidade")) {
				// filhos da "unidade": somente "classificacao"
				if (hasClassificacao()) {
					children.add(new CorpoDaguaNode(this.corpoDagua, "classificacao"));
				}
			} else {

				List<CorpoDagua> filhos = corpoDaguaBO.getNodes(corpoDagua.getId());
				for (CorpoDagua filho : filhos) {
					children.add(new CorpoDaguaNode(filho, "corpo"));
				}
				// o ÚLTIMO filho: "unidade" (rótulo vindo de NOME_UNIDA do BD)
				// por fim, o nó "unidade" se houver nome_unida
				if (corpoDagua.getNomeUnida() != null && !corpoDagua.getNomeUnida().trim().isEmpty()) {
					children.add(new CorpoDaguaNode(this.corpoDagua, "unidade"));
				}
			}

		}
		return children;
	}

	public CorpoDagua getCorpoDagua() {
		return corpoDagua;
	}

	public void setCorpoDagua(CorpoDagua corpoDagua) {
		this.corpoDagua = corpoDagua;
	}

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	public void setChildren(List<CorpoDaguaNode> children) { this.children = children; }

	@Override
	public boolean isLeaf() {
		if (corpoDagua == null) return true;

		// "classificacao" = folha
		if (isTipo("classificacao")) return true;
		if (isTipo("unidade")) return false;

		try {
			if (childrenCount ==  null) {
				childrenCount = corpoDaguaBO.getNodesCount(corpoDagua.getId());
			}
		} catch (SGIException e) {
			return false;
		}
		boolean hasUnidade = corpoDagua.getNomeUnida() != null && !corpoDagua.getNomeUnida().trim().isEmpty();
		if (childrenCount == 0 && hasUnidade) return false; // terá "unidade"
		return (childrenCount == 0);
	}


}