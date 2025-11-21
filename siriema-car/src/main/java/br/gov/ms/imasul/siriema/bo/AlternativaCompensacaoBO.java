package br.gov.ms.imasul.siriema.bo;

import br.gov.ms.imasul.siriema.domain.ClasseAreaImovel;
import br.gov.ms.imasul.siriema.domain.TipoAlternativaCompensacaoCar;
import br.gov.ms.imasul.siriema.entity.*;
import br.gov.ms.imasul.siriema.repository.*;
import br.gov.ms.imasul.siriema.util.ValorSaldoUtil;
import br.gov.ms.imasul.siriema.wrapper.ValidacaoCompensacao;
import br.gov.ms.sgi.crud.bo.BaseNonEjbBO;
import br.gov.ms.sgi.crud.exception.SGIWarnException;

import javax.inject.Inject;
import java.util.*;

public class AlternativaCompensacaoBO extends BaseNonEjbBO<AlternativaCompensacaoCar> {

	@Inject
	ContaCorrenteCompensacaoRepository contaCorrenteCompensacaoRepository;

	@Inject
	TcraeCarRepository tcraeCarRepository;

	@Inject
	CarRepository carRepository;

	@Inject
	protected MovimentacaoCompensacaoRepository movimentacaoCompensacaoRepository;


	public void validaAdicionarMovimentacaoTCRAE(ValidacaoCompensacao validacaoCompensacao) {

		validaAreaDeCompesacaoTCRAE(validacaoCompensacao);

		List<Bioma> biomasCarCompensacao = buscaBiomasTCRAE(validacaoCompensacao.getTcraeCarCompensacao());

		Boolean contemBioma = false;
		for (Bioma bioma : biomasCarCompensacao) {
			if (validacaoCompensacao.getAlternativaCompensacaoCar().getBioma().equals(bioma)) {
				contemBioma = true;
				break;
			}
		}

		if (contemBioma == false) {
			throw new SGIWarnException(
					"O CAR informado para compensação não possui cotas em Bioma correspondente ao Imóvel que está sendo inscrito.");
		}
	}



	public List<Bioma> buscaBiomasTCRAE(TcraeCar tcraeCar) {
		List<ContaCorrenteCompensacao> contas = contaCorrenteCompensacaoRepository.findByTcraeCARAndTipoCompensacaoAtivo(tcraeCar,
				EnumSet.of(TipoAlternativaCompensacaoCar.AQUISICAO_DE_COTA_DE_RESERVA_AMBIENTAL_ESTADUAL_CRAE));
		Set<Bioma> biomas = new HashSet<Bioma>();
		for (ContaCorrenteCompensacao conta: contas) {
			biomas.add(conta.getBioma());
		}
		return new ArrayList<Bioma>(biomas);
	}

	public void validaDoacaoParaMesmoCAR(
			TipoAlternativaCompensacaoCar tipoAlternativaCompensacaoCar,
			ValidacaoCompensacao validacao) {

		String mensagemErro = "Não é permitido informar mais uma alternativa de compensação para um mesmo CAR detentor das cotas com o mesmo bioma. "
				+ "Para realizar essa ação você deve remover a alternativa de compensação já adicionada para esse detentor das cotas "
				+ "e adicionar uma nova com a quantidade de cotas desejada.";

		for (AlternativaCompensacaoCar alternativa : validacao.getAlternativasCompensacaoCar()) {
			if (ehCRAE(tipoAlternativaCompensacaoCar)) {
				if (alternativa.getBioma() != null) {
					if (alternativa.getBioma().equals(
							validacao.getAlternativaCompensacaoCar().getBioma())
							&& alternativa.getCarCompensacao().getNumero()
									.equals(validacao.getCarCompensacao().getNumero())) {
						throw new SGIWarnException(mensagemErro);
					}
				}
			} else if (ehCondominio(tipoAlternativaCompensacaoCar)) {
				if (alternativa.getCarCompensacao().getNumero()
						.equals(validacao.getCarCompensacao().getNumero())) {
					throw new SGIWarnException(mensagemErro);
				}
			}
		}
	}

