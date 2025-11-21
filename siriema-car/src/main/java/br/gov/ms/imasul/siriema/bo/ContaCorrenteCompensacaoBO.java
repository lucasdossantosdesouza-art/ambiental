package br.gov.ms.imasul.siriema.bo;

import br.gov.ms.imasul.siriema.bo.rule.TransacaoMovimentacaoCompensacaoBO;
import br.gov.ms.imasul.siriema.client.MicroServiceGeoBiomaClient;
import br.gov.ms.imasul.siriema.domain.*;
import br.gov.ms.imasul.siriema.entity.*;
import br.gov.ms.imasul.siriema.entity.Bioma;
import br.gov.ms.imasul.siriema.exception.SaldoMovimentacaoInvalidoException;
import br.gov.ms.imasul.siriema.repository.ContaCorrenteCompensacaoRepository;
import br.gov.ms.imasul.siriema.repository.MovimentacaoCompensacaoRepository;
import br.gov.ms.imasul.siriema.repository.PendenciaCarRepository;
import br.gov.ms.imasul.siriema.util.NumberUtil;
import br.gov.ms.imasul.siriema.util.ObjectUtil;
import br.gov.ms.imasul.siriema.util.ValorSaldoUtil;
import br.gov.ms.imasul.siriema.wrapper.CompensacaoTCRAEWrapper;
import br.gov.ms.sgi.crud.bo.BaseNonEjbBO;
import br.gov.ms.sgi.crud.exception.SGIErrorException;
import br.gov.ms.sgi.crud.exception.SGIException;
import org.codehaus.jettison.json.JSONArray;
import org.codehaus.jettison.json.JSONException;
import org.codehaus.jettison.json.JSONObject;
import org.springframework.util.CollectionUtils;

import javax.ejb.EJB;
import javax.inject.Inject;
import javax.validation.*;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.math.BigDecimal;
import java.math.MathContext;
import java.util.*;

public abstract class ContaCorrenteCompensacaoBO extends BaseNonEjbBO<ContaCorrenteCompensacao> {

	@Inject
	protected MovimentacaoCompensacaoRepository movimentacaoCompensacaoRepository;
	@Inject
	protected ContaCorrenteCompensacaoRepository contaCorrenteCompensacaoRepository;
	@Inject
	protected PendenciaCarRepository pendenciaCarRepository;

	@Inject
	BiomaBO biomaBO;

	@EJB
	protected MovimentacaoCompensacaoBO movimentacaoCompensacaoBO;

	@EJB
	protected TransacaoMovimentacaoCompensacaoBO transacaoMovimentacaoCompensacaoBO;

	@EJB
	IProcessoAdministrativoPendenciaBO processoAdministrativoPendenciaBO;

	@EJB
	IAreaImovelBO areaImovelBO;

	@EJB
	ITransferenciaCotasBO transferenciaCotasBO;

	protected List<ContaCorrenteCompensacao> contas;
	protected CAR car;


	protected abstract void criaContaCorrente(AreaImovel areaImovel);

	protected abstract ContaCorrenteCompensacao getContaCorrente(CAR car);

	public abstract TipoAlternativaCompensacaoCar getTipoAlternativaCompensacaoCar();

	public abstract ClasseAreaImovel getClasseAreaImovel();

	public abstract void deleteContas(Map<ClasseAreaImovel, AreaImovel> feicoes) throws Exception;
	protected abstract List<MovimentacaoCompensacao> getMovimentacoes(ContaCorrenteCompensacao conta);

	public boolean possuiContaCorrente(CAR car) {
		return contaCorrenteCompensacaoRepository.getCountContaCorrenteCompensacao(car,EnumSet.of(getTipoAlternativaCompensacaoCar())) > 0;
	}

