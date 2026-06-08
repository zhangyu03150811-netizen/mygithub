
package com.demo.ws;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>batchProvidedDto complex type的 Java 类。
 * 
 * <p>以下模式片段指定包含在此类中的预期内容。
 * 
 * <pre>
 * &lt;complexType name="batchProvidedDto"&gt;
 *   &lt;complexContent&gt;
 *     &lt;extension base="{http://data.chdb.scb.kz}dataSourceDto"&gt;
 *       &lt;sequence&gt;
 *         &lt;element name="batchId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/&gt;
 *         &lt;element name="batchRecordId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/&gt;
 *       &lt;/sequence&gt;
 *     &lt;/extension&gt;
 *   &lt;/complexContent&gt;
 * &lt;/complexType&gt;
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "batchProvidedDto", propOrder = {
    "batchId",
    "batchRecordId"
})
public abstract class BatchProvidedDto
    extends DataSourceDto
{

    protected Long batchId;
    protected Long batchRecordId;

    /**
     * 获取batchId属性的值。
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getBatchId() {
        return batchId;
    }

    /**
     * 设置batchId属性的值。
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setBatchId(Long value) {
        this.batchId = value;
    }

    /**
     * 获取batchRecordId属性的值。
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getBatchRecordId() {
        return batchRecordId;
    }

    /**
     * 设置batchRecordId属性的值。
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setBatchRecordId(Long value) {
        this.batchRecordId = value;
    }

}
