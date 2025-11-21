package br.gov.ms.imasul.siriema.entity;

import br.gov.ms.sgi.crud.entity.BaseEntity;

import javax.persistence.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Entidade que representa os boletos gerados de um processo administrativo.
 */
@Entity
@Table(name = "f_ProcessoAdministrativoBoleto")
@NamedQueries({
	@NamedQuery(name = "ProcessoAdministrativoBoleto.findAllByProcessoAdministrativo", query = "Select pab From ProcessoAdministrativoBoleto pab Where " +
				"pab.processoAdministrativo = :processoAdministrativo And  pab.processoAdministrativo.ativo = true  Order By pab.id Desc"),
		@NamedQuery(name = "ProcessoAdministrativoBoleto.findBoletoAtivacaoByProcessoAdministrativo", query = "Select pab From ProcessoAdministrativoBoleto pab "
				+ "Where pab.processoAdministrativo = :processoAdministrativo And pab.processoAdministrativo.ativo = true "
				+ "And pab.reativacao = true And pab.boleto.situacaoBoleto = :situacaoBoleto Order By pab.id Desc"),
		@NamedQuery(name = "ProcessoAdministrativoBoleto.findAllByProcessoAdministrativoAndSituacoesBoleto", query = "Select pab From ProcessoAdministrativoBoleto pab "
				+ "Where pab.processoAdministrativo = :processoAdministrativo And pab.boleto.situacaoBoleto in :situacoesBoleto  And pab.processoAdministrativo.ativo = true "
				+ "And pab.reativacao = false and pab.tcraeCar is null"),
		@NamedQuery(name = "ProcessoAdministrativoBoleto.findAllByProcessoAdministrativoAndSituacaoBoleto", query = "Select pab From ProcessoAdministrativoBoleto pab "
				+ "Where pab.processoAdministrativo = :processoAdministrativo And pab.boleto.situacaoBoleto = :situacaoBoleto  And pab.processoAdministrativo.ativo = true "
				+ "And pab.reativacao = false and pab.tcraeCar is null"),
	@NamedQuery(name = "ProcessoAdministrativoBoleto.findMaxByProcessoAdministrativoAndSituacaoBoleto",
				query = "Select pab From ProcessoAdministrativoBoleto pab, Boleto boleto Where pab.boleto = boleto And boleto.situacaoBoleto = :situacaoBoleto "
						+ "And pab.processoAdministrativo.ativo = true And pab.reativacao = false "
						+ "And pab.id = (Select MAX(pab2.id) from ProcessoAdministrativoBoleto pab2, Boleto boleto2 where pab2.boleto = boleto2 "
						+ "And boleto2.situacaoBoleto = :situacaoBoleto And pab2.processoAdministrativo = :processoAdministrativo " +
						"  		And pab2.tcraeCar is null)"),
	@NamedQuery(name = "ProcessoAdministrativoBoleto.findAllBySituacaoPagamentoCarAndSituacaoUltimoBoleto",
				query = "SELECT pab "
					  + "FROM ProcessoAdministrativoBoleto pab "
					  + "WHERE pab.boleto.id = ( "
					  + "	SELECT MAX(pab2.boleto.id) "
					  + "	FROM ProcessoAdministrativoBoleto pab2, CAR car, Boleto boleto "
					  + "	WHERE pab2.processoAdministrativo = pab.processoAdministrativo "
					  + "	  AND pab2.processoAdministrativo = car AND pab2.processoAdministrativo.ativo = true "
					  + "	  AND pab2.boleto = boleto "
					  + "	  AND car.situacaoPagamento = :situacaoPagamento "
					  + "	  AND boleto.situacaoBoleto IN :situacaoBoleto "
					  + "	  AND pab2.reativacao = false "
					  + "	  AND pab2.tcraeCar is null"
					  + ") "),
	//TODO Query boletos com TCRAE, apagar comentario após refatoração.
	@NamedQuery(name = "ProcessoAdministrativoBoleto.findBoletosByTcraeCarAndSituacoes", query = "Select pab From ProcessoAdministrativoBoleto pab "
			+ "Where pab.tcraeCar = :tcraeCar And pab.boleto.situacaoBoleto in :situacoesBoleto  And pab.processoAdministrativo.ativo = true "
			+ "And pab.reativacao = false"),
	@NamedQuery(name = "ProcessoAdministrativoBoleto.findMaxByProcessoAdministrativoAndSituacaoBoletoByTcraeCar",
			query = "Select pab From ProcessoAdministrativoBoleto pab, Boleto boleto Where pab.boleto = boleto And boleto.situacaoBoleto = :situacaoBoleto "
					+ "And pab.processoAdministrativo.ativo = true And pab.reativacao = false "
					+ "And pab.id = (Select MAX(pab2.id) from ProcessoAdministrativoBoleto pab2, Boleto boleto2 where pab2.boleto = boleto2 "
					+ "And boleto2.situacaoBoleto = :situacaoBoleto And pab2.tcraeCar = :tcraeCar)"),
	@NamedQuery(name = "ProcessoAdministrativoBoleto.findAllBySituacaoPagamentoCarAndSituacaoUltimoBoletoByTcraeCar",
			query = "SELECT pab "
					+ "FROM ProcessoAdministrativoBoleto pab "
					+ "WHERE pab.boleto.id = ( "
					+ "	SELECT MAX(pab2.boleto.id) "
					+ "	FROM ProcessoAdministrativoBoleto pab2, CAR car, Boleto boleto "
					+ "	WHERE pab2.processoAdministrativo = pab.processoAdministrativo "
					+ "	  AND pab2.processoAdministrativo = car AND pab2.processoAdministrativo.ativo = true "
					+ "	  AND pab2.boleto = boleto "
					+ "	  AND pab2.tcraeCar.situacaoPagamentoTcrae = :situacaoPagamentoTcrae "
					+ "	  AND boleto.situacaoBoleto IN :situacaoBoleto "
					+ "	  AND pab2.reativacao = false "
					+ "	  AND pab2.tcraeCar = :tcraeCar "
					+ ") "),
		@NamedQuery(name = "ProcessoAdministrativoBoleto.findAllBySituacaoUltimoBoletoByTcraeCar",
				query = "SELECT pab "
						+ "FROM ProcessoAdministrativoBoleto pab "
						+ "WHERE pab.boleto.id = ( "
						+ "	SELECT MAX(pab2.boleto.id) "
						+ "	FROM ProcessoAdministrativoBoleto pab2, CAR car, Boleto boleto "
						+ "	WHERE pab2.processoAdministrativo = pab.processoAdministrativo "
						+ "	  AND pab2.processoAdministrativo = car AND pab2.processoAdministrativo.ativo = true "
						+ "	  AND pab2.boleto = boleto "
						+ "	  AND pab2.tcraeCar.situacaoTcraeCar NOT IN (" +
						"				br.gov.ms.imasul.siriema.domain.SituacaoTcraeCar.CANCELADO, " +
						"				br.gov.ms.imasul.siriema.domain.SituacaoTcraeCar.EXCLUIDO,  " +
						"				br.gov.ms.imasul.siriema.domain.SituacaoTcraeCar.RECUSADO   " +
						"         ) "
						+ "	  AND boleto.situacaoBoleto IN :situacaoBoleto "
						+ "	  AND pab2.reativacao = false "
						+ "	  AND pab2.tcraeCar = :tcraeCar "
						+ ") "),
	@NamedQuery(name = "ProcessoAdministrativoBoleto.findAllByUltimoBoletoEmAbertoQuePossuaTcrae",
			query = "SELECT pab "
					+ "FROM ProcessoAdministrativoBoleto pab "
					+ "WHERE pab.boleto.id = ( "
					+ "	SELECT MAX(pab2.boleto.id) "
					+ "	FROM ProcessoAdministrativoBoleto pab2, CAR car, Boleto boleto "
					+ "	WHERE pab2.processoAdministrativo = pab.processoAdministrativo "
					+ "	  AND pab2.processoAdministrativo = car AND pab2.processoAdministrativo.ativo = true "
					+ "	  AND pab2.boleto = boleto "
					+ "	  AND pab2.tcraeCar.situacaoPagamentoTcrae = :situacaoPagamentoTcrae "
					+ "	  AND boleto.situacaoBoleto IN :situacaoBoleto "
					+ "	  AND pab2.reativacao = false "
					+ "	  AND pab2.tcraeCar is not null "
					+ ") "),

	@NamedQuery(name = "ProcessoAdministrativoBoleto.findAllByProcessoAdministrativoAndSituacaoBoletoByTcraeCar", query = "Select pab From ProcessoAdministrativoBoleto pab "
			+ "Where pab.processoAdministrativo = :processoAdministrativo And pab.boleto.situacaoBoleto = :situacaoBoleto  And pab.processoAdministrativo.ativo = true "
			+ "And pab.reativacao = false and pab.tcraeCar = :tcraeCar"),

		@NamedQuery(name = "ProcessoAdministrativoBoleto.findAllBySituacaoUltimoBoletoByCar",
				query = "SELECT pab "
						+ "FROM ProcessoAdministrativoBoleto pab "
						+ "WHERE  pab.processoAdministrativo = :car "
						+ "	  AND pab.boleto.situacaoBoleto IN :situacaoBoleto "
						+ "	  AND pab.reativacao = false "
						+ "	  AND pab.tcraeCar is not null"),
})

