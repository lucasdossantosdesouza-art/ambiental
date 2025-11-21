package br.gov.ms.imasul.siriema.bo.rule;

import br.gov.ms.imasul.siriema.builder.CriadorDeConflitosDePerimetro;
import br.gov.ms.imasul.siriema.domain.SituacaoCar;
import br.gov.ms.imasul.siriema.domain.TipoPendenciaProcessoAdministrativo;
import br.gov.ms.imasul.siriema.entity.CAR;
import br.gov.ms.imasul.siriema.entity.ConflitoPerimetroCar;
import br.gov.ms.imasul.siriema.entity.ProcessoAdministrativoPendencia;
import br.gov.ms.imasul.siriema.repository.ConflitoPerimetroCarRepository;
import br.gov.ms.imasul.siriema.repository.ProcessoAdministrativoPendenciaRepository;
import br.gov.ms.sgi.crud.entity.BaseEntity;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.MockitoAnnotations;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;
import static org.mockito.Mockito.any;
import static org.mockito.Mockito.when;


public class RegraConflitoNaoCertificadoComNaoCertificadoTest {

    @InjectMocks
    private RegraConflitoNaoCertificadoComNaoCertificado regra;

    @Mock
    private ConflitoPerimetroCarRepository repository;

    @Mock
    private ProcessoAdministrativoPendenciaRepository processoAdministrativoPendenciaRepository;

    @Before
    public void init() {
        regra = new RegraConflitoNaoCertificadoComNaoCertificado(this.repository);
        regra.setModel(new CAR());

        MockitoAnnotations.initMocks(this);

        Mockito.when(
                processoAdministrativoPendenciaRepository.getPendenciaByProcessoAdministrativoAndTipo(this.regra.getModel(), TipoPendenciaProcessoAdministrativo.CONFLITO)
        ).thenReturn(criarMockPendenciaProcessoAdministrativo());

        when(repository.save(any(BaseEntity.class))).thenReturn(null);
    }

    @After
    public void end() {
        regra = null;
        repository = null;
    }

    @Test
    public void deveProcessarConflitosEDeixarCARsPendentesTest() {
        ConflitoPerimetroCar conflito = new CriadorDeConflitosDePerimetro()
                .deCar(new CAR())
                .comCar(new CAR())
                .comAreaConflitoIgualA(200.0D).constroi();

        regra.processaConflitosCAR(Collections.singletonList(conflito));

        assertEquals(SituacaoCar.PENDENTE, conflito.getCAR().getSituacaoCar());
        assertEquals(SituacaoCar.PENDENTE, conflito.getCarConflitante().getSituacaoCar());
    }

    @Test
    public void deveRetornarPorcentagemDaAreaDoImovelAte4ModulosFiscais() {
        double areaImovel = 100d;
        double modulos = 4d;

        Double porcentagemAreaPorModulosFiscais = regra.getPorcentagemAreaByModulosFiscais(areaImovel, modulos);

        assertEquals(new Double(10), porcentagemAreaPorModulosFiscais);
    }


    @Test
    public void getPorcentagemAreaByModulosFiscaisEntre4E15Test() {
        double areaImovel = 500d;
        double modulos = 6d;

        Double porcentagemAreaPorModulosFiscais = regra.getPorcentagemAreaByModulosFiscais(areaImovel, modulos);

        assertEquals(new Double(20), porcentagemAreaPorModulosFiscais);
    }

    @Test
    public void getPorcentagemAreaByModulosFiscaisAcimaDe15Test() {
        double areaImovel = 600d;
        double modulos = 21d;

        Double porcentagemAreaPorModulosFiscais = regra.getPorcentagemAreaByModulosFiscais(areaImovel, modulos);

        assertEquals(new Double(18), porcentagemAreaPorModulosFiscais);
    }

    @Test
    public void deveConsiderarConflitoTest() {
        double areaImovel = 600d;
        double modulos = 21d;

        assertTrue(regra.deveConsiderarConflito(areaImovel, modulos, 19));

    }

    private List<ProcessoAdministrativoPendencia> criarMockPendenciaProcessoAdministrativo() {
        List<ProcessoAdministrativoPendencia> pendenciasDoProcessoAdministrativo = new ArrayList<>();

        pendenciasDoProcessoAdministrativo.add(new ProcessoAdministrativoPendencia());

        return pendenciasDoProcessoAdministrativo;
    }
}
