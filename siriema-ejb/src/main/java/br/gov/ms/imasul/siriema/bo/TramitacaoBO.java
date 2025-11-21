package br.gov.ms.imasul.siriema.bo;

import br.gov.ms.imasul.siriema.domain.*;
import br.gov.ms.imasul.siriema.entity.*;
import br.gov.ms.sgi.crud.bo.BaseBO;
import br.gov.ms.sgi.crud.entity.IBaseEntity;
import br.gov.ms.sgi.crud.exception.SGIErrorException;
import br.gov.ms.sgi.crud.exception.SGIException;

import javax.ejb.*;
import javax.enterprise.inject.Default;
import javax.validation.ConstraintViolationException;
import java.util.Date;
import java.util.Iterator;
import java.util.List;

@Default
@Stateless(name= "TramitacaoBO")
@Local(ITramitacaoBO.class)
public class TramitacaoBO extends BaseBO<Tramitacao> implements ITramitacaoBO {

	@EJB IProcessoAdministrativoBO processoAdministrativoBO;

	@TransactionAttribute(TransactionAttributeType.REQUIRES_NEW)
	@Override
	public <E extends IBaseEntity> E saveAndCommit(E model) throws SGIException, ConstraintViolationException {
		return (E) super.save((Tramitacao) model);
	}

	@Override
	public void salvarEncaminhamento(
			List<Tramitacao> listTramitacaoEncaminhamento, PessoaFisica tecnicoLogado)
			throws SGIErrorException {
		
		if(listTramitacaoEncaminhamento.isEmpty()){
			throw new SGIErrorException("Informe os processos para encaminhamento.");
		}
		
		Iterator<Tramitacao> iterator = listTramitacaoEncaminhamento.iterator();
		while(iterator.hasNext()){
			Tramitacao tramitacao = iterator.next();
			
			ProcessoAdministrativo processoAdministrativo = tramitacao.getProcessoAdministrativo();
			Tramitacao tramitacaoAnterior = processoAdministrativo.getTramitacaoAtual();
			tramitacaoAnterior.setDataSaida(new Date());
			
			validaRegrasParaEncaminhamento(processoAdministrativo, tramitacao, tecnicoLogado);
			tramitacao.setDataCriacao(new Date());
			tramitacao.setTipo(TipoTramitacao.NORMAL);
			tramitacao.setSituacao(SituacaoTramitacao.PENDENTE);
			
			tramitacao.setAntecessora(super.save(tramitacaoAnterior));
			tramitacao = super.save(tramitacao);
		}
	}
	
	private void validaRegrasParaEncaminhamento(ProcessoAdministrativo model, Tramitacao tramitacao, PessoaFisica tecnicoLogado){
		String numeroProcesso = model.getNumero();
		
		Tramitacao tramitacaoAtual = model.getTramitacaoAtual();
		
		if(!tecnicoLogado.equals(tramitacaoAtual.getTecnico())){
			throw new SGIErrorException("Você Não Pode Encaminhar o Processo "+numeroProcesso+", pois não é o Técnico Responsável");
		}
		
		if(tramitacaoAtual.getTecnico() == null){
			throw new SGIErrorException("O Processo "+numeroProcesso+" Não Pode Ser Encaminhado, Somente Pode Ser Retido, Pois o Responsável Pelo Mesmo é o Centro de Informação");
		}
		
		if(tramitacao.getEtapa().getTipo().equals(TipoEtapa.ARQUIVO_DEFERIDO)){
			for(ProcessoAdministrativoPendencia pap: model.getProcessoAdministrativoPendencias()){
				if(pap.getSituacao().equals(SituacaoPendencia.ABERTA)){
					throw new SGIErrorException("Você não Pode encaminhar o Processo "+numeroProcesso+", pois o mesmo Apresenta Pendências." );
				}
			}
		}
		
		if(tramitacaoAtual.getDataAceite() == null){
			throw new SGIErrorException("O Processo "+numeroProcesso+" não pode ser encaminhado, pois o mesmo já foi Encaminhado e está Pendente de Aceitação! Para Realizar o Encaminhamento Desejado, Favor CANCELAR o Encaminhamento Anterior através da opção CANCELAR ENCAMINHAMENTO");
		}
	}

	@Override
	public void cancelarEncaminhamento(
			List<Tramitacao> listTramitacaoParaCancelarEncaminhamento)
			throws SGIErrorException {
		
		Iterator<Tramitacao> iterator = listTramitacaoParaCancelarEncaminhamento.iterator();
		while(iterator.hasNext()){
			Tramitacao tramitacao = iterator.next();
			tramitacao.setDataSaida(new Date());
			tramitacao.setParecerRecusa("Encaminhamento Cancelado p/" + tramitacao.getTecnico().getNome());
			tramitacao.setSituacao(SituacaoTramitacao.CANCELADO);
			tramitacao = super.save(tramitacao);
		}
	}

