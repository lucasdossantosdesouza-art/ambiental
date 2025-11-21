package br.gov.ms.imasul.siriema.util;

import br.com.nexen.xfweb.mail.XMail;
import br.com.nexen.xfweb.mail.XSendMail;
import br.com.nexen.xfweb.util.XContext;
import br.gov.ms.imasul.siriema.domain.TipoPessoa;
import br.gov.ms.imasul.siriema.entity.*;
import br.gov.ms.imasul.siriema.mail.MailSenderUtil;
import br.gov.ms.sgi.crud.exception.SGIErrorException;
import br.gov.ms.sgi.crud.exception.SGIException;
import br.gov.ms.sgi.crud.exception.SGIInfoException;
import br.gov.ms.sgi.crud.exception.SGIWarnException;
import org.apache.commons.lang3.StringUtils;
import org.apache.log4j.Logger;

import javax.faces.context.FacesContext;
import javax.inject.Inject;
import javax.inject.Named;
import javax.servlet.http.HttpSession;
import java.io.Serializable;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Named
public class EmailCarUtil implements Serializable {

    @Inject
    LoggerUtil loggerUtil;



    protected static Logger logger = Logger.getRootLogger();

    public void enviaEmailParticipesCAR(
            List<ProcessoAdministrativoParticipe> participes, CAR model,
            String path) {

        for (ProcessoAdministrativoParticipe participe : participes) {
            try {
                enviaEmailCAR(participe.getPessoa(), model, path);
            } catch (Exception e) {
                continue;
            }
        }
    }

    public void enviaEmailCAR(Pessoa pessoa, CAR model, String path)
            throws SGIException {
        try {
            if (pessoa == null) {
                throw new SGIErrorException("Pessoa Não encontrada!");
            }

            if (pessoa.getEmail() == null || pessoa.getEmail().isEmpty()) {
                logger.error("E-mail Não encontrado!");
                return;
            }
            MailSenderUtil mail = new MailSenderUtil("", "");

            String messageTemplate = mail.templateFromFile(path);

            Map<String, Object> map = new HashMap<>();
            map.put("PESSOA.NOME", pessoa.getNomePessoa());
            map.put("IMOVEL.NOME", model.getImovel().getNome());
            map.put("CAR.NUMERO", model.getNumero());
            map.put("PESSOA.EMAIL", pessoa.getEmail());

            map.put("SERVER.HOST", mail.getHostName());

            // Prepara o texto e template do e-mail
            String messageBody = XMail.transformMailTemplate(messageTemplate,
                    map);

            mail.addEmail(pessoa.getEmail());
            mail.setSubject("ÓRGÃO AMBIENTAL - CAR");
            mail.setMessage(messageBody);
            mail.send();
        } catch (Exception e) {
            String message = "Ocorreu um erro durante o envio do e-mail de confirmação para o endereão "
                    + "<"
                    + (pessoa != null ? pessoa.getEmail() : "INCORRETO")
                    + "> .";
            logger.error(message);
            throw new SGIException(message, SGIException.Level.WARNING);
        }
    }

    public void enviaEmailAlteracaoNumeroCar(CAR car, Pessoa pessoa)
            throws Exception {
        try {
            if (pessoa == null) {
                throw new SGIErrorException("Pessoa Não encontrada!");
            }

            if (pessoa.getEmail() == null || pessoa.getEmail().isEmpty()) {
                logger.error("E-mail Não encontrado!");
                return;
            }
            MailSenderUtil mail = new MailSenderUtil("", "");

            String messageTemplate = mail
                    .templateFromFile("car/templates/alteracaonumero.html");

            Map<String, Object> map = new HashMap<>();
            map.put("PESSOA.NOME", pessoa.getNomePessoa());
            map.put("CAR.NUMERO", car.getNumero());
            map.put("PESSOA.EMAIL", pessoa.getEmail());
            map.put("IMOVEL.NOME", car.getImovel().getNome());
            map.put("SERVER.HOST", mail.getHostName()
                    + "/public/car/validarcertificado.xhtml");

            // Prepara o texto e template do e-mail
            String messageBody = XMail.transformMailTemplate(messageTemplate,
                    map);

            mail.addEmail(pessoa.getEmail());
            mail.setSubject("ÓRGÃO AMBIENTAL - CAR");
            mail.setMessage(messageBody);
            mail.send();
        } catch (Exception e) {
            String message = "Ocorreu um erro durante o envio do e-mail de confirmação para o endereão "
                    + "<"
                    + (pessoa != null ? pessoa.getEmail() : "INCORRETO")
                    + "> .";
            logger.error(message);
            throw new SGIWarnException(message);
        }
    }

    public void enviaEmailAlteracaoSituacaoCar(CAR car, Pessoa pessoa)
            throws Exception {
        try {
            if (pessoa == null) {
                throw new SGIErrorException("Pessoa Não encontrada!");
            }

            if (pessoa.getEmail() == null || pessoa.getEmail().isEmpty()) {
                logger.error("E-mail Não encontrado!");
                return;
            }
            MailSenderUtil mail = new MailSenderUtil("", "");

            String messageTemplate = mail
                    .templateFromFile("car/templates/alteracaosituacaocar.html");

            Map<String, Object> map = new HashMap<>();
            map.put("PESSOA.NOME", pessoa.getNomePessoa());
            map.put("IMOVEL.NOME", car.getImovel().getNome());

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
            String message = "Ocorreu um erro durante o envio do e-mail de confirmação para o endereão "
                    + "<"
                    + (pessoa != null ? pessoa.getEmail() : "INCORRETO")
                    + "> .";
            logger.error(message);
            throw new SGIWarnException(message);
        }
    }

