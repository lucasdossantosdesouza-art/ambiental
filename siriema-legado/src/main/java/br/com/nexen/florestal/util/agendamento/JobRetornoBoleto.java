package br.com.nexen.florestal.util.agendamento;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FilenameFilter;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.EnumSet;
import java.util.Scanner;

import javax.enterprise.inject.Default;
import javax.persistence.PersistenceException;

import br.com.nexen.florestal.model.ArquivoRetorno;
import br.com.nexen.florestal.model.Boleto;
import br.com.nexen.florestal.model.Boleto.SituacaoBoleto;
import br.com.nexen.florestal.model.MovimentoArquivoRetorno;
import br.com.nexen.florestal.model.MovimentoBoleto;
import br.com.nexen.florestal.model.MovimentoBoleto.SituacaoMovimento;
import br.com.nexen.florestal.model.MovimentoBoleto.StatusMovimento;
import br.com.nexen.florestal.model.Processo;
import br.com.nexen.florestal.model.Processo.StatusPagamento;
import br.com.nexen.xfweb.jpa.JPAUtil;

@Default
public class JobRetornoBoleto extends Job {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private static final String BASEDIR = File.separator + "boleto"	+ File.separator + "queue";
	private static final String NEWLINE = System.getProperty("line.separator");
	
	private FilenameFilter filtroIED = new FilenameFilter() {
		@Override
		public boolean accept(File dir, String name) {
			if (name.startsWith("ied")) {
				return true;
			}
			return false;
		}
	};
	
	private FilenameFilter filtroRCB = new FilenameFilter() {
		@Override
		public boolean accept(File dir, String name) {
			if (name.startsWith("rcb")) {
				return true;
			}
			return false;
		}
	};
	
	@Override
	public void execute() {
		String path = getRootPath() + BASEDIR;
		File fila = new File(path);
		
		if (fila.exists()) {
			em = JPAUtil.createEntityManager();
		
			File[] arquivosIED = fila.listFiles(filtroIED);
			for (int i = 0; i < arquivosIED.length; i++) {
				File arquivo = arquivosIED[i];
				try {
					readIED(arquivo);
					arquivo.delete();
				} catch (Exception e) {
					log.error("Erro ao processar o arquivo ["+arquivo+"]. "+e.getMessage(), e);
				}
			}
			
			File[] arquivosRCB = fila.listFiles(filtroRCB);
			for (int i = 0; i < arquivosRCB.length; i++) {
				File arquivo = arquivosRCB[i];
				try {
					readRCB(arquivo);
					arquivo.delete();
				} catch (Exception e) {
					log.error("Erro ao processar o arquivo ["+arquivo+"]. "+e.getMessage(), e);
				}
			}
			
			if (em.isOpen()) {
				em.close();
			}
			
		} else {
			log.warn("O caminho ["+path+"] não foi encontrado.");
		}

	}
	
