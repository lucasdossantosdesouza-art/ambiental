
package br.gov.ms.imasul.siriema.bo;

import java.util.List;

import javax.ejb.Local;

import br.gov.ms.imasul.siriema.domain.DirecionamentoAcao;
import br.gov.ms.imasul.siriema.entity.AcaoEducacao;
import br.gov.ms.imasul.siriema.entity.AcaoEducacaoArquivo;
import br.gov.ms.imasul.siriema.entity.AcaoEducacaoAtividade;
import br.gov.ms.imasul.siriema.entity.AcaoEducacaoBacia;
import br.gov.ms.imasul.siriema.entity.AcaoEducacaoBioma;
import br.gov.ms.imasul.siriema.entity.AcaoEducacaoDirecionamento;
import br.gov.ms.imasul.siriema.entity.AcaoEducacaoMotivacao;
import br.gov.ms.imasul.siriema.entity.AcaoEducacaoParceiro;
import br.gov.ms.imasul.siriema.entity.AcaoEducacaoParceria;
import br.gov.ms.imasul.siriema.entity.AcaoEducacaoPublico;
import br.gov.ms.imasul.siriema.entity.AcaoEducacaoTematica;
import br.gov.ms.imasul.siriema.entity.Bacia;
import br.gov.ms.imasul.siriema.entity.Bioma;
import br.gov.ms.imasul.siriema.entity.MotivacaoAcao;
import br.gov.ms.imasul.siriema.entity.Pessoa;
import br.gov.ms.imasul.siriema.entity.PessoaJuridica;
import br.gov.ms.imasul.siriema.entity.PublicoAcao;
import br.gov.ms.imasul.siriema.entity.TematicaAcao;
import br.gov.ms.sgi.crud.bo.IBaseBO;
import br.gov.ms.sgi.crud.exception.SGIException;

/**
 *
 */
@Local
public interface IAcaoEducacaoBO extends IBaseBO<AcaoEducacao> {

	List<AcaoEducacaoAtividade> getAcaoEducacaoAtividades(AcaoEducacao model) throws SGIException;

	List<AcaoEducacaoArquivo> getAcaoEducacaoArquivos(AcaoEducacao model) throws SGIException;

	List<AcaoEducacaoParceria> getAcaoEducacaoParcerias(AcaoEducacao model) throws SGIException;

	List<AcaoEducacaoParceiro> getAcaoEducacaoParceiros(AcaoEducacao model) throws SGIException;
	
	List<PublicoAcao> getPublicosAcao(AcaoEducacao model) throws SGIException;

	List<AcaoEducacaoPublico> getAcaoEducacaoPublicos(AcaoEducacao model) throws SGIException;

	List<MotivacaoAcao> getMotivacoesAcao(AcaoEducacao model) throws SGIException;

	List<AcaoEducacaoMotivacao> getAcaoEducacaoMotivacoes(AcaoEducacao model) throws SGIException;

	List<TematicaAcao> getTematicasAcao(AcaoEducacao model) throws SGIException;

	List<AcaoEducacaoTematica> getAcaoEducacaoTematicas(AcaoEducacao model) throws SGIException;

	List<Bacia> getBacias(AcaoEducacao model) throws SGIException;

	List<AcaoEducacaoBacia> getAcaoEducacaoBacias(AcaoEducacao model) throws SGIException;

	List<Bioma> getBiomas(AcaoEducacao model) throws SGIException;

	List<AcaoEducacaoBioma> getAcaoEducacaoBiomas(AcaoEducacao model) throws SGIException;
	
	List<AcaoEducacao> findAllExterno(Pessoa pessoa) throws SGIException;
	
	AcaoEducacao saveAllLists(AcaoEducacao model,
			List<AcaoEducacaoAtividade> acaoEducacaoAtividades,
			List<AcaoEducacaoArquivo> acaoEducacaoArquivos,
			List<AcaoEducacaoParceria> acaoEducacaoParcerias,
			List<PublicoAcao> publicos,
			List<MotivacaoAcao> motivacoes,
			List<TematicaAcao> tematicas,
			List<Bacia> bacias,
			List<Bioma> biomas,
			List<AcaoEducacaoDirecionamento> acaoEducacaoDirecionamentos,
			List<AcaoEducacaoParceiro> acaoEducacaoOutrosParceiros) throws SGIException;
	
	AcaoEducacao save(AcaoEducacao model,
		List<AcaoEducacaoAtividade> acaoEducacaoAtividades,
		List<AcaoEducacaoArquivo> acaoEducacaoArquivos,
		List<AcaoEducacaoParceria> acaoEducacaoParcerias,
		List<AcaoEducacaoPublico> acaoEducacaoPublicos,
		List<AcaoEducacaoMotivacao> acaoEducacaoMotivacoes,
		List<AcaoEducacaoTematica> acaoEducacaoTematicas,
		List<AcaoEducacaoBacia> acaoEducacaoBacias,
		List<AcaoEducacaoBioma> acaoEducacaoBiomas,
		List<AcaoEducacaoDirecionamento> acaoEducacaoDirecionamentos,
		List<AcaoEducacaoParceiro> acaoEducacaoOutrosParceiros) throws SGIException;
	
	public List<PessoaJuridica> getPessoaJuridicas(AcaoEducacao model) throws SGIException;
	
	public List<DirecionamentoAcao> getDirecionamentoAcoes(AcaoEducacao model) throws SGIException;
	
	public List<AcaoEducacaoDirecionamento> getAcaoEducacaoDirecionamentos(AcaoEducacao model) throws SGIException;

	void deleteAcaoEducacaoArquivo(AcaoEducacao model, AcaoEducacaoArquivo arquivo) throws SGIException;

	public void validaDataAcaoDeEducacao(AcaoEducacaoAtividade acaoEducacaoAtividade);
}