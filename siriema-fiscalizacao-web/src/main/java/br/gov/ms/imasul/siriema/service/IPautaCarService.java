package br.gov.ms.imasul.siriema.service;

import br.gov.ms.imasul.siriema.bo.ICarBO;
import br.gov.ms.imasul.siriema.entity.CAR;
import br.gov.ms.imasul.siriema.entity.Pessoa;

import java.util.List;

public interface IPautaCarService {

     List<CAR> getByPessoa(Pessoa pessoa, ICarBO carBO);
}
