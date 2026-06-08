
package com.demo.ws;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlSeeAlso;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>versionedDto complex type的 Java 类。
 * 
 * <p>以下模式片段指定包含在此类中的预期内容。
 * 
 * <pre>
 * &lt;complexType name="versionedDto"&gt;
 *   &lt;complexContent&gt;
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *       &lt;sequence&gt;
 *         &lt;element name="optimisticLockVersion" type="{http://www.w3.org/2001/XMLSchema}int"/&gt;
 *       &lt;/sequence&gt;
 *     &lt;/restriction&gt;
 *   &lt;/complexContent&gt;
 * &lt;/complexType&gt;
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "versionedDto", propOrder = {
    "optimisticLockVersion"
})
@XmlSeeAlso({
    DataSourceDto.class,
    SaveResult.class
})
public abstract class VersionedDto {

    protected int optimisticLockVersion;

    /**
     * 获取optimisticLockVersion属性的值。
     * 
     */
    public int getOptimisticLockVersion() {
        return optimisticLockVersion;
    }

    /**
     * 设置optimisticLockVersion属性的值。
     * 
     */
    public void setOptimisticLockVersion(int value) {
        this.optimisticLockVersion = value;
    }

}
