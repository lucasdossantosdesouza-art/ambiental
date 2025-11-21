package br.gov.ms.imasul.siriema.bo;

import br.gov.ms.imasul.siriema.dao.PlanoMonitoramentoDAO;
import br.gov.ms.imasul.siriema.domain.*;
import br.gov.ms.imasul.siriema.entity.*;
import br.gov.ms.imasul.siriema.entity.PontoMonitoramento;
import br.gov.ms.sgi.crud.annotation.Audited;
import br.gov.ms.sgi.crud.bo.BaseBO;
import br.gov.ms.sgi.crud.dao.query.DefaultPaging;
import br.gov.ms.sgi.crud.exception.SGIErrorException;
import br.gov.ms.sgi.crud.exception.SGIException;
import br.gov.ms.sgi.crud.exception.SGIException.Level;
import net.sf.jasperreports.engine.JRException;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import org.apache.commons.beanutils.BeanUtils;
import org.apache.commons.beanutils.PropertyUtils;

import javax.ejb.EJB;
import javax.ejb.Local;
import javax.ejb.Stateless;
import javax.persistence.Query;
import javax.persistence.TypedQuery;
import java.sql.Connection;
import java.util.*;

/**
 *
 */
@Local(IPlanoMonitoramentoBO.class)
@Stateless(name = "PlanoMonitoramentoBO")
public class PlanoMonitoramentoBO extends BaseBO<PlanoMonitoramento> implements IPlanoMonitoramentoBO {

    private static final String COLETA_NOME_SEQUENCIA = "Coleta.codigo";
    private static final String COLETA_FORMATO_SEQUENCIA = "%s/%s";
    private static final char COLETA_PADDING_SEQUENCIA = '0';
    private static final int COLETA_TAMANHO_SEQUENCIA = 5;
    private static final int CURRENT_YEAR = Calendar.getInstance().get(Calendar.YEAR);

    @EJB PlanoMonitoramentoDAO planoMonitoramentoDAO;

    @EJB IColetaBO coletaBO;

    @EJB IAmostraBO amostraBO;

    @EJB IPontoMonitoramentoBO pontoMonitoramentoBO;

    @EJB ISequenciaBO sequenciaBO;

    @EJB IAnaliseBO analiseBO;

    @EJB IColetaParametroMonitoramentoBO coletaParametroMonitoramentoBO;

    @EJB IParametroMonitoramentoBO parametroMonitoramentoBO;

    @Override
    public List<PlanoMonitoramento> findAll() {
        return planoMonitoramentoDAO.<PlanoMonitoramento> runNamedQuery("PlanoMonitoramento.findAll").getResultList();
    }

    @Override
    public List<PlanoMonitoramento> findAll(Integer startingAt, Integer maxPerPage, String order, String... sort) throws SGIException{
        return planoMonitoramentoDAO.findAll(startingAt, maxPerPage, order, sort);
    }

    /**
     *
     */
    @Override
    public List<Coleta> getColetas(PlanoMonitoramento model) throws SGIException {
        try {
            if (model != null && model.getId() != null) {
                model.getColetas().clear();
                model.getColetas().addAll(dao.<Coleta> runNamedQuery("Coleta.findAllByPlanoMonitoramento")
                        .setParam("planoMonitoramento", model).getResultList());
                return model.getColetas();
            }
            return null;
        } catch (Exception e) {
            throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
        }
    }

    /**
     *
     */
    @Override
    public Coleta getColetaById(Integer id) throws SGIException {
        try {
            return dao.<Coleta> runNamedQuery("Coleta.findById")
                    .setParam("id", id).getSingleResult();
        } catch (Exception e) {
            throw new SGIErrorException(e.getMessage());
        }
    }

    /**
     *
     */
    @Override
    public List<PontoMonitoramento> getPontosMonitoramento(PlanoMonitoramento model) throws SGIException {
        try {
            return dao.<PontoMonitoramento> runNamedQuery("PontoMonitoramento.findAllByPlanoMonitoramentoOrder")
                    .setParam("planoMonitoramento", model).getResultList();
        } catch (Exception e) {
            throw new SGIErrorException(e.getMessage());
        }
    }

    /**
     *
     */
    @Override
    public List<Demanda> getDemandasPontoMonitoramento(PontoMonitoramento pontoMonitoramento) throws SGIException {
        try {
            return dao.<Demanda> runNamedQuery("Demanda.findAllByPontoMonitoramento")
                    .setParam("pontoMonitoramento", pontoMonitoramento).getResultList();
        } catch (Exception e) {
            throw new SGIErrorException(e.getMessage());
        }
    }

    /**
     *
     */
    @Override
    public List<GrupoParametroMonitoramento> getParametrosByColeta(Coleta coleta) throws SGIException {
        try {
            List<GrupoParametroMonitoramento> grupoParametroMonitoramentos = dao.<GrupoParametroMonitoramento> runNamedQuery("GrupoParametroMonitoramento.findAllByColeta")
                    .setParam("coleta", coleta).getResultList();

            List<GrupoParametroMonitoramento> grupoParametros = new ArrayList<GrupoParametroMonitoramento>();
            boolean existeGrupoParametroMonitoramento;

            if (!grupoParametroMonitoramentos.isEmpty()) {

                // Iteração para unificar os Grupos de Parâmetros que possuam o mesmo Parâmetro de Monitoramento e a mesma Matriz.
                for (GrupoParametroMonitoramento grupoParametroMonitoramento : grupoParametroMonitoramentos) {

                    existeGrupoParametroMonitoramento = false;

                    for (GrupoParametroMonitoramento grupoParametroTemp : grupoParametros) {
                        if (grupoParametroTemp.getGrupoParametro().getMatriz().equals(grupoParametroMonitoramento.getGrupoParametro().getMatriz()) &&
                                grupoParametroTemp.getParametroMonitoramento().equals(grupoParametroMonitoramento.getParametroMonitoramento())) {
                            existeGrupoParametroMonitoramento = true;
                        }
                    }

                    if (!existeGrupoParametroMonitoramento) {
                        grupoParametros.add(grupoParametroMonitoramento);
                    }
                }
            }

            return grupoParametros;
        } catch (Exception e) {
            throw new SGIErrorException(e.getMessage());
        }
    }


    @Override
    public List<ColetaParametroMonitoramento> getAmostrasByColeta(Coleta coleta) throws SGIException {
        try {
            List<ColetaParametroMonitoramento> ColetaParametroMonitoramentos = dao.<ColetaParametroMonitoramento> runNamedQuery("ColetaParametroMonitoramento.findAllByColetaPlanoMonitoramento")
                    .setParam("coleta", coleta).setParam("planoMonitoramento", coleta.getPlanoMonitoramento())
                    .getResultList();

            return ColetaParametroMonitoramentos;
        } catch (Exception e) {
            throw new SGIErrorException(e.getMessage());
        }
    }

    @Override
    public List<Amostra> getAllAmostrasByColeta(Coleta coleta) throws SGIException {
        try {
            return dao.<Amostra> runNamedQuery("Amostra.findAllByColeta")
                    .setParam("coleta", coleta).getResultList();
        } catch (Exception e) {
            throw new SGIErrorException(e.getMessage());
        }
    }

