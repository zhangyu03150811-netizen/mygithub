
package com.demo.ws;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>batchFilesImportInfo complex type的 Java 类。
 * 
 * <p>以下模式片段指定包含在此类中的预期内容。
 * 
 * <pre>
 * &lt;complexType name="batchFilesImportInfo"&gt;
 *   &lt;complexContent&gt;
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *       &lt;sequence&gt;
 *         &lt;element name="batchFileDtoList" type="{http://data.chdb.scb.kz}batchFileDto" maxOccurs="unbounded" minOccurs="0"/&gt;
 *         &lt;element name="count" type="{http://www.w3.org/2001/XMLSchema}long"/&gt;
 *       &lt;/sequence&gt;
 *     &lt;/restriction&gt;
 *   &lt;/complexContent&gt;
 * &lt;/complexType&gt;
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "batchFilesImportInfo", propOrder = {
    "batchFileDtoList",
    "count"
})
public class BatchFilesImportInfo {

    @XmlElement(nillable = true)
    protected List<BatchFileDto> batchFileDtoList;
    protected long count;

    /**
     * Gets the value of the batchFileDtoList property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the batchFileDtoList property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getBatchFileDtoList().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link BatchFileDto }
     * 
     * 
     */
    public List<BatchFileDto> getBatchFileDtoList() {
        if (batchFileDtoList == null) {
            batchFileDtoList = new ArrayList<BatchFileDto>();
        }
        return this.batchFileDtoList;
    }

    /**
     * 获取count属性的值。
     * 
     */
    public long getCount() {
        return count;
    }

    /**
     * 设置count属性的值。
     * 
     */
    public void setCount(long value) {
        this.count = value;
    }

}