    /*
     * Este metodo é utilizado no envio de email de cancelamento aos participes
	 * do CAR (origem e destino), relacionados ao processo de Compensasão de
	 * área de Reserva Legal
	 */
    public void enviaEmailCancelamento(Pessoa cadastrante,
                                       String tipoListParticipe, MovimentacaoCompensacao movimentacao) throws SGIException {
        String path = "";
        Map<String, Object> map = new HashMap<>();

        // valida cadastrante
        if (cadastrante == null) {
            throw new SGIInfoException("Pessoa Cadastrante Não encontrada!");
        }

        if (cadastrante.getEmail() == null || cadastrante.getEmail().isEmpty()) {
            logger.error("E-mail Não encontrado");
            return;
        }

        try {

            MailSenderUtil mail = new MailSenderUtil("", "cadastrante");

            // Caminho do template de email e numero do CAR a ser enviado
            // e-mail.
            // O numeo do CAR do beneficiario (destino) devera ser enviado
            // também por e-mail ao Doador(origem)
            if (tipoListParticipe.equals("destino")) {
                path = "car/templates/cancelarcompensacaodestino.html";
                map.put("CAR.NUMERO", movimentacao.getCarDestino().getNumero());

            } else if (tipoListParticipe.equals("origem")) {
                path = "car/templates/cancelarcompensacaoorigem.html";
                map.put("CAR.NUMERO", movimentacao.getCarDestino().getNumero());
            }

            // recuperando Html que será utilizado no template do email
            String messageTemplate = mail.templateFromFile(path);

            map.put("PESSOA.NOME", cadastrante.getNomePessoa());
            map.put("SERVER.HOST",
                    XContext.VariableModule.getVariableByName("SERVER.HOST"));

            // Prepara o texto e template do e-mail
            String messageBody = XMail.transformMailTemplate(messageTemplate,
                    map);

            mail.addEmail(cadastrante.getEmail());
            mail.setSubject("ÓRGÃO AMBIENTAL::CAR - Compensasão");
            mail.setMessage(messageBody);
            mail.send();
        } catch (Exception e) {
            logger.error(
                    "Não foi possível enviar o e-mail de cancelamento da area de Compensasão. Favor contactar o administrador do sistema.",
                    e);
            throw new SGIWarnException(
                    "Não foi possível enviar o e-mail de Cancelamento da área de Compensasão. Favor contactar o administrador do sistema.");
        }

    }

    public void enviaEmailCompensacao(Pessoa cadastrante,
                                      AlternativaCompensacaoCar alternativa, CAR model) {
        // Buscando usuário
        if (cadastrante == null) {
            throw new SGIInfoException("Pessoa Cadastrante Não encontrada!");
        }

        if (cadastrante.getEmail() == null || cadastrante.getEmail().isEmpty()) {
            logger.error("E-mail Não encontrado");
            return;
        }
        try {

            MailSenderUtil mail = new MailSenderUtil("", "");
            String messageTemplate = mail.templateFromFile("car/templates/compensacao.html");


            Map<String, Object> map = new HashMap<>();
            map.put("PESSOA.NOME", cadastrante.getNomePessoa());
            map.put("IMOVELCOMPENSACAO.NOME", alternativa.getCarCompensacao()
                    .getImovel().getNome());
            map.put("CARCOMPENSACAO.NUMERO", alternativa.getCarCompensacao()
                    .getNumero());
            map.put("IMOVEL.NOME", model.getImovel().getNome());
            map.put("CAR.NUMERO", model.getNumero());
            map.put("CARCOMPENSACAO.TIPOCOMPENSACAO", alternativa
                    .getTipoAlternativaCompensacaoCar().getValor());
            map.put("SERVER.HOST", mail.getHostName());

            // Prepara o texto e template do e-mail
            String messageBody = XMail.transformMailTemplate(messageTemplate,
                    map);

            mail.addEmail(cadastrante.getEmail());
            mail.setSubject("ÓRGÃO AMBIENTAL::CAR - Compensasão");
            mail.setMessage(messageBody);
            mail.send();
        } catch (Exception e) {
            logger.error(
                    "Não foi possível enviar o e-mail de confirmação. Favor contactar o administrador do sistema.",
                    e);
            throw new SGIWarnException(
                    "Não foi possível enviar o e-mail de confirmação. Favor contactar o administrador do sistema.");
        }
    }

    public void enviaEmailPrazoTituloCotasMatricula(Pessoa cadastrante, CAR model) {
        // Buscando usuário
        if (cadastrante == null) {
            throw new SGIInfoException("Pessoa Cadastrante Não encontrada!");
        }

        if (cadastrante.getEmail() == null || cadastrante.getEmail().isEmpty()) {
            logger.error("E-mail Não encontrado");
            return;
        }
        try {

            MailSenderUtil mail = new MailSenderUtil("", "");
            String messageTemplate = mail.templateFromFile("car/templates/prazotitulocotasmatricula.html");


            Map<String, Object> map = new HashMap<>();
            map.put("PESSOA.NOME", cadastrante.getNomePessoa());
            map.put("IMOVEL.NOME", model.getImovel().getNome());
            map.put("CAR.NUMERO", model.getNumero());
            map.put("CAR.DATAAPROVACAO", format(model.getDataAprovacao()));
            map.put("SERVER.HOST", mail.getHostName());

            // Prepara o texto e template do e-mail
            String messageBody = XMail.transformMailTemplate(messageTemplate,
                    map);

            mail.addEmail(cadastrante.getEmail());
            mail.setSubject("ÓRGÃO AMBIENTAL::CAR - Prazo para anexar o Título de cotas e matrículas TCRAE");
            mail.setMessage(messageBody);
            mail.send();
        } catch (Exception e) {
            logger.error(
                    "Não foi possível enviar o e-mail de confirmação. Favor contactar o administrador do sistema.",
                    e);
            throw new SGIWarnException(
                    "Não foi possível enviar o e-mail de confirmação. Favor contactar o administrador do sistema.");
        }
    }

    public void enviaEmailAceiteRecusaCompensacaoTCRAE(Pessoa participe, MovimentacaoCompensacao movimentacaoCompensacao, String template) {

        if (participe.getEmail() == null || participe.getEmail().isEmpty()) {
            logger.error("E-mail Não encontrado");
            return;
        }

        try {

            MailSenderUtil mail = new MailSenderUtil("", "");
            String messageTemplate = mail.templateFromFile(template);


            Map<String, Object> map = new HashMap<>();
            map.put("PESSOA.NOME", participe.getNomePessoa());
            map.put("CARDOADOR.NUMERO", movimentacaoCompensacao.getCarOrigem().getNumero());
            map.put("SERVER.HOST", mail.getHostName());

            // Prepara o texto e template do e-mail
            String messageBody = XMail.transformMailTemplate(messageTemplate,
                    map);

            mail.addEmail(participe.getEmail());
            mail.setSubject("ÓRGÃO AMBIENTAL::CAR - Aceite/Recusa de Pedido de Compensasão TCRAE");
            mail.setMessage(messageBody);
            mail.send();
        } catch (Exception e) {
            logger.error(
                    "Não foi possível enviar o e-mail de confirmação. Favor contactar o administrador do sistema.",
                    e);
            throw new SGIWarnException(
                    "Não foi possível enviar o e-mail de confirmação. Favor contactar o administrador do sistema.");
        }
    }