    @Override
    public List<ColetaParametroMonitoramento> getAllColetasParametroMonitoramentoByAmostra(Amostra amostra) throws SGIException {
        try {
            return dao.<ColetaParametroMonitoramento> runNamedQuery("ColetaParametroMonitoramento.findAllByAmostra")
                    .setParam("amostra", amostra).getResultList();
        } catch (Exception e) {
            throw new SGIErrorException(e.getMessage());
        }
    }

    @Override
    public List<ColetaParametroMonitoramento> getAllColetasParametroMonitoramentoLaboratorioWithoutAmostraByPlanoMonitoramento(PlanoMonitoramento planoMonitoramento) throws SGIException {
        try {
            return dao.<ColetaParametroMonitoramento> runNamedQuery("ColetaParametroMonitoramento.findAllByPlanoMonitoramentoLaboratorio").
                    setParam("planoMonitoramento", planoMonitoramento).setParam("determinacaoValor", DeterminacaoParametroMonitoramento.LABORATORIO).getResultList();
        } catch (Exception e) {
            throw new SGIErrorException(e.getMessage());
        }
    }

    @Override
    public List<ColetaParametroMonitoramento> getAllColetasParametroMonitoramentoByPlanoMonitoramento(PlanoMonitoramento planoMonitoramento) throws SGIException {
        try {
            return dao.<ColetaParametroMonitoramento> runNamedQuery("ColetaParametroMonitoramento.findAllByPlanoMonitoramento").
                    setParam("planoMonitoramento", planoMonitoramento).getResultList();
        } catch (Exception e) {
            throw new SGIErrorException(e.getMessage());
        }
    }

    @Override
    public List<Coleta> getAllColetasParametroMonitoramentoLaboratorioByPlanoMonitoramento(PlanoMonitoramento planoMonitoramento) throws SGIException {
        try {
            return dao.<Coleta> runNamedQuery("Coleta.findAllParametroLaboratorioByPlanoMonitoramento").
                    setParam("planoMonitoramento", planoMonitoramento).setParam("determinacaoValor", DeterminacaoParametroMonitoramento.LABORATORIO).getResultList();
        } catch (Exception e) {
            throw new SGIErrorException(e.getMessage());
        }
    }

    /**
     *
     */
    @Override
    public List<Demanda> getDemandasPrincipaisByPonto(PontoMonitoramento pontoMonitoramento) throws SGIException {
        try {
            return dao.<Demanda> runNamedQuery("Demanda.findAllDemandaPrincipalByPontoMonitoramento")
                    .setParam("pontoMonitoramento", pontoMonitoramento).getResultList();
        } catch (Exception e) {
            throw new SGIErrorException(e.getMessage());
        }
    }

    /**
     *
     */
    @Override
    public List<Demanda> getDemandasColeta(Coleta coleta) throws SGIException {
        try {
            return dao.<Demanda> runNamedQuery("Demanda.findAllByColeta")
                    .setParam("coleta", coleta).getResultList();
        } catch (Exception e) {
            throw new SGIErrorException(e.getMessage());
        }
    }
    /**
     *
     */
    @Override
    public List<ColetaDemanda> getColetaDemandaByColeta(Coleta coleta) throws SGIException {
        try {
            return dao.<ColetaDemanda> runNamedQuery("ColetaDemanda.findAllByColeta")
                    .setParam("coleta", coleta).getResultList();
        } catch (Exception e) {
            throw new SGIErrorException(e.getMessage());
        }
    }


    /**
     *
     */
    @Override
    public List<ColetaParametroMonitoramento> getParametrosColeta(Coleta coleta) throws SGIException {
        try {
            return dao.<ColetaParametroMonitoramento> runNamedQuery("ColetaParametroMonitoramento.findAllByColeta")
                    .setParam("coleta", coleta).getResultList();
        } catch (Exception e) {
            throw new SGIErrorException(e.getMessage());
        }
    }

    /**
     *
     */
    private void deleteColetas(PlanoMonitoramento model) throws SGIException {
        try {
            amostraBO.deleteAmostrasByPlano(model);
            planoMonitoramentoDAO.deleteColetas(model);
        } catch (Exception e) {
            throw new SGIErrorException(e.getMessage());
        }
        model.getColetas().clear();
    }

    /**
     *
     */
    private void insertColetas(PlanoMonitoramento model, List<Coleta> list) throws SGIException {
        for (Coleta item : list) {
            item.setSituacao(SituacaoColeta.PENDENTE);
            item.setPlanoMonitoramento(model);
            if (!model.getColetas().contains(item)) {
                model.getColetas().add(item);
            }
        }

        if (model.getColetas().isEmpty()) {
            throw new SGIErrorException("É necessário no mínimo um item para esta associação.");
        }
    }

    @Override
    @Audited
    public PlanoMonitoramento save(PlanoMonitoramento model)
            throws SGIException {
        validaPeriodoPlano(model);
        model = super.save(model);
        return model;
    }

    /**
     *  Método para salvar os dados de Coletas do Plano de Monitoramento a partir de Pontos de Monitoramento selecionados.
     */
    @Override
    public PlanoMonitoramento saveColetasPontosMonitoramento(PlanoMonitoramento model,
                                                             List<PontoMonitoramento> pontosSelecionados) throws SGIException {

        try {

            /*
             * Busca por todos os Pontos de Monitoramento associados as coletas do Plano, caso não exista nenhum,
             *    todas as coletas são deletadas para serem criadas coletas associados a Pontos de Monitoramento.
             */
            List<PontoMonitoramento> pontosGravados = getPontosMonitoramento(model);

            if (pontosGravados.isEmpty()) {
                List<Coleta> coletas = getColetas(model);
                for (Coleta coleta : coletas) {
                    deleteDemandas(coleta);
                }
                deleteColetas(model);
            }

            /*
             *  Todos os Pontos que estão associados ao Plano e não estão na lista de Pontos selecionados pelo usuário devem ser excluídos.
             */
            List<PontoMonitoramento> pontosParaRemover = new ArrayList<PontoMonitoramento>();
            pontosParaRemover.addAll(pontosGravados);
            pontosParaRemover.removeAll(pontosSelecionados);

            for (PontoMonitoramento p1 : pontosParaRemover) {
                deleteColetaByPonto(model, p1);
            }

            /*
             *  Todos os Pontos que estão presentes na lista de Pontos de Monitoramento selecionados pelo usário
             *    e que não estão associados ao Plano devem ser salvos.
             */
            List<PontoMonitoramento> pontosParaInserir = new ArrayList<PontoMonitoramento>();
            pontosParaInserir.addAll(pontosSelecionados);
            pontosParaInserir.removeAll(pontosGravados);

            List<Coleta> novasColetas = new ArrayList<Coleta>();
            for (PontoMonitoramento p2 : pontosParaInserir) {
                Coleta coleta = new Coleta(p2);
                novasColetas.add(coleta);
            }

            model = save(model);

            insertColetas(model, novasColetas);

            /*
             * Setar ordenação na lista de coletas pela lista de ponto de monitoramento
             */
            Integer ordem = 1;
            for (PontoMonitoramento p3 : pontosSelecionados) {
                for (Coleta coleta : model.getColetas()) {
                    if (coleta.getPontoMonitoramento().equals(p3)) {
                        coleta.setOrdem(ordem++);
                    }
                }
            }

            return model;
        } catch (SGIException e) {
            throw new SGIErrorException(e.getMessage());
        } catch (Exception e) {
            throw new SGIErrorException(e.getMessage());
        }
    }