	/**
	 * Baseado no Leiaute do Arquivo Retorno IED200 - 1ª Versão (BB)
	 * @param file		Arquivo IED
	 * @throws FileNotFoundException 
	 */
	void readIED(File file) throws Exception {
		String tipoArquivo = "IED";
		String linha = null;
		
		Scanner s = new Scanner(new BufferedReader(new FileReader(file)));
		s.useDelimiter(NEWLINE);
		
		ArquivoRetorno arquivoRetorno = new ArquivoRetorno(tipoArquivo);
		
		try {
			em.getTransaction().begin();
			
			while (s.hasNextLine()) {
				linha = s.nextLine();
			
				switch (linha.charAt(0)) {
				
				case 'A':	// Header
					
					Integer numeroSequencialArquivo = getNumeroSequencialArquivoFromRegistro(linha);
					if (ArquivoRetorno.findByTipoAndNumeroSequencialArquivo(tipoArquivo, numeroSequencialArquivo) != null) {
						log.warn("O número sequencial [" + numeroSequencialArquivo + "] no arquivo [" + file + "] já foi processado anteriormente.");
						if (em.getTransaction().isActive()) {
							em.getTransaction().rollback();
						}
						return;
					}
					System.out.println("==> @Schedule-RetornoBoleto ... ["+file+"]");
					arquivoRetorno.setNumeroSequencialArquivo(numeroSequencialArquivo);
					arquivoRetorno.setDataGeracaoArquivo(getDataGeracaoArquivoFromRegistro(linha));
					break;
					
				case 'G':	//	Movimentos
					
					Boleto boleto = null;
					
					Scanner sc = new Scanner(getCodigoMovimentoFromRegistro(linha));
					if (sc.hasNextInt()) {
						boleto = Boleto.findByPrimaryKey(sc.nextInt());				
					}
					
					// Movimentos COM boleto associado
					if (boleto != null) {
						MovimentoBoleto movimento = addMovimentoBoleto(arquivoRetorno, linha, boleto);
						em.persist(movimento);
						if(SituacaoBoleto.DUPLICADO.equals(boleto.getSituacaoBoleto())){
							em.merge(boleto);
						} else {
							boleto.setValorPago(movimento.getValorMovimento());
							em.merge(boleto);
						}
						// Atualização do PROCESSO associado ao boleto
						if (boleto.getProcesso() != null) {
							Processo processo = boleto.getProcesso();
							processo.setStatusPagamento(StatusPagamento.Pago);
							em.merge(processo);
						}

					// Movimentos SEM boleto associado
					} else {
						MovimentoArquivoRetorno movimento = addMovimentoArquivo(arquivoRetorno, linha);
						em.persist(movimento);
					}
					
					break;
					
				case 'Z':	// Trailer
					
					arquivoRetorno.setTotalRegistro(getTotalRegistrosArquivoFromRegistro(linha));
					arquivoRetorno.setValorTotalRegistro(getValorTotalArquivoFromRegistro(linha));
					em.persist(arquivoRetorno);
					break;
					
				default:
					break;
				}

			}
			
			em.getTransaction().commit();
			System.out.println("<== ... @Schedule-RetornoBoleto.");
		} catch (ParseException e) {
			log.error("Erro ao formatar campo data em ["+file+" : "+linha+"]. "+e.getMessage(), e);
			if (em.getTransaction().isActive()) {
				em.getTransaction().rollback();
			}
			throw e;
		} catch (NumberFormatException e) {
			log.error("Erro ao formatar campo numérico em ["+file+" : "+linha+"]. "+e.getMessage(), e);
			if (em.getTransaction().isActive()) {
				em.getTransaction().rollback();
			}
			throw e;
		} catch (PersistenceException e) {
			log.error("Erro ao inserir dados na base de dados em ["+file+" : "+linha+"]. "+e.getMessage(), e);
			if (em.getTransaction().isActive()) {
				em.getTransaction().rollback();
			}
			throw e;
		} catch (Exception e) {
			log.error("Erro ao processar arquivo ["+file+"]. "+e.getMessage(), e);
			if (em.getTransaction().isActive()) {
				em.getTransaction().rollback();
			}
			throw e;
		} finally {
			s.close();
		}
	}

	/**
	 * Baseado no Leiaute do Arquivo Retorno RCB - 4ª Versão (Febraban)
	 * @param file		Arquivo RCB
	 * @throws FileNotFoundException 
	 */
	private void readRCB(File file) throws Exception {
		String tipoArquivo = "RCB";
		String linha = null;

		Scanner s = new Scanner(new BufferedReader(new FileReader(file)));
		s.useDelimiter(NEWLINE);

		ArquivoRetorno arquivoRetorno = new ArquivoRetorno(tipoArquivo);

		try {
			em.getTransaction().begin();

			while (s.hasNextLine()) {
				linha = s.nextLine();

				switch (linha.charAt(0)) {

				case 'A': // Header

					Integer numeroSequencialArquivo = getNumeroSequencialArquivoFromRegistro(linha);
					if (ArquivoRetorno.findByTipoAndNumeroSequencialArquivo(tipoArquivo, numeroSequencialArquivo) != null) {
						log.warn("O número sequencial [" + numeroSequencialArquivo + "] no arquivo [" + file + "] já foi processado anteriormente.");
						if (em.getTransaction().isActive()) {
							em.getTransaction().rollback();
						}
						return;
					}
					System.out.println("==> @Schedule-RetornoBoleto ... ["+file+"]");
					arquivoRetorno.setNumeroSequencialArquivo(numeroSequencialArquivo);
					arquivoRetorno.setDataGeracaoArquivo(getDataGeracaoArquivoFromRegistro(linha));
					break;

				case 'G': // Movimentos
					
					Boleto boleto = null;
					
					Scanner sc = new Scanner(getCodigoMovimentoFromRegistro(linha));
					if (sc.hasNextInt()) {
						boleto = Boleto.findByPrimaryKey(sc.nextInt());
					}
					
					if (boleto != null) {
						MovimentoBoleto movimento = MovimentoBoleto.findByBoletoWhereDataCreditoIsNull(boleto);
						if (movimento != null) {
							movimento.setDataCredito(getDataCreditoMovimentoFromRegistro(linha));
							em.merge(movimento);							
						} else {
							movimento = addMovimentoBoleto(arquivoRetorno, linha, boleto);
							movimento.setDataCredito(getDataCreditoMovimentoFromRegistro(linha));
							em.persist(movimento);
							
							boleto.setValorPago(movimento.getValorMovimento());
							em.merge(boleto);
							
							// Atualização do PROCESSO associado ao boleto
							if (boleto.getProcesso() != null) {
								Processo processo = boleto.getProcesso();
								processo.setStatusPagamento(StatusPagamento.Pago);
								em.merge(processo);
							}
						}
					} else {
						MovimentoArquivoRetorno movimento = MovimentoArquivoRetorno.findByCodigoBoletoForUpdate(getCodigoMovimentoFromRegistro(linha));
						if (movimento != null) {
							movimento.setDataCredito(getDataCreditoMovimentoFromRegistro(linha));
							em.merge(movimento);
						} else {
							movimento = addMovimentoArquivo(arquivoRetorno, linha);
							em.persist(movimento);
						}
					}
					
					break;

				case 'Z': // Trailer

					arquivoRetorno.setTotalRegistro(getTotalRegistrosArquivoFromRegistro(linha));
					arquivoRetorno.setValorTotalRegistro(getValorTotalArquivoFromRegistro(linha));
					em.persist(arquivoRetorno);
					break;

				default:
					break;
				}

			}

			em.getTransaction().commit();
			System.out.println("<== ... @Schedule-RetornoBoleto.");
		} catch (ParseException e) {
			log.error("Erro ao formatar campo data em ["+file+" : "+linha+"]. "+e.getMessage(), e);
			if (em.getTransaction().isActive()) {
				em.getTransaction().rollback();
			}
			throw e;
		} catch (NumberFormatException e) {
			log.error("Erro ao formatar campo numérico em ["+file+" : "+linha+"]. "+e.getMessage(), e);
			if (em.getTransaction().isActive()) {
				em.getTransaction().rollback();
			}
			throw e;
		} catch (PersistenceException e) {
			log.error("Erro ao inserir dados na base de dados em ["+file+" : "+linha+"]. "+e.getMessage(), e);
			if (em.getTransaction().isActive()) {
				em.getTransaction().rollback();
			}
			throw e;
		} catch (Exception e) {
			log.error("Erro ao processar arquivo [" + file + "]. " + e.getMessage(), e);
			if (em.getTransaction().isActive()) {
				em.getTransaction().rollback();
			}
			throw e;
		} finally {
			s.close();
		}
	}
	
