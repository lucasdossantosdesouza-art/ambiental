package br.gov.ms.imasul.siriema.entity;

import br.gov.ms.imasul.siriema.domain.OrigemDemanda;
import br.gov.ms.imasul.siriema.domain.SituacaoItemPauta;
import br.gov.ms.imasul.siriema.domain.SituacaoPauta;
import br.gov.ms.sgi.crud.entity.BaseEntity;

import javax.persistence.*;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Entity
@Table(name = "f_PautaFiscalizacao")
@NamedQueries({
        @NamedQuery(name = "PautaFiscalizacao.findAll", query = "SELECT a FROM PautaFiscalizacao a ORDER BY a.numero DESC")
})
public class PautaFiscalizacao extends BaseEntity {

    private static final long serialVersionUID = 1L;

    @NotNull(message = "Número da Pauta - Campo não pode ser vazio.")
    private String numero;

    @NotNull(message = "Origem da Demanda - Campo não pode ser vazio.")
    @Column(name = "origemDemanda_id")
    @Enumerated(EnumType.ORDINAL)
    private OrigemDemanda origemDemanda;

    @Column(name = "situacao_id")
    @Enumerated(EnumType.ORDINAL)
    private SituacaoPauta situacao;

    @Size(max=2000, message = "Descrição - ultrapassou o limite de 2000 caracteres.")
    private String descricao;

    @Size(max=150, message = "Descrição Outros - ultrapassou o limite de 150 caracteres")
    private String descricaoOutros;

    @Size(max=5000, message = "Observação - ultrapassou o limite de 5000 caracteres")
    private String observacao;

    @Temporal(TemporalType.TIMESTAMP)
    private Date dataInicioFiscalizacao;

    @Temporal(TemporalType.TIMESTAMP)
    private Date dataRecebimentoFiscalizacao;

    @Temporal(TemporalType.TIMESTAMP)
    private Date dataFimFiscalizacao;

    @NotNull(message = "Data de Criação - campo não pode ser vazio.")
    @Temporal(TemporalType.TIMESTAMP)
    private Date dataCriacao;

    private String justificativa;

    @NotNull(message = "Responsável - campo não pode ser vazio.")
    @JoinColumn(name = "responsavel_id")
    @ManyToOne(targetEntity = Pessoa.class)
    private Pessoa responsavel;

    @Temporal(TemporalType.TIMESTAMP)
    private Date dataExclusao;

    @JoinColumn(name = "responsavelExclusao_id")
    @ManyToOne(targetEntity = Pessoa.class)
    private Pessoa responsavelExclusao;

    @Size(max = 10, message = "Municipios - deve ter no maximo 10.")
    @OneToMany(mappedBy = "pautaFiscalizacao", cascade = { CascadeType.PERSIST, CascadeType.REMOVE })
    private List<PautaFiscalizacaoMunicipio> municipios = new ArrayList<>();

    @Size(min = 1, message = "Fiscais - deve ter no mínimo 1.")
    @OneToMany(mappedBy = "pautaFiscalizacao", cascade = { CascadeType.PERSIST, CascadeType.REMOVE })
    private List<PautaFiscalizacaoTecnico> fiscais = new ArrayList<>();

    @Size(min = 1, message = "Itens da Pauta - deve ter no mínimo 1.")
    @OneToMany(mappedBy = "pautaFiscalizacao", cascade = { CascadeType.PERSIST, CascadeType.REMOVE })
    private List<PautaFiscalizacaoItem> itensPautaFiscalizacao = new ArrayList<>();

