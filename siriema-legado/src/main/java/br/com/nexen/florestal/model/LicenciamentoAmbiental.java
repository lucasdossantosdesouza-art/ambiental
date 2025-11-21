package br.com.nexen.florestal.model;

import javax.persistence.*;

/**
 * Entidade que representa um Processo de Administrativo do E-Florestal
 */
@Entity
@Table(name = "f_LicenciamentoAmbiental")
@DiscriminatorValue(value = "licam")
@NamedNativeQueries({
		@NamedNativeQuery(name = "LicenciamentoAmbiental.countByPkProcessoAndSituacao",
				query = "SELECT count(*)" +
						" FROM f_LicenciamentoAmbiental licAmb " +
						"  JOIN f_ProcessoAdministrativo pa ON licAmb.id = pa.id " +
						"  JOIN f_OficioPendencia oficioPendencia  ON pa.id = oficioPendencia.processoAdministrativo_id" +
						"  JOIN f_processo p ON p.id = licAmb.fkProcesso " +
						" where " +
						"  p.pkProcesso = :pkProcesso " +
						"  and oficioPendencia.situacao_id = :situacaoOficioPendencia")
})

public class LicenciamentoAmbiental{  //extends ProcessoAdministrativo {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	protected Integer id;

	@ManyToOne(targetEntity = Processo.class)
	@JoinColumn(name = "fkprocesso")
	private Processo processo;

	private Boolean bloqueadoEdicao;

	public LicenciamentoAmbiental() {
		super();
//		this.setCategoria(CategoriaProcessoAdministrativo.LICENCIAMENTO_AMBIENTAL);
	}

	public Processo getProcesso() {
		return processo;
	}

	public void setProcesso(Processo processo) {
		this.processo = processo;
	}

	public Boolean getBloqueadoEdicao() {
		return bloqueadoEdicao;
	}

	public void setBloqueadoEdicao(Boolean bloqueadoEdicao) {
		this.bloqueadoEdicao = bloqueadoEdicao;
	}

}