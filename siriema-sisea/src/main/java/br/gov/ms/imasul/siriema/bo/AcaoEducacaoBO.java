
package br.gov.ms.imasul.siriema.bo;

import br.com.nexen.xfweb.mail.XMail;
import br.com.nexen.xfweb.util.XContext;
import br.gov.ms.imasul.siriema.domain.AreaAbrangenciaAcao;
import br.gov.ms.imasul.siriema.domain.DirecionamentoAcao;
import br.gov.ms.imasul.siriema.domain.SituacaoAcao;
import br.gov.ms.imasul.siriema.domain.StatusAcaoEducacao;
import br.gov.ms.imasul.siriema.entity.*;
import br.gov.ms.imasul.siriema.mail.MailSenderUtil;
import br.gov.ms.imasul.siriema.util.DateUtil;
import br.gov.ms.sgi.crud.annotation.Audited;
import br.gov.ms.sgi.crud.bo.BaseBO;
import br.gov.ms.sgi.crud.dao.query.BaseQuery;
import br.gov.ms.sgi.crud.dao.query.DefaultPaging;
import br.gov.ms.sgi.crud.exception.SGIErrorException;
import br.gov.ms.sgi.crud.exception.SGIException;
import br.gov.ms.sgi.crud.exception.SGIWarnException;

import javax.ejb.Local;
import javax.ejb.Stateless;
import javax.enterprise.inject.Default;
import javax.persistence.TypedQuery;
import java.util.*;

/**
 *
 */
@Default
@Local(IAcaoEducacaoBO.class)
@Stateless(name = "AcaoEducacaoBO")
public class AcaoEducacaoBO extends BaseBO<AcaoEducacao> implements IAcaoEducacaoBO {

