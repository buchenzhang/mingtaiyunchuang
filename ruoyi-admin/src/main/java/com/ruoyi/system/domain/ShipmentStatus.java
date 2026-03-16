package com.ruoyi.system.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 生产看板对象 shipment_status
 *
 * @author ruoyi
 * @date 2025-04-20
 */
public class ShipmentStatus extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** id */
    private Long id;

    /** 订单号 */
    @Excel(name = "订单号")
    private Long shipmentId;

    /** 客户编码 */
    @Excel(name = "客户编码")
    private String customerCode;

    /** 产品名称 */
    @Excel(name = "产品名称")
    private String productName;

    /** 订单数量 */
    @Excel(name = "订单数量")
    private String totalNumber;

    /** 料况 */
    @Excel(name = "料况")
    private String materialStatus;

    /** SMT */
    @Excel(name = "SMT")
    private String smt;

    /** DIP */
    @Excel(name = "DIP")
    private String dip;

    /** 后段 */
    @Excel(name = "后段")
    private String last;
    /**
     * 资料状态
     */
    @Excel(name = "资料状态")
    private String fileStatus;

    public String getFileStatus() {
        return fileStatus;
    }

    public void setFileStatus(String fileStatus) {
        this.fileStatus = fileStatus;
    }

    public void setId(Long id)
    {
        this.id = id;
    }

    public Long getId()
    {
        return id;
    }

    public void setShipmentId(Long shipmentId)
    {
        this.shipmentId = shipmentId;
    }

    public Long getShipmentId()
    {
        return shipmentId;
    }

    public void setCustomerCode(String customerCode)
    {
        this.customerCode = customerCode;
    }

    public String getCustomerCode()
    {
        return customerCode;
    }

    public void setProductName(String productName)
    {
        this.productName = productName;
    }

    public String getProductName()
    {
        return productName;
    }

    public void setTotalNumber(String totalNumber)
    {
        this.totalNumber = totalNumber;
    }

    public String getTotalNumber()
    {
        return totalNumber;
    }

    public void setMaterialStatus(String materialStatus)
    {
        this.materialStatus = materialStatus;
    }

    public String getMaterialStatus()
    {
        return materialStatus;
    }

    public void setSmt(String smt)
    {
        this.smt = smt;
    }

    public String getSmt()
    {
        return smt;
    }

    public void setDip(String dip)
    {
        this.dip = dip;
    }

    public String getDip()
    {
        return dip;
    }

    public void setLast(String last)
    {
        this.last = last;
    }

    public String getLast()
    {
        return last;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("shipmentId", getShipmentId())
            .append("customerCode", getCustomerCode())
            .append("productName", getProductName())
            .append("totalNumber", getTotalNumber())
            .append("materialStatus", getMaterialStatus())
            .append("smt", getSmt())
            .append("dip", getDip())
            .append("last", getLast())
            .toString();
    }
}
