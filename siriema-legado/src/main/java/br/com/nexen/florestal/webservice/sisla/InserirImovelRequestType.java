
package br.com.nexen.florestal.webservice.sisla;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Java class for inserirImovelRequestType complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="inserirImovelRequestType">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;all>
 *         &lt;element name="idImovel" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         &lt;element name="tipoImovel" type="{http://www.w3.org/2001/XMLSchema}string"/>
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
@XmlType(name = "inserirImovelRequestType", propOrder = {

})
public class InserirImovelRequestType {

    protected int idImovel;
    @XmlElement(required = true)
    protected String tipoImovel;
    protected boolean ativo;
    protected int projecao;
    @XmlElement(required = true)
    protected String shapeWkt;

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
