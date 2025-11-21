package br.gov.ms.imasul.siriema.bo;

import br.gov.ms.imasul.siriema.domain.SituacaoPortariaOutorga;
import br.gov.ms.imasul.siriema.domain.TipoCondicionante;
import br.gov.ms.imasul.siriema.entity.*;
import br.gov.ms.imasul.siriema.repository.CondicionanteOutorgaPortariaRepository;
import br.gov.ms.imasul.siriema.util.ObjectUtil;
import br.gov.ms.imasul.siriema.util.SerializationUtil;
import br.gov.ms.sgi.crud.bo.BaseBO;
import br.gov.ms.sgi.crud.exception.SGIErrorException;
import org.apache.commons.beanutils.PropertyUtils;
import org.apache.commons.collections.CollectionUtils;

import javax.ejb.LocalBean;
import javax.ejb.Stateless;
import javax.enterprise.inject.Default;
import javax.inject.Inject;
import java.lang.reflect.InvocationTargetException;
import java.util.*;

@Default
@Stateless
@LocalBean
public class CondicionanteOutorgaPortariaBO extends BaseBO<CondicionantePortariaOutorga> {

    @Inject CondicionanteOutorgaPortariaRepository repository;

    private int indiceParagrafo = 1;

    private int indiceCriacaoCondicionanteGeral = 1;

    private int indiceCondicionanteGeral = 1;

    private int indiceCondicionanteEspecifica = 1;

    private int ordemCondicionantes = 1;

    public String geraTextoCondicionantes(PortariaOutorga portariaOutorga, Outorga outorga) {
        // Le as condicionantes (se existirem) da portaria (se ela estiver em banco e emitida)
        // e as retorna formatadas para o relatório
        List<CondicionantePortariaOutorga> condicionantesPortaria = repository
                .getCondicionantesPortaria(portariaOutorga, EnumSet.of(TipoCondicionante.GERAL,
                        TipoCondicionante.ESPECIFICA));
        if (existeCondicionantes(portariaOutorga, condicionantesPortaria)) {
            return textoCondicionante(condicionantesPortaria);
        }
        indiceParagrafo = 1;
        String condicionantes = geraTextoComCondicionantesGerais(outorga, portariaOutorga);
        condicionantes = geraTextoComCondicionantesEspecificas(outorga, portariaOutorga, condicionantes);
        return condicionantes;
    }

    private String geraTextoComCondicionantesEspecificas(Outorga outorga, PortariaOutorga portariaOutorga,
                                                         String condicionantes) {
        List<ProcessoAdministrativoCondicionanteEspecifica> condicionantesEspecificas = repository.getCondicionantesEspecificas(outorga);

        indiceCriacaoCondicionanteGeral=1;
        if (CollectionUtils.isNotEmpty(condicionantesEspecificas)) {
            condicionantes = geraTextoESalvaCondicionantesEspecificas(portariaOutorga, condicionantes, condicionantesEspecificas);
        }
        return condicionantes;
    }

    private String geraTextoESalvaCondicionantesEspecificas(
            PortariaOutorga portariaOutorga,
            String condicionantes,
            List<ProcessoAdministrativoCondicionanteEspecifica> condicionantesEspecificas) {
        if (portariaOutorga.isPersistent()) {
            verificaSeExisteCondicionanteEDeleta(portariaOutorga, EnumSet.of(TipoCondicionante.ESPECIFICA));
            String especificas = "\n§ " + (indiceParagrafo)+ " Condicionantes Específicas:\n";
            indiceCriacaoCondicionanteGeral = 1;
            for (ProcessoAdministrativoCondicionanteEspecifica esp : condicionantesEspecificas) {
                // Se a portaria existir cria uma condicionante de portaria (de
                // tipo=Específica)
                // com a devida descrição e salva

                CondicionantePortariaOutorga cpo = new CondicionantePortariaOutorga();
                cpo.setPortariaOutorga(portariaOutorga);
                cpo.setOrdem(ordemCondicionantes++);
                cpo.setTipoCondicionante(TipoCondicionante.ESPECIFICA);
                cpo.setDescricao(esp.getDescricao());
                save(cpo);

                // Texto gerado pra emissão da portaria rascunho - sem persistir
                // condicionantes de portaria
                especificas += "        " + (indiceCriacaoCondicionanteGeral++)+ ".     " + esp.getDescricao() + "\n";
            }
            condicionantes += especificas;
        }
        return condicionantes;
    }

