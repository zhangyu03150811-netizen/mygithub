
package com.demo.ws;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>batchImportStatisticResult complex type的 Java 类。
 * 
 * <p>以下模式片段指定包含在此类中的预期内容。
 * 
 * <pre>
 * &lt;complexType name="batchImportStatisticResult"&gt;
 *   &lt;complexContent&gt;
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *       &lt;sequence&gt;
 *         &lt;element name="averageImportTimeMillis" type="{http://www.w3.org/2001/XMLSchema}double"/&gt;
 *       &lt;/sequence&gt;
 *     &lt;/restriction&gt;
 *   &lt;/complexContent&gt;
 * &lt;/complexType&gt;
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "batchImportStatisticResult", propOrder = {
    "averageImportTimeMillis"
})
public class BatchImportStatisticResult {

    protected double averageImportTimeMillis;

    /**
     * 获取averageImportTimeMillis属性的值。
     * 
     */
    public double getAverageImportTimeMillis() {
        return averageImportTimeMillis;
    }

    /**
     * 设置averageImportTimeMillis属性的值。
     * 
     */
    public void setAverageImportTimeMillis(double value) {
        this.averageImportTimeMillis = value;
    }

}
