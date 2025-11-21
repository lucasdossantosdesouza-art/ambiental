package br.com.nexen.florestal.model;

import java.io.Serializable;
import java.util.Date;
import java.util.Iterator;
import java.util.Map;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

import br.com.nexen.xfweb.util.QueryUtil;
import br.com.nexen.xfweb.util.paging.Filter;
import br.com.nexen.xfweb.util.paging.FilterCriteria;
import br.com.nexen.xfweb.util.paging.PageIterator;

@Entity
@Table(name = "f_TCC")
public class TCC implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1915462123343978635L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer pkTCC;

	private String numero;

	@ManyToOne(targetEntity = Pessoa.class)
	@JoinColumn(name = "fkPessoa")
	private Pessoa pessoa;

	@ManyToOne(targetEntity = Imovel.class)
	@JoinColumn(name = "fkImovel")
	private Imovel imovel;

	@ManyToOne(targetEntity = Pessoa.class)
	@JoinColumn(name = "fkRepresentante")
	private Pessoa representante;

	@ManyToOne(targetEntity = OrigemTCC.class)
	@JoinColumn(name = "fkOrigemTCC")
	private OrigemTCC origemTCC;

	private Integer status;

	public static int CRIADO = 0;

	public static int RECEBIDO = 1;

	@Temporal(TemporalType.TIMESTAMP)
	private Date dataRecebimento;

	private String observacoes;

	public Integer getPkTCC() {
		return pkTCC;
	}

	public void setPkTCC(Integer pkTCC) {
		this.pkTCC = pkTCC;
	}

	public String getNumero() {
		return numero;
	}

	public void setNumero(String numero) {
		this.numero = numero;
	}

	public Imovel getImovel() {
		return imovel;
	}

	public void setImovel(Imovel imovel) {
		this.imovel = imovel;
	}

	public Pessoa getPessoa() {
		return pessoa;
	}

	public void setPessoa(Pessoa pessoa) {
		this.pessoa = pessoa;
	}

	public Pessoa getRepresentante() {
		return representante;
	}

	public void setRepresentante(Pessoa representante) {
		this.representante = representante;
	}

	/**
	 * Retorna o objeto desta classe pela Primary Key.
	 * 
	 * @param pk
	 *            Integer Identificador do objeto.
	 * @return TCC
	 */
	public static TCC findByPrimaryKey(Integer pk) {
		return QueryUtil.find(TCC.class, pk);
	}

	/**
	 * Retorna todos os objetos desta classe.
	 * 
	 * @return PageIterator
	 */
	public static PageIterator<TCC> findAll(Filter filter) {
		return new PageIterator<TCC>(TCC.class, filter);
	}

	/**
	 * Retorna todos os objetos desta classe.
	 * 
	 * @return Iterator
	 */
	public static Iterator<TCC> findAll() {
		String order[] = { "numero" };
		return QueryUtil.<TCC> findAll(TCC.class, order).listIterator();
	}

	/**
	 * Retorna o objeto como um texto (campos e valores).
	 * 
	 * @return String
	 */
	@Override
	public String toString() {
		return "pkTCC = [" + this.pkTCC + "], numero = [" + this.numero + "], fkImovel = ["
				+ this.imovel.getPkImovel() + "]";
	}

	public OrigemTCC getOrigemTCC() {
		return origemTCC;
	}

	public void setOrigemTCC(OrigemTCC origemTCC) {
		this.origemTCC = origemTCC;
	}

	public String getNomeStatus() {
		String nomeStatus = "";
		switch (this.status) {
		case 0:
			nomeStatus = "CRIADO";
			break;
		case 1:
			nomeStatus = "RECEBIDO";
			break;
		}
		return nomeStatus;
	}

	public Date getDataRecebimento() {
		return dataRecebimento;
	}

	public void setDataRecebimento(Date dataRecebimento) {
		this.dataRecebimento = dataRecebimento;
	}

	public Integer getStatus() {
		return status;
	}

	public void setStatus(Integer status) {
		this.status = status;
	}

	public static PageIterator<TCC> findAllPlus(Filter filter) {
		Map<String, FilterCriteria> parameters = filter.getParameters();
		String qry = "Select tcc From TCC tcc";
		boolean where = false;

		// Criteria criteria = new Criteria();
		FilterCriteria tipo = parameters.get("tipo");
		FilterCriteria nome = parameters.get("nome");
		FilterCriteria razaoSocial = parameters.get("razaoSocial");
		FilterCriteria cpf = parameters.get("cpf");
		FilterCriteria cnpj = parameters.get("cnpj");
		FilterCriteria passaporte = parameters.get("passaporte");
		FilterCriteria identificacaoEstrangeira = parameters.get("identificacaoEstrangeira");
		FilterCriteria nomeImovel = parameters.get("nomeImovel");
		FilterCriteria numero = parameters.get("numero");
		FilterCriteria status = parameters.get("status");

		// ReportQueryByCriteria query = null;

		if (((nome != null) && (!nome.equals("")))
				|| ((razaoSocial != null) && (!razaoSocial.equals("")))) {
			/** SE FOR FILTRADO POR NOME * */
			if ((nome != null) && (!nome.equals(""))) {
				if (!where) {
					qry = qry + " Where ";
					where = true;
				} else {
					qry = qry + " And ";
				}

				qry = qry
						+ "tcc.pessoa.pkPessoa in ("
						+ "Select p From PessoaFisica p Where p.nome like concat(concat(%,:nome),%)"
						+ ")";
			}

			/** SE FOR FILTRADO POR RAZAO SOCIAL * */
			if ((razaoSocial != null) && (!razaoSocial.equals(""))) {
				if (!where) {
					qry = qry + " Where ";
					where = true;
				} else {
					qry = qry + " And ";
				}

				qry = qry
						+ "tcc.pessoa.pkPessoa in ("
						+ "Select p From PessoaJuridica p Where p.razaoSocial like concat(concat(%,:razaoSocial,%)"
						+ ")";
			}

		}

		if ((tipo != null) && (!tipo.equals(""))) {

			/** SE FOR FILTRADO POR TIPO * */
			if (!where) {
				qry = qry + " Where ";
				where = true;
			} else {
				qry = qry + " And ";
			}

			qry = qry + " tcc.pessoa.tipo is not null ";
			qry = qry + " And ";

			/** SE FOR FILTRADO POR CPF/CNPJ/IDENTIFICACAO ESTRANGEIRA * */
			if (cpf != null) {
				qry = qry + "tcc.pessoa.pkPessoa in ("
						+ "Select p From PessoaFisica p Where p.cpf = :cpf" + ")";
			} else if (passaporte != null) {
				qry = qry + "tcc.pessoa.pkPessoa in ("
						+ "Select p From PessoaFisica p Where p.passaporte = :passaporte " + ")";
			} else if (cnpj != null) {
				qry = qry + "tcc.pessoa.pkPessoa in ("
						+ "Select p From PessoaJuridica p Where p.cnpj = :cnpj " + ")";
			} else if (identificacaoEstrangeira != null) {
				qry = qry
						+ "tcc.pessoa.pkPessoa in ("
						+ "Select p From PessoaJuridica p Where p.identificacaoEstrangeira = :identificacaoEstrangeira "
						+ ")";
			}

		}

		if ((numero != null) && (!numero.equals(""))) {
			/** SE FOR FILTRADO PELO NUMERO DO TCC **/
			String n = numero.getValue().toString();
			int tamanho = n.length();
			for (int i = 0; i < 10 - tamanho; i++) {
				n = "0" + n;
			}
			if (!where) {
				qry = qry + " Where ";
				where = true;
			} else {
				qry = qry + " And ";
			}
			qry = qry + " tcc.numero = :numero ";
		}

		if ((status != null) && (!status.equals(""))) {
			if (!where) {
				qry = qry + " Where ";
				where = true;
			} else {
				qry = qry + " And ";
			}
			qry = qry + " tcc.status = :status ";
		}

		if ((nomeImovel != null) && (!nomeImovel.equals(""))) {
			if (!where) {
				qry = qry + " Where ";
				where = true;
			} else {
				qry = qry + " And ";
			}
			qry = qry + " tcc.imovel.nome = concat(%,concat(:status,%)) ";
		}

		return new PageIterator<TCC>(TCC.class, filter, qry, "tcc");
	}

	public String getObservacoes() {
		return observacoes;
	}

	public void setObservacoes(String observacoes) {
		this.observacoes = observacoes;
	}

}
