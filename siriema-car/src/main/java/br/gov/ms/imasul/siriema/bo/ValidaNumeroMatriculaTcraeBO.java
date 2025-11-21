package br.gov.ms.imasul.siriema.bo;

import br.gov.ms.imasul.siriema.domain.ClasseAreaImovel;
import br.gov.ms.imasul.siriema.domain.TipoRelacaoPosse;
import br.gov.ms.imasul.siriema.entity.*;
import br.gov.ms.imasul.siriema.repository.CarRepository;
import org.springframework.util.CollectionUtils;

import javax.ejb.EJB;
import javax.ejb.LocalBean;
import javax.ejb.Stateless;
import javax.inject.Inject;
import java.util.List;

@Stateless
@LocalBean
public class ValidaNumeroMatriculaTcraeBO {

	@EJB
	NumeroMatriculaCarBO numeroMatriculaCarBO;

	@Inject
	CarRepository carRepository;
	private static final String NEWLINE = System.getProperty("line.separator");

	public ValidaNumeroMatriculaTcraeBO() {
	}

	public String validaDocumentoNumeroMatriculaClasse145(CarConcluido carConcluido, List<String> matriculas){
		if (!matriculas.isEmpty()) {
			for (String matricula : matriculas) {
				boolean achou = false;
				for (DocumentoPropriedadeImovel dpi : carConcluido.getListDocumentoPropriedadeImovel()) {
					if (TipoRelacaoPosse.PROPRIEDADE.equals(dpi.getRelacaoPosse().getTipo())) {
						if (matricula.equalsIgnoreCase(dpi.getMatriculaCartorio())) {
							achou = true;
							break;
						}
					} else if (TipoRelacaoPosse.POSSE.equals(dpi.getRelacaoPosse().getTipo())) {
						if (matricula.equalsIgnoreCase("posse")) {
							achou = true;
							break;
						}
					}
				}

				if (!achou) {
					return "Para informar uma feição Área do Perímetro das Matrículas Individualizadas, "
							+ "todos o(s) número(s) de matrícula(s) informado(s) no atributo MATRICULA devem "
							+ "ser informados nos Documentos de Propriedade do imóvel, na etapa Documentação. "
							+ "Caso o perímetro esteja sobre uma posse, corrija o atributo matrícula "
							+ "da Área do Perímetro das Matrículas Individualizadas ou adicione um "
							+ "documento de Posse na etapa Documentação do CAR. "
							+ NEWLINE;
				}
			}

		}

		return "";
	}

	private List<NumeroMatriculaCar> findNumeroMatriculaById(CAR model) {
		return numeroMatriculaCarBO.findNumeroMatriculasByCarId(model);
	}

	public void insertNumeroMatriculaCar(List<NumeroMatriculaCar> matriculas, CAR car) {
		numeroMatriculaCarBO.removeByCar(car);
		numeroMatriculaCarBO.saveAll(matriculas);
	}
}
