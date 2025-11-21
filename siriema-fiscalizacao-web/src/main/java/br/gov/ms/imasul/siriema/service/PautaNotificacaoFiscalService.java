package br.gov.ms.imasul.siriema.service;

import br.gov.ms.imasul.siriema.bo.INotificacaoFiscalBO;
import br.gov.ms.imasul.siriema.entity.*;
import br.gov.ms.sgi.crud.exception.SGIException;

import java.util.*;

public class PautaNotificacaoFiscalService implements IPautaNotificacaoFiscalService {

    private List<NotificacaoFiscal> notificacaoList = new ArrayList<>();
    private Map<Pessoa, List<NotificacaoFiscal>> pessoaNotificacaoListMap = new HashMap<>();
    private Map<Pessoa, List<NotificacaoFiscal>> pessoaNotificacaoListMapSelecionadas = new HashMap<>();

    @Override
    public List<NotificacaoFiscal> getByPessoaFiscalizada(Pessoa pessoaFiscalizada,INotificacaoFiscalBO notificacaoFiscalBO) {
        List<NotificacaoFiscal> notificacaoList = Collections.emptyList();
        if(pessoaFiscalizada != null ){
            notificacaoList = notificacaoFiscalBO.findByPessoaFiscalizada(pessoaFiscalizada);
            pessoaNotificacaoListMap.put(pessoaFiscalizada,notificacaoList);

        }
        return notificacaoList;
    }

    @Override
    public void initMapPessoaFiscalizada(Pessoa pessoaFiscalizada,INotificacaoFiscalBO notificacaoFiscalBO) {

        if(pessoaFiscalizada != null ){
            List<NotificacaoFiscal> notificacaoList = notificacaoFiscalBO.findByPessoaFiscalizada(pessoaFiscalizada);
            pessoaNotificacaoListMap.put(pessoaFiscalizada,notificacaoList);

        }
    }

    @Override
    public List<NotificacaoFiscal> getListaNotificacaoMap(Pessoa pessoaFiscalizada) {

        if(pessoaFiscalizada != null ){
           return pessoaNotificacaoListMap.get(pessoaFiscalizada);
        }
        else{
            throw new SGIException("Pessoa fiscalizada não pode ser vazia.");
        }
    }

    @Override
    public void adicionarNotificacaoAPauta() {
        for(Map.Entry<Pessoa, List<NotificacaoFiscal>> pessoaNotificacaoMap : pessoaNotificacaoListMap.entrySet()) {
            this.notificacaoList = new ArrayList<>();
            Pessoa pessoa = pessoaNotificacaoMap.getKey();
            List<NotificacaoFiscal> notificacaoList = pessoaNotificacaoMap.getValue();

            for(NotificacaoFiscal notificacao : notificacaoList){
                if(notificacao.isAdicionadoAPauta() && !this.notificacaoList.contains(notificacao)){
                    this.notificacaoList.add(notificacao);
                }
            }
            if(!this.notificacaoList.isEmpty())
                this.pessoaNotificacaoListMapSelecionadas.put(pessoa, this.notificacaoList);
            else
                this.pessoaNotificacaoListMapSelecionadas.remove(pessoa);
        }
    }

    @Override
    public boolean existeItemAdicionadoAPautaNaPessoaFiscalizada(Pessoa pessoaFiscalizada) {
        if(pessoaFiscalizada != null) {
            List<NotificacaoFiscal> notificacaoList = this.pessoaNotificacaoListMapSelecionadas.get(pessoaFiscalizada);
            return notificacaoList != null && !notificacaoList.isEmpty();
        }
        return false;
    }

    @Override
    public boolean existeItemAdicionadoAPauta() {
        return this.pessoaNotificacaoListMapSelecionadas.isEmpty() ? false : true;
    }

    @Override
    public void adicionarNotificacaoAoItemDaPauta(Pessoa pessoaFiscalizada, PautaFiscalizacaoItem item) {
        List<NotificacaoFiscal> notificacaoList = pessoaNotificacaoListMapSelecionadas.get(pessoaFiscalizada);
        if(notificacaoList != null){
            List<PautaFiscalizacaoItemNotificacao> itemNotificacaoList = item.getNotificacaoList();
            for (NotificacaoFiscal notificacao : notificacaoList) {
                PautaFiscalizacaoItemNotificacao itemNotificacao = new PautaFiscalizacaoItemNotificacao();
                itemNotificacao.setNotificacao(notificacao);
                itemNotificacao.setPautaFiscalizacaoItem(item);
                itemNotificacaoList.add(itemNotificacao);
            }
        }

    }

    //Método não utilizado, o mesmo está sendo chamado pelo um método no MB que também está com @Deprecated ( addMunicipioToListAndFiltraItemPauta())
    //Refatorado no método: filtraNotificacaoMunicipio();
    @Deprecated
    @Override
    public void filtraNotificacaoPorMunicipio(Set<Municipio> municipioList, INotificacaoFiscalBO notificacaoBO) {

        for(Map.Entry<Pessoa, List<NotificacaoFiscal>> pessoaNotificacaoMap : pessoaNotificacaoListMap.entrySet()) {
            this.notificacaoList = new ArrayList<>();
            Pessoa pessoa = pessoaNotificacaoMap.getKey();
            List<NotificacaoFiscal> notificacaoList = pessoaNotificacaoMap.getValue();

            if(municipioList.isEmpty()) {
				this.notificacaoList = notificacaoBO.findByPessoaFiscalizada(pessoa);
            } else {
                for(NotificacaoFiscal notificiacao : notificacaoList){
                    for(Municipio municipio : municipioList) {
                        if(notificiacao.getMunicipioLavratura() != null && notificiacao.getMunicipioLavratura().equals(municipio)){
                            this.notificacaoList.add(notificiacao);
                        }
                    }
                }
            }
            this.pessoaNotificacaoListMap.put(pessoa, this.notificacaoList);
        }
    }

    @Override
    public List<NotificacaoFiscal> filtraNotificacaoMunicipio(Set<Municipio> municipioList, List<NotificacaoFiscal> notificacaoList) {

        List<NotificacaoFiscal> listFiltroMunicipio = new ArrayList<>();

        for(Municipio municipio : municipioList){
            for(NotificacaoFiscal notificacaoFiscal : notificacaoList)
                if(notificacaoFiscal.getMunicipioLavratura() != null && notificacaoFiscal.getMunicipioLavratura().equals(municipio)){
                    listFiltroMunicipio.add(notificacaoFiscal);
                }

        }
        return listFiltroMunicipio;
    }

    @Override
    public Map<Pessoa, List<NotificacaoFiscal>> getPessoaNotificacaoListMap() {
        return pessoaNotificacaoListMap;
    }

    @Override
    public void removePessoaMapSelecionado(Pessoa pessoaFiscalizada) {
        this.pessoaNotificacaoListMapSelecionadas.remove(pessoaFiscalizada);
    }

    @Override
    public void populaPessoaNotificacaoListMap(Pessoa pessoaFiscalizada, List<NotificacaoFiscal> listNotificacao) {
        if( pessoaFiscalizada != null && !listNotificacao.isEmpty()){
         this.pessoaNotificacaoListMap.put(pessoaFiscalizada, listNotificacao);
        }
    }

    @Override
    public void populaPessoaNotificacaoListMapSelecionado(Pessoa pessoaFiscalizada, List<NotificacaoFiscal> listNotificacao) {
        if( pessoaFiscalizada != null && !listNotificacao.isEmpty()){
            this.pessoaNotificacaoListMapSelecionadas.put(pessoaFiscalizada, listNotificacao);
        }
    }
}
