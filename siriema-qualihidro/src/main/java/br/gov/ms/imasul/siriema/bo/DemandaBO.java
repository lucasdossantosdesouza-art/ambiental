package br.gov.ms.imasul.siriema.bo;

import java.util.List;
import java.util.Map;

import javax.ejb.Local;
import javax.ejb.Stateless;

import br.gov.ms.imasul.siriema.entity.Coleta;
import br.gov.ms.imasul.siriema.entity.Demanda;
import br.gov.ms.imasul.siriema.entity.DemandaCliente;
import br.gov.ms.imasul.siriema.entity.DemandaGrupoParametro;
import br.gov.ms.imasul.siriema.entity.DemandaPontoMonitoramento;
import br.gov.ms.imasul.siriema.entity.GrupoParametro;
import br.gov.ms.imasul.siriema.entity.PontoMonitoramento;
import br.gov.ms.sgi.crud.annotation.Audited;
import br.gov.ms.sgi.crud.bo.BaseBO;
import br.gov.ms.sgi.crud.dao.query.BaseQuery;
import br.gov.ms.sgi.crud.exception.SGIErrorException;
import br.gov.ms.sgi.crud.exception.SGIException;
import br.gov.ms.sgi.crud.exception.SGIException.Level;

/**
 *
 */
@Local(IDemandaBO.class)
@Stateless(name = "DemandaBO")
public class DemandaBO extends BaseBO<Demanda> implements IDemandaBO {

