package br.gov.ms.imasul.siriema.util;

import br.com.nexen.xfweb.mail.XMail;
import br.gov.ms.imasul.siriema.domain.wrapper.PessoaFisicaWrapper;
import br.gov.ms.imasul.siriema.domain.wrapper.SolicitacaoWrapper;
import br.gov.ms.imasul.siriema.exception.FalhaEnvioEmailException;
import br.gov.ms.imasul.siriema.mail.MailSenderUtil;
import br.gov.ms.sgi.crud.exception.SGIErrorException;
import org.apache.log4j.Logger;

import javax.inject.Inject;
import javax.inject.Named;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

@Named
public class EmailServicosUtil implements Serializable {

    @Inject
    LoggerUtil loggerUtil;

    protected static Logger logger = Logger.getRootLogger();

    public void enviaEmailSolicitacaoServico(PessoaFisicaWrapper pessoa, SolicitacaoWrapper model, String mensagem, String path)
            throws FalhaEnvioEmailException {
        try {
            if (pessoa == null) {
                throw new SGIErrorException("Pessoa não encontrada!");
            }

            if (pessoa.getEmail() == null || pessoa.getEmail().isEmpty()) {
                logger.error("E-mail não encontrado!");
                return;
            }
            MailSenderUtil mail = new MailSenderUtil("", "");

            String messageTemplate = mail.templateFromFile(path);

            Map<String, Object> map = new HashMap<>();
            map.put("PESSOA.NOME", pessoa.getNomeCompleto());
            map.put("SOLICITACAO.NUMERO", model.getNumero());
            map.put("SOLICITACAO.TIPOSOLICITACAO", model.getTipoSolicitacao().getValor());
            map.put("PESSOA.EMAIL", pessoa.getEmail());
            map.put("SOLICITACAO.MENSAGEM", mensagem);

            map.put("SERVER.HOST", mail.getHostName());

            // Prepara o texto e template do e-mail
            String messageBody = XMail.transformMailTemplate(messageTemplate,
                    map);

            mail.addEmail(pessoa.getEmail());
            mail.setSubject("IMASUL - Solicitação de Serviços");
            mail.setMessage(messageBody);
            mail.send();
        } catch (Exception e) {
            String message = "Ocorreu um erro durante o envio do e-mail de confirmação para o endereço "
                    + "<"
                    + (pessoa != null ? pessoa.getEmail() : "INCORRETO")
                    + "> .";
            logger.error(message);
            throw new FalhaEnvioEmailException(message);
        }
    }

}