	public List<ContaCorrenteCompensacao> geraContaCorrente(Map<ClasseAreaImovel, AreaImovel> feicoes) throws JSONException, IOException , SaldoMovimentacaoInvalidoException{
		contas = new ArrayList<>();

		if(feicoes == null) return contas;

		this.car = feicoes.get(ClasseAreaImovel.AREA_TOTAL_DO_IMOVEL).getCAR();

//		criaContaCorrente(feicoes.get(getClasseAreaImovel()));

		this.car = null;
		return contas;
	}




	protected ContaCorrenteCompensacao preencheContaCorrenteCompensacao(
			ContaCorrenteCompensacao contaCorrente, Bioma bioma, Double saldo, CAR car) {

		if (contaCorrente != null) {
			contaCorrente.setSaldo(saldo);
			return contaCorrente;
		} else {
			contaCorrente = new ContaCorrenteCompensacao();
		}
		contaCorrente.setCar(car);
		contaCorrente.setBioma(bioma);
		contaCorrente.setSaldo(saldo);
		contaCorrente.setTipoAlternativaCompensacaoCar(getTipoAlternativaCompensacaoCar());

		return contaCorrente;
	}



	public MovimentacaoCompensacao geraMovimentacao(CAR carOrigem,
													CAR carDestino,
													ContaCorrenteCompensacao contaCorrente,
													Double area,
													Bioma bioma,
													TipoTemporariedadeTCRAE tipoTemporariedadeTCRAE,
													Integer duracao) {

		MovimentacaoCompensacao movimentacaoDoacao = new MovimentacaoCompensacao();
		movimentacaoDoacao.setBioma(bioma);
		movimentacaoDoacao.setFitofisionomia(null);
		movimentacaoDoacao.setCarOrigem(carOrigem);
		movimentacaoDoacao.setCarDestino(carDestino);
		movimentacaoDoacao.setValor(area);
		movimentacaoDoacao.setTipoAlternativaCompensacaoCar(getTipoAlternativaCompensacaoCar());
		movimentacaoDoacao.setDataCriacao(new Date());
		movimentacaoDoacao.setRazaoCompensacao(RazaoCompensacao.DOACAO);
		movimentacaoDoacao.setContaCorrenteConpensacao(contaCorrente);
		movimentacaoDoacao.setDuracao(duracao);
		movimentacaoDoacao.setTipoTemporariedadeTCRAE(tipoTemporariedadeTCRAE);

		movimentacaoDoacao.setSituacaoMovimentoCompensacao(SituacaoMovimentoCompensacao.PENDENTE);

		return movimentacaoDoacao;
	}

	public String buildJson(AreaImovel areaImovel) throws JSONException {
		JSONObject jsonObject = new JSONObject();
		jsonObject.put("areaImovelId", areaImovel.getId());
		jsonObject.put("carId", areaImovel.getCAR().getId());
		JSONArray jsonArray = new JSONArray();
		for(ImovelBioma imovelBioma: areaImovel.getCAR().getImovel().getImovelBiomas()){
			JSONObject j = new JSONObject();
			j.put("nome", imovelBioma.getBioma().getNome());
			jsonArray.put(j);
		}
		jsonObject.put("biomas", jsonArray);

		return jsonObject.toString();
	}

	public List<Bioma> getBiomasByCar(CAR car) {
		List<Bioma> list = new ArrayList<Bioma>();
		for(ImovelBioma ib: car.getImovel().getImovelBiomas()){
			list.add(ib.getBioma());
		}

		return list;
	}

	private SituacaoMovimentoCompensacao getSituacaoMovimentacaoCompensacaoByAcao(AcaoTransacaoCompensacaoTCRAE acaoTransacaoCompensacaoTCRAE) {
		return AcaoTransacaoCompensacaoTCRAE.ACEITAR.equals(acaoTransacaoCompensacaoTCRAE) ? SituacaoMovimentoCompensacao.AGUARDANDOAPROVACAO : SituacaoMovimentoCompensacao.CANCELADO;
	}

