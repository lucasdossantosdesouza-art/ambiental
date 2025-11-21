package br.gov.ms.imasul.siriema.bo;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.Query;

import org.javers.common.collections.Lists;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.mockito.Mockito;

import br.gov.ms.imasul.siriema.domain.TipoPessoa;
import br.gov.ms.imasul.siriema.domain.TipoRelacaoPessoa;
import br.gov.ms.imasul.siriema.entity.CAR;
import br.gov.ms.imasul.siriema.entity.NaturezaJuridica;
import br.gov.ms.imasul.siriema.entity.Papel;
import br.gov.ms.imasul.siriema.entity.Pessoa;
import br.gov.ms.imasul.siriema.entity.PessoaFisica;
import br.gov.ms.imasul.siriema.entity.PessoaJuridica;
import br.gov.ms.imasul.siriema.entity.ProcessoAdministrativoParticipe;
import br.gov.ms.imasul.siriema.entity.RelacaoPessoa;
import br.gov.ms.imasul.siriema.repository.ParticipeCarRepository;
import br.gov.ms.imasul.siriema.util.ObjectUtil;

public class ParticipeCARBOTest {
	
	ParticipeCarBO bo;
	
	ParticipeCarRepository repository;
	
	@Before
	public void init(){
		repository = new ParticipeCarRepository(Mockito.mock(EntityManager.class));
		bo = new ParticipeCarBO(repository);
	}
	
	
	@Test
	public void removeProcuradorTest(){
		Papel papel = new Papel("Procurador");
		Pessoa pessoa = new PessoaFisica();
		List<ProcessoAdministrativoParticipe> participes = new ArrayList<ProcessoAdministrativoParticipe>();
		ObjectUtil.setPropertie(papel, "codigo", "procurador");
		participes.add(new ProcessoAdministrativoParticipe(new CAR(), pessoa, papel));
		bo.removeProcurador(participes, pessoa);
		Assert.assertTrue(participes.isEmpty());
	}
	
	
	@Test
	public void ehProcuradorDeEmpresaDireitoPublicoTest(){
		
		PessoaJuridica representado = new PessoaJuridica();
		representado.setTipo(TipoPessoa.JURIDICA);
		
		NaturezaJuridica naturezaJuridica = new NaturezaJuridica();
		naturezaJuridica.setSigla("DIPU");
		representado.setNaturezaJuridica(naturezaJuridica);
		
		RelacaoPessoa relacaoPessoa = new RelacaoPessoa(TipoRelacaoPessoa.PROCURADOR);
		relacaoPessoa.setRepresentado(representado);
		
		
		PessoaFisica pessoaFisica = new PessoaFisica();
		relacaoPessoa.setRepresentante(pessoaFisica);
		
		pessoaFisica.getRelacaoPessoas().add(relacaoPessoa);
		
		Assert.assertTrue(bo.ehProcuradorDeEmpresaDireitoPublico(pessoaFisica));
	}
}
