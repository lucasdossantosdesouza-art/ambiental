package br.gov.ms.imasul.siriema.bo;

import br.gov.ms.imasul.siriema.domain.ClasseAreaImovel;
import br.gov.ms.imasul.siriema.entity.ArquivoShapeCar;
import br.gov.ms.imasul.siriema.entity.CAR;
import br.gov.ms.sgi.crud.bo.IBaseBO;

import javax.ejb.Local;
import java.util.List;

@Local
public interface IArquivoShapeCarBO extends IBaseBO<ArquivoShapeCar> {

    ArquivoShapeCar salvar(CAR car, ClasseAreaImovel classe, byte[] zip, String nomeArquivo, Integer srid, Double largura);

    ArquivoShapeCar atualizar(ArquivoShapeCar arquivo);

    void remover(Integer id);

    ArquivoShapeCar buscarPorId(Integer id);

    List<ArquivoShapeCar> listarPorCar(CAR car);

    String extrairWKT(ArquivoShapeCar arquivo);

    Double calcularArea(ArquivoShapeCar arquivo);

    ClasseAreaImovel obterClasseFeicao(ArquivoShapeCar arquivo);
}
