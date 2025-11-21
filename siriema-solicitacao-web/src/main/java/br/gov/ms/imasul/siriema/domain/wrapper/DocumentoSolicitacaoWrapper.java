package br.gov.ms.imasul.siriema.domain.wrapper;

import br.gov.ms.sgi.crud.entity.BaseWrapper;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.Date;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class DocumentoSolicitacaoWrapper extends BaseWrapper implements Serializable {

    private String descricao;
    private String arquivo;
    private Integer idSolicitante;
    private Integer idProcesso;
    private Date data;

    public DocumentoSolicitacaoWrapper(String arquivo, String descricao, Integer idSolicitante, Date data) {
        this.arquivo = arquivo;
        this.descricao = descricao;
        this.idSolicitante = idSolicitante;
        this.data = data;
    }
}


