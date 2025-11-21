package br.gov.ms.imasul.siriema.bo;

import br.gov.ms.imasul.siriema.domain.TipoDocumentoAssinaturaDigital;
import br.gov.ms.imasul.siriema.entity.AssinaturaDigital;
import br.gov.ms.imasul.siriema.entity.TipoEmpreendimento;
import br.gov.ms.sgi.crud.bo.BaseBO;
import br.gov.ms.sgi.crud.dao.query.BaseNativeQuery;
import br.gov.ms.sgi.crud.dao.query.QueryPaging;
import br.gov.ms.sgi.crud.exception.SGIErrorException;

import javax.ejb.LocalBean;
import javax.ejb.Stateless;
import javax.enterprise.inject.Default;
import javax.persistence.NoResultException;
import javax.persistence.PersistenceException;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Default
@LocalBean
@Stateless
public class AssinaturaDigitalBO extends BaseBO<AssinaturaDigital> {

    private static final long serialVersionUID = 1L;

    public List<AssinaturaDigital> getAssinaturasDigitais(QueryPaging paging, boolean somentePortarias, Integer tecnicoLogado) {
        try {
            List<AssinaturaDigital> listAssinaturas = new ArrayList<>();
            BaseNativeQuery query = dao.runNativeQuery(
                    defaultSelectStringAssinaturasDigitais(somentePortarias, tecnicoLogado))
                    .setFirstResult(paging.getFirstResult())
                    .setMaxResults(paging.getMaxResults());

            for (Object object : query.getResultList()) {
                Object[] objects = (Object[]) object;

//                0private Integer id;
//                1private Date dataEmissao;
//                2private String numeroProcesso;
//                3private TipoEmpreendimento tipoEmpreendimento;
//                4private Integer idTipoProcesso;
//                5private String tipoProcesso;
//                6private TDAD tipoDocumento;
//                7private String numeroDocumento;
//                8private String idRequerente;
//                9private String nomeRequerente;
//                10idOutorga

                TipoEmpreendimento tipoEmpreendimento = null;
                if(objects[3]!=null){
                    tipoEmpreendimento = new TipoEmpreendimento();
                    tipoEmpreendimento.setId(Integer.parseInt(objects[3].toString()));
                    tipoEmpreendimento.setNome(objects[4].toString());
                }

                AssinaturaDigital assinaturaDigital = new AssinaturaDigital(
                        Integer.parseInt(objects[0].toString()),
                        (Date) objects[1],
                        objects[2].toString(),
                        tipoEmpreendimento,
                        Integer.parseInt(objects[5].toString()),
                        objects[6].toString(),
                        TipoDocumentoAssinaturaDigital.valueOf(objects[7].toString()),
                        objects[8].toString(),
                        Integer.parseInt(objects[9].toString()),
                        objects[10].toString(),
                        Integer.parseInt(objects[11].toString()),
                        objects[12] != null ? Integer.parseInt(objects[12].toString()) : null

                );

                listAssinaturas.add(assinaturaDigital);
            }

            return listAssinaturas;

        } catch (NoResultException e) {
            logger.error(e.getMessage(), e);
        } catch (Exception e) {
            throw e;
        }
        return null;
    }

    public Integer getAssinaturasDigitaisCount(boolean somentePortarias, Integer tecnicoLogado) {
        try {
            Integer.valueOf(dao.runNativeQuery(" SELECT" +
                    "  count(*) " +
                    defaultSelectStringAssinaturasDigitais(somentePortarias, tecnicoLogado)
            ).getResultList().size());

        } catch (NoResultException e) {
            logger.error(e.getMessage(), e);
        } catch (Exception e) {
            throw e;
        }
        return null;
    }

