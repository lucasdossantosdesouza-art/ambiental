
package br.com.nexen.florestal.webservice.sisla;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Java class for recuperarAIARequestType complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="recuperarAIARequestType">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;all>
 *         &lt;element name="gid" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         &lt;element name="idAIA" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         &lt;element name="tipoAIA" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *       &lt;/all>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "recuperarAIARequestType", propOrder = {

})
public class RecuperarAIARequestType {

    protected int gid;
    protected int idAIA;
    @XmlElement(required = true)
    protected String tipoAIA;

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
     * Gets the value of the idAIA property.
     * 
     */
    public int getIdAIA() {
        return idAIA;
    }

    /**
     * Sets the value of the idAIA property.
     * 
     */
    public void setIdAIA(int value) {
        this.idAIA = value;
    }

    /**
     * Gets the value of the tipoAIA property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getTipoAIA() {
        return tipoAIA;
    }

    /**
     * Sets the value of the tipoAIA property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setTipoAIA(String value) {
        this.tipoAIA = value;
    }

}
