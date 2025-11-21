package br.gov.ms.imasul.siriema.entity;


import br.gov.ms.imasul.siriema.domain.ClasseAreaImovel;
import br.gov.ms.sgi.crud.entity.BaseEntity;

import javax.persistence.*;
import java.util.Date;

@Entity
@Table(name = "f_ArquivoShapeCar")
@NamedQueries({
        @NamedQuery(name = "ArquivoShapeCar.findByCAR", query = "Select ascar From ArquivoShapeCar ascar where ascar.car = :car"),
        @NamedQuery(name = "ArquivoShapeCar.findById", query = "Select ascar From ArquivoShapeCar ascar where ascar.id = :id")
})
public class ArquivoShapeCar extends BaseEntity {

    @ManyToOne
    @JoinColumn(name = "car_id", nullable = false)
    private CAR car;

    @Enumerated(EnumType.STRING)
    @Column(name = "classe", nullable = false)
    private ClasseAreaImovel classe;

    @Column(name = "nome_arquivo")
    private String nomeArquivo;

    @Lob
    @Column(name = "conteudo_zip", nullable = false)
    private byte[] conteudoZip;

    @Column(name = "srid")//, nullable = false)
    private Integer srid;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "data_upload", nullable = false)
    private Date dataUpload = new Date();

    @Column(name = "largura", nullable = false)
    private Double largura = 0d;

    public CAR getCar() {
        return car;
    }

    public void setCar(CAR car) {
        this.car = car;
    }

    public ClasseAreaImovel getClasse() {
        return classe;
    }

    public void setClasse(ClasseAreaImovel classe) {
        this.classe = classe;
    }

    public String getNomeArquivo() {
        return nomeArquivo;
    }

    public void setNomeArquivo(String nomeArquivo) {
        this.nomeArquivo = nomeArquivo;
    }

    public byte[] getConteudoZip() {
        return conteudoZip;
    }

    public void setConteudoZip(byte[] conteudoZip) {
        this.conteudoZip = conteudoZip;
    }

    public Integer getSrid() {
        return srid;
    }

    public void setSrid(Integer srid) {
        this.srid = srid;
    }

    public Date getDataUpload() {
        return dataUpload;
    }

    public void setDataUpload(Date dataUpload) {
        this.dataUpload = dataUpload;
    }

    public Double getLargura() {
        return largura;
    }

    public void setLargura(Double largura) {
        this.largura = largura;
    }
}
