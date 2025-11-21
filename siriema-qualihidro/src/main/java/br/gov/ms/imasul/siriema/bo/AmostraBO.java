package br.gov.ms.imasul.siriema.bo;

import java.util.Iterator;
import java.util.List;

import javax.ejb.EJB;
import javax.ejb.Local;
import javax.ejb.Stateless;

import br.gov.ms.imasul.siriema.dao.ColetaParametroMonitoramentoDAO;
import br.gov.ms.imasul.siriema.domain.SituacaoAmostra;
import br.gov.ms.imasul.siriema.entity.Amostra;
import br.gov.ms.imasul.siriema.entity.Coleta;
import br.gov.ms.imasul.siriema.entity.ColetaParametroMonitoramento;
import br.gov.ms.imasul.siriema.entity.Matriz;
import br.gov.ms.imasul.siriema.entity.ParametroMonitoramento;
import br.gov.ms.imasul.siriema.entity.PlanoMonitoramento;
import br.gov.ms.sgi.crud.annotation.Audited;
import br.gov.ms.sgi.crud.bo.BaseBO;
import br.gov.ms.sgi.crud.exception.SGIErrorException;
import br.gov.ms.sgi.crud.exception.SGIException;



/**
 *
 */
@Local(IAmostraBO.class)
@Stateless(name = "AmostraBO")
public class AmostraBO extends BaseBO<Amostra> implements IAmostraBO {
	
	private static final String NEWLINE = System.getProperty("line.separator");

	@EJB
	private IColetaParametroMonitoramentoBO coletaParametroMonitoramentoBO;
	
	@EJB
	private IPlanoMonitoramentoBO planoMonitoramentoBO;
	
	@EJB
	private ColetaParametroMonitoramentoDAO coletaParametroMonitoramentoDAO;
	
	@EJB
	private IColetaBO coletaBO;
	
	@EJB 
	private IParametroMonitoramentoBO parametroMonitoramentoBO;
	
	@Override
	@Audited
	public Amostra save(Amostra model) throws SGIException {
		try {
			if (!model.isPersistent()) {
				model.setSituacao(SituacaoAmostra.PENDENTE);
				Integer totalAmostrasColeta = coletaBO.getAmostras(model.getColeta()).size();
				model.setOrdem(totalAmostrasColeta++);
			}
			
			return super.save(model);
		} catch (Exception e) {
			logger.error(e);
			throw new SGIErrorException("Não foi possível salvar amostra.");
		}
	}
	
	@Override
	@Audited
	public Amostra saveSemSetarOrdem(Amostra model) throws SGIException {
		try {
			if (!model.isPersistent()) {
				model.setSituacao(SituacaoAmostra.PENDENTE);
			}
			
			return super.save(model);
		} catch (Exception e) {
			logger.error(e);
			throw new SGIErrorException("Não foi possível salvar amostra.");
		}
	}
	
	@Override
	public void linkAmostraColetaParametroMonitoramento(Amostra amostra, List<ColetaParametroMonitoramento> listaColetaParametroMonitoramento) throws SGIException {
		try {
			if (listaColetaParametroMonitoramento != null && !listaColetaParametroMonitoramento.isEmpty()) {
				for (ColetaParametroMonitoramento coletaParametroMonitoramento : listaColetaParametroMonitoramento) {
					coletaParametroMonitoramento.setAmostra(amostra);
					coletaParametroMonitoramentoBO.save(coletaParametroMonitoramento);
				}
			} else {
				throw new SGIErrorException("Parâmetro de monitoramento - Obrigatório.");
			}
		} catch (Exception e) {
			throw new SGIErrorException("Não foi possível salvar a associação de amostra a coleta parâmetro de monitoramento.");
		}
	}
	
	@Override
	public void removeLinkAmostraColetaParametroMonitoramento(List<ColetaParametroMonitoramento> coletasParametroMonitoramento) throws SGIException {
		try {
			if (coletasParametroMonitoramento != null && !coletasParametroMonitoramento.isEmpty()) {
				for (ColetaParametroMonitoramento coletaParametroMonitoramento : coletasParametroMonitoramento) {
					coletaParametroMonitoramento.setAmostra(null);
					coletaParametroMonitoramentoBO.save(coletaParametroMonitoramento);
				}
			}
		} catch (Exception e) {
			throw new SGIErrorException("Erro ao excluir Amostra.");
		}
	}	
	
	@Override
	public void deleteAmostrasByPlano(PlanoMonitoramento planoMonitoramento) throws SGIException {
		try {
			List<Coleta> coletas = planoMonitoramentoBO.getColetas(planoMonitoramento);
			for (Coleta coleta : coletas) {
				deleteAmostrasByColeta(coleta);
			}
		} catch (Exception e) {
			throw new SGIErrorException("Erro ao excluir Amostras.");
		}
	}
	
