package br.gov.ms.imasul.siriema.domain.wrapper;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RespostaConsultaMinisterioPublico {
    private String status;
    private List<ConsultaCarMinisterioPublicoWrapper> data;
    private String error;

    public RespostaConsultaMinisterioPublico(String status, List<ConsultaCarMinisterioPublicoWrapper> data) {
        this.status = status;
        this.data = data;
    }

    public RespostaConsultaMinisterioPublico(String status, String error) {
        this.status = status;
        this.error = error;
    }
}
