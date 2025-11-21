package br.gov.ms.imasul.siriema.bo;

import br.gov.ms.imasul.siriema.domain.*;
import br.gov.ms.imasul.siriema.entity.*;
import br.gov.ms.imasul.siriema.repository.*;
import br.gov.ms.sgi.crud.bo.BaseBO;
import org.apache.commons.collections.CollectionUtils;

import javax.ejb.LocalBean;
import javax.ejb.Stateless;
import javax.inject.Inject;
import java.util.ArrayList;
import java.util.Date;
import java.util.EnumSet;
import java.util.List;

@Stateless
@LocalBean
public class PendenciaTransacaoBO extends BaseBO<ProcessoAdministrativoPendencia> {

	@Inject
	MovimentacaoCompensacaoRepository movimentacaoCompensacaoRepository;

	@Inject
	PendenciaTransacaoRepository pendenciaTransacaoRepository;

	@Inject
	ContaCorrenteCompensacaoRepository contaCorrenteCompensacaoRepository;

	@Inject
	TcraeCarRepository tcraeCarRepository;

	@Inject MovimentacaoCompensacaoBO movimentacaoCompensacaoBO;

	private boolean processaResolucaoPendenciaDocumentalTcraeBeneficiario(CAR car) {
		List<MovimentacaoCompensacao> movimentacaoCompensacoesPendentes = movimentacaoCompensacaoRepository
				.getMovimentacoesByTransacaoPedidoAndCaminhoRelatorio(car);
		return CollectionUtils.isEmpty(movimentacaoCompensacoesPendentes);
	}

	private boolean processaResolucaoPendenciaDocumentalTcraeDoador(CAR car) {
		List<ContaCorrenteCompensacao> contaCorrenteCompensacaoList =
				contaCorrenteCompensacaoRepository.findByCAR(car);

		if(tcraeCarRepository.possuiTermoTcraeAnexado(car)){
			return true;
		}
		if (CollectionUtils.isEmpty(contaCorrenteCompensacaoList)) {
			return true;
		}
		return false;
	}

	private void resolvePendencias(CAR car, List<ProcessoAdministrativoPendencia> pendencias) {

		if (CollectionUtils.isNotEmpty(pendencias)) {
			for (ProcessoAdministrativoPendencia pendencia : pendencias) {
				pendencia.setSituacao(SituacaoPendencia.RESOLVIDA);
				pendencia.setDataFinalizacao(new Date());
				super.save(pendencia);
			}

			if (!existemPendenciasAbertas(car)
					&& !SituacaoCar.APROVADO.equals(car.getSituacaoCar())
					&& !SituacaoCar.INCOMPLETO.equals(car.getSituacaoCar())) {
				car.setSituacaoCar(SituacaoCar.INSCRITO);
			}
		}
	}


	public CAR getPendenciasDeTransacaoParaResolucao(CAR car) {
		List<ProcessoAdministrativoPendencia> pendenciasDoador = new ArrayList<ProcessoAdministrativoPendencia>();
		List<ProcessoAdministrativoPendencia> pendenciasBeneficiario = new ArrayList<ProcessoAdministrativoPendencia>();

		for(ProcessoAdministrativoPendencia processoAdministrativoPendencia: car.getProcessoAdministrativoPendencias()){
			if (processoAdministrativoPendencia.getTipo() != null) {
				if (processoAdministrativoPendencia.getTipo().isPendenciaDeDocumentalTcrae()
						&& SituacaoPendencia.ABERTA.equals(processoAdministrativoPendencia.getSituacao())
						&& processoAdministrativoPendencia.getTitulo().equals(RazaoCompensacao.DOACAO.
						getTituloPendenciaDocumentalTCRAEByRazaoCompensacao(RazaoCompensacao.DOACAO))) {
					pendenciasDoador.add(processoAdministrativoPendencia);
				}
				if (processoAdministrativoPendencia.getTipo().isPendenciaDeDocumentalTcrae()
						&& SituacaoPendencia.ABERTA.equals(processoAdministrativoPendencia.getSituacao())
						&& processoAdministrativoPendencia.getTitulo().equals(RazaoCompensacao.PEDIDO.
						getTituloPendenciaDocumentalTCRAEByRazaoCompensacao(RazaoCompensacao.PEDIDO))
						|| TipoPendenciaProcessoAdministrativo.TRANSACAO_TCRAE.equals(processoAdministrativoPendencia.getTipo())
						&& SituacaoPendencia.ABERTA.equals(processoAdministrativoPendencia.getSituacao())) {
					pendenciasBeneficiario.add(processoAdministrativoPendencia);
				}
				if (TipoPendenciaProcessoAdministrativo.TRANSACAO_TCRLC.equals(processoAdministrativoPendencia.getTipo())
						&& SituacaoPendencia.ABERTA.equals(processoAdministrativoPendencia.getSituacao())) {
					resolvePendenciaTransacaoTCRLC(car);
				}
			}
		}

		if (CollectionUtils.isNotEmpty(pendenciasDoador) && processaResolucaoPendenciaDocumentalTcraeDoador(car)){
			resolvePendencias(car, pendenciasDoador);
		}

		if (CollectionUtils.isNotEmpty(pendenciasBeneficiario) && processaResolucaoPendenciaDocumentalTcraeBeneficiario(car)){
			resolvePendencias(car, pendenciasBeneficiario);
		}

		return car;
	}

