package br.com.nexen.florestal.domain.wrapper;

import feign.Response;

import javax.xml.bind.annotation.XmlRootElement;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

@XmlRootElement
public class InfoDAEMSPagasWrapper implements Serializable {

    private String mensagemErro;
    private String quantidadeDAEMS;
    private String isn;
    private String id;
    private String versao;
    private List<DAEMSWrapper> daemsPagas = new ArrayList<>();

    public InfoDAEMSPagasWrapper(Response response) {
        this.id = response.body().toString().split("<DaemsPagas>")[1].split("</DaemsPagas>")[0];
        this.mensagemErro =  response.body().toString().split("<MensagemErro>")[1].split("</MensagemErro>")[0].trim().replace("\r\n", "");
        this.quantidadeDAEMS = response.body().toString().split("<QuantidadeDAEMS>")[1].split("</QuantidadeDAEMS>")[0];
        this.isn = response.body().toString().split("<ISN>")[1].split("</ISN>")[0];
        this.versao = response.body().toString().split("versao=\"")[1].split("\">")[0];
        if(Integer.parseInt(this.quantidadeDAEMS) > 0) {
            for (int i = 0; i < Integer.parseInt(this.quantidadeDAEMS); i++) {
                String valorRetornoXML = this.id.split("<DAEMS>")[i+1].split("</DAEMS>")[0];
                this.daemsPagas.add(new DAEMSWrapper(valorRetornoXML));

            }
        }
    }

    public InfoDAEMSPagasWrapper() {
    }

    public String getMensagemErro() {
        return mensagemErro;
    }

    public void setMensagemErro(String mensagemErro) {
        this.mensagemErro = mensagemErro;
    }

    public String getQuantidadeDAEMS() {
        return quantidadeDAEMS;
    }

    public void setQuantidadeDAEMS(String quantidadeDAEMS) {
        this.quantidadeDAEMS = quantidadeDAEMS;
    }

    public String getIsn() {
        return isn;
    }

    public void setIsn(String isn) {
        this.isn = isn;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getVersao() {
        return versao;
    }

    public void setVersao(String versao) {
        this.versao = versao;
    }

    public List<DAEMSWrapper> getDaemsPagas() {
        return daemsPagas;
    }

    public void setDaemsPagas(List<DAEMSWrapper> daemsPagas) {
        this.daemsPagas = daemsPagas;
    }

    @XmlRootElement
    public static class DAEMSWrapper implements Serializable{
        private String numeroDaems;
        private String valorPago;
        private String valorMulta;
        private String valorJuros;
        private String valorTotal;
        private String dataPagamento;

        public DAEMSWrapper() {
        }

        public DAEMSWrapper(String response) {
            this.numeroDaems = response.toString().split("<num>")[1].split("</num>")[0];
            this.valorPago = response.toString().split("<vlP>")[1].split("</vlP>")[0];
            this.valorMulta = response.toString().split("<vlM>")[1].split("</vlM>")[0];
            this.valorJuros = response.toString().split("<vlJ>")[1].split("</vlJ>")[0];
            this.valorTotal = response.toString().split("<vlT>")[1].split("</vlT>")[0];
            this.dataPagamento = response.toString().split("<dtPgto>")[1].split("</dtPgto>")[0];
        }

        public DAEMSWrapper(Response response) {
            this.numeroDaems = response.body().toString().split("<num>")[1].split("</num>")[0];
            this.valorPago = response.body().toString().split("<vlP>")[1].split("</vlP>")[0];
            this.valorMulta = response.body().toString().split("<vlM>")[1].split("</vlM>")[0];
            this.valorJuros = response.body().toString().split("<vlJ>")[1].split("</vlJ>")[0];
            this.valorTotal = response.body().toString().split("<vlT>")[1].split("</vlT>")[0];
            this.dataPagamento = response.body().toString().split("<dtPgto>")[1].split("</dtPgto>")[0];
        }

        public String getNumeroDaems() {
            return numeroDaems;
        }

        public void setNumeroDaems(String numeroDaems) {
            this.numeroDaems = numeroDaems;
        }

        public String getValorPago() {
            return valorPago;
        }

        public void setValorPago(String valorPago) {
            this.valorPago = valorPago;
        }

        public String getValorMulta() {
            return valorMulta;
        }

        public void setValorMulta(String valorMulta) {
            this.valorMulta = valorMulta;
        }

        public String getValorJuros() {
            return valorJuros;
        }

        public void setValorJuros(String valorJuros) {
            this.valorJuros = valorJuros;
        }

        public String getValorTotal() {
            return valorTotal;
        }

        public void setValorTotal(String valorTotal) {
            this.valorTotal = valorTotal;
        }

        public String getDataPagamento() {
            return dataPagamento;
        }

        public void setDataPagamento(String dataPagamento) {
            this.dataPagamento = dataPagamento;
        }
    }



}
