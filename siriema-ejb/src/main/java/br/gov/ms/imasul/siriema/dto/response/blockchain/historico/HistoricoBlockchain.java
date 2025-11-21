package br.gov.ms.imasul.siriema.dto.response.blockchain.historico;

import javax.persistence.*;
import java.util.Date;


@Entity
@Table(name = "historicoBlockchain")
public class HistoricoBlockchain {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    protected Integer id;

    @Temporal(TemporalType.TIMESTAMP)
    private Date data;

    private String usuario;

    private String hashblockchain;

    private Integer tipoRegistroBlockchain_id;

    private Integer declaracaoUso_id;


    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Date getData() {
        return data;
    }

    public void setData(Date data) {
        this.data = data;
    }

    public String getUsuario() {
        return usuario;
    }

    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }

    public String getHashblockchain() {
        return hashblockchain;
    }

    public void setHashblockchain(String hashblockchain) {
        this.hashblockchain = hashblockchain;
    }

    public Integer getTipoRegistroBlockchain_id() {
        return tipoRegistroBlockchain_id;
    }

    public void setTipoRegistroBlockchain_id(Integer tipoRegistroBlockchain_id) {
        this.tipoRegistroBlockchain_id = tipoRegistroBlockchain_id;
    }

    public Integer getDeclaracaoUso_id() {
        return declaracaoUso_id;
    }

    public void setDeclaracaoUso_id(Integer declaracaoUso_id) {
        this.declaracaoUso_id = declaracaoUso_id;
    }
}

