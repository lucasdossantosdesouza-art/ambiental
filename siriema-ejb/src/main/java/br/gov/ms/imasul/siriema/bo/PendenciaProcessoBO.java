package br.gov.ms.imasul.siriema.bo;

import br.com.common.util.CollectionUtil;
import br.com.nexen.xfweb.mail.XMail;
import br.gov.ms.imasul.siriema.domain.SituacaoProcessoDocumento;
import br.gov.ms.imasul.siriema.entity.*;
import br.gov.ms.imasul.siriema.exception.FalhaEnvioEmailException;
import br.gov.ms.imasul.siriema.mail.MailSenderUtil;
import br.gov.ms.imasul.siriema.util.DateUtil;
import br.gov.ms.sgi.crud.bo.BaseNonEjbBO;
import br.gov.ms.sgi.crud.exception.SGIException;
import br.gov.ms.sgi.crud.exception.SGIWarnException;
import org.apache.commons.collections.CollectionUtils;

import javax.ejb.EJB;
import javax.ejb.Stateless;
import javax.enterprise.inject.Default;
import javax.inject.Inject;
import java.util.*;

@Default
@Stateless(name = "PendenciaProcessoBO")
public class PendenciaProcessoBO extends BaseNonEjbBO<PendenciaProcesso> {

	@Inject
	private CaminhoBO caminhoBO;

	@Inject
	private ProcessoDocumentoBO processoDocumentoBO;

	@EJB
	private ProcessoBO processoBO;

    public PendenciaProcessoBO() {
    }

	public void enviaEmailPendencia(Processo model, String motivoRecusa, Pessoa tecnicoLogado) throws FalhaEnvioEmailException {
		try {
			for (PessoaProcesso pessoaProcesso: model.getProcessoAdministrativoParticipes()) {
				if (validaExisteEmail(pessoaProcesso)) {
					return;
				}
				criaTemplateEmailEEnvia(model, motivoRecusa, pessoaProcesso, tecnicoLogado);
			}

		} catch (Exception e) {
			e.printStackTrace();
			throw new FalhaEnvioEmailException(
					"Não foi possível enviar o e-mail de confirmação. Favor contatar o administrador do sistema.");
		}
	}

	private void criaTemplateEmailEEnvia(Processo model, String motivoRecusa,
										 PessoaProcesso pessoaProcesso, Pessoa tecnicoLogado){
		try {
			MailSenderUtil mail = new MailSenderUtil("", "");

			String messageTemplate = null;
			messageTemplate = mail.templateFromFile("jsp/templates/emailPendenciaLicenciamento.html");

			Map<String, Object> map = new HashMap<>();
			map.put("PESSOA.NOME", pessoaProcesso.getPessoa().getNomePessoa());
			map.put("PROCESSO.NUMERO", model.getNumero());
			map.put("MOTIVO.RECUSA", motivoRecusa);
			map.put("SERVER.HOST", mail.getHostName());
			map.put("PESSOA.LOGIN", pessoaProcesso.getPessoa().getNumeroIdentificacao());
			map.put("PESSOA.TECNICO", tecnicoLogado.getNomePessoa());
			map.put("DATA.ABERTURA", DateUtil.format(new Date()));

			// Prepara o texto e template do e-mail
			String messageBody = XMail.transformMailTemplate(messageTemplate, map);

			mail.addEmail(pessoaProcesso.getPessoa().getEmail());
			mail.setSubject("ÓRGÃO AMBIENTAL::Processo Ambiental = Pendência Formação");
			mail.setMessage(messageBody);
			mail.send();
		} catch (Exception e) {
			logger.error(e);
			e.printStackTrace();
			throw new SGIWarnException(
					"Não foi possível enviar o e-mail ao Recusar a Formação do Processo Ambiental. " +
							"Favor contactar o administrador do sistema.");
		}

	}

	private boolean validaExisteEmail(PessoaProcesso pessoaProcesso) {
		if (pessoaProcesso.getPessoa().getEmail() == null || pessoaProcesso.getPessoa().getEmail().isEmpty()) {
            logger.error("E-mail não encontrado!");
			return true;
        }
		return false;
	}

    public List<PendenciaProcesso> findPendenciaByProcesso(Integer pkProcesso) {
        Map<String, Object> param = new HashMap<>();
        param.put("pkProcesso", pkProcesso);
        return dao.<PendenciaProcesso>runNamedQuery("PendenciaProcesso.findPendenciaByProcesso").setParam("pkProcesso", pkProcesso).getResultList();
    }

	public PendenciaProcesso findTecnicoPendenciaByProcesso(Integer pkProcesso) {
		Map<String, Object> param = new HashMap<>();
		param.put("pkProcesso", pkProcesso);
		return dao.<PendenciaProcesso>runNamedQuery("PendenciaProcesso.findPendenciaByProcesso")
				.setParam("pkProcesso", pkProcesso)
				.setFirstResult(0)
				.setMaxResults(1)
				.getSingleResult();
	}

