
package com.demo.ws;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>ValidationFaultBean complex type的 Java 类。
 * 
 * <p>以下模式片段指定包含在此类中的预期内容。
 * 
 * <pre>
 * &lt;complexType name="ValidationFaultBean"&gt;
 *   &lt;complexContent&gt;
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *       &lt;sequence&gt;
 *         &lt;element name="constraintViolations" type="{http://data.chdb.scb.kz}constraintViolation" maxOccurs="unbounded" minOccurs="0"/&gt;
 *         &lt;element name="dto" type="{http://data.chdb.scb.kz}batchProvidedDto" minOccurs="0"/&gt;
 *       &lt;/sequence&gt;
 *     &lt;/restriction&gt;
 *   &lt;/complexContent&gt;
 * &lt;/complexType&gt;
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "ValidationFaultBean", propOrder = {
    "constraintViolations",
    "dto"
})
public class ValidationFaultBean {

    @XmlElement(nillable = true)
    protected List<ConstraintViolation> constraintViolations;
    protected BatchProvidedDto dto;

    /**
     * Gets the value of the constraintViolations property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the constraintViolations property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getConstraintViolations().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link ConstraintViolation }
     * 
     * 
     */
    public List<ConstraintViolation> getConstraintViolations() {
        if (constraintViolations == null) {
            constraintViolations = new ArrayList<ConstraintViolation>();
        }
        return this.constraintViolations;
    }

    /**
     * 获取dto属性的值。
     * 
     * @return
     *     possible object is
     *     {@link BatchProvidedDto }
     *     
     */
    public BatchProvidedDto getDto() {
        return dto;
    }

    /**
     * 设置dto属性的值。
     * 
     * @param value
     *     allowed object is
     *     {@link BatchProvidedDto }
     *     
     */
    public void setDto(BatchProvidedDto value) {
        this.dto = value;
    }

}
