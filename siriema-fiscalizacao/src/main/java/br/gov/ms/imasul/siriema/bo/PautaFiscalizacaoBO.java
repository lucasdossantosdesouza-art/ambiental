package br.gov.ms.imasul.siriema.bo;

import br.gov.ms.imasul.siriema.annotation.PessoaLoggedIn;
import br.gov.ms.imasul.siriema.domain.SituacaoPauta;
import br.gov.ms.imasul.siriema.entity.*;
import br.gov.ms.sgi.crud.annotation.Audited;
import br.gov.ms.sgi.crud.bo.BaseBO;
import br.gov.ms.sgi.crud.dao.query.BaseQuery;
import br.gov.ms.sgi.crud.dao.query.QueryPaging;
import br.gov.ms.sgi.crud.exception.SGIErrorException;
import br.gov.ms.sgi.crud.exception.SGIException;
import org.joda.time.LocalDate;

import javax.ejb.EJB;
import javax.ejb.Local;
import javax.ejb.Stateless;
import javax.enterprise.inject.Default;
import javax.inject.Inject;
import javax.validation.ConstraintViolation;
import javax.validation.ConstraintViolationException;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Map;


@Default
@Stateless(name = "PautaFiscalizacaoBO")
@Local(IPautaFiscalizacaoBO.class)
public class PautaFiscalizacaoBO extends BaseBO<PautaFiscalizacao> implements IPautaFiscalizacaoBO {

    @Inject
    @PessoaLoggedIn
    private IPessoa pessoaLoggedIn;

    @EJB private ISequenciaBO sequenciaBO;
    @Inject private IPautaFiscalizacaoItemBO itemBO;
    @Inject private IPautaFiscalizacaoItemCarBO itemCarBO;
    @Inject private IPautaFiscalizacaoItemLicencaBO itemLicencaBO;
    @Inject private IPautaFiscalizacaoItemDeclaracaoDeUsoBO itemCeurhBO;
    @Inject private IPautaFiscalizacaoItemLaudoConstatacaoBO itemLaudoBO;
    @Inject private IPautaFiscalizacaoItemAutoInfracaoBO itemAutoInfracaoBO;
    @Inject private IPautaFiscalizacaoItemNotificacaoBO itemNotificacaoBO;

    @Override
    public List<PautaFiscalizacao> findAll() {
        return dao.<PautaFiscalizacao>runNamedQuery("PautaFiscalizacao.findAll").getResultList();
    }
    @Override
    public List<PautaFiscalizacao> findAllPagination(Boolean nulo, QueryPaging paging) {
        try {
            return dao
                    .<PautaFiscalizacao> createNamedQuery(
                            "PautaFiscalizacao.findAll", PautaFiscalizacao.class,
                            paging).getResultList();
        } catch (Exception e) {
            throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
        }
    }

    /** Implementação filtro localizar
     *
     */
    @Override
    public List<PautaFiscalizacao> findFiltered(Map<String, Object> filters) {

        String sql = "Select obj from PautaFiscalizacao obj Where 1=1 ";

        for (Map.Entry<String, Object> filter : filters.entrySet()) {


            if (filter.getValue() != null && filter.getValue() != "") {
                if (filter.getKey().toString().equals("responsavel")) {
                    sql += " AND EXISTS (Select item.pautaFiscalizacao from PautaFiscalizacaoItem item " +
                            "Where item.pautaFiscalizacao.id = obj.id AND item.responsavel = :responsavel)";
                }
                if(filter.getKey().toString().equals("tecnico")) {
                    sql += " AND EXISTS (Select tc.pautaFiscalizacao from PautaFiscalizacaoTecnico tc " +
                            "Where tc.pautaFiscalizacao.id = obj.id AND tc.tecnico = :tecnico)";
                }
                if (filter.getKey().toString().equals("municipio")) {
                    sql += " AND EXISTS (Select mc.pautaFiscalizacao from PautaFiscalizacaoMunicipio mc " +
                            "Where mc.pautaFiscalizacao.id = obj.id AND mc.municipio = :municipio)";
                }
                if (filter.getKey().toString().equals("numero")) {
                    sql += " AND obj." + filter.getKey().toString() + " LIKE :" + filter.getKey().toString();
                }
                if (filter.getKey().toString().equals("situacao")) {
                    sql += " AND obj.situacao = :situacao";
                }
                if (filter.getKey().toString().equals("origemDemanda")) {
                    sql += " AND obj.origemDemanda =:origemDemanda";
                } else if (filter.getKey().toString().equals("dataInicioFiscalizacao")) {
                    sql += " AND obj.dataInicioFiscalizacao >= :dataInicioFiscalizacao";
                } else if (filter.getKey().toString().equals("dataFimFiscalizacao")) {
                    sql += " AND obj.dataFimFiscalizacao <= :dataFimFiscalizacao";
                }
            }
        }

        sql += " ORDER BY obj.numero DESC ";

        BaseQuery<PautaFiscalizacao> query = dao.<PautaFiscalizacao> runQuery(sql);

        for (Map.Entry<String, Object> filter : filters.entrySet()) {
            if (filter.getValue() != null) {
                if (filter.getKey().toString().equals("numero")) {
                    query.setParam(filter.getKey().toString().replace(".", ""), "%"+filter.getValue()+"%");
                }
                else if (filter.getKey().toString().equals("dataInicioFiscalizacao")) {
                    Calendar calendarInicio = Calendar.getInstance();
                    calendarInicio.setTime((Date)filter.getValue()); //colocando o objeto Date no Calendar
                    calendarInicio.set(Calendar.HOUR_OF_DAY, 0); //zerando as horas, minuots e segundos..
                    calendarInicio.set(Calendar.MINUTE, 0);
                    calendarInicio.set(Calendar.SECOND, 0);
                    query.setParam(filter.getKey().toString().replace(".", ""), calendarInicio.getTime());
                } else if (filter.getKey().toString().equals("dataFimFiscalizacao")) {
                    Calendar calendarFim = Calendar.getInstance();
                    calendarFim.setTime((Date)filter.getValue()); //colocando o objeto Date no Calendar
                    calendarFim.set(Calendar.HOUR_OF_DAY, 23); //zerando as horas, minuots e segundos..
                    calendarFim.set(Calendar.MINUTE, 59);
                    calendarFim.set(Calendar.SECOND, 59);
                    query.setParam(filter.getKey().toString().replace(".", ""), calendarFim.getTime());
                }
                else {
                    query.setParam(filter.getKey().toString().replace(".", ""), filter.getValue());
                }
            }
        }

        return query.getResultList();
    }

