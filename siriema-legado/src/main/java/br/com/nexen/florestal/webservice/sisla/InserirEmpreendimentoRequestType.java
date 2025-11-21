
package br.com.nexen.florestal.webservice.sisla;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;
import java.util.Map;


/**
 * <p>Java class for inserirEmpreendimentoRequestType complex type.
 *
 * <p>The following schema fragment specifies the expected content contained within this class.
 *
 * <pre>
 * &lt;complexType name="inserirEmpreendimentoRequestType">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;all>
 *         &lt;element name="idEmpreendimento" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         &lt;element name="tipo" type="{http://www.w3.org/2001/XMLSchema}string"/>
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
@XmlType(name = "inserirEmpreendimentoRequestType", propOrder = {

})
public class InserirEmpreendimentoRequestType {

    protected int idEmpreendimento;
    @XmlElement(required = true)
    protected String tipo;
    protected boolean ativo;
    protected int projecao;
    @XmlElement(required = true)
    protected String shapeWkt;
    private String naoValidar;
    private Integer idCar;
    protected boolean obrasLineares;

    /**
     * Gets the value of the idEmpreendimento property.
     *
     */
    public int getIdEmpreendimento() {
        return idEmpreendimento;
    }

    /**
     * Sets the value of the idEmpreendimento property.
     *
     */
    public void setIdEmpreendimento(int value) {
        this.idEmpreendimento = value;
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


    public String getNaoValidar() {
        return naoValidar;
    }

    public void setNaoValidar(String naoValidar) {
        this.naoValidar = naoValidar;
    }

    public Integer getIdCar() {
        return idCar;
    }

    public void setIdCar(Integer idCar) {
        this.idCar = idCar;
    }

    public boolean isObrasLineares() {
        return obrasLineares;
    }

    public void setObrasLineares(boolean obrasLineares) {
        this.obrasLineares = obrasLineares;
    }
}