    private void deleteColetaByPonto(PlanoMonitoramento model, PontoMonitoramento pontoMonitoramento) {
        try {
            Coleta coleta = dao.<Coleta>runNamedQuery("Coleta.findByPlanoPontoMonitoramento")
                    .setParam("planoMonitoramento", model)
                    .setParam("pontoMonitoramento", pontoMonitoramento)
                    .getSingleResult();

            coleta.getColetaDemandas().addAll(coletaBO.getColetaDemandas(coleta));
            if (!coleta.getColetaDemandas().isEmpty()) {
                coletaBO.deleteColetaDemandas(coleta);
            }
            coleta.getAmostras().addAll(coletaBO.getAmostras(coleta));
            if (!coleta.getAmostras().isEmpty()) {
                coletaBO.deleteAmostras(coleta);
            }
            coleta.getColetaParametroMonitoramentos().addAll(coletaBO.getColetaParametroMonitoramentos(coleta));
            if (!coleta.getColetaParametroMonitoramentos().isEmpty()) {
                coletaBO.deleteColetaParametroMonitoramentos(coleta);
            }

            model.getColetas().remove(coleta);
            dao.delete(coleta);
        } catch(Exception e) {
            logger.error(e);
        }
    }

    /**
     *  Método para salvar os dados de Coletas do Plano de Monitoramento a partir da quantidade de coletas digitada.
     */
    @Override
    public PlanoMonitoramento saveColetasQuantidade(PlanoMonitoramento model,
                                                    int quantidadeColetas) throws SGIException {

        try {
            /*
             * Busca por Pontos de Monitoramento associados a Coletas neste Plano de Monitoramento, caso haja Pontos,
             *   todas as coletas são deletadas para serem criadas novas coletas sem Pontos associados.
             */
            List<PontoMonitoramento> listPontosMonitoramento = getPontosMonitoramento(model);

            if (listPontosMonitoramento.size() > 0) {
                List<Coleta> coletas = getColetas(model);
                for (Coleta coleta : coletas) {
                    deleteDemandas(coleta);
                }
                deleteColetas(model);
            }

            /*
             * Buscas por todas as coletas para analisar se a quantidade de coletas do Plano é maior ou menor que a digitada,
             * 	 se for maior, são excluidas coletas para igualar a quantidade digitada, e caso seja menor, são criadas novas coletas;
             */
            getColetas(model);

            int quantidadeColetasPersistent = model.getColetas().size();

            List<Coleta> coletas = new ArrayList<Coleta>();

            if (quantidadeColetasPersistent < quantidadeColetas) {
                for (int i=0;i < (quantidadeColetas - quantidadeColetasPersistent);i++) {
                    Coleta coleta = new Coleta();
                    coleta.setSituacao(SituacaoColeta.PENDENTE);

                    coletas.add(coleta);
                }

                insertColetas(model, coletas);

            } else if (quantidadeColetasPersistent > quantidadeColetas) {

                for (int i=0;i < (quantidadeColetasPersistent - quantidadeColetas);i++) {
                    planoMonitoramentoDAO.deleteColeta(model, model.getColetas().get(i));
                    coletas.add(model.getColetas().get(i));
                }

                for (Coleta coleta : coletas) {
                    deleteDemandas(coleta);
                }

                model.getColetas().removeAll(coletas);
            }

            model = save(model);

            return model;
        } catch (Exception e) {
            throw new SGIErrorException(e.getMessage());
        }
    }

    @Override
    public PlanoMonitoramento saveDemandasPontosDefinidos(PlanoMonitoramento model, Coleta coleta,
                                                          List<Demanda> demandasSelectedColeta) {

        try {
            List<ColetaDemanda> coletaDemanda = new ArrayList<ColetaDemanda>();

            for (Demanda demandaColeta : demandasSelectedColeta) {
                ColetaDemanda auxColetaDemanda = new ColetaDemanda();

                auxColetaDemanda.setDemanda(demandaColeta);

                coletaDemanda.add(auxColetaDemanda);
            }

            coletaBO.insertColetaDemandas(coleta, coletaDemanda);

            coleta = coletaBO.saveColetaPlano(coleta);

            model = save(model);

            return model;

        } catch (Exception e) {
            throw new SGIErrorException(e.getMessage());
        }
    }

    @Override
    public PlanoMonitoramento saveDemandasPontosNaoDefinidos(PlanoMonitoramento model, Coleta coleta, List<Demanda> demandasPersistentColeta,
                                                             Demanda demanda) {
        try {

            if (!demandasPersistentColeta.contains(demanda)) {
                ColetaDemanda coletaDemanda = new ColetaDemanda();

                List<ColetaDemanda> coletaDemandas = new ArrayList<ColetaDemanda>();

                coletaDemanda.setDemanda(demanda);

                coletaDemandas.add(coletaDemanda);

                coletaBO.insertColetaDemandas(coleta, coletaDemandas);

                coleta = coletaBO.saveColetaPlano(coleta);

                model = save(model);

                return model;
            }

            return null;

        } catch (Exception e) {
            throw new SGIErrorException(e.getMessage());
        }
    }

    @Override
    public PlanoMonitoramento saveParametros(PlanoMonitoramento model, Coleta coleta,
                                             List<ColetaParametroMonitoramento> parametrosParaInserir) {
        try {
            coleta = coletaBO.save(coleta, parametrosParaInserir);

            model = save(model);

            return model;

        } catch (Exception e) {
            throw new SGIErrorException(e.getMessage());
        }
    }

    @Override
    public PlanoMonitoramento removeParametros(PlanoMonitoramento model, Coleta coleta,
                                               List<ColetaParametroMonitoramento> parametrosParaRemover) {
        try {
            List<Amostra> amostraParaRemover = new ArrayList<Amostra>();
            for (ColetaParametroMonitoramento cpm : parametrosParaRemover) {
                Amostra a = cpm.getAmostra();
                if (a != null
                        && !amostraParaRemover.contains(a)) {
                    List<ColetaParametroMonitoramento> listParametros = getAllColetasParametroMonitoramentoByAmostra(a);
                    listParametros.removeAll(parametrosParaRemover);
                    if (listParametros.isEmpty()) {
                        amostraParaRemover.add(a);
                    }
                }
            }
            amostraBO.removeLinkAmostraColetaParametroMonitoramento(parametrosParaRemover);
            for (Amostra a : amostraParaRemover) {
                amostraBO.delete(a);
            }

            model = save(model);

            return model;

        } catch (Exception e) {
            throw new SGIErrorException(e.getMessage());
        }
    }