    public void enviaEmailPendenciaConflitoPerimetro(Pessoa pessoa, CAR car)
            throws Exception {
        try {
            if (pessoa == null) {
                throw new SGIErrorException("Pessoa Não encontrada!");
            }

            if (pessoa.getEmail() == null || pessoa.getEmail().isEmpty()) {
                logger.error("E-mail Não encontrado!");
                return;
            }
            MailSenderUtil mail = new MailSenderUtil("", "");

            String messageTemplate = mail
                    .templateFromFile("car/templates/pendenciaconflitoperimetro.html");

            Map<String, Object> map = new HashMap<>();
            map.put("PESSOA.NOME", pessoa.getNomePessoa());
            map.put("CAR.NUMERO", car.getNumero());
            map.put("PESSOA.EMAIL", pessoa.getEmail());

            map.put("SERVER.HOST", mail.getHostName());

            // Prepara o texto e template do e-mail
            String messageBody = XMail.transformMailTemplate(messageTemplate,
                    map);

            mail.addEmail(pessoa.getEmail());
            mail.setSubject("ÓRGÃO AMBIENTAL - CAR");
            mail.setMessage(messageBody);
            mail.send();
        } catch (Exception e) {
            String message = "Ocorreu um erro durante o envio do e-mail de confirmação para o endereão "
                    + "<"
                    + (pessoa != null ? pessoa.getEmail() : "INCORRETO")
                    + "> .";
            logger.error(message);
            throw new SGIErrorException(message);
        }
    }

    public void enviaEmailPosProcessamento(Pessoa pessoa, CAR model, String path)
            throws Exception {
        if (pessoa == null) {
            throw new SGIErrorException("Pessoa Não encontrada!");
        }

        if (pessoa.getEmail() == null || pessoa.getEmail().isEmpty()) {
            logger.error("E-mail Não encontrado!");
            return;
        }
        try {
            MailSenderUtil mail = new MailSenderUtil("", "");

            String messageTemplate = mail.templateFromFile(path);

            Map<String, Object> map = new HashMap<>();
            map.put("PESSOA.NOME", pessoa.getNomePessoa());
            map.put("IMOVEL.NOME", model.getImovel().getNome());
            map.put("CAR.NUMERO", model.getNumero());
            map.put("CAR.CODIGO", model.getCodigoSeguranca());
            map.put("PESSOA.EMAIL", pessoa.getEmail());

            map.put("SERVER.HOST", mail.getHostName());

            // Prepara o texto e template do e-mail
            String messageBody = XMail.transformMailTemplate(messageTemplate,
                    map);

            mail.addEmail(pessoa.getEmail());
            mail.setSubject("ÓRGÃO AMBIENTAL::CAR - análise Automática");
            mail.setMessage(messageBody);
            mail.send();
        } catch (Exception e) {
            logger.error(e.getMessage(), e);
            throw new SGIErrorException(
                    "Não foi possível enviar o e-mail de confirmação. Favor contatar o administrador do sistema.");
        }
    }

    public void enviaEmailRetificacao(Pessoa pessoa, CAR model)
            throws SGIException {
        if (pessoa == null) {
            throw new SGIErrorException("Pessoa Não encontrada");
        }

        if (pessoa.getEmail() == null || pessoa.getEmail().isEmpty()) {
            logger.error("E-mail Não encontrado!");
            return;
        }

        try {
            FacesContext facesContext = FacesContext.getCurrentInstance();
            XSendMail mail = new XSendMail();

            // Variáveis do template
            String template = ((HttpSession) facesContext.getExternalContext()
                    .getSession(true)).getServletContext().getContextPath()
                    + "/" + "car/templates/conclusao.html";

            // recuperando JSP que será utilizado no template do email
            String messageTemplate = XMail.generateTemplate(template,
                    XMail.FILE);

            Map<String, Object> map = new HashMap<>();
            map.put("PESSOA.NOME", pessoa.getNomePessoa());
            CAR oldCar = (CAR) model.getReferencia();
            map.put("CAR.NUMEROCARVELHO", oldCar.getNumero());
            map.put("CAR.NUMEROCARNOVO", model.getNumero());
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
            logger.error(
                    "Não foi possível enviar o e-mail de retificação. Favor contactar o administrador do sistema.",
                    e);
            throw new SGIWarnException(
                    "Não foi possível enviar o e-mail de retificação. Favor contactar o administrador do sistema.");
        }
    }

    public void enviaEmailDeRecusaDocumentalTCRAEdoador(Pessoa pessoa, CAR model) throws Exception {
        try {
            if (pessoa == null) {
                throw new SGIErrorException("Pessoa Não encontrada!");
            }

            if (pessoa.getEmail() == null || pessoa.getEmail().isEmpty()) {
                logger.error("E-mail Não encontrado!");
                return;
            }
                MailSenderUtil mail = new MailSenderUtil("", "");
                String messageTemplate = mail.templateFromFile("car/templates/avisoRecusaDocumentalTcraeDoador.html");

                Map<String, Object> map = new HashMap<>();
                map.put("PESSOA.NOME", pessoa.getNomePessoa());
                map.put("CAR.NUMERO", model.getNumero());
                map.put("SERVER.HOST", mail.getHostName());

                // Prepara o texto e template do e-mail
                String messageBody = XMail.transformMailTemplate(messageTemplate,
                        map);

                mail.addEmail(pessoa.getEmail());
                mail.setSubject("ÓRGÃO AMBIENTAL::CAR - Prazo para anexar o Título de cotas e matrículas TCRAE");
                mail.setMessage(messageBody);
                mail.send();
            } catch (Exception e) {
                String message = "Ocorreu um erro durante o envio do e-mail de confirmação para o endereão "
                        + "<"
                        + (pessoa != null ? pessoa.getEmail() : "INCORRETO")
                        + "> .";
                logger.error(message);
                throw new SGIErrorException(message);
            }
        }

