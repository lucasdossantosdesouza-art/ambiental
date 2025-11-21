package br.com.nexen.florestal.util.agendamento;

import java.util.Calendar;
import java.util.List;

import javax.enterprise.inject.Default;
import javax.persistence.Persistence;

import br.com.nexen.florestal.model.UAM;
import br.com.nexen.florestal.webservice.crdclient.imp.CRDClientImp;
import br.com.nexen.florestal.webservice.daemswebserviceclient.imp.DaemsWebServiceClientImp;
import java.io.IOException;

@Default
public class JobAtualizaUAM extends Job {

    /**
     *
     */
    private static final long serialVersionUID = 1L;

    public JobAtualizaUAM() { }

    @Override
    public void execute() {

        try {

            CRDClientImp crdClientImp = new CRDClientImp();

            Calendar calendar = processaHora();

            Double valorUAM  =  crdClientImp.consultarUnidadeMonetaria(calendar.getTime(), 2);

            if(valorUAM == null)return;

            em = Persistence.createEntityManagerFactory("xfweb").createEntityManager();
            em.getTransaction().begin();

            List<UAM> uams = UAM.findByData(calendar.getTime(),em);

            UAM uam = null;
            if(uams == null || uams.isEmpty()) {
                uam = new UAM();
                uam.setData(calendar.getTime());
                uam.setValor(valorUAM);
                em.persist(uam);
            }
            em.getTransaction().commit();
        } catch (IOException e) {
            e.printStackTrace();
        } finally {
            em.close();
        }
    }

    private Calendar processaHora(){
        Calendar calendar = Calendar.getInstance();
        calendar.set(Calendar.DAY_OF_MONTH,1);
        calendar.set(Calendar.MINUTE,0);
        calendar.set(Calendar.SECOND,0);
        calendar.set(Calendar.MILLISECOND,0);
        calendar.set(Calendar.HOUR,0);
        return calendar;
    }

}
