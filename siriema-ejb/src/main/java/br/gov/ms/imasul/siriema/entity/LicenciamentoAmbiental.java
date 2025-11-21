package br.gov.ms.imasul.siriema.entity;

import br.gov.ms.imasul.siriema.domain.*;
import br.gov.ms.sgi.crud.annotation.SQLDate;

import javax.persistence.*;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * Entidade que representa um Processo de Administrativo do E-Florestal
 */
@Entity
@Table(name = "f_LicenciamentoAmbiental")
@DiscriminatorValue(value = "licam")
@NamedQueries({
		@NamedQuery(name = "LicenciamentoAmbiental.findByNumeroProcesso",
				query = "Select licAmbiental From LicenciamentoAmbiental licAmbiental JOIN licAmbiental.processo processo " +
						" where processo.numero = :numero"),
		@NamedQuery(name = "LicenciamentoAmbiental.findByIdProcesso",
				query = "Select licAmbiental From LicenciamentoAmbiental licAmbiental JOIN licAmbiental.processo processo " +
						" where processo.id = :idProcesso"),
		@NamedQuery(name = "LicenciamentoAmbiental.findOficioPendenciaEnviadoByProcesso",
				query = "Select oficioPendencias From LicenciamentoAmbiental licAmbiental JOIN licAmbiental.processo processo JOIN  licAmbiental.oficioPendencias oficioPendencias" +
						" where processo.id = :idProcesso and oficioPendencias.situacao = br.gov.ms.imasul.siriema.domain.SituacaoOficioPendencia.ENVIADO")
})
public class LicenciamentoAmbiental extends ProcessoAdministrativo {

	private static final long serialVersionUID = 1L;

	@ManyToOne(targetEntity = Processo.class)
	@JoinColumn(name = "fkprocesso")
	private Processo processo;

	private Boolean bloqueadoEdicao;

	public LicenciamentoAmbiental() {
		super();
		this.setCategoria(CategoriaProcessoAdministrativo.LICENCIAMENTO_AMBIENTAL);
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