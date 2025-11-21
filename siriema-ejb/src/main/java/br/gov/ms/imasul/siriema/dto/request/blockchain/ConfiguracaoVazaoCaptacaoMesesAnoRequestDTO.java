package br.gov.ms.imasul.siriema.dto.request.blockchain;

import javax.persistence.Column;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import br.gov.ms.imasul.siriema.domain.MesesAno;

public class ConfiguracaoVazaoCaptacaoMesesAnoRequestDTO {

	private Integer id;
	
	@Column(name = "mesesAno_id")
	@Enumerated(EnumType.ORDINAL)
	private MesesAno mesesAno;


	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public MesesAno getMesesAno() {
		return mesesAno;
	}

	public void setMesesAno(MesesAno mesesAno) {
		this.mesesAno = mesesAno;
	}
}
		