	@Override
	public void deleteAmostrasByColeta(Coleta coleta) throws SGIException {
		try {
			List<Amostra> amostras = planoMonitoramentoBO.getAllAmostrasByColeta(coleta);
			for (Amostra amostra : amostras) {
				List<ColetaParametroMonitoramento> coletasParametroMonitoramentos = planoMonitoramentoBO.getAllColetasParametroMonitoramentoByAmostra(amostra);
				for (ColetaParametroMonitoramento coletaParametroMonitoramento : coletasParametroMonitoramentos) {
					coletaParametroMonitoramento.setAmostra(null);
					coletaParametroMonitoramentoBO.save(coletaParametroMonitoramento);
				}
				dao.delete(amostra);
			}
		} catch (Exception e) {
			throw new SGIErrorException("Erro ao excluir Amostras.");
		}
	}
	
	@Override
	public List<ColetaParametroMonitoramento> getAllColetasParamentroMonitoramentoByParametrosMatriz(Coleta coleta, List<ParametroMonitoramento> parametrosMonitoramento, Matriz matriz) throws SGIException {
		try {
			if (!parametrosMonitoramento.isEmpty()) {
				String parametrosId = "";
				
				Iterator<ParametroMonitoramento> ipm = parametrosMonitoramento.iterator();
				
				while (ipm.hasNext()) {
					ParametroMonitoramento parametroMonitoramento = (ParametroMonitoramento) ipm.next();
					parametrosId += parametroMonitoramento.getId().toString();
					if (ipm.hasNext()) {
						parametrosId += ", ";
					}
				}
			
				return coletaParametroMonitoramentoDAO.getAllColetaParametroMonitoramentoByParametrosMatriz(coleta, parametrosId, matriz);
			} 
			
			return null;

		} catch (Exception e) {
			throw new SGIErrorException("Não foi possível salvar amostra associadas ao parâmetro de monitoramento.");
		}
	}
	
	@Override
	public List<Amostra> getAllByPlanoMonitoramento(PlanoMonitoramento planoMonitoramento) throws SGIException {
		try {
			return dao.<Amostra> runNamedQuery("Amostra.findAllByPlanoMonitoramento")
						.setParam("planoMonitoramento", planoMonitoramento).getResultList();
		} catch (Exception e) {
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}
	
	@Override
	public void validateListColetaParametroMonitoramentoSelected(
			Amostra model,
			List<ColetaParametroMonitoramento> coletaParametroMonitoramentoTargetList) {
		Boolean erro = false;
		StringBuffer mensagem = new StringBuffer();
		mensagem.append("Todos os Parâmetros de Monitoramento selecionados devem possuir as mesmas características de"
				+ " Matriz, Recipiente e Tipo de Preservação identificadas para a Amostra:" + NEWLINE);

		for(ColetaParametroMonitoramento cpo: coletaParametroMonitoramentoTargetList){
			
			ParametroMonitoramento parametroMonitoramento = cpo.getParametroMonitoramento();
			
			if(!cpo.getMatriz().equals(model.getMatriz())){
				erro = true;
				mensagem.append(" - " + parametroMonitoramento.getNome() + ": não possui a Matriz selecionada." + NEWLINE);
			}
			
			if(!parametroMonitoramentoBO.getRecipienteAmostras(parametroMonitoramento).contains(model.getRecipiente())){
				erro = true;
				mensagem.append(" - " + parametroMonitoramento.getNome() + ": não possui o Recipiente selecionado" + NEWLINE);
			}
			
			if(!parametroMonitoramentoBO.getTipoPreservacaoAmostras(parametroMonitoramento).contains(model.getTipoPreservacao())){
				erro = true;
				mensagem.append(" - " + parametroMonitoramento.getNome() + ": não possui a Preservação selecionada" + NEWLINE);
			}
		}
		
		if (erro) {
			throw new SGIErrorException(mensagem.toString());
		}
	}
	
	@Override
	public Amostra copy(Amostra amostra) throws Exception {
		Amostra newAmostra = new Amostra();
		newAmostra.setCapacidadeTotal(amostra.getCapacidadeTotal());
		newAmostra.setColeta(amostra.getColeta());
		newAmostra.setDisable(amostra.getDisable());
		newAmostra.setJustificativa(amostra.getJustificativa());
		newAmostra.setLaboratorioDestino(amostra.getLaboratorioDestino());
		newAmostra.setMatriz(amostra.getMatriz());
		newAmostra.setNumero(amostra.getNumero());
		newAmostra.setOrdem(amostra.getOrdem());
		newAmostra.setQuantidadeReplicas(amostra.getQuantidadeReplicas());
		newAmostra.setQuantidadeReplicasRecebidas(amostra.getQuantidadeReplicasRecebidas());
		newAmostra.setRecipiente(amostra.getRecipiente());
		newAmostra.setSituacao(amostra.getSituacao());
		newAmostra.setTipoAmostra(amostra.getTipoAmostra());
		newAmostra.setTipoPreservacao(amostra.getTipoPreservacao());
		newAmostra.setUnidade(amostra.getUnidade());
		return newAmostra;
	}
}