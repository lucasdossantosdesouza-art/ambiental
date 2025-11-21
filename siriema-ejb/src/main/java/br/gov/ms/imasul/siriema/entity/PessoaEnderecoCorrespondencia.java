package br.gov.ms.imasul.siriema.entity;

import br.gov.ms.sgi.crud.entity.BaseEntity;
import javax.persistence.*;
import java.text.SimpleDateFormat;
import java.util.Date;

@Entity
@NamedQuery(name =  "PessoaEnderecoCorrespondencia.findContatoAtivoByNumeroDeIdentificacao",
        query = "SELECT pe " +
                "FROM PessoaEnderecoCorrespondencia pe " +
                "JOIN Pessoa p ON pe.pessoa = p " +
                "WHERE p.numeroIdentificacao = :numeroIdentificacao " +
                "AND pe.ativo = true")

@Table(name = "f_PessoaEnderecoCorrespondencia")
public class PessoaEnderecoCorrespondencia extends BaseEntity {
    private static final long serialVersionUID = 1L;

    private String logradouro;
    private String bairro;
    private String cep;
    private String numero;
    private Boolean ativo;
    private String telefone;
    private String email;
    private String codigoIBGE;

    @ManyToOne(targetEntity = Municipio.class)
    @JoinColumn(name = "municipio_id")
    private Municipio municipio;

    @ManyToOne(targetEntity = Estado.class)
    @JoinColumn(name = "estado_id")
    private Estado estado;

    @JoinColumn(name = "pessoa_id")
    @ManyToOne(targetEntity = Pessoa.class)
    private Pessoa pessoa;

    @Temporal(TemporalType.TIMESTAMP)
    private Date dataAtualizacao;

    @JoinColumn(name = "responsavelAtualizacao_id")
    @ManyToOne(targetEntity = Pessoa.class)
    private Pessoa responsavelAtualizacao;

    @Transient
    private String enderecoCompleto;

    @Transient
    private String informacoesDaAtualizacao;

    public PessoaEnderecoCorrespondencia(){}

    public PessoaEnderecoCorrespondencia(String logradouro, String bairro, String cep,
                                         String numero, Boolean ativo, String telefone,
                                         String email, String codigoIBGE, Municipio municipio,
                                         Estado estado, Pessoa pessoa, Date dataAtualizacao,
                                         Pessoa responsavelAtualizacao) {
        this.logradouro = logradouro;
        this.bairro = bairro;
        this.cep = cep;
        this.numero = numero;
        this.ativo = ativo;
        this.telefone = telefone;
        this.email = email;
        this.codigoIBGE = codigoIBGE;
        this.municipio = municipio;
        this.estado = estado;
        this.pessoa = pessoa;
        this.dataAtualizacao = dataAtualizacao;
        this.responsavelAtualizacao = responsavelAtualizacao;
    }

    public String getLogradouro() {
        return logradouro;
    }

    public void setLogradouro(String logradouro) {
        this.logradouro = logradouro;
    }

    public String getBairro() {
        return bairro;
    }

    public void setBairro(String bairro) {
        this.bairro = bairro;
    }

    public String getCep() {
        return cep;
    }

    public void setCep(String cep) {
        this.cep = cep;
    }

    public String getNumero() {
        return numero;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

    public Boolean getAtivo() {
        return ativo;
    }

    public void setAtivo(Boolean ativo) {
        this.ativo = ativo;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getCodigoIBGE() {
        return codigoIBGE;
    }

    public void setCodigoIBGE(String codigoIBGE) {
        this.codigoIBGE = codigoIBGE;
    }

    public Municipio getMunicipio() {
        return municipio;
    }

    public void setMunicipio(Municipio municipio) {
        this.municipio = municipio;
    }

    public Estado getEstado() {
        return estado;
    }

    public void setEstado(Estado estado) {
        this.estado = estado;
    }

    public Pessoa getPessoa() {
        return pessoa;
    }

    public void setPessoa(Pessoa pessoa) {
        this.pessoa = pessoa;
    }

    public Date getDataAtualizacao() {
        return dataAtualizacao;
    }

    public void setDataAtualizacao(Date dataAtualizacao) {
        this.dataAtualizacao = dataAtualizacao;
    }

    public Pessoa getResponsavelAtualizacao() {
        return responsavelAtualizacao;
    }

    public void setResponsavelAtualizacao(Pessoa responsavelAtualizacao) {
        this.responsavelAtualizacao = responsavelAtualizacao;
    }

    public String getEnderecoCompleto() {
        StringBuilder endereco = new StringBuilder();
        endereco.append(this.logradouro != null ? this.logradouro.toUpperCase() : "");
        endereco.append(this.logradouro != null && this.numero != null ? ", " : "");
        endereco.append(this.numero != null ? this.numero : "");
        endereco.append(this.numero != null && this.bairro != null ? ", " : "");
        endereco.append(this.bairro != null ? this.bairro.toUpperCase() + "." : ".");

        return endereco.toString();
    }

    public String getInformacoesDaAtualizacao() {
        StringBuilder informacoesDaAtualizacao = new StringBuilder();
        SimpleDateFormat dateFormat  = new SimpleDateFormat("dd/MM/yyyy");

        if(this.dataAtualizacao != null && this.responsavelAtualizacao != null){
            informacoesDaAtualizacao.append("Atualizado em " + dateFormat.format(dataAtualizacao) + ", por " + this.responsavelAtualizacao.getNomePessoa() +" via Aplicativo.");
        }else if (this.dataAtualizacao != null && this.responsavelAtualizacao.getNomePessoa() == null){
            informacoesDaAtualizacao.append("Atualizado em " + dateFormat.format(dataAtualizacao) + " via Aplicativo.");
        }else if (this.responsavelAtualizacao != null && this.dataAtualizacao == null){
            informacoesDaAtualizacao.append("Atualizado por " + this.responsavelAtualizacao.getNomePessoa() + " via Aplicativo.");
        }

        return informacoesDaAtualizacao.toString();
    }
}
