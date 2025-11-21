package br.gov.ms.imasul.siriema.service;

import br.gov.ms.imasul.siriema.bo.INotificacaoFiscalBO;
import br.gov.ms.imasul.siriema.entity.Municipio;
import br.gov.ms.imasul.siriema.entity.NotificacaoFiscal;
import br.gov.ms.imasul.siriema.entity.PautaFiscalizacaoItem;
import br.gov.ms.imasul.siriema.entity.Pessoa;

import java.util.List;
import java.util.Map;
import java.util.Set;

public interface IPautaNotificacaoFiscalService {

     List<NotificacaoFiscal> getByPessoaFiscalizada(Pessoa pessoa,INotificacaoFiscalBO notificacaoFiscalBO);

     void initMapPessoaFiscalizada(Pessoa pessoa,INotificacaoFiscalBO notificacaoFiscalBO);

     List<NotificacaoFiscal> getListaNotificacaoMap(Pessoa pessoa);

     void adicionarNotificacaoAPauta();

     boolean existeItemAdicionadoAPautaNaPessoaFiscalizada(Pessoa pessoa);

     boolean existeItemAdicionadoAPauta();

     void adicionarNotificacaoAoItemDaPauta(Pessoa pessoaFiscalizada, PautaFiscalizacaoItem item);

     void filtraNotificacaoPorMunicipio(Set<Municipio> municipioList, INotificacaoFiscalBO notificacaoBO);

     List<NotificacaoFiscal> filtraNotificacaoMunicipio(Set<Municipio> municipioList, List<NotificacaoFiscal> notificacaoList);

     Map<Pessoa,List<NotificacaoFiscal>> getPessoaNotificacaoListMap();

     void removePessoaMapSelecionado(Pessoa pessoaFiscalizada);

     void populaPessoaNotificacaoListMap(Pessoa pessoaFiscalizada, List<NotificacaoFiscal> listNotificacao);

     void populaPessoaNotificacaoListMapSelecionado(Pessoa pessoaFiscalizada, List<NotificacaoFiscal> listNotificacao);
}
