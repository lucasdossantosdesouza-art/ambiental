package br.gov.ms.imasul.siriema.entity;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;

import org.apache.commons.lang.builder.HashCodeBuilder;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import br.gov.ms.sgi.crud.diff.DiffAsValueObject;
import br.gov.ms.sgi.crud.entity.BaseEntity;
import br.gov.ms.sgi.crud.entity.IBaseEntity;

/**
 * Entidade que representa os participantes que estão envolvidos em um processo administrativo.
 * @author Rayner Correa
 * @since 15/10/2013
 * @version 1.0
 */
@Entity
@Table(name = "f_ProcessoAdministrativoParticipe")
@NamedQueries({
		@NamedQuery(name = "ProcessoAdministrativoParticipe.findAllByProcessoAdministrativo", query = "Select a1 From ProcessoAdministrativoParticipe a1 Where a1.processoAdministrativo = :processoAdministrativo ORDER BY a1.papel.nome "),
		@NamedQuery(name = "ProcessoAdministrativoParticipe.findAllByProcuradorAndRequerente",
				query = "Select pap2 From ProcessoAdministrativoParticipe pap1, ProcessoAdministrativoParticipe pap2"
						+ " Where pap1 = pap2"
						+ " and pap2.pessoa = :procurador"
						+ " and pap2.papel.codigo = 'procurador'"
						+ " and pap1.pessoa = :requerente"
						+ " and pap1.papel.codigo = 'requerente'"),
		@NamedQuery(name = "ProcessoAdministrativoParticipe.findAllByProcessoAdministrativoAndPapel", query = "Select a1 From ProcessoAdministrativoParticipe a1 Where a1.processoAdministrativo = :processoAdministrativo AND a1.papel = :papel "),
		@NamedQuery(name = "ProcessoAdministrativoParticipe.findAllByProcessoAdministrativoAndPessoaAndPapel", query = "Select a1 From ProcessoAdministrativoParticipe a1 Where a1.processoAdministrativo = :processoAdministrativo AND a1.papel = :papel AND a1.pessoa = :pessoa"),
		@NamedQuery(name = "ProcessoAdministrativoParticipe.findProcessoByPapelRequerente", query = "Select p From ProcessoAdministrativoParticipe p Where p.processoAdministrativo = :processoAdministrativo AND p.papel.codigo='REQUERENTERESPONSAVEL_TECNICO' AND p.papel.codigo='REQUERENTE'"),
		@NamedQuery(name = "ProcessoAdministrativoParticipe.findAllByProcessoAdministrativoAndPessoa", query = "Select a1 From ProcessoAdministrativoParticipe a1 Where a1.processoAdministrativo = :processoAdministrativo AND a1.pessoa = :pessoa")

})
@JsonIgnoreProperties(ignoreUnknown = true)
public class ProcessoAdministrativoParticipe extends BaseEntity implements Comparable<ProcessoAdministrativoParticipe>,DiffAsValueObject {

	/**
	 *
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * Arquivo que comprove o papel do partivipante envolvido com o Processo.
	 */
	private String arquivoComprovante;

	/**
	 * Papel do participante do Processo Administrativo.
	 */
	@JoinColumn(name = "papel_id")
	@ManyToOne(targetEntity = Papel.class)
	private Papel papel;

	/**
	 * Entidade que representa a Pessoa, seja ela Física ou Jurídica, que possue relação com ÓRGÃO AMBIENTAL.
	 */
	@JoinColumn(name = "pessoa_id")
	@ManyToOne(targetEntity = Pessoa.class)
	private Pessoa pessoa;

	/**
	 * Entidade que representa os processos administrativos ambientais
	 */
	@JoinColumn(name = "processoAdministrativo_id")
	@ManyToOne(targetEntity = ProcessoAdministrativo.class)
	private ProcessoAdministrativo processoAdministrativo;

	/**
	 *
	 */
	public ProcessoAdministrativoParticipe() {
	}

