package br.gov.ms.imasul.siriema.bo.rule;

import br.gov.ms.imasul.siriema.builder.CriadorDeConflitosDePerimetro;
import br.gov.ms.imasul.siriema.domain.SituacaoCar;
import br.gov.ms.imasul.siriema.domain.TipoConflito;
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
import org.junit.runner.RunWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.MockitoAnnotations;
import org.mockito.runners.MockitoJUnitRunner;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import static org.junit.Assert.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@RunWith(MockitoJUnitRunner.class)
public class RegraConflitoCertificadoComNaoCertificadoTest {

    @InjectMocks
    private RegraConflitoCertificadoComNaoCertificado regra = new RegraConflitoCertificadoComNaoCertificado(this.repository);

    @Mock
    private ProcessoAdministrativoPendenciaRepository processoAdministrativoPendenciaRepository;

    @Mock
    private ConflitoPerimetroCarRepository repository;

    @Before
    public void init() throws Exception {
        this.regra.setModel(new CAR());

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
    public void processaConflitoNaoCertificadoComCertificadoTest() throws Exception {
        ConflitoPerimetroCar conflito = criarConflitoPerimetroNaoCertificadoComCertificado();

        regra.processaConflitosCARNaoCertificadoComCertificado(Collections.singletonList(conflito));

        assertEquals(SituacaoCar.PENDENTE, conflito.getCAR().getSituacaoCar());
        assertEquals(SituacaoCar.INSCRITO, conflito.getCarConflitante().getSituacaoCar());
    }

    private ConflitoPerimetroCar criarConflitoPerimetroNaoCertificadoComCertificado() {
        return new CriadorDeConflitosDePerimetro()
                .deCar(new CAR())
                .comCar(new CAR())
                .doTipo(TipoConflito.NAO_CERTIFICADO_COM_CERTIFICADO)
                .comCarConflitanteEmSituacao(SituacaoCar.INSCRITO)
                .comAreaConflitoIgualA(Double.MIN_NORMAL).constroi();
    }

    @Test
    public void processaConflitoCertificadoComNaoCertificadoTest() throws Exception {
        ConflitoPerimetroCar conflito = criarConflitoPerimetroCertificadoComNaoCertificado();

        regra.processaConflitosCARCertificadoComNaoCertificado(Collections.singletonList(conflito));

        assertEquals(SituacaoCar.INSCRITO, conflito.getCAR().getSituacaoCar());
        assertEquals(SituacaoCar.PENDENTE, conflito.getCarConflitante().getSituacaoCar());
    }

    private ConflitoPerimetroCar criarConflitoPerimetroCertificadoComNaoCertificado() {
        return new CriadorDeConflitosDePerimetro()
                .deCar(new CAR())
                .comCar(new CAR())
                .doTipo(TipoConflito.CERTIFICADO_COM_NAO_CERTIFICADO)
                .comCarConflitanteEmSituacao(SituacaoCar.INSCRITO)
                .comCarEmSituacao(SituacaoCar.INSCRITO)
                .comAreaConflitoIgualA(Double.MIN_NORMAL).constroi();
    }

    private List<ProcessoAdministrativoPendencia> criarMockPendenciaProcessoAdministrativo() {
        List<ProcessoAdministrativoPendencia> pendenciasDoProcessoAdministrativo = new ArrayList<>();

        pendenciasDoProcessoAdministrativo.add(new ProcessoAdministrativoPendencia());

        return pendenciasDoProcessoAdministrativo;
    }
}
