package br.gov.ms.imasul.siriema.dto.request.blockchain;

import br.gov.ms.imasul.siriema.domain.EstadoCivil;
import br.gov.ms.imasul.siriema.domain.Sexo;
import br.gov.ms.imasul.siriema.entity.ConselhoProfissional;
import br.gov.ms.imasul.siriema.entity.Estado;
import java.util.Date;

public class PessoaFisicaConjugeRequestDTO {

    private String nome;

    /**
     * CPF da pessoa.
     */
    private String cpf;

    /**
     * Número do passaporte da pessoa.
     */
    private String passaporte;

    /**
     * Data de Emissão do passaporte da pessoa.
     */
    private Date dataPassaporte;

    /**
     * Objeto de referencia..
     */
    private String profissao;

    /**
     * Orgao de emissao do RG da pessoa..
     */
    private String orgaoEmissor;

    private Estado estadoEmissor;

    /**
     * RG da pessoa..
     */
    private String rg;

    /**
     * Sexo da Pessoa Física.
     */
    private Sexo sexo;

    /**
     * Estado civil da Pessoa Física.
     */
    private EstadoCivil estadoCivil;

    /**
     * Data de nascimento da pessoa..
     */
    private Date dataNascimento;

    private String naturalidade;

    /**
     * Numero do Conselho Profissional da pessoa..
     */
    private String numeroConselhoProfissional;

    /**
     * Objeto de referencia..
     */
    private ConselhoProfissional conselhoProfissional;

    /**
     * Objeto de referencia..
     */
    private Estado estadoEmissorConselhoProfissional;

    private String filiacaoPai;

    private String filiacaoMae;

    private String cargo;

    private PropriedadesTecnicoRequestDTO propriedadesTecnico;


    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public String getPassaporte() {
        return passaporte;
    }

    public void setPassaporte(String passaporte) {
        this.passaporte = passaporte;
    }

    public Date getDataPassaporte() {
        return dataPassaporte;
    }

    public void setDataPassaporte(Date dataPassaporte) {
        this.dataPassaporte = dataPassaporte;
    }

    public String getProfissao() {
        return profissao;
    }

    public void setProfissao(String profissao) {
        this.profissao = profissao;
    }

    public String getOrgaoEmissor() {
        return orgaoEmissor;
    }

    public void setOrgaoEmissor(String orgaoEmissor) {
        this.orgaoEmissor = orgaoEmissor;
    }

    public Estado getEstadoEmissor() {
        return estadoEmissor;
    }

    public void setEstadoEmissor(Estado estadoEmissor) {
        this.estadoEmissor = estadoEmissor;
    }

    public String getRg() {
        return rg;
    }

    public void setRg(String rg) {
        this.rg = rg;
    }

    public Sexo getSexo() {
        return sexo;
    }

    public void setSexo(Sexo sexo) {
        this.sexo = sexo;
    }

    public EstadoCivil getEstadoCivil() {
        return estadoCivil;
    }

    public void setEstadoCivil(EstadoCivil estadoCivil) {
        this.estadoCivil = estadoCivil;
    }

    public Date getDataNascimento() {
        return dataNascimento;
    }

    public void setDataNascimento(Date dataNascimento) {
        this.dataNascimento = dataNascimento;
    }

    public String getNaturalidade() {
        return naturalidade;
    }

    public void setNaturalidade(String naturalidade) {
        this.naturalidade = naturalidade;
    }

    public String getNumeroConselhoProfissional() {
        return numeroConselhoProfissional;
    }

    public void setNumeroConselhoProfissional(String numeroConselhoProfissional) {
        this.numeroConselhoProfissional = numeroConselhoProfissional;
    }

    public ConselhoProfissional getConselhoProfissional() {
        return conselhoProfissional;
    }

    public void setConselhoProfissional(ConselhoProfissional conselhoProfissional) {
        this.conselhoProfissional = conselhoProfissional;
    }

    public Estado getEstadoEmissorConselhoProfissional() {
        return estadoEmissorConselhoProfissional;
    }

    public void setEstadoEmissorConselhoProfissional(Estado estadoEmissorConselhoProfissional) {
        this.estadoEmissorConselhoProfissional = estadoEmissorConselhoProfissional;
    }

    public String getFiliacaoPai() {
        return filiacaoPai;
    }

    public void setFiliacaoPai(String filiacaoPai) {
        this.filiacaoPai = filiacaoPai;
    }

    public String getFiliacaoMae() {
        return filiacaoMae;
    }

    public void setFiliacaoMae(String filiacaoMae) {
        this.filiacaoMae = filiacaoMae;
    }

    public String getCargo() {
        return cargo;
    }

    public void setCargo(String cargo) {
        this.cargo = cargo;
    }

    public PropriedadesTecnicoRequestDTO getPropriedadesTecnico() {
        return propriedadesTecnico;
    }

    public void setPropriedadesTecnico(PropriedadesTecnicoRequestDTO propriedadesTecnico) {
        this.propriedadesTecnico = propriedadesTecnico;
    }
}
