package br.gov.ms.imasul.siriema.domain.wrapper;

import br.gov.ms.imasul.siriema.domain.SituacaoTramitacao;
import br.gov.ms.imasul.siriema.domain.TipoTramitacao;
import br.gov.ms.imasul.siriema.entity.Tramitacao;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class TramitacaoSolicitacaoWrapper {

    private Integer idSolicitacaoServicoTramitada;
    private String siglaSetor;
    private String nomeSetor;
    private Integer idSetor;
    private Integer idEtapa;
    private String nomeEtapa;
    private Integer idTecnico;
    private String nomeTecnico;
    private String comentario;
    private Date dataCriacao;
    private Date dataAceite;
    private Boolean parecerPublico;
    private TipoTramitacao tipoTramitacao;
    private SituacaoTramitacao situacaoTramitacao;
    private TramitacaoSolicitacaoWrapper tramitacaoAntecessora;
    private String arquivoResposta;
    private Integer idTecnicoResposta;
    private String centroInformacao;
    private String sigla;
    private String responsavel;


    public TramitacaoSolicitacaoWrapper(Integer idSolicitacaoTramitada, Integer idTecnicoTramitacao) {
        this.idSolicitacaoServicoTramitada = idSolicitacaoTramitada;
        this.idTecnico = idTecnicoTramitacao;
    }

    public TramitacaoSolicitacaoWrapper(Integer idSolicitacaoTramitada, Integer idTecnicoTramitacao, Integer idSetor) {
        this.idSolicitacaoServicoTramitada = idSolicitacaoTramitada;
        this.idTecnico = idTecnicoTramitacao;
        this.idSetor = idSetor;
    }
}
