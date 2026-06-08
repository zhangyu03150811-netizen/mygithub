
package com.demo.ws;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlSchemaType;
import javax.xml.bind.annotation.XmlType;
import javax.xml.datatype.XMLGregorianCalendar;


/**
 * <p>batchComplexParams complex type的 Java 类。
 * 
 * <p>以下模式片段指定包含在此类中的预期内容。
 * 
 * <pre>
 * &lt;complexType name="batchComplexParams"&gt;
 *   &lt;complexContent&gt;
 *     &lt;extension base="{http://data.chdb.scb.kz}paginationSupportSearchParam"&gt;
 *       &lt;sequence&gt;
 *         &lt;element name="fromPackageId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/&gt;
 *         &lt;element name="toPackageId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/&gt;
 *         &lt;element name="fromPackageAddTime" type="{http://www.w3.org/2001/XMLSchema}dateTime" minOccurs="0"/&gt;
 *         &lt;element name="toPackageAddTime" type="{http://www.w3.org/2001/XMLSchema}dateTime" minOccurs="0"/&gt;
 *         &lt;element name="fromFileStartProcessingTime" type="{http://www.w3.org/2001/XMLSchema}dateTime" minOccurs="0"/&gt;
 *         &lt;element name="toFileStartProcessingTime" type="{http://www.w3.org/2001/XMLSchema}dateTime" minOccurs="0"/&gt;
 *         &lt;element name="fromFileFinishProcessingTime" type="{http://www.w3.org/2001/XMLSchema}dateTime" minOccurs="0"/&gt;
 *         &lt;element name="toFileFinishProcessingTime" type="{http://www.w3.org/2001/XMLSchema}dateTime" minOccurs="0"/&gt;
 *         &lt;element name="creditorId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/&gt;
 *         &lt;element name="fileStatus" type="{http://www.w3.org/2001/XMLSchema}int" minOccurs="0"/&gt;
 *         &lt;element name="employeeId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/&gt;
 *         &lt;element name="fileName" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="fileType" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="numberOfErrors" type="{http://www.w3.org/2001/XMLSchema}int" minOccurs="0"/&gt;
 *         &lt;element name="numberOfErrorsArgs" type="{http://www.w3.org/2001/XMLSchema}int" minOccurs="0"/&gt;
 *         &lt;element name="language" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *       &lt;/sequence&gt;
 *     &lt;/extension&gt;
 *   &lt;/complexContent&gt;
 * &lt;/complexType&gt;
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "batchComplexParams", propOrder = {
    "fromPackageId",
    "toPackageId",
    "fromPackageAddTime",
    "toPackageAddTime",
    "fromFileStartProcessingTime",
    "toFileStartProcessingTime",
    "fromFileFinishProcessingTime",
    "toFileFinishProcessingTime",
    "creditorId",
    "fileStatus",
    "employeeId",
    "fileName",
    "fileType",
    "numberOfErrors",
    "numberOfErrorsArgs",
    "language"
})
public class BatchComplexParams
    extends PaginationSupportSearchParam
{

    protected Long fromPackageId;
    protected Long toPackageId;
    @XmlSchemaType(name = "dateTime")
    protected XMLGregorianCalendar fromPackageAddTime;
    @XmlSchemaType(name = "dateTime")
    protected XMLGregorianCalendar toPackageAddTime;
    @XmlSchemaType(name = "dateTime")
    protected XMLGregorianCalendar fromFileStartProcessingTime;
    @XmlSchemaType(name = "dateTime")
    protected XMLGregorianCalendar toFileStartProcessingTime;
    @XmlSchemaType(name = "dateTime")
    protected XMLGregorianCalendar fromFileFinishProcessingTime;
    @XmlSchemaType(name = "dateTime")
    protected XMLGregorianCalendar toFileFinishProcessingTime;
    protected Long creditorId;
    protected Integer fileStatus;
    protected Long employeeId;
    protected String fileName;
    protected String fileType;
    protected Integer numberOfErrors;
    protected Integer numberOfErrorsArgs;
    protected String language;

    /**
     * 获取fromPackageId属性的值。
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getFromPackageId() {
        return fromPackageId;
    }

    /**
     * 设置fromPackageId属性的值。
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setFromPackageId(Long value) {
        this.fromPackageId = value;
    }

    /**
     * 获取toPackageId属性的值。
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getToPackageId() {
        return toPackageId;
    }

    /**
     * 设置toPackageId属性的值。
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setToPackageId(Long value) {
        this.toPackageId = value;
    }

    /**
     * 获取fromPackageAddTime属性的值。
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getFromPackageAddTime() {
        return fromPackageAddTime;
    }

    /**
     * 设置fromPackageAddTime属性的值。
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setFromPackageAddTime(XMLGregorianCalendar value) {
        this.fromPackageAddTime = value;
    }

    /**
     * 获取toPackageAddTime属性的值。
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getToPackageAddTime() {
        return toPackageAddTime;
    }

    /**
     * 设置toPackageAddTime属性的值。
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setToPackageAddTime(XMLGregorianCalendar value) {
        this.toPackageAddTime = value;
    }

    /**
     * 获取fromFileStartProcessingTime属性的值。
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getFromFileStartProcessingTime() {
        return fromFileStartProcessingTime;
    }

    /**
     * 设置fromFileStartProcessingTime属性的值。
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setFromFileStartProcessingTime(XMLGregorianCalendar value) {
        this.fromFileStartProcessingTime = value;
    }

    /**
     * 获取toFileStartProcessingTime属性的值。
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getToFileStartProcessingTime() {
        return toFileStartProcessingTime;
    }

    /**
     * 设置toFileStartProcessingTime属性的值。
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setToFileStartProcessingTime(XMLGregorianCalendar value) {
        this.toFileStartProcessingTime = value;
    }

    /**
     * 获取fromFileFinishProcessingTime属性的值。
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getFromFileFinishProcessingTime() {
        return fromFileFinishProcessingTime;
    }

    /**
     * 设置fromFileFinishProcessingTime属性的值。
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setFromFileFinishProcessingTime(XMLGregorianCalendar value) {
        this.fromFileFinishProcessingTime = value;
    }

    /**
     * 获取toFileFinishProcessingTime属性的值。
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getToFileFinishProcessingTime() {
        return toFileFinishProcessingTime;
    }

    /**
     * 设置toFileFinishProcessingTime属性的值。
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setToFileFinishProcessingTime(XMLGregorianCalendar value) {
        this.toFileFinishProcessingTime = value;
    }

    /**
     * 获取creditorId属性的值。
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getCreditorId() {
        return creditorId;
    }

    /**
     * 设置creditorId属性的值。
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setCreditorId(Long value) {
        this.creditorId = value;
    }

    /**
     * 获取fileStatus属性的值。
     * 
     * @return
     *     possible object is
     *     {@link Integer }
     *     
     */
    public Integer getFileStatus() {
        return fileStatus;
    }

    /**
     * 设置fileStatus属性的值。
     * 
     * @param value
     *     allowed object is
     *     {@link Integer }
     *     
     */
    public void setFileStatus(Integer value) {
        this.fileStatus = value;
    }

    /**
     * 获取employeeId属性的值。
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getEmployeeId() {
        return employeeId;
    }

    /**
     * 设置employeeId属性的值。
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setEmployeeId(Long value) {
        this.employeeId = value;
    }

    /**
     * 获取fileName属性的值。
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getFileName() {
        return fileName;
    }

    /**
     * 设置fileName属性的值。
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setFileName(String value) {
        this.fileName = value;
    }

    /**
     * 获取fileType属性的值。
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getFileType() {
        return fileType;
    }

    /**
     * 设置fileType属性的值。
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setFileType(String value) {
        this.fileType = value;
    }

    /**
     * 获取numberOfErrors属性的值。
     * 
     * @return
     *     possible object is
     *     {@link Integer }
     *     
     */
    public Integer getNumberOfErrors() {
        return numberOfErrors;
    }

    /**
     * 设置numberOfErrors属性的值。
     * 
     * @param value
     *     allowed object is
     *     {@link Integer }
     *     
     */
    public void setNumberOfErrors(Integer value) {
        this.numberOfErrors = value;
    }

    /**
     * 获取numberOfErrorsArgs属性的值。
     * 
     * @return
     *     possible object is
     *     {@link Integer }
     *     
     */
    public Integer getNumberOfErrorsArgs() {
        return numberOfErrorsArgs;
    }

    /**
     * 设置numberOfErrorsArgs属性的值。
     * 
     * @param value
     *     allowed object is
     *     {@link Integer }
     *     
     */
    public void setNumberOfErrorsArgs(Integer value) {
        this.numberOfErrorsArgs = value;
    }

    /**
     * 获取language属性的值。
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getLanguage() {
        return language;
    }

    /**
     * 设置language属性的值。
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setLanguage(String value) {
        this.language = value;
    }

}