	public void aceitarRecusarMovimentacoesCompensacaoTCRAE(CompensacaoTCRAEWrapper compensacaoTCRAEWrapper) {
		TransacaoMovimentacaoCompensacao transacaoMovimentacaoCompensacao = compensacaoTCRAEWrapper.getMovimentacaoDoacao().getTransacaoMovimentacaoCompensacao();

		if(AcaoTransacaoCompensacaoTCRAE.ACEITAR.equals(compensacaoTCRAEWrapper.getAcao()) && !compensacaoTCRAEWrapper.isCompensacaoContaCorrentePessoaOrigem()) {
			Double saldoAtualCotasDisponiveis =
					transferenciaCotasBO.calculaSaldoAtualCotasDisponiveis(compensacaoTCRAEWrapper.
							getMovimentacaoDoacao().getContaCorrenteConpensacao());
			if (saldoAtualCotasDisponiveis  < compensacaoTCRAEWrapper.getMovimentacaoDoacao().getValor()) {
				throw new SaldoMovimentacaoInvalidoException
						("Seu saldo de " + saldoAtualCotasDisponiveis +
								" é insuficiente para efetuar essa ação.", SGIException.Level.WARNING);
			}
		}

		for (MovimentacaoCompensacao  movimentacaoCompensacaoTCRAE : movimentacaoCompensacaoRepository.findAllMovimentacoesByTransacao(transacaoMovimentacaoCompensacao)) {
			movimentacaoCompensacaoTCRAE.setSituacaoMovimentoCompensacao(getSituacaoMovimentacaoCompensacaoByAcao(compensacaoTCRAEWrapper.getAcao()));
			movimentacaoCompensacaoBO.save(movimentacaoCompensacaoTCRAE);
		}

		if (AcaoTransacaoCompensacaoTCRAE.ACEITAR.equals(compensacaoTCRAEWrapper.getAcao())) {
			transacaoMovimentacaoCompensacao.setSituacaoTransacaoMovimentacaoCompensacao(SituacaoTransacaoMovimentacaoCompensacao.ACEITA);
		} else if (AcaoTransacaoCompensacaoTCRAE.RECUSAR.equals(compensacaoTCRAEWrapper.getAcao())) {
			transacaoMovimentacaoCompensacao.setSituacaoTransacaoMovimentacaoCompensacao(SituacaoTransacaoMovimentacaoCompensacao.RECUSADA);
			transacaoMovimentacaoCompensacao.setMotivoRecusa(compensacaoTCRAEWrapper.getMotivoRecusa());
		}
		transacaoMovimentacaoCompensacao.setDataAceiteRecusa(new Date());
		transacaoMovimentacaoCompensacao.setPessoa(compensacaoTCRAEWrapper.getUsuarioAceiteRecusa());
		transacaoMovimentacaoCompensacaoBO.save(transacaoMovimentacaoCompensacao);
	}

	private void validarAceitarMovimentacoesCompensacaoTCRAE(CompensacaoTCRAEWrapper compensacaoTCRAEWrapper) {
		if (!validaSaldoContaCorrenteCompensacao(
				compensacaoTCRAEWrapper.getMovimentacaoDoacao().getContaCorrenteConpensacao(),
				movimentacaoCompensacaoRepository.findAllMovimentacoesDoacaoByTipoAndBioma(
						compensacaoTCRAEWrapper.getMovimentacaoDoacao().getCarOrigem(),
						compensacaoTCRAEWrapper.getMovimentacaoDoacao().getTipoAlternativaCompensacaoCar(),
						compensacaoTCRAEWrapper.getMovimentacaoDoacao().getContaCorrenteConpensacao().getBioma()),
				compensacaoTCRAEWrapper.getMovimentacaoDoacao().getValor()
		)) {
			throw new SaldoMovimentacaoInvalidoException("Seu saldo de " + TipoAlternativaCompensacaoCar.AQUISICAO_DE_COTA_DE_RESERVA_AMBIENTAL_ESTADUAL_CRAE.getValor() + " é insuficiente para efetuar essa ação.", SGIException.Level.WARNING);
		}
	}

