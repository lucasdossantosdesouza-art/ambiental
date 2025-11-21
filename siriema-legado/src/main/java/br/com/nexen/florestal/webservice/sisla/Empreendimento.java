
package br.com.nexen.florestal.webservice.sisla;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Java class for Empreendimento complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="Empreendimento">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;all>
 *         &lt;element name="gid" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         &lt;element name="id_imovel" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         &lt;element name="polwkt" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="linwkt" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="ptowkt" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="ativo" type="{http://www.w3.org/2001/XMLSchema}boolean"/>
 *         &lt;element name="tipo" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *       &lt;/all>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "Empreendimento", propOrder = {

})
public class Empreendimento {

    protected int gid;
    @XmlElement(name = "id_imovel")
    protected int idImovel;
    @XmlElement(required = true)
    protected String polwkt;
    @XmlElement(required = true)
    protected String linwkt;
    @XmlElement(required = true)
    protected String ptowkt;
    protected boolean ativo;
    @XmlElement(required = true)
    protected String tipo;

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
     * Gets the value of the polwkt property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPolwkt() {
        return polwkt;
    }

    /**
     * Sets the value of the polwkt property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPolwkt(String value) {
        this.polwkt = value;
    }

    /**
     * Gets the value of the linwkt property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getLinwkt() {
        return linwkt;
    }

    /**
     * Sets the value of the linwkt property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setLinwkt(String value) {
        this.linwkt = value;
    }

    /**
     * Gets the value of the ptowkt property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPtowkt() {
        return ptowkt;
    }

    /**
     * Sets the value of the ptowkt property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPtowkt(String value) {
        this.ptowkt = value;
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
     * Gets the value of the tipo property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getTipo() {
        return tipo;
    }

    /**
     * Sets the value of the tipo property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setTipo(String value) {
        this.tipo = value;
    }

}
