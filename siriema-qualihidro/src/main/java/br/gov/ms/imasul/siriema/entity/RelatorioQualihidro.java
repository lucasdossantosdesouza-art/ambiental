package br.gov.ms.imasul.siriema.entity;


import br.gov.ms.sgi.crud.entity.BaseEntity;

import javax.persistence.*;
import java.util.Date;
import java.util.List;

@Entity
@Table(name = "f_RelatorioQualihidro")
@DiscriminatorColumn(name = "tipo", discriminatorType = DiscriminatorType.STRING)
@DiscriminatorValue("NONE")
@Inheritance(strategy= InheritanceType.SINGLE_TABLE)
@NamedQueries({
        @NamedQuery(name = "RelatorioQualihidro.findRelatorioByColetaParamentoAndInteressado", query = "SELECT re FROM ColetaParametroMonitoramentoRelatorioEnsaio cpmre " +
                " JOIN cpmre.coletaParametroMonitoramento cpm " +
                " JOIN cpmre.relatorioEnsaio re " +
                " JOIN re.interessados ri " +
                " WHERE cpm.coleta = :coleta " +
                " AND ri.pessoa = :interessado " +
                " AND cpm.id IN :coletaParametrosMonitoramento"),
        @NamedQuery(name = "RelatorioQualihidro.findRelatorioByColetas", query = "SELECT re FROM ColetaParametroMonitoramentoRelatorioEnsaio cpmre " +
                " JOIN cpmre.coletaParametroMonitoramento cpm " +
                " JOIN cpmre.relatorioEnsaio re " +
                " WHERE cpm.coleta IN :coletas")
})
@NamedNativeQueries({
        @NamedNativeQuery(name = "RelatorioQualihidro.buscarUltimoAnoDoRelatorio", query = "SELECT MAX(r.ano) FROM f_RelatorioQualihidro r "),
        @NamedNativeQuery(name = "RelatorioQualihidro.buscarProximoNumeroDoRelatorio", query = "SELECT NEXT VALUE FOR SequenceNumeroRelatorioQualihidro "),
        @NamedNativeQuery(name = "RelatorioQualihidro.restartarValorSequenceNumeroRelatorioQualihidro", query = "ALTER SEQUENCE SequenceNumeroRelatorioQualihidro RESTART WITH 1")
})
public abstract class RelatorioQualihidro extends BaseEntity{

    private Integer numero;
    private Integer ano;
    private String caminhoRelatorio;
    @OneToMany(mappedBy = "relatorioQualiHidro", cascade = {CascadeType.PERSIST, CascadeType.MERGE, CascadeType.REFRESH, CascadeType.REMOVE})
    private List<Interessado> interessados;
    @JoinColumn(name = "usuario_id")
    @OneToOne(targetEntity = Usuario.class)
    private Usuario usuario;
    @Temporal(TemporalType.TIMESTAMP)
    private Date dataEmissao;
    @Column
    private String tipo;

    public Integer getNumero() {
        return numero;
    }

    public void setNumero(Integer numero) {
        this.numero = numero;
    }

    public Integer getAno() {
        return ano;
    }

    public void setAno(Integer ano) {
        this.ano = ano;
    }

    public String getCaminhoRelatorio() {
        return caminhoRelatorio;
    }

    public void setCaminhoRelatorio(String caminhoRelatorio) {
        this.caminhoRelatorio = caminhoRelatorio;
    }

    public List<Interessado> getInteressados() {
        return interessados;
    }

    public void setInteressados(List<Interessado> interessados) {
        this.interessados = interessados;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

    public Date getDataEmissao() {
        return dataEmissao;
    }

    public void setDataEmissao(Date dataEmissao) {
        this.dataEmissao = dataEmissao;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }
}
