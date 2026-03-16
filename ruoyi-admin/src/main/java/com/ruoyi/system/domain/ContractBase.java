package com.ruoyi.system.domain;

import java.math.BigDecimal;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 合同基础信息对象 contract_base
 *
 * @author ruoyi
 * @date 2025-04-04
 */
public class ContractBase extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 合同ID */
    private Long id;

    /** 客户ID */
    @Excel(name = "客户ID")
    private String customerId;

    /** 合同编号 */
    @Excel(name = "合同编号")
    private String contractNumber;

    /** 签订日期 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "签订日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date signDate;

    /** 需方单位名称 */
    @Excel(name = "需方单位名称")
    private String demandCompany;

    /** 需方地址 */
    @Excel(name = "需方地址")
    private String demandAddress;

    /** 需方代表 */
    @Excel(name = "需方代表")
    private String demandRepresentative;

    /** 需方电话 */
    @Excel(name = "需方电话")
    private String demandPhone;

    /** 需方开户行 */
    @Excel(name = "需方开户行")
    private String demandBank;

    /** 需方账号 */
    @Excel(name = "需方账号")
    private String demandAccount;

    /** 需方税号 */
    @Excel(name = "需方税号")
    private String demandTax;

    /** 供方单位名称 */
    @Excel(name = "供方单位名称")
    private String supplyCompany;

    /** 供方地址 */
    @Excel(name = "供方地址")
    private String supplyAddress;

    /** 供方代表 */
    @Excel(name = "供方代表")
    private String supplyRepresentative;

    /** 供方电话 */
    @Excel(name = "供方电话")
    private String supplyPhone;

    /** 供方开户行 */
    @Excel(name = "供方开户行")
    private String supplyBank;

    /** 供方账号 */
    @Excel(name = "供方账号")
    private String supplyAccount;

    /** 供方税号 */
    @Excel(name = "供方税号")
    private String supplyTax;

    /** 合计金额 */
    @Excel(name = "合计金额")
    private BigDecimal totalAmount;

    /** 合计金额(大写) */
    @Excel(name = "合计金额(大写)")
    private String totalAmountCh;

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    @Excel(name = "用户id")
    private Long userId;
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

    public void setCustomerId(String customerId)
    {
        this.customerId = customerId;
    }

    public String getCustomerId()
    {
        return customerId;
    }

    public void setContractNumber(String contractNumber)
    {
        this.contractNumber = contractNumber;
    }

    public String getContractNumber()
    {
        return contractNumber;
    }

    public void setSignDate(Date signDate)
    {
        this.signDate = signDate;
    }

    public Date getSignDate()
    {
        return signDate;
    }

    public void setDemandCompany(String demandCompany)
    {
        this.demandCompany = demandCompany;
    }

    public String getDemandCompany()
    {
        return demandCompany;
    }

    public void setDemandAddress(String demandAddress)
    {
        this.demandAddress = demandAddress;
    }

    public String getDemandAddress()
    {
        return demandAddress;
    }

    public void setDemandRepresentative(String demandRepresentative)
    {
        this.demandRepresentative = demandRepresentative;
    }

    public String getDemandRepresentative()
    {
        return demandRepresentative;
    }

    public void setDemandPhone(String demandPhone)
    {
        this.demandPhone = demandPhone;
    }

    public String getDemandPhone()
    {
        return demandPhone;
    }

    public void setDemandBank(String demandBank)
    {
        this.demandBank = demandBank;
    }

    public String getDemandBank()
    {
        return demandBank;
    }

    public void setDemandAccount(String demandAccount)
    {
        this.demandAccount = demandAccount;
    }

    public String getDemandAccount()
    {
        return demandAccount;
    }

    public void setDemandTax(String demandTax)
    {
        this.demandTax = demandTax;
    }

    public String getDemandTax()
    {
        return demandTax;
    }

    public void setSupplyCompany(String supplyCompany)
    {
        this.supplyCompany = supplyCompany;
    }

    public String getSupplyCompany()
    {
        return supplyCompany;
    }

    public void setSupplyAddress(String supplyAddress)
    {
        this.supplyAddress = supplyAddress;
    }

    public String getSupplyAddress()
    {
        return supplyAddress;
    }

    public void setSupplyRepresentative(String supplyRepresentative)
    {
        this.supplyRepresentative = supplyRepresentative;
    }

    public String getSupplyRepresentative()
    {
        return supplyRepresentative;
    }

    public void setSupplyPhone(String supplyPhone)
    {
        this.supplyPhone = supplyPhone;
    }

    public String getSupplyPhone()
    {
        return supplyPhone;
    }

    public void setSupplyBank(String supplyBank)
    {
        this.supplyBank = supplyBank;
    }

    public String getSupplyBank()
    {
        return supplyBank;
    }

    public void setSupplyAccount(String supplyAccount)
    {
        this.supplyAccount = supplyAccount;
    }

    public String getSupplyAccount()
    {
        return supplyAccount;
    }

    public void setSupplyTax(String supplyTax)
    {
        this.supplyTax = supplyTax;
    }

    public String getSupplyTax()
    {
        return supplyTax;
    }

    public void setTotalAmount(BigDecimal totalAmount)
    {
        this.totalAmount = totalAmount;
    }

    public BigDecimal getTotalAmount()
    {
        return totalAmount;
    }

    public void setTotalAmountCh(String totalAmountCh)
    {
        this.totalAmountCh = totalAmountCh;
    }

    public String getTotalAmountCh()
    {
        return totalAmountCh;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("customerId", getCustomerId())
            .append("contractNumber", getContractNumber())
            .append("signDate", getSignDate())
            .append("demandCompany", getDemandCompany())
            .append("demandAddress", getDemandAddress())
            .append("demandRepresentative", getDemandRepresentative())
            .append("demandPhone", getDemandPhone())
            .append("demandBank", getDemandBank())
            .append("demandAccount", getDemandAccount())
            .append("demandTax", getDemandTax())
            .append("supplyCompany", getSupplyCompany())
            .append("supplyAddress", getSupplyAddress())
            .append("supplyRepresentative", getSupplyRepresentative())
            .append("supplyPhone", getSupplyPhone())
            .append("supplyBank", getSupplyBank())
            .append("supplyAccount", getSupplyAccount())
            .append("supplyTax", getSupplyTax())
            .append("totalAmount", getTotalAmount())
            .append("totalAmountCh", getTotalAmountCh())
            .append("remark", getRemark())
            .toString();
    }
}
