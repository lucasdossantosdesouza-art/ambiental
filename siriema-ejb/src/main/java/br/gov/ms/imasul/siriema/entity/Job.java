package br.gov.ms.imasul.siriema.entity;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.NamedQuery;
import javax.persistence.Table;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.adapters.XmlJavaTypeAdapter;

import br.com.common.listener.entity.enums.AtivoEnum;
import br.com.common.util.adapter.LongAdapter;

/**
*
* @author <a href="mailto:esbarros@fazenda.ms.gov.br">Everton Barros</a>
*/
@Entity
@Table(name = "F_JOB")
@NamedQuery(name = "Job.findAllJobs", query = "SELECT j FROM Job j WHERE j.ativo = :p0")
@XmlRootElement
public class Job implements Serializable {

	private static final long serialVersionUID = 1L;
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID")
    private Long id;  
    
    @Column(name = "DESCRICAO")
    private String descricao;
    
    @Column(name = "PATH")
    private String pathMethod;
    
    @Column(name = "EXPRESSION_CRON")
    private String expressionCron;
    
    @Column(name = "ATIVO")
    @Enumerated(EnumType.ORDINAL)
    private AtivoEnum ativo;
    
    public Job() {
    }

    @XmlElement(name = "id")
    @XmlJavaTypeAdapter(LongAdapter.class)
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
		this.id = id;
	}

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (id != null ? id.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        if (!(object instanceof Job)) {
            return false;
        }
        Job other = (Job) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "br.gov.ms.imasul.siriema.entity.Job[ id=" + id + " ]";
    }	

	public AtivoEnum getAtivo() {
		return ativo;
	}

	public void setAtivo(AtivoEnum ativo) {
		this.ativo = ativo;
	}

	public String getExpressionCron() {
		return expressionCron;
	}

	public void setExpressionCron(String expressionCron) {
		this.expressionCron = expressionCron;
	}

	public String getPathMethod() {
		return pathMethod;
	}

	public void setPathMethod(String pathMethod) {
		this.pathMethod = pathMethod;
	}
}