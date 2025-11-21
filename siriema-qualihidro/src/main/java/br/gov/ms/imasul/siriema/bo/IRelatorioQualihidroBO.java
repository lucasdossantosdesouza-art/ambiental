package br.gov.ms.imasul.siriema.bo;

import br.gov.ms.imasul.siriema.entity.*;
import br.gov.ms.imasul.siriema.wrapper.RelatorioEnsaioWrapper;
import br.gov.ms.sgi.crud.bo.IBaseBO;

import javax.ejb.Local;
import java.util.List;

@Local
public interface IRelatorioQualihidroBO extends IBaseBO<RelatorioQualihidro> {

    public void atualizarSequence();

    public void atualizarSequence(int valor);

    public Integer getNumeroRelatorio();

    public boolean esseRelatorioJaFoiImpresso(List<ColetaParametroMonitoramento> coletaParametrosMonitoramento, Coleta coleta, Interessado interessado);

    public RelatorioEnsaioWrapper findRelatorioByColetaParamentoAndInteressado(List<ColetaParametroMonitoramento> coletaParametrosMonitoramentoSelecionadosPorColeta, Coleta coleta, Interessado interessado);

    public List<RelatorioEnsaioWrapper> findRelatorioByColetas(List<Coleta> coletas);

}