	public boolean validaSaldoContaCorrenteCompensacao(ContaCorrenteCompensacao contaCorrenteCompensacao, List<MovimentacaoCompensacao> movimentacoesDoacao, double areaPedinte){
		Double saldoAtual = 0.0;
		saldoAtual = calculaSaldoAtual(contaCorrenteCompensacao);

		BigDecimal saldo = new BigDecimal((saldoAtual), MathContext.DECIMAL32).setScale(4, BigDecimal.ROUND_UP);
		BigDecimal area = new BigDecimal((areaPedinte), MathContext.DECIMAL32).setScale(4, BigDecimal.ROUND_UP);
		return saldo.compareTo(area) >= 0.0000;
	}

	protected void aprovaMovimentacao(MovimentacaoCompensacao movimentacaoCompensacaoDoacao,MovimentacaoCompensacao movimentacaoCompensacaoPedido) {

		movimentacaoCompensacaoPedido.setDataAprovacao(movimentacaoCompensacaoDoacao.getDataCriacao());
		movimentacaoCompensacaoPedido.setSituacaoMovimentoCompensacao(SituacaoMovimentoCompensacao.AGUARDANDOAPROVACAO);

		movimentacaoCompensacaoDoacao.setDataAprovacao(movimentacaoCompensacaoDoacao.getDataCriacao());
		movimentacaoCompensacaoDoacao.setSituacaoMovimentoCompensacao(SituacaoMovimentoCompensacao.AGUARDANDOAPROVACAO);

		resolvePendenciaTransacao(movimentacaoCompensacaoDoacao);

		movimentacaoCompensacaoBO.save(movimentacaoCompensacaoDoacao);
		movimentacaoCompensacaoBO.save(movimentacaoCompensacaoPedido);
	}

	private void resolvePendenciaTransacao(MovimentacaoCompensacao movimentacaoCompensacaoDoacao) {
		if(!CollectionUtils.isEmpty(movimentacaoCompensacaoDoacao.getCarDestino().getProcessoAdministrativoPendencias())){
			for(ProcessoAdministrativoPendencia pendencia : movimentacaoCompensacaoDoacao.getCarDestino().getProcessoAdministrativoPendencias()){
				if(movimentacaoCompensacaoDoacao.getTipoAlternativaCompensacaoCar().getTipoPendencia().equals(pendencia.getTipo())
						&& SituacaoPendencia.ABERTA.equals(pendencia.getSituacao())){
					pendencia.setSituacao(SituacaoPendencia.RESOLVIDA);
					pendencia.setDataFinalizacao(new Date());
					processoAdministrativoPendenciaBO.save(pendencia);
				}
			}

		}
	}

	private void criaPendencia(MovimentacaoCompensacao movimentacaoCompensacao, CAR carPendente, String detalhesDescricaoPendencia ) {
		ProcessoAdministrativoPendencia pendencia = new ProcessoAdministrativoPendencia();

		List<ProcessoAdministrativoPendencia> pendenciaExistente = new ArrayList<>();
		pendenciaExistente = buscaPendenciaMovimentacao(movimentacaoCompensacao,carPendente);

		List<MovimentacaoCompensacao> carsDoacaoPendente = new ArrayList<>();
		carsDoacaoPendente = movimentacaoCompensacaoRepository.getMovimentacoesByCarAndSituacao(carPendente, EnumSet.of(SituacaoMovimentoCompensacao.PENDENTE));

		List<MovimentacaoCompensacao> carsPedidoPendente = new ArrayList<>();
		carsPedidoPendente = movimentacaoCompensacaoRepository.getMovimentacoesByCarAndSituacao(carPendente, EnumSet.of(SituacaoMovimentoCompensacao.PENDENTE));

		if (carsDoacaoPendente.size() >= pendenciaExistente.size() || carsPedidoPendente.size() >= pendenciaExistente.size()){
			pendencia.setDescricao("<p>"+movimentacaoCompensacao.getTipoAlternativaCompensacaoCar().getDescricaoPendencia()+"</p>"+detalhesDescricaoPendencia);
			pendencia.setProcessoAdministrativo(carPendente);
			pendencia.setSituacao(SituacaoPendencia.ABERTA);
			pendencia.setTipo(movimentacaoCompensacao.getTipoAlternativaCompensacaoCar().getTipoPendencia());
			pendencia.setTitulo(movimentacaoCompensacao.getTipoAlternativaCompensacaoCar().getTituloPendencia());
			processoAdministrativoPendenciaBO.save(pendencia);
		}
	}

