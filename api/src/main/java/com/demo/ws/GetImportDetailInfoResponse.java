
package com.demo.ws;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>getImportDetailInfoResponse complex type的 Java 类。
 * 
 * <p>以下模式片段指定包含在此类中的预期内容。
 * 
 * <pre>
 * &lt;complexType name="getImportDetailInfoResponse"&gt;
 *   &lt;complexContent&gt;
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *       &lt;sequence&gt;
 *         &lt;element name="recordsImportInfo" type="{http://data.chdb.scb.kz}batchRecordsImportInfo" minOccurs="0"/&gt;
 *       &lt;/sequence&gt;
 *     &lt;/restriction&gt;
 *   &lt;/complexContent&gt;
 * &lt;/complexType&gt;
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "getImportDetailInfoResponse", propOrder = {
    "recordsImportInfo"
})
public class GetImportDetailInfoResponse {

    protected BatchRecordsImportInfo recordsImportInfo;

    /**
     * 获取recordsImportInfo属性的值。
     * 
     * @return
     *     possible object is
     *     {@link BatchRecordsImportInfo }
     *     
     */
    public BatchRecordsImportInfo getRecordsImportInfo() {
        return recordsImportInfo;
    }

    /**
     * 设置recordsImportInfo属性的值。
     * 
     * @param value
     *     allowed object is
     *     {@link BatchRecordsImportInfo }
     *     
     */
    public void setRecordsImportInfo(BatchRecordsImportInfo value) {
        this.recordsImportInfo = value;
    }

}
