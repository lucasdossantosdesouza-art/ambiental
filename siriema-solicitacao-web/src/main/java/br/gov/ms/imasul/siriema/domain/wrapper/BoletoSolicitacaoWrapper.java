package br.gov.ms.imasul.siriema.domain.wrapper;

import br.gov.ms.imasul.siriema.domain.SituacaoBoleto;
import br.gov.ms.imasul.siriema.entity.CentroInformacao;
import br.gov.ms.imasul.siriema.entity.Pessoa;
import br.gov.ms.imasul.siriema.entity.TipoArrecadacaoBoleto;
import br.gov.ms.sgi.crud.entity.BaseWrapper;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.Date;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class BoletoSolicitacaoWrapper extends BaseWrapper implements Serializable {

    private Date dataEmissao;
    private Double valorReal;
    private Double valorPago;
    private String observacao;
    private Double valorUferms;
    private Date dataVencimento;
    private Pessoa usuarioSolicitante;
    private SituacaoBoleto situacaoBoleto;
    private CentroInformacao centroInformacao;
    private TipoArrecadacaoBoleto tipoArrecadacaoBoleto;
}