	private List<ProcessoAdministrativoPendencia> buscaPendenciaMovimentacao(MovimentacaoCompensacao movimentacaoCompensacao, CAR carPendente){
		return pendenciaCarRepository.buscaPendenciaMovimentacao(movimentacaoCompensacao, carPendente);
	}

	private boolean checkQuantidadeCotas(AlternativaCompensacaoCar alternativaCompensacaoCar,
										 MovimentacaoCompensacao movimentacaoCompensacaoDoacao) {
		return movimentacaoCompensacaoDoacao != null && NumberUtil.getDoubleOrZero(movimentacaoCompensacaoDoacao.getValor().doubleValue()) == NumberUtil.getDoubleOrZero(alternativaCompensacaoCar.getQuantidadeCotas().doubleValue());
	}

	protected void processaAprovacaoCondominio(CAR model, AlternativaCompensacaoCar alternativaCompensacaoCar,
											   MovimentacaoCompensacao movimentacaoPedido,
											   MovimentacaoCompensacao movimentacaoCompensacaoDoacao) {
		if(checkQuantidadeCotas(alternativaCompensacaoCar, movimentacaoCompensacaoDoacao)){
			aprovaMovimentacao(movimentacaoCompensacaoDoacao, movimentacaoPedido);
		}else{
			criaPendencia(movimentacaoPedido, model,geraDetalhesCarsPendentesCompensacao(movimentacaoPedido));
		}
	}

	private String geraDetalhesCarsPendentesCompensacao(MovimentacaoCompensacao movimentacaoCompensacao) {
		String texto = "<p><ul>";

		texto += "<li> "
				+ movimentacaoCompensacao.getCarOrigem().getNumero()
				+ " - "
				+ movimentacaoCompensacao.getCarOrigem().getRequerente().getNumeroIdentificacao()
				+ " - "
				+ movimentacaoCompensacao.getCarOrigem().getRequerente().getNomePessoa()
				+ " - "
				+ movimentacaoCompensacao.getCarOrigem().getRequerente().getTelefone()
				+ "</li>";


		texto += "</ul></p>";

		return texto;

	}

	public MovimentacaoCompensacao criaMovimentacaoPedidoByAlternativaCompensacao(AlternativaCompensacaoCar alternativaCompensacaoCar) {
		MovimentacaoCompensacao movimentacaoPedido = new MovimentacaoCompensacao();
		movimentacaoPedido.setCarOrigem(alternativaCompensacaoCar.getCarCompensacao());
		movimentacaoPedido.setCarDestino(alternativaCompensacaoCar.getCAR());
		movimentacaoPedido.setDataCriacao(new Date());
		movimentacaoPedido.setRazaoCompensacao(RazaoCompensacao.PEDIDO);
		movimentacaoPedido.setSituacaoMovimentoCompensacao(SituacaoMovimentoCompensacao.PENDENTE);
		movimentacaoPedido.setTipoAlternativaCompensacaoCar(alternativaCompensacaoCar.getTipoAlternativaCompensacaoCar());
		movimentacaoPedido.setValor(alternativaCompensacaoCar.getQuantidadeCotas());
		movimentacaoPedido.setDuracao(alternativaCompensacaoCar.getDuracao());
		movimentacaoPedido.setTipoTemporariedadeTCRAE(alternativaCompensacaoCar.getTipoTemporariedadeTCRAE());

		if(alternativaCompensacaoCar.getTipoAlternativaCompensacaoCar().equals(TipoAlternativaCompensacaoCar.AQUISICAO_DE_COTA_DE_RESERVA_AMBIENTAL_ESTADUAL_CRAE) && alternativaCompensacaoCar.getBioma() == null){
			throw new SGIErrorException("Na aba Regularização de Passivo ao informar "+alternativaCompensacaoCar.getTipoAlternativaCompensacaoCar().getValor()+" é obrigatório informar o Bioma.");
		}

		movimentacaoPedido.setBioma(alternativaCompensacaoCar.getBioma());
		movimentacaoPedido.setAlternativaCompensacao(alternativaCompensacaoCar);

		movimentacaoCompensacaoBO.save(movimentacaoPedido);

		return movimentacaoPedido;
	}


