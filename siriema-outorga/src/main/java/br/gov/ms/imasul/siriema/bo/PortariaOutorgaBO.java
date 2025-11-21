
package br.gov.ms.imasul.siriema.bo;

import br.gov.ms.imasul.siriema.domain.*;
import br.gov.ms.imasul.siriema.entity.*;
import br.gov.ms.imasul.siriema.repository.CondicionanteOutorgaPortariaRepository;
import br.gov.ms.imasul.siriema.util.DateUtil;
import br.gov.ms.imasul.siriema.util.ObjectUtil;
import br.gov.ms.imasul.siriema.util.SecurityCodeUtil;
import br.gov.ms.imasul.siriema.util.SerializationUtil;
import br.gov.ms.sgi.crud.bo.BaseBO;
import br.gov.ms.sgi.crud.dao.query.BaseNativeQuery;
import br.gov.ms.sgi.crud.dao.query.DefaultPaging;
import br.gov.ms.sgi.crud.dao.query.DefaultSorting;
import br.gov.ms.sgi.crud.exception.SGIErrorException;
import br.gov.ms.sgi.crud.exception.SGIException;
import org.apache.commons.beanutils.PropertyUtils;
import org.apache.commons.collections.CollectionUtils;

import javax.ejb.EJB;
import javax.ejb.Local;
import javax.ejb.Stateless;
import javax.enterprise.inject.Default;
import javax.inject.Inject;
import javax.persistence.NoResultException;
import javax.persistence.Query;
import javax.servlet.http.HttpServletRequest;
import java.lang.reflect.InvocationTargetException;
import java.text.SimpleDateFormat;
import java.util.*;

/**
 *
 */
@Default
@Stateless(name = "PortariaOutorgaBO")
@Local(IPortariaOutorgaBO.class)
public class PortariaOutorgaBO extends BaseBO<PortariaOutorga> implements IPortariaOutorgaBO {
	
	@EJB ISequenciaBO sequenciaBO;
	@EJB IAnaliseOutorgaBO analiseOutorgaBO;
	@EJB IProcessoOutorgaBO processoOutorgaBO;
	
	@EJB CondicionanteOutorgaPortariaBO condicionanteOutorgaPortariaBO;
	@Inject RelatorioPortariaBO relatorioPortariaBO;

	@Override
	public PortariaOutorga insertOrUpdatePortariaOutorga(Outorga outorga, Pessoa tecnico, 
			Integer prazoVigencia, List<AnaliseTecnicaOutorga> etapasProcessoOutorga) throws SGIException {
		PortariaOutorga portariaOutorga = findBySituacaoAndProcessoOutorga(outorga, SituacaoPortariaOutorga.EMITIDA);
		if(portariaOutorga!=null){
			return portariaOutorga;
		}
		portariaOutorga = findBySituacaoAndProcessoOutorga(outorga, SituacaoPortariaOutorga.RASCUNHO);
		
		TipoPortariaOutorga tipoPortaria = null;
		
		if(isRelatorioPortaria(outorga)){
			tipoPortaria = getTipoPortaria(etapasProcessoOutorga);
		}
		
		if(portariaOutorga == null) {
			portariaOutorga = new PortariaOutorga();
			portariaOutorga.setSituacao(SituacaoPortariaOutorga.RASCUNHO);
			portariaOutorga.setOutorga(outorga);
		} 
		portariaOutorga.setTipoRelatorioOutorga(getTipoRelatorio(outorga));
		portariaOutorga.setDataEmissao(new Date());
		portariaOutorga.setDataValidade(DateUtil.add(new Date(), prazoVigencia, Calendar.YEAR));
		portariaOutorga.setTecnico(tecnico);
		portariaOutorga.setTipo(tipoPortaria);
		portariaOutorga.setPrazoVigencia(prazoVigencia);

		if (outorga.possuiProcessoOutorgaPreventiva() && portariaOutorga.getReferencia() == null) {
			portariaOutorga.setReferencia(findBySituacaoAndProcessoOutorga(outorga.getProcessoOutorgaPreventiva(), SituacaoPortariaOutorga.EMITIDA));
		}
		
		return super.save(portariaOutorga);
	}
	
