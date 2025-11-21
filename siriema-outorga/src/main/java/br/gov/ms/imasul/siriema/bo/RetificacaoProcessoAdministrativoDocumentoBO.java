package br.gov.ms.imasul.siriema.bo;

import br.gov.ms.imasul.siriema.domain.SituacaoOutorga;
import br.gov.ms.imasul.siriema.entity.*;
import br.gov.ms.imasul.siriema.util.ObjectUtil;
import br.gov.ms.imasul.siriema.util.SerializationUtil;
import br.gov.ms.sgi.crud.bo.BaseBO;
import br.gov.ms.sgi.crud.entity.IBaseEntity;
import br.gov.ms.sgi.crud.exception.SGIErrorException;
import br.gov.ms.sgi.crud.exception.SGIException;
import org.apache.commons.beanutils.PropertyUtils;
import org.apache.commons.lang.ArrayUtils;

import javax.ejb.EJB;
import javax.ejb.Local;
import javax.ejb.Stateless;
import javax.enterprise.inject.Default;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Type;
import java.util.*;

@Default
@Stateless(name = "RetificacaoProcessoAdministrativoDocumentoBO")
@Local(IRetificacaoProcessoAdministrativoDocumentoBO.class)
public class RetificacaoProcessoAdministrativoDocumentoBO extends BaseBO<ProcessoAdministrativoDocumento> implements IRetificacaoProcessoAdministrativoDocumentoBO {


    private final Class<?>[] toBeCopied = {};

    /**
     * Método responsável por copiar os documentos do Participe (REQUERENTE TRANSFERENCIA) e atribuir ao processo TRANSFERIDO, já que o partícipe foi trocado
     * @param model do Requerente da Transferencia
     * @param processoAdministrativo transferido
     * @throws SGIException
     */
    @Override
    public void snapshotTransferencia(ProcessoAdministrativoDocumento model, ProcessoAdministrativo processoAdministrativo) throws SGIException {
        ProcessoAdministrativoDocumento processoAdministrativoDocumento = SerializationUtil.clone(model);

        resetFieldsTransferencia(processoAdministrativoDocumento, processoAdministrativo);

        for (IBaseEntity e : copyReferences(model, processoAdministrativoDocumento, toBeCopied)) {
            dao.insert(e);
        }
    }

    private void resetFieldsTransferencia(ProcessoAdministrativoDocumento copy, ProcessoAdministrativo processoAdministrativo) {
        try {
            ObjectUtil.deepResetID(copy);

            PropertyUtils.setProperty(copy, "processoAdministrativo", processoAdministrativo);

        } catch (IllegalAccessException | InvocationTargetException | NoSuchMethodException  e) {
            logger.error(e);
            throw new SGIErrorException("Ocorreu um erro ao redefinir o valor de um atributo da entidade.");
        } catch (Exception e) {
            logger.error(e);
        }
    }

    private List<IBaseEntity> copyReferences(IBaseEntity base, IBaseEntity copy, Class<?>[] referencesTypes) {
        List<IBaseEntity> toBePersisted = new ArrayList<IBaseEntity>();

        try {
            for (Field f : ObjectUtil.getDeclaredFields(base.getClass())) {
                if (ArrayUtils.contains(referencesTypes, f.getType())
                        && f.get(base) != null) {
                    IBaseEntity e = SerializationUtil.clone((IBaseEntity) f.get(base));
                    ObjectUtil.deepResetID(e);
                    f.set(copy, e);
                    toBePersisted.add(e);
                }
            }
        } catch (Exception e) {
            logger.error(e);
        }

        return toBePersisted;
    }

}