    public void enviaEmailDeRecusaDocumentalTcraeBeneficiario(Pessoa pessoa, CAR model) {
        try {
            if (pessoa == null) {
                throw new SGIErrorException("Pessoa Não encontrada!");
            }

            if (pessoa.getEmail() == null || pessoa.getEmail().isEmpty()) {
                logger.error("E-mail Não encontrado!");
                return;
            }
            MailSenderUtil mail = new MailSenderUtil("", "");
            String messageTemplate = mail.templateFromFile("car/templates/avisoRecusaDocumentalTcraeBeneficiario.html");

            Map<String, Object> map = new HashMap<>();
            map.put("PESSOA.NOME", pessoa.getNomePessoa());
            map.put("CAR.NUMERO", model.getNumero());
            map.put("SERVER.HOST", mail.getHostName());

            // Prepara o texto e template do e-mail
            String messageBody = XMail.transformMailTemplate(messageTemplate,
                    map);

            mail.addEmail(pessoa.getEmail());
            mail.setSubject("ÓRGÃO AMBIENTAL::CAR - Prazo para anexar o Título de cotas e matrículas TCRAE");
            mail.setMessage(messageBody);
            mail.send();
        } catch (Exception e) {
            String message = "Ocorreu um erro durante o envio do e-mail de confirmação para o endereão "
                    + "<"
                    + (pessoa != null ? pessoa.getEmail() : "INCORRETO")
                    + "> .";
            logger.error(message);
            throw new SGIErrorException(message);
        }
    }

    private String format(Date date) {
        DateFormat df = new SimpleDateFormat("dd/MM/yyyy");
        return df.format(date);
    }

    public void enviaEmailDeRecusaSolicitacaoCancelamento(Pessoa pessoa, CAR model, String motivoRecusa) {
        try {
            if (pessoa == null) {
                throw new SGIErrorException("Pessoa Não encontrada!");
            }

            if (pessoa.getEmail() == null || pessoa.getEmail().isEmpty()) {
                logger.error("E-mail Não encontrado!");
                return;
            }
            MailSenderUtil mail = new MailSenderUtil("", "");
            String messageTemplate = mail.templateFromFile("car/templates/solicitacaocancelamentocompensacao.html");

            Map<String, Object> map = new HashMap<>();
            map.put("PESSOA.NOME", pessoa.getNomePessoa());
            map.put("CAR.NUMERO", model.getNumero());
            map.put("MOTIVO.RECUSA", motivoRecusa);
            map.put("SERVER.HOST", mail.getHostName());

            // Prepara o texto e template do e-mail
            String messageBody = XMail.transformMailTemplate(messageTemplate,
                    map);

            mail.addEmail(pessoa.getEmail());
            mail.setSubject("ÓRGÃO AMBIENTAL::CAR - Recusa da Solicitação de Cancelamento de Compensasão");
            mail.setMessage(messageBody);
            mail.send();
        } catch (Exception e) {
            String message = "Ocorreu um erro durante o envio do e-mail de confirmação para o endereão "
                    + "<"
                    + (pessoa != null ? pessoa.getEmail() : "INCORRETO")
                    + "> .";
            logger.error(message);
            throw new SGIErrorException(message);
        }
    }

    public void enviaEmailDeAceiteTermoCancelamento(Pessoa pessoa, CAR model) {
        try {
            if (pessoa == null) {
                throw new SGIErrorException("Pessoa Não encontrada!");
            }

            if (pessoa.getEmail() == null || pessoa.getEmail().isEmpty()) {
                logger.error("E-mail Não encontrado!");
                return;
            }
            MailSenderUtil mail = new MailSenderUtil("", "");
            String messageTemplate = mail.templateFromFile("car/templates/aceitetermocancelamentocompensacao.html");

            Map<String, Object> map = new HashMap<>();
            map.put("PESSOA.NOME", pessoa.getNomePessoa());
            map.put("CAR.NUMERO", model.getNumero());
            map.put("SERVER.HOST", mail.getHostName());

            // Prepara o texto e template do e-mail
            String messageBody = XMail.transformMailTemplate(messageTemplate,
                    map);

            mail.addEmail(pessoa.getEmail());
            mail.setSubject("ÓRGÃO AMBIENTAL::CAR - Aceite do Termo de Cancelamento de Compensasão");
            mail.setMessage(messageBody);
            mail.send();
        } catch (Exception e) {
            String message = "Ocorreu um erro durante o envio do e-mail de confirmação para o endereão "
                    + "<"
                    + (pessoa != null ? pessoa.getEmail() : "INCORRETO")
                    + "> .";
            logger.error(message);
            throw new SGIErrorException(message);
        }
    }

    public void enviaEmailRecusaTermoCancelamentoCompensacao(Pessoa pessoa, CAR model, String motivoRecusa) {
        try {
            if (pessoa == null) {
                throw new SGIErrorException("Pessoa Não encontrada!");
            }

            if (pessoa.getEmail() == null || pessoa.getEmail().isEmpty()) {
                logger.error("E-mail Não encontrado!");
                return;
            }
            MailSenderUtil mail = new MailSenderUtil("", "");
            String messageTemplate = mail.templateFromFile("car/templates/solicitacaocancelamentocompensacao.html");

            Map<String, Object> map = new HashMap<>();
            map.put("PESSOA.NOME", pessoa.getNomePessoa());
            map.put("CAR.NUMERO", model.getNumero());
            map.put("MOTIVO.RECUSA", motivoRecusa);
            map.put("SERVER.HOST", mail.getHostName());

            // Prepara o texto e template do e-mail
            String messageBody = XMail.transformMailTemplate(messageTemplate,
                    map);

            mail.addEmail(pessoa.getEmail());
            mail.setSubject("ÓRGÃO AMBIENTAL::CAR - Recusa da Termo de Cancelamento de Compensasão");
            mail.setMessage(messageBody);
            mail.send();
        } catch (Exception e) {
            String message = "Ocorreu um erro durante o envio do e-mail de confirmação para o endereão "
                    + "<"
                    + (pessoa != null ? pessoa.getEmail() : "INCORRETO")
                    + "> .";
            logger.error(message);
            throw new SGIErrorException(message);
        }
    }

