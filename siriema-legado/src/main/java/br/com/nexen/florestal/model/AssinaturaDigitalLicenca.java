package br.com.nexen.florestal.model;


import br.com.nexen.xfweb.util.QueryUtil;
import org.apache.commons.collections.CollectionUtils;

import javax.persistence.*;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

import static javax.persistence.GenerationType.IDENTITY;

//@NamedQueries( {
//        @NamedQuery( name = "AssinaturaDigitalLicenca.licencaEstaAssinada",
//                query = "Select licenca From AssinaturaDigitalLicenca assinaturaLicenca, Licenca licenca" +
//                        " where assinaturaLicenca.licenca.id = licenca.id AND licenca.processo.id = :pkProcesso" ),
//} )

//@NamedNativeQueries({
//        @NamedNativeQuery(name = "AssinaturaDigitalLicenca.licencaEstaAssinadaNat", query =
//        "SELECT pkLicenca FROM f_licenca licenca" +
//            " JOIN f_AssinaturaDigitalLicenca assinaturaLicenca ON licenca.pkLicenca = assinaturaLicenca.licenca_id" +
//            " where licenca.fkprocesso = ? and" +
//            " licenca.situacao = 0")
//})
@Entity
@Table(name = "f_AssinaturaDigitalLicenca")
public class AssinaturaDigitalLicenca implements Serializable {

    @Id
    @GeneratedValue( strategy = IDENTITY )
    private Integer id;

    @ManyToOne(targetEntity = Licenca.class)
    @JoinColumn(name = "licenca_id")
    private Licenca licenca;

    @JoinColumn(name = "tipoEmpreendimento_id")
    @ManyToOne(targetEntity = TipoEmpreendimento.class)
    private TipoEmpreendimento tipoEmpreendimento;

    @Lob
    @Basic(fetch = FetchType.LAZY)
    private byte[] arquivoLicenca;

    public Licenca getLicenca() {
        return licenca;
    }

    public void setLicenca(Licenca licenca) {
        this.licenca = licenca;
    }

    public TipoEmpreendimento getTipoEmpreendimento() {
        return tipoEmpreendimento;
    }

    public void setTipoEmpreendimento(TipoEmpreendimento tipoEmpreendimento) {
        this.tipoEmpreendimento = tipoEmpreendimento;
    }

    public byte[] getArquivoLicenca() {
        return arquivoLicenca;
    }

    public void setArquivoLicenca(byte[] arquivoLicenca) {
        this.arquivoLicenca = arquivoLicenca;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        AssinaturaDigitalLicenca that = (AssinaturaDigitalLicenca) o;
        return Objects.equals(id, that.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public static boolean temLicencaAssinada(Integer pkProcesso) {
        Map<String, Object>  map = new HashMap<String, Object>();
        map.put( "pkProcesso", pkProcesso);


        return CollectionUtils.isNotEmpty(
                QueryUtil.getResultList(
                "Select licenca"+
                        " From AssinaturaDigitalLicenca assinaturaLicenca JOIN assinaturaLicenca.licenca licenca" +
                        " JOIN licenca.processo processo"+
                        " where processo.pkProcesso = :pkProcesso"
                        ,map));
    }


    public static boolean temLicencaAssinadaVisaoExterna(Integer pkProcesso) {
        Map<String, Object>  map = new HashMap<String, Object>();
        map.put( "pkProcesso", pkProcesso);


        return CollectionUtils.isNotEmpty(
                QueryUtil.getResultList(
                        "Select licenca"+
                                " From AssinaturaDigitalLicenca assinaturaLicenca JOIN assinaturaLicenca.licenca licenca" +
                                " JOIN licenca.processo processo"+
                                " JOIN processo.caminho caminho"+
                                " JOIN caminho.etapa etapa"+
                                " where processo.pkProcesso = :pkProcesso"+
                                " and etapa.nome IN ('Entrega', 'Concluído/Arquivo', 'Concluído/Digital', 'Publicação de Recebimento')"

                        ,map));
    }
}