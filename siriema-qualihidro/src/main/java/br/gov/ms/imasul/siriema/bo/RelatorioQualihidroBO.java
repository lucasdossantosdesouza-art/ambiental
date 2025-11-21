package br.gov.ms.imasul.siriema.bo;

import br.gov.ms.imasul.siriema.entity.*;
import br.gov.ms.imasul.siriema.exception.RelatorioQualiHidroException;
import br.gov.ms.imasul.siriema.wrapper.RelatorioEnsaioWrapper;
import br.gov.ms.sgi.crud.bo.BaseBO;
import org.apache.commons.beanutils.BeanToPropertyValueTransformer;
import org.apache.commons.collections.CollectionUtils;

import javax.ejb.Local;
import javax.ejb.Stateless;
import javax.persistence.Query;
import java.util.*;

@Local(IRelatorioQualihidroBO.class)
@Stateless(name = "RelatorioQualihidroBO")
public class RelatorioQualihidroBO extends BaseBO<RelatorioQualihidro> implements IRelatorioQualihidroBO {

    @Override
    public void atualizarSequence() {
       Query query = dao.getEntityManager().createNamedQuery("RelatorioQualihidro.buscarUltimoAnoDoRelatorio");
       Integer ultimoAnoRelatorio = (Integer) query.getSingleResult();
       Calendar calendar = Calendar.getInstance();
       if (ultimoAnoRelatorio == null || ultimoAnoRelatorio < calendar.get(Calendar.YEAR)) {
            dao.getEntityManager().createNamedQuery("RelatorioQualihidro.restartarValorSequenceNumeroRelatorioQualihidro").executeUpdate();
       }
    }

    @Override
    public void atualizarSequence(int valor) {
        dao.getEntityManager().createNativeQuery("ALTER SEQUENCE SequenceNumeroRelatorioQualihidro RESTART WITH " +  valor).executeUpdate();
    }

    @Override
    public Integer getNumeroRelatorio(){
        Query query = dao.getEntityManager().createNamedQuery("RelatorioQualihidro.buscarProximoNumeroDoRelatorio");
        return (Integer) query.getSingleResult();
    }

    @Override
    public boolean esseRelatorioJaFoiImpresso(List<ColetaParametroMonitoramento> coletaParametrosMonitoramentoSelecionadosPorColeta, Coleta coleta, Interessado interessado) {
        if (interessado == null) return true;
        if (coletaParametrosMonitoramentoSelecionadosPorColeta == null || coletaParametrosMonitoramentoSelecionadosPorColeta.isEmpty()) return true;
        List<RelatorioEnsaioWrapper> relatoriosEnsaioWrapper = getRelatorioEnsaiosByColetaParametroMonitoramentoAndColetaAndInteressado(coletaParametrosMonitoramentoSelecionadosPorColeta, coleta, interessado);
        return relatoriosEnsaioWrapper.size() > 0;
    }

    @Override
    public RelatorioEnsaioWrapper findRelatorioByColetaParamentoAndInteressado(List<ColetaParametroMonitoramento> coletaParametrosMonitoramentoSelecionadosPorColeta, Coleta coleta, Interessado interessado) {
        try {
            if (interessado == null) return null;
            if (coletaParametrosMonitoramentoSelecionadosPorColeta == null || coletaParametrosMonitoramentoSelecionadosPorColeta.size() < 1) return null;
            List<RelatorioEnsaioWrapper> relatoriosEnsaioWrapper = getRelatorioEnsaiosByColetaParametroMonitoramentoAndColetaAndInteressado(coletaParametrosMonitoramentoSelecionadosPorColeta, coleta, interessado);
            if (relatoriosEnsaioWrapper.size() > 1 || relatoriosEnsaioWrapper.size() < 1) {
                throw new RelatorioQualiHidroException("Ocorreu um erro ao localizar o relatório. Favor contatar o suporte técnico.");
            }

            RelatorioEnsaioWrapper relatorioEnsaioWrapper = new RelatorioEnsaioWrapper(
                    relatoriosEnsaioWrapper.get(0).getId(),
                    new String(relatoriosEnsaioWrapper.get(0).getNumero()),
                    relatoriosEnsaioWrapper.get(0).getInteressado(),
                    relatoriosEnsaioWrapper.get(0).getDataEmissao(),
                    relatoriosEnsaioWrapper.get(0).getColeta());
            relatoriosEnsaioWrapper.add(relatorioEnsaioWrapper);

            return relatorioEnsaioWrapper;
        } catch(Exception e) {
            e.printStackTrace();
            throw new RuntimeException(e);
        }
    }

