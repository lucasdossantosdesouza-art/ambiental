package br.gov.ms.imasul.siriema.domain.wrapper;

import br.gov.ms.imasul.siriema.domain.SituacaoOficioMinisterioPublico;
import br.gov.ms.imasul.siriema.domain.SituacaoOficioMinisterioPublicoDiligencia;
import br.gov.ms.imasul.siriema.domain.TipoDiligencia;
import br.gov.ms.imasul.siriema.entity.OficioMinisterioPublico;
import br.gov.ms.imasul.siriema.entity.Usuario;
import br.gov.ms.sgi.crud.entity.BaseWrapper;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Data
@AllArgsConstructor
public class DiligenciaWrapper extends BaseWrapper implements Serializable{

    private SituacaoOficioMinisterioPublicoDiligencia situacaoOficioMinisterioPublicoDiligencia;
    private TipoDiligencia tipoDiligencia;
    private Integer idOficio;
    private SituacaoOficioMinisterioPublico situacaoOficioMinisterioPublico;
    private String descricaoDeSolicitacao;
    private Integer idUsuarioSolicitante;
    private String nomeUsuarioSolicitante;
    private Date dataSolicitacao;
    private String descricaoRespostaMinisterioPublico;
    private Integer idUsuarioRespostaMinisterioPublico;
    private String nomeUsuarioRespostaMinisterioPublico;
    private Date dataRespostaMinisterioPublico;
    private Integer idUsuarioExclusao;
    private String nomeUsuarioExclusao;
    private Date dataExclusao;
    private Boolean ativo;
    public List<DiligenciaDocumentoWrapper> documentos = new ArrayList<>();
    private String arquivo;
    private OficioMinisterioPublico oficioMinisterioPublico;
    private Integer pessoaLogadaId;

    public DiligenciaWrapper() {
    }


}