	public PendenciaProcesso findLastPendenciaByProcessoAndStatusPendencias(Integer pkProcesso, List<Integer> statusPendencias) {
		Map<String, Object> param = new HashMap<>();
		param.put("pkProcesso", pkProcesso);
		return  dao.<PendenciaProcesso>runNamedQuery("PendenciaProcesso.findLastPendenciaByProcesso")
				.setParam("pkProcesso", pkProcesso)
				.setParam("status", statusPendencias)
				.setFirstResult(0)
				.setMaxResults(1)
				.getSingleResult();

	}

	public List<PendenciaProcesso> findLastPendenciaByProcesso(Integer pkProcesso, List<Integer> statusPendencias) {
		Map<String, Object> param = new HashMap<>();
		param.put("pkProcesso", pkProcesso);
		return  dao.<PendenciaProcesso>runNamedQuery("PendenciaProcesso.findLastPendenciaByProcesso")
				.setParam("pkProcesso", pkProcesso)
				.setParam("status", statusPendencias)
				.getResultList();

	}

	public PendenciaProcesso findPendenciaByProcessoAndOrderByPkPendenciaProcesso(Integer pkProcesso) {
		Map<String, Object> param = new HashMap<>();
		param.put("pkProcesso", pkProcesso);
		return  dao.<PendenciaProcesso>runNamedQuery("PendenciaProcesso.findPendenciaByProcessoAndOrderByPkPendenciaProcesso")
				.setParam("pkProcesso", pkProcesso)
				.setFirstResult(0)
				.setMaxResults(1)
				.getSingleResult();
	}


	public PendenciaProcesso save(PendenciaProcesso model) {
        if (model.getId() == null) {
            model = dao.insert(model);
        } else {
            model = dao.update(model);
        }
        return model;
    }

    public void buildTramitar(Processo processo,PendenciaProcesso tecnicoPendencia, Etapa etapa, String host) {

        Date dataHoje = new Date();

        List<Caminho> caminhoComPendencia = caminhoBO.findCaminhoAtualByProcessoEStatusEncaminhamentoList(processo, EnumSet.of(Caminho.StatusEncaminhamento.PENDENTE));
        Caminho caminhoPendencia = null;
        if(!CollectionUtil.ehNuloOuVazio(caminhoComPendencia)){
			caminhoPendencia = caminhoComPendencia.get(0);
		}

		if (caminhoPendencia != null) {
			caminhoPendencia.setStatusEncaminhamento(Caminho.StatusEncaminhamento.ACEITO);
			caminhoPendencia.setDataSaida(dataHoje);
			caminhoBO.save(caminhoPendencia);

            processo.setCaminho(caminhoPendencia);
            processoBO.save(processo);

        }else{
			processo.getCaminho().setDataSaida(dataHoje);
			processo.setCaminho(caminhoBO.save(processo.getCaminho()));
		}

		Caminho caminho = new Caminho();
		caminho.setPublico(1);
		caminho.setComentario("Pendência Respondida pelo Requerente.");
		caminho.setHost(host);
		caminho.setTecnico(tecnicoPendencia.getTecnico());
		caminho.setProcesso(processo);
		caminho.setEtapa(etapa);
		caminho.setDataEntrada(dataHoje);
		caminho.setStatusEncaminhamento(Caminho.StatusEncaminhamento.ACEITO);
		caminho.setCaminhoAnterior(processo.getCaminho());

		caminhoBO.save(caminho);

		processo.setCaminho(caminho);
		processoBO.save(processo);
	}

	public boolean findPendenciaProcessoByStatus(Integer pkProcesso, Integer... status ) {

		List<PendenciaProcesso> query =  dao.<PendenciaProcesso>runNamedQuery("PendenciaProcesso.findPendenciaProcessoByStatus")
				.setParam("pkProcesso", pkProcesso)
				.setParam("status", Arrays.asList(status))
				.getResultList();

		return CollectionUtils.isNotEmpty(query);
	}


	public List<PendenciaProcesso> findPendenciaAbertaByProcesso(Integer processo) {

		try {
			return dao.<PendenciaProcesso> runNamedQuery("PendenciaProcesso.findPendenciaAbertaByProcesso")
					.setParam("processo", processo)
					.getResultList();
		}catch (Exception e){
			throw  new SGIException(e.getMessage(), SGIException.Level.ERROR);
		}
	}

	public void updateInformacoesProcessoDocumento(Integer pkprocesso) {
		List<ProcessoDocumento> documentosPendentes = processoDocumentoBO.findAllByProcesso(pkprocesso);
		for (ProcessoDocumento processoDocumento : documentosPendentes) {
			if (SituacaoProcessoDocumento.PENDENTE.equals(processoDocumento.getStatus())){
				processoDocumento.setStatus(SituacaoProcessoDocumento.APROVADO);
				processoDocumento.setDataRecebimento(new Date());
				processoDocumentoBO.save(processoDocumento);

			}
		}
	}
}