    private void validaPeriodoPlano(PlanoMonitoramento model) {
        boolean achou;
        int i;

        if (model.getDataTermino().before(model.getDataInicio())) {
            throw new SGIErrorException("A data de término do Plano de Monitoramento deve ser maior ou igual a data de início.");
        }

        List<PlanoMonitoramento> planoMonitoramento = planoMonitoramentoDAO.<PlanoMonitoramento> runNamedQuery("PlanoMonitoramento.findAllByNome")
                .setParam("nome", model.getNome())
                .getResultList();

        achou = false;
        i = 0;
        while(achou == false && i < planoMonitoramento.size()){
            PlanoMonitoramento plano = planoMonitoramento.get(i);
            if(!model.getDataInicio().before(plano.getDataInicio()) && model.getDataInicio().before(plano.getDataTermino()) && !plano.getId().equals(model.getId())){
                achou = true;
            } else if(model.getDataTermino().after(plano.getDataInicio()) && !model.getDataTermino().after(plano.getDataTermino()) && !plano.getId().equals(model.getId())){
                achou = true;
            } else{
                i++;
            }
        }

        if (achou == true) {
            throw new SGIErrorException("Já existe um Plano de Monitoramento cadastrado com este nome e com este período de planejamento.");
        }
    }

    private PlanoMonitoramento resetCopiaPlanoMonitoramento(PlanoMonitoramento bean) {
        super.resetAttrBean(bean, "id", "dataInicio", "dataTermino");
        bean.setSituacao(SituacaoPlanoMonitoramento.INCOMPLETO);
        return bean;
    }

    private Coleta resetCopiaColeta(Coleta bean) {
        bean.setId(null);
        super.resetAttrBean(bean, "id", "dataHoraRealizacao",
                "dataHoraRegistro", "numero", "chuvaMomento", "chuva24h",
                "equipamentosUtilizados", "observacoes", "justificativa",
                "fichaDigitalizada", "condicaoMargemDireita",
                "condicaoMargemEsquerda", "responsavelColeta",
                "tecnicoRegistro", "unidadeColetora", "volumeAgua");
        bean.getAmostras().clear();
        bean.getColetaImagems().clear();
        bean.getColetaTecnicos().clear();
        bean.setSituacao(SituacaoColeta.PENDENTE);
        return bean;
    }

    private ColetaDemanda resetCopiaColetaDemanda(ColetaDemanda bean) {
        super.resetAttrBean(bean, "id");
        return bean;
    }

    private ColetaParametroMonitoramento resetCopiaColetaParametroMonitoramento(ColetaParametroMonitoramento bean) {
        super.resetAttrBean(bean, "id", "valor", "justificativa", "resultado", "situacao", "valorReferencia");
        bean.getVariavelColetaParametros().clear();
        return bean;
    }

    private Amostra resetCopiaAmostra(Amostra bean) {
        super.resetAttrBean(bean, "id", "numero", "quantidadeReplicasRecebidas", "justificativa", "coleta");
        bean.setSituacao(SituacaoAmostra.PENDENTE);
        return bean;
    }

    @Override
    public PlanoMonitoramento copyPlanoMonitoramento(PlanoMonitoramento planoMonitoramento) throws SGIException {
        try {
            if (planoMonitoramento != null) {
                Integer quantidadeColetasPlano = dao.<Coleta> runNamedQuery("Coleta.findAllByPlanoMonitoramento")
                        .setParam("planoMonitoramento", planoMonitoramento).getResultList().size();
                PlanoMonitoramento newPlanoMonitoramento = new PlanoMonitoramento();
                newPlanoMonitoramento = (PlanoMonitoramento) BeanUtils.cloneBean(planoMonitoramento);
                newPlanoMonitoramento = resetCopiaPlanoMonitoramento(newPlanoMonitoramento);

                for (Coleta coleta : newPlanoMonitoramento.getColetas()) {
                    coleta = resetCopiaColeta(coleta);
                    if (getPontosMonitoramento(planoMonitoramento).size() > 0
                            && getPontosMonitoramento(planoMonitoramento).size() != quantidadeColetasPlano) {
                        coleta.setPontoMonitoramento(null);
                    }
                    coleta.setPlanoMonitoramento(newPlanoMonitoramento);
                    for (ColetaDemanda coletaDemanda : coleta.getColetaDemandas()) {
                        coletaDemanda = resetCopiaColetaDemanda(coletaDemanda);
                    }

                    for (ColetaParametroMonitoramento coletaParametroMonitoramento : coleta.getColetaParametroMonitoramentos()) {
                        coletaParametroMonitoramento = resetCopiaColetaParametroMonitoramento(coletaParametroMonitoramento);
                        Amostra amostra = coletaParametroMonitoramento.getAmostra();
                        if (amostra != null) {
                            amostra = resetCopiaAmostra(amostra);
                            amostra.setColeta(coleta);
                            coleta.getAmostras().add(amostra);
                        }
                    }
                }

                planoMonitoramentoDAO.saveDuplicate(newPlanoMonitoramento);
                return newPlanoMonitoramento;
            }
        } catch (Exception e) {
            e.printStackTrace();
            throw new SGIErrorException("Não foi possível copiar este plano de monitoramento.");
        }
        return null;
    }

    /**
     * Método utilizado para deletar todas as informações de uma coleta a partir de demanda.
     */
    @Override
    public void deleteDemandas(Coleta model) {
        coletaBO.deleteColetaDemandas(model);
    }

    /**
     * Método utilizado para deletar todas as informações de uma coleta a partir de parametros.
     */
    @Override
    public void deleteParametros(Coleta model,List<ColetaParametroMonitoramento> coletaParametroMonitoramento) {

        for (ColetaParametroMonitoramento cp : coletaParametroMonitoramento) {
            coletaParametroMonitoramentoBO.delete(cp);
        }
        deleteAmostras(coletaParametroMonitoramento);

    }

    private void deleteAmostras(List<ColetaParametroMonitoramento> coletaParametroMonitoramento) {
        List<Amostra> paraRemocaoAmostra = new ArrayList<>();

        for (ColetaParametroMonitoramento cpm : coletaParametroMonitoramento) {
            Amostra a = cpm.getAmostra();
            if (a != null) {
                List<ColetaParametroMonitoramento> paramAmostra = a.getColetaParametroMonitoramento();
                paramAmostra.removeAll(coletaParametroMonitoramento);
                if(paramAmostra.isEmpty()){
                    paraRemocaoAmostra.add(a);
                }
            }
        }
        for (Amostra amostra : paraRemocaoAmostra) {
            amostraBO.delete(amostra);
        }
    }

