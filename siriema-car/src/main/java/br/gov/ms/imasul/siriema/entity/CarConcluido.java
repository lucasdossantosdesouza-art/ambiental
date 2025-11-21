package br.gov.ms.imasul.siriema.entity;

import java.util.ArrayList;
import java.util.List;

public class CarConcluido {
    private CAR model;
    private List<ProcessoAdministrativoParticipe> listParticipantes;
    private List<DocumentoPropriedadeImovel> listDocumentoPropriedadeImovel;
    private List<AlternativaCompensacaoCar> alternativasCompensacaoCar;
    private List<DocumentoComprobatorioCar> listDocumentoComprobatorioCar;
    private List<PassivoInfracaoCar> listPassivoInfracaoCar;
    private List<PradeCar> listPradeCar;
    private List<DocumentoReservaLegalAprovada> documentosReservaLegalAprovada;
    private TituloCotaReservaLegal tituloCotaReservaLegal;
    private List<Pessoa> invalidProcuradores;
    private List<Pessoa> invalidRequerentes;

    public CarConcluido() {
        this.listParticipantes = new ArrayList<ProcessoAdministrativoParticipe>();
        this.listDocumentoPropriedadeImovel = new ArrayList<DocumentoPropriedadeImovel>();
        this.alternativasCompensacaoCar = new ArrayList<AlternativaCompensacaoCar>();
        this.listDocumentoComprobatorioCar = new ArrayList<DocumentoComprobatorioCar>();
        this.listPassivoInfracaoCar = new ArrayList<PassivoInfracaoCar>();
        this.listPradeCar = new ArrayList<PradeCar>();
        this.documentosReservaLegalAprovada = new ArrayList<DocumentoReservaLegalAprovada>();
        this.tituloCotaReservaLegal = new TituloCotaReservaLegal();
    }

    public CarConcluido(CAR model,
                        List<ProcessoAdministrativoParticipe> listParticipantes,
                        List<DocumentoPropriedadeImovel> listDocumentoPropriedadeImovel,
                        List<AlternativaCompensacaoCar> alternativasCompensacaoCar,
                        List<DocumentoComprobatorioCar> listDocumentoComprobatorioCar,
                        List<PassivoInfracaoCar> listPassivoInfracaoCar,
                        List<PradeCar> listPradeCar,
                        List<DocumentoReservaLegalAprovada> documentosReservaLegalAprovada,
                        TituloCotaReservaLegal tituloCotaReservaLegal) {

        this.model = model;
        this.listParticipantes = listParticipantes;
        this.listDocumentoPropriedadeImovel = listDocumentoPropriedadeImovel;
        this.alternativasCompensacaoCar = alternativasCompensacaoCar;
        this.listDocumentoComprobatorioCar = listDocumentoComprobatorioCar;
        this.listPassivoInfracaoCar = listPassivoInfracaoCar;
        this.listPradeCar = listPradeCar;
        this.documentosReservaLegalAprovada = documentosReservaLegalAprovada;
        this.tituloCotaReservaLegal = tituloCotaReservaLegal;
    }

    public CarConcluido(CAR model,
                        List<ProcessoAdministrativoParticipe> listParticipantes,
                        List<DocumentoPropriedadeImovel> listDocumentoPropriedadeImovel,
                        List<AlternativaCompensacaoCar> alternativasCompensacaoCar,
                        List<DocumentoComprobatorioCar> listDocumentoComprobatorioCar,
                        List<PassivoInfracaoCar> listPassivoInfracaoCar,
                        List<PradeCar> listPradeCar,
                        List<DocumentoReservaLegalAprovada> documentosReservaLegalAprovada,
                        TituloCotaReservaLegal tituloCotaReservaLegal,
                        List<Pessoa> invalidProcuradores,
                        List<Pessoa> invalidRequerentes) {
        this.model = model;
        this.listParticipantes = listParticipantes;
        this.listDocumentoPropriedadeImovel = listDocumentoPropriedadeImovel;
        this.alternativasCompensacaoCar = alternativasCompensacaoCar;
        this.listDocumentoComprobatorioCar = listDocumentoComprobatorioCar;
        this.listPassivoInfracaoCar = listPassivoInfracaoCar;
        this.listPradeCar = listPradeCar;
        this.documentosReservaLegalAprovada = documentosReservaLegalAprovada;
        this.tituloCotaReservaLegal = tituloCotaReservaLegal;
        this.invalidProcuradores = invalidProcuradores;
        this.invalidRequerentes = invalidRequerentes;
    }