	public void zeraSaldoContaCorrente(CAR car){
		List<ContaCorrenteCompensacao> contas = contaCorrenteCompensacaoRepository.findByCARAndTipoCompensacao(car,EnumSet.of(getTipoAlternativaCompensacaoCar()));

		for(ContaCorrenteCompensacao contaCorrenteCompensacao :contas){
			contaCorrenteCompensacao.setSaldo(0.0);
			save(contaCorrenteCompensacao);
		}
	}

	public ContaCorrenteCompensacao save(ContaCorrenteCompensacao model) throws SGIException, ConstraintViolationException {
		// Processa a validação de constraints JSR303
		validateConstraints(model);

		ContaCorrenteCompensacao newModel = null;

		if (model.getId() == null) {
			newModel = dao.insert(model);
		} else {
			newModel = dao.update(model);
		}

		return newModel;
	}

	/**
	 * Processa a validação de constraints JSR303
	 */
	public boolean validateConstraints(ContaCorrenteCompensacao object) {
		ValidatorFactory vf = Validation.buildDefaultValidatorFactory();
		Validator validator = vf.getValidator();
		Set<ConstraintViolation<ContaCorrenteCompensacao>> constraintViolations = validator.validate(object);
		if (constraintViolations.size() > 0) {
			throw new ConstraintViolationException(new HashSet<ConstraintViolation<?>>(constraintViolations));
		}

		return true;
	}

	public Map<Bioma, Double> calculaAreaPorBiomas(AreaImovel areaImovel, Projecao projecao) throws Exception {
		Map<Bioma, Double> biomaArea = new HashMap<>();

		br.gov.ms.imasul.siriema.domain.Bioma bio = new br.gov.ms.imasul.siriema.domain.Bioma(areaImovel.getGeometry(), Integer.parseInt(projecao.getCodigo()) );
		List<br.gov.ms.imasul.siriema.domain.Bioma> biomaList = new MicroServiceGeoBiomaClient().getIntersectionByBioma( bio );
		if(!CollectionUtils.isEmpty(biomaList)) {

			for (br.gov.ms.imasul.siriema.domain.Bioma bioGeo : biomaList) {
				if (bioGeo.getCdLegenda().equalsIgnoreCase(biomaBO.getBiomaCerrado().getNome())) {
					Double area = bioGeo.getSprarea().doubleValue();
					biomaArea.put( biomaBO.getBiomaCerrado(), area);

				} else if (bioGeo.getCdLegenda().equalsIgnoreCase(biomaBO.getBiomaPantanal().getNome())) {
					Double area = bioGeo.getSprarea().doubleValue();
					biomaArea.put( biomaBO.getBiomaPantanal(), area);

				} else if (bioGeo.getCdLegenda().equalsIgnoreCase(biomaBO.getBiomaMataAtlantica().getNome())) {
					Double area = bioGeo.getSprarea().doubleValue();
					biomaArea.put( biomaBO.getBiomaMataAtlantica(), area);
				}
			}
		}
 		return biomaArea;
	}



