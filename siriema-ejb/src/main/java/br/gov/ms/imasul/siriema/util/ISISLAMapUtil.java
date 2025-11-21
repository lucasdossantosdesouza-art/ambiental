package br.gov.ms.imasul.siriema.util;

public interface ISISLAMapUtil<T> {

    byte[] loadMap(T t);

    byte[] getMap(T t);

    byte[] getLegenda(T t);

    String getServicoMapa(T t);
}