public class ProcessoAdministrativoBoleto extends BaseEntity {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/**
	 *
	 */
	@JoinColumn(name = "boleto_id")
	@ManyToOne(targetEntity = Boleto.class)
	private Boleto boleto;
				
	/**
	 * Entidade que representa os processos administrativos ambientais
	 */
	@JoinColumn(name = "processoAdministrativo_id")
	@ManyToOne(targetEntity = ProcessoAdministrativo.class)
	private ProcessoAdministrativo processoAdministrativo;

	@JoinColumn(name = "tcrae_id")
	@ManyToOne(targetEntity = TcraeCar.class)
	private TcraeCar tcraeCar;

	private Boolean reativacao;
				
	/**
	 * 
	 */
	public ProcessoAdministrativoBoleto() {
	}

    public ProcessoAdministrativoBoleto(ProcessoAdministrativo processoAdministrativo, Boleto boleto, Boolean reativacao) {
        this.processoAdministrativo = processoAdministrativo;
        this.reativacao = reativacao;
        this.boleto = boleto;
    }
	
	/**
	 * 
	 */
	public Boleto getBoleto() {
		return this.boleto;
	}

	/**
	 * 
	 */
	public void setBoleto(Boleto boleto) {
		this.boleto = boleto;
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

	public Boolean getReativacao() {
		return reativacao;
	}

	public void setReativacao(Boolean reativacao) {
		this.reativacao = reativacao;
	}

	public TcraeCar getTcraeCar() {
		return tcraeCar;
	}

	public void setTcraeCar(TcraeCar tcraeCar) {
		this.tcraeCar = tcraeCar;
	}

	/**
	 * CollectionBuilder pattern
	 */
	public static class CollectionBuilder {
		
		private ProcessoAdministrativo owner;
		private List<Boleto> members;
		
		public CollectionBuilder owner(ProcessoAdministrativo owner) {
			this.owner = owner;
			return this;
		}
		
		public CollectionBuilder members(List<Boleto> members) {
			this.members = members;
			return this;
		}
		
		public List<ProcessoAdministrativoBoleto> build() {
			List<ProcessoAdministrativoBoleto> list = new ArrayList<ProcessoAdministrativoBoleto>();
			for (Boleto member : this.members) {
				list.add(new ProcessoAdministrativoBoleto(owner, member, false));
			}
			return list;
		}

	}
	
}
		