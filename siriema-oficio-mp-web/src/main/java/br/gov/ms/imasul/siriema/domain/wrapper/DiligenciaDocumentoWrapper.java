package br.gov.ms.imasul.siriema.domain.wrapper;

import br.gov.ms.sgi.crud.entity.BaseWrapper;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.Date;

@Data
@AllArgsConstructor
public class DiligenciaDocumentoWrapper extends BaseWrapper{

    private Integer idDiligencia;
    private String arquivo;
    private Date data;
    private Integer idPessoa;
    private String descricaoDocumento;
    private String nomeUsuarioCriacao;

    public DiligenciaDocumentoWrapper() {
    }

    public DiligenciaDocumentoWrapper(String arquivo, String descricaoDocumento) {
        this.arquivo = arquivo;
        this.descricaoDocumento = descricaoDocumento;
    }

    public DiligenciaDocumentoWrapper(String path) {
        this.arquivo = path;
    }
}
