package br.gov.ms.imasul.siriema.util;

import br.gov.ms.imasul.siriema.entity.ProcessoAdministrativoDocumento;

import java.util.Comparator;

public class DocumentsComparable implements Comparator<ProcessoAdministrativoDocumento>{
    @Override
    public int compare(ProcessoAdministrativoDocumento o1, ProcessoAdministrativoDocumento o2) {
        return o1.compareTo(o2);
    }
}