    @Override
    public void validateAutorizar(PlanoMonitoramento planoMonitoramento) {
        // somente autorizar caso a situacao atual seja Planejado
        if (!planoMonitoramento.getSituacao().equals(SituacaoPlanoMonitoramento.PLANEJADO)) {
            throw new SGIErrorException("Não é possível autorizar um Plano de Monitoramento com situação diferente de Planejado.");
        }



        Date date = new Date();
        Calendar cal = Calendar.getInstance();
        cal.setTime(date);
        cal.set(Calendar.HOUR_OF_DAY, 0);
        cal.set(Calendar.MINUTE, 0);
        cal.set(Calendar.SECOND, 0);
        cal.set(Calendar.MILLISECOND, 0);

        Date hoje = cal.getTime();

        // nao autorizar caso a data de inicio seja apos a data atual
        if (hoje.after(planoMonitoramento.getDataInicio())) {
            throw new SGIErrorException("Não é possível autorizar um Plano de Monitoramento cuja Data de início já esteja expirada.");
        }
    }

    @Override
    public void validateImprimirColetas(PlanoMonitoramento planoMonitoramento) {
        if (!planoMonitoramento.getSituacao().equals(SituacaoPlanoMonitoramento.AUTORIZADO)) {
            throw new SGIErrorException("A impressão de Fichas de Coleta só é permitiro para Planos de Monitoramento com situação Autorizado.");
        }

        // soh cancelar plano se todas as coletas tiverem com situacao pendente
        List<Coleta> coletas = getColetas(planoMonitoramento);
        boolean valido = true;

        for (Coleta c : coletas) {
            if (!c.getSituacao().equals(SituacaoColeta.PENDENTE)) {
                valido = false;
            }
            if (!valido) break;
        }

        if (!valido)
            throw new SGIErrorException("Não é possível a impressão de Fichas de Coleta pois nem todas as Coletas do Plano de Monitoramento estão com situação Pendente.");
    }

    @Override
    public void validateImprimirEtiquetas(PlanoMonitoramento planoMonitoramento) {
        if (!planoMonitoramento.getSituacao().equals(SituacaoPlanoMonitoramento.AUTORIZADO)) {
            throw new SGIErrorException("A impressão de Etiquetas de Amostra só é permitida para Planos de Monitoramento com situação Autorizado.");
        }

        if (amostraBO.getAllByPlanoMonitoramento(planoMonitoramento).isEmpty()) {
            throw new SGIErrorException("Nenhuma Coleta deste Plano de Monitoramento possui Amostras configuradas.");
        }

        List<Coleta> coletas = getColetas(planoMonitoramento);
        boolean valido = true;

        for (Coleta c : coletas) {
            if (!c.getSituacao().equals(SituacaoColeta.PENDENTE)) {
                valido = false;
            }
            if (!valido) break;
        }

        if (!valido)
            throw new SGIErrorException("Não é possível imprimir as Etiquetas de Amostra pois nem todas as Coletas do Plano de Monitoramento estão com situação Pendente.");
    }

    @Override
    public void validateCancelar(PlanoMonitoramento planoMonitoramento) {

        if (planoMonitoramento.getSituacao().equals(SituacaoPlanoMonitoramento.INCOMPLETO)) {
            throw new SGIErrorException("Não é possível cancelar um Plano de Monitoramento com situação Incompleto.");
        }

        // soh cancelar plano se todas as coletas tiverem com situacao pendente
        List<Coleta> coletas = getColetas(planoMonitoramento);
        boolean valido = true;

        for (Coleta c : coletas) {
            if (!c.getSituacao().equals(SituacaoColeta.PENDENTE)) {
                valido = false;
            }
            if (!valido) break;
        }

        if (!valido)
            throw new SGIErrorException("Não é possível cancelar um Plano de Monitoramento pois nem todas as suas coletas estão com situação Pendente.");

    }

    @Override
    public PlanoMonitoramento autorizar(PlanoMonitoramento planoMonitoramento, PessoaFisica tecnico) throws SGIException {
        try {
            if (planoMonitoramento != null) {
                validateAutorizar(planoMonitoramento);

                planoMonitoramento.setSituacao(SituacaoPlanoMonitoramento.AUTORIZADO);
                planoMonitoramento.setTecnicoAutorizacao(tecnico);
                planoMonitoramento = save(planoMonitoramento);

                // numerar todas as coletas
                Sequencia sequencia = sequenciaBO.getInstance(
                        COLETA_NOME_SEQUENCIA, String.valueOf(CURRENT_YEAR), COLETA_PADDING_SEQUENCIA, COLETA_TAMANHO_SEQUENCIA);

                for (Coleta coleta : planoMonitoramento.getColetas()) {
                    if (coleta.getNumero() == null) {
                        coleta.setNumero(String.format(COLETA_FORMATO_SEQUENCIA,	CURRENT_YEAR, sequenciaBO.getNext(sequencia)));
                        dao.update(coleta);
                    }

                    // numerar todas as amostras da coleta
                    List<Amostra> amostrasDaColeta = coletaBO.getAmostras(coleta);

                    int i = 1;
                    for(Amostra amostra : amostrasDaColeta) {
                        if (amostra.getNumero() == null) {
                            amostra.setNumero(coleta.getNumero()+ "."+i);
                            dao.update(amostra);
                        }
                        i++;
                    }

                    // criar as analises da coleta
                    List<ColetaParametroMonitoramento> parametrosDaColeta = coletaBO.getColetaParametroMonitoramentosHasAmostra(coleta);

                    for(ColetaParametroMonitoramento coletaParametro : parametrosDaColeta) {
                        Analise analise = new Analise();

                        // data hora inicio a mesma da data termino do plano de monitoramento as 7:30
                        Calendar cal = Calendar.getInstance();
                        cal.setTime(planoMonitoramento.getDataTermino());
                        cal.set(Calendar.HOUR_OF_DAY, 7);
                        cal.set(Calendar.MINUTE, 30);
                        cal.set(Calendar.SECOND, 0);
                        cal.set(Calendar.MILLISECOND, 0);

                        Date dataHoraInicio = cal.getTime();

                        analise.setDataPrevista(dataHoraInicio);
                        analise.setColetaParametroMonitoramento(coletaParametro);
                        analise.setSituacao(SituacaoAnalise.PREVISTA);

                        analiseBO.save(analise);

                    }

                    List<ColetaParametroMonitoramento> coletaParametroMonitoramentosCampo = coletaBO.getColetaParametroMonitoramentosCampo(coleta);

                    for (ColetaParametroMonitoramento coletaParametroMonitoramento : coletaParametroMonitoramentosCampo) {
                        List<VariavelAnaliseParametroMonitoramento> variaveisParametroMonitoramento = parametroMonitoramentoBO.getVariavelAnaliseParametroMonitoramentos(coletaParametroMonitoramento.getParametroMonitoramento());

                        for (VariavelAnaliseParametroMonitoramento variavelAnaliseParametroMonitoramento : variaveisParametroMonitoramento) {
                            VariavelColetaParametro variavelColetaParametro = new VariavelColetaParametro();
                            variavelColetaParametro.setNomeVariavel(variavelAnaliseParametroMonitoramento.getNome());
                            variavelColetaParametro.setColetaParametroMonitoramento(coletaParametroMonitoramento);
                            variavelColetaParametro.setOrdemVariavel(variavelAnaliseParametroMonitoramento.getOrdem());
                            coletaParametroMonitoramento.getVariavelColetaParametros().add(variavelColetaParametro);
                            dao.insert(variavelColetaParametro);
                        }
                    }
                }

                return planoMonitoramento;
            }

        } catch (SGIException e) {
            throw new SGIErrorException(e.getMessage());
        }
        return null;
    }