	/**
	 *
	 */
	@Override
	public List<DemandaGrupoParametro> getDemandaGrupoParametros(Demanda model) throws SGIException {
		try {
			return dao.<DemandaGrupoParametro> runNamedQuery("DemandaGrupoParametro.findAllByDemanda")
						.setParam("demanda", model).getResultList();
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}

	/**
	 *
	 */
	private void deleteDemandaGrupoParametros(Demanda model) throws SGIException {
		try {
			dao.deleteCollection(model, DemandaGrupoParametro.class);
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
		model.getDemandaGrupoParametros().clear();
	}

	/**
	 *
	 */
	private void insertDemandaGrupoParametros(Demanda model, List<GrupoParametro> list) throws SGIException {
		deleteDemandaGrupoParametros(model);

		for (GrupoParametro item : list) {
			DemandaGrupoParametro obj = new DemandaGrupoParametro();
			obj.setDemanda(model);
			obj.setGrupoParametro(item);
			if (!model.getDemandaGrupoParametros().contains(obj)) {
				model.getDemandaGrupoParametros().add(obj);
			}
		}
		if (model.getDemandaGrupoParametros().isEmpty()) {
			throw new SGIErrorException("Pelo menos um item Grupo de Parâmetro deve ser associado.");
		}
	}

	/**
	 *
	 */
	@Override
	public List<DemandaCliente> getDemandaClientes(Demanda model) throws SGIException {
		try {
			return dao.<DemandaCliente> runNamedQuery("DemandaCliente.findAllByDemanda")
						.setParam("demanda", model).getResultList();
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}

	/**
	 *
	 */
	private void deleteDemandaClientes(Demanda model) throws SGIException {
		try {
			dao.deleteCollection(model, DemandaCliente.class);
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
		model.getDemandaClientes().clear();
	}

	/**
	 *
	 */
	private void insertDemandaClientes(Demanda model, List<DemandaCliente> list) throws SGIException {
		deleteDemandaClientes(model);

		for (DemandaCliente item : list) {
			validateAddCliente(item, model.getDemandaClientes());
			item.setDemanda(model);
			if (!model.getDemandaClientes().contains(item)) {
				model.getDemandaClientes().add(item);
			}
		}
		if (model.getDemandaClientes().isEmpty()) {
			throw new SGIErrorException("Pelo menos um item Cliente deve ser associado.");
		}
	}

	/**
	 *
	 */
	@Override
	@Audited
	public Demanda save(Demanda model,
		List<GrupoParametro> list,
		List<DemandaCliente> demandaClientes,
		Coleta coletaPlanoMonitoramento) throws SGIException {
		try {
			model = super.save(model);
			insertDemandaGrupoParametros(model, list);
			insertDemandaClientes(model, demandaClientes);
			associaDemandaAoPlanoMonitoramento(coletaPlanoMonitoramento,demandaClientes);
			return model;
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}

	private void associaDemandaAoPlanoMonitoramento(
			Coleta coletaPlanoMonitoramento,
			List<DemandaCliente> demandaClientes) throws SGIException {
		if (coletaPlanoMonitoramento != null) {
			List<DemandaPontoMonitoramento> demandasDoPlanoMonitoramento = coletaPlanoMonitoramento
					.getPontoMonitoramento().getDemandas();//demandas que já estão cadastradas no Plano de Monitoramento
			for (DemandaCliente demandaCliente : demandaClientes) {//demandaClientes são as demandas novas que vem da Tela;
				for (DemandaPontoMonitoramento demandaDoPlano : demandasDoPlanoMonitoramento) {
					for(DemandaGrupoParametro dgp: demandaDoPlano.getDemanda().getDemandaGrupoParametros()){
						for(DemandaGrupoParametro dgp2: demandaCliente.getDemanda().getDemandaGrupoParametros()){
							if(dgp2.getGrupoParametro().equals(dgp.getGrupoParametro())){
								throw new SGIException(
										"Esta Coleta já está associada a este Ponto de Monitoramento",
										Level.ERROR);
							}
						}
					}
					
					DemandaPontoMonitoramento novaDemandaPontoMonitoramento = new DemandaPontoMonitoramento(
							coletaPlanoMonitoramento.getPontoMonitoramento(),
							demandaCliente.getDemanda(), false);
					dao.insert(novaDemandaPontoMonitoramento);
				}
			}

		}
	}

	/**
	 *
	 */
	@Override
	public List<Demanda> autoCompleteDemanda(String nome) throws SGIException, Exception {
		if (nome.length() > 0 && !nome.equals("")) {
			return dao.<Demanda>runNamedQuery("Demanda.findAllByNomeAutoComplete").setParam("nome", "%"+nome+"%").getResultList();
		} else {
			throw new SGIException("Demanda não encontrada!", Level.WARNING);
		}
	}

	/**
	 *
	 */
	@Override
	@SuppressWarnings("unchecked")
	public List<Demanda> findFiltered(Class<Demanda> clazz, Map<String, Object> filters) throws SGIException {
		String sql = "SELECT obj FROM " + clazz.getSimpleName() + " obj ";
		boolean auxWhere = false;

		try {

			/**
			 *  Itera o HashMap para a criação do sql com as cláusulas de filtro.
			 */
			for (Map.Entry<String, Object> filter : filters.entrySet()) {
				if (filter.getValue() != null && filter.getValue() != "" && (!filter.getKey().toString().equals("tipoPessoa"))) {
					if (auxWhere == false) {
						sql += " WHERE ";
						auxWhere = true;
					} else {
						sql += " AND ";
					}

					//PESQUISA POS GRUPO DE PARAMETROS
					if(filter.getKey().toString().equals("grupoParametros")){
						List<GrupoParametro> grupoParametros = (List<GrupoParametro>) filter.getValue();
						for(int i = 0; i < grupoParametros.size(); i++){
							if(i != 0 ){
								sql += " AND ";
							}
							sql += " EXISTS (SELECT t" + i + ".demanda.id FROM DemandaGrupoParametro t" + i + " WHERE t" + i + ".demanda.id = obj.id AND t" + i + ".grupoParametro = :grupoParametro" + i + ")";
						}
					}else if(filter.getKey().toString().equals("pontoMonitoramento")){
						//PESQUISA POR PONTOS DE MONITORAMENTO
						List<PontoMonitoramento> pontoMonitoramentos = (List<PontoMonitoramento>) filter.getValue();
						for(int i = 0; i < pontoMonitoramentos.size(); i++){
							if(i != 0 ){
								sql += " AND ";
							}
							sql += " EXISTS (SELECT d" + i + ".demanda.id FROM DemandaPontoMonitoramento d" + i + " WHERE d" + i + ".demanda.id = obj.id AND d" + i + ".pontoMonitoramento = :pontoMonitoramento" + i + ")";
						}
					}else if(filter.getKey().toString().equals("identificacaoCliente")){
					//PESQUISA POR CPF / CNPJ / PASSAPORTE DO CLIENTE
						if(filters.containsKey("tipoPessoa")){
							if(filters.get("tipoPessoa").toString().equals("CPF")){
								sql += " EXISTS (SELECT tdc.demanda.id FROM DemandaCliente tdc, PessoaFisica pessoa WHERE tdc.demanda.id = obj.id AND pessoa.id = tdc.pessoa.id AND pessoa.cpf = :identificacaoCliente)";
							}else if(filters.get("tipoPessoa").toString().equals("PASSAPORTE")){
								sql += " EXISTS (SELECT tdc.demanda.id FROM DemandaCliente tdc, PessoaFisica pessoa WHERE tdc.demanda.id = obj.id AND pessoa.id = tdc.pessoa.id AND pessoa.passaporte = :identificacaoCliente)";
							}else if(filters.get("tipoPessoa").toString().equals("CNPJ")){
								sql += " EXISTS (SELECT tdc.demanda.id FROM DemandaCliente tdc, PessoaJuridica pessoa WHERE tdc.demanda.id = obj.id AND pessoa.id = tdc.pessoa.id AND pessoa.cnpj = :identificacaoCliente)";
							}
						}
					}else if(filter.getKey().toString().equals("nomeCliente")){
					//PESQUISA POR NOME DO CLIENTE
						sql += " (" +
								"EXISTS (SELECT tdc1.demanda.id FROM DemandaCliente tdc1, PessoaFisica tpessoa1 WHERE tdc1.demanda.id = obj.id AND tpessoa1.id = tdc1.pessoa.id AND tpessoa1.nome LIKE :nomeCliente) " +
								"OR EXISTS (SELECT tdc2.demanda.id FROM DemandaCliente tdc2, PessoaJuridica tpessoa2 WHERE tdc2.demanda.id = obj.id AND tpessoa2.id = tdc2.pessoa.id AND (tpessoa2.nomeFantasia LIKE :nomeCliente OR tpessoa2.razaoSocial LIKE :nomeCliente))" +
								")";
					}else if(filter.getKey().toString().equals("nome")){
					//PESQUISA POR NOME DA DEMANDA
						sql += " obj." + filter.getKey().toString() + " LIKE :" + filter.getKey().toString().replace(".", "");
					}else{
					//OUTRAS CONSULTAS
						sql += " obj." + filter.getKey().toString() + " = :" + filter.getKey().toString().replace(".", "");
					}
				}
			}
			sql += " ORDER BY obj.nome ASC";

			BaseQuery<Demanda> query = dao.<Demanda> runQuery(sql);

			/**
			 *  Itera o HashMap para a definição dos parâmetros.
			 */
			for (Map.Entry<String, Object> filter : filters.entrySet()) {
				if (filter.getValue() != null) {
					if(filter.getKey().toString().equals("grupoParametros")){
						List<GrupoParametro> grupoParametros = (List<GrupoParametro>) filter.getValue();
						for(int i = 0; i < grupoParametros.size(); i++){
							query.setParam("grupoParametro" + i, grupoParametros.get(i));
						}
					}else if(filter.getKey().toString().equals("pontoMonitoramento")){
						List<PontoMonitoramento> pontoMonitoramentos = (List<PontoMonitoramento>) filter.getValue();
						for(int i = 0; i < pontoMonitoramentos.size(); i++){
							query.setParam("pontoMonitoramento" + i, pontoMonitoramentos.get(i));
						}
					}else if (filter.getKey().toString().equals("nomeCliente") || filter.getKey().toString().equals("nome")){
						query.setParam(filter.getKey().toString().replace(".", ""), "%" + filter.getValue() + "%");
					}else if (!filter.getKey().toString().equals("tipoPessoa")){
						query.setParam(filter.getKey().toString().replace(".", ""), filter.getValue());
					}
				}
			}

			return query.getResultList();

		} catch (SGIException e) {
			e.printStackTrace();
		}

		return null;
	}

	/**
	 * Valida a adição (não adiciona) de um novo cliente na lista
	 * @param Cliente
	 * @param Lista que receberá o cliente
	 * @throws SGIException
	 */
	public void validateAddCliente(DemandaCliente cliente, List<DemandaCliente> list) throws SGIException{
		//Verificando se já existe nome do cliente da lista.
		boolean achou = false;
		int i = 0;
		while(achou == false && i < list.size()){
			if(list.get(i).getNomeOrRazaoSocial().equalsIgnoreCase(cliente.getNomeOrRazaoSocial())){
				achou = true;
			}else{
				i++;
			}
		}
		if(achou == true){
			throw new SGIErrorException("Este cliente já foi adicionado.");
		}
	}

}