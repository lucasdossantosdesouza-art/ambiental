package br.gov.ms.imasul.siriema.entity;



import br.gov.ms.imasul.siriema.util.MD5Util;
import br.gov.ms.sgi.crud.entity.IBaseEntity;

import javax.persistence.*;
import java.io.Serializable;
import java.util.Date;
import java.util.Objects;

import static javax.persistence.GenerationType.IDENTITY;

@NamedQueries({
                @NamedQuery( name = "PendenciaProcesso.findPendenciaByProcesso", query = "Select p From PendenciaProcesso p Where p.processo.id = :pkProcesso"),
                @NamedQuery( name = "PendenciaProcesso.findLastPendenciaByProcesso", query = "Select p From PendenciaProcesso p Where p.processo.id = :pkProcesso" +
                        " And p.status IN :status " +
                        " ORDER BY p.pkPendenciaProcesso DESC "),
                @NamedQuery( name = "PendenciaProcesso.findPendenciaByProcessoAndOrderByPkPendenciaProcesso", query = "Select p From PendenciaProcesso p Where p.processo.id = :pkProcesso " +
                        "AND p.status Not In (1) ORDER BY p.pkPendenciaProcesso DESC "),
                @NamedQuery( name = "PendenciaProcesso.findPendenciaProcessoByStatus",query = "select p From PendenciaProcesso p Where p.processo.id = :pkProcesso"
                        + " And p.status in :status " ),
                @NamedQuery( name = "PendenciaProcesso.findPendenciaAbertaByProcesso",
                        query = "select p From PendenciaProcesso p Where p.processo.id = :processo "
                + "And p.status = 0 " )
        } )

@Entity
@Table( name = "f_PendenciaProcesso" )
public class PendenciaProcesso implements Serializable, IBaseEntity {
    @Id
    @GeneratedValue( strategy = IDENTITY )
    private Integer pkPendenciaProcesso;
    private String titulo;

    @Lob
    @Basic( fetch = FetchType.EAGER )
    private String descricao;

    private Integer status;

    @Temporal( TemporalType.TIMESTAMP )
    private Date data;

    public static final int ABERTA = 0;
    public static final int CANCELADA = 1;
    public static final int RESOLVIDA = 2;
    public static final int RESPONDIDA = 3;

    @ManyToOne( targetEntity = Processo.class )
    @JoinColumn( name = "fkProcesso" )
    private Processo processo;

    @ManyToOne(targetEntity = PessoaFisica.class )
    @JoinColumn( name = "fkTecnico" )
    private PessoaFisica tecnico;

    public PendenciaProcesso() {
    }

    public Integer getPkPendenciaProcesso() {
        return pkPendenciaProcesso;
    }

    public void setPkPendenciaProcesso(Integer pkPendenciaProcesso) {
        this.pkPendenciaProcesso = pkPendenciaProcesso;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public Integer getStatus() {
        return status;
    }

    public void setStatus(Integer status) {
        this.status = status;
    }

    public Date getData() {
        return data;
    }

    public void setData(Date data) {
        this.data = data;
    }

    public Processo getProcesso() {
        return processo;
    }

    public void setProcesso(Processo processo) {
        this.processo = processo;
    }

    public PessoaFisica getTecnico() {
        return tecnico;
    }

    public void setTecnico(PessoaFisica tecnico) {
        this.tecnico = tecnico;
    }

    public String getNomeStatus() {
        String nomeStatus = null;
        switch( this.status.intValue() ) {
            case PendenciaProcesso.ABERTA: {
                nomeStatus = "ABERTA";
                break;
            }
            case PendenciaProcesso.CANCELADA: {
                nomeStatus = "CANCELADA";
                break;
            }
            case PendenciaProcesso.RESOLVIDA: {
                nomeStatus = "RESOLVIDA";
                break;
            }
            case PendenciaProcesso.RESPONDIDA: {
                nomeStatus = "RESPONDIDA";
                break;
            }
        }
        return nomeStatus;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        PendenciaProcesso that = (PendenciaProcesso) o;
        return Objects.equals(pkPendenciaProcesso, that.pkPendenciaProcesso) &&
                Objects.equals(titulo, that.titulo) &&
                Objects.equals(descricao, that.descricao) &&
                Objects.equals(status, that.status) &&
                Objects.equals(data, that.data) &&
                Objects.equals(processo, that.processo) &&
                Objects.equals(tecnico, that.tecnico);
    }

    @Override
    public int hashCode() {

        return Objects.hash(pkPendenciaProcesso, titulo, descricao, status, data, processo, tecnico);
    }

    @Override
    public Integer getId() {
        return pkPendenciaProcesso;
    }

    @Override
    public void setId(Integer id) {
        setPkPendenciaProcesso(id);

    }

    @Override
    public boolean isPersistent() {
        return (pkPendenciaProcesso != null);
    }

    @Override
    public boolean equalsIgnoreId(IBaseEntity obj) {
        return this.toString().equals(obj.toString());
    }

    @Override
    public String hashMD5() {
        return MD5Util.generate(new StringBuilder()
                .append(this.getClass().getSimpleName())
                .append(hashCode())
                .toString());
    }
}