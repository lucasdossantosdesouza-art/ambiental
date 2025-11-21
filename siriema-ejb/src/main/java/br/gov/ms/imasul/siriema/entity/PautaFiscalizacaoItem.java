package br.gov.ms.imasul.siriema.entity;

import br.gov.ms.imasul.siriema.domain.SituacaoItemPauta;
import br.gov.ms.sgi.crud.entity.BaseEntity;

import javax.persistence.*;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "f_PautaFiscalizacaoItem")
public class PautaFiscalizacaoItem extends BaseEntity {

    private static final long serialVersionUID = 1L;

    @NotNull(message = "Número - número não pode ser vazio no Item da Pauta.")
    private String numero;

    @JoinColumn(name = "responsavel_id")
    @ManyToOne(targetEntity = Pessoa.class)
    private Pessoa responsavel;

    @Size(max=5000, message = "Observação - ultrapassou o limite de 5000 caracteres")
    private String observacao;

    @Column(name = "situacao_id")
    @Enumerated(EnumType.ORDINAL)
    private SituacaoItemPauta situacao;

    @NotNull(message = "Tecnico - Tecnico não pode ser vazio no Item da Pauta.")
    @JoinColumn(name = "tecnico_id")
    @ManyToOne(targetEntity = PessoaFisica.class)
    private PessoaFisica tecnico;

    @NotNull(message = "Pauta - Pauta não pode ser vazia no Item da Pauta.")
    @JoinColumn(name = "pautaFiscalizacao_id")
    @ManyToOne(targetEntity = PautaFiscalizacao.class)
    private PautaFiscalizacao pautaFiscalizacao;

    @OneToMany(mappedBy = "pautaFiscalizacaoItem", cascade = { CascadeType.PERSIST, CascadeType.REMOVE })
    private List<PautaFiscalizacaoItemCAR> carList = new ArrayList<>();

    @OneToMany(mappedBy = "pautaFiscalizacaoItem", cascade = { CascadeType.PERSIST, CascadeType.REMOVE })
    private List<PautaFiscalizacaoItemDeclaracaoUso> durhList = new ArrayList<>();

    @OneToMany(mappedBy = "pautaFiscalizacaoItem", cascade = { CascadeType.PERSIST, CascadeType.REMOVE })
    private List<PautaFiscalizacaoItemProcessoLicenca> processoAmbientalList = new ArrayList<>();

    @OneToMany(mappedBy = "pautaFiscalizacaoItem", cascade = { CascadeType.PERSIST, CascadeType.REMOVE })
    private List<PautaFiscalizacaoItemAutoInfracao> autoInfracaoList = new ArrayList<>();

    @OneToMany(mappedBy = "pautaFiscalizacaoItem", cascade = { CascadeType.PERSIST, CascadeType.REMOVE })
    private List<PautaFiscalizacaoItemLaudoConstatacao> laudoConstatacaoList = new ArrayList<>();

    @OneToMany(mappedBy = "pautaFiscalizacaoItem", cascade = { CascadeType.PERSIST, CascadeType.REMOVE })
    private List<PautaFiscalizacaoItemNotificacao> notificacaoList = new ArrayList<>();

    @OneToMany(mappedBy = "pautaFiscalizacaoItem", cascade = { CascadeType.PERSIST, CascadeType.REMOVE })
    private List<PautaFiscalizacaoItemAnexo> anexoList = new ArrayList<>();

    private String justificativa;

    public String getJustificativa() {
        return justificativa;
    }

    public void setJustificativa(String justificativa) {
        this.justificativa = justificativa;
    }

    public String getNumero() {
        return numero;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

    public Pessoa getResponsavel() {
        return responsavel;
    }

    public void setResponsavel(Pessoa responsavel) {
        this.responsavel = responsavel;
    }

    public String getObservacao() {
        return observacao;
    }

    public void setObservacao(String observacao) {
        this.observacao = observacao;
    }

    public SituacaoItemPauta getSituacao() {
        return situacao;
    }

    public void setSituacao(SituacaoItemPauta situacao) {
        this.situacao = situacao;
    }

    public PessoaFisica getTecnico() {
        return tecnico;
    }

    public void setTecnico(PessoaFisica tecnico) {
        this.tecnico = tecnico;
    }

    public PautaFiscalizacao getPautaFiscalizacao() {
        return pautaFiscalizacao;
    }

    public void setPautaFiscalizacao(PautaFiscalizacao pautaFiscalizacao) {
        this.pautaFiscalizacao = pautaFiscalizacao;
    }

    public List<PautaFiscalizacaoItemCAR> getCarList() {
        return carList;
    }

    public void setCarList(List<PautaFiscalizacaoItemCAR> carList) {
        this.carList = carList;
    }

    public List<PautaFiscalizacaoItemDeclaracaoUso> getDurhList() {
        return durhList;
    }

    public void setDurhList(List<PautaFiscalizacaoItemDeclaracaoUso> durhList) {
        this.durhList = durhList;
    }

    public List<PautaFiscalizacaoItemProcessoLicenca> getProcessoAmbientalList() {
        return processoAmbientalList;
    }

    public void setProcessoAmbientalList(List<PautaFiscalizacaoItemProcessoLicenca> processoAmbientalList) {
        this.processoAmbientalList = processoAmbientalList;
    }

    public List<PautaFiscalizacaoItemAutoInfracao> getAutoInfracaoList() {
        return autoInfracaoList;
    }

    public void setAutoInfracaoList(List<PautaFiscalizacaoItemAutoInfracao> autoInfracaoList) {
        this.autoInfracaoList = autoInfracaoList;
    }

    public List<PautaFiscalizacaoItemLaudoConstatacao> getLaudoConstatacaoList() {
        return laudoConstatacaoList;
    }

    public void setLaudoConstatacaoList(List<PautaFiscalizacaoItemLaudoConstatacao> laudoConstatacaoList) {
        this.laudoConstatacaoList = laudoConstatacaoList;
    }

    public List<PautaFiscalizacaoItemNotificacao> getNotificacaoList() {
        return notificacaoList;
    }

    public void setNotificacaoList(List<PautaFiscalizacaoItemNotificacao> notificacaoList) {
        this.notificacaoList = notificacaoList;
    }

    public List<PautaFiscalizacaoItemAnexo> getAnexoList() {
        return anexoList;
    }

    public void setAnexoList(List<PautaFiscalizacaoItemAnexo> anexoList) {
        this.anexoList = anexoList;
    }

    public String getPessoaFiscalizada(){
        String result = "";
        if(getResponsavel().isFisica()){
            result = result.concat(getResponsavel().getNumeroIdentificacao())
                    .concat(" - ").concat(getResponsavel().getNomePessoa()).concat("\r\n");
        }else{
            result = result.concat(getResponsavel().getNumeroIdentificacao())
                    .concat(" - ").concat(getResponsavel().getNomeRazao()).concat("\r\n");
        }
        return result;
    }
}
