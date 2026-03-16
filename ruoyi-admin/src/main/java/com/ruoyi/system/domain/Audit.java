package com.ruoyi.system.domain;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 审计对象 audit
 *
 * @author ruoyi
 * @date 2025-04-04
 */
public class Audit extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** id */
    private Long id;

    /** 合同时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "合同时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date contractTime;

    /** 合同编码 */
    @Excel(name = "合同编码")
    private String contractCode;

    /** 合同pdf地址 */
    @Excel(name = "合同pdf地址")
    private String contractAddress;

    /** 产品名称 */
    @Excel(name = "产品名称")
    private String productName;

    /** 客户名称 */
    @Excel(name = "客户名称")
    private String customerName;

    private Integer delete;

    public Integer getDelete() {
        return delete;
    }

    public void setDelete(Integer delete) {
        this.delete = delete;
    }

    public void setId(Long id)
    {
        this.id = id;
    }

    public Long getId()
    {
        return id;
    }

    public void setContractTime(Date contractTime)
    {
        this.contractTime = contractTime;
    }

    public Date getContractTime()
    {
        return contractTime;
    }

    public void setContractCode(String contractCode)
    {
        this.contractCode = contractCode;
    }

    public String getContractCode()
    {
        return contractCode;
    }

    public void setContractAddress(String contractAddress)
    {
        this.contractAddress = contractAddress;
    }

    public String getContractAddress()
    {
        return contractAddress;
    }

    public void setProductName(String productName)
    {
        this.productName = productName;
    }

    public String getProductName()
    {
        return productName;
    }

    public void setCustomerName(String customerName)
    {
        this.customerName = customerName;
    }

    public String getCustomerName()
    {
        return customerName;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("contractTime", getContractTime())
            .append("contractCode", getContractCode())
            .append("contractAddress", getContractAddress())
            .append("productName", getProductName())
            .append("customerName", getCustomerName())
            .toString();
    }
}