    public String getNumero() {
        return numero;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

    public OrigemDemanda getOrigemDemanda() {
        return origemDemanda;
    }

    public void setOrigemDemanda(OrigemDemanda origemDemanda) {
        this.origemDemanda = origemDemanda;
    }

    public SituacaoPauta getSituacao() {
        return situacao;
    }

    public void setSituacao(SituacaoPauta situacao) {
        this.situacao = situacao;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public String getDescricaoOutros() {
        return descricaoOutros;
    }

    public void setDescricaoOutros(String descricaoOutros) {
        this.descricaoOutros = descricaoOutros;
    }

    public String getObservacao() {
        return observacao;
    }

    public void setObservacao(String observacao) {
        this.observacao = observacao;
    }

    public Date getDataInicioFiscalizacao() {
        return dataInicioFiscalizacao;
    }

    public void setDataInicioFiscalizacao(Date dataInicioFiscalizacao) {
        this.dataInicioFiscalizacao = dataInicioFiscalizacao;
    }

    public Date getDataFimFiscalizacao() {
        return dataFimFiscalizacao;
    }

    public void setDataFimFiscalizacao(Date dataFimFiscalizacao) {
        this.dataFimFiscalizacao = dataFimFiscalizacao;
    }

    public String getJustificativa() {
        return justificativa;
    }

    public void setJustificativa(String justificativa) {
        this.justificativa = justificativa;
    }

    public Pessoa getResponsavel() {
        return responsavel;
    }

    public void setResponsavel(Pessoa responsavel) {
        this.responsavel = responsavel;
    }

    public Date getDataExclusao() {
        return dataExclusao;
    }

    public void setDataExclusao(Date dataExclusao) {
        this.dataExclusao = dataExclusao;
    }

    public Pessoa getResponsavelExclusao() {
        return responsavelExclusao;
    }

    public void setResponsavelExclusao(Pessoa responsavelExclusao) {
        this.responsavelExclusao = responsavelExclusao;
    }

    public List<PautaFiscalizacaoMunicipio> getMunicipios() {
        return municipios;
    }

    public void setMunicipios(List<PautaFiscalizacaoMunicipio> municipios) {
        this.municipios = municipios;
    }

    public List<PautaFiscalizacaoTecnico> getFiscais() {
        return fiscais;
    }

    public void setFiscais(List<PautaFiscalizacaoTecnico> fiscais) {
        this.fiscais = fiscais;
    }

    public List<PautaFiscalizacaoItem> getItensPautaFiscalizacao() {
        return itensPautaFiscalizacao;
    }

    public void setItensPautaFiscalizacao(List<PautaFiscalizacaoItem> itensPautaFiscalizacao) {
        this.itensPautaFiscalizacao = itensPautaFiscalizacao;
    }

    public Date getDataRecebimentoFiscalizacao() {
        return dataRecebimentoFiscalizacao;
    }

    public List<Pessoa> getPessoasFiscalizadasList() {
        List<Pessoa> pessoasFiscalizadas = new ArrayList<>();
        for(PautaFiscalizacaoItem item : this.itensPautaFiscalizacao)
            pessoasFiscalizadas.add(item.getResponsavel());
        return pessoasFiscalizadas;
    }

    public String getMunicipioToString(){
        if(!getMunicipios().isEmpty()){
            String strMunicipio = "";
            for(PautaFiscalizacaoMunicipio municipio: getMunicipios()){
                strMunicipio = strMunicipio.concat(municipio.getMunicipio().getNome()).concat("\r\n")  ;
            }
            return strMunicipio;
        }
        return "---";
    }
    public String getFiscaisToString(){
        if(!getMunicipios().isEmpty()){
            String strFiscais = "";
            for(PautaFiscalizacaoTecnico fiscal: getFiscais()){
                strFiscais = strFiscais.concat(fiscal.getTecnico().getNome()).concat("\r\n")  ;
            }
            return strFiscais;
        }
        return "---";
    }

    public Date getDataCriacao() {
        return dataCriacao;
    }

    public void setDataCriacao(Date dataCriacao) {
        this.dataCriacao = dataCriacao;
    }

    public List<PautaFiscalizacaoItem> getItemListByPessoaFiscalizada(Pessoa pessoaFiscalizada) {
        ArrayList<PautaFiscalizacaoItem> temp = new ArrayList<>();
        for(PautaFiscalizacaoItem item : this.itensPautaFiscalizacao) {
            if(item.getResponsavel().equals(pessoaFiscalizada)) {
                temp.add(item);
            }
        }
        return temp;
    }

    public String getPorcentagemConcluida(){
        Double itensFinalizados=0.0;
        for (PautaFiscalizacaoItem item : this.getItensPautaFiscalizacao()){
            if(item.getSituacao().equals(SituacaoItemPauta.REALIZADA)){
                itensFinalizados += 1;
            }
        }
        if(itensFinalizados == 0) return "0%";

        Integer totalItens = this.getItensPautaFiscalizacao().size();
        return  String.format("%.2f", (itensFinalizados * 100/totalItens)).concat("%");
    }

    public String getListPessoasFiscalizadas(){
        String listPessoas="";
        for (PautaFiscalizacaoItem item: this.getItensPautaFiscalizacao()){
            listPessoas += item.getPessoaFiscalizada();
        }
        return listPessoas;
    }

    public String getListFiscais(){
        String listFiscais="";
        for (PautaFiscalizacaoTecnico tecnico: this.getFiscais()){
            listFiscais += tecnico.getTecnico().getNome()+"\r\n";
        }
        return listFiscais;
    }

    public String getListMunicipios(){
        String listMunicipios="";
        for (PautaFiscalizacaoMunicipio municipio: this.getMunicipios()){
            listMunicipios += municipio.getMunicipio().getNome()+"\r\n";
        }
        return listMunicipios;
    }

    public boolean possuiLaudoConstatacao(){
        for (PautaFiscalizacaoItem item: this.getItensPautaFiscalizacao()){
            if(item.getLaudoConstatacaoList().size() > 0){
                return true;
            }
        }
        return false;
    }
}
