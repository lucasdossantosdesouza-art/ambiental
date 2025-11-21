package br.gov.ms.imasul.siriema.bo;

import br.gov.ms.imasul.siriema.annotation.PessoaLoggedIn;
import br.gov.ms.imasul.siriema.domain.SituacaoLaudoTecnicoGRF;
import br.gov.ms.imasul.siriema.entity.*;
import br.gov.ms.imasul.siriema.util.GeoUtil;
import br.gov.ms.imasul.siriema.util.ObjectUtil;
import br.gov.ms.imasul.siriema.util.ProcessoDigitalUtil;
import br.gov.ms.imasul.siriema.wrapper.LaudoTecnicoGRFWrapper;
import br.gov.ms.sgi.crud.bo.BaseBO;
import br.gov.ms.sgi.crud.dao.query.BaseNativeQuery;
import br.gov.ms.sgi.crud.exception.SGIException;
import org.apache.log4j.Logger;

import javax.annotation.Resource;
import javax.ejb.EJB;
import javax.ejb.Local;
import javax.ejb.Stateless;
import javax.inject.Inject;
import javax.persistence.NoResultException;
import javax.persistence.Query;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.EnumSet;
import java.util.List;

/**
 *
 */
@Local(ILaudoTecnicoGRFBO.class)
@Stateless(name = "LaudoTecnicoGRFBO")

public class LaudoTecnicoGRFBO extends BaseBO<LaudoTecnicoGRF> implements ILaudoTecnicoGRFBO {

	private static Logger logger = Logger.getLogger(LaudoTecnicoGRFBO.class);

	@EJB
	ISequenciaBO sequenciaBO;

	@Inject
	GeoUtil geoUtil;

	@Inject
	@PessoaLoggedIn
	IPessoa pessoaLoggedIn;

	@EJB
	IEmpreendimentoBO empreendimentoBO;

	@EJB
	ProcessoBO processoBO;

	@Resource(lookup = "java:app/data/root")
	private String pathTemp = null;

	@Override
	public SupressaoVegetal buscaFormacaoVegetal(Integer processoID){
		return dao.<SupressaoVegetal>runNamedQuery("SupressaoVegetal.findByProcesso").
				setParam("pkProcesso", processoID).getSingleResult();
	}

	@Override
	public Integer maxNumero(){
		BaseNativeQuery query =   dao.runNativeQuery("Select Max(a.numero) +" +
				" 1 From f_LaudoTecnicoGRF a");
		return (Integer) query.getSingleResult();
	}

	@Override
	public ExploracaoVegetal buscaFormacaoVegetalExploracao(Integer processoID){
		return dao.<ExploracaoVegetal>runNamedQuery("ExploracaoVegetal.findByProcesso").
				setParam("pkProcesso", processoID).getSingleResult();
	}

	@Override
	public void evictCache(Object primaryKey) throws SGIException {
		dao.getEntityManager().getEntityManagerFactory().getCache()
				.evict(LaudoTecnicoGRF.class, null);
		dao.getEntityManager().getEntityManagerFactory().getCache()
				.evict(Processo.class, primaryKey);
	}

	@Override
	public void evictLaudoTecnicoCache(LaudoTecnicoGRF model) {
		Object primaryKey = model.getId();
		dao.getEntityManager().getEntityManagerFactory().getCache().evict(LaudoTecnicoGRF.class, primaryKey);
	}


	@Override
	public List<LaudoTecnicoGRF> buscarLaudosPorProcesso(Integer processoID){
		return dao.<LaudoTecnicoGRF>runNamedQuery("findLaudoTecnicoByProcesso").
				setParam("pkProcesso", processoID).getResultList();
	}

	@Override
	public String gerarNumeroLaudo(){
		return geraNumeroSequence().toString();
	}

	public Integer geraNumeroSequence(){
		Query query = dao.createNamedQuery("LaudoTecnicoGRF.buscarProximoNumeroSequence");
		Integer numeroSequence = null;
		try {
			numeroSequence = (Integer) query.getSingleResult();
		} catch (NoResultException e) {
			e.printStackTrace();
		}
		return numeroSequence;
	}

