package com.ruoyi.system.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 客户对象 customer
 * 
 * @author ruoyi
 * @date 2025-03-30
 */
public class Customer extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** id */
    private Long id;

    /** 客户编码 */
    @Excel(name = "客户编码")
    private String code;

    /** 客户名称 */
    @Excel(name = "客户名称")
    private String name;

    /** 客户地址 */
    @Excel(name = "客户地址")
    private String address;

    /** 客户代表 */
    @Excel(name = "客户代表")
    private String customerRepresentative;

    /** 客户电话 */
    @Excel(name = "客户电话")
    private String customerPhone;

    /** 客户开户行 */
    @Excel(name = "客户开户行")
    private String customerBank;

    /** 客户税号 */
    @Excel(name = "客户税号")
    private String customerTaxId;

    /** 客户账号 */
    @Excel(name = "客户账号")
    private String customerAccount;

    public void setId(Long id) 
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }

    public void setCode(String code) 
    {
        this.code = code;
    }

    public String getCode() 
    {
        return code;
    }

    public void setName(String name) 
    {
        this.name = name;
    }

    public String getName() 
    {
        return name;
    }

    public void setAddress(String address) 
    {
        this.address = address;
    }

    public String getAddress() 
    {
        return address;
    }

    public void setCustomerRepresentative(String customerRepresentative) 
    {
        this.customerRepresentative = customerRepresentative;
    }

    public String getCustomerRepresentative() 
    {
        return customerRepresentative;
    }

    public void setCustomerPhone(String customerPhone) 
    {
        this.customerPhone = customerPhone;
    }

    public String getCustomerPhone() 
    {
        return customerPhone;
    }

    public void setCustomerBank(String customerBank) 
    {
        this.customerBank = customerBank;
    }

    public String getCustomerBank() 
    {
        return customerBank;
    }

    public void setCustomerTaxId(String customerTaxId) 
    {
        this.customerTaxId = customerTaxId;
    }

    public String getCustomerTaxId() 
    {
        return customerTaxId;
    }

    public void setCustomerAccount(String customerAccount) 
    {
        this.customerAccount = customerAccount;
    }

    public String getCustomerAccount() 
    {
        return customerAccount;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("code", getCode())
            .append("name", getName())
            .append("address", getAddress())
            .append("remark", getRemark())
            .append("customerRepresentative", getCustomerRepresentative())
            .append("customerPhone", getCustomerPhone())
            .append("customerBank", getCustomerBank())
            .append("customerTaxId", getCustomerTaxId())
            .append("customerAccount", getCustomerAccount())
            .toString();
    }
}
