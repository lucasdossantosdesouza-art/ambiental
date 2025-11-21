package br.gov.ms.imasul.siriema.bo.rule;

import br.gov.ms.imasul.siriema.entity.CAR;
import br.gov.ms.imasul.siriema.entity.CarConcluido;

public abstract class BaseRegraEtapaConclusao implements IValidation<CAR> {

    public static final String NEWLINE = System.getProperty("line.separator");

    public CarConcluido carConcluido;

    public BaseRegraEtapaConclusao(CarConcluido carConcluido) {
        this.carConcluido = carConcluido;
    }

    public String execute(){
      return execute(carConcluido.getModel());
    }

    public boolean verificaValorNuloOuVazio(Object value) {
        if (value == null || value.equals(""))
            return true;
        else
            return false;
    }

}