	@Override
	public boolean isRelatorioPortaria(Outorga outorga) {
		return TipoRelatorioOutorga.PORTARIADEOUTORGA.equals(getTipoRelatorio(outorga));
	}

	private TipoRelatorioOutorga getTipoRelatorio(Outorga outorga) {
	    if(outorga.getTipoProcesso() == null) return null;
		return ((TipoProcessoOutorga)outorga.getTipoProcesso()).getTipoRelatorio();
	}

	private TipoPortariaOutorga getTipoPortaria(
			List<AnaliseTecnicaOutorga> etapasProcessoOutorga) {
		TipoPortariaOutorga tipo = TipoPortariaOutorga.DEFERIMENTO;
		
		for(AnaliseTecnicaOutorga etapa : etapasProcessoOutorga) {
			if(etapa.getSituacao().equals(SituacaoAnaliseTecnicaOutorga.INDEFERIDA)) {
				tipo = TipoPortariaOutorga.INDEFERIMENTODEPEDIDO;
				break;
			}
		};
		return tipo;
	}
	
	@Override
	public void cancelarPortariaOutorga(PortariaOutorga portariaOutorga) {
		portariaOutorga.setSituacao(SituacaoPortariaOutorga.CANCELADA);
		portariaOutorga.setDataCancelamento(new Date());
		
		super.save(portariaOutorga);
	}
	
	@Override
	public PortariaOutorga findBySituacaoAndProcessoOutorga(Outorga outorga, SituacaoPortariaOutorga situacao) throws SGIException {
		Map<String, Object> filters = new HashMap<String, Object>();
		filters.put("outorga", outorga);
		filters.put("situacao", situacao);
		
		return dao.findOneByFilter(PortariaOutorga.class, filters);
	}
	
	@Override
	public PortariaOutorga updateEmissaoPortariaOutorga(PortariaOutorga portariaOutorga, Pessoa tecnico) throws SGIException {
		portariaOutorga.setDataValidade(DateUtil.add(portariaOutorga.getDataEmissao(), portariaOutorga.getPrazoVigencia(), Calendar.YEAR));
		portariaOutorga.setSituacao(SituacaoPortariaOutorga.EMITIDA);
		portariaOutorga.setTecnico(tecnico);
		portariaOutorga.setNumero(geraNumeroPortariaOutorga(CategoriaProcessoAdministrativo.OUTORGA));
		portariaOutorga.setCodigoSeguranca(geraCodigoSeguranca(portariaOutorga));
		return super.save(portariaOutorga);
	}

	@Override
	public PortariaOutorga snapshotPortariaOutorga(PortariaOutorga portariaOutorga, Pessoa tecnico) throws SGIException {
		PortariaOutorga screenShotPortariaOutorga = SerializationUtil.clone(portariaOutorga);

		resetFieldsPortariaOutorga(portariaOutorga, screenShotPortariaOutorga, tecnico);

		dao.getEntityManager().persist(screenShotPortariaOutorga);

		condicionanteOutorgaPortariaBO.snapshotCondicionantesPortariaOutorga(portariaOutorga, screenShotPortariaOutorga);

		if (SituacaoPortariaOutorga.EMITIDA.equals(portariaOutorga.getSituacao())) {
			portariaOutorga.setSituacao(SituacaoPortariaOutorga.REVOGADA);
			portariaOutorga.setDataRevogacao(new Date());

			dao.update(portariaOutorga);
		}
		dao.flush();
		return screenShotPortariaOutorga;
	}

