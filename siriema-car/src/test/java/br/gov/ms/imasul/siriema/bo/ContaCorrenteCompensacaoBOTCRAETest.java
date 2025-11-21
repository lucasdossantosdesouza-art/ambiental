package br.gov.ms.imasul.siriema.bo;

import br.gov.ms.imasul.siriema.bo.rule.ContaCorrenteTCRAEBO;
import br.gov.ms.imasul.siriema.client.MicroServiceGeoBiomaClient;
import br.gov.ms.imasul.siriema.domain.ClasseAreaImovel;
import br.gov.ms.imasul.siriema.entity.*;
import junit.framework.Assert;
import org.codehaus.jettison.json.JSONException;
import org.junit.Before;
import org.junit.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.MockitoAnnotations;

import java.io.IOException;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;
import static org.mockito.ArgumentMatchers.any;

public class ContaCorrenteCompensacaoBOTCRAETest {
    @InjectMocks
    ContaCorrenteCompensacaoBO contaCorrenteCompensacaoBO = new ContaCorrenteTCRAEBO();

    @Mock
    private BiomaBO biomaBo;

    @Before
    public void init() throws Exception {
        MockitoAnnotations.initMocks(this);


        Mockito.when(new MicroServiceGeoBiomaClient().getIntersectionByBioma(any(br.gov.ms.imasul.siriema.domain.Bioma.class))).thenReturn(criarListaBiomas());

        Mockito.when(biomaBo.getBiomaCerrado()).thenReturn(criarBiomaCerrado());
        Mockito.when(biomaBo.getBiomaPantanal()).thenReturn(criarBiomaPantanal());
        Mockito.when(biomaBo.getBiomaMataAtlantica()).thenReturn(criarBiomaMataAtlantica());
    }

