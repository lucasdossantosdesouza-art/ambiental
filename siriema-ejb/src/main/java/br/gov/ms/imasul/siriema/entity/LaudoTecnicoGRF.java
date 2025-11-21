/**
 *
 */
package br.gov.ms.imasul.siriema.entity;

import br.gov.ms.imasul.siriema.domain.ResponsavelRelatorioFotografico;
import br.gov.ms.imasul.siriema.domain.SituacaoLaudoTecnicoGRF;
import br.gov.ms.sgi.crud.entity.BaseEntity;

import javax.persistence.*;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;


@Entity
@Table(name = "f_LaudoTecnicoGRF")
@NamedNativeQueries({
        @NamedNativeQuery(name = "LaudoTecnicoGRF.buscarProximoNumeroSequence",
                query = "SELECT NEXT VALUE FOR SequenciaLaudoTecnicoGRF")
})
@NamedQueries({
        @NamedQuery(name = "findAllLaudoTecnico", query = "Select a From LaudoTecnicoGRF a"),
        @NamedQuery(name = "f_LaudoTecnicoGRF.findMaxNumero", query = "Select Max(a.numero) + 1 From LaudoTecnicoGRF a"),
        @NamedQuery(name = "findLaudoTecnicoByProcesso", query = "Select a From LaudoTecnicoGRF a where a.processo.id = :pkProcesso"),
        @NamedQuery(name = "findLaudoTecnicoByProcessoAndSituacaoLaudo", query = "Select a From LaudoTecnicoGRF a where a.processo.id = :pkProcesso and a.situacaoLaudoTecnicoGRF in :situacoes")
})
public class LaudoTecnicoGRF extends BaseEntity {


    private String numero;

    @ManyToOne(targetEntity = Pessoa.class)
    @JoinColumn(name = "pessoa_id")
    private Pessoa autor;

    /**
     * Data da Criação
     */
    @Temporal(TemporalType.TIMESTAMP)
    private Date dataCriacao;

    @Temporal(TemporalType.TIMESTAMP)
    private Date dataAlteracao;

    @ManyToOne(targetEntity = Processo.class)
    @JoinColumn(name = "processo_id")
    private Processo processo;

    /**
     * Situação do laudo Pode ser: Criado, Concluído, Excluído
     */
    @Column(name = "situacaoLaudoTecnico_id")
    @Enumerated(EnumType.ORDINAL)
    private SituacaoLaudoTecnicoGRF situacaoLaudoTecnicoGRF;

    private Boolean vistoriaImovel;

    private String observacoes;

    private String art;

    @Column(name = "especie_protegida")
    private Boolean especieProtegida;

    @Column(name = "especie_preservada")
    private Boolean especiePreservada;

    @Column(name = "termo_compromisso")
    private Boolean termoCompromisso;

    @Column(name = "projeto_manejo")
    private Boolean projetoManejo;

    private String especies;

    @Column(name = "manejo_conservacao")
    private Boolean manejoConservacao;

    private String folhas;

    private Boolean parecerfavoravel;

    @Column(name = "dados_oficio")
    private String dadosOficio;

    @ManyToOne(targetEntity = Pessoa.class)
    @JoinColumn(name = "tecnico_principal")
    private Pessoa tecnicoPrincipal;

    @OneToMany(mappedBy = "laudoTecnicoGRF", cascade = {CascadeType.ALL} ,fetch = FetchType.EAGER)
    private List<DocumentoSatelite> documentosSatelite = new ArrayList<>();

    @OneToMany(mappedBy = "laudoTecnicoGRFFot", cascade = {CascadeType.ALL},fetch = FetchType.EAGER)
    private List<RelatorioFotografico> relatoriosFotografico = new ArrayList<>();

    private Boolean relatorioFotograficoTecnico;