	@Override
	public PortariaOutorga snapshotPortariaOutorgaComPrazoVigencia(Outorga outorga, Integer prazoVigencia,PortariaOutorga portariaOutorga, Pessoa tecnico) throws SGIException {
		portariaOutorga.setPrazoVigencia(prazoVigencia);
		portariaOutorga.setDataEmissao(new Date());
		portariaOutorga.setDataValidade(DateUtil.add(portariaOutorga.getDataEmissao(), prazoVigencia, Calendar.YEAR));
		portariaOutorga.setCodigoSeguranca(null);
		portariaOutorga.setCodigoSeguranca(geraCodigoSeguranca(portariaOutorga));
		portariaOutorga.setAssinaturaDigitalPortariasOutorga(null);
		portariaOutorga.setId(null);

		condicionanteOutorgaPortariaBO.snapshotCondicionantesPortariaOutorga(portariaOutorga, portariaOutorga);

		PortariaOutorga portariaOutorgaAnterior =  findBySituacaoAndProcessoOutorga(outorga, SituacaoPortariaOutorga.EMITIDA);

		if(portariaOutorgaAnterior == null) {
			portariaOutorgaAnterior = findLastPortariaByOutorgaAndSituacao(outorga, SituacaoPortariaOutorga.REVOGADA);
		}

		resetFieldsPortariaOutorga(portariaOutorgaAnterior, portariaOutorga, tecnico);

		atualizaPortariaAnteriorParaRevogada(portariaOutorgaAnterior);

		dao.insert(portariaOutorga);
		return portariaOutorga;
	}

	private void atualizaPortariaAnteriorParaRevogada(PortariaOutorga portariaOutorgaAnterior) {
		if (portariaOutorgaAnterior != null) {
			portariaOutorgaAnterior.setSituacao(SituacaoPortariaOutorga.REVOGADA);
			portariaOutorgaAnterior.setDataRevogacao(new Date());
			dao.update(portariaOutorgaAnterior);
		}
	}

	private void resetFieldsPortariaOutorga(PortariaOutorga base, PortariaOutorga copy, Pessoa tecnico) {
		try {
			ObjectUtil.deepResetID(copy);
			PropertyUtils.setProperty(copy, "tecnico", tecnico);
			PropertyUtils.setProperty(copy, "numero", geraNumeroPortariaOutorga(CategoriaProcessoAdministrativo.OUTORGA));
			PropertyUtils.setProperty(copy, "referencia", base);
			PropertyUtils.setProperty(copy, "arquivo", null);
			PropertyUtils.setProperty(copy, "situacao", SituacaoPortariaOutorga.EMITIDA);
			PropertyUtils.setProperty(copy, "assinaturaDigitalPortariasOutorga", null);

		} catch (IllegalAccessException | InvocationTargetException | NoSuchMethodException  e) {
			logger.error(e);
			throw new SGIErrorException("Ocorreu um erro ao redefinir o valor de um atributo da entidade.");
		} catch (Exception e) {
			logger.error(e);
		}
	}

	private String geraNumeroPortariaOutorga(CategoriaProcessoAdministrativo categoria) throws SGIException {
		return sequenciaBO.getNextValue("PortariaOutorga." + categoria + ".numero", '0', 7);
	}
	
	@Override
	public List<PortariaOutorga> findAllByProcessoOutorga(Outorga outorga) throws SGIException {		
		Map<String, Object> filters = new HashMap<String, Object>();
		filters.put("outorga", outorga);
		
		return dao.findAllByFilter(PortariaOutorga.class, filters, new DefaultSorting().sort("dataEmissao", "ASCENDING"), new DefaultPaging());
	}
	
	@Override
	public List<PortariaOutorga> findAllByProcessoOutorgaAndEmitida(Outorga outorga) throws SGIException {		
		Map<String, Object> filters = new HashMap<String, Object>();
		filters.put("outorga", outorga);
		filters.put("situacao", SituacaoPortariaOutorga.EMITIDA);
		
		return dao.findAllByFilter(PortariaOutorga.class, filters, new DefaultSorting().sort("dataEmissao", "ASCENDING"), new DefaultPaging());
	}
	
	@Override
	public String geraTextoCondicionantes(Outorga outorga,PortariaOutorga portariaOutorga) {
		return condicionanteOutorgaPortariaBO.geraTextoCondicionantes(portariaOutorga, outorga);
	}

