package br.gov.ms.imasul.siriema.bo;

import java.util.List;

import javax.ejb.Local;

import br.gov.ms.imasul.siriema.entity.*;
import br.gov.ms.sgi.crud.bo.IBaseBO;
import br.gov.ms.sgi.crud.exception.SGIException;
import com.vividsolutions.jts.geom.Geometry;

/**
 *
 */
@Local
public interface IEmpreendimentoBO extends IBaseBO<Empreendimento> {

    public List<EmpreendimentoImovel> getEmpreendimentoImoveis(Empreendimento model) throws SGIException;

    public List<EmpreendimentoBacia> getEmpreendimentoBacias(Empreendimento model) throws SGIException;

    public List<EmpreendimentoMunicipio> getEmpreendimentoMunicipios(Empreendimento model) throws SGIException;

    public Empreendimento save(Empreendimento model, CAR car, List<EmpreendimentoBacia> empreendimentoBacias, List<EmpreendimentoMunicipio> empreendimentoMunicipios, List<PessoaEmpreendimento> pessoaEmpreendimentos, List<ProcessoEmpreendimento> processosEmpreendimento, Geometry EmpreendimentoBO) throws SGIException;

    public Empreendimento save(Empreendimento model, CAR car, boolean contemCar, List<EmpreendimentoBacia> empreendimentoBacias, List<EmpreendimentoMunicipio> empreendimentoMunicipios, List<PessoaEmpreendimento> pessoaEmpreendimentos, String naoValidar, List<ProcessoEmpreendimento> processosEmpreendimento, Geometry EmpreendimentoBO) throws SGIException;

    public List<PessoaEmpreendimento> getPessoaEmpreendimentos(Empreendimento model) throws SGIException;

    public List<Empreendimento> findAllByPessoa(Pessoa pessoa) throws SGIException;

    public List<Empreendimento> findAllByRequerente(Pessoa pessoa) throws SGIException;

    public List<Empreendimento> findAllByPessoa(Pessoa pessoa, Integer startingAt, Integer maxPerPage) throws SGIException;

    public Double getAreaFromShape(Geometry wktValida, String shapeFileShp) throws SGIException;

    public String getClasseFromShape(String shapeFile);

    public List<Empreendimento> findEmpreendimentoByCar(CAR car) throws SGIException;

    void validaEmpreendimentoSobreImovel(Empreendimento model, Imovel imovel) throws SGIException;

    void deleteImovelEmpreendimento(Empreendimento model) throws SGIException;

    Double convertValorDeficit(Double valor);

    List<Empreendimento> findEmpreendimentoVinculadosAProcessosAmbientaisByCar(CAR car);

    List<CruzamentoEmpreendimento> findAllCruzamentos(Integer emp) throws SGIException;

    void gerarCruzamentos(Empreendimento model)  throws Exception;

    String obterZonaAmortecimentoCruzamento(Empreendimento model);

    boolean estaEmUnidadeConservacao(Empreendimento model) ;

    String obterRioTaquariCruzamento(Empreendimento model);

    String obterPrataFormosoCruzamento(Empreendimento model);
}