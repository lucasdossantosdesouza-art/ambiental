package br.gov.ms.sgi.crud.entity;

import br.gov.ms.imasul.siriema.util.MD5Util;

public abstract class BaseWrapper implements IBase {

    protected Integer id;

    @Override
    public Integer getId() {
        return id;
    }

    @Override
    public void setId(Integer id) {
        this.id = id;
    }

    @Override
    public String hashMD5() {
        return MD5Util.generate(new StringBuilder()
                .append(this.getClass().getSimpleName())
                .append(hashCode())
                .toString());
    }
}