    private String geraTextoComCondicionantesGerais(Outorga outorga, PortariaOutorga portariaOutorga) {
        List<TipoProcessoCondicionanteGeralOutorga> compativeisProcesso = buscaTodasCondicionantesCompativeisComProcesso(outorga);

        String condicionantes="";
        if (CollectionUtils.isNotEmpty(compativeisProcesso)) {
            ordenaCondicionantesCompativeisComProcesso(compativeisProcesso);
            condicionantes = criaTextoESalvaCondicionanteGeral(portariaOutorga, compativeisProcesso, condicionantes);
        }
        return condicionantes;
    }

    private String criaTextoESalvaCondicionanteGeral(PortariaOutorga portariaOutorga,
                                                     List<TipoProcessoCondicionanteGeralOutorga> compativeisProcesso,
                                                     String condicionantes) {
        if (portariaOutorga.isPersistent()) {
            String gerais = "§ "+(indiceParagrafo++)+" Condicionantes Gerais:\n";
            verificaSeExisteCondicionanteEDeleta(portariaOutorga, EnumSet.of(TipoCondicionante.GERAL));
            indiceCriacaoCondicionanteGeral = 1;
            for (TipoProcessoCondicionanteGeralOutorga compativel : compativeisProcesso) {
                // Se a portaria existir cria uma condicionante de portaria (de tipo=Geral)
                // com a devida descrição e salva

                CondicionantePortariaOutorga cpo = new CondicionantePortariaOutorga();
                cpo.setPortariaOutorga(portariaOutorga);
                cpo.setOrdem(ordemCondicionantes++);
                cpo.setTipoCondicionante(TipoCondicionante.GERAL);
                cpo.setDescricao(compativel.getCondicionanteGeralOutorga().getDescricao());
                save(cpo);

                // Texto gerado pra emissão da portaria rascunho - sem persistir condicionantes de portaria
                gerais+="        "+(indiceCriacaoCondicionanteGeral++)+".     "+compativel.getCondicionanteGeralOutorga().getDescricao()+"\n";
            }

            condicionantes+=gerais;
        }
        return condicionantes;
    }

    private void verificaSeExisteCondicionanteEDeleta(
            PortariaOutorga portariaOutorga, EnumSet<TipoCondicionante> tipo) {
        List<CondicionantePortariaOutorga> condicionantes = repository.getCondicionantesPortaria(portariaOutorga, tipo);
        Iterator<CondicionantePortariaOutorga> iterator = condicionantes.iterator();
        while (iterator.hasNext()) {
            CondicionantePortariaOutorga condicionantePortariaOutorga = (CondicionantePortariaOutorga) iterator.next();
            delete(condicionantePortariaOutorga);
        }

    }

    private void ordenaCondicionantesCompativeisComProcesso(
            List<TipoProcessoCondicionanteGeralOutorga> compativeisProcesso) {
        Collections.sort(compativeisProcesso, new Comparator<TipoProcessoCondicionanteGeralOutorga>() {
            @Override
            public int compare(TipoProcessoCondicionanteGeralOutorga o1,
                               TipoProcessoCondicionanteGeralOutorga o2) {
                Integer ordem1 = o1.getOrdem();
                Integer ordem2 = o2.getOrdem();
                if(ordem1 == null || ordem2 ==null){
                    return 0;
                }
                return ordem1.compareTo(ordem2);
            }
        });
    }

    private List<TipoProcessoCondicionanteGeralOutorga> buscaTodasCondicionantesCompativeisComProcesso(
            Outorga outorga) {
        List<TipoProcessoCondicionanteGeralOutorga> listaTodasGerais = repository.listaComTodasCondicionantesGerais(outorga);
        List<TipoProcessoCondicionanteGeralOutorga> compativeisProcesso = new ArrayList<TipoProcessoCondicionanteGeralOutorga>();
        for (TipoProcessoCondicionanteGeralOutorga tp : listaTodasGerais) {
            if(isCompativel(tp,outorga)){
                compativeisProcesso.add(tp);
            }
        }
        return compativeisProcesso;
    }

