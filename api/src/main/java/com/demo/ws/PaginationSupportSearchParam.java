
package com.demo.ws;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlSeeAlso;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>paginationSupportSearchParam complex type的 Java 类。
 * 
 * <p>以下模式片段指定包含在此类中的预期内容。
 * 
 * <pre>
 * &lt;complexType name="paginationSupportSearchParam"&gt;
 *   &lt;complexContent&gt;
 *     &lt;extension base="{http://data.chdb.scb.kz}excelFilterObject"&gt;
 *       &lt;sequence&gt;
 *         &lt;element name="paginationSupportDto" type="{http://data.chdb.scb.kz}paginationSupportDto" minOccurs="0"/&gt;
 *       &lt;/sequence&gt;
 *     &lt;/extension&gt;
 *   &lt;/complexContent&gt;
 * &lt;/complexType&gt;
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "paginationSupportSearchParam", propOrder = {
    "paginationSupportDto"
})
@XmlSeeAlso({
    BatchComplexParams.class,
    BatchFileParams.class,
    BatchPackageParams.class
})
public abstract class PaginationSupportSearchParam
    extends ExcelFilterObject
{

    protected PaginationSupportDto paginationSupportDto;

    /**
     * 获取paginationSupportDto属性的值。
     * 
     * @return
     *     possible object is
     *     {@link PaginationSupportDto }
     *     
     */
    public PaginationSupportDto getPaginationSupportDto() {
        return paginationSupportDto;
    }

    /**
     * 设置paginationSupportDto属性的值。
     * 
     * @param value
     *     allowed object is
     *     {@link PaginationSupportDto }
     *     
     */
    public void setPaginationSupportDto(PaginationSupportDto value) {
        this.paginationSupportDto = value;
    }

}
