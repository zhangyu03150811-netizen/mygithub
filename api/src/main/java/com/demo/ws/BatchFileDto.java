
package com.demo.ws;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlSchemaType;
import javax.xml.bind.annotation.XmlType;
import javax.xml.datatype.XMLGregorianCalendar;


/**
 * <p>batchFileDto complex type的 Java 类。
 * 
 * <p>以下模式片段指定包含在此类中的预期内容。
 * 
 * <pre>
 * &lt;complexType name="batchFileDto"&gt;
 *   &lt;complexContent&gt;
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *       &lt;sequence&gt;
 *         &lt;element name="fileId" type="{http://www.w3.org/2001/XMLSchema}long" minOccurs="0"/&gt;
 *         &lt;element name="fileNumber" type="{http://www.w3.org/2001/XMLSchema}int" minOccurs="0"/&gt;
 *         &lt;element name="fileScheme" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="fileName" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="batchFile" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="uploadedTime" type="{http://www.w3.org/2001/XMLSchema}dateTime" minOccurs="0"/&gt;
 *         &lt;element name="startedTime" type="{http://www.w3.org/2001/XMLSchema}dateTime" minOccurs="0"/&gt;
 *         &lt;element name="batchUploadStatus" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="numberOfContracts" type="{http://www.w3.org/2001/XMLSchema}int" minOccurs="0"/&gt;
 *         &lt;element name="numberOfSubjects" type="{http://www.w3.org/2001/XMLSchema}int" minOccurs="0"/&gt;
 *         &lt;element name="updatedContracts" type="{http://www.w3.org/2001/XMLSchema}int" minOccurs="0"/&gt;
 *         &lt;element name="updatedSubjects" type="{http://www.w3.org/2001/XMLSchema}int" minOccurs="0"/&gt;
 *         &lt;element name="newContracts" type="{http://www.w3.org/2001/XMLSchema}int" minOccurs="0"/&gt;
 *         &lt;element name="newSubjects" type="{http://www.w3.org/2001/XMLSchema}int" minOccurs="0"/&gt;
 *         &lt;element name="mergedContracts" type="{http://www.w3.org/2001/XMLSchema}int" minOccurs="0"/&gt;
 *         &lt;element name="skippedContracts" type="{http://www.w3.org/2001/XMLSchema}int" minOccurs="0"/&gt;
 *         &lt;element name="skippedSubjects" type="{http://www.w3.org/2001/XMLSchema}int" minOccurs="0"/&gt;
 *         &lt;element name="mergedSubjects" type="{http://www.w3.org/2001/XMLSchema}int" minOccurs="0"/&gt;
 *         &lt;element name="numberOfErrors" type="{http://www.w3.org/2001/XMLSchema}int" minOccurs="0"/&gt;
 *         &lt;element name="batchPackage" type="{http://data.chdb.scb.kz}batchPackageDto" minOccurs="0"/&gt;
 *       &lt;/sequence&gt;
 *     &lt;/restriction&gt;
 *   &lt;/complexContent&gt;
 * &lt;/complexType&gt;
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "batchFileDto", propOrder = {
    "fileId",
    "fileNumber",
    "fileScheme",
    "fileName",
    "batchFile",
    "uploadedTime",
    "startedTime",
    "batchUploadStatus",
    "numberOfContracts",
    "numberOfSubjects",
    "updatedContracts",
    "updatedSubjects",
    "newContracts",
    "newSubjects",
    "mergedContracts",
    "skippedContracts",
    "skippedSubjects",
    "mergedSubjects",
    "numberOfErrors",
    "batchPackage"
})
public class BatchFileDto {

    protected Long fileId;
    protected Integer fileNumber;
    protected String fileScheme;
    protected String fileName;
    protected String batchFile;
    @XmlSchemaType(name = "dateTime")
    protected XMLGregorianCalendar uploadedTime;
    @XmlSchemaType(name = "dateTime")
    protected XMLGregorianCalendar startedTime;
    protected String batchUploadStatus;
    protected Integer numberOfContracts;
    protected Integer numberOfSubjects;
    protected Integer updatedContracts;
    protected Integer updatedSubjects;
    protected Integer newContracts;
    protected Integer newSubjects;
    protected Integer mergedContracts;
    protected Integer skippedContracts;
    protected Integer skippedSubjects;
    protected Integer mergedSubjects;
    protected Integer numberOfErrors;
    protected BatchPackageDto batchPackage;

    /**
     * 获取fileId属性的值。
     * 
     * @return
     *     possible object is
     *     {@link Long }
     *     
     */
    public Long getFileId() {
        return fileId;
    }

    /**
     * 设置fileId属性的值。
     * 
     * @param value
     *     allowed object is
     *     {@link Long }
     *     
     */
    public void setFileId(Long value) {
        this.fileId = value;
    }

    /**
     * 获取fileNumber属性的值。
     * 
     * @return
     *     possible object is
     *     {@link Integer }
     *     
     */
    public Integer getFileNumber() {
        return fileNumber;
    }

    /**
     * 设置fileNumber属性的值。
     * 
     * @param value
     *     allowed object is
     *     {@link Integer }
     *     
     */
    public void setFileNumber(Integer value) {
        this.fileNumber = value;
    }

    /**
     * 获取fileScheme属性的值。
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getFileScheme() {
        return fileScheme;
    }

    /**
     * 设置fileScheme属性的值。
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setFileScheme(String value) {
        this.fileScheme = value;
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
     * 获取batchFile属性的值。
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getBatchFile() {
        return batchFile;
    }

    /**
     * 设置batchFile属性的值。
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setBatchFile(String value) {
        this.batchFile = value;
    }

    /**
     * 获取uploadedTime属性的值。
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getUploadedTime() {
        return uploadedTime;
    }

    /**
     * 设置uploadedTime属性的值。
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setUploadedTime(XMLGregorianCalendar value) {
        this.uploadedTime = value;
    }

    /**
     * 获取startedTime属性的值。
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getStartedTime() {
        return startedTime;
    }

    /**
     * 设置startedTime属性的值。
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setStartedTime(XMLGregorianCalendar value) {
        this.startedTime = value;
    }

    /**
     * 获取batchUploadStatus属性的值。
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getBatchUploadStatus() {
        return batchUploadStatus;
    }

    /**
     * 设置batchUploadStatus属性的值。
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setBatchUploadStatus(String value) {
        this.batchUploadStatus = value;
    }

    /**
     * 获取numberOfContracts属性的值。
     * 
     * @return
     *     possible object is
     *     {@link Integer }
     *     
     */
    public Integer getNumberOfContracts() {
        return numberOfContracts;
    }

    /**
     * 设置numberOfContracts属性的值。
     * 
     * @param value
     *     allowed object is
     *     {@link Integer }
     *     
     */
    public void setNumberOfContracts(Integer value) {
        this.numberOfContracts = value;
    }

    /**
     * 获取numberOfSubjects属性的值。
     * 
     * @return
     *     possible object is
     *     {@link Integer }
     *     
     */
    public Integer getNumberOfSubjects() {
        return numberOfSubjects;
    }

    /**
     * 设置numberOfSubjects属性的值。
     * 
     * @param value
     *     allowed object is
     *     {@link Integer }
     *     
     */
    public void setNumberOfSubjects(Integer value) {
        this.numberOfSubjects = value;
    }

    /**
     * 获取updatedContracts属性的值。
     * 
     * @return
     *     possible object is
     *     {@link Integer }
     *     
     */
    public Integer getUpdatedContracts() {
        return updatedContracts;
    }

    /**
     * 设置updatedContracts属性的值。
     * 
     * @param value
     *     allowed object is
     *     {@link Integer }
     *     
     */
    public void setUpdatedContracts(Integer value) {
        this.updatedContracts = value;
    }

    /**
     * 获取updatedSubjects属性的值。
     * 
     * @return
     *     possible object is
     *     {@link Integer }
     *     
     */
    public Integer getUpdatedSubjects() {
        return updatedSubjects;
    }

    /**
     * 设置updatedSubjects属性的值。
     * 
     * @param value
     *     allowed object is
     *     {@link Integer }
     *     
     */
    public void setUpdatedSubjects(Integer value) {
        this.updatedSubjects = value;
    }

    /**
     * 获取newContracts属性的值。
     * 
     * @return
     *     possible object is
     *     {@link Integer }
     *     
     */
    public Integer getNewContracts() {
        return newContracts;
    }

    /**
     * 设置newContracts属性的值。
     * 
     * @param value
     *     allowed object is
     *     {@link Integer }
     *     
     */
    public void setNewContracts(Integer value) {
        this.newContracts = value;
    }

    /**
     * 获取newSubjects属性的值。
     * 
     * @return
     *     possible object is
     *     {@link Integer }
     *     
     */
    public Integer getNewSubjects() {
        return newSubjects;
    }

    /**
     * 设置newSubjects属性的值。
     * 
     * @param value
     *     allowed object is
     *     {@link Integer }
     *     
     */
    public void setNewSubjects(Integer value) {
        this.newSubjects = value;
    }

    /**
     * 获取mergedContracts属性的值。
     * 
     * @return
     *     possible object is
     *     {@link Integer }
     *     
     */
    public Integer getMergedContracts() {
        return mergedContracts;
    }

    /**
     * 设置mergedContracts属性的值。
     * 
     * @param value
     *     allowed object is
     *     {@link Integer }
     *     
     */
    public void setMergedContracts(Integer value) {
        this.mergedContracts = value;
    }

    /**
     * 获取skippedContracts属性的值。
     * 
     * @return
     *     possible object is
     *     {@link Integer }
     *     
     */
    public Integer getSkippedContracts() {
        return skippedContracts;
    }

    /**
     * 设置skippedContracts属性的值。
     * 
     * @param value
     *     allowed object is
     *     {@link Integer }
     *     
     */
    public void setSkippedContracts(Integer value) {
        this.skippedContracts = value;
    }

    /**
     * 获取skippedSubjects属性的值。
     * 
     * @return
     *     possible object is
     *     {@link Integer }
     *     
     */
    public Integer getSkippedSubjects() {
        return skippedSubjects;
    }

    /**
     * 设置skippedSubjects属性的值。
     * 
     * @param value
     *     allowed object is
     *     {@link Integer }
     *     
     */
    public void setSkippedSubjects(Integer value) {
        this.skippedSubjects = value;
    }

    /**
     * 获取mergedSubjects属性的值。
     * 
     * @return
     *     possible object is
     *     {@link Integer }
     *     
     */
    public Integer getMergedSubjects() {
        return mergedSubjects;
    }

    /**
     * 设置mergedSubjects属性的值。
     * 
     * @param value
     *     allowed object is
     *     {@link Integer }
     *     
     */
    public void setMergedSubjects(Integer value) {
        this.mergedSubjects = value;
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
     * 获取batchPackage属性的值。
     * 
     * @return
     *     possible object is
     *     {@link BatchPackageDto }
     *     
     */
    public BatchPackageDto getBatchPackage() {
        return batchPackage;
    }

    /**
     * 设置batchPackage属性的值。
     * 
     * @param value
     *     allowed object is
     *     {@link BatchPackageDto }
     *     
     */
    public void setBatchPackage(BatchPackageDto value) {
        this.batchPackage = value;
    }

}