    private String textoCondicionante(List<CondicionantePortariaOutorga> condicionantesPortaria) {
        String especificas="";
        String gerais="";
        indiceCondicionanteGeral = 1;
        indiceCondicionanteEspecifica = 1;
        indiceParagrafo = 1;
        for (CondicionantePortariaOutorga cpo : condicionantesPortaria) {
            if (cpo.getTipoCondicionante()==TipoCondicionante.GERAL) {
                gerais+="        "+(indiceCondicionanteGeral++)+".     "+cpo.getDescricao()+"\n";
            } else {
                especificas+="        "+(indiceCondicionanteEspecifica++)+".     "+cpo.getDescricao()+"\n";
            }
        }
        String condicionantes = "§ "+(indiceParagrafo++)+" Condicionantes Gerais:\n";
        condicionantes+=gerais;
        if (!especificas.equals("")) {
            condicionantes += "§ "+(indiceParagrafo++)+" Condicionantes Específicas:\n";
            condicionantes+=especificas;
        }
        return condicionantes;
    }

    private boolean existeCondicionantes(PortariaOutorga portariaOutorga, List<CondicionantePortariaOutorga> condicionantesPortaria) {
        return portariaOutorga.isPersistent() && ehPortariaEmitida(portariaOutorga) && setDeCondicionantesNaoEstaVazia(condicionantesPortaria);
    }

    private boolean setDeCondicionantesNaoEstaVazia(
            List<CondicionantePortariaOutorga> condicionantesPortaria) {
        return condicionantesPortaria.size()>0;
    }

    private boolean ehPortariaEmitida(PortariaOutorga portariaOutorga) {
        return SituacaoPortariaOutorga.EMITIDA.equals(portariaOutorga.getSituacao());
    }

    private boolean isCompativel(TipoProcessoCondicionanteGeralOutorga tp,
                                 Outorga outorga) {
        List<ProcessoOutorgaDeclaracaoUso> podus = outorga
                .getOutorgaDeclaracoesUso();
        // Varre as declarações de uso pra verificar se casa com os tipos das condicionantes
        for (ProcessoOutorgaDeclaracaoUso podu : podus) {
            //Permite todos
            if (tp.getTipoPontoInterferencia() == null	&& tp.getTipoFinalidadeUso() == null) {
                return true;
            }
            // Casa TipoPonto
            else if (tp.getTipoPontoInterferencia() != null && tp.getTipoFinalidadeUso() == null) {
                if ( podu.getDeclaracaoUso().getTipoPontoInterferencia() == tp.getTipoPontoInterferencia()) {
                    return true;
                }
            }
            // Casa TipoPonto e TipoFinalidade
            else if (tp.getTipoPontoInterferencia() != null	&& tp.getTipoFinalidadeUso() != null) {
                if (podu.getDeclaracaoUso().getTipoFinalidadeUso() == tp.getTipoFinalidadeUso()
                        && podu.getDeclaracaoUso().getTipoPontoInterferencia() == tp.getTipoPontoInterferencia()) {
                    return true;
                }
            }
        }
        return false;
    }

    public void snapshotCondicionantesPortariaOutorga(PortariaOutorga portariaOutorgaRevogada, PortariaOutorga portariaOutorgaEmitida) {
        List<CondicionantePortariaOutorga> condicionantesPortariaOutorga = repository.getCondicionantesPortaria(portariaOutorgaRevogada, EnumSet.of(TipoCondicionante.GERAL,TipoCondicionante.ESPECIFICA));

        for (CondicionantePortariaOutorga condicionantePortariaOutorga : condicionantesPortariaOutorga) {
            CondicionantePortariaOutorga screenShotCondicionantePortariaOutorga = SerializationUtil.clone(condicionantePortariaOutorga);
            resetFieldsCondicionantesPortariaOutorga(condicionantePortariaOutorga, screenShotCondicionantePortariaOutorga, portariaOutorgaEmitida);

            save(screenShotCondicionantePortariaOutorga);
        }
    }

    private void resetFieldsCondicionantesPortariaOutorga(CondicionantePortariaOutorga base, CondicionantePortariaOutorga copy, PortariaOutorga portariaOutorga) {
        try {
            ObjectUtil.deepResetID(copy);
            PropertyUtils.setProperty(copy, "portariaOutorga", portariaOutorga);
        } catch (IllegalAccessException | InvocationTargetException | NoSuchMethodException  e) {
            throw new SGIErrorException("Ocorreu um erro ao redefinir o valor de um atributo da entidade.");
        } catch (Exception e) {
        }
    }
}
