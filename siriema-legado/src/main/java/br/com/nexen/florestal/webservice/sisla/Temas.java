
package br.com.nexen.florestal.webservice.sisla;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Java class for Temas complex type.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * 
 * <pre>
 * &lt;complexType name="Temas">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;all>
 *         &lt;element name="nome_tema" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="id_tema" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="id_grupo" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="id_subgrupo" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="perfil" type="{http://www.w3.org/2001/XMLSchema}string"/>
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
@XmlType(name = "Temas", propOrder = {

})
public class Temas {

    @XmlElement(name = "nome_tema", required = true)
    protected String nomeTema;
    @XmlElement(name = "id_tema", required = true)
    protected String idTema;
    @XmlElement(name = "id_grupo", required = true)
    protected String idGrupo;
    @XmlElement(name = "id_subgrupo", required = true)
    protected String idSubgrupo;
    @XmlElement(required = true)
    protected String perfil;
    @XmlElement(required = true)
    protected String tipo;

    /**
     * Gets the value of the nomeTema property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getNomeTema() {
        return nomeTema;
    }

    /**
     * Sets the value of the nomeTema property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setNomeTema(String value) {
        this.nomeTema = value;
    }

    /**
     * Gets the value of the idTema property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getIdTema() {
        return idTema;
    }

    /**
     * Sets the value of the idTema property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setIdTema(String value) {
        this.idTema = value;
    }

    /**
     * Gets the value of the idGrupo property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getIdGrupo() {
        return idGrupo;
    }

    /**
     * Sets the value of the idGrupo property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setIdGrupo(String value) {
        this.idGrupo = value;
    }

    /**
     * Gets the value of the idSubgrupo property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getIdSubgrupo() {
        return idSubgrupo;
    }

    /**
     * Sets the value of the idSubgrupo property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setIdSubgrupo(String value) {
        this.idSubgrupo = value;
    }

    /**
     * Gets the value of the perfil property.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPerfil() {
        return perfil;
    }

    /**
     * Sets the value of the perfil property.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPerfil(String value) {
        this.perfil = value;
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