    public String getNumero() {
        return numero;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

    public Pessoa getAutor() {
        return autor;
    }

    public void setAutor(Pessoa autor) {
        this.autor = autor;
    }



    public Date getDataCriacao() {
        return dataCriacao;
    }

    public void setDataCriacao(Date dataCriacao) {
        this.dataCriacao = dataCriacao;
    }

    public Processo getProcesso() {
        return processo;
    }

    public void setProcesso(Processo processo) {
        this.processo = processo;
    }

    public SituacaoLaudoTecnicoGRF getSituacaoLaudoTecnicoGRF() {
        return situacaoLaudoTecnicoGRF;
    }

    public void setSituacaoLaudoTecnicoGRF(SituacaoLaudoTecnicoGRF situacaoLaudoTecnicoGRF) {
        this.situacaoLaudoTecnicoGRF = situacaoLaudoTecnicoGRF;
    }

    public String getObservacoes() {
        return observacoes;
    }

    public void setObservacoes(String observacoes) {
        this.observacoes = observacoes;
    }

    public String getArt() {
        return art;
    }

    public void setArt(String art) {
        this.art = art;
    }

    public Boolean getEspecieProtegida() {
        return especieProtegida;
    }

    public void setEspecieProtegida(Boolean especieProtegida) {
        this.especieProtegida = especieProtegida;
    }

    public Boolean getEspeciePreservada() {
        return especiePreservada;
    }

    public void setEspeciePreservada(Boolean especiePreservada) {
        this.especiePreservada = especiePreservada;
    }

    public Boolean getTermoCompromisso() {
        return termoCompromisso;
    }

    public void setTermoCompromisso(Boolean termoCompromisso) {
        this.termoCompromisso = termoCompromisso;
    }

    public Boolean getProjetoManejo() {
        return projetoManejo;
    }

    public void setProjetoManejo(Boolean projetoManejo) {
        this.projetoManejo = projetoManejo;
    }

    public String getEspecies() {
        return especies;
    }

    public void setEspecies(String especies) {
        this.especies = especies;
    }

    public Boolean getVistoriaImovel() {
        return vistoriaImovel;
    }

    public void setVistoriaImovel(Boolean vistoriaImovel) {
        this.vistoriaImovel = vistoriaImovel;
    }

    public List<DocumentoSatelite> getDocumentosSatelite() {
        return documentosSatelite;
    }

    public void setDocumentosSatelite(List<DocumentoSatelite> documentosSatelite) {
        this.documentosSatelite = documentosSatelite;
    }

    public List<RelatorioFotografico> getRelatoriosFotografico() {
        return relatoriosFotografico;
    }

    public void setRelatoriosFotografico(List<RelatorioFotografico> relatoriosFotografico) {
        this.relatoriosFotografico = relatoriosFotografico;
    }

    public Boolean getManejoConservacao() {
        return manejoConservacao;
    }

    public void setManejoConservacao(Boolean manejoConservacao) {
        this.manejoConservacao = manejoConservacao;
    }

    public String getFolhas() {
        return folhas;
    }

    public void setFolhas(String folhas) {
        this.folhas = folhas;
    }

    public Boolean getRelatorioFotograficoTecnico() {
        return relatorioFotograficoTecnico;
    }

    public void setRelatorioFotograficoTecnico(Boolean relatorioFotograficoTecnico) {
        this.relatorioFotograficoTecnico = relatorioFotograficoTecnico;
    }

    public Boolean getParecerfavoravel() {
        return parecerfavoravel;
    }

    public void setParecerfavoravel(Boolean parecerfavoravel) {
        this.parecerfavoravel = parecerfavoravel;
    }

    public String getDadosOficio() {
        return dadosOficio;
    }

    public void setDadosOficio(String dadosOficio) {
        this.dadosOficio = dadosOficio;
    }

    public Pessoa getTecnicoPrincipal() {
        return tecnicoPrincipal;
    }

    public void setTecnicoPrincipal(Pessoa tecnicoPrincipal) {
        this.tecnicoPrincipal = tecnicoPrincipal;
    }

    public Date getDataAlteracao() {
        return dataAlteracao;
    }

    public void setDataAlteracao(Date dataAlteracao) {
        this.dataAlteracao = dataAlteracao;
    }
}