    public void enviaEmailValidacaoSolicitacaoCancelamento(Pessoa pessoa, CAR model) {
        try {
            if (pessoa == null) {
                throw new SGIErrorException("Pessoa Não encontrada!");
            }

            if (pessoa.getEmail() == null || pessoa.getEmail().isEmpty()) {
                logger.error("E-mail Não encontrado!");
                return;
            }
            MailSenderUtil mail = new MailSenderUtil("", "");
            String messageTemplate = mail.templateFromFile("car/templates/validacaosolicitacaocancelamento.html");

            Map<String, Object> map = new HashMap<>();
            map.put("PESSOA.NOME", pessoa.getNomePessoa());
            map.put("CAR.NUMERO", model.getNumero());
            map.put("DATA.VALIDACAOCANCELAMENTO", DateUtil.format(new Date()));
            map.put("SERVER.HOST", mail.getHostName());

            // Prepara o texto e template do e-mail
            String messageBody = XMail.transformMailTemplate(messageTemplate,
                    map);

            mail.addEmail(pessoa.getEmail());
            mail.setSubject("ÓRGÃO AMBIENTAL::CAR - Solicitação de Termo de Cancelamento de Compensasão");
            mail.setMessage(messageBody);
            mail.send();
        } catch (Exception e) {
            String message = "Ocorreu um erro durante o envio do e-mail de confirmação para o endereão "
                    + "<"
                    + (pessoa != null && StringUtils.isNotEmpty(pessoa.getEmail()) ? pessoa.getEmail() : "INCORRETO")
                    + "> .";
            logger.error(message);
            throw new SGIErrorException(message);
        }
    }

    public void enviaEmailAtualizacaoTrocaParticipes(Pessoa pessoaLogada, Pessoa participeProcesso,
                                                     List<ProcessoAdministrativoParticipe> participes,
                                                     CAR model)throws SGIException {

        try {
            if (participeProcesso == null) {
                throw new SGIErrorException("Pessoa Não encontrada!");
            }

            if (participeProcesso.getEmail() == null || participeProcesso.getEmail().isEmpty()) {
                logger.error("E-mail Não encontrado!");
                return;
            }
            MailSenderUtil mail = new MailSenderUtil("", "");

            String messageTemplate = mail
                    .templateFromFile("car/templates/trocaparticipes.html");

            Map<String, Object> map = new HashMap<>();
            map.put("PARTICIPE.NOME", participeProcesso.getNomePessoa());
            map.put("CAR.NUMERO", model.getNumero());
            map.put("PESSOALOGADA.NOME", pessoaLogada.getNomePessoa());
            map.put("participes.NOME", participes);

            String montaListAnteriores="<ul>";

            for (ProcessoAdministrativoParticipe participe : participes) {
                montaListAnteriores +=
                        "<li>" + participe.getPapel().getNome() +
                        "-" + participe.getPessoa().getNumeroIdentificacao() +
                        "-" + participe.getPessoa().getNomePessoa() + "</li>";
            }
            montaListAnteriores+="</ul>";

            map.put("PARTICIPES.ANTERIORES", montaListAnteriores);

            String montaListAtuais="<ul>";

            for (ProcessoAdministrativoParticipe participe : model.getProcessoAdministrativoParticipes()) {
                montaListAtuais +=
                        "<li>" + participe.getPapel().getNome() +
                                "-" + participe.getPessoa().getNumeroIdentificacao() +
                                "-" + participe.getPessoa().getNomePessoa() + "</li>";
            }
            montaListAtuais+="</ul>";

            map.put("PARTICIPES.ATUAIS", montaListAtuais);

            map.put("SERVER.HOST", mail.getHostName());

            // Prepara o texto e template do e-mail
            String messageBody = XMail.transformMailTemplate(messageTemplate,
                    map);

            mail.addEmail(participeProcesso.getEmail());
            mail.setSubject("ÓRGÃO AMBIENTAL - CAR");
            mail.setMessage(messageBody);
            mail.send();
        } catch (Exception e) {
            String message = "Ocorreu um erro durante o envio do e-mail de confirmação para o endereão "
                    + "<"
                    + (participeProcesso != null ? participeProcesso.getEmail() : "INCORRETO")
                    + "> .";
            logger.error(message);
            throw new SGIErrorException(message);
        }
    }

    public void enviaEmailParaParticipesComAvisoTrocaMatricula(Pessoa pessoa,Pessoa pessoaLogada,
                                                               CAR model) throws SGIException   {
        try {
            if (pessoa == null) {
                throw new SGIErrorException("Pessoa Não encontrada!");
            }

            if (pessoa.getEmail() == null || pessoa.getEmail().isEmpty()) {
                logger.error("E-mail Não encontrado!");
                return;
            }
            MailSenderUtil mail = new MailSenderUtil("", "");

            String messageTemplate = mail
                    .templateFromFile("car/templates/alteracaonumeromatriculacar.html");

            Map<String, Object> map = new HashMap<>();
            map.put("PESSOA.NOME", pessoa.getNomePessoa());
            map.put("PESSOA.LOGADA.NOME", pessoaLogada.getNomePessoa());
            map.put("CAR.NUMERO", model.getNumero());
            map.put("PESSOA.EMAIL", pessoa.getEmail());
            map.put("SERVER.HOST", mail.getHostName());

            // Prepara o texto e template do e-mail
            String messageBody = XMail.transformMailTemplate(messageTemplate,
                    map);

            mail.addEmail(pessoa.getEmail());
            mail.setSubject("ÓRGÃO AMBIENTAL - CAR");
            mail.setMessage(messageBody);
            mail.send();
        } catch (Exception e) {
            String message = "Ocorreu um erro durante o envio do e-mail de confirmação para o endereão "
                    + "<"
                    + (pessoa != null ? pessoa.getEmail() : "INCORRETO")
                    + "> .";
            logger.error(message);
            throw new SGIWarnException(message);
        }
    }

