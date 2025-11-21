package br.gov.ms.imasul.siriema.bo.rule;

import br.gov.ms.imasul.siriema.bo.ContaCorrenteCompensacaoBO;
import br.gov.ms.imasul.siriema.client.MicroServiceGeoBiomaClient;
import br.gov.ms.imasul.siriema.domain.ClasseAreaImovel;
import br.gov.ms.imasul.siriema.domain.SituacaoMovimentoCompensacao;
import br.gov.ms.imasul.siriema.domain.TipoAlternativaCompensacaoCar;
import br.gov.ms.imasul.siriema.entity.*;
import br.gov.ms.imasul.siriema.exception.SaldoMovimentacaoInvalidoException;
import br.gov.ms.imasul.siriema.repository.TcraeCarRepository;
import br.gov.ms.imasul.siriema.util.ObjectUtil;
import br.gov.ms.sgi.crud.exception.SGIException;
import org.apache.commons.collections.CollectionUtils;
import org.codehaus.jettison.json.JSONException;
import javax.inject.Inject;
import javax.inject.Named;
import java.io.IOException;
import java.util.*;

@Named
public class ContaCorrenteTCRAEBO extends ContaCorrenteCompensacaoBO {

    private Bioma bioma;

    @Inject
    TcraeCarRepository tcraeCarRepository;