	public void validaAreaDeCompesacao(ValidacaoCompensacao validacao, ClasseAreaImovel classe) {
		Double areaUtilizada = 0.0;

		List<MovimentacaoCompensacao> movimentacoes = getMovimentacoesDoacaoAprovadasOrAguardandoAprovacaoByCar(validacao.getCarCompensacao());
		if (!movimentacoes.isEmpty()) {
			for (MovimentacaoCompensacao movimentacao : movimentacoes) {
				areaUtilizada += movimentacao.getValor();
			}
		}

		areaUtilizada += validacao.getAlternativaCompensacaoCar().getQuantidadeCotas();

		AreaImovel carDoadorAreaCrae = null;
//		for(AreaImovel area : validacao.getCarCompensacao().getAreaImoveis()){
//			if (ClasseAreaImovel.AREA_PARA_CONSTITUICAO_DE_CRAE.equals(area.getClasse())){
//				carDoadorAreaCrae = area;
//			}
//		}
		if (carDoadorAreaCrae != null) {
			if (getValorAreaAjustadoCom5CasasDecimais(areaUtilizada) > carDoadorAreaCrae.getArea()) {
				throw new SGIWarnException("O CAR informado não possui quantidade de cotas suficiente para compensação.");
			}
		} else {
			throw new SGIWarnException("O CAR informado para compensação não possui cotas solicitadas.");
		}
	}

	public void validaAreaDeCompesacaoTCRAE(ValidacaoCompensacao validacao) {
		Double areaUtilizada = 0.0;

		List<MovimentacaoCompensacao> movimentacoes = getMovimentacoesDoacaoAprovadasOrAguardandoAprovacaoByTcraeCar(validacao.getTcraeCarCompensacao());
		if (!movimentacoes.isEmpty()) {
			for (MovimentacaoCompensacao movimentacao : movimentacoes) {
				areaUtilizada += movimentacao.getValor();
			}
		}

		areaUtilizada += validacao.getAlternativaCompensacaoCar().getQuantidadeCotas();

		if (validacao.getTcraeCarCompensacao().getArea() != null) {
			if (getValorAreaAjustadoCom5CasasDecimais(areaUtilizada) > validacao.getTcraeCarCompensacao().getArea()) {
				throw new SGIWarnException("O CAR informado não possui quantidade de cotas suficiente para compensação.");
			}
		} else {
			throw new SGIWarnException("O CAR informado para compensação não possui cotas solicitadas.");
		}
	}

	public void validaAdicionarMovimentacaoTCRLC(ValidacaoCompensacao validacao) {

//		validaAreaDeCompesacao(validacao,
//				ClasseAreaImovel.AREA_PARA_CONSTITUICAO_DE_RESERVA_LEGAL_EM_CONDOMINIO);

		validaDoacaoParaMesmoCAR(TipoAlternativaCompensacaoCar.TITULO_DE_RESERVA_LEGAL_EM_CONDOMINIO_OU_COLETIVO,
				validacao);
	}

    public void validaAdicionarMovimentacao(ValidacaoCompensacao validacao) {
		validaAdicionarMovimentacaoTCRAE(validacao);
    }

	private boolean ehCondominio(TipoAlternativaCompensacaoCar tipoAlternativaCompensacaoCar) {
		return tipoAlternativaCompensacaoCar.equals(TipoAlternativaCompensacaoCar.TITULO_DE_RESERVA_LEGAL_EM_CONDOMINIO_OU_COLETIVO);
	}

	private boolean ehCRAE(TipoAlternativaCompensacaoCar tipoAlternativaCompensacaoCar) {
		return tipoAlternativaCompensacaoCar.equals(TipoAlternativaCompensacaoCar.AQUISICAO_DE_COTA_DE_RESERVA_AMBIENTAL_ESTADUAL_CRAE);
	}

	private Double getValorAreaAjustadoCom5CasasDecimais(Double area){
		return ValorSaldoUtil.ajustaValorCom5CasasDecimais(area);
	}

	public List<MovimentacaoCompensacao> getMovimentacoesDoacaoAprovadasOrAguardandoAprovacaoByCar(CAR car){
		List<MovimentacaoCompensacao> movimentacoes = movimentacaoCompensacaoRepository
				.findMovimentacoesDoacaoAprovadasOrAguardandoAprovacaoByCar(car);

		return movimentacoes;
	}

	public List<MovimentacaoCompensacao> getMovimentacoesDoacaoAprovadasOrAguardandoAprovacaoByTcraeCar(TcraeCar tcraeCar){
		List<MovimentacaoCompensacao> movimentacoes = movimentacaoCompensacaoRepository
				.findMovimentacoesDoacaoAprovadasOrAguardandoAprovacaoByTcraeCar(tcraeCar);

		return movimentacoes;
	}
}