    @Override
    public PlanoMonitoramento cancelar(PlanoMonitoramento planoMonitoramento) throws SGIException {
        try {
            if (planoMonitoramento != null) {
                planoMonitoramento.setSituacao(SituacaoPlanoMonitoramento.CANCELADO);
                planoMonitoramento = save(planoMonitoramento);

                List<Coleta> coletas = getColetas(planoMonitoramento);

                for (Coleta c : coletas) {
                    // cancelando coletas
                    c.setSituacao(SituacaoColeta.CANCELADA);
                    dao.update(c);

                    List<Amostra> amostras = coletaBO.getAmostras(c);

                    for (Amostra a : amostras) {
                        // cancelando amostras
                        a.setSituacao(SituacaoAmostra.CANCELADA);
                        dao.update(a);


                        List<ColetaParametroMonitoramento> coletaParametros = getAllColetasParametroMonitoramentoByAmostra(a);

                        for (ColetaParametroMonitoramento cpm : coletaParametros) {

                            List<Analise> analises = analiseBO.getAnalisesByColetaParametroMonitoramento(cpm);

                            for(Analise an : analises) {
                                // cancelando analises
                                an.setSituacao(SituacaoAnalise.CANCELADA);
                                dao.update(an);
                            }

                        }

                    }
                }
            }
        } catch(SGIException e) {
            throw new SGIErrorException(e.getMessage());
        }
        return planoMonitoramento;

    }

    @Override
    public List<ColetaParametroMonitoramento> getAllColetaParametroMonitoramentoByColeta(Coleta coleta) throws SGIException {
        try {
            return dao.<ColetaParametroMonitoramento> runNamedQuery("ColetaParametroMonitoramento.findAllByColeta")
                    .setParam("coleta", coleta).getResultList();
        } catch (Exception e) {
            throw new SGIErrorException(e.getMessage());
        }
    }

    @Override
    public List<ColetaParametroMonitoramento> getAllColetaParametroMonitoramentoByPlanoMonitoramento(
            PlanoMonitoramento planoMonitoramento) throws SGIException {
        try {
            return dao.<ColetaParametroMonitoramento> runNamedQuery("ColetaParametroMonitoramento.findAllByPlanoMonitoramento")
                    .setParam("planoMonitoramento", planoMonitoramento).getResultList();
        } catch (Exception e) {
            throw new SGIErrorException(e.getMessage());
        }
    }

    @Override
    public List<ColetaParametroMonitoramento> getAllColetaParametroMonitoramentoByColetaPlanoMonitoramento(
            Coleta coleta) throws SGIException {
        try {
            return dao.<ColetaParametroMonitoramento> runNamedQuery("ColetaParametroMonitoramento.findAllByPlanoMonitoramento")
                    .setParam("planoMonitoramento", coleta.getPlanoMonitoramento()).setParam("coleta", coleta).getResultList();
        } catch (Exception e) {
            throw new SGIErrorException(e.getMessage());
        }
    }

    @Override
    public List<ColetaParametroMonitoramento> getAllColetaParametroMonitoramentoByColetaParametroLaboratorio(Coleta coleta) throws SGIException {
        try {
            return dao.<ColetaParametroMonitoramento> runNamedQuery("ColetaParametroMonitoramento.findAllByColetaParametroLaboratorio")
                    .setParam("coleta", coleta).setParam("determinacaoValor", DeterminacaoParametroMonitoramento.LABORATORIO).getResultList();
        } catch (Exception e) {
            throw new SGIErrorException(e.getMessage());
        }
    }

    @Override
    public List<PlanoMonitoramento> findFiltered(Class<PlanoMonitoramento> clazz, Integer startingAt, Integer maxPerPage, Map<String, Object> filters, String order, String... orderBy) throws ClassNotFoundException {
        List<PontoMonitoramento> listPontosGeorreferenciados = new ArrayList<PontoMonitoramento>();
        if (filters.containsKey("corpoDagua") && filters.get("corpoDagua") != null) {
            listPontosGeorreferenciados = pontoMonitoramentoBO.findAllByCorpoDaguaGeometry((CorpoDagua) filters.get("corpoDagua"));
        }

        String sql = "Select obj from PlanoMonitoramento obj Where 1=1";
        sql += getSqlFiltered(filters, listPontosGeorreferenciados);

        if (orderBy.length > 0) {
            sql += " Order By";

            for (int i = 0; i < orderBy.length; i++) {
                sql += " obj." + orderBy[i] + " " + order;
                if (i < orderBy.length-1) {
                    sql += ",";
                }
            }
        } else {
            sql += " ORDER BY obj.nome ASC, obj.dataInicio DESC";
        }

        TypedQuery<PlanoMonitoramento> query = dao.createQuery(sql, PlanoMonitoramento.class, new DefaultPaging(startingAt, maxPerPage));

        setParameterFiltered(filters, listPontosGeorreferenciados, query);

        return query.getResultList();
    }

    @Override
    public Long getRowCountFiltered(Map<String, Object> filters, Class<PlanoMonitoramento> clazz) throws ClassNotFoundException {
        try {
            List<PontoMonitoramento> listPontosGeorreferenciados = new ArrayList<PontoMonitoramento>();
            if (filters.containsKey("corpoDagua") && filters.get("corpoDagua") != null) {
                listPontosGeorreferenciados = pontoMonitoramentoBO.findAllByCorpoDaguaGeometry((CorpoDagua) filters.get("corpoDagua"));
            }

            String sql = "Select count(obj) from PlanoMonitoramento obj Where 1=1 ";
            sql += getSqlFiltered(filters, listPontosGeorreferenciados);

            Query query = dao.createQuery(sql);

            setParameterFiltered(filters, listPontosGeorreferenciados, query);

            return (Long) query.getSingleResult();
        } catch (SGIException e) {
            logger.error(e);
        }
        return null;
    }