    @Override
    public List<PautaFiscalizacao> getOrderedList() throws SGIException {
        try {
            return dao.<PautaFiscalizacao> runNamedQuery("PautaFiscalizacao.getOrderedList").getResultList();
        } catch (Exception e) {
            throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
        }
    }

    @Override
    public void cancelar(PautaFiscalizacao model) throws SGIException {

    }

    @Audited
    public PautaFiscalizacao save(PautaFiscalizacao pautaFiscalizacao) throws SGIException {
        try {
            if(pautaFiscalizacao.getId() == null){
                this.setupSave(pautaFiscalizacao);
            }

            this.setNumeroItemPautaFiscalizacao(pautaFiscalizacao);
            return super.save(pautaFiscalizacao);

        } catch (ConstraintViolationException e) {

            StringBuilder message = new StringBuilder();
            for(ConstraintViolation<?> constraintViolation : e.getConstraintViolations()) {
                message.append(constraintViolation.getMessage()).append("\n");
            }
            throw new SGIErrorException(message.toString());

        } catch (Exception e) {
            throw new SGIErrorException("Erro ao salvar a Pauta. Reveja os campos preenchidos, caso o problema persista entre em contato com o suporte.");
        }
    }

    private void setupSave(PautaFiscalizacao pautaFiscalizacao) throws IllegalArgumentException {
        if (pautaFiscalizacao == null) throw new IllegalArgumentException("Pauta de fiscalização nao pode ser null");
        pautaFiscalizacao.setNumero(this.gerarNumero());
    }

    @Override
    public String gerarNumero() {
        int currentYear = LocalDate.now().getYear();
        return "PF" + sequenciaBO.getNextValueWithYear("PautaFiscalizacao.numero", String.valueOf(currentYear), '0', 6)
                + "/" + currentYear;
    }

    @Override
    public void setNumeroItemPautaFiscalizacao(PautaFiscalizacao pautaFiscalizacao) {
        List<PautaFiscalizacaoItem> itensPautaFiscalizacao = pautaFiscalizacao.getItensPautaFiscalizacao();
        if(pautaFiscalizacao != null && itensPautaFiscalizacao != null) {
            for(int i = 0; i < itensPautaFiscalizacao.size(); i++){
                String numero = geraNumeroItemDaPauta(pautaFiscalizacao, i+1);
                itensPautaFiscalizacao.get(i).setNumero(numero);
            }
        }
    }

    private String geraNumeroItemDaPauta(PautaFiscalizacao pautaFiscalizacao, int sufixo) {
        if(sufixo < 1) throw new IllegalArgumentException("Numero do item da pauta não pode ser menor do 1");
        String replacement = sufixo < 9 ? ".0" + sufixo + "/" : sufixo + "/";
        return pautaFiscalizacao.getNumero().replaceFirst("/", replacement);
    }

    @Override
    public void delete(PautaFiscalizacao model) throws SGIException {
        if(!SituacaoPauta.EM_ELABORACAO.equals(model.getSituacao())){
            throw new SGIErrorException(
                    "A pauta de fiscalização não pode ser excluída pois não está mais em elaboração");
        }
        super.delete(model);
    }
    @Override
    public void deleteCollection(PautaFiscalizacao model){
         try {
             dao.deleteCollection(model, PautaFiscalizacaoItem.class);
             dao.deleteCollection(model, PautaFiscalizacaoTecnico.class);
             dao.deleteCollection(model, PautaFiscalizacaoMunicipio.class);
         }catch (Exception e) {
             throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
         }
         model.getItensPautaFiscalizacao().clear();
         model.getFiscais().clear();
         model.getMunicipios().clear();
    }
}