    @Test
    public void testBuildJsonToCRAE() {
        AreaImovel areaImovel = new AreaImovel();
        areaImovel.setId(539070);
        CAR car = new CAR();
        Imovel imovel = new Imovel();
        List<ImovelBioma> imoveisBioma = new ArrayList<>();

        Bioma pantanal = new Bioma();
        Bioma cerrado = new Bioma();
        Bioma mataAtlantica = new Bioma();

        pantanal.setNome("BIOMA CERRADO");
        cerrado.setNome("BIOMA MATA ATLÂNTICA");
        mataAtlantica.setNome("AREA DE USO RESTRITO DA PLANICIE INUNDAVEL DO PANTANTAL");

        imoveisBioma.add(new ImovelBioma(imovel, pantanal));
        imoveisBioma.add(new ImovelBioma(imovel, cerrado));
        imoveisBioma.add(new ImovelBioma(imovel, mataAtlantica));
        imovel.getImovelBiomas().addAll(imoveisBioma);

        car.setImovel(imovel);
        areaImovel.setCAR(car);
        try {
            Assert.assertNotNull(contaCorrenteCompensacaoBO.buildJson(areaImovel));
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    @Test
    public void testGetBiomasByCar() {

        CAR car = new CAR();
        Imovel imovel = new Imovel();
        List<ImovelBioma> imoveisBioma = new ArrayList<>();

        Bioma pantanal = new Bioma();
        Bioma cerrado = new Bioma();
        Bioma mataAtlantica = new Bioma();

        pantanal.setNome("BIOMA CERRADO");
        cerrado.setNome("BIOMA MATA ATLÂNTICA");
        mataAtlantica.setNome("AREA DE USO RESTRITO DA PLANICIE INUNDAVEL DO PANTANTAL");

        imoveisBioma.add(new ImovelBioma(imovel, pantanal));
        imoveisBioma.add(new ImovelBioma(imovel, cerrado));
        imoveisBioma.add(new ImovelBioma(imovel, mataAtlantica));
        imovel.getImovelBiomas().addAll(imoveisBioma);

        car.setImovel(imovel);

        Assert.assertEquals(3, contaCorrenteCompensacaoBO.getBiomasByCar(car).size());
    }

    @Test
    public void calculaAreaCraePorBiomas() throws Exception {
        CAR car = new CAR();
        car.setProjecaoGeorreferenciamento(new Projecao());
        car.getProjecaoGeorreferenciamento().setCodigo("40674");

        Imovel imovel = new Imovel();
        List<ImovelBioma> imoveisBioma = new ArrayList<>();

        Bioma pantanal = new Bioma();
        Bioma cerrado = new Bioma();
        Bioma mataAtlantica = new Bioma();

        pantanal.setNome("BIOMA CERRADO");
        cerrado.setNome("BIOMA MATA ATLÂNTICA");
        mataAtlantica.setNome("AREA DE USO RESTRITO DA PLANICIE INUNDAVEL DO PANTANTAL");

        imoveisBioma.add(new ImovelBioma(imovel, pantanal));
        imoveisBioma.add(new ImovelBioma(imovel, cerrado));
        imoveisBioma.add(new ImovelBioma(imovel, mataAtlantica));
        imovel.getImovelBiomas().addAll(imoveisBioma);

        car.setImovel(imovel);

        AreaImovel areaImovel = new AreaImovel();
        areaImovel.setId(539070);
        areaImovel.setCAR(car);

        Map<Bioma, Double> biomasImoveis = contaCorrenteCompensacaoBO.calculaAreaPorBiomas(areaImovel, areaImovel.getCAR().getProjecaoGeorreferenciamento());

        Assert.assertNotNull(biomasImoveis);
    }

    @Test
    public void testGeraContasCorrentesByAlternativa() throws IOException, JSONException {
        AreaImovel areaImovel = new AreaImovel();
        areaImovel.setId(539070);
        CAR car = new CAR();
        Imovel imovel = new Imovel();
        List<ImovelBioma> imoveisBioma = new ArrayList<>();

        Bioma pantanal = new Bioma();
        Bioma cerrado = new Bioma();
        Bioma mataAtlantica = new Bioma();

        pantanal.setNome("BIOMA CERRADO");
        cerrado.setNome("BIOMA MATA ATLÂNTICA");
        mataAtlantica.setNome("AREA DE USO RESTRITO DA PLANICIE INUNDAVEL DO PANTANTAL");

        imoveisBioma.add(new ImovelBioma(imovel, pantanal));
        imoveisBioma.add(new ImovelBioma(imovel, cerrado));
        imoveisBioma.add(new ImovelBioma(imovel, mataAtlantica));
        imovel.getImovelBiomas().addAll(imoveisBioma);

        car.setImovel(imovel);
        areaImovel.setCAR(car);

        Map<ClasseAreaImovel, AreaImovel> feicoes = new HashMap<>();
        AreaImovel areaTotal = new AreaImovel(ClasseAreaImovel.AREA_TOTAL_DO_IMOVEL);
        areaTotal.setCAR(car);

        feicoes.put(ClasseAreaImovel.AREA_TOTAL_DO_IMOVEL, areaTotal);
//        feicoes.put(ClasseAreaImovel.AREA_PARA_CONSTITUICAO_DE_CRAE, areaImovel);

        List<ContaCorrenteCompensacao> contas = contaCorrenteCompensacaoBO.geraContaCorrente(feicoes);

        Assert.assertNotNull(contas);
    }

    @Test
    public void testValidaSaldoContaCorrenteCompensacaoComSaldoSuficiente() {
        List<MovimentacaoCompensacao> movimentacoes = criarMovimentacoes();

        Double areaPedinte = 100d;

        boolean resultado = contaCorrenteCompensacaoBO.validaSaldoContaCorrenteCompensacao(criarContaCorrenteCompensacao(), movimentacoes, areaPedinte);

        assertTrue(resultado);
    }

    @Test
    public void testValidaSaldoContaCorrenteCompensacaoComSaldoInsuficiente() {
        List<MovimentacaoCompensacao> movimentacoes = criarMovimentacoes();

        Double areaPedinte = 1000d;

        boolean resultado = contaCorrenteCompensacaoBO.validaSaldoContaCorrenteCompensacao(criarContaCorrenteCompensacao(), movimentacoes, areaPedinte);

        assertFalse(resultado);
    }

    @Test
    public void testValidaSaldoContaCorrenteCompensacaoSemMovimentacoes() {
        Double areaPedinte = 1000d;

        boolean resultado = contaCorrenteCompensacaoBO.validaSaldoContaCorrenteCompensacao(criarContaCorrenteCompensacao(), null, areaPedinte);

        assertTrue(resultado);
    }

    private List<MovimentacaoCompensacao> criarMovimentacoes() {
        List<MovimentacaoCompensacao> movimentacoes = new ArrayList<>();

        MovimentacaoCompensacao movimentacao = new MovimentacaoCompensacao();

        movimentacao.setValor(100.0d);
        movimentacao.setContaCorrenteConpensacao(criarContaCorrenteCompensacao());

        movimentacoes.add(movimentacao);

        return movimentacoes;
    }

    private ContaCorrenteCompensacao criarContaCorrenteCompensacao() {
        ContaCorrenteCompensacao contaCorrente = new ContaCorrenteCompensacao();

        contaCorrente.setSaldo(1000d);

        return contaCorrente;
    }

    private List<br.gov.ms.imasul.siriema.domain.Bioma> criarListaBiomas() {
        List<br.gov.ms.imasul.siriema.domain.Bioma> biomas = new ArrayList<>();

        br.gov.ms.imasul.siriema.domain.Bioma bioma1 = new br.gov.ms.imasul.siriema.domain.Bioma();
        bioma1.setCdLegenda("CERRADO");
        bioma1.setSprarea(new BigDecimal(200));

        biomas.add(bioma1);

        br.gov.ms.imasul.siriema.domain.Bioma bioma2 = new br.gov.ms.imasul.siriema.domain.Bioma();
        bioma2.setCdLegenda("PANTANAL");
        bioma2.setSprarea(new BigDecimal(200));

        biomas.add(bioma2);

        br.gov.ms.imasul.siriema.domain.Bioma bioma3 = new br.gov.ms.imasul.siriema.domain.Bioma();
        bioma3.setCdLegenda("MATA ATLANTICA");
        bioma3.setSprarea(new BigDecimal(200));

        biomas.add(bioma3);

        return biomas;
    }

    private Bioma criarBiomaMataAtlantica() {
        Bioma bioma = new Bioma();

        bioma.setNome("MATA ATLANTICA");

        return bioma;
    }

    private Bioma criarBiomaPantanal() {
        Bioma bioma = new Bioma();

        bioma.setNome("PANTANAL");

        return bioma;
    }

    private Bioma criarBiomaCerrado() {
        Bioma bioma = new Bioma();

        bioma.setNome("CERRADO");

        return bioma;
    }
}
