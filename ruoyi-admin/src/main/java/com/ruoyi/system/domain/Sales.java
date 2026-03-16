package com.ruoyi.system.domain;

import java.math.BigDecimal;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 销售记录对象 sales
 * 
 * @author ruoyi
 * @date 2025-03-29
 */
public class Sales extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 销售记录ID */
    private Long id;

    /** 订单时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "订单时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date orderTime;

    /** 送货时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "送货时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date deliveryTime;

    /** 合同编号 */
    @Excel(name = "合同编号")
    private String contractNumber;

    /** 客户名称 */
    @Excel(name = "客户名称")
    private String customerName;

    /** 产品名称 */
    @Excel(name = "产品名称")
    private String productName;

    /** 物料编号 */
    @Excel(name = "物料编号")
    private String materialCode;

    /** 订单数量 */
    @Excel(name = "订单数量")
    private BigDecimal orderQuantity;

    /** 实际出货数量 */
    @Excel(name = "实际出货数量")
    private BigDecimal deliveredQuantity;

    /** 含税单价(元) */
    @Excel(name = "含税单价(元)")
    private BigDecimal unitPriceWithTax;

    public void setId(Long id) 
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }

    public void setOrderTime(Date orderTime) 
    {
        this.orderTime = orderTime;
    }

    public Date getOrderTime() 
    {
        return orderTime;
    }

    public void setDeliveryTime(Date deliveryTime) 
    {
        this.deliveryTime = deliveryTime;
    }

    public Date getDeliveryTime() 
    {
        return deliveryTime;
    }

    public void setContractNumber(String contractNumber) 
    {
        this.contractNumber = contractNumber;
    }

    public String getContractNumber() 
    {
        return contractNumber;
    }

    public void setCustomerName(String customerName) 
    {
        this.customerName = customerName;
    }

    public String getCustomerName() 
    {
        return customerName;
    }

    public void setProductName(String productName) 
    {
        this.productName = productName;
    }

    public String getProductName() 
    {
        return productName;
    }

    public void setMaterialCode(String materialCode) 
    {
        this.materialCode = materialCode;
    }

    public String getMaterialCode() 
    {
        return materialCode;
    }

    public void setOrderQuantity(BigDecimal orderQuantity) 
    {
        this.orderQuantity = orderQuantity;
    }

    public BigDecimal getOrderQuantity() 
    {
        return orderQuantity;
    }

    public void setDeliveredQuantity(BigDecimal deliveredQuantity) 
    {
        this.deliveredQuantity = deliveredQuantity;
    }

    public BigDecimal getDeliveredQuantity() 
    {
        return deliveredQuantity;
    }

    public void setUnitPriceWithTax(BigDecimal unitPriceWithTax) 
    {
        this.unitPriceWithTax = unitPriceWithTax;
    }

    public BigDecimal getUnitPriceWithTax() 
    {
        return unitPriceWithTax;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("orderTime", getOrderTime())
            .append("deliveryTime", getDeliveryTime())
            .append("contractNumber", getContractNumber())
            .append("customerName", getCustomerName())
            .append("productName", getProductName())
            .append("materialCode", getMaterialCode())
            .append("orderQuantity", getOrderQuantity())
            .append("deliveredQuantity", getDeliveredQuantity())
            .append("unitPriceWithTax", getUnitPriceWithTax())
            .toString();
    }
}
