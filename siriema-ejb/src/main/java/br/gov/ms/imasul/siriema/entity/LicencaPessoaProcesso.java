package br.gov.ms.imasul.siriema.entity;

import br.gov.ms.sgi.crud.entity.BaseEntity;

import javax.persistence.*;

@Entity
@Table(name = "f_LicencaPessoaProcesso")
@NamedQueries({
        @NamedQuery(name = "LicencaPessoaProcesso.findByLicenca", query = "Select licencaPessoaProcesso From LicencaPessoaProcesso licencaPessoaProcesso Where licencaPessoaProcesso.licenca.id = :licencaId")
})
public class LicencaPessoaProcesso extends BaseEntity {

    private static final long serialVersionUID = 1L;

    private String numeroIdentificacao;

    private String nome;

    private String numeroconselhoprofissional;

    private String siglaConselhoProfissional;

    private String profissao;

    @ManyToOne(targetEntity = Licenca.class)
    @JoinColumn(name = "fkLicenca")
    private Licenca licenca;

    @ManyToOne(targetEntity = Papel.class)
    @JoinColumn(name = "fkPapel")
    private Papel papel;

    @ManyToOne(targetEntity = Pessoa.class)
    @JoinColumn(name = "fkPessoa")
    private Pessoa pessoa;

    public LicencaPessoaProcesso() {
        super();
    }

    public LicencaPessoaProcesso(PessoaProcesso pessoaProcesso, Licenca licenca) {
        super();
        this.nome = pessoaProcesso.getPessoa().getNomePessoa();
        this.numeroIdentificacao = pessoaProcesso.getPessoa().getNumeroIdentificacao();
        this.licenca = licenca;
        this.papel = pessoaProcesso.getPapel();
        this.pessoa = pessoaProcesso.getPessoa();

        if(pessoaProcesso.getPessoa().isFisica()){
            if(pessoa != null && pessoa.isFisica()) {
                PessoaFisica pessoaFisica = (PessoaFisica)pessoa;
                numeroconselhoprofissional = pessoaFisica.getNumeroConselhoProfissional();
                siglaConselhoProfissional  = pessoaFisica.getConselhoProfissional() != null ? pessoaFisica.getConselhoProfissional().getSigla() : null;
                profissao = pessoaFisica.getProfissao();
            }
        }
    }

    public String getNumeroIdentificacao() {
        return numeroIdentificacao;
    }

    public void setNumeroIdentificacao(String numeroIdentificacao) {
        this.numeroIdentificacao = numeroIdentificacao;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getNumeroconselhoprofissional() {
        return numeroconselhoprofissional;
    }

    public void setNumeroconselhoprofissional(String numeroconselhoprofissional) {
        this.numeroconselhoprofissional = numeroconselhoprofissional;
    }

    public String getSiglaConselhoProfissional() {
        return siglaConselhoProfissional;
    }

    public void setSiglaConselhoProfissional(String siglaConselhoProfissional) {
        this.siglaConselhoProfissional = siglaConselhoProfissional;
    }

    public String getProfissao() {
        return profissao;
    }

    public void setProfissao(String profissao) {
        this.profissao = profissao;
    }

    public Licenca getLicenca() {
        return licenca;
    }

    public void setLicenca(Licenca licenca) {
        this.licenca = licenca;
    }

    public Papel getPapel() {
        return papel;
    }

    public void setPapel(Papel papel) {
        this.papel = papel;
    }

    public Pessoa getPessoa() {
        return pessoa;
    }

    public void setPessoa(Pessoa pessoa) {
        this.pessoa = pessoa;
    }
}
