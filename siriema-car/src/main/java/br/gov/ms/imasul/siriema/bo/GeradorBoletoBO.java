package br.gov.ms.imasul.siriema.bo;

import br.gov.ms.imasul.siriema.domain.SituacaoBoleto;
import br.gov.ms.imasul.siriema.entity.*;
import br.gov.ms.sgi.crud.bo.BaseBO;
import br.gov.ms.sgi.crud.exception.SGIErrorException;
import br.gov.ms.sgi.crud.exception.SGIException;
import org.apache.log4j.Logger;

import javax.ejb.LocalBean;
import javax.ejb.Stateless;
import javax.enterprise.inject.Default;
import javax.inject.Inject;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Date;

@Default
@Stateless
@LocalBean
public class GeradorBoletoBO  extends BaseBO<Boleto> {

    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	protected static Logger logger = Logger.getRootLogger();
    private static final String TIPOARRECADACAOBOLETO = "044";

    @Inject
    UFERMSBO ufermsBO;

    @Inject
    TipoArrecadacaoBoletoBO tipoArrecadacaoBoletoBO;

    public Boleto novoBoleto(CAR model, Double uferms, Date dataVencimento, boolean isReativacao,
                             Pessoa pessoaBoleto, String observacaoBoleto, TcraeCar tcraeCar) throws SGIException {
        try {
            Date hoje = new Date();
            Boleto boleto = new Boleto();
            boleto.setPessoa(pessoaBoleto);
            boleto.setNumeroProcesso(null);
            boleto.setEmpreendimento(null);
            boleto.setDataEmissao(hoje);
            boleto.setSituacaoBoleto(SituacaoBoleto.EMITIDO);
            boleto.setTecnico(null);
            boleto.setCentroInformacao(null);

            boleto.setDataVencimento(dataVencimento);
            if(isReativacao){
                uferms = uferms/2;
            }
            boleto.setValorUferms(uferms);
            Double valorCalculado = boleto.getValorUferms() * ufermsBO.getUfermsByData(hoje).getValor();
            BigDecimal valorReal = new BigDecimal(valorCalculado).setScale(2,
                    RoundingMode.HALF_UP);
            boleto.setValorReal(valorReal.doubleValue());

            boleto.setTipoArrecadacaoBoleto(tipoArrecadacaoBoletoBO
                    .getByCodigo(TIPOARRECADACAOBOLETO));

            boleto.setObservacao(observacaoBoleto);
            if (boleto.getValorUferms() != 0.0) {

                ProcessoAdministrativoBoleto newProcessoBoleto = new ProcessoAdministrativoBoleto(model, boleto, isReativacao);

                if( tcraeCar != null ){
                    newProcessoBoleto.setTcraeCar(tcraeCar);
                    if(tcraeCar.getProcessoAdministrativoBoletosTcrae() == null){
                        tcraeCar.setProcessoAdministrativoBoletosTcrae(new ArrayList<ProcessoAdministrativoBoleto>());
                    }
                    tcraeCar.getProcessoAdministrativoBoletosTcrae().add(newProcessoBoleto);
                }

                model.getProcessoAdministrativoBoletos().add(newProcessoBoleto);
                save(boleto);
            }

            return boleto;
        } catch (SGIException e) {
            e.printStackTrace();
            throw e;
        } catch (Exception e) {
            e.printStackTrace();
            throw new SGIErrorException(
                    "Não foi possível emitir boleto para a análise do CAR.");
        }
    }

    public void atualizarBoleto(Boleto boleto) {
        save(boleto);
    }

}
