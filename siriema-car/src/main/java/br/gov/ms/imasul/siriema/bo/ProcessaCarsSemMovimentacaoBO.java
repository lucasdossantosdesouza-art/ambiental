package br.gov.ms.imasul.siriema.bo;

import br.com.nexen.xfweb.mail.XMail;
import br.com.nexen.xfweb.util.XContext;
import br.gov.ms.imasul.siriema.domain.SituacaoCar;
import br.gov.ms.imasul.siriema.domain.SituacaoPendencia;
import br.gov.ms.imasul.siriema.domain.TipoPendenciaProcessoAdministrativo;
import br.gov.ms.imasul.siriema.entity.*;
import br.gov.ms.imasul.siriema.mail.MailSenderUtil;
import br.gov.ms.imasul.siriema.repository.CarRepository;
import br.gov.ms.imasul.siriema.repository.ProcessaCarsSemMovimentacaoRepository;
import br.gov.ms.imasul.siriema.repository.ProcessoAdministrativoRepository;
import br.gov.ms.sgi.crud.bo.BaseBO;
import br.gov.ms.sgi.crud.exception.SGIErrorException;
import br.gov.ms.sgi.crud.exception.SGIException;

import javax.ejb.EJB;
import javax.ejb.LocalBean;
import javax.ejb.Stateless;
import javax.inject.Inject;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Stateless
@LocalBean
public class ProcessaCarsSemMovimentacaoBO extends BaseBO<CAR> {

	@EJB
	ICarBO carBO;

	@EJB
	IProcessoAdministrativoPendenciaBO processoAdministrativoPendenciaBO;

	@Inject
	ProcessaCarsSemMovimentacaoRepository processaCarsSemMovimentacaoRepository;

	@Inject
	private ProcessoAdministrativoRepository processoAdministrativoRepository ;

	private StringBuilder mensagem;

	public ProcessaCarsSemMovimentacaoBO() {
		mensagem = new StringBuilder("");
	}

	public void processaCarsSemMovimentacao() {
		List<CAR> carsSemmMovimentacao = transformIdCarForCar(processaCarsSemMovimentacaoRepository
				.getAllCarsComCompensacaoSemMovimentacao());
		for (CAR car : carsSemmMovimentacao) {
			mensagem.append(criaPendencia(car));
			mensagem.append(alterarParaPendente(car));
			mensagem.append(enviaEmailParticipesCAR(car));
		}
		
		if (mensagem != null && !mensagem.toString().isEmpty()) {
			throw new SGIErrorException(mensagem.toString());
		}

	}

	private String enviaEmailParticipesCAR(CAR car) {
		ProcessoAdministrativo processo = new ProcessoAdministrativo();
		processo.setId(car.getId());
		StringBuilder retorno = new StringBuilder(""); 
		
		for (ProcessoAdministrativoParticipe participe : processoAdministrativoRepository.getParticipesByProcessoAdministrativo(processo)){
			try {
				retorno.append(enviaEmail(participe.getPessoa(), car));
			} catch (Exception e) {
				retorno.append("Não foi possível enviar email para o Participe: "
								+ participe.getPessoa().getNomePessoa());
			}
		}
		return retorno.toString();
	}

	private String enviaEmail(Pessoa pessoa, CAR car) throws Exception {
		try {
			if (pessoa == null) {
				throw new SGIErrorException("Pessoa Não encontrada!");
			}

			if (pessoa.getEmail() == null || pessoa.getEmail().isEmpty()) {
				return "";
			}
			MailSenderUtil mail = new MailSenderUtil("", "");

			String messageTemplate = mail
					.templateFromFile("car/templates/carsemmovimentacao.html");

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
			return "";
		} catch (Exception e) {
			return "Ocorreu um erro durante o envio do e-mail de confirmação para o endereão "
							+ "<"
							+ (pessoa != null ? pessoa.getEmail() : "INCORRETO")
							+ "> .";
		}
	}

	private String criaPendencia(CAR car) throws SGIException{
		if (!temPendenciaCRAEAberta(car)) {

			ProcessoAdministrativoPendencia pendencia = new ProcessoAdministrativoPendencia();
			pendencia.setProcessoAdministrativo(car);
			pendencia.setSituacao(SituacaoPendencia.ABERTA);
			pendencia.setTipo(TipoPendenciaProcessoAdministrativo.DOCUMENTAL);
			pendencia.setTitulo("Compensasão de Reserva Legal por TCRAE");
			pendencia
					.setDescricao("Por favor, edite/retifique seu CAR, acesse a aba \"Regularização de Passivo\" "
							+ "remova a Compensasão de TCRAE e a insira uma nova informando os dados exigidos para "
							+ "efetuar uma Compensasão de Reserva Legal.");
			try {
				processoAdministrativoPendenciaBO.save(pendencia);
				
			} catch (Exception e) {
				return "Erro ao inserir Pendencia ao car " + car.getNumero();
			}
		}
		return "";
	}
	
	private String alterarParaPendente(CAR car) {
		try {
			
			CarRepository carRepository = new CarRepository();
			car = carRepository.findById(car.getId());
			if (!car.getSituacaoCar().equals(SituacaoCar.PENDENTE)) {
				car.setSituacaoCar(SituacaoCar.PENDENTE);
				carBO.save(car);
			}
			return "";
		} catch (Exception e) {
			return "Erro ao alterar CAR para pendente " + car.getNumero();
		}
	}

	private boolean temPendenciaCRAEAberta(CAR car) {
		List<ProcessoAdministrativoPendencia> pendenciasAberta = getPendenciasDocumentais(car);

		if (pendenciasAberta != null && !pendenciasAberta.isEmpty()) {
			for (ProcessoAdministrativoPendencia pap : pendenciasAberta) {
				if (pap.getTitulo().contains("TCRAE")) {
					return true;
				}
			}
		}
		return false;
	}

	private List<ProcessoAdministrativoPendencia> getPendenciasDocumentais(
			CAR car) {
		return carBO.getPendenciaByProcessoAdministrativoAndTipo(car,
						TipoPendenciaProcessoAdministrativo.DOCUMENTAL);
	}

	public List<CAR> transformIdCarForCar(List<Object> listId) {
		List<CAR> listaCars = new ArrayList<>();
		for (Object object : listId) {
			CAR car = new CAR();
			car.setId(Integer.parseInt(object.toString()));
			listaCars.add(car);
		}
		return listaCars;
	}
}