    private String defaultSelectStringAssinaturasDigitais(boolean somentePortarias, Integer tecnicoLogado){
        String defaultSelectStringAssinaturasDigitais = "";
        if(somentePortarias) {
            defaultSelectStringAssinaturasDigitais =
                    "SELECT " +
                    " portariaOutorga.id as id,  " +
                    " portariaOutorga.dataEmissao as dataEmissao, " +
                    " fPa.numero as numeroProcesso, " +
                    " null as idTipoEmpreendimento, " +
                    " '---' as tipoEmpreendimento, " +
                    "  tipoProcesso.id as idTipoProcesso, " +
                    "  tipoProcesso.nome as tipoProcesso, " +
                    "  'PORTARIA' tipoDocumento, " +
                    "  portariaOutorga.numero numeroDocumento, " +
                    "  requerente.pkPessoa as idRequerente, " +
                    "  requerente.nomePessoa as requerente, " +
                    "  outorga.id processoId, " +
                    "  null pessoaProcessoLicencaId " +
                    " FROM f_PortariaOutorga portariaOutorga " +
                    "  INNER JOIN f_ProcessoOutorga outorga on portariaOutorga.outorga_id = outorga.id " +
                    "  INNER JOIN f_ProcessoAdministrativo fPA on outorga.id = fPA.id" +
                    "  INNER JOIN f_Tramitacao tramitacao ON fPA.tramitacaoAtual_id = tramitacao.id" +
                    "  INNER JOIN f_etapa etapa ON tramitacao.etapa_id = etapa.pkEtapa" +
                    "  INNER JOIN f_TipoProcessoAdministrativo tipoProcesso ON fPA.tipoProcesso_id = tipoProcesso.id " +
                    "  LEFT JOIN f_ProcessoAdministrativoParticipe fPAParticipe " +
                    "    ON fPA.id = fPAParticipe.processoAdministrativo_id " +
                    "  LEFT JOIN f_pessoa requerente ON fPAParticipe.pessoa_id = requerente.pkpessoa " +
                    "  LEFT JOIN f_assinaturaDigitalPortariaOutorga assinaturaPortariaOutorga ON  portariaOutorga.id = assinaturaPortariaOutorga.portariaOutorga_id " +
                    " where portariaOutorga.situacao_id = 1  " +
                    "    and assinaturaPortariaOutorga.id is null" +
                    "    and etapa.nome like 'Assinatura'" +
                    "    and tramitacao.tecnico_id = " + tecnicoLogado +
                    "    and fPAParticipe.papel_id IN (SELECT pkPapel FROM f_papel where nome like 'REQUERENTE')";

        } else {
            defaultSelectStringAssinaturasDigitais =
                    " select licenca.pkLicenca as id ,licenca.dataExpedicao as dataEmissao, licenca.numeroProcesso as numeroProcesso," +
                    "       te.pkTipoEmpreendimento as idTipoEmpreendimento," +
                    "       te.nome as tipoEmpreendimento," +
                    "       tp.pkTipoProcesso as idTipoProcesso," +
                    "       tp.nome as tipoProcesso," +
                    "       'LICENCA' as tipoDocumento," +
                    "       licenca.numeracaoAnual as numeroDocumento," +
                    "       pessoa.pkPessoa as idRequerente," +
                    "       pessoa.nomePessoa as requerente," +
                    "       processo.pkProcesso as processoId," +
                    "       pp.pkpessoaprocesso as pessoaProcessoLicencaId" +
                    " from f_licenca licenca" +
                    " LEFT JOIN f_assinaturaDigitalLicenca assinaturaLicencaAmbiental ON  licenca.pkLicenca = assinaturaLicencaAmbiental.licenca_id" +
                    " inner join f_processo processo on licenca.fkprocesso = processo.pkProcesso" +
                    " INNER JOIN f_caminho caminho on processo.fkCaminho = caminho.pkCaminho" +
                    " INNER JOIN f_etapa etapa ON caminho.fkEtapa = etapa.pkEtapa" +
                    " INNER JOIN f_tipoprocesso tp on processo.fkTipoProcesso = tp.pkTipoProcesso" +
                    " inner join f_empreendimento empreendimento on processo.fkEmpreendimento = empreendimento.pkEmpreendimento" +
                    " inner join f_tipoempreendimento te on empreendimento.fkTipoEmpreendimento = te.pkTipoEmpreendimento" +
                    " LEFT JOIN f_pessoaprocesso pp ON licenca.fkprocesso = pp.fkprocesso" +
                    " LEFT join f_pessoa pessoa on pp.fkPessoa = pessoa.pkpessoa" +
                    " where licenca.situacao = 0 and assinaturaLicencaAmbiental.id is null" +
                    "      and pp.fkPapel IN (SELECT pkPapel FROM f_papel where nome like 'REQUERENTE')" +
                    "      and caminho.fktecnico = " + tecnicoLogado +
                    "      and etapa.nome like 'Assinatura'";

        }

        defaultSelectStringAssinaturasDigitais += " ORDER BY dataEmissao desc";

        return defaultSelectStringAssinaturasDigitais;
    }

    public AssinaturaDigital findById(Integer id){
        try {
            return dao.findById (AssinaturaDigital.class, id);
        } catch (PersistenceException e) {
            logger.error("Ocorreu um erro ao pequisar por id a classe.", e);
            throw new SGIErrorException("Ocorreu um erro ao pequisar por id a classe.");
        }
    }

}
