
package br.com.nexen.florestal.webservice.sisla;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Java class for recuperarTemasRequestType complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="recuperarTemasRequestType">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;all>
 *         &lt;element name="idGrupo" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         &lt;element name="idSubGrupo" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *       &lt;/all>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "recuperarTemasRequestType", propOrder = {

})
public class RecuperarTemasRequestType {

    protected int idGrupo;
    protected int idSubGrupo;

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
     * Gets the value of the idSubGrupo property.
     * 
     */
    public int getIdSubGrupo() {
        return idSubGrupo;
    }

    /**
     * Sets the value of the idSubGrupo property.
     * 
     */
    public void setIdSubGrupo(int value) {
        this.idSubGrupo = value;
    }

}
