package br.gov.ms.imasul.siriema.dto.request.blockchain;

import java.util.Date;

import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

import br.gov.ms.sgi.crud.annotation.SQLDate;
import br.gov.ms.sgi.crud.entity.BaseEntity;

public class TituloCotaReservaLegalRequestDTO {

    private Integer id;

    /**
     * Número do termo.
     */
    private String numeroTermo;

    /**
     * Data do documento de emissão do termo
     */
    @Temporal(TemporalType.TIMESTAMP)
    private Date dataEmissao;

    /**
     * Quantidade de cotas.
     */
    private Double quantidadeCotas;

    /**
     *
     */
    public String getNumeroTermo() {
        return this.numeroTermo;
    }

    /**
     *
     */
    public void setNumeroTermo(String numeroTermo) {
        this.numeroTermo = numeroTermo;
    }

    /**
     *
     */
    public Date getDataEmissao() {
        return this.dataEmissao;
    }

    /**
     *
     */
    public void setDataEmissao(Date dataEmissao) {
        this.dataEmissao = dataEmissao;
    }

    public Double getQuantidadeCotas() {
        return quantidadeCotas;
    }

    public void setQuantidadeCotas(Double quantidadeCotas) {
        this.quantidadeCotas = quantidadeCotas;
    }


    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }
}

		