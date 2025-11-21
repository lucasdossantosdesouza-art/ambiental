package br.gov.ms.imasul.siriema.resource;

import java.io.Serializable;
import java.util.Calendar;
import java.util.Date;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.annotation.ManagedBean;
import javax.ejb.EJB;
import javax.ws.rs.Consumes;
import javax.ws.rs.POST;
import javax.ws.rs.Path;
import javax.ws.rs.Produces;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;

import br.com.common.iface.view.IModelView;
import br.com.common.project.util.WebUtils;
import br.com.common.restf.model.ModelViewImpl;
import br.com.common.util.logger.Logger;
import br.com.nexen.xfweb.mail.XMail;
import br.gov.ms.imasul.siriema.dao.OutorgaDAO;
import br.gov.ms.imasul.siriema.domain.CategoriaProcessoAdministrativo;
import br.gov.ms.imasul.siriema.domain.SituacaoBoleto;
import br.gov.ms.imasul.siriema.domain.SituacaoOficioPendencia;
import br.gov.ms.imasul.siriema.domain.SituacaoOutorga;
import br.gov.ms.imasul.siriema.domain.SituacaoPagamentoProcesso;
import br.gov.ms.imasul.siriema.domain.SituacaoProcesso;
import br.gov.ms.imasul.siriema.domain.SituacaoRelatorioOutorga;
import br.gov.ms.imasul.siriema.entity.Job;
import br.gov.ms.imasul.siriema.entity.OficioPendencia;
import br.gov.ms.imasul.siriema.entity.Outorga;
import br.gov.ms.imasul.siriema.entity.Pessoa;
import br.gov.ms.imasul.siriema.entity.ProcessoAdministrativoBoleto;
import br.gov.ms.imasul.siriema.entity.ProcessoAdministrativoParticipe;
import br.gov.ms.imasul.siriema.entity.TipoProcessoOutorga;
import br.gov.ms.imasul.siriema.exception.FalhaEnvioEmailException;
import br.gov.ms.imasul.siriema.mail.MailSenderUtil;
import br.gov.ms.imasul.siriema.util.DateUtil;
import br.gov.ms.imasul.siriema.util.HttpUtil;
import br.gov.ms.imasul.siriema.util.Util;
import br.gov.ms.sgi.crud.dao.IBaseDAO;
import br.gov.ms.sgi.crud.exception.SGIErrorException;
import br.gov.ms.sgi.crud.exception.SGIException;