    @Override
    protected void criaContaCorrente(AreaImovel areaImovel) {
        try {
            if(areaImovel == null)return;

            Map<ClasseAreaImovel, AreaImovel> feicoes = new HashMap<>();
//            feicoes.put(ClasseAreaImovel.AREA_PARA_CONSTITUICAO_DE_CRAE, areaImovel);
            deleteContas(feicoes);

//            Map<Bioma, Double> biomasArea = calculaAreaPorBiomas(areaImovel,feicoes.put(ClasseAreaImovel.AREA_PARA_CONSTITUICAO_DE_CRAE, areaImovel).getCAR().getProjecaoGeorreferenciamento());

        }
        catch (IOException e) {
            e.printStackTrace();
        } catch (JSONException e) {
            e.printStackTrace();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public List<ContaCorrenteCompensacao> criaContaCorrenteCrae(AreaImovel areaImovel, TcraeCar tcraeCar) {
        try {
            if(areaImovel == null) return null;

            if(!temMovimentacoesPorContasCorrentes(tcraeCar)) {
                deleteContasCrae(tcraeCar);
            }

            return montaContaCorrenteCrae(areaImovel, tcraeCar);
        }
        catch (IOException e) {
            e.printStackTrace();
        } catch (JSONException e) {
            e.printStackTrace();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    public List<ContaCorrenteCompensacao> montaContaCorrenteCrae(AreaImovel areaImovel, TcraeCar tcraeCar) {
        try {
            Map<ClasseAreaImovel, AreaImovel> feicoes = new HashMap<>();
//            feicoes.put(ClasseAreaImovel.AREA_PARA_CONSTITUICAO_DE_CRAE, areaImovel);

//            Map<Bioma, Double> biomasArea = calculaAreaPorBiomas(areaImovel, feicoes.put(ClasseAreaImovel.AREA_PARA_CONSTITUICAO_DE_CRAE, areaImovel).getCAR().getProjecaoGeorreferenciamento());
//            return criaContasCorrentesByBiomas(biomasArea, tcraeCar);
            return null;
        }catch (Exception e){
            throw new SGIException(e.getMessage());
        }
    }

    private boolean temMovimentacoesPorContasCorrentes(TcraeCar tcraeCar) {
        List <ContaCorrenteCompensacao> contas = contaCorrenteCompensacaoRepository.findByTcraeCARAndTipoCompensacao(tcraeCar, EnumSet.of(TipoAlternativaCompensacaoCar.AQUISICAO_DE_COTA_DE_RESERVA_AMBIENTAL_ESTADUAL_CRAE));
        return CollectionUtils.isNotEmpty( movimentacaoCompensacaoRepository.findMovimentacoesByContas(contas) );
    }

    private boolean possuiMovimentacoesAtivas(ContaCorrenteCompensacao contaCorrenteCompensacao) {
        return movimentacaoCompensacaoRepository.countAllMovimentacoesAtivas(contaCorrenteCompensacao) > 0;
    }

    private void validaSaldo(ContaCorrenteCompensacao contaCorrenteCompensacao, Double saldoInformado) throws SaldoMovimentacaoInvalidoException{

        Double saldoMovimentacoesPendente = movimentacaoCompensacaoRepository.getSomaDasAreas(contaCorrenteCompensacao, EnumSet.of(SituacaoMovimentoCompensacao.PENDENTE, SituacaoMovimentoCompensacao.AGUARDANDOAPROVACAO, SituacaoMovimentoCompensacao.APROVADO));

        boolean possuiMovimentacaoesAguardandoAprovacaoOuAprovada = movimentacaoCompensacaoRepository.getSomaDasAreas(contaCorrenteCompensacao, EnumSet.of(SituacaoMovimentoCompensacao.AGUARDANDOAPROVACAO, SituacaoMovimentoCompensacao.APROVADO)) > new Double(0);

        if(saldoMovimentacoesPendente > saldoInformado && possuiMovimentacaoesAguardandoAprovacaoOuAprovada){
            throw new SaldoMovimentacaoInvalidoException("", possuiMovimentacaoesAguardandoAprovacaoOuAprovada, SGIException.Level.ERROR);
        }

        if(saldoMovimentacoesPendente > saldoInformado && !possuiMovimentacaoesAguardandoAprovacaoOuAprovada){
            throw new SaldoMovimentacaoInvalidoException("", contaCorrenteCompensacao, SGIException.Level.ERROR);
        }
    }

    @Override
    public TipoAlternativaCompensacaoCar getTipoAlternativaCompensacaoCar() {
        return TipoAlternativaCompensacaoCar.AQUISICAO_DE_COTA_DE_RESERVA_AMBIENTAL_ESTADUAL_CRAE;
    }

    @Override
    public ClasseAreaImovel getClasseAreaImovel() {
        return null;
//        return ClasseAreaImovel.AREA_PARA_CONSTITUICAO_DE_CRAE;
    }

    @Override
    public void deleteContas(Map<ClasseAreaImovel, AreaImovel> feicoes) throws Exception {
        this.car = feicoes.get(ClasseAreaImovel.AREA_TOTAL_DO_IMOVEL).getCAR();

        List<ContaCorrenteCompensacao> contas = contaCorrenteCompensacaoRepository.
                findByCARAndTipoCompensacao(car, EnumSet.of(getTipoAlternativaCompensacaoCar()));
        TcraeCar tcraeCAR = tcraeCarRepository.buscaTcraeCarByCar(car);

        dao.delete(tcraeCAR);
        dao.deleteFromList(contas);
        dao.flush();

    }

    public void deleteContasCrae(TcraeCar tcraeCar) throws Exception {
        List<ContaCorrenteCompensacao> contas = contaCorrenteCompensacaoRepository.
                findByTcraeCARAndTipoCompensacao(tcraeCar, EnumSet.of(getTipoAlternativaCompensacaoCar()));
        if(CollectionUtils.isNotEmpty(contas)) {
            dao.deleteFromList(contas);
        }
    }

    public List<ContaCorrenteCompensacao> criaContasCorrentesByBiomas(Map<Bioma, Double> biomas, TcraeCar tcraeCar) {
        contas = new ArrayList<>();

        for(Map.Entry<Bioma, Double> entry: biomas.entrySet()){
            Bioma bioma = entry.getKey();
            Double saldo = entry.getValue();
            ContaCorrenteCompensacao contaCorrenteCompensacao = criaContaCorrente(bioma, saldo, tcraeCar);
            contaCorrenteCompensacao.setTcraeCar(tcraeCar);
            contaCorrenteCompensacao.setCar(tcraeCar.getCar());
            contaCorrenteCompensacao.setQuantidadeCotasOriginal(saldo);
            if (!contaCorrenteCompensacao.isPersistent()) {
                contaCorrenteCompensacao.setAtivo(true);
            }
            contas.add(contaCorrenteCompensacao);
        }

        return contas;
    }

    public ContaCorrenteCompensacao criaContaCorrente(Bioma bioma, Double saldo, TcraeCar tcraeCar) {
        this.bioma = bioma;
        return preencheContaCorrenteCompensacao(getContaCorrenteTCRAE(tcraeCar),bioma, saldo, car);
    }

    @Override
    protected ContaCorrenteCompensacao getContaCorrente(CAR car) {
        return contaCorrenteCompensacaoRepository.getContaByTipoAndBioma(car, getTipoAlternativaCompensacaoCar(), bioma);
    }

    public ContaCorrenteCompensacao getContaCorrenteTCRAE(TcraeCar tcraeCar) {
        return contaCorrenteCompensacaoRepository.getContaByTipoAndBioma(tcraeCar, getTipoAlternativaCompensacaoCar(), bioma);
    }

    @Override
    public  List<MovimentacaoCompensacao> getMovimentacoes(ContaCorrenteCompensacao conta) {
        return movimentacaoCompensacaoRepository
                .findAllMovimentacoesDoacaoByTipoAndBioma(
                        conta.getCar(),
                        getTipoAlternativaCompensacaoCar(),
                        conta.getBioma());
    }

    public ContaCorrenteCompensacao getBiomaTCRAE(CAR car, TipoAlternativaCompensacaoCar tipo){
        return contaCorrenteCompensacaoRepository.getBiomaPorTCRAE(car, tipo);
    }

    public List<ContaCorrenteCompensacao> findByCARAndTipoCompensacaoAtivo(CAR car, EnumSet<TipoAlternativaCompensacaoCar> tipos) {
        return contaCorrenteCompensacaoRepository.findByCARAndTipoCompensacaoAtivo(car, tipos);
    }

    public Double saldoAlocadoPorContaCorrenteCompensacao(ContaCorrenteCompensacao conta){
        Double saldoAlocado = 0.0d;
        return getSaldoMovimentacoes(conta, saldoAlocado)
                + getSaldoTransferencias(conta, saldoAlocado);
    }

    public Double getSaldoMovimentacoes(ContaCorrenteCompensacao conta, Double saldoAlocado) {
        List<MovimentacaoCompensacao> movimentacoes = getMovimentacoesTCRAE(conta);
        for (MovimentacaoCompensacao movimentacao : movimentacoes) {
            saldoAlocado += movimentacao.getValor();
        }
        return saldoAlocado;
    }

    public Double getSaldoTransferencias(ContaCorrenteCompensacao conta, Double saldoAlocado) {
        List<TransferenciaCotasTCRAE> transferencias = getTransferencias(conta);
        if(ObjectUtil.allNotNull(transferencias)) {
            for (TransferenciaCotasTCRAE transferencia : transferencias) {
                saldoAlocado += transferencia.getSaldo();
            }
        }
        return saldoAlocado;
    }

}
