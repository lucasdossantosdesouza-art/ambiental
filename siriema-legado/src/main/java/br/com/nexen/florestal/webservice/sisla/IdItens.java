
package br.com.nexen.florestal.webservice.sisla;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Java class for idItens complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="idItens">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;all>
 *         &lt;element name="idItem" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *       &lt;/all>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "idItens", propOrder = {

})
public class IdItens {

    protected int idItem;

    /**
     * Gets the value of the idItem property.
     * 
     */
    public int getIdItem() {
        return idItem;
    }

    /**
     * Sets the value of the idItem property.
     * 
     */
    public void setIdItem(int value) {
        this.idItem = value;
    }

}