	@Override
	public void deletaRelatoriosFotograficos(LaudoTecnicoGRF model){

		try {
			dao.deleteCollection(model, RelatorioFotografico.class);
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
		model.getRelatoriosFotografico().clear();
	}

	@Override
	public void deletaDocumentosSatelite(LaudoTecnicoGRF model){

		try {
			dao.deleteCollection(model, DocumentoSatelite.class);
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
		model.getDocumentosSatelite().clear();
	}

	@Override
	public LaudoTecnicoGRFWrapper setarDadosLaudoTecnico(Integer idLaudo) {
		LaudoTecnicoGRF model = dao.findById(LaudoTecnicoGRF.class, idLaudo);
		return model != null ? new LaudoTecnicoGRFWrapper(model, obterZonaAmortecimentoLaudo(model),
				obterRioTaquariLaudo(model), obterPrataFormosoLaudo(model), obterFitofisonomia(model),
				new DecimalFormat("0.0000").format(obterVolumetriaMaterialLenhoso(model))) : null;
	}

	@Override
	public double obterVolumetriaMaterialLenhoso(LaudoTecnicoGRF model) {
		double volumeTotal = 0d;
		if (model != null && model.getProcesso() != null) {
			SupressaoVegetal supressaoVegetal = buscaFormacaoVegetal(model.getProcesso().getId());
			if (supressaoVegetal != null) {
				volumeTotal = supressaoVegetal.getVolumeTotalAutorizado();
			} else {
				ExploracaoVegetal exploracaoVegetal = buscaFormacaoVegetalExploracao(model.getProcesso().getId());
				if (exploracaoVegetal != null) {
					volumeTotal = exploracaoVegetal.getVolumeTotalAutorizado();
				} else {
					return 0.00d;
				}
			}
		}
		return volumeTotal;
	}

	@Override
	public String obterFitofisonomia(LaudoTecnicoGRF model) {
		String formacaoVegetal = null;
		if (model != null && model.getProcesso() != null) {
			SupressaoVegetal supressaoVegetal = buscaFormacaoVegetal(model.getProcesso().getId());
			if (supressaoVegetal != null) {
				formacaoVegetal = supressaoVegetal.getFormacaoVegetalAutorizada();
			} else {
				ExploracaoVegetal exploracaoVegetal = buscaFormacaoVegetalExploracao(model.getProcesso().getId());
				if (exploracaoVegetal != null) {
					formacaoVegetal = exploracaoVegetal.getFormacaoVegetalAutorizada();
				} else {
					return "---";
				}
			}
		}
		return formacaoVegetal;
	}

	private String obterZonaAmortecimentoLaudo(LaudoTecnicoGRF model) {
		if (ObjectUtil.allNotNull(model, model.getProcesso())) {
			return empreendimentoBO.obterZonaAmortecimentoCruzamento(model.getProcesso().getEmpreendimento());
		}
		return null;
	}


	private String obterRioTaquariLaudo(LaudoTecnicoGRF model) {
		if (ObjectUtil.allNotNull(model, model.getProcesso())) {
			return empreendimentoBO.obterRioTaquariCruzamento(model.getProcesso().getEmpreendimento());
		}
		return null;
	}

	private String obterPrataFormosoLaudo(LaudoTecnicoGRF model) {
		if (ObjectUtil.allNotNull(model, model.getProcesso())) {
			return empreendimentoBO.obterPrataFormosoCruzamento(model.getProcesso().getEmpreendimento());
		}
		return null;
	}

	@Override
	public List<LaudoTecnicoGRF> buscarLaudosPorProcessoESituacoes(Integer processoID,
																   EnumSet<SituacaoLaudoTecnicoGRF> situacoes) {
		if (processoID != null && processoID != 0 && !situacoes.isEmpty()) {
			return dao.<LaudoTecnicoGRF>runNamedQuery("findLaudoTecnicoByProcessoAndSituacaoLaudo")
					.setParam("pkProcesso", processoID)
					.setParam("situacoes", situacoes)
					.getResultList();
		}
		return null;
	}

	@Override
	public byte[] obterZipLaudosDoProcesso(Integer processoID) {
		String dirProcessoDigital = "processo-digital";
		Processo processo = processoBO.findById(Processo.class, processoID);

		List<LaudoTecnicoGRF> laudos = buscarLaudosPorProcessoESituacoes(processo.getPkProcesso(),
				EnumSet.of(SituacaoLaudoTecnicoGRF.CRIADO, SituacaoLaudoTecnicoGRF.CONCLUIDO));

		List<String> arquivosLaudo = new ArrayList<>();

		if (!laudos.isEmpty()) {
			for (LaudoTecnicoGRF laudoTecnicoGRF: laudos) {
				for (DocumentoSatelite documentoSatelite: laudoTecnicoGRF.getDocumentosSatelite()) {
					if (documentoSatelite.getArquivo() != null) {
						arquivosLaudo.add(documentoSatelite.getArquivo());
					}
				}

				for (RelatorioFotografico relatorioFotografico: laudoTecnicoGRF.getRelatoriosFotografico()) {
					if (relatorioFotografico.getArquivo() != null) {
						arquivosLaudo.add(relatorioFotografico.getArquivo());
					}
				}
			}
		}

		if (!arquivosLaudo.isEmpty()) {
			String pathFile = pathTemp + File.separator + dirProcessoDigital + File.separator +
					processo.getPkProcesso() + System.currentTimeMillis();

			String pathZip = pathFile +".zip";
			ProcessoDigitalUtil.criaDiretorioComImagens(pathFile, pathTemp, arquivosLaudo);

			ProcessoDigitalUtil.zip(pathFile, pathZip);
			try {
				return Files.readAllBytes(Paths.get(pathZip));
			} catch (IOException e) {
				e.printStackTrace();
			} finally {
				ProcessoDigitalUtil.removeDir(new File(pathTemp + File.separator + dirProcessoDigital + File.separator));
			}
		}
		return null;
	}
}