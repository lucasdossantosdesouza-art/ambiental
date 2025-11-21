package br.gov.ms.imasul.siriema.wrapper;


import br.gov.ms.imasul.siriema.entity.Coleta;
import br.gov.ms.imasul.siriema.entity.Interessado;

import java.util.Date;

public class RelatorioEnsaioWrapper {

    private Integer id;

    private String numero;

    private Interessado interessado;

    private Date dataEmissao;

    private Coleta coleta;

    public RelatorioEnsaioWrapper() {
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;

        RelatorioEnsaioWrapper that = (RelatorioEnsaioWrapper) o;

        return id != null ? id.equals(that.id) : that.id == null;
    }

    @Override
    public int hashCode() {
        return id != null ? id.hashCode() : 0;
    }

    public RelatorioEnsaioWrapper(Integer id, String numero, Interessado interessado, Date dataEmissao, Coleta coleta) {
        this.id = id;
        this.numero = numero;
        this.interessado = interessado;
        this.dataEmissao = dataEmissao;
        this.coleta = coleta;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNumero() {
        return numero;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

    public Interessado getInteressado() {
        return interessado;
    }

    public void setInteressado(Interessado interessado) {
        this.interessado = interessado;
    }

    public Date getDataEmissao() {
        return dataEmissao;
    }

    public void setDataEmissao(Date dataEmissao) {
        this.dataEmissao = dataEmissao;
    }

    public Coleta getColeta() {
        return coleta;
    }

    public void setColeta(Coleta coleta) {
        this.coleta = coleta;
    }
}