@Path("/outorgaRS")
@ManagedBean
public class JobOutorgaRS implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = -1232556601398001105L;
	private static final Logger log = Logger.getLogger(JobOutorgaRS.class);
	
	@EJB IBaseDAO dao;
	
	@EJB OutorgaDAO outorgaDAO;
	
	@SuppressWarnings("rawtypes")
	@POST
    @Path("verificaOutorgaBoletoPago")
    @Produces(MediaType.APPLICATION_JSON)
	@Consumes(MediaType.APPLICATION_JSON)
	public Response verificaOutorgaBoletoPago(Job job) {
		
		IModelView view = new ModelViewImpl<>();
		
		try {
				
			List<ProcessoAdministrativoBoleto> list  = getProcessoAdministrativoBoletoBySituacaoOutorgaAndSituacaoUltimoBoleto(SituacaoProcesso.PRE_PROCESSO,
																															   SituacaoOutorga.CRIADO,
																															   SituacaoPagamentoProcesso.PENDENTE, 
																															   EnumSet.of(SituacaoBoleto.PAGO, SituacaoBoleto.DUPLICADO));
			for (ProcessoAdministrativoBoleto pab : list) {
				if (pab.getProcessoAdministrativo() instanceof Outorga) {
				
					Outorga o = (Outorga) pab.getProcessoAdministrativo();
					o.setDataInicio(new Date());
					o.setSituacaoPagamentoProcesso(SituacaoPagamentoProcesso.PAGO);
					o = dao.<Outorga>update(o);
					String path = "outorga/templates/pospagamento.html";
					enviaEmailParticipesOutorga(o.getProcessoAdministrativoParticipes(), o,path,  "IMASUL::Outorga-MS - Análise Automática");
					
				}
			}
			
			WebUtils.addInfoMessage("application.message.operacao.sucesso", view);
			
			log.info("Quartz->SIRIEMA->OUTORGA->verificaOutorgaBoletoPago ... OK"); 
			
		} catch (Exception e) {
			String nameMethod = Thread.currentThread().getStackTrace()[1].getMethodName();
			log.error("Erro ao iniciar o método '" + nameMethod + "'." + "Quartz->SIRIEMA->verificaOutorgaBoletoPago... ERRO", e);
			WebUtils.addErrorMessage("severity.error.application.summary.databaseexception" + " " + e.getCause().getMessage(), view);
		}
		
		return Response.ok().entity(HttpUtil.toJson(view)).build();
	}
	
	@SuppressWarnings("rawtypes")
	@POST
    @Path("verificaOutorgaSemPagamento")
    @Produces(MediaType.APPLICATION_JSON)
	@Consumes(MediaType.APPLICATION_JSON)
	public Response verificaOutorgaSemPagamento(Job job) {
		
		IModelView view = new ModelViewImpl<>();
		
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
					dao.<Outorga> update(outorga);
					String path = "outorga/templates/cancelamentoprazo.html";
					enviaEmail(outorga.getRequerente(), outorga, path, "IMASUL::Outorga-MS - Análise Automática");
				}
			}			

			WebUtils.addInfoMessage("application.message.operacao.sucesso", view);
			
			log.info("Quartz->SIRIEMA->OUTORGA->verificaOutorgaSemPagamento ... OK"); 
			
		} catch (Exception e) {
			String nameMethod = Thread.currentThread().getStackTrace()[1].getMethodName();
			log.error("Erro ao iniciar o método '" + nameMethod + "'." + "Quartz->SIRIEMA->verificaOutorgaSemPagamento... ERRO", e);
			WebUtils.addErrorMessage("severity.error.application.summary.databaseexception" + " " + e.getCause().getMessage(), view);
		}
		
		return Response.ok().entity(HttpUtil.toJson(view)).build();
	}
	
	@SuppressWarnings("rawtypes")
	@POST
    @Path("verificarOficioPendenciaVencido")
    @Produces(MediaType.APPLICATION_JSON)
	@Consumes(MediaType.APPLICATION_JSON)
	public Response verificarOficioPendenciaVencido(Job job) {
		IModelView view = new ModelViewImpl<>();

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
						dao.update(outorga);
					}

				}

			}
			try {

				for (OficioPendencia oficioPendencias : listOficioPendencia) {
					Outorga outorga = (Outorga) oficioPendencias.getProcessoAdministrativo();

					if(oficioPendencias.getDataVencimento() != null) {
						Date dataVencimento = Util.format(oficioPendencias.getDataVencimento(), "dd/MM/yyyy");
						if(dataVencimento.before(dataAtualFormatada)) {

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

			WebUtils.addInfoMessage("application.message.operacao.sucesso", view);

			log.info("Quartz->SIRIEMA->OUTORGA->verificarOficioPendenciaVencido ... OK");

		} catch (Exception e) {
			String nameMethod = Thread.currentThread().getStackTrace()[1].getMethodName();
			log.error("Erro ao iniciar o método '" + nameMethod + "'." + "Quartz->SIRIEMA->verificarOficioPendenciaVencido... ERRO", e);
			WebUtils.addErrorMessage("severity.error.application.summary.databaseexception" + " " + e.getCause().getMessage(), view);
		}

		return Response.ok().entity(HttpUtil.toJson(view)).build();
	}
	
	@SuppressWarnings("rawtypes")
	@POST
    @Path("verificarOutorgaRelatorioVencido")
    @Produces(MediaType.APPLICATION_JSON)
	@Consumes(MediaType.APPLICATION_JSON)
	public Response verificarOutorgaRelatorioVencido(Job job) {
		IModelView view = new ModelViewImpl<>();
		try {
			
			List<Outorga> list =  dao.<Outorga> runNamedQuery("Outorga.findAllBySituacoesRelatorio")
					.setParam("situacoes",  EnumSet.of(SituacaoRelatorioOutorga.PENDENTE))
					.getResultList();
		
			for(Outorga outorga : list){
				if(DateUtil.compare(outorga.getDataCumprimento() , new Date()) < 0){
					outorga.setSituacaoRelatorioOutorga(SituacaoRelatorioOutorga.PRAZO_VENCIDO);
				}
				outorga = dao.update(outorga);
			}
			
			WebUtils.addInfoMessage("application.message.operacao.sucesso", view);
			
			log.info("Quartz->SIRIEMA->OUTORGA->verificarOutorgaRelatorioVencido ... OK"); 
			
		} catch (Exception e) {
			String nameMethod = Thread.currentThread().getStackTrace()[1].getMethodName();
			log.error("Erro ao iniciar o método '" + nameMethod + "'." + "Quartz->SIRIEMA->verificarOutorgaRelatorioVencido... ERRO", e);
			WebUtils.addErrorMessage("severity.error.application.summary.databaseexception" + " " + e.getCause().getMessage(), view);
		}
		
		return Response.ok().entity(HttpUtil.toJson(view)).build();
	}
	
	
	private List<ProcessoAdministrativoBoleto> getProcessoAdministrativoBoletoBySituacaoOutorgaAndSituacaoUltimoBoleto(SituacaoProcesso situacaoProcesso,SituacaoOutorga situacaoOutorga, 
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
			map.put("PESSOA.EMAIL","fcorrea@fazenda.ms.gov.br"/*pessoa.getEmail()*/);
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
}