    public void enviaEmailAceiteRecusaTransferenciaCotas(TransferenciaCotasTCRAE transferenciaCotasTCRAE,
                                                         String template) {
        ContaCorrentePessoa contaCorrentePessoa = transferenciaCotasTCRAE.getContaCorrentePessoaDestino();
        if (contaCorrentePessoa.getPessoa().getEmail() == null ||
                contaCorrentePessoa.getPessoa().getEmail().isEmpty()) {
            logger.error("E-mail Não encontrado");
            return;
        }

        Map<String, Object> parametros = new HashMap<>();
        parametros.put("PESSOA.NOME", TipoPessoa.FISICA.equals(contaCorrentePessoa.getPessoa().getTipo()) ?
                contaCorrentePessoa.getPessoa().getNomePessoa() : contaCorrentePessoa.getPessoa().getNomeRazao());
        parametros.put("CAR.NUMERO", transferenciaCotasTCRAE.getContaCorrenteCarOrigem().getCar().getNumero());

        this.enviaEmailTransferenciaCotas(template, parametros, contaCorrentePessoa.getPessoa().getEmail(),
                "ÓRGÃO AMBIENTAL::CAR - Aceite de Transferência de Cotas");
    }

    public void enviaEmailValidaSolicitacaoTransferenciaCotas(TransferenciaCotasTCRAE transferenciaCotasTCRAE,
                                                         String template) {
        ContaCorrentePessoa contaCorrentePessoa = transferenciaCotasTCRAE.getContaCorrentePessoaDestino();
        if (contaCorrentePessoa.getPessoa().getEmail() == null ||
                contaCorrentePessoa.getPessoa().getEmail().isEmpty()) {
            logger.error("E-mail Não encontrado");
            return;
        }

        Map<String, Object> parametros = new HashMap<>();
        parametros.put("PESSOA.NOME", TipoPessoa.FISICA.equals(contaCorrentePessoa.getPessoa().getTipo()) ?
                contaCorrentePessoa.getPessoa().getNomePessoa() : contaCorrentePessoa.getPessoa().getNomeRazao());
        parametros.put("CAR.NUMERO", transferenciaCotasTCRAE.getContaCorrenteCarOrigem().getCar().getNumero());
        if(transferenciaCotasTCRAE.getDataAceiteRecusaTransferencia() != null){
            parametros.put("CAR.DATAVALIDACAO", DateUtil.format(transferenciaCotasTCRAE.getDataAceiteRecusaTransferencia()));
        }

        this.enviaEmailTransferenciaCotas(template, parametros, contaCorrentePessoa.getPessoa().getEmail(),
                "ÓRGÃO AMBIENTAL::CAR - Aceite de Transferência de Cotas");
    }

    private void enviaEmailTransferenciaCotas(String template, Map<String, Object> parametros, String email, String subject) {
        try {
            MailSenderUtil mail = new MailSenderUtil("", "");
            String messageTemplate = mail.templateFromFile(template);
            parametros.put("SERVER.HOST", mail.getHostName());

            // Prepara o texto e template do e-mail
            String messageBody = XMail.transformMailTemplate(messageTemplate, parametros);
            mail.addEmail(email);
            mail.setSubject(subject);
            mail.setMessage(messageBody);
            mail.send();
        } catch (Exception e) {
            logger.error(
                    "Não foi possível enviar o e-mail de confirmação. Favor contactar o administrador do sistema.",
                    e);
            throw new SGIWarnException(
                    "Não foi possível enviar o e-mail de confirmação. Favor contactar o administrador do sistema.");
        }
    }

    public void enviaEmailRecusarTransferencia(TransferenciaCotasTCRAE transferenciaCotasTCRAE) {
        try {
            if(!ObjectUtil.allNotNull(transferenciaCotasTCRAE.getContaCorrentePessoaDestino().getPessoa().getEmail())) {
                logger.error("E-mail Não encontrado!");
                return;
            }
            MailSenderUtil mail = new MailSenderUtil("", "");

            String messageTemplate = mail
                    .templateFromFile("car/templates/recusaanalisetransferencia.html");

            Map<String, Object> map = new HashMap<>();
            map.put("CAR.NUMERO", transferenciaCotasTCRAE.getContaCorrenteCarOrigem().getCar().getNumero());
            map.put("PESSOA.EMAIL", transferenciaCotasTCRAE.getContaCorrentePessoaDestino().getPessoa().getEmail());
            map.put("MOTIVO.RECUSA", transferenciaCotasTCRAE.getMotivoRecusa());
            map.put("SERVER.HOST", mail.getHostName());

            // Prepara o texto e template do e-mail
            String messageBody = XMail.transformMailTemplate(messageTemplate,
                    map);

            mail.addEmail(transferenciaCotasTCRAE.getContaCorrentePessoaDestino().getPessoa().getEmail());
            mail.setSubject("ÓRGÃO AMBIENTAL - CAR");
            mail.setMessage(messageBody);
            mail.send();
        } catch (Exception e) {
            String message = "Ocorreu um erro durante o envio do e-mail de confirmação para o endereão "
                    + "<"
                    + (transferenciaCotasTCRAE.getContaCorrentePessoaDestino().getPessoa().getEmail() != null ?
                    transferenciaCotasTCRAE.getContaCorrentePessoaDestino().getPessoa().getEmail() : "INCORRETO")
                    + "> .";
            logger.error(message);
            throw new SGIWarnException(message);
        }
    }

