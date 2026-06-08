
package com.demo.ws;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>getImportInfoWithComplexParams complex type的 Java 类。
 * 
 * <p>以下模式片段指定包含在此类中的预期内容。
 * 
 * <pre>
 * &lt;complexType name="getImportInfoWithComplexParams"&gt;
 *   &lt;complexContent&gt;
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *       &lt;sequence&gt;
 *         &lt;element name="params" type="{http://data.chdb.scb.kz}batchComplexParams" minOccurs="0"/&gt;
 *       &lt;/sequence&gt;
 *     &lt;/restriction&gt;
 *   &lt;/complexContent&gt;
 * &lt;/complexType&gt;
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "getImportInfoWithComplexParams", propOrder = {
    "params"
})
public class GetImportInfoWithComplexParams {

    protected BatchComplexParams params;

    /**
     * 获取params属性的值。
     * 
     * @return
     *     possible object is
     *     {@link BatchComplexParams }
     *     
     */
    public BatchComplexParams getParams() {
        return params;
    }

    /**
     * 设置params属性的值。
     * 
     * @param value
     *     allowed object is
     *     {@link BatchComplexParams }
     *     
     */
    public void setParams(BatchComplexParams value) {
        this.params = value;
    }

}
