package br.gov.ms.imasul.siriema.bo;

import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Map;

import javax.ejb.Local;
import javax.ejb.Stateless;
import javax.enterprise.inject.Default;

import br.gov.ms.imasul.siriema.domain.TipoDestinacaoBem;
import br.gov.ms.imasul.siriema.entity.BemApreendido;
import br.gov.ms.imasul.siriema.entity.DestinacaoBemApreendido;
import br.gov.ms.sgi.crud.annotation.Audited;
import br.gov.ms.sgi.crud.bo.BaseBO;
import br.gov.ms.sgi.crud.dao.query.BaseQuery;
import br.gov.ms.sgi.crud.exception.SGIErrorException;
import br.gov.ms.sgi.crud.exception.SGIException;
import br.gov.ms.sgi.crud.exception.SGIWarnException;

/**
 *
 */
@Default
@Stateless(name = "DestinacaoBemApreendidoBO")
@Local(IDestinacaoBemApreendidoBO.class)
public class DestinacaoBemApreendidoBO extends BaseBO<DestinacaoBemApreendido> implements IDestinacaoBemApreendidoBO {
	
	/**
	 * 
	 */
	@Override
	public List<DestinacaoBemApreendido> getOrderedList() throws SGIException {
		try {
			return dao.<DestinacaoBemApreendido> runNamedQuery("DestinacaoBemApreendido.getOrderedList").getResultList();
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}
	
	/**
	 * 
	 */
	@Override
	public Double getQuantidadeDoadaByBemApreendido(BemApreendido bemApre) throws SGIException {
		try {			
			return (Double) dao.getEntityManager().createNamedQuery("DestinacaoBemApreendido.quantidadeByBemApreendido")
							.setParameter("bemApreendido", bemApre)
								.getSingleResult();
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}
	
	@Override
	public List<DestinacaoBemApreendido> findFiltered(Class<DestinacaoBemApreendido> clazz, Map<String, Object> filters) {

		String sql = "SELECT obj FROM " + clazz.getSimpleName() + " obj Where 1=1 ";
		
		try {
		
		
		
				for (Map.Entry<String, Object> filter : filters.entrySet()) {
					
					if (filter.getValue() != null && filter.getValue() != "") {
						
						if (filter.getKey().toString().equals("bemApreendido.id")) {
							sql += " AND obj." + filter.getKey().toString() + " LIKE :" + filter.getKey().toString().replace(".", "");
						}else if (filter.getKey().toString().equals("dataEmissaoInicio")) {
							sql += " AND obj.data >= :dataEmissaoInicio";
						} else if (filter.getKey().toString().equals("dataEmissaoFim")) {
							sql += " AND obj.data <= :dataEmissaoFim";
						}else {
							sql += " AND obj."+filter.getKey().toString()+" = :"+filter.getKey().toString().replace(".", "");
						}
					
					}
				}
				
				sql += " ORDER BY obj.data DESC";
				
				BaseQuery<DestinacaoBemApreendido> query = dao.<DestinacaoBemApreendido> runQuery(sql);
		
				for (Map.Entry<String, Object> filter : filters.entrySet()) {
					if (filter.getValue() != null) {
						if (filter.getKey().toString().equals("bemApreendido.id")) {
							query.setParam(filter.getKey().toString().replace(".", ""), "%"+filter.getValue()+"%");
						}else if (filter.getKey().toString().equals("dataEmissaoInicio")) {
							Calendar calendarInicio = Calendar.getInstance();  
							calendarInicio.setTime((Date)filter.getValue()); //colocando o objeto Date no Calendar  
							calendarInicio.set(Calendar.HOUR_OF_DAY, 0); //zerando as horas, minuots e segundos..  
							calendarInicio.set(Calendar.MINUTE, 0);  
							calendarInicio.set(Calendar.SECOND, 0);
						    query.setParam(filter.getKey().toString().replace(".", ""), calendarInicio.getTime());
						} else if (filter.getKey().toString().equals("dataEmissaoFim")) {
							Calendar calendarFim = Calendar.getInstance();  
							calendarFim.setTime((Date)filter.getValue()); //colocando o objeto Date no Calendar  
							calendarFim.set(Calendar.HOUR_OF_DAY, 23); //zerando as horas, minuots e segundos..  
							calendarFim.set(Calendar.MINUTE, 59);  
							calendarFim.set(Calendar.SECOND, 59);
						    query.setParam(filter.getKey().toString().replace(".", ""), calendarFim.getTime());
						}else{
							query.setParam(filter.getKey().toString().replace(".", ""), filter.getValue());
						}
					}
				}
			
				return query.getResultList();
		
			}catch (SGIException e) {
				throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
			}
	}
	
	/**
	 * Método responsável pela inicialização das variáveis e configuração,
	 * assegurando que elas tenham os valores corretos para a chamada do save
	 *
	 * @param model
	 */
	private void setupSave(DestinacaoBemApreendido model){
		//Caso a destinação não seja Doação...
		if (model.getTipoDestinacao() != null && !model.getTipoDestinacao().equals(TipoDestinacaoBem.DOACAO)){
			//Limpando valor do donatário
			model.setDonatario(null);
			//Limpando quantidade doada
			model.setQuantidade(null);
		}
		if(model.getId() == null){
			model.setValida(true);
		}
	}
	
	/**
	 * Validando método save, assegurando que os valores preenchidos sigam as regras de negócio
	 *
	 * @param model
	 * @throws Exception 
	 */
	private void validateSave(DestinacaoBemApreendido model) throws SGIException{
		//Validando se foi selecionado um bem apreendido
		if (model.getBemApreendido() == null){
			throw new SGIErrorException("Bem Apreendido - Preenchimento obrigatório.");
		}
		//Quando é Doação...
		if (model.getTipoDestinacao() != null && model.getTipoDestinacao().equals(TipoDestinacaoBem.DOACAO)){
			//Validando se a Pessoa foi selecionada
			if(model.getDonatario() == null){
				throw new SGIErrorException("Donatário - Preenchimento obrigatório.");
			}
			//Validando quantidade doada que deve ser maior que 0
			if(model.getQuantidade() != null && model.getQuantidade() <= 0){
				throw new SGIErrorException("Quantidade doada - O valor deve ser maior que zero.");
			}
			//Verificando se a quantidade a ser doada somada com a quantidade já doada é maior que a quantidade disponível
			if(model.getValida() == null || model.getValida() == true){
				Double qtdDoada = this.getQuantidadeDoadaByBemApreendido(model.getBemApreendido());
				if(qtdDoada == null){
					qtdDoada = 0.0;
				}
				if(model.getQuantidade() != null){
					qtdDoada += model.getQuantidade();
				}
				//Caso seja uma edição e o novo bem seja o mesmo de antes, desconta quantidade anterior à editada
				if(model.getId() != null){
					DestinacaoBemApreendido modelAntigo = this.findById(DestinacaoBemApreendido.class, model.getId());
					if(modelAntigo != null && modelAntigo.getBemApreendido().equals(model.getBemApreendido()) && modelAntigo.getQuantidade() != null && modelAntigo.getValida() == true){
						qtdDoada = qtdDoada - modelAntigo.getQuantidade();
					}
				}
				if(model.getBemApreendido().getQuantidade() != null && qtdDoada > model.getBemApreendido().getQuantidade()){
					throw new SGIErrorException("A quantidade de doação não pode ultrapassar a quantidade total do Bem Apreendido.");
				}
			}
		}		
	}
	
	@Override
	public DestinacaoBemApreendido cancelarDestinacao(DestinacaoBemApreendido model) throws SGIException {
		if(model.getValida() == false){
			throw new SGIWarnException("Esta destinação já encontra-se Cancelada.");
		}
		model.setValida(false);
		super.save(model);
		return model;
	}
	
	/**
	 * 
	 */
	@Audited
	@Override
	public DestinacaoBemApreendido save(DestinacaoBemApreendido model) throws SGIException {
		try {
			//Validações
			validateSave(model);
			//Inicializando / manipulando atributos
			setupSave(model);

			model = super.save(model);
    	
			return model;
		} catch (Exception e) {
			e.printStackTrace();
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}
	
}