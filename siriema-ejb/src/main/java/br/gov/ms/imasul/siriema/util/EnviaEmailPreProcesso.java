package br.gov.ms.imasul.siriema.util;

import br.com.nexen.xfweb.mail.XMail;
import br.gov.ms.imasul.siriema.client.HostClient;
import br.gov.ms.imasul.siriema.domain.TipoPessoa;
import br.gov.ms.imasul.siriema.entity.Pessoa;
import br.gov.ms.imasul.siriema.entity.PessoaProcesso;
import br.gov.ms.imasul.siriema.mail.MailSenderUtil;
import br.gov.ms.sgi.crud.exception.SGIException;
import org.apache.log4j.Logger;

import javax.inject.Inject;
import javax.inject.Named;
import java.io.Serializable;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

@Named
public class EnviaEmailPreProcesso implements Serializable {

    protected static Logger logger = Logger.getRootLogger();

    public void enviaEmailCAT(PessoaProcesso pessoaProcesso, String emailDestinatario, PessoaProcesso tecnicoProcesso)  throws SGIException {
        try {

            MailSenderUtil mail = new MailSenderUtil("", "");
            String messageTemplate = mail.templateFromFile("gpla/templates/avisocat.html");

            Map<String, Object> map = new HashMap<>();
            map.put("NUMERO.PROCESSO", pessoaProcesso.getProcesso().getNumero());
            map.put("TIPO.PROCESSO", pessoaProcesso.getProcesso().getTipoProcesso().getNome());
            map.put("EMPREENDIMENTO.NOME", pessoaProcesso.getProcesso().getEmpreendimento().getNome());
            map.put("PESSOA.REQUERENTE", pessoaProcesso.getPessoa().getNomeCompleto());
            map.put("PESSOA.TECNICO",  tecnicoProcesso != null ? tecnicoProcesso.getPessoa().getNomeCompleto() : "");
            map.put("PESSOA.EMAIL", emailDestinatario);
            map.put("PESSOA.TELEFONE", pessoaProcesso.getPessoa().getTelefone());
            map.put("DATA.SOLICITACAO", DateUtil.format(new Date()));
            map.put("SERVER.HOST", mail.getHostName());


            String messageBody = XMail.transformMailTemplate(messageTemplate, map);
            mail.addEmail(emailDestinatario);
            if (HostClient.isProfileProducao()){
                mail.addDefault("atendimento@imasul.ms.gov.br");
            }else {
                mail.addDefault("wow@battle.up");
            }
            mail.setSubject("IMASUL - Processos de Licenciamento Ambiental. ");
            mail.setMessage(messageBody);
            mail.send();

        } catch (Exception e) {
            String message = "Ocorreu um erro durante o envio do e-mail de confirmação para o endereço "
                    + "<"
                    + (pessoaProcesso != null ? pessoaProcesso.getPessoa().getEmail() : "INCORRETO")
                    + "> .";
            logger.error(message);
            throw new SGIException(message, SGIException.Level.ERROR);
        }

    }

}
