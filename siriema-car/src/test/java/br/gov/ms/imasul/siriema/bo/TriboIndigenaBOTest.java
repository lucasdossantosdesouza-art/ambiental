package br.gov.ms.imasul.siriema.bo;

import java.util.List;

import org.javers.common.collections.Lists;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Ignore;
import org.junit.Test;

public class TriboIndigenaBOTest {
	
	TriboIndigenaBO triboIndigenaBO;
	
	@Before
	public void init(){
		triboIndigenaBO = new TriboIndigenaBO();
	}
	
	@Test

	public void getAllTribosTest() throws Exception {
		List<String> tribos = triboIndigenaBO.getAllTribos();
		Assert.assertNotNull(tribos);
	}
	
	@Test

	public void buildListTriboFromStringTest(){
		List<String> tribos = triboIndigenaBO.buildListTriboFromString("teste1, teste2, teste3");
		Assert.assertNotNull(tribos);
	}
	
	@Test

	public void buildStringFromListTribosTest(){
		String tribos = triboIndigenaBO.buildStringFromListTribos(Lists.asList("teste1, teste2, teste3"));
		Assert.assertNotNull(tribos);
	}
	
}
