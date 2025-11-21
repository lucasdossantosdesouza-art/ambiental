
package br.com.nexen.florestal.webservice.sisla;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Java class for inserirAIARequestType complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="inserirAIARequestType">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;all>
 *         &lt;element name="idAIA" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         &lt;element name="tipoAIA" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="ativo" type="{http://www.w3.org/2001/XMLSchema}boolean"/>
 *         &lt;element name="projecao" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         &lt;element name="shapeWkt" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *       &lt;/all>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "inserirAIARequestType", propOrder = {

})
public class InserirAIARequestType {

    protected int idAIA;
    @XmlElement(required = true)
    protected String tipoAIA;
    protected boolean ativo;
    protected int projecao;
    @XmlElement(required = true)
    protected String shapeWkt;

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

    /**
     * Gets the value of the projecao property.
     * 
     */
    public int getProjecao() {
        return projecao;
    }

    /**
     * Sets the value of the projecao property.
     * 
     */
    public void setProjecao(int value) {
        this.projecao = value;
    }

    /**
     * Gets the value of the shapeWkt property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getShapeWkt() {
        return shapeWkt;
    }

    /**
     * Sets the value of the shapeWkt property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setShapeWkt(String value) {
        this.shapeWkt = value;
    }

}