    @SuppressWarnings("unchecked")
    private String getSqlFiltered(Map<String, Object> filters, List<PontoMonitoramento> listPontosGeorreferenciados) {
        String sql = "";
        for (Map.Entry<String, Object> filter : filters.entrySet()) {
            if (filter.getValue() != null && filter.getValue() != "") {
                if (filter.getKey().toString().equals("nome")) {
                    sql += " AND obj.nome like :nome";
                } else if (filter.getKey().toString().equals("demanda")) {
                    sql += " AND EXISTS (SELECT cd.demanda.id FROM ColetaDemanda cd, Coleta c, Demanda d WHERE c.planoMonitoramento.id = obj.id AND c.id = cd.coleta.id AND d.id = cd.demanda.id AND d = :demanda)";
                } else if (filter.getKey().toString().equals("municipio")) {
                    sql += " AND EXISTS (SELECT c.pontoMonitoramento.id FROM Coleta c, Municipio m WHERE c.planoMonitoramento.id = obj.id AND m.id = c.pontoMonitoramento.municipioLocalizacaoPonto.id AND m = :municipio)";
                } else if (filter.getKey().toString().equals("dataInicio1") && filters.get("dataInicio2") != null) {
                    sql += " AND obj.dataInicio BETWEEN :dataInicio1 AND :dataInicio2";
                } else if (filter.getKey().toString().equals("dataInicio1") && filters.get("dataInicio2") == null) {
                    sql += " AND obj.dataInicio >= :dataInicio1";
                } else if (filter.getKey().toString().equals("dataInicio2") && filters.get("dataInicio1") == null) {
                    sql += " AND obj.dataInicio <= :dataInicio2";
                } else if (filter.getKey().toString().equals("situacao")) {
                    sql += " AND obj.situacao = :situacao";
                } else if (filter.getKey().toString().equals("pontoMonitoramentos")) {
                    List<PontoMonitoramento> pontoMonitoramentos = (List<PontoMonitoramento>) filter.getValue();
                    sql += " AND EXISTS (SELECT c.pontoMonitoramento.id FROM Coleta c WHERE c.planoMonitoramento = obj AND c.pontoMonitoramento IN :pontoMonitoramentos)";
                } else if (filter.getKey().toString().equals("corpoDagua")) {
                    if(listPontosGeorreferenciados != null){
                        for(int i = 0; i < listPontosGeorreferenciados.size(); i++){
                            sql += " AND EXISTS (SELECT c" + i + ".pontoMonitoramento.id FROM Coleta c" + i + " WHERE c" + i + ".planoMonitoramento = obj AND c" + i + ".pontoMonitoramento = :pontoMonitoramentoGeo" + i + ")";
                        }
                    }
                }
            }
        }
        return sql;
    }

    @SuppressWarnings("unchecked")
    private void setParameterFiltered(Map<String, Object> filters, List<PontoMonitoramento> listPontosGeorreferenciados, Query query) {
        for (Map.Entry<String, Object> filter : filters.entrySet()) {
            if (filter.getValue() != null) {
                if (filter.getKey().toString().equals("nome")) {
                    query.setParameter("nome", "%"+filter.getValue()+"%");
                } else if(filter.getKey().toString().equals("pontoMonitoramentos")){
                    List<PontoMonitoramento> pontoMonitoramentos = (List<PontoMonitoramento>) filter.getValue();
                    query.setParameter("pontoMonitoramentos", pontoMonitoramentos);
                } else if(filter.getKey().toString().equals("corpoDagua")){
                    if(listPontosGeorreferenciados != null){
                        for(int i = 0; i < listPontosGeorreferenciados.size(); i++){
                            query.setParameter("pontoMonitoramentoGeo" + i, listPontosGeorreferenciados.get(i));
                        }
                    }
                } else {
                    query.setParameter(filter.getKey().toString().replace(".", ""), filter.getValue());
                }
            }
        }
    }

    @Override
    public JasperPrint imprimirPontoMonitoramentoByPlanoMonitoramento(String caminhoRelatorio, PlanoMonitoramento planoMonitoramento, Connection conn)
            throws SGIException, JRException {
        Map<String,Object> params = new HashMap<String,Object>();
        if (planoMonitoramento != null) {
            try {
                params.put("id", planoMonitoramento.getId());

                return JasperFillManager.fillReport(caminhoRelatorio + "/" + "qualihidro_ImpressaoPontoMonitoramentoPlanoMonitoramento.jasper", params, conn);
            } catch (Exception e) {
                e.printStackTrace();
                throw new SGIErrorException("Não foi possível imprimir a relatório de ponto(s) de monitoramento.");
            }
        } else {
            throw new SGIException("Plano de monitoramento obritatória.", Level.ERROR);
        }
    }

    @Override
    public JasperPrint imprimirEtiquetasAmostraByPlanoMonitoramento(String caminhoRelatorio, PlanoMonitoramento planoMonitoramento, String unidadeColetadora, Connection conn)
            throws SGIException, JRException {
        Map<String,Object> params = new HashMap<String,Object>();
        if (planoMonitoramento != null) {
            try {
                params.put("planoMonitoramentoId", planoMonitoramento.getId());
                params.put("unidadeColetadora", unidadeColetadora);

                return JasperFillManager.fillReport(caminhoRelatorio + "/" + "etiqueta_de_amostra.jasper", params, conn);
            } catch (Exception e) {
                e.printStackTrace();
                throw new SGIErrorException("Não foi possível imprimir a relatório de ponto(s) de monitoramento.");
            }
        } else {
            throw new SGIException("Plano de monitoramento obritatória.", Level.ERROR);
        }
    }

    @Override
    public void validateExcluir(PlanoMonitoramento planoMonitoramento) {
        if (!planoMonitoramento.getSituacao().equals(SituacaoPlanoMonitoramento.INCOMPLETO)) {
            throw new SGIErrorException("Somente podem ser excluídos os Planos de Monitoramento com situação Incompleto.");
        }
    }

    @Override
    public void gerarFichaColetas(PlanoMonitoramento model, PessoaFisica tecnicoPrincipal,
                                  List<ColetaTecnico> coletaTecnicos, PessoaFisica responsavelColeta, Pessoa unidadeColetora) throws SGIException {
        List<Coleta> coletas = getColetas(model);

        if (tecnicoPrincipal != null) {
            // o tecnico principal deve estar vinculado a todas as coletas
            for (Coleta coleta : coletas) {
                // deleta todas as coletasTecnico
                coletaBO.deleteColetaTecnicos(coleta);
                coleta.setResponsavelColeta(null);
                coleta.setUnidadeColetora(null);
                coleta = dao.update(coleta);

                // cria objeto ColetaTecnico com o tecnico principal para todas as coletas
                ColetaTecnico ct = new ColetaTecnico();
                ct.setColeta(coleta);
                ct.setTecnico(tecnicoPrincipal);

                if (!coleta.getColetaTecnicos().contains(ct)) {
                    coleta.getColetaTecnicos().add(ct);

                    coletaBO.saveColetaPlano(coleta);
                }
            }

            // persistindo os outros tecnicos, o objeto vem pronto do mb
            for(ColetaTecnico ct: coletaTecnicos) {
                Coleta coleta = ct.getColeta();
                if (!coleta.getColetaTecnicos().contains(ct)) {
                    coleta.getColetaTecnicos().add(ct);

                    coletaBO.saveColetaPlano(coleta);
                }
            }
        }

        // caso for terceiros, associar a informaca em cada coleta, nao na coletatecnicos
        if (responsavelColeta != null && unidadeColetora != null) {
            for (Coleta c : coletas) {
                // deleta todas as coletasTecnico
                coletaBO.deleteColetaTecnicos(c);

                c.setResponsavelColeta(responsavelColeta);
                c.setUnidadeColetora(unidadeColetora);

                dao.update(c);
            }
        }
    }

