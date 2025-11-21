package br.gov.ms.imasul.siriema.bo;

import br.com.nexen.xfweb.mail.XMail;
import br.com.nexen.xfweb.util.XContext;
import br.gov.ms.imasul.siriema.bo.rule.ContaCorrenteTCRAEBO;
import br.gov.ms.imasul.siriema.domain.ClasseAreaImovel;
import br.gov.ms.imasul.siriema.domain.SituacaoPendencia;
import br.gov.ms.imasul.siriema.domain.TipoAlternativaCompensacaoCar;
import br.gov.ms.imasul.siriema.domain.TipoPendenciaProcessoAdministrativo;
import br.gov.ms.imasul.siriema.entity.*;
import br.gov.ms.imasul.siriema.exception.SaldoMovimentacaoInvalidoException;
import br.gov.ms.imasul.siriema.mail.MailSenderUtil;
import br.gov.ms.imasul.siriema.repository.CarAreaImovelRepository;
import br.gov.ms.imasul.siriema.repository.ProcessaCarsSemContaCorrenteDeCRAERepository;
import br.gov.ms.sgi.crud.bo.BaseBO;
import br.gov.ms.sgi.crud.exception.SGIErrorException;
import br.gov.ms.sgi.crud.exception.SGIWarnException;
import org.codehaus.jettison.json.JSONException;

import javax.ejb.EJB;
import javax.ejb.LocalBean;
import javax.ejb.Stateless;
import javax.enterprise.inject.Default;
import javax.inject.Inject;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Default
@Stateless
@LocalBean
public class ProcessaCarsSemContaCorrenteDeCRAEBO extends BaseBO<CAR> {

	@Inject
	CarAreaImovelRepository carAreaImovelRepository;

	@EJB
	ICarBO carBO;

	@EJB
	IProcessoAdministrativoPendenciaBO processoAdministrativoPendenciaBO;

	@Inject
	ProcessaCarsSemContaCorrenteDeCRAERepository processaCarsSemContaCorrenteDeCRAERepository;

	@Inject
	ContaCorrenteTCRAEBO contaCorrenteTCRAEBO;

	public void processaCARsSemContaCorrenteTCRAE(){
		List<CAR> carsSemContaCorrente = new ArrayList<>();//processaCarsSemContaCorrenteDeCRAERepository.getAllCarsComCRAESemContaCorrente();
		for(CAR car: carsSemContaCorrente){
			try {
				Map<ClasseAreaImovel, AreaImovel> feicoes = carAreaImovelRepository.getMapFeicoes(car);
				
				if(feicoes != null){ // && !feicoes.containsKey(ClasseAreaImovel.AREA_PARA_CONSTITUICAO_DE_CRAE
					criaContasCorrentes(feicoes, TipoAlternativaCompensacaoCar.AQUISICAO_DE_COTA_DE_RESERVA_AMBIENTAL_ESTADUAL_CRAE);
					criaPendencia(car);
					enviaEmailParticipesCAR(car);
				}
			} catch (Exception e) {
				e.printStackTrace();
				throw new SGIErrorException("Ocorreu durante o processamento do CAR: "+car.getNumero()+". Erro: "+e.getMessage());
			}
		}
	}

	private void enviaEmailParticipesCAR(CAR car) {
		for (ProcessoAdministrativoParticipe participe : car
				.getProcessoAdministrativoParticipes()) {
			try {
				enviaEmail(participe.getPessoa(), car);
			} catch (Exception e) {
				e.printStackTrace();
				throw new SGIErrorException("Não foi possível enviar email para o Participe: "+participe.getPessoa().getNomePessoa());
			}
		}
	}

	private void enviaEmail(Pessoa pessoa, CAR car)
			throws Exception {
		try {
			if (pessoa == null) {
				throw new SGIErrorException("Pessoa Não encontrada!");
			}

			if (pessoa.getEmail() == null || pessoa.getEmail().isEmpty()) {
				return;
			}
			MailSenderUtil mail = new MailSenderUtil("", "");

			String messageTemplate = mail
					.templateFromFile("car/templates/carsemcontacorrentecrae.html");

			Map<String, Object> map = new HashMap<String, Object>();
			map.put("PESSOA.NOME", pessoa.getNomePessoa());
			map.put("CAR.NUMERO", car.getNumero());
			map.put("SERVER.HOST",
					XContext.VariableModule.getVariableByName("SERVER.HOST"));

			// Prepara o texto e template do e-mail
			String messageBody = XMail.transformMailTemplate(messageTemplate,
					map);

			mail.addEmail(pessoa.getEmail());
			mail.setSubject("ÓRGÃO AMBIENTAL - CAR");
			mail.setMessage(messageBody);
			mail.send();
		} catch (Exception e) {
			e.printStackTrace();
			throw new SGIWarnException(
					"Ocorreu um erro durante o envio do e-mail de confirmação para o endereão "
							+ "<"
							+ (pessoa != null ? pessoa.getEmail() : "INCORRETO")
							+ "> .");
		}
	}

	private void criaPendencia(CAR car) {
		if(!temPendenciaCRAEAberta(car)){
			ProcessoAdministrativoPendencia pendencia = new ProcessoAdministrativoPendencia();
			pendencia.setProcessoAdministrativo(car);
			pendencia.setSituacao(SituacaoPendencia.ABERTA);
			pendencia.setTipo(TipoPendenciaProcessoAdministrativo.DOCUMENTAL);
			pendencia.setTitulo("Compensasão de Reserva Legal por TCRAE");
			pendencia.setDescricao("Por favor, edite/retifique seu CAR. Acesse a aba Georreferenciamento e preencha a seção Temporariedade do TCRAE e Compensasão de Reserva Legal por TCRAE para efetuar uma Compensasão de Reserva Legal.");
			processoAdministrativoPendenciaBO.save(pendencia);
		}
	}

	private boolean temPendenciaCRAEAberta(CAR car) {
		List<ProcessoAdministrativoPendencia> pendenciasAberta = getPendenciasDocumentais(car);
		
		if(pendenciasAberta != null && !pendenciasAberta.isEmpty()){
			for(ProcessoAdministrativoPendencia pap: pendenciasAberta){
				if(pap.getTitulo().contains("TCRAE")){
					return true;
				}
			}
		}
		return false;
	}

	private List<ProcessoAdministrativoPendencia> getPendenciasDocumentais(CAR car) {
		return carBO.getPendenciaByProcessoAdministrativoAndTipo(car, TipoPendenciaProcessoAdministrativo.DOCUMENTAL);
	}

	private void criaContasCorrentes(
			Map<ClasseAreaImovel, AreaImovel> feicoes,
			TipoAlternativaCompensacaoCar tipoAlternativaCompensacaoCar) {
		List<ContaCorrenteCompensacao> contasCorrente = new ArrayList<ContaCorrenteCompensacao>();

		try {

			contaCorrenteTCRAEBO.geraContaCorrente(feicoes);

		} catch (SaldoMovimentacaoInvalidoException | JSONException
				| IOException e) {
			e.printStackTrace();
		}

		if(contasCorrente == null || contasCorrente.isEmpty()){
			return;
		}
		
		for (ContaCorrenteCompensacao conta : contasCorrente) {
			contaCorrenteTCRAEBO.save(conta);
		}
				
	}
}
