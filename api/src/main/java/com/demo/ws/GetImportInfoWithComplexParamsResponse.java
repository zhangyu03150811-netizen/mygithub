
package com.demo.ws;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>getImportInfoWithComplexParamsResponse complex type的 Java 类。
 * 
 * <p>以下模式片段指定包含在此类中的预期内容。
 * 
 * <pre>
 * &lt;complexType name="getImportInfoWithComplexParamsResponse"&gt;
 *   &lt;complexContent&gt;
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *       &lt;sequence&gt;
 *         &lt;element name="filesImportInfo" type="{http://data.chdb.scb.kz}batchFilesImportInfo" minOccurs="0"/&gt;
 *       &lt;/sequence&gt;
 *     &lt;/restriction&gt;
 *   &lt;/complexContent&gt;
 * &lt;/complexType&gt;
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "getImportInfoWithComplexParamsResponse", propOrder = {
    "filesImportInfo"
})
public class GetImportInfoWithComplexParamsResponse {

    protected BatchFilesImportInfo filesImportInfo;

    /**
     * 获取filesImportInfo属性的值。
     * 
     * @return
     *     possible object is
     *     {@link BatchFilesImportInfo }
     *     
     */
    public BatchFilesImportInfo getFilesImportInfo() {
        return filesImportInfo;
    }

    /**
     * 设置filesImportInfo属性的值。
     * 
     * @param value
     *     allowed object is
     *     {@link BatchFilesImportInfo }
     *     
     */
    public void setFilesImportInfo(BatchFilesImportInfo value) {
        this.filesImportInfo = value;
    }

}
