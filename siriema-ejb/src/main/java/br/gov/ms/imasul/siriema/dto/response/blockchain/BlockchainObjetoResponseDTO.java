package br.gov.ms.imasul.siriema.dto.response.blockchain;

import java.io.Serializable;

public class BlockchainObjetoResponseDTO implements Serializable {

    private static final long SERIALVERSIONUID = 1L;

    //Campo observacao na API da BlueTrix
    private String observacao;

    //Campo text_register na API da BlueTrix
    private String conteudoRegistrado;

    //Campo documento_campo_visibilidade na API da BlueTrix
    private String camposVisiveisNoDocumento;

    //Campo created_at na API da BlueTrix
    private String criadoEm;

    //Campo data_register na API da BlueTrix
    private String dadoRegistrado;

    //Campo offchain_hash na API da BlueTrix
    private String offchainHash;

    //Campo usuario_id na API da BlueTrix
    private String usuarioId;

    //Campo updated_at na API da BlueTrix
    private String atualizadoEm;

    //Campo registro_blockchain_id na API da BlueTrix
    private String registroBlockchainId;

    //Campo template_documento_id na API da BlueTrix
    private String templateDocumentoId;

    //Campo register_ip na API da BlueTrix
    private String registroIp;

    //Campo register_device na API da BlueTrix
    private String registroDispositivoVersaoJava;

    //Campo hashly na API da BlueTrix
    private String hashly;

    //Campo organizacao_id na API da BlueTrix
    private final Integer organizacaoId = 107;

    //Campo text_content na API da BlueTrix
    private String conteudoJSON;

    //Campo private na API da BlueTrix
    private String privado;

    //Campo private_password na API da BlueTrix
    private String privadoSenha;

    //Campo note na API da BlueTrix
    private String note;

    //Campo visibility na API da BlueTrix
    private BlockchainCamposVisiveisResponseDTO camposVisiveis;

    public String getObservacao() {
        return observacao;
    }

    public void setObservacao(String observacao) {
        this.observacao = observacao;
    }

    public String getConteudoRegistrado() {
        return conteudoRegistrado;
    }

    public void setConteudoRegistrado(String conteudoRegistrado) {
        this.conteudoRegistrado = conteudoRegistrado;
    }

    public String getCamposVisiveisNoDocumento() {
        return camposVisiveisNoDocumento;
    }

    public void setCamposVisiveisNoDocumento(String camposVisiveisNoDocumento) {
        this.camposVisiveisNoDocumento = camposVisiveisNoDocumento;
    }

    public String getCriadoEm() {
        return criadoEm;
    }

    public void setCriadoEm(String criadoEm) {
        this.criadoEm = criadoEm;
    }

    public String getDadoRegistrado() {
        return dadoRegistrado;
    }

    public void setDadoRegistrado(String dataRegistro) {
        this.dadoRegistrado = dataRegistro;
    }

    public String getOffchainHash() {
        return offchainHash;
    }

    public void setOffchainHash(String offchainHash) {
        this.offchainHash = offchainHash;
    }

    public String getUsuarioId() {
        return usuarioId;
    }

    public void setUsuarioId(String usuarioId) {
        this.usuarioId = usuarioId;
    }

    public String getAtualizadoEm() {
        return atualizadoEm;
    }

    public void setAtualizadoEm(String atualizadoEm) {
        this.atualizadoEm = atualizadoEm;
    }

    public String getRegistroBlockchainId() {
        return registroBlockchainId;
    }

    public void setRegistroBlockchainId(String registroBlockchainId) {
        this.registroBlockchainId = registroBlockchainId;
    }

    public String getTemplateDocumentoId() {
        return templateDocumentoId;
    }

    public void setTemplateDocumentoId(String templateDocumentoId) {
        this.templateDocumentoId = templateDocumentoId;
    }

    public String getRegistroIp() {
        return registroIp;
    }

    public void setRegistroIp(String registroIp) {
        this.registroIp = registroIp;
    }

    public String getRegistroDispositivoVersaoJava() {
        return registroDispositivoVersaoJava;
    }

    public void setRegistroDispositivoVersaoJava(String registroDispositivoVersaoJava) {
        this.registroDispositivoVersaoJava = registroDispositivoVersaoJava;
    }

    public String getHashly() {
        return hashly;
    }

    public void setHashly(String hashly) {
        this.hashly = hashly;
    }

    public Integer getOrganizacaoId() {
        return organizacaoId;
    }

    public String getConteudoJSON() {
        return conteudoJSON;
    }

    public void setConteudoJSON(String conteudoJSON) {
        this.conteudoJSON = conteudoJSON;
    }

    public String isPrivado() {
        return privado;
    }

    public void setPrivado(String privado) {
        this.privado = privado;
    }

    public String getPrivadoSenha() {
        return privadoSenha;
    }

    public void setPrivadoSenha(String privadoSenha) {
        this.privadoSenha = privadoSenha;
    }

    public String getNota() {
        return note;
    }

    public void setNota(String nota) {
        this.note = nota;
    }

    public BlockchainCamposVisiveisResponseDTO getCamposVisiveis() {
        return camposVisiveis;
    }

    public void setCamposVisiveis(BlockchainCamposVisiveisResponseDTO camposVisiveis) {
        this.camposVisiveis = camposVisiveis;
    }
}
