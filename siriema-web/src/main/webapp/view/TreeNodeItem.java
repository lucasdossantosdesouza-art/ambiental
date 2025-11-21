package br.gov.ms.imasul.siriema.web.view;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class TreeNodeItem implements Serializable {

    private String type;       // "tipo", "sigla" ou "corpo"
    private String label;      // Texto apresentado no nó (Tipo, Sigla ou Nome)
    private Object payload;    // Opcional: DTO/entidade atrelada (ex.: CorpoDaguaDTO)
    private List<TreeNodeItem> children = new ArrayList<>();

    public TreeNodeItem() {}

    public TreeNodeItem(String type, String label) {
        this.type = type;
        this.label = label;
    }

    public TreeNodeItem(String type, String label, Object payload) {
        this.type = type;
        this.label = label;
        this.payload = payload;
    }

    public boolean isLeaf() {
        return children == null || children.isEmpty();
    }

    // Getters/Setters
    public String getType() { return type; }
    public void setType(String type) { this.type = type; }

    public String getLabel() { return label; }
    public void setLabel(String label) { this.label = label; }

    public Object getPayload() { return payload; }
    public void setPayload(Object payload) { this.payload = payload; }

    public List<TreeNodeItem> getChildren() { return children; }
    public void setChildren(List<TreeNodeItem> children) { this.children = children; }
}