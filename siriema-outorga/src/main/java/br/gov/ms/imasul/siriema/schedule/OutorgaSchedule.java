package br.gov.ms.imasul.siriema.schedule;

import br.com.nexen.xfweb.mail.XMail;
import br.gov.ms.imasul.siriema.bo.*;
import br.gov.ms.imasul.siriema.dao.OutorgaDAO;
import br.gov.ms.imasul.siriema.domain.*;
import br.gov.ms.imasul.siriema.entity.*;
import br.gov.ms.imasul.siriema.exception.FalhaEnvioEmailException;
import br.gov.ms.imasul.siriema.mail.MailSenderUtil;
import br.gov.ms.imasul.siriema.util.DateUtil;
import br.gov.ms.imasul.siriema.util.Util;
import br.gov.ms.sgi.crud.dao.IBaseDAO;
import br.gov.ms.sgi.crud.exception.SGIErrorException;
import br.gov.ms.sgi.crud.exception.SGIException;
import org.javers.common.collections.Sets;

import javax.ejb.EJB;
import javax.ejb.LocalBean;
import javax.ejb.Stateless;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.*;

@Stateless
@LocalBean
public class OutorgaSchedule {

	@EJB IBaseDAO dao;
	
	@EJB OutorgaDAO outorgaDAO;

	@EJB
	IProcessoOutorgaBO processoOutorgaBO;

	@EJB
	IPortariaOutorgaBO portariaOutorgaBO;

	@EJB
	IProcessoAdministrativoBO processoAdministrativoBO;

	@EJB
	IProcessoAdministrativoPendenciaBO processoAdministrativoPendenciaBO;

	
	/**
	 *  Verificador diário para identificação das Outorgas que tiveram seu respectivo Boleto identificado como Pago 
	 */
	public void verificaOutorgaBoletoPago() throws SGIException {
		try {
			List<ProcessoAdministrativoBoleto> listProcessoAdministrativoBoleto 
				= getProcessoAdministrativoBoletoBySituacaoOutorgaAndSituacaoUltimoBoleto(SituacaoProcesso.PRE_PROCESSO,SituacaoOutorga.CRIADO,SituacaoPagamentoProcesso.PENDENTE, EnumSet.of(SituacaoBoleto.PAGO, SituacaoBoleto.DUPLICADO));
			for(ProcessoAdministrativoBoleto pab : listProcessoAdministrativoBoleto){
				if(pab.getProcessoAdministrativo() instanceof Outorga) {
					Outorga o = (Outorga) pab.getProcessoAdministrativo();
					o.setDataInicio(new Date());
					o.setSituacaoPagamentoProcesso(SituacaoPagamentoProcesso.PAGO);
					o = dao.<Outorga>update(o);
					String path = "outorga/templates/pospagamento.html";
					enviaEmailParticipesOutorga(o.getProcessoAdministrativoParticipes(), o,path,  "IMASUL::Outorga-MS - Análise Automática");
				}
			}
		} catch (Exception e) {
			System.out.println("@Schedule->Outorga->verificaOutorgaBoletoPago ... ERRO");
			e.printStackTrace();
			return;
		}
		System.out.println("@Schedule->Outorga->verificaOutorgaBoletoPago ... OK");
	}
	
	private List<ProcessoAdministrativoBoleto> getProcessoAdministrativoBoletoBySituacaoOutorgaAndSituacaoUltimoBoleto(SituacaoProcesso situacaoProcesso, SituacaoOutorga situacaoOutorga, 
			SituacaoPagamentoProcesso situacaoPagamentoProcesso, EnumSet<SituacaoBoleto> situacaoBoleto)  throws SGIException {
		try {
			return dao.<ProcessoAdministrativoBoleto> runNamedQuery("Outorga.findAllBySituacaoOutorgaAndSituacaoUltimoBoleto")
					.setParam("situacaoProcesso", situacaoProcesso)
					.setParam("situacaoOutorga", situacaoOutorga)
					.setParam("situacaoPagamentoProcesso", situacaoPagamentoProcesso)
					.setParam("situacaoBoleto", situacaoBoleto)
					.getResultList();
		} catch (Exception e) {
			e.printStackTrace();
			throw new SGIErrorException(e.getMessage());
		}
	}

	private void enviaEmailParticipesOutorga(List<ProcessoAdministrativoParticipe> participes, Outorga model, String path,String subject) throws Exception{
		for(ProcessoAdministrativoParticipe participe : participes){
			enviaEmail(participe.getPessoa(), model, path, subject);
		}
	}
	
