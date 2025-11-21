
package br.com.nexen.florestal.webservice.sisla;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Java class for validarShapefileRequestType complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="validarShapefileRequestType">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;all>
 *         &lt;element name="shapeWkt" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="projecao" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         &lt;element name="login" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="senha" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *       &lt;/all>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "validarShapefileRequestType", propOrder = {

})
public class ValidarShapefileRequestType {

    @XmlElement(required = true)
    protected String shapeWkt;
    protected int projecao;
    @XmlElement(required = true)
    protected String login;
    @XmlElement(required = true)
    protected String senha;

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
     * Gets the value of the login property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getLogin() {
        return login;
    }

    /**
     * Sets the value of the login property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setLogin(String value) {
        this.login = value;
    }

    /**
     * Gets the value of the senha property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getSenha() {
        return senha;
    }

    /**
     * Sets the value of the senha property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setSenha(String value) {
        this.senha = value;
    }

}
