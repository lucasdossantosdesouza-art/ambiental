package br.com.nexen.florestal.model;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;

import br.com.nexen.xfweb.util.QueryUtil;
import br.com.nexen.xfweb.util.paging.Filter;
import br.com.nexen.xfweb.util.paging.PageIterator;

@Entity
@Table(name="f_Drenagem")
@NamedQueries({
	@NamedQuery(name = "findDrenagemByProcesso", query = "Select d From Drenagem d Where d.processo.pkProcesso = :fkProcesso ")
})
public class Drenagem implements Serializable{
	
	/**
	 * 
	 */
	private static final long serialVersionUID = -2384942909233541826L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer pkDrenagem;
	
	private String corpoReceptor;
	
	private Double vazaoMaxima;
	
	private Integer tempoRecorrencia;
	
	private Double areaBaciaContribuicao;
	
	private Double extensaoTotal;
	
	private Double diametroMaximoTubulacao;
	
	private String pontoLancamentoSituacaoTalvegue;
	
	@ManyToOne
	@JoinColumn(name="fkProcesso")
	private Processo processo;

	public Processo getProcesso() {
		return processo;
	}

	public void setProcesso(Processo processo) {
		this.processo = processo;
	}

	public Integer getPkDrenagem() {
		return pkDrenagem;
	}

	public void setPkDrenagem(Integer pkDrenagem) {
		this.pkDrenagem = pkDrenagem;
	}

	public String getCorpoReceptor() {
		return corpoReceptor;
	}

	public void setCorpoReceptor(String corpoReceptor) {
		this.corpoReceptor = corpoReceptor;
	}

	public Double getVazaoMaxima() {
		return vazaoMaxima;
	}

	public void setVazaoMaxima(Double vazaoMaxima) {
		this.vazaoMaxima = vazaoMaxima;
	}

	public Integer getTempoRecorrencia() {
		return tempoRecorrencia;
	}

	public void setTempoRecorrencia(Integer tempoRecorrencia) {
		this.tempoRecorrencia = tempoRecorrencia;
	}

	public Double getAreaBaciaContribuicao() {
		return areaBaciaContribuicao;
	}

	public void setAreaBaciaContribuicao(Double areaBaciaContribuicao) {
		this.areaBaciaContribuicao = areaBaciaContribuicao;
	}

	public Double getExtensaoTotal() {
		return extensaoTotal;
	}

	public void setExtensaoTotal(Double extensaoTotal) {
		this.extensaoTotal = extensaoTotal;
	}

	public Double getDiametroMaximoTubulacao() {
		return diametroMaximoTubulacao;
	}

	public void setDiametroMaximoTubulacao(Double diametroMaximoTubulacao) {
		this.diametroMaximoTubulacao = diametroMaximoTubulacao;
	}

	public String getPontoLancamentoSituacaoTalvegue() {
		return pontoLancamentoSituacaoTalvegue;
	}

	public void setPontoLancamentoSituacaoTalvegue(
			String pontoLancamentoSituacaoTalvegue) {
		this.pontoLancamentoSituacaoTalvegue = pontoLancamentoSituacaoTalvegue;
	}
	
	public static Iterator<Drenagem> findAll() {
		return QueryUtil.<Drenagem>findAll(Drenagem.class).listIterator();
	}

	/**
	 * Retorna o objeto desta classe pela Primary Key.
	 * 
	 * @param pk Integer Identificador do objeto.
	 * @return Drenagem
	 */
	public static Drenagem findByPrimaryKey(Integer pk) {
		return QueryUtil.find(Drenagem.class, pk);
	}

	public static PageIterator<Drenagem> findAll(Filter filter) {
		return new PageIterator<Drenagem>(Drenagem.class, filter);
	}
	
	/**
	 * Método para recuperar a lista de processos
	 * @param fkProcesso
	 * @return List<Drenagem>
	 */
	public static List<Drenagem> findByPkProcesso(Integer fkProcesso) {
		Map<String, Object> map = new HashMap <String, Object>();
		map.put("fkProcesso", fkProcesso);
		return QueryUtil.getResultListFromNamedQuery("findDrenagemByProcesso", map);
	}
}