	private void resolvePendenciaTransacaoTCRLC(CAR car) {
		if (!existemMovimentacoesTCRLCPendente(car)){
			for (ProcessoAdministrativoPendencia processoAdministrativoPendencia : car.getProcessoAdministrativoPendencias()){
				if (TipoPendenciaProcessoAdministrativo.TRANSACAO_TCRLC.equals(processoAdministrativoPendencia.getTipo())){
					processoAdministrativoPendencia.setSituacao(SituacaoPendencia.RESOLVIDA);
					processoAdministrativoPendencia.setDataFinalizacao(new Date());
					save(processoAdministrativoPendencia);
				}
			}
		}
	}

	private boolean existemMovimentacoesTCRLCPendente(CAR car) {
		List<MovimentacaoCompensacao> movimentacaoCompensacoes = movimentacaoCompensacaoBO.findMovimentacoesByCarAndTipoTCRLC(car);
		for (MovimentacaoCompensacao movimentacaoCompensacao : movimentacaoCompensacoes) {
			 if(SituacaoMovimentoCompensacao.PENDENTE.
					 equals(movimentacaoCompensacao.getSituacaoMovimentoCompensacao())){
			 	return true;
			}
		}
		return false;
	}

	public boolean existemPendenciasAbertas(CAR car){
		return new VerificacoesPendenciaBO().verificaSeDeveFicarPendente(car.getProcessoAdministrativoPendencias());
	}

	public void criaPendencia(MovimentacaoCompensacao movimentacaoCompensacao, CAR carPendente,String detalhesDescricaoPendencia) {
		ProcessoAdministrativoPendencia pendenciaExistente = buscaPendenciaMovimentacao(movimentacaoCompensacao, carPendente);

		if (pendenciaExistente == null) {
			ProcessoAdministrativoPendencia pendencia = new ProcessoAdministrativoPendencia();
			pendencia.setDescricao("<p>"+ movimentacaoCompensacao.getTipoAlternativaCompensacaoCar().getDescricaoPendencia() + "</p>"+ detalhesDescricaoPendencia);
			pendencia.setProcessoAdministrativo(carPendente);
			pendencia.setSituacao(SituacaoPendencia.ABERTA);
			pendencia.setTipo(movimentacaoCompensacao.getTipoAlternativaCompensacaoCar().getTipoPendencia());
			pendencia.setTitulo(movimentacaoCompensacao.getTipoAlternativaCompensacaoCar().getTituloPendencia());
			super.save(pendencia);
		} else {
			pendenciaExistente.setDescricao("<p>"+ movimentacaoCompensacao.getTipoAlternativaCompensacaoCar().getDescricaoPendencia() + "</p>"+ detalhesDescricaoPendencia);
			super.save(pendenciaExistente);
		}
	}

	public String geraDetalhesCarsPendentesCompensacao(List<MovimentacaoCompensacao> movimentacoesPendentes) {
		String texto = "<p><ul>";

		for (MovimentacaoCompensacao movimentacaoCompensacao : movimentacoesPendentes) {
			texto += "<li> "
					+ movimentacaoCompensacao.getCarDestino().getNumero()
					+ " - "
					+ movimentacaoCompensacao.getCarDestino().getRequerente().getNumeroIdentificacao()
					+ " - "
					+ movimentacaoCompensacao.getCarDestino().getRequerente().getNomePessoa()
					+ " - "
					+ movimentacaoCompensacao.getCarDestino().getRequerente().getTelefone()
					+ "</li>";
		}

		texto += "</ul></p>";

		return texto;
	}

	private ProcessoAdministrativoPendencia buscaPendenciaMovimentacao(MovimentacaoCompensacao movimentacaoCompensacao,
																	   CAR carPendente) {
		return pendenciaTransacaoRepository.findAllByProcessoAdministrativoAndTipoAndSituacaoAberta(carPendente,
				movimentacaoCompensacao.getTipoAlternativaCompensacaoCar().getTipoPendencia());
	}

}