	private MovimentoBoleto addMovimentoBoleto(ArquivoRetorno arquivoRetorno, String linhaG, Boleto boleto) throws ParseException {
		MovimentoBoleto movimento = new MovimentoBoleto();
		movimento.setArquivoRetorno(arquivoRetorno);
		movimento.setBoleto(boleto);
		movimento.setDataCadastro(new Date());
		movimento.setDataMovimento(getDataPagamentoMovimentoFromRegistro(linhaG));
		movimento.setNumeroSequencialMovimento(getNumeroSequencialMovimentoFromRegistro(linhaG));
		movimento.setValorMovimento(getValorMovimentoFromRegistro(linhaG));
		movimento.setStatusMovimento(StatusMovimento.Credito);
		movimento.setSituacaoMovimento(SituacaoMovimento.Pago);
		movimento.setObservacao("-- Arquivo de retorno BB --");
		
		switch (boleto.getSituacaoBoleto()) {
			case EMITIDO:
				boleto.setSituacaoBoleto(SituacaoBoleto.PAGO);
				break;
				
			case VENCIDO:
				boleto.setSituacaoBoleto(SituacaoBoleto.PAGO);
				break;
				
			case PAGO:
				boleto.setSituacaoBoleto(SituacaoBoleto.DUPLICADO);
				break;
				
			case IMPRESSO:
				boleto.setSituacaoBoleto(SituacaoBoleto.PAGO);
				break;

			default:
				break;
		}
		
		return movimento;
	}
	
	private MovimentoArquivoRetorno addMovimentoArquivo(ArquivoRetorno arquivoRetorno, String linhaG) throws ParseException {
		MovimentoArquivoRetorno movimento = new MovimentoArquivoRetorno();
		movimento.setArquivoRetorno(arquivoRetorno);
		movimento.setDataCadastro(new Date());
		movimento.setTextoMovimentoArquivoRetorno(linhaG);
		movimento.setDataMovimento(getDataPagamentoMovimentoFromRegistro(linhaG));
		movimento.setDataVencimento(getDataVencimentoMovimentoRegistro(linhaG));
		movimento.setDataCredito(getDataCreditoMovimentoFromRegistro(linhaG));
		movimento.setValorMovimento(getValorMovimentoFromRegistro(linhaG));
		movimento.setNumeroSequencialMovimento(getNumeroSequencialMovimentoFromRegistro(linhaG));
		movimento.setCodigoBoleto(getCodigoMovimentoFromRegistro(linhaG));
		
		return movimento;
	}