	private void enviaEmail(Pessoa pessoa, Outorga model, String path, String subject) throws Exception {
		if(pessoa == null){
			throw new Exception("Pessoa não encontrada!");
		}
		
		if(pessoa.getEmail() == null || pessoa.getEmail().isEmpty()){
			throw new Exception("E-mail não encontrado!");
		}
		try{
			MailSenderUtil mail = new MailSenderUtil("", "");
			
			String messageTemplate = mail.templateFromFile(path);

			Map<String, Object> map = new HashMap<String, Object>();
			map.put("PESSOA.NOME", pessoa.getNomePessoa());
			map.put("OUTORGA.NUMERO", model.getNumero().toString());
			map.put("OUTORGA.TIPO.PROCESSO", model.getTipoProcesso().getNome());
			map.put("OUTORGA.DATA.VENCIMENTO", model.getPortariasOutorga().get(0) != null && !model.getPortariasOutorga().isEmpty() ?
			model.getPortariasOutorga().get(0).getDataValidade() : "" );
			map.put("PESSOA.EMAIL", pessoa.getEmail());
			map.put("SERVER.HOST", mail.getHostName());

			// Prepara o texto e template do e-mail
			String messageBody = XMail.transformMailTemplate(messageTemplate,map);
			
			mail.addEmail(pessoa.getEmail());
			mail.setSubject(subject);
			mail.setMessage(messageBody);
			mail.send();
		}catch (Exception e) {
			e.printStackTrace();
			throw new SGIErrorException("Não foi possível enviar o e-mail de confirmação. Favor contatar o administrador do sistema.");
		}
	}


	public void verificaOutorgaSemPagamento() throws SGIException {
		try {
			// Lista de processos que não foram pagos
			List<Outorga> list = dao
					.<Outorga> runNamedQuery("Outorga.findAllPendentePagamento")
					.setParam("situacaoProcesso", SituacaoProcesso.PRE_PROCESSO)
					.setParam("situacaoOutorga", SituacaoOutorga.CRIADO)
					.setParam("situacaoBoleto", EnumSet.of(SituacaoBoleto.PAGO, SituacaoBoleto.DUPLICADO))
					.getResultList();
			// Cancela os que estouraram o prazo
			for (Outorga outorga : list) {
				if (validaPrazoVencimento(outorga.getDataInicio())) {
					outorga.setSituacaoProcesso(SituacaoProcesso.CANCELADO);
					outorga.setSituacaoOutorga(SituacaoOutorga.CANCELADO);
					outorga.setJustificativaCancelamento("Cancelamento automático em decorrência do vencimento do prazo para pagamento solicitação da Outorga");
					outorga.setDataCancelamento(new Date());
					processoOutorgaBO.verificarAlterarDURHsParaCancelada(outorga, MotivoCancelamentoDeclaracaoUso.VENCIMENTO_BOLETO);
					dao.<Outorga> update(outorga);
					String path = "outorga/templates/cancelamentoprazo.html";
					enviaEmail(outorga.getRequerente(), outorga, path, "IMASUL::Outorga-MS - Análise Automática");
				}
			}
		} catch (Exception e) {
			System.out.println("@Schedule->Outorga->verificaOutorgaSemPagamento ... ERRO");
			e.printStackTrace();
			return;
		}
		System.out.println("@Schedule->Outorga->verificaOutorgaSemPagamento ... OK");
	}
	/**
	 * Valida se a data de entrada não tem mais do que 32 dias da data de hoje
	 * @param dataEntrada
	 * @return @true caso a data tenha mais de 32 dias
	 */
	private boolean validaPrazoVencimento(Date dataEntrada) {
		Date entrada  = DateUtil.add(dataEntrada, 33, Calendar.DAY_OF_MONTH);
		if(DateUtil.compare(entrada, new Date())>0){
			return false;
		}
		return true;
	}


