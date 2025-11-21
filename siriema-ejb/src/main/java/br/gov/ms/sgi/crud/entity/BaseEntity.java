package br.gov.ms.sgi.crud.entity;

import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.MappedSuperclass;

import org.apache.commons.lang.ObjectUtils;
import org.apache.commons.lang.builder.HashCodeBuilder;
import org.apache.commons.lang.builder.ToStringBuilder;
import org.apache.log4j.Logger;

import br.gov.ms.imasul.siriema.extension.RecursiveToStringStyle;
import br.gov.ms.imasul.siriema.util.MD5Util;

@MappedSuperclass
public abstract class BaseEntity implements IBaseEntity, Auditable, Cloneable {
	/**
	 *
	 */
	private static final long serialVersionUID = 1L;
	protected static final Logger log = Logger.getRootLogger();

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	protected Integer id;

	public Integer getId() {
		return this.id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public boolean isPersistent() {
		return (id != null);
	}
	
	@Override
	public boolean equalsIgnoreId(IBaseEntity obj) {
		return this.toString().equals(obj.toString());
	}

	@Override
	public boolean equals(Object obj) {
		if (obj == null) {
			return false;
		}

		if (this.getClass() != obj.getClass()) {
			return false;
		}

		IBaseEntity that = (BaseEntity) obj;
		return (this.isPersistent() && that.isPersistent())
					? ObjectUtils.equals(this.getId(), that.getId())
							: equalsIgnoreId(that); 
	}

	@Override
	public String toString() {
		return ToStringBuilder.reflectionToString(this, new RecursiveToStringStyle());
	}

	@Override
	public int hashCode() {
		if (this.id == null) {
			return HashCodeBuilder.reflectionHashCode(this);
		}
		return id.hashCode();
	}
	
	@Override
	public String hashMD5() {
		return MD5Util.generate(new StringBuilder()
									.append(this.getClass().getSimpleName())
									.append(hashCode())
										.toString());
	}
	
	@SuppressWarnings("unchecked")
	public <E extends IBaseEntity>E self(){ 
		return (E)this;
	}
}