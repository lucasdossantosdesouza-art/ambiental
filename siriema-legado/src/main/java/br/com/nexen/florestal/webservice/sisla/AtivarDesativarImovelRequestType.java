
package br.com.nexen.florestal.webservice.sisla;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Java class for ativarDesativarImovelRequestType complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="ativarDesativarImovelRequestType">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;all>
 *         &lt;element name="gid" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         &lt;element name="idImovel" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         &lt;element name="tipoImovel" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="ativo" type="{http://www.w3.org/2001/XMLSchema}boolean"/>
 *       &lt;/all>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "ativarDesativarImovelRequestType", propOrder = {

})
public class AtivarDesativarImovelRequestType {

    protected int gid;
    protected int idImovel;
    @XmlElement(required = true)
    protected String tipoImovel;
    protected boolean ativo;

    /**
     * Gets the value of the gid property.
     * 
     */
    public int getGid() {
        return gid;
    }

    /**
     * Sets the value of the gid property.
     * 
     */
    public void setGid(int value) {
        this.gid = value;
    }

    /**
     * Gets the value of the idImovel property.
     * 
     */
    public int getIdImovel() {
        return idImovel;
    }

    /**
     * Sets the value of the idImovel property.
     * 
     */
    public void setIdImovel(int value) {
        this.idImovel = value;
    }

    /**
     * Gets the value of the tipoImovel property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getTipoImovel() {
        return tipoImovel;
    }

    /**
     * Sets the value of the tipoImovel property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setTipoImovel(String value) {
        this.tipoImovel = value;
    }

    /**
     * Gets the value of the ativo property.
     * 
     */
    public boolean isAtivo() {
        return ativo;
    }

    /**
     * Sets the value of the ativo property.
     * 
     */
    public void setAtivo(boolean value) {
        this.ativo = value;
    }

}