	/**
	 *  Verificador diário para identificar e cancelar os Processos de Outorga que possuem Ofícios de 
	 *  Pendência não respondidos dentro do prazo configurado no Tipo de Processo de Outorga.
	 */
	public void verificarOficioPendenciaVencido() throws SGIException {
		try {

			Map<String, Object> filters = new HashMap<String, Object>();
			filters.put("categoria", CategoriaProcessoAdministrativo.OUTORGA);
			Date dataAtual = new Date();
			Date dataAtualFormatada = Util.format(dataAtual, "dd/MM/yyyy");

			List<OficioPendencia> listOficioPendencia = outorgaDAO.findOficiosOutorgaRecebidos(SituacaoOficioPendencia.ENVIADO);

			for (OficioPendencia oficioPendencia : listOficioPendencia) {
				if(oficioPendencia.getDataVencimento() != null) {
					Outorga outorga = (Outorga) oficioPendencia.getProcessoAdministrativo();
					TipoProcessoOutorga tpo = (TipoProcessoOutorga) outorga.getTipoProcesso();
					Date dataVencimento = Util.format(oficioPendencia.getDataVencimento(), "dd/MM/yyyy");
					if(dataVencimento.before(dataAtualFormatada)) {
						outorga.setSituacaoProcesso(SituacaoProcesso.CANCELADO);
						outorga.setSituacaoOutorga(SituacaoOutorga.CANCELADO);
						outorga.setJustificativaCancelamento("Cancelamento do Processo de Outorga realizado automaticamente pelo sistema devido ao não cumprimento do prazo do Ofício de Pendência.");
						outorga.setDataCancelamento(new Date());
						processoOutorgaBO.verificarAlterarDURHsParaCancelada(outorga, MotivoCancelamentoDeclaracaoUso.NAO_CUMPRIMENTO_OFICIO_PENDENCIA);
						dao.update(outorga);
					}
				}
			}
			try {

				for (OficioPendencia oficioPendencias : listOficioPendencia) {
					if(oficioPendencias.getDataVencimento() != null) {
						Date dataVencimento = Util.format(oficioPendencias.getDataVencimento(), "dd/MM/yyyy");
						if(dataVencimento.before(dataAtualFormatada)) {
							Outorga outorga = (Outorga) oficioPendencias.getProcessoAdministrativo();

							enviaEmailParticipesOutorga(
									outorga.getProcessoAdministrativoParticipes(), outorga,
									"outorga/templates/cancelamentooficioprazo.html",
									"IMASUL::Outorga-MS - Análise Automática");
						}
					}
				}

			}catch (FalhaEnvioEmailException e) {
				e.printStackTrace();
			}

		} catch (Exception e) {
			System.out.println("@Schedule->OUTORGA->verificarOficioPendenciaVencido ... ERRO");
			e.printStackTrace();
			return;
		}
		System.out.println("@Schedule->OUTORGA->verificarOficioPendenciaVencido ... OK");
	}

	/**
	 *  Verificador diário para identificar e Vencer os Processos de Outorga e as Portarias de Outorga que possuem data de vencimento vencida.
	 */
	public void initVerificadorOutorga(){
	    List<Outorga> outorgaComPortariaVencidas = findAllProcessosOutorgasComPortariaVencida();
	    if (outorgaComPortariaVencidas != null && !outorgaComPortariaVencidas.isEmpty()) {
	        vencerProcessosEPortariasECancelarDeclaracoesDeUso(outorgaComPortariaVencidas);
        }
    }

    private List<Outorga>findAllProcessosOutorgasComPortariaVencida() {
	    return processoOutorgaBO.findAllProcessosOutorgasComPortariaVencida(new Date(), SituacaoPortariaOutorga.EMITIDA, SituacaoOutorga.DEFERIDO);
    }

    private void vencerProcessosEPortariasECancelarDeclaracoesDeUso(List<Outorga> outorgas){
	    for (Outorga outorga : outorgas) {
			Outorga outorgaValidacao = processoOutorgaBO.findProcessoPreRequisitoRenovacao(outorga);
	    	if(outorgaValidacao == null || vencerProcessoOutorgaComRenovacaoVinculada(outorgaValidacao)){
				vencerProcesso(outorga);
				vencerPortarias(outorga);
				cancelarDeclaracoesDeUsoOutorga(outorga);
				processoOutorgaBO.save(outorga);
			}
        }

    }

	private boolean vencerProcessoOutorgaComRenovacaoVinculada(Outorga outorga){
		return !Sets.asSet(SituacaoPagamentoProcesso.PAGO, SituacaoPagamentoProcesso.ISENTO).contains(outorga.getSituacaoPagamentoProcesso())
				&& !Sets.asSet(SituacaoOutorga.CRIADO, SituacaoOutorga.RECUSADO, SituacaoOutorga.PENDENTE, SituacaoOutorga.EM_RETIFICACAO).contains(outorga.getSituacaoOutorga());
	}

	private void cancelarDeclaracoesDeUsoOutorga(Outorga outorga) {
		if (outorga.getOutorgaDeclaracoesUso() != null && !outorga.getOutorgaDeclaracoesUso().isEmpty()) {
			for (ProcessoOutorgaDeclaracaoUso processoOutorgaDeclaracaoUso : outorga.getOutorgaDeclaracoesUso()) {
				processoOutorgaDeclaracaoUso.getDeclaracaoUso().setSituacao(SituacaoDeclaracaoUso.CANCELADA);

			}
		}
	}

	private void vencerProcesso(Outorga outorga) {
	    outorga.setSituacaoOutorga(SituacaoOutorga.VENCIDA);
    }

