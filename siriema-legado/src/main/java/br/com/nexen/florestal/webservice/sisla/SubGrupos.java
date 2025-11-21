
package br.com.nexen.florestal.webservice.sisla;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Java class for SubGrupos complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="SubGrupos">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;all>
 *         &lt;element name="id_grupo" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         &lt;element name="id_subgrupo" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         &lt;element name="nome_subgrupo" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="perfil" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *       &lt;/all>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "SubGrupos", propOrder = {

})
public class SubGrupos {

    @XmlElement(name = "id_grupo")
    protected int idGrupo;
    @XmlElement(name = "id_subgrupo")
    protected int idSubgrupo;
    @XmlElement(name = "nome_subgrupo", required = true)
    protected String nomeSubgrupo;
    @XmlElement(required = true)
    protected String perfil;

    /**
     * Gets the value of the idGrupo property.
     * 
     */
    public int getIdGrupo() {
        return idGrupo;
    }

    /**
     * Sets the value of the idGrupo property.
     * 
     */
    public void setIdGrupo(int value) {
        this.idGrupo = value;
    }

    /**
     * Gets the value of the idSubgrupo property.
     * 
     */
    public int getIdSubgrupo() {
        return idSubgrupo;
    }

    /**
     * Sets the value of the idSubgrupo property.
     * 
     */
    public void setIdSubgrupo(int value) {
        this.idSubgrupo = value;
    }

    /**
     * Gets the value of the nomeSubgrupo property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getNomeSubgrupo() {
        return nomeSubgrupo;
    }

    /**
     * Sets the value of the nomeSubgrupo property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setNomeSubgrupo(String value) {
        this.nomeSubgrupo = value;
    }

    /**
     * Gets the value of the perfil property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPerfil() {
        return perfil;
    }

    /**
     * Sets the value of the perfil property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPerfil(String value) {
        this.perfil = value;
    }

}
