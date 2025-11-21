
package br.com.nexen.florestal.webservice.sisla;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Java class for analiseTecnicaRequestType complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="analiseTecnicaRequestType">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;all>
 *         &lt;element name="idImoveis" type="{urn:ServicosSiriema}idItens"/>
 *         &lt;element name="idEmpreendimentos" type="{urn:ServicosSiriema}idItens"/>
 *         &lt;element name="idTemas" type="{urn:ServicosSiriema}idItens"/>
 *         &lt;element name="exibirPerimetroSemCor" type="{http://www.w3.org/2001/XMLSchema}boolean"/>
 *         &lt;element name="exibirLegenda" type="{http://www.w3.org/2001/XMLSchema}boolean"/>
 *         &lt;element name="imprimirCores" type="{http://www.w3.org/2001/XMLSchema}boolean"/>
 *         &lt;element name="corInicialR" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         &lt;element name="corInicialG" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         &lt;element name="corInicialB" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         &lt;element name="corFinalR" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         &lt;element name="corFinalG" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         &lt;element name="corFinalB" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *       &lt;/all>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "analiseTecnicaRequestType", propOrder = {

})
public class AnaliseTecnicaRequestType {

    @XmlElement(required = true)
    protected IdItens idImoveis;
    @XmlElement(required = true)
    protected IdItens idEmpreendimentos;
    @XmlElement(required = true)
    protected IdItens idTemas;
    protected boolean exibirPerimetroSemCor;
    protected boolean exibirLegenda;
    protected boolean imprimirCores;
    protected int corInicialR;
    protected int corInicialG;
    protected int corInicialB;
    protected int corFinalR;
    protected int corFinalG;
    protected int corFinalB;

    /**
     * Gets the value of the idImoveis property.
     * 
     * @return
     *     possible object is
     *     {@link IdItens }
     *     
     */
    public IdItens getIdImoveis() {
        return idImoveis;
    }

    /**
     * Sets the value of the idImoveis property.
     * 
     * @param value
     *     allowed object is
     *     {@link IdItens }
     *     
     */
    public void setIdImoveis(IdItens value) {
        this.idImoveis = value;
    }

    /**
     * Gets the value of the idEmpreendimentos property.
     * 
     * @return
     *     possible object is
     *     {@link IdItens }
     *     
     */
    public IdItens getIdEmpreendimentos() {
        return idEmpreendimentos;
    }

    /**
     * Sets the value of the idEmpreendimentos property.
     * 
     * @param value
     *     allowed object is
     *     {@link IdItens }
     *     
     */
    public void setIdEmpreendimentos(IdItens value) {
        this.idEmpreendimentos = value;
    }

    /**
     * Gets the value of the idTemas property.
     * 
     * @return
     *     possible object is
     *     {@link IdItens }
     *     
     */
    public IdItens getIdTemas() {
        return idTemas;
    }

    /**
     * Sets the value of the idTemas property.
     * 
     * @param value
     *     allowed object is
     *     {@link IdItens }
     *     
     */
    public void setIdTemas(IdItens value) {
        this.idTemas = value;
    }

    /**
     * Gets the value of the exibirPerimetroSemCor property.
     * 
     */
    public boolean isExibirPerimetroSemCor() {
        return exibirPerimetroSemCor;
    }

    /**
     * Sets the value of the exibirPerimetroSemCor property.
     * 
     */
    public void setExibirPerimetroSemCor(boolean value) {
        this.exibirPerimetroSemCor = value;
    }

    /**
     * Gets the value of the exibirLegenda property.
     * 
     */
    public boolean isExibirLegenda() {
        return exibirLegenda;
    }

    /**
     * Sets the value of the exibirLegenda property.
     * 
     */
    public void setExibirLegenda(boolean value) {
        this.exibirLegenda = value;
    }

    /**
     * Gets the value of the imprimirCores property.
     * 
     */
    public boolean isImprimirCores() {
        return imprimirCores;
    }

    /**
     * Sets the value of the imprimirCores property.
     * 
     */
    public void setImprimirCores(boolean value) {
        this.imprimirCores = value;
    }

    /**
     * Gets the value of the corInicialR property.
     * 
     */
    public int getCorInicialR() {
        return corInicialR;
    }

    /**
     * Sets the value of the corInicialR property.
     * 
     */
    public void setCorInicialR(int value) {
        this.corInicialR = value;
    }

    /**
     * Gets the value of the corInicialG property.
     * 
     */
    public int getCorInicialG() {
        return corInicialG;
    }

    /**
     * Sets the value of the corInicialG property.
     * 
     */
    public void setCorInicialG(int value) {
        this.corInicialG = value;
    }

    /**
     * Gets the value of the corInicialB property.
     * 
     */
    public int getCorInicialB() {
        return corInicialB;
    }

    /**
     * Sets the value of the corInicialB property.
     * 
     */
    public void setCorInicialB(int value) {
        this.corInicialB = value;
    }

    /**
     * Gets the value of the corFinalR property.
     * 
     */
    public int getCorFinalR() {
        return corFinalR;
    }

    /**
     * Sets the value of the corFinalR property.
     * 
     */
    public void setCorFinalR(int value) {
        this.corFinalR = value;
    }

    /**
     * Gets the value of the corFinalG property.
     * 
     */
    public int getCorFinalG() {
        return corFinalG;
    }

    /**
     * Sets the value of the corFinalG property.
     * 
     */
    public void setCorFinalG(int value) {
        this.corFinalG = value;
    }

    /**
     * Gets the value of the corFinalB property.
     * 
     */
    public int getCorFinalB() {
        return corFinalB;
    }

    /**
     * Sets the value of the corFinalB property.
     * 
     */
    public void setCorFinalB(int value) {
        this.corFinalB = value;
    }

}