    @Override
    public JasperPrint imprimirFichaColeta(String caminhoRelatorio, PlanoMonitoramento planoMonitoramento,
                                           String unidadeColetadora, String coordenador, String telefone, Connection conn)
            throws SGIException, JRException {
        Map<String,Object> params = new HashMap<String,Object>();
        if (planoMonitoramento != null) {
            try {
                params.put("id", planoMonitoramento.getId());
                params.put("unidadeColetadora", unidadeColetadora);
                params.put("coordenador", coordenador);
                params.put("telefone", telefone);

                return JasperFillManager.fillReport(caminhoRelatorio + "/" + "ficha_de_coleta.jasper", params, conn);
            } catch (Exception e) {
                e.printStackTrace();
                throw new SGIErrorException("Não foi possível imprimir as fichas de coleta.");
            }
        } else {
            throw new SGIException("Plano de monitoramento obritatório.", Level.ERROR);
        }
    }

    @Override
    public void savePontosNaoDefinidos(Coleta coletaDefault, List<Coleta> coletas) throws SGIException {
        try {
            for (Coleta coleta : coletas) {
                List<Amostra> listAmostras = getAllAmostrasByColeta(coletaDefault);
                int ordemColeta = 0;
                for(Amostra amostra : listAmostras){
                    Amostra newAmostra = amostraBO.copy(amostra);
                    PropertyUtils.setProperty(newAmostra, "coleta", coleta);
                    PropertyUtils.setProperty(newAmostra, "ordem", ordemColeta);
                    newAmostra = amostraBO.saveSemSetarOrdem(newAmostra);

                    for (ColetaParametroMonitoramento cpm : coletaParametroMonitoramentoBO.findAllByAmostra(amostra)) {
                        ColetaParametroMonitoramento newColetaParametroMonitoramento = coletaParametroMonitoramentoBO.copy(cpm);
                        PropertyUtils.setProperty(newColetaParametroMonitoramento, "coleta", coleta);
                        PropertyUtils.setProperty(newColetaParametroMonitoramento, "amostra", newAmostra);
                        newAmostra.getColetaParametroMonitoramento().add(newColetaParametroMonitoramento);
                    }
                    ordemColeta++;
                }
            }

        } catch (Exception e) {
            throw new SGIErrorException(e.getMessage());
        }
    }

    @Override
    public List<Coleta> getColetasParaReplicacaoAmostra(Amostra amostra,
                                                        List<Coleta> coletasPlanoMonitoramentoLaboratorio)
            throws SGIException {
        try {
            Iterator<Coleta> coletaIterator = coletasPlanoMonitoramentoLaboratorio.iterator();
            List<Coleta> coletas = new ArrayList<>();
            while(coletaIterator.hasNext()){
                List<ColetaParametroMonitoramento> coletaParametroMonitoramentoAmostra = getAllColetasParametroMonitoramentoByAmostra(amostra);
                Coleta coleta = coletaIterator.next();
                if(!coleta.equals(amostra.getColeta())){
                    List<ColetaParametroMonitoramento> listColetaParametros = getAllByColetaAndMatrizAndDeterminacaoParametro(coleta, amostra.getMatriz(), EnumSet. <DeterminacaoParametroMonitoramento> of(DeterminacaoParametroMonitoramento.LABORATORIO));

                    List<ParametroMonitoramento> listParametroMonitoramento = new ArrayList<>();
                    for(ColetaParametroMonitoramento cpm:listColetaParametros){
                        listParametroMonitoramento.add(cpm.getParametroMonitoramento());
                    }

                    int numParametrosDaAmostra = coletaParametroMonitoramentoAmostra.size();
                    if(numParametrosDaAmostra <= listColetaParametros.size()){
                        Iterator<ColetaParametroMonitoramento> iterator = coletaParametroMonitoramentoAmostra.iterator();
                        while(iterator.hasNext()){
                            if(listParametroMonitoramento.contains(iterator.next().getParametroMonitoramento())){
                                iterator.remove();
                            }
                        }

                        if(coletaParametroMonitoramentoAmostra.isEmpty() && !listParametroMonitoramento.isEmpty()){
                            coletas.add(coleta);
                        }
                    }
                }
            }
            return coletas;
        } catch (SGIException e) {
            throw e;
        }

    }

    @Override
    public void replicarAmostra(Coleta[] coletasParaReplicacaoAmostraSelected,
                                Amostra amostra) throws SGIException {
        try {
            if(coletasParaReplicacaoAmostraSelected != null && coletasParaReplicacaoAmostraSelected.length > 0){
                for(Coleta coleta: coletasParaReplicacaoAmostraSelected){
                    Amostra newAmostra = amostraBO.save(amostraBO.copy(amostra));
                    newAmostra.setColeta(coleta);
                    List<ColetaParametroMonitoramento> parametrosDaAmostra = getAllColetasParametroMonitoramentoByAmostra(amostra);
                    List<ColetaParametroMonitoramento> parametrosDaColeta = getAllByColetaAndMatrizAndDeterminacaoParametro(coleta, amostra.getMatriz(),  EnumSet. <DeterminacaoParametroMonitoramento> of(DeterminacaoParametroMonitoramento.LABORATORIO));
                    List<ColetaParametroMonitoramento> parametrosDaReplica = new ArrayList<ColetaParametroMonitoramento>();
                    Iterator<ColetaParametroMonitoramento> iterator = parametrosDaAmostra.iterator();
                    while(iterator.hasNext()){
                        ColetaParametroMonitoramento cpmAmostra = iterator.next();
                        for (ColetaParametroMonitoramento cpm : parametrosDaColeta) {
                            if (cpm.getParametroMonitoramento().equals(cpmAmostra.getParametroMonitoramento())) {
                                parametrosDaReplica.add(cpm);
                            }
                        }
                    }
                    if(!parametrosDaReplica.isEmpty()){
                        amostraBO.linkAmostraColetaParametroMonitoramento(newAmostra, parametrosDaReplica);
                    }
                }
            }
        } catch (Exception e) {
            logger.debug(e);
            e.printStackTrace();
            throw new SGIException(e.getMessage(), Level.ERROR);
        }
    }

    @Override
    public List<ColetaParametroMonitoramento> getAllByColetaAndMatrizAndDeterminacaoParametro(
            Coleta coleta, Matriz matriz, EnumSet<DeterminacaoParametroMonitoramento> determinacaoValor) throws SGIException {
        try {
            return dao.<ColetaParametroMonitoramento> runNamedQuery("ColetaParametroMonitoramento.findAllByColetaAndMatrizAndDeterminacaoParametro")
                    .setParam("coleta", coleta)
                    .setParam("matriz", matriz)
                    .setParam("determinacaoValor", determinacaoValor)
                    .getResultList();
        } catch (Exception e) {
            throw new SGIErrorException(e.getMessage());
        }
    }

    @Override
    public List<PlanoMonitoramento> getallByAnalisePrevistaAndParametroMonitoramento(ParametroMonitoramento parametroMonitoramento){
        try {
            return dao.<PlanoMonitoramento> runNamedQuery("PlanoMonitoramento.findAllByAnalisePrevistaAndParametroMonitoramento")
                    .setParam("parametroMonitoramento", parametroMonitoramento)
                    .getResultList();
        } catch (Exception e) {
            throw new SGIErrorException(e.getMessage());
        }
    }
}
			