	/**
	 *
	 */
	public ProcessoAdministrativoParticipe(ProcessoAdministrativo processoAdministrativo, Pessoa pessoa, Papel papel) {
		this.processoAdministrativo = processoAdministrativo;
		this.pessoa = pessoa;
		this.papel = papel;
	}

	/**
	 *
	 */
	public String getArquivoComprovante() {
		return this.arquivoComprovante;
	}

	/**
	 *
	 */
	public void setArquivoComprovante(String arquivoComprovante) {
		this.arquivoComprovante = arquivoComprovante;
	}

	/**
	 *
	 */
	public Papel getPapel() {
		return this.papel;
	}

	/**
	 *
	 */
	public void setPapel(Papel papel) {
		this.papel = papel;
	}

	/**
	 *
	 */
	public Pessoa getPessoa() {
		return this.pessoa;
	}

	/**
	 *
	 */
	public void setPessoa(Pessoa pessoa) {
		this.pessoa = pessoa;
	}

	/**
	 *
	 */
	public ProcessoAdministrativo getProcessoAdministrativo() {
		return this.processoAdministrativo;
	}

	/**
	 *
	 */
	public void setProcessoAdministrativo(ProcessoAdministrativo processoAdministrativo) {
		this.processoAdministrativo = processoAdministrativo;
	}

	/**
	 * CollectionBuilder pattern
	 */
	public static class CollectionBuilder {

		private ProcessoAdministrativo owner;
		private List<Pessoa> members;
		private Papel type;

		public CollectionBuilder owner(ProcessoAdministrativo owner) {
			this.owner = owner;
			return this;
		}

		public CollectionBuilder members(List<Pessoa> members) {
			this.members = members;
			return this;
		}

		public CollectionBuilder type(Papel type) {
			this.type = type;
			return this;
		}

		public List<ProcessoAdministrativoParticipe> build() {
			List<ProcessoAdministrativoParticipe> list = new ArrayList<ProcessoAdministrativoParticipe>();
			for (Pessoa member : this.members) {
				list.add(new ProcessoAdministrativoParticipe(owner, member, type));
			}
			return list;
		}

	}

	@Override
	public boolean equalsIgnoreId(IBaseEntity obj) {
		ProcessoAdministrativoParticipe that = (ProcessoAdministrativoParticipe) obj;
		return (this.processoAdministrativo!= null && this.processoAdministrativo.equals(that.getProcessoAdministrativo())
				&& this.pessoa.equals(that.getPessoa())
				&& this.papel.equals(that.getPapel()));
	}

	/**
	 * @see br.gov.ms.sgi.crud.diff.DiffAsValueObject#diffsum()
	 */
	@Override
	public int diffsum() {
		return new HashCodeBuilder()
				.append(pessoa)
				.append(papel)
				.toHashCode();
	}

	public Boolean isProcurador(){
		if(this.papel != null){
			return this.papel.getCodigo().equals("procurador") ? true : false;
		} else
			return false;
	}

	public Boolean isResponsavelTecnico(){
		if(this.papel != null){
			return this.papel.getCodigo().equals("responsavel_tecnico") ? true : false;
		} else
			return false;
	}

	public Boolean isRequerente(){
		if(this.papel != null){
			return this.papel.getCodigo().equals("requerente") ? true : false;
		} else
			return false;
	}

	public Boolean isRequerenteTransferencia(){
		if(this.papel != null){
			return this.papel.getCodigo().equals("requerente_transferencia") ? true : false;
		} else
			return false;
	}

	@Override
	public int compareTo(ProcessoAdministrativoParticipe o) {
		if (o.getPessoa().equals(pessoa)) {
			return 0;
		}else {
			return -1;
		}
	}

	public boolean isValid() {
		if (this.papel != null
				&& this.pessoa != null
				&& this.processoAdministrativo != null) {
			return true;
		}
		return false;
	}

}
