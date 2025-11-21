
package br.gov.ms.imasul.siriema.bo;

import java.util.Collection;
import java.util.List;
import java.util.Map;

import javax.ejb.Local;

import br.gov.ms.imasul.siriema.domain.ClasseAreaImovel;
import br.gov.ms.imasul.siriema.domain.DominioUnidadeConservacao;
import br.gov.ms.imasul.siriema.domain.GrupoUnidadeConservacao;
import br.gov.ms.imasul.siriema.entity.*;
import br.gov.ms.sgi.crud.bo.IBaseBO;
import br.gov.ms.sgi.crud.dao.query.QueryPaging;
import br.gov.ms.sgi.crud.dao.query.QuerySorting;
import br.gov.ms.sgi.crud.exception.SGIException;
import org.opengis.feature.Feature;

/**
 *
 */
@Local
public interface IImovelBO extends IBaseBO<Imovel> {

	public List<CartorioImovel> getCartorioImoveis(Imovel model) throws SGIException;


	Imovel save(Imovel model, List<PessoaImovel> pessoaImoveis,
					   List<CartorioImovel> cartorioImoveis, Collection<AreaImovelLicenciamento> areaImovelLicenciamentos) throws SGIException;

	public List<PessoaImovel> getPessoaImoveis(Imovel model) throws SGIException;

	public void validateAddPessoaImovel(PessoaImovel pessoaImovel, List<PessoaImovel> pessoaImoveis) throws SGIException;

	public List<Imovel> findAllByEmpreendimento(Empreendimento empreendimento);
	
	public List<ImovelBioma> getImovelBiomas(Imovel model) throws SGIException;
	
	public List<ImovelMunicipio> getImovelMunicipios(Imovel model) throws SGIException;
	
	public List<Municipio> getMunicipios(Imovel model) throws SGIException;

	public List<Pessoa> getPessoas(Imovel model) throws SGIException;

	public Imovel saveMunicipios(Imovel model, List<ImovelMunicipio> imovelMunicipios) throws SGIException;

	public List<Imovel> findAllByPessoaSemCarSelecao(Pessoa pessoa);

	public List<ImovelUnidadeConservacao> findAllImovelUnidadeConservacaoByImovel(Imovel imovel);
	
	public List<Imovel> findAllByPessoaSemCar(Pessoa pessoa, QueryPaging paging);
	
	public List<Imovel> findAllByPessoaSemCar(Pessoa pessoa);
	
	public Long countAllByPessoaSemCar(Pessoa pessoa);
	
	public List<Imovel> findAllSemCAR(QuerySorting sorting, QueryPaging paging);
	
	public List<Imovel> findAllSemCAR();

	public Long countAllSemCAR();

	public List<ImovelUnidadeConservacao> findAllImovelUnidadeConservacaoByImovelAndGrupoAndDominio(
			Imovel imovel, GrupoUnidadeConservacao grupoUnidadeConservacao,
			DominioUnidadeConservacao dominioUnidadeConservacao);


	public List<Bioma> findAllBiomaByImovel(Imovel imovel) throws SGIException;


	public List<Imovel> findAllByPessoa(Pessoa pessoa);

	void preProcessamentoArquivoGeorreferenciamento(Imovel model);

	void preProcessamentoGeorreferenciamento(Imovel model, List<Feature> features, Projecao projecao);

	Map<ClasseAreaImovel, AreaImovelLicenciamento> processaArquivoGeorreferenciamento(Imovel model) throws SGIException;

	Map<ClasseAreaImovel, AreaImovelLicenciamento> processaGeorreferenciamento(Imovel model, List<Feature> features, Projecao projecao) throws SGIException;

	public List<Imovel> findAllByPessoaSemCARAndVersaoAtual(Pessoa pessoa) throws SGIException;

}