	@Override
	public void salvarAceiteRecusaProcesso(
			List<Tramitacao> listTramitacaoParaAceiteRecusa, PessoaFisica tecnicoLogado)
			throws SGIErrorException {
		
		Iterator<Tramitacao> iterator = listTramitacaoParaAceiteRecusa.iterator();
		while(iterator.hasNext()){
			Tramitacao tramitacao = iterator.next();
			ProcessoAdministrativo processoAdministrativo = tramitacao.getProcessoAdministrativo();
			Tramitacao tramitacaoAntecessora = processoAdministrativo.getTramitacaoAtual();
			tramitacaoAntecessora.setDataSaida(new Date());
			tramitacao.setTecnico(tecnicoLogado);
			if(tramitacao.getSituacao().equals(SituacaoTramitacao.ACEITO)){
				processoAdministrativo.setTramitacaoAtual(tramitacao);
				tramitacao.setAntecessora(super.save(tramitacaoAntecessora));
				tramitacao.setDataAceite(new Date());
				tramitacao.setTipo(TipoTramitacao.NORMAL);
				processoAdministrativo = processoAdministrativoBO.save(processoAdministrativo);
			}else{
				tramitacao.setDataSaida(new Date());
			}
			tramitacao = super.save(tramitacao);
		}
	}
	
	@Override
	public void reterProcesso(Tramitacao model, ProcessoAdministrativo processoAdministrativo, PessoaFisica tecnicoLogado) throws SGIErrorException {
		
		if(!processoAdministrativo.getSituacaoProcesso().equals(SituacaoProcesso.ATIVO)){
			throw new SGIErrorException("Somente processos Ativos podem ser retidos.");
		}
		
		Tramitacao tramitacaoAtual = processoAdministrativo.getTramitacaoAtual();
		if(tramitacaoAtual.getTecnico().equals(tecnicoLogado)){
			throw new SGIErrorException("Você já é o responsável pelo processo.");
		}
		
		if(!tramitacaoAtual.getTecnico().getPropriedadesTecnico().getCentroInformacao()
				.equals(tecnicoLogado.getPropriedadesTecnico().getCentroInformacao())){
			throw new SGIErrorException( "Não é possível Reter o Processo do Centro de Informação "
					+ ( tramitacaoAtual.getTecnico() ).getPropriedadesTecnico().getCentroInformacao().getNome() + " para "
					+ tecnicoLogado.getPropriedadesTecnico().getCentroInformacao().getNome());
		}
		
		if(tramitacaoAtual.getSituacao().equals(SituacaoTramitacao.PENDENTE)){
			tramitacaoAtual.setSituacao(SituacaoTramitacao.CANCELADO);
		}
		tramitacaoAtual.setDataRetencao(new Date());
	
		model.setAntecessora(super.save(tramitacaoAtual));
		model.setTecnico(tecnicoLogado);
		model.setCentroInformacao(tecnicoLogado.getPropriedadesTecnico().getCentroInformacao());
		model.setDataCriacao(new Date());
		model.setDataAceite(new Date());
		model.setTipo(TipoTramitacao.RETENCAO);
		model.setSituacao(SituacaoTramitacao.ACEITO);
		model.setProcessoAdministrativo(processoAdministrativo);
		model.setEtapa(tramitacaoAtual.getEtapa());
		processoAdministrativo.setTramitacaoAtual(super.save(model));
		processoAdministrativoBO.save(processoAdministrativo);
	}
	
	@Override	
	public Tramitacao inicializaTramitacao(ProcessoAdministrativo processoAdministrativo, PessoaFisica tecnico) throws SGIException{
		try {
			Tramitacao tramitacao = new Tramitacao();
			
			Etapa etapa = dao.<Etapa> runNamedQuery("Etapa.findEtapaByFluxoAndTipo")
								.setParam("fluxo", processoAdministrativo.getTipoProcesso().getFluxo())
								.setParam("tipo", TipoEtapa.PRE_PROCESSO)
								.getSingleResult();
			
			tramitacao.setEtapa(etapa);
			tramitacao.setDataCriacao(new Date());
			tramitacao.setDataAceite(new Date());
			tramitacao.setProcessoAdministrativo(processoAdministrativo);
			tramitacao.setSituacao(SituacaoTramitacao.ACEITO);
			tramitacao.setTipo(TipoTramitacao.NORMAL);
			tramitacao.setTecnico(tecnico);
			tramitacao.setCentroInformacao(tecnico.getPropriedadesTecnico().getCentroInformacao());
			tramitacao = super.save(tramitacao);
			return tramitacao;
		} catch (SGIException e) {
			e.printStackTrace();
			throw new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}
}