    @Override
    public Map<String, Object> geraParametrosPortaria(String pesssoaLogada, PortariaOutorga portariaOutorga, HttpServletRequest request, boolean portariaIndeferida, Outorga outorga){
        try {
        	geraCodigoSeguranca(portariaOutorga);
        	CondicionanteOutorgaPortariaRepository condicionantePortariaOutorgaRepository = new CondicionanteOutorgaPortariaRepository();
            Map<String, Object> params = relatorioPortariaBO.geraParametrosPortaria(pesssoaLogada, portariaOutorga, outorga, request, portariaIndeferida);
			int lastArtigoPortaria = 6;

			Outorga outorgaTransferencia = analiseOutorgaBO.findProcessoTransferenciaDeferidoByNumeroProcessoTransferido(outorga);
			Outorga outorgaRenovacao = processoOutorgaBO.findProcessoPreRequisitoRenovacao(outorga);

			if(outorgaTransferencia != null && outorgaRenovacao != null) {
				if (outorgaTransferencia.getDataCriacao().after(outorgaRenovacao.getDataCriacao())) {
					params.put("numeroProcessoTransferencia", outorgaTransferencia.getNumero());
					preencherParametrosDaPortariaRevogada(params, outorga, outorgaTransferencia);
					lastArtigoPortaria++;
					lastArtigoPortaria++;
				} else {
					params.put("numeroProcessoRenovacao", outorgaRenovacao.getNumero());
					preencherParametrosDaPortariaRevogada(params, outorga, outorgaRenovacao);
					lastArtigoPortaria++;
					lastArtigoPortaria++;
				}
			} else {
				if (outorgaTransferencia != null) { //Possui processo outorga de transferencia?
					params.put("numeroProcessoTransferencia", outorgaTransferencia.getNumero());
					preencherParametrosDaPortariaRevogada(params, outorga, outorgaTransferencia);
					lastArtigoPortaria++;
					lastArtigoPortaria++;
				}
				if (outorgaRenovacao != null) {
					params.put("numeroProcessoRenovacao", outorgaRenovacao.getNumero());
					preencherParametrosDaPortariaRevogada(params, outorga, outorgaRenovacao);
					lastArtigoPortaria++;
					lastArtigoPortaria++;
				} else if (outorga != null && outorga.getProcessoOutorgaPreventiva() != null) { //Possui processo outorga de pré requisito?
					preencherParametrosDaPortariaRevogada(params, outorga, null);
					lastArtigoPortaria++;
				}
			}

			params.put("lastArtigoPortaria", lastArtigoPortaria);

			return params;
        } catch (Exception e) {
            e.printStackTrace();
            throw new SGIErrorException("Ocorreu um erro ao gerar os parametros para essa portaria.");
        }
    }

	@Override
	public Map<String, Object> geraParametrosPortaria(PortariaOutorga portariaOutorga, HttpServletRequest request, boolean portariaIndeferida){
		return geraParametrosPortaria(null, portariaOutorga, request, portariaIndeferida, null);
	}

	private PortariaOutorga getPortariaOutorgaRevogada(Outorga outorga, Outorga outorgaTransferenciaOuRenovacao) {
		PortariaOutorga portariaEmitida = findBySituacaoAndProcessoOutorga(
				outorga != null ? outorga : outorgaTransferenciaOuRenovacao,
				SituacaoPortariaOutorga.EMITIDA);
		if (portariaEmitida == null) {
			portariaEmitida = findBySituacaoAndProcessoOutorga(outorga, SituacaoPortariaOutorga.RASCUNHO);
		}
		if (portariaEmitida != null) {
			PortariaOutorga portariaRevogada = portariaEmitida.getReferencia();
			if (portariaRevogada != null) {
				return portariaRevogada;
			}
		}
		return null;
	}

	private void preencherParametrosDaPortariaRevogada(Map<String, Object> params, Outorga outorga, Outorga outorgaTransferencia){
		PortariaOutorga portariaRevogada = getPortariaOutorgaRevogada(outorga, outorgaTransferencia);
		if (portariaRevogada != null) {
			params.put("numeroPortariaRevogada", portariaRevogada.getNumero());
			String dataEmissao = formatarDataEmissaoPortaria(portariaRevogada);
			params.put("dataPortariaRevogada", dataEmissao);
		}
	}

