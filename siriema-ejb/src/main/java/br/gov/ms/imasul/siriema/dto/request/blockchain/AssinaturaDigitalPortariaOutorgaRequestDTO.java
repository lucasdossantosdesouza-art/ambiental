package br.gov.ms.imasul.siriema.dto.request.blockchain;

public class AssinaturaDigitalPortariaOutorgaRequestDTO {

    private PortariaOutorgaRequestDTO portariaOutorga;

    private TipoProcessoAdministrativoRequestDTO tipoProcessoAdministrativo;

    private byte[] arquivoLicenca;

    public PortariaOutorgaRequestDTO getPortariaOutorga() {
        return portariaOutorga;
    }


    public void setPortariaOutorga(PortariaOutorgaRequestDTO portariaOutorga) {
        this.portariaOutorga = portariaOutorga;
    }

    public TipoProcessoAdministrativoRequestDTO getTipoProcessoAdministrativo() {
        return tipoProcessoAdministrativo;
    }

    public void setTipoProcessoAdministrativo(TipoProcessoAdministrativoRequestDTO tipoProcessoAdministrativo) {
        this.tipoProcessoAdministrativo = tipoProcessoAdministrativo;
    }

    public byte[] getArquivoLicenca() {
        return arquivoLicenca;
    }

    public void setArquivoLicenca(byte[] arquivoLicenca) {
        this.arquivoLicenca = arquivoLicenca;
    }
}