	/**
	 *
	 */
	@Override
	public List<AcaoEducacaoAtividade> getAcaoEducacaoAtividades(AcaoEducacao model) throws SGIException {
		try {
			return dao.<AcaoEducacaoAtividade> runNamedQuery("AcaoEducacaoAtividade.findAllByAcaoEducacao")
					.setParam("acaoEducacao", model).getResultList();
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}

	/**
	 *
	 */
	private void deleteAcaoEducacaoAtividades(AcaoEducacao model) throws SGIException {
		try {
			dao.deleteCollection(model, AcaoEducacaoAtividade.class);
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
		model.getAcaoEducacaoAtividades().clear();
	}

	/**
	 *
	 */
	private void insertAcaoEducacaoAtividades(AcaoEducacao model, List<AcaoEducacaoAtividade> list) throws SGIException {
		deleteAcaoEducacaoAtividades(model);

		for (AcaoEducacaoAtividade item : list) {
			item.setAcaoEducacao(model);
			if (!model.getAcaoEducacaoAtividades().contains(item)) {
				model.getAcaoEducacaoAtividades().add(item);
			}
		}
	}
	/**
	 *
	 */
	@Override
	public List<AcaoEducacaoArquivo> getAcaoEducacaoArquivos(AcaoEducacao model) throws SGIException {
		try {
			return dao.<AcaoEducacaoArquivo> runNamedQuery("AcaoEducacaoArquivo.findAllByAcaoEducacao")
					.setParam("acaoEducacao", model).getResultList();
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}

	/**
	 *
	 */
	@Override
	public void deleteAcaoEducacaoArquivo(AcaoEducacao model, AcaoEducacaoArquivo arquivo) throws SGIException {
		try {
			dao.delete(arquivo);
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
		if(model.getAcaoEducacaoArquivos().contains(arquivo)){
			model.getAcaoEducacaoArquivos().remove(arquivo);
		}
	}

	/**
	 *
	 */
	private void deleteAcaoEducacaoArquivos(AcaoEducacao model) throws SGIException {
		try {
			dao.deleteCollection(model, AcaoEducacaoArquivo.class);
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
		model.getAcaoEducacaoArquivos().clear();
	}

	/**
	 *
	 */
	private void insertAcaoEducacaoArquivos(AcaoEducacao model, List<AcaoEducacaoArquivo> list) throws SGIException {
		deleteAcaoEducacaoArquivos(model);

		for (AcaoEducacaoArquivo item : list) {
			item.setAcaoEducacao(model);
			if (!model.getAcaoEducacaoArquivos().contains(item)) {
				model.getAcaoEducacaoArquivos().add(item);
			}
		}
	}
	/**
	 *
	 */
	@Override
	public List<AcaoEducacaoParceria> getAcaoEducacaoParcerias(AcaoEducacao model) throws SGIException {
		try {
			return dao.<AcaoEducacaoParceria> runNamedQuery("AcaoEducacaoParceria.findAllByAcaoEducacao")
					.setParam("acaoEducacao", model).getResultList();
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}

	/**
	 *
	 */
	private void deleteAcaoEducacaoParcerias(AcaoEducacao model) throws SGIException {
		try {
			dao.deleteCollection(model, AcaoEducacaoParceria.class);
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
		model.getAcaoEducacaoParcerias().clear();
	}

	/**
	 *
	 */
	private void insertAcaoEducacaoParcerias(AcaoEducacao model, List<AcaoEducacaoParceria> list) throws SGIException {
		deleteAcaoEducacaoParcerias(model);

		for (AcaoEducacaoParceria item : list) {
			item.setAcaoEducacao(model);
			if (!model.getAcaoEducacaoParcerias().contains(item)) {
				model.getAcaoEducacaoParcerias().add(item);
			}
		}
	}

	/**
	 *
	 */
	@Override
	public List<PublicoAcao> getPublicosAcao(AcaoEducacao model) throws SGIException {
		try {
			List<AcaoEducacaoPublico> acaoEducacaoPublicos = this.getAcaoEducacaoPublicos(model);
			List<PublicoAcao> publicos = new ArrayList<PublicoAcao>();

			for(AcaoEducacaoPublico item : acaoEducacaoPublicos) {
				publicos.add(item.getPublicoAcao());
			}

			return publicos;
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}

	/**
	 *
	 */
	private List<AcaoEducacaoPublico> getAcaoEducacaoPublicos(AcaoEducacao model, List<PublicoAcao> publico) throws SGIException {
		try {
			List<AcaoEducacaoPublico> acaoEducacaoPublicos = new ArrayList<AcaoEducacaoPublico>();

			for(PublicoAcao item : publico) {
				AcaoEducacaoPublico registro = new AcaoEducacaoPublico();
				registro.setAcaoEducacao(model);
				registro.setPublicoAcao(item);
				acaoEducacaoPublicos.add(registro);
			}

			return acaoEducacaoPublicos;
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}

	/**
	 *
	 */
	@Override
	public List<AcaoEducacaoPublico> getAcaoEducacaoPublicos(AcaoEducacao model) throws SGIException {
		try {
			return dao.<AcaoEducacaoPublico> runNamedQuery("AcaoEducacaoPublico.findAllByAcaoEducacao")
					.setParam("acaoEducacao", model).getResultList();
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}

	/**
	 *
	 */
	private void deleteAcaoEducacaoPublicos(AcaoEducacao model) throws SGIException {
		try {
			dao.deleteCollection(model, AcaoEducacaoPublico.class);
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
		model.getAcaoEducacaoPublicos().clear();
	}

	/**
	 *
	 */
	private void insertAcaoEducacaoPublicos(AcaoEducacao model, List<AcaoEducacaoPublico> list) throws SGIException {
		deleteAcaoEducacaoPublicos(model);

		for (AcaoEducacaoPublico item : list) {
			item.setAcaoEducacao(model);
			if (!model.getAcaoEducacaoPublicos().contains(item)) {
				model.getAcaoEducacaoPublicos().add(item);
			}
		}
	}

	/**
	 *
	 */
	@Override
	public List<MotivacaoAcao> getMotivacoesAcao(AcaoEducacao model) throws SGIException {
		try {
			List<AcaoEducacaoMotivacao> acaoEducacaoMotivacoes = this.getAcaoEducacaoMotivacoes(model);
			List<MotivacaoAcao> motivacoes = new ArrayList<MotivacaoAcao>();

			for(AcaoEducacaoMotivacao item : acaoEducacaoMotivacoes) {
				motivacoes.add(item.getMotivacaoAcao());
			}

			return motivacoes;
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}

	/**
	 *
	 */
	private List<AcaoEducacaoMotivacao> getAcaoEducacaoMotivacoes(AcaoEducacao model, List<MotivacaoAcao> motivacoes) throws SGIException {
		try {
			List<AcaoEducacaoMotivacao> acaoEducacaoMotivacoes = new ArrayList<AcaoEducacaoMotivacao>();

			for(MotivacaoAcao item : motivacoes) {
				AcaoEducacaoMotivacao registro = new AcaoEducacaoMotivacao();
				registro.setAcaoEducacao(model);
				registro.setMotivacaoAcao(item);
				acaoEducacaoMotivacoes.add(registro);
			}

			return acaoEducacaoMotivacoes;
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}

	/**
	 *
	 */
	@Override
	public List<AcaoEducacaoMotivacao> getAcaoEducacaoMotivacoes(AcaoEducacao model) throws SGIException {
		try {
			return dao.<AcaoEducacaoMotivacao> runNamedQuery("AcaoEducacaoMotivacao.findAllByAcaoEducacao")
					.setParam("acaoEducacao", model).getResultList();
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}

	/**
	 *
	 */
	private void deleteAcaoEducacaoMotivacoes(AcaoEducacao model) throws SGIException {
		try {
			dao.deleteCollection(model, AcaoEducacaoMotivacao.class);
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
		model.getAcaoEducacaoMotivacoes().clear();
	}

	/**
	 *
	 */
	private void insertAcaoEducacaoMotivacoes(AcaoEducacao model, List<AcaoEducacaoMotivacao> list) throws SGIException {
		deleteAcaoEducacaoMotivacoes(model);

		for (AcaoEducacaoMotivacao item : list) {
			item.setAcaoEducacao(model);
			if (!model.getAcaoEducacaoMotivacoes().contains(item)) {
				model.getAcaoEducacaoMotivacoes().add(item);
			}
		}
	}

	/**
	 *
	 */
	@Override
	public List<TematicaAcao> getTematicasAcao(AcaoEducacao model) throws SGIException {
		try {
			List<AcaoEducacaoTematica> acaoEducacaoTematicas = this.getAcaoEducacaoTematicas(model);
			List<TematicaAcao> tematicasAcao = new ArrayList<TematicaAcao>();

			for(AcaoEducacaoTematica item : acaoEducacaoTematicas) {
				tematicasAcao.add(item.getTematicaAcao());
			}

			return tematicasAcao;
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}

	/**
	 *
	 */
	private List<AcaoEducacaoTematica> getAcaoEducacaoTematicas(AcaoEducacao model, List<TematicaAcao> tematicas) throws SGIException {
		try {
			List<AcaoEducacaoTematica> acaoEducacaoTematicas = new ArrayList<AcaoEducacaoTematica>();

			for(TematicaAcao item : tematicas) {
				AcaoEducacaoTematica registro = new AcaoEducacaoTematica();
				registro.setAcaoEducacao(model);
				registro.setTematicaAcao(item);
				acaoEducacaoTematicas.add(registro);
			}

			return acaoEducacaoTematicas;
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}

	/**
	 *
	 */
	@Override
	public List<AcaoEducacaoTematica> getAcaoEducacaoTematicas(AcaoEducacao model) throws SGIException {
		try {
			return dao.<AcaoEducacaoTematica> runNamedQuery("AcaoEducacaoTematica.findAllByAcaoEducacao")
					.setParam("acaoEducacao", model).getResultList();
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}

	/**
	 *
	 */
	private void deleteAcaoEducacaoTematicas(AcaoEducacao model) throws SGIException {
		try {
			dao.deleteCollection(model, AcaoEducacaoTematica.class);
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
		model.getAcaoEducacaoTematicas().clear();
	}

	/**
	 *
	 */
	private void insertAcaoEducacaoTematicas(AcaoEducacao model, List<AcaoEducacaoTematica> list) throws SGIException {
		deleteAcaoEducacaoTematicas(model);

		for (AcaoEducacaoTematica item : list) {
			item.setAcaoEducacao(model);
			if (!model.getAcaoEducacaoTematicas().contains(item)) {
				model.getAcaoEducacaoTematicas().add(item);
			}
		}
	}

	/**
	 *
	 */
	@Override
	public List<Bacia> getBacias(AcaoEducacao model) throws SGIException {
		try {
			List<AcaoEducacaoBacia> acaoEducacaoBacias = this.getAcaoEducacaoBacias(model);
			List<Bacia> bacias = new ArrayList<Bacia>();

			for(AcaoEducacaoBacia item : acaoEducacaoBacias) {
				bacias.add(item.getBacia());
			}

			return bacias;
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}

	/**
	 *
	 */
	private List<AcaoEducacaoBacia> getAcaoEducacaoBacias(AcaoEducacao model, List<Bacia> bacias) throws SGIException {
		try {
			List<AcaoEducacaoBacia> acaoEducacaoBacias = new ArrayList<AcaoEducacaoBacia>();

			for(Bacia item : bacias) {
				AcaoEducacaoBacia registro = new AcaoEducacaoBacia();
				registro.setAcaoEducacao(model);
				registro.setBacia(item);
				acaoEducacaoBacias.add(registro);
			}

			return acaoEducacaoBacias;
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}

	/**
	 *
	 */
	@Override
	public List<AcaoEducacaoBacia> getAcaoEducacaoBacias(AcaoEducacao model) throws SGIException {
		try {
			return dao.<AcaoEducacaoBacia> runNamedQuery("AcaoEducacaoBacia.findAllByAcaoEducacao")
					.setParam("acaoEducacao", model).getResultList();
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}

	/**
	 *
	 */
	private void deleteAcaoEducacaoBacias(AcaoEducacao model) throws SGIException {
		try {
			dao.deleteCollection(model, AcaoEducacaoBacia.class);
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
		model.getAcaoEducacaoBacias().clear();
	}

	/**
	 *
	 */
	private void insertAcaoEducacaoBacias(AcaoEducacao model, List<AcaoEducacaoBacia> list) throws SGIException {
		deleteAcaoEducacaoBacias(model);

		for (AcaoEducacaoBacia item : list) {
			item.setAcaoEducacao(model);
			if (!model.getAcaoEducacaoBacias().contains(item)) {
				model.getAcaoEducacaoBacias().add(item);
			}
		}
	}

	/**
	 *
	 */
	@Override
	public List<Bioma> getBiomas(AcaoEducacao model) throws SGIException {
		try {
			List<AcaoEducacaoBioma> acaoEducacaoBiomas = this.getAcaoEducacaoBiomas(model);
			List<Bioma> biomas = new ArrayList<Bioma>();

			for(AcaoEducacaoBioma item : acaoEducacaoBiomas) {
				biomas.add(item.getBioma());
			}

			return biomas;
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}

	/**
	 *
	 */
	private List<AcaoEducacaoBioma> getAcaoEducacaoBiomas(AcaoEducacao model, List<Bioma> biomas) throws SGIException {
		try {
			List<AcaoEducacaoBioma> acaoEducacaoBiomas = new ArrayList<AcaoEducacaoBioma>();

			for(Bioma item : biomas) {
				AcaoEducacaoBioma registro = new AcaoEducacaoBioma();
				registro.setAcaoEducacao(model);
				registro.setBioma(item);
				acaoEducacaoBiomas.add(registro);
			}

			return acaoEducacaoBiomas;
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}

	/**
	 *
	 */
	@Override
	public List<AcaoEducacaoBioma> getAcaoEducacaoBiomas(AcaoEducacao model) throws SGIException {
		try {
			return dao.<AcaoEducacaoBioma> runNamedQuery("AcaoEducacaoBioma.findAllByAcaoEducacao")
					.setParam("acaoEducacao", model).getResultList();
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}

	/**
	 *
	 */
	private void deleteAcaoEducacaoBiomas(AcaoEducacao model) throws SGIException {
		try {
			dao.deleteCollection(model, AcaoEducacaoBioma.class);
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
		model.getAcaoEducacaoBiomas().clear();
	}

	/**
	 *
	 */
	private void insertAcaoEducacaoBiomas(AcaoEducacao model, List<AcaoEducacaoBioma> list) throws SGIException {
		deleteAcaoEducacaoBiomas(model);

		for (AcaoEducacaoBioma item : list) {
			item.setAcaoEducacao(model);
			if (!model.getAcaoEducacaoBiomas().contains(item)) {
				model.getAcaoEducacaoBiomas().add(item);
			}
		}
	}

	@Override
	public List<AcaoEducacao> findAllExterno(Pessoa pessoa) throws SGIException {
		return dao.<AcaoEducacao>runNamedQuery("AcaoEducacao.findAllExterno").setParam("proponente", pessoa).getResultList();
	}

	@SuppressWarnings("unchecked")
	public List<AcaoEducacao> findFiltered(Class<AcaoEducacao> clazz, Map<String, Object> filters) {
		String sql = "Select obj from " + clazz.getSimpleName() + " obj ";
		boolean auxWhere = false;

		try {

			for (Map.Entry<String, Object> filter : filters.entrySet()) {
				if (filter.getValue() != null && filter.getValue() != "" ) {
					if (auxWhere == false) {
						sql += " WHERE ";
						auxWhere = true;
					} else {
						sql += " AND ";
					}
					if(filter.getKey().toString().equals("dataCadastro")){
						Date dataCadastro = (Date) filter.getValue();
						if(dataCadastro != null){
							sql += " obj."+ filter.getKey().toString() +" >= :" + filter.getKey().toString()
							+ " AND obj."+ filter.getKey().toString() + " <= :dataFim";
						}
					}
					else if(filter.getKey().toString().equals("motivacoes")) {
						List<MotivacaoAcao> motivacoes = (List<MotivacaoAcao>) filter.getValue();
						for(int i = 0; i < motivacoes.size(); i++){
							if(i != 0){
								sql += " and ";
							}
							sql += "exists (select aem"+ i +".motivacaoAcao.id from AcaoEducacaoMotivacao aem"+ i +" WHERE " + "aem"+ i +".acaoEducacao.id = obj.id and " +
									"aem"+ i +".motivacaoAcao = :" + filter.getKey().toString() + i + ")";
						}
					} else if(filter.getKey().toString().equals("publicosAlvo")) {
						List<PublicoAcao> publicos = (List<PublicoAcao>) filter.getValue();
						for(int i = 0; i < publicos.size(); i++){
							if(i != 0){
								sql += " and ";
							}
							sql += "exists (select aep"+ i +".publicoAcao.id from AcaoEducacaoPublico aep"+ i +" WHERE " + "aep"+ i +".acaoEducacao.id = obj.id and " +
									"aep"+ i +".publicoAcao = :" + filter.getKey().toString() + i + ")";
						}
					} else if(filter.getKey().toString().equals("tematicas")) {
						List<TematicaAcao> tematicas = (List<TematicaAcao>) filter.getValue();
						for(int i = 0; i < tematicas.size(); i++){
							if(i != 0){
								sql += " and ";
							}
							sql += "exists (select aet"+ i +".tematicaAcao.id from AcaoEducacaoTematica aet"+ i +" WHERE " + "aet"+ i +".acaoEducacao.id = obj.id and " +
									"aet"+ i +".tematicaAcao = :" + filter.getKey().toString() + i + ")";
						}
					}
					
					else if(filter.getKey().toString().equals("envolvido")){
						sql += "(obj.proponente = :envolvido ";
						if(filter.getValue() instanceof PessoaJuridica){
							sql += "OR exists (select aepa.pessoaJuridica.id from AcaoEducacaoParceria aepa WHERE aepa.acaoEducacao.id = obj.id and " +
									"aepa.pessoaJuridica = :envolvido)";
						}
						sql += ")";

					} 
					else {
						sql += " obj." + filter.getKey().toString() + " = :" + filter.getKey().toString().replace(".", "");
					}
				}

			}
			sql += " ORDER BY obj.titulo ASC";

			TypedQuery<AcaoEducacao> query = dao.<AcaoEducacao> createQuery(sql, AcaoEducacao.class,
					new DefaultPaging(0, Integer.MAX_VALUE));

			for (Map.Entry<String, Object> filter : filters.entrySet()) {
				if (filter.getValue() != null && filter.getValue() != "" ) {
					if (filter.getKey().toString().equals("id")) {
						query.setParameter(filter.getKey().toString().replace(".", ""), Integer.parseInt((String)filter.getValue()));
					} else if(filter.getKey().toString().equals("motivacoes")) {
						List<MotivacaoAcao> motivacoes = (List<MotivacaoAcao>) filter.getValue();
						for(int i = 0; i < motivacoes.size(); i++){
							query.setParameter(filter.getKey().toString().replace(".", "") + i, motivacoes.get(i));
						}
					} else if(filter.getKey().toString().equals("publicosAlvo")) {
						List<PublicoAcao> publicos = (List<PublicoAcao>) filter.getValue();
						for(int i = 0; i < publicos.size(); i++){
							query.setParameter(filter.getKey().toString().replace(".", "") + i, publicos.get(i));
						}
					} else if(filter.getKey().toString().equals("tematicas")) {
						List<TematicaAcao> tematicas = (List<TematicaAcao>) filter.getValue();
						for(int i = 0; i < tematicas.size(); i++){
							query.setParameter(filter.getKey().toString().replace(".", "") + i, tematicas.get(i));
						}
					} else if (filter.getKey().toString().equals("dataCadastro")) {
						Date dataCadastro = (Date)filter.getValue();
						Date dataFim = DateUtil.formatDateTimeStamp(dataCadastro);
						query.setParameter("dataCadastro", new Date(dataCadastro.getYear(), dataCadastro.getMonth(), dataCadastro.getDate()));
						query.setParameter("dataFim", new Date(dataCadastro.getYear(), dataCadastro.getMonth(), dataCadastro.getDate()));
					} else if(filter.getKey().toString().equals("envolvido")) {
						query.setParameter( "envolvido", filter.getValue() );
					}else {
						query.setParameter(filter.getKey().toString().replace(".", ""), filter.getValue());
					}
				}
			}

			return query.getResultList();

		} catch (SGIException e) {
			e.printStackTrace();
		}
		return null;
	}

	private void setupSave(AcaoEducacao model){
		if(!model.getAreaAbrangencia().equals(AreaAbrangenciaAcao.MUNICIPAL)){
			model.setMunicipoAbrangencia(null);
		}
		if(!model.getAreaAbrangencia().equals(AreaAbrangenciaAcao.INTERNACIONAL) && !model.getAreaAbrangencia().equals(AreaAbrangenciaAcao.REGIONAL)){
			model.setLocal(null);
		}
		if(model.getPermanente() == true){
			model.setDataFim(null);
		}
		if(model.getPeriodica() == false){
			model.setPeriodicidade(null);
		}
		if(!model.getSituacao().equals(SituacaoAcao.CANCELADO) && !model.getSituacao().equals(SituacaoAcao.PARADO)){
			model.setJustificativaParalisacao(null);
			model.setDescricaoJustificativa(null);
		}
	}

	private void validateSave(AcaoEducacao model,
			List<AcaoEducacaoAtividade> acaoEducacaoAtividades,
			List<AcaoEducacaoArquivo> acaoEducacaoArquivos,
			List<AcaoEducacaoParceria> acaoEducacaoParcerias,
			List<AcaoEducacaoPublico> acaoEducacaoPublicos,
			List<AcaoEducacaoMotivacao> acaoEducacaoMotivacoes,
			List<AcaoEducacaoTematica> acaoEducacaoTematicas,
			List<AcaoEducacaoBacia> acaoEducacaoBacias,
			List<AcaoEducacaoBioma> acaoEducacaoBiomas,
			List<AcaoEducacaoDirecionamento> acaoEducacaoDirecionamentos,
			List<AcaoEducacaoParceiro> acaoEducacaoOutrosParceiros) throws SGIException{

		if(model.getProponente() == null){
			throw new SGIErrorException("Proponente - Preenchimento obrigatório.");
		}

		for (AcaoEducacaoParceria obj : acaoEducacaoParcerias) {
			if(obj.getPessoaJuridica().equals(model.getProponente())){
				throw new SGIErrorException("Um Proponente não pode ser Parceiro da mesma Ação de Educação.");
			}
		}

		if(model.getParceria() == true){
			if((acaoEducacaoOutrosParceiros == null || acaoEducacaoOutrosParceiros.size() < 1) && (acaoEducacaoParcerias == null || acaoEducacaoParcerias.size() < 1))
				throw new SGIErrorException("Preencha os dados dos parceiros existentes.");
		}
	}

	@Override
	public AcaoEducacao saveAllLists(AcaoEducacao model,
			List<AcaoEducacaoAtividade> acaoEducacaoAtividades,
			List<AcaoEducacaoArquivo> acaoEducacaoArquivos,
			List<AcaoEducacaoParceria> acaoEducacaoParcerias,
			List<PublicoAcao> publicos,
			List<MotivacaoAcao> motivacoes,
			List<TematicaAcao> tematicas,
			List<Bacia> bacias,
			List<Bioma> biomas,
			List<AcaoEducacaoDirecionamento> acaoEducacaoDirecionamentos,
			List<AcaoEducacaoParceiro> acaoEducacaoOutrosParceiros)
					throws SGIException, SGIWarnException {

		return this.save(
				model,
				acaoEducacaoAtividades,
				acaoEducacaoArquivos,
				acaoEducacaoParcerias,
				this.getAcaoEducacaoPublicos(model, publicos),
				this.getAcaoEducacaoMotivacoes(model, motivacoes),
				this.getAcaoEducacaoTematicas(model, tematicas),
				this.getAcaoEducacaoBacias(model, bacias),
				this.getAcaoEducacaoBiomas(model, biomas),
				acaoEducacaoDirecionamentos,
				acaoEducacaoOutrosParceiros
				);
	}

	/**
	 *
	 */
	@Audited
	@Override
	public AcaoEducacao save(AcaoEducacao model,
			List<AcaoEducacaoAtividade> acaoEducacaoAtividades,
			List<AcaoEducacaoArquivo> acaoEducacaoArquivos,
			List<AcaoEducacaoParceria> acaoEducacaoParcerias,
			List<AcaoEducacaoPublico> acaoEducacaoPublicos,
			List<AcaoEducacaoMotivacao> acaoEducacaoMotivacoes,
			List<AcaoEducacaoTematica> acaoEducacaoTematicas,
			List<AcaoEducacaoBacia> acaoEducacaoBacias,
			List<AcaoEducacaoBioma> acaoEducacaoBiomas,
			List<AcaoEducacaoDirecionamento> acaoEducacaoDirecionamentos,
			List<AcaoEducacaoParceiro> acaoEducacaoOutrosParceiros) throws SGIException {
		try {

			setupSave(model);
			validateSave(model,
					acaoEducacaoAtividades,
					acaoEducacaoArquivos,
					acaoEducacaoParcerias,
					acaoEducacaoPublicos,
					acaoEducacaoMotivacoes,
					acaoEducacaoTematicas,
					acaoEducacaoBacias,
					acaoEducacaoBiomas,
					acaoEducacaoDirecionamentos,
					acaoEducacaoOutrosParceiros
					);
			
			model.setDataCadastro(new Date());
			model.setStatus(StatusAcaoEducacao.INCOMPLETA);
			model = super.save(model);

			insertAcaoEducacaoAtividades(model, acaoEducacaoAtividades);

			insertAcaoEducacaoArquivos(model, acaoEducacaoArquivos);

			if(model.getParceria() == false){
				acaoEducacaoParcerias = new ArrayList<AcaoEducacaoParceria>();
				acaoEducacaoOutrosParceiros = new ArrayList<AcaoEducacaoParceiro>();
			}

			insertAcaoEducacaoParcerias(model, acaoEducacaoParcerias);

			insertAcaoEducacaoPublicos(model, acaoEducacaoPublicos);

			insertAcaoEducacaoMotivacoes(model, acaoEducacaoMotivacoes);

			insertAcaoEducacaoTematicas(model, acaoEducacaoTematicas);

			insertAcaoEducacaoBacias(model, acaoEducacaoBacias);

			insertAcaoEducacaoBiomas(model, acaoEducacaoBiomas);

			insertAcaoEducacaoDirecionamentos(model, acaoEducacaoDirecionamentos);

			insertAcaoEducacaoParceiros(model, acaoEducacaoOutrosParceiros);

			enviaEmailAcaoEducacao(model);

			return model;
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}

	/**
	 * 
	 */
	@Override
	public List<PessoaJuridica> getPessoaJuridicas(AcaoEducacao model) throws SGIException {
		try {
			List<PessoaJuridica> pairs = new ArrayList<PessoaJuridica>();
			for (AcaoEducacaoParceria item : getAcaoEducacaoParcerias(model)) {
				pairs.add(item.getPessoaJuridica());
			}
			return pairs;
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}

	/**
	 * 
	 */
	@Override
	public List<AcaoEducacaoDirecionamento> getAcaoEducacaoDirecionamentos(AcaoEducacao model) throws SGIException {
		try {
			return dao.<AcaoEducacaoDirecionamento> runNamedQuery("AcaoEducacaoDirecionamento.findAllByAcaoEducacao")
					.setParam("acaoEducacao", model).getResultList();
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}

	/**
	 * 
	 */
	@Override
	public List<DirecionamentoAcao> getDirecionamentoAcoes(AcaoEducacao model) throws SGIException {
		try {
			List<DirecionamentoAcao> pairs = new ArrayList<DirecionamentoAcao>();
			for (AcaoEducacaoDirecionamento item : getAcaoEducacaoDirecionamentos(model)) {
				pairs.add(item.getDirecionamentoAcao());
			}
			return pairs;
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}

	/**
	 * 
	 */
	private void deleteAcaoEducacaoDirecionamentos(AcaoEducacao model) throws SGIException {
		try {
			dao.deleteCollection(model, AcaoEducacaoDirecionamento.class);
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
		model.getAcaoEducacaoDirecionamentos().clear();
	}

	/**
	 * 
	 */
	private void insertAcaoEducacaoDirecionamentos(AcaoEducacao model, List<AcaoEducacaoDirecionamento> list) throws SGIException {
		deleteAcaoEducacaoDirecionamentos(model);

		for (AcaoEducacaoDirecionamento item : list) {
			item.setAcaoEducacao(model);
			if (!model.getAcaoEducacaoDirecionamentos().contains(item)) {
				model.getAcaoEducacaoDirecionamentos().add(item);
			}
		}
	}

	/**
	 * 
	 */
	@Override
	public List<AcaoEducacaoParceiro> getAcaoEducacaoParceiros(AcaoEducacao model) throws SGIException {
		try {
			return dao.<AcaoEducacaoParceiro> runNamedQuery("AcaoEducacaoParceiro.findAllByAcaoEducacao")
					.setParam("acaoEducacao", model).getResultList();
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}

	/**
	 * 
	 */
	private void deleteAcaoEducacaoParceiros(AcaoEducacao model) throws SGIException {
		try {
			dao.deleteCollection(model, AcaoEducacaoParceiro.class);
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
		model.getAcaoEducacaoParceiros().clear();
	}

	/**
	 * 
	 */
	private void insertAcaoEducacaoParceiros(AcaoEducacao model, List<AcaoEducacaoParceiro> list) throws SGIException {
		deleteAcaoEducacaoParceiros(model);

		for (AcaoEducacaoParceiro item : list) {
			item.setAcaoEducacao(model);
			if (!model.getAcaoEducacaoParceiros().contains(item)) {
				model.getAcaoEducacaoParceiros().add(item);
			}
		}
	}
	/**
	 * @author Jeferson Job (jrdsantos)
	 */
	
	private void enviaEmailAcaoEducacao(AcaoEducacao model) throws SGIException {
		try{
			MailSenderUtil mail = new MailSenderUtil("","");
			
			String emailsDestinatario = XContext.VariableModule.getVariableByName("EMAIL.INFORMACAO.CADASTRO.ACAO.EDUCACAO.AMBIENTAL");
			String messageTemplate;
			if(model.getId() == null){
				messageTemplate = mail.templateFromFile("/sisea/template/conclusao.html");
				mail.setSubject("NOVO CADASTRO - SisEA/MS");
			}
			else{
				messageTemplate = mail.templateFromFile("/sisea/template/conclusaoedit.html");
				mail.setSubject("ALTERAÇÃO - SisEA/MS");
			}
			

			// Prepara o texto e template do e-mail
			Map<String, Object> map = new HashMap<String, Object>();
			mail.addEmail(emailsDestinatario);
			String titulo = new String(model.getTitulo().getBytes("UTF-8"), "ISO-8859-1");
			String proponente = new String(model.getProponente().getNomePessoa().getBytes("UTF-8"), "ISO-8859-1");
			
			map.put("ACAOEDUCACAO.TITULO", titulo);
			map.put("ACAOEDUCACAO.PROPONENTE", proponente);
			map.put("SERVER.HOST", mail.getHostName());
			String messageBody = XMail.transformMailTemplate(messageTemplate,map);
			mail.setMessage(messageBody);
			mail.send();
		} catch (Exception e) {
			e.printStackTrace();
			throw new SGIWarnException(
					"Ocorreu um erro durante o envio do e-mail de confirmação. "
							+ e.getMessage()+" .");
		}
	}

	@Override
	public void validaDataAcaoDeEducacao(
			AcaoEducacaoAtividade acaoEducacaoAtividade) throws SGIErrorException{
		if (DateUtil.compare(acaoEducacaoAtividade.getDataInicial(), acaoEducacaoAtividade.getDataFinal())>0) {
			throw new SGIErrorException("A Data Final não pode ser menor que a Data Inicial.");
		}
	}
}