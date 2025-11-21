package br.gov.ms.imasul.siriema.domain.wrapper;


import br.gov.ms.imasul.siriema.domain.*;
import br.gov.ms.imasul.siriema.domain.AreaInteresse;
import br.gov.ms.imasul.siriema.domain.SituacaoProcesso;
import br.gov.ms.imasul.siriema.domain.SituacaoSolicitacao;
import br.gov.ms.imasul.siriema.domain.TipoSolicitacao;
import br.gov.ms.imasul.siriema.entity.DetalhesSolicitacao;
import br.gov.ms.imasul.siriema.entity.TipoProcessoAdministrativo;
import br.gov.ms.sgi.crud.entity.BaseWrapper;
import lombok.*;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class SolicitacaoWrapper extends BaseWrapper {

    private String numero;
    private Integer usuarioSolicitante;
    private String nomeUsuarioSolicitante;
    private List<DocumentoSolicitacaoWrapper> documentos = new ArrayList<>();
    private List<BoletoSolicitacaoWrapper> boletos = new ArrayList<>();
    private Date dataEdicao;
    private Date dataCriacao;
    private SituacaoSolicitacao situacaoSolicitacao;
    private TipoSolicitacao tipoSolicitacao;
    private List<TramitacaoSolicitacaoWrapper> tramitacoesSolicitacaoWrapper = new ArrayList<>();
    private FormalizacaoWrapper formalizacaoWrapper;
    private String categoriaTipoProcessoDescricao;
    private CategoriaServicoWrapper categoriaServicoWrapper;
    private AreaInteresse areaInteresse;
    private SituacaoProcesso situacaoProcesso;
    private TramitacaoSolicitacaoWrapper tramitacaoSolicitacaoWrapper;
    private CategoriaProcessoAdministrativo categoriaProcessoAdministrativo;
    private TipoProcessoAdministrativo tipoProcesso;
    private String arquivoResposta;
    private String descricaoResposta;
    private Date dataResposta;
    private Integer tecnicoResponsavel;
    private String nomeTecnicoResponsavel;
    private CarSolicitacaoWrapper carWrapper;
    private DetalhesSolicitacaoWrapper detalhesSolicitacaoWrapper;

}