    public void enviaEmailParticipesTransferenciaCotas(ProcessoAdministrativoParticipe participe,
                                                       TransferenciaCotasTCRAE transferenciaCotasTCRAE,
                                                       String template) {
        if (participe.getPessoa().getEmail() == null || participe.getPessoa().getEmail().isEmpty()) {
            logger.error("E-mail Não encontrado");
            return;
        }

        Map<String, Object> parametros = new HashMap<>();
        parametros.put("PARTICIPE.NOME", TipoPessoa.FISICA.equals(participe.getPessoa().getTipo()) ?
                participe.getPessoa().getNomePessoa() : participe.getPessoa().getNomeRazao());
        parametros.put("PESSOA.TRANSFERENCIA.NOME", TipoPessoa.FISICA.equals(transferenciaCotasTCRAE.getContaCorrentePessoaDestino().getPessoa().getTipo()) ?
                transferenciaCotasTCRAE.getContaCorrentePessoaDestino().getPessoa().getNomePessoa() : transferenciaCotasTCRAE.getContaCorrentePessoaDestino().getPessoa().getNomeRazao());
        parametros.put("CAR.NUMERO", transferenciaCotasTCRAE.getContaCorrenteCarOrigem().getCar().getNumero());
        if(transferenciaCotasTCRAE.getDataAceiteRecusaTransferencia() != null){
            parametros.put("CAR.DATAVALIDACAO", DateUtil.format(transferenciaCotasTCRAE.getDataAceiteRecusaTransferencia()));
        }

        this.enviaEmailTransferenciaCotas(template, parametros, participe.getPessoa().getEmail(),
                "ÓRGÃO AMBIENTAL::CAR - Aceite de Transferência de Cotas");
    }

    public void enviaEmailTermoTransferenciaCotas(TransferenciaCotasTCRAE transferenciaCotasTCRAE,
                                                              String template) {
        ContaCorrentePessoa contaCorrentePessoa = transferenciaCotasTCRAE.getContaCorrentePessoaDestino();
        if (contaCorrentePessoa.getPessoa().getEmail() == null ||
                contaCorrentePessoa.getPessoa().getEmail().isEmpty()) {
            logger.error("E-mail Não encontrado");
            return;
        }

        Map<String, Object> parametros = new HashMap<>();
        parametros.put("PESSOA.NOME", TipoPessoa.FISICA.equals(contaCorrentePessoa.getPessoa().getTipo()) ?
                contaCorrentePessoa.getPessoa().getNomePessoa() : contaCorrentePessoa.getPessoa().getNomeRazao());
        parametros.put("CAR.NUMERO", transferenciaCotasTCRAE.getContaCorrenteCarOrigem().getCar().getNumero());

        this.enviaEmailTransferenciaCotas(template, parametros, contaCorrentePessoa.getPessoa().getEmail(),
                "ÓRGÃO AMBIENTAL::CAR - Aprovação de Transferência de Cotas");
    }

    public void enviaEmailTermoTransferenciaCotasPessoaParaPessoa(TransferenciaCotasTCRAE transferenciaCotasTCRAE,
                                                        String template) {
        ContaCorrentePessoa contaCorrentePessoaDestino = transferenciaCotasTCRAE.getContaCorrentePessoaDestino();

        Map<String, Object> parametros = new HashMap<>();
        ContaCorrentePessoa contaCorrentePessoaOrigem = transferenciaCotasTCRAE.getContaCorrentePessoaOrigem();
        parametros.put("PESSOA.ORIGEM", TipoPessoa.FISICA.equals(contaCorrentePessoaOrigem.getPessoa().getTipo()) ?
                contaCorrentePessoaOrigem.getPessoa().getNomePessoa() : contaCorrentePessoaOrigem.getPessoa().getNomeRazao());
        parametros.put("NUMERO.TERMO", transferenciaCotasTCRAE.getNumero());
        parametros.put("CPF.CNPJ_DESTINO", contaCorrentePessoaDestino.getPessoa().getNumeroIdentificacao());
        parametros.put("NOME.RAZAO.SOCIAL_DESTINO", TipoPessoa.FISICA.equals(contaCorrentePessoaDestino.getPessoa().getTipo()) ?
                contaCorrentePessoaDestino.getPessoa().getNomePessoa() : contaCorrentePessoaDestino.getPessoa().getNomeRazao());

        if (contaCorrentePessoaOrigem.getPessoa().getEmail() == null ||
                contaCorrentePessoaOrigem.getPessoa().getEmail().isEmpty()) {
            logger.error("E-mail Não encontrado");
            return;
        }
        this.enviaEmailTransferenciaCotas(template, parametros, contaCorrentePessoaOrigem.getPessoa().getEmail(),
                "ÓRGÃO AMBIENTAL::CAR - Validação de Termo de Transferência de Cotas");
    }

    public void enviaEmailAceitatransferenciaPessoaParaPessoa(TransferenciaCotasTCRAE transferencia, String template) {

        ContaCorrentePessoa contaCorrentePessoa = transferencia.getContaCorrentePessoaDestino();
        if (contaCorrentePessoa.getPessoa().getEmail() == null ||
                contaCorrentePessoa.getPessoa().getEmail().isEmpty()) {
            logger.error("E-mail Não encontrado");
            return;
        }

        Map<String, Object> parametros = new HashMap<>();
        parametros.put("PESSOA.NOME.DESTINO", TipoPessoa.FISICA.equals(contaCorrentePessoa.getPessoa().getTipo()) ?
                contaCorrentePessoa.getPessoa().getNomePessoa(): contaCorrentePessoa.getPessoa().getNomeRazao());
        parametros.put("PESSOA.NOME.ORIGEM", TipoPessoa.FISICA.equals(transferencia.getContaCorrentePessoaOrigem().getPessoa().getTipo()) ?
                transferencia.getContaCorrentePessoaOrigem().getPessoa().getNomePessoa()
                + " - " + transferencia.getContaCorrentePessoaOrigem().getPessoa().getNumeroIdentificacao():
                transferencia.getContaCorrentePessoaOrigem().getPessoa().getNomeRazao()
                + " - " + transferencia.getContaCorrentePessoaOrigem().getPessoa().getNumeroIdentificacao());

        this.enviaEmailTransferenciaCotas(template, parametros, contaCorrentePessoa.getPessoa().getEmail(),
                "ÓRGÃO AMBIENTAL::CAR - Aceite de Transferência de Cotas");
    }

