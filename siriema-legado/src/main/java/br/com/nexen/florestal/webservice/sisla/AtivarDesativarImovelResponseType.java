
package br.com.nexen.florestal.webservice.sisla;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Java class for ativarDesativarImovelResponseType complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="ativarDesativarImovelResponseType">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;all>
 *         &lt;element name="retorno" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *       &lt;/all>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "ativarDesativarImovelResponseType", propOrder = {

})
public class AtivarDesativarImovelResponseType {

    protected int retorno;

    /**
     * Gets the value of the retorno property.
     * 
     */
    public int getRetorno() {
        return retorno;
    }

    /**
     * Sets the value of the retorno property.
     * 
     */
    public void setRetorno(int value) {
        this.retorno = value;
    }

}