    private void vencerPortarias(Outorga outorga) {
		for (PortariaOutorga portariaOutorga : outorga.getPortariasOutorga()) {
			portariaOutorga.setSituacao(SituacaoPortariaOutorga.VENCIDA);
			portariaOutorga.setDataVencimento(new Date());
			portariaOutorga.setMotivoVencimento("Vencimento do Processo e Portaria de Outorga, bem como Cancelamento das Declarações" +
					" de Uso realizado automaticamente pelo sistema devido ao vencimento do prazo de validade da Portaria.");
		}
	}

	public void verificaPrazoVencimentoProcessoOutorga() throws Exception {
		List<Outorga> outorgas = processoOutorgaBO.findAllProcessoOutorgaDeferidoByTipoProcesso();

		for (Outorga outorga : outorgas) {
			PortariaOutorga portariaEmitida = portariaOutorgaBO.findLastPortariaByOutorgaAndSituacao(outorga, SituacaoPortariaOutorga.EMITIDA);
			if (portariaEmitida != null) {
				Long diasPrazo = processoOutorgaBO.calculaDiferencaEntreDatas(portariaEmitida.getDataValidade());

				if (diasPrazo.equals(180L) || diasPrazo.equals(150L) || diasPrazo.equals(130L)) {
					List<ProcessoAdministrativoParticipe> participes =
							processoAdministrativoBO.getProcessoAdministrativoParticipes(outorga);

					for (ProcessoAdministrativoParticipe participe : participes) {
						if (Papel.REQUERENTE.equals(participe.getPapel().getNome())) {
							enviaEmailAvisoRenovacaoProcessoOutorga(participe.getPessoa(), outorga, portariaEmitida,
									"outorga/templates/avisoprazorenovacaoprocessooutorga.html", "IMASUL::OUTORGA-MS");
						}
					}
				}
			}
		}
	}

	private void enviaEmailAvisoRenovacaoProcessoOutorga(Pessoa pessoa, Outorga model, PortariaOutorga portariaEmitida, String path, String subject) throws Exception {
		if(pessoa == null){
			throw new Exception("Pessoa não encontrada!");
		}

		if(pessoa.getEmail() == null || pessoa.getEmail().isEmpty()){
			throw new Exception("E-mail não encontrado!");
		}
		try{
			MailSenderUtil mail = new MailSenderUtil("", "");

			String messageTemplate = mail.templateFromFile(path);

			Map<String, Object> map = new HashMap<String, Object>();
			map.put("PESSOA.NOME", pessoa.getNomePessoa());
			map.put("OUTORGA.NUMERO", model.getNumero().toString());
			map.put("OUTORGA.TIPO.PROCESSO", model.getTipoProcesso().getNome());
			SimpleDateFormat formato = new SimpleDateFormat("dd/MM/yyyy");
			map.put("OUTORGA.DATA.VENCIMENTO", formato.format(portariaEmitida.getDataValidade()));
			map.put("PESSOA.EMAIL", pessoa.getEmail());
			map.put("SERVER.HOST", mail.getHostName());

			// Prepara o texto e template do e-mail
			String messageBody = XMail.transformMailTemplate(messageTemplate,map);

			mail.addEmail(pessoa.getEmail());
			mail.setSubject(subject);
			mail.setMessage(messageBody);
			mail.send();
		}catch (Exception e) {
			e.printStackTrace();
			throw new SGIErrorException("Não foi possível enviar o e-mail de confirmação. Favor contatar o administrador do sistema.");
		}
	}

	public void verificaOutorgasForaDoPrazoPendenciaDocumental() throws ParseException {
		List<Outorga> outorgas = processoOutorgaBO.findAllBySituacao(SituacaoOutorga.RECUSADO);
		if (!outorgas.isEmpty()) {
			for (Outorga outorga : outorgas) {

				List<ProcessoAdministrativoPendencia> pendencias =
						processoAdministrativoPendenciaBO.findAllByProcessoAndSituacaoAndTipo(outorga,
								SituacaoPendencia.ABERTA,
								TipoPendenciaProcessoAdministrativo.DOCUMENTAL);
				if (!pendencias.isEmpty()) {
					for (ProcessoAdministrativoPendencia pendencia : pendencias) {
						Long diasPrazo = processoOutorgaBO.calculaDiferencaEntreDataInicioAteDataAtual(pendencia.getDataCriacao());

						if (diasPrazo != null && diasPrazo > 90) {
							outorga.setSituacaoOutorga(SituacaoOutorga.CANCELADO);
							outorga.setJustificativaCancelamento("Este processo foi cancelado e o requerimento de outorga será arquivado" +
									" devido ao requerente deixar de apresentar as informações ou os documentos solicitados pelo ÓRGÃO AMBIENTAL, após noventa dias contados da notificação.");
							//"conforme prevê o Art. 22 doDECRETO Nº 13.990, DE 2 DE JULHO DE 2014."
							processoOutorgaBO.save(outorga);
						}

					}
				}
			}
		}
	}

}