    public void enviaEmailRecusaTransferenciaPessoaParaPessoa(TransferenciaCotasTCRAE transferencia, String template) {

        ContaCorrentePessoa contaCorrentePessoa = transferencia.getContaCorrentePessoaDestino();
        if (contaCorrentePessoa.getPessoa().getEmail() == null ||
                contaCorrentePessoa.getPessoa().getEmail().isEmpty()) {
            logger.error("E-mail Não encontrado");
            return;
        }

        Map<String, Object> parametros = new HashMap<>();
        parametros.put("PESSOA.NOME.DESTINO", TipoPessoa.FISICA.equals(contaCorrentePessoa.getPessoa().getTipo()) ?
                contaCorrentePessoa.getPessoa().getNomePessoa() : contaCorrentePessoa.getPessoa().getNomeRazao());
        parametros.put("PESSOA.NOME.ORIGEM", TipoPessoa.FISICA.equals(transferencia.getContaCorrentePessoaOrigem().getPessoa().getTipo()) ?
                transferencia.getContaCorrentePessoaOrigem().getPessoa().getNomePessoa()
                + " - " + transferencia.getContaCorrentePessoaOrigem().getPessoa().getNumeroIdentificacao():
                transferencia.getContaCorrentePessoaOrigem().getPessoa().getNomeRazao()
                + " - " + transferencia.getContaCorrentePessoaOrigem().getPessoa().getNumeroIdentificacao());

        this.enviaEmailTransferenciaCotas(template, parametros, contaCorrentePessoa.getPessoa().getEmail(),
                "ÓRGÃO AMBIENTAL::CAR - Recusa de Transferência de Cotas");
    }

    public void enviaEmailAceiteRecusaPedidoCompensacao(TransferenciaCotasTCRAE transferencia, Pessoa participeCarDestino,
                                                        String template, String subject) {
        if (participeCarDestino.getEmail() == null ||
                participeCarDestino.getEmail().isEmpty()) {
            logger.error("E-mail Não encontrado");
            return;
        }

        Map<String, Object> parametros = new HashMap<>();
        parametros.put("NOME.PESSOA.TRANSFERENCIA", TipoPessoa.FISICA.equals(transferencia.getContaCorrentePessoaOrigem().getPessoa().getTipo()) ?
                transferencia.getContaCorrentePessoaOrigem().getPessoa().getNomePessoa()
                        + " - " + transferencia.getContaCorrentePessoaOrigem().getPessoa().getNumeroIdentificacao():
                transferencia.getContaCorrentePessoaOrigem().getPessoa().getNomeRazao()
                        + " - " + transferencia.getContaCorrentePessoaOrigem().getPessoa().getNumeroIdentificacao());
        parametros.put("NOME.PESSOA.COMPENSACAO", TipoPessoa.FISICA.equals(participeCarDestino.getTipo()) ?
                participeCarDestino.getNomePessoa() : participeCarDestino.getNomeRazao());
        parametros.put("TERMO.TRANSFERENCIA", transferencia.getNumero());

        this.enviaEmailTransferenciaCotas(template, parametros, participeCarDestino.getEmail(), subject);
    }

    public void enviaEmailCompensacaoParaResponsavelTransferencia(Pessoa pessoa, CAR model) {

        // Buscando usuário
        if (pessoa == null) {
            throw new SGIInfoException("Pessoa Cadastrante Não encontrada!");
        }

        if (pessoa.getEmail() == null || pessoa.getEmail().isEmpty()) {
            logger.error("E-mail Não encontrado");
            return;
        }
        try {
            MailSenderUtil mail = new MailSenderUtil("", "");
            String messageTemplate = mail.templateFromFile("car/templates/compensacaoportransferenciacotas.html");

            Map<String, Object> map = new HashMap<>();
            map.put("PESSOA.NOME", pessoa.getNomePessoa());
            map.put("IMOVEL.NOME", model.getImovel().getNome());
            map.put("CAR.NUMERO", model.getNumero());
            map.put("SERVER.HOST", mail.getHostName());

            // Prepara o texto e template do e-mail
            String messageBody = XMail.transformMailTemplate(messageTemplate,
                    map);

            mail.addEmail(pessoa.getEmail());
            mail.setSubject("ÓRGÃO AMBIENTAL::CAR - Compensasão");
            mail.setMessage(messageBody);
            mail.send();
        } catch (Exception e) {
            logger.error(
                    "Não foi possível enviar o e-mail de confirmação. Favor contactar o administrador do sistema.",
                    e);
            throw new SGIWarnException(
                    "Não foi possível enviar o e-mail de confirmação. Favor contactar o administrador do sistema.");
        }
    }

    public void enviaEmailCancelamentoCondominio(Pessoa pessoaCadastrante,String listParticipe,
                                                 MovimentacaoCompensacao movimentacao) throws SGIException {
        String path = "";
        Map<String, Object> map = new HashMap<>();

        // valida cadastrante
        if (pessoaCadastrante == null) {
            throw new SGIInfoException("Pessoa Cadastrante Não encontrada!");
        }

        if (pessoaCadastrante.getEmail() == null || pessoaCadastrante.getEmail().isEmpty()) {
            logger.error("E-mail Não encontrado");
            return;
        }

        try {

            MailSenderUtil mail = new MailSenderUtil("", "pessoaCadastrante");
            if (listParticipe.equals("destino")) {
                path = "car/templates/cancelamentocondominiodestino.html";
                map.put("CAR.NUMERO", movimentacao.getCarDestino().getNumero());
            } else if (listParticipe.equals("origem")) {
                path = "car/templates/cancelamentocondominioorigem.html";
                map.put("CAR.NUMERO", movimentacao.getCarDestino().getNumero());
            }

            // recuperando Html que será utilizado no template do email
            String messageTemplate = mail.templateFromFile(path);

            map.put("PESSOA.NOME", pessoaCadastrante.getNomePessoa());
            map.put("SERVER.HOST",
                    XContext.VariableModule.getVariableByName("SERVER.HOST"));

            // Prepara o texto e template do e-mail
            String messageBody = XMail.transformMailTemplate(messageTemplate,
                    map);

            mail.addEmail(pessoaCadastrante.getEmail());
            mail.setSubject("ÓRGÃO AMBIENTAL::CAR - Compensasão");
            mail.setMessage(messageBody);
            mail.send();

        } catch (Exception e) {
            logger.error(
                    "Não foi possível enviar o e-mail de cancelamento da area de Compensasão. Favor contactar o administrador do sistema.",
                    e);
            throw new SGIWarnException(
                    "Não foi possível enviar o e-mail de Cancelamento da área de Compensasão. Favor contactar o administrador do sistema.");

        }
    }
}