	private String formatarDataEmissaoPortaria(PortariaOutorga portariaOutorga) {
		Date dataEmissao = portariaOutorga.getDataEmissao();
		String dia = new SimpleDateFormat("dd").format(dataEmissao);
		String mes = new SimpleDateFormat("MMMMM").format(dataEmissao);
		String ano = new SimpleDateFormat("YYYY").format(dataEmissao);
		StringBuilder dataEmissaoFormatada = new StringBuilder();
		dataEmissaoFormatada.append(dia);
		dataEmissaoFormatada.append(" DE ");
		dataEmissaoFormatada.append(mes);
		dataEmissaoFormatada.append(" DE ");
		dataEmissaoFormatada.append(ano);
		return dataEmissaoFormatada.toString().toUpperCase();
	}

	@Override
	public PortariaOutorga findLastPortariaByOutorgaAndSituacao(Outorga outorga,SituacaoPortariaOutorga situacaoPortaria) throws SGIException {
		try {
			Query query = dao.getEntityManager()
					.createNamedQuery("PortariaOutorga.findLastPortariaByOutorgaAndSituacao");
			query.setParameter("outorga", outorga);
			query.setParameter("situacaoPortaria", situacaoPortaria);
			query.setFirstResult(0);
			query.setMaxResults(1);

			return (PortariaOutorga) query.getSingleResult();
		} catch (NoResultException e) {
			return null;
		}
	}

	@Override
	public String geraCodigoSeguranca(PortariaOutorga model) {
		if (model != null && model.getCodigoSeguranca() == null) {
			SecurityCodeUtil securityCodeUtil = new SecurityCodeUtil();
			model.setCodigoSeguranca(securityCodeUtil.geraCodigoSeguranca(model.getId()));
			save(model);
		}
		return model.getCodigoSeguranca();
	}

	@Override
	public byte[] getPortariaOutorgaAssinada(Integer portariaOutorgaId) throws SGIException {
		try {
			List<PortariaOutorga> listDocumentacaoTCRAE = new ArrayList<>();
			BaseNativeQuery query =  dao.runNativeQuery(
					"SELECT arquivoLicenca FROM f_AssinaturaDigitalPortariaOutorga where portariaOutorga_id = "+portariaOutorgaId);

			List<Object> portarias = query.getResultList();
			if( CollectionUtils.isNotEmpty(portarias) ){
				for (Object object : query.getResultList()) {
					return (byte[]) object;
				}
			}
		} catch (NoResultException e) {
			logger.error(e.getMessage(), e);
		} catch (Exception e) {
			throw e;
		}

		return null;
	}

	public boolean deveImprimirPortariaAssinadaExterna(PortariaOutorga portariaOutorga) {
		boolean deveAssinar = false;
		if(portariaOutorga!=null && portariaOutorga.getId()!=null){
			deveAssinar = getPortariaOutorgaAssinada(portariaOutorga.getId())!=null;
		}
		return deveAssinar;
	}

	@Override
	public boolean temPortariaAssinadaEmitidaPorOutorga(Outorga outorga) {
		try {
			if(outorga!=null && outorga.getId()!=null){
				BaseNativeQuery query =  dao.runNativeQuery(
						" SELECT count(portaria.id) "+
						" from f_PortariaOutorga portaria"+
						" INNER JOIN f_AssinaturaDigitalPortariaOutorga assinaturaPortaria"+
						" ON portaria.id = assinaturaPortaria.portariaOutorga_id"+
						" INNER JOIN f_ProcessoOutorga outorga"+
						" ON portaria.outorga_id = outorga.id"+
						" where portaria.situacao_id = 1 and outorga.id = "+outorga.getId());
				return Integer.parseInt(query.getSingleResult().toString()) > 0;
			}

		} catch (NoResultException e) {
			logger.error(e.getMessage(), e);
		} catch (Exception e) {
			throw e;
		}
		return false;

	}

}
			