	/**
	 * @param param		String de data para formatação
	 * @param format	String do pattern de formatação utilizando dd=Dia, MM=Mês, yyyy=Ano, HH=hora, mm=minuto ...
	 * @return Date		Data formatada pelo pattern especificado
	 * @throws NumberFormatException
	 */ 
	private Date getDateFromFormat(String param, String format) throws ParseException {
		DateFormat df = new SimpleDateFormat(format);
		return df.parse(param);
	}
	
	/**
	 * Campo:A.07	Posição:66/73	Data geração do arquivo (AAAAMMDD)
	 * @throws ParseException
	 */ 
	private Date getDataGeracaoArquivoFromRegistro(String linhaA) throws ParseException {
		if (linhaA.startsWith("A")) {
			return getDateFromFormat(linhaA.substring(65, 73), "yyyyMMdd");			
		}
		return null;
	}
	
	/**
	 * Campo:A.08	Posição:74/79	Número seqüencial do arquivo (NSA)
	 * @throws NumberFormatException
	 */ 
	private Integer getNumeroSequencialArquivoFromRegistro(String linhaA) throws NumberFormatException {
		if (linhaA.startsWith("A")) {
			return Integer.valueOf(linhaA.substring(73, 79));
		}
		return null;
	}
	
	/**
	 * Campo:Z.02	Posição:02/07	Total de registros do arquivo (incluindo header e trailer)
	 * @throws NumberFormatException
	 */ 
	private Integer getTotalRegistrosArquivoFromRegistro(String linhaZ) throws NumberFormatException {
		if (linhaZ.startsWith("Z")) {
			return Integer.valueOf(linhaZ.substring(1, 7));
		}
		return null;
	}
	
	/**
	 * Campo:Z.03	Posição:08/24	Valor total recebido dos registros do arquivo
	 * @throws NumberFormatException
	 */ 
	private Double getValorTotalArquivoFromRegistro(String linhaZ) throws NumberFormatException {
		if (linhaZ.startsWith("Z")) {
			return Double.valueOf(linhaZ.substring(7, 24))/100;
		}
		return null;
	}
	
	/**
	 * Campo:G.05	Posição:38/81	Código de Barras
	 */
	private String getCodigoBarrasFromRegistro(String linhaG) {
		if (linhaG.startsWith("G")) {
			return linhaG.substring(37, 81);
		}
		return null;
	}
	
	/**
	 * 
	 */
	private String getCodigoMovimentoFromRegistro(String linhaG) {
		if (linhaG.startsWith("G")) {
			return getCodigoBarrasFromRegistro(linhaG)
							.substring(19, 44) // Campo livre
								.substring(8); // Código
		}
		return null;
	}
	
	/**
	 * Campo:G.03	Posição:22/29	Data de pagamento (AAAAMMDD)
	 * @throws ParseException
	 */
	private Date getDataPagamentoMovimentoFromRegistro(String linhaG) throws ParseException {
		if (linhaG.startsWith("G")) {
			return getDateFromFormat(linhaG.substring(21, 29), "yyyyMMdd");			
		}
		return null;
	}
	
	/**
	 * @throws ParseException
	 */ 
	private Date getDataVencimentoMovimentoRegistro(String linhaG) throws ParseException {
		if (linhaG.startsWith("G")) {
			return getDateFromFormat(getCodigoBarrasFromRegistro(linhaG)
											.substring(19, 44)	// Campo livre
												.substring(0, 8), "yyyyMMdd"); // Vencimento		
		}
		return null;
	}
	
	/**
	 * Campo:G.08	101/108		NSR-Número Seqüencial de Registro
	 * @throws NumberFormatException
	 */
	private Integer getNumeroSequencialMovimentoFromRegistro(String linhaG) throws NumberFormatException {
		if (linhaG.startsWith("G")) {
			return Integer.valueOf(linhaG.substring(100, 108));
		}
		return null;
	}
	
	/**
	 * Campo:G.06	Posição:82/93	Valor recebido
	 * @throws NumberFormatException
	 */ 
	private Double getValorMovimentoFromRegistro(String linhaG) throws NumberFormatException {
		if (linhaG.startsWith("G")) {
			return Double.valueOf(linhaG.substring(81, 93))/100;
		}
		return null;
	}
	
	/**
	 * Campo:G.04	Posição:30/37	Data de crédito (AAAA/MM/DD)
	 * @throws ParseException
	 */ 
	private Date getDataCreditoMovimentoFromRegistro(String linhaG) throws ParseException {
		if (linhaG.startsWith("G")) {
			String dataCredito = linhaG.substring(29, 37);
			if (dataCredito.equals("00000000")) {
				return null;
			} else {
				return getDateFromFormat(dataCredito, "yyyyMMdd");				
			}
		}
		return null;
	}
}