    public CAR getModel() {
        return model;
    }

    public void setModel(CAR model) {
        this.model = model;
    }

    public List<ProcessoAdministrativoParticipe> getListParticipantes() {
        return listParticipantes;
    }

    public void setListParticipantes(List<ProcessoAdministrativoParticipe> listParticipantes) {
        this.listParticipantes = listParticipantes;
    }

    public List<DocumentoPropriedadeImovel> getListDocumentoPropriedadeImovel() {
        return listDocumentoPropriedadeImovel;
    }

    public void setListDocumentoPropriedadeImovel(List<DocumentoPropriedadeImovel> listDocumentoPropriedadeImovel) {
        this.listDocumentoPropriedadeImovel = listDocumentoPropriedadeImovel;
    }

    public List<AlternativaCompensacaoCar> getAlternativasCompensacaoCar() {
        return alternativasCompensacaoCar;
    }

    public void setAlternativasCompensacaoCar(List<AlternativaCompensacaoCar> alternativasCompensacaoCar) {
        this.alternativasCompensacaoCar = alternativasCompensacaoCar;
    }

    public List<DocumentoComprobatorioCar> getListDocumentoComprobatorioCar() {
        return listDocumentoComprobatorioCar;
    }

    public void setListDocumentoComprobatorioCar(List<DocumentoComprobatorioCar> listDocumentoComprobatorioCar) {
        this.listDocumentoComprobatorioCar = listDocumentoComprobatorioCar;
    }

    public List<PassivoInfracaoCar> getListPassivoInfracaoCar() {
        return listPassivoInfracaoCar;
    }

    public void setListPassivoInfracaoCar(List<PassivoInfracaoCar> listPassivoInfracaoCar) {
        this.listPassivoInfracaoCar = listPassivoInfracaoCar;
    }

    public List<PradeCar> getListPradeCar() {
        return listPradeCar;
    }

    public void setListPradeCar(List<PradeCar> listPradeCar) {
        this.listPradeCar = listPradeCar;
    }

    public List<DocumentoReservaLegalAprovada> getDocumentosReservaLegalAprovada() {
        return documentosReservaLegalAprovada;
    }

    public void setDocumentosReservaLegalAprovada(List<DocumentoReservaLegalAprovada> documentosReservaLegalAprovada) {
        this.documentosReservaLegalAprovada = documentosReservaLegalAprovada;
    }

    public TituloCotaReservaLegal getTituloCotaReservaLegal() {
        return tituloCotaReservaLegal;
    }

    public void setTituloCotaReservaLegal(TituloCotaReservaLegal tituloCotaReservaLegal) {
        this.tituloCotaReservaLegal = tituloCotaReservaLegal;
    }

    public List<Pessoa> getInvalidProcuradores() {
        return invalidProcuradores;
    }

    public void setInvalidProcuradores(List<Pessoa> invalidProcuradores) {
        this.invalidProcuradores = invalidProcuradores;
    }

    public List<Pessoa> getInvalidRequerentes() {
        return invalidRequerentes == null ? new ArrayList<Pessoa>() : invalidRequerentes;
    }

    public void setInvalidRequerentes(List<Pessoa> invalidRequerentes) {
        this.invalidRequerentes = invalidRequerentes;
    }
}
