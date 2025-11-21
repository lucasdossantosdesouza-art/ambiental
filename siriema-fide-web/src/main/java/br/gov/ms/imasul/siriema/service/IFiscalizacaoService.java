package br.gov.ms.imasul.siriema.service;

import java.io.IOException;


public interface IFiscalizacaoService {

    byte[] downloadTermoApreensaoParalisacaoPorId(Integer id) throws IOException;

    void enviarEmailTermosById(Integer id) throws IOException ;

    }