    private List<RelatorioEnsaioWrapper> getRelatorioEnsaiosByColetaParametroMonitoramentoAndColetaAndInteressado(List<ColetaParametroMonitoramento> coletaParametrosMonitoramentoSelecionadosPorColeta, Coleta coleta, Interessado interessado) {
        List<Integer> list  = (List<Integer>) CollectionUtils.collect(coletaParametrosMonitoramentoSelecionadosPorColeta, new BeanToPropertyValueTransformer("id"));

        Query query = dao.getEntityManager().createNamedQuery("RelatorioQualihidro.findRelatorioByColetaParamentoAndInteressado")
        .setParameter("coleta", coleta)
        .setParameter("interessado", interessado.getPessoa())
        .setParameter("coletaParametrosMonitoramento", list);

        List<RelatorioEnsaio> relatoriosEnsaio = (List<RelatorioEnsaio>) query.getResultList();
        List<RelatorioEnsaioWrapper> relatoriosEnsaioWrapper = new ArrayList<>();
        for (RelatorioEnsaio relatorioEnsaio : relatoriosEnsaio) {
            boolean containsAll = true;
            if (coletaParametrosMonitoramentoSelecionadosPorColeta.size() != relatorioEnsaio.getColetaParametroMonitoramentoRelatorioEnsaio().size()) {
                continue;
            }
            for (ColetaParametroMonitoramentoRelatorioEnsaio c : relatorioEnsaio.getColetaParametroMonitoramentoRelatorioEnsaio()) {
                if (!coletaParametrosMonitoramentoSelecionadosPorColeta.contains(c.getColetaParametroMonitoramento())) {
                    containsAll = false;
                    break;
                }
            }
            if (containsAll) {
                RelatorioEnsaioWrapper relatorioEnsaioWrapper = new RelatorioEnsaioWrapper(
                        relatorioEnsaio.getId(),
                        new String(relatorioEnsaio.getAno()+"/"+relatorioEnsaio.getNumero()),
                        interessado, relatorioEnsaio.getDataEmissao(),
                        relatorioEnsaio.getColetaParametroMonitoramentoRelatorioEnsaio().get(0).getColetaParametroMonitoramento().getColeta());
                relatoriosEnsaioWrapper.add(relatorioEnsaioWrapper);
            }
        }
        return relatoriosEnsaioWrapper;
    }

    @Override
    public List<RelatorioEnsaioWrapper> findRelatorioByColetas(List<Coleta> coletas) {
        List<RelatorioEnsaioWrapper> relatoriosEnsaioWrapper = getRelatorioEnsaiosByColetas(coletas);
        return relatoriosEnsaioWrapper;
    }

    private List<RelatorioEnsaioWrapper> getRelatorioEnsaiosByColetas(List<Coleta> coletas) {
        Query query = dao.getEntityManager().createNamedQuery("RelatorioQualihidro.findRelatorioByColetas")
        .setParameter("coletas", coletas);

        List<RelatorioEnsaio> relatoriosEnsaio = new ArrayList<>();
        List<RelatorioEnsaioWrapper> relatoriosEnsaioWrapper = new ArrayList<>();

        relatoriosEnsaio = query.getResultList();
        if (relatoriosEnsaio != null && !relatoriosEnsaio.isEmpty()) {
            for (RelatorioEnsaio relatorioEnsaio : relatoriosEnsaio) {
                for (Interessado interessado: relatorioEnsaio.getInteressados()) {
                    RelatorioEnsaioWrapper relatorioEnsaioWrapper = new RelatorioEnsaioWrapper(
                            relatorioEnsaio.getId(),
                            relatorioEnsaio.getAno()+"/"+relatorioEnsaio.getNumero(),
                            interessado,
                            relatorioEnsaio.getDataEmissao(),
                            relatorioEnsaio.getColetaParametroMonitoramentoRelatorioEnsaio().get(0).getColetaParametroMonitoramento().getColeta());
                    if (!relatoriosEnsaioWrapper.contains(relatorioEnsaioWrapper)) {
                        relatoriosEnsaioWrapper.add(relatorioEnsaioWrapper);
                    }
                }
            }
        }
        return relatoriosEnsaioWrapper;
    }
}