	protected Map<String, Double> buildMapStringDouble(String resultCliente) throws JSONException, UnsupportedEncodingException {

		String jsonCraes = new JSONObject(resultCliente).getString("craes");
		JSONArray jsonArray = new JSONObject(jsonCraes).getJSONArray("entry");

		Map<String, Double> nomeDoBiomaComArea = new HashMap<String, Double>();
		for(int i=0; i< jsonArray.length();i++){
			byte ptext[] = jsonArray.getJSONObject(i).getString("key").getBytes();
			String value = new String(ptext, "UTF-8");
			nomeDoBiomaComArea.put(value, jsonArray.getJSONObject(i).getDouble("value"));
		}

		return nomeDoBiomaComArea;
	}

	public Double calculaSaldoAtual(ContaCorrenteCompensacao conta) {
		Double saldoAlocado = 0.0d;

		saldoAlocado += getSaldoMovimentacoes(conta, saldoAlocado);
		saldoAlocado = getSaldoTransferencias(conta, saldoAlocado);

		return ValorSaldoUtil.ajustaValorCom5CasasDecimais(conta.getSaldo() - saldoAlocado);
	}

	private Double getSaldoMovimentacoes(ContaCorrenteCompensacao conta, Double saldoAlocado) {
		if (conta.getTcraeCar() != null) {
			List<MovimentacaoCompensacao> movimentacoes = getMovimentacoesTCRAE(conta);
			for (MovimentacaoCompensacao movimentacao : movimentacoes) {
				saldoAlocado += movimentacao.getValor();
			}
		}

		return saldoAlocado;
	}

	private Double getSaldoTransferencias(ContaCorrenteCompensacao conta, Double saldoAlocado) {
		List<TransferenciaCotasTCRAE> transferencias = getTransferencias(conta);
		if(ObjectUtil.allNotNull(transferencias)) {
			for (TransferenciaCotasTCRAE transferencia : transferencias) {
				saldoAlocado += transferencia.getSaldo();
			}
		}
		return saldoAlocado;
	}

	public List<ContaCorrenteCompensacao> findByCARAndTipoCompensacao(CAR car, EnumSet<TipoAlternativaCompensacaoCar> tipos) {
		return contaCorrenteCompensacaoRepository.findByCARAndTipoCompensacao(car, tipos);
	}

	public List<ContaCorrenteCompensacao> findByTcraeCARAndTipoCompensacao(TcraeCar tcraeCar, EnumSet<TipoAlternativaCompensacaoCar> tipos) {
		return contaCorrenteCompensacaoRepository.findByTcraeCARAndTipoCompensacao(tcraeCar, tipos);
	}

	public List<ContaCorrenteCompensacao> findByTcraeCARAndTipoCompensacaoAtivo(TcraeCar tcraeCar, EnumSet<TipoAlternativaCompensacaoCar> tipos) {
		return contaCorrenteCompensacaoRepository.findByTcraeCARAndTipoCompensacaoAtivo(tcraeCar, tipos);
	}

	public List<MovimentacaoCompensacao> getMovimentacoesTCRAE(ContaCorrenteCompensacao conta) {
		return movimentacaoCompensacaoRepository
				.findAllMovimentacoesDoacaoByTcraeAndTipoAndBioma(
						conta.getTcraeCar(),
						getTipoAlternativaCompensacaoCar(),
						conta.getBioma());
	}

	public List<MovimentacaoCompensacao> getMovimentacaoCondominio(ContaCorrenteCompensacao conta) {
		return movimentacaoCompensacaoRepository.findAllMovimentacoesDoacao(conta.getCar(), conta.getTipoAlternativaCompensacaoCar());
	}

	public List<TransferenciaCotasTCRAE> getTransferencias(ContaCorrenteCompensacao conta) {
		return transferenciaCotasBO.findTransferenciaCotasTCRAEByContaCorrenteCAROrigemAndSituacoes(conta,
				EnumSet.of(SituacaoTransferencia.APROVADA, SituacaoTransferencia.ACEITA,
						SituacaoTransferencia.AGUARDANDODOCUMENTACAO, SituacaoTransferencia.ENVIADA));
	}

}
