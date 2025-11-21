package br.gov.ms.imasul.siriema.service;

import br.gov.ms.imasul.siriema.bo.IAutoInfracaoBO;
import br.gov.ms.imasul.siriema.bo.ICarBO;
import br.gov.ms.imasul.siriema.entity.AutoInfracao;
import br.gov.ms.imasul.siriema.entity.CAR;
import br.gov.ms.imasul.siriema.entity.Pessoa;

import java.util.List;

public interface IPautaAutoInfracaoService {

     List<AutoInfracao> getByPessoa(Pessoa pessoa, IAutoInfracaoBO autoInfracaoBO);
}
