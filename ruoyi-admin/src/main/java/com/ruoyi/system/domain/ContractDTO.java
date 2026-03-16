package com.ruoyi.system.domain;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

/**
 * @Author: Zing
 * @Date: 2025/04/04/19:26
 * @Description:
 */
public class ContractDTO extends BaseEntity {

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

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCustomerId() {
        return customerId;
    }

    public void setCustomerId(String customerId) {
        this.customerId = customerId;
    }

    public String getContractNumber() {
        return contractNumber;
    }

    public void setContractNumber(String contractNumber) {
        this.contractNumber = contractNumber;
    }

    public Date getSignDate() {
        return signDate;
    }

    public void setSignDate(Date signDate) {
        this.signDate = signDate;
    }

    public String getDemandCompany() {
        return demandCompany;
    }

    public void setDemandCompany(String demandCompany) {
        this.demandCompany = demandCompany;
    }

    public String getDemandAddress() {
        return demandAddress;
    }

    public void setDemandAddress(String demandAddress) {
        this.demandAddress = demandAddress;
    }

    public String getDemandRepresentative() {
        return demandRepresentative;
    }

    public void setDemandRepresentative(String demandRepresentative) {
        this.demandRepresentative = demandRepresentative;
    }

    public String getDemandPhone() {
        return demandPhone;
    }

    public void setDemandPhone(String demandPhone) {
        this.demandPhone = demandPhone;
    }

    public String getDemandBank() {
        return demandBank;
    }

    public void setDemandBank(String demandBank) {
        this.demandBank = demandBank;
    }

    public String getDemandAccount() {
        return demandAccount;
    }

    public void setDemandAccount(String demandAccount) {
        this.demandAccount = demandAccount;
    }

    public String getDemandTax() {
        return demandTax;
    }

    public void setDemandTax(String demandTax) {
        this.demandTax = demandTax;
    }

    public String getSupplyCompany() {
        return supplyCompany;
    }

    public void setSupplyCompany(String supplyCompany) {
        this.supplyCompany = supplyCompany;
    }

    public String getSupplyAddress() {
        return supplyAddress;
    }

    public void setSupplyAddress(String supplyAddress) {
        this.supplyAddress = supplyAddress;
    }

    public String getSupplyRepresentative() {
        return supplyRepresentative;
    }

    public void setSupplyRepresentative(String supplyRepresentative) {
        this.supplyRepresentative = supplyRepresentative;
    }

    public String getSupplyPhone() {
        return supplyPhone;
    }

    public void setSupplyPhone(String supplyPhone) {
        this.supplyPhone = supplyPhone;
    }

    public String getSupplyBank() {
        return supplyBank;
    }

    public void setSupplyBank(String supplyBank) {
        this.supplyBank = supplyBank;
    }

    public String getSupplyAccount() {
        return supplyAccount;
    }

    public void setSupplyAccount(String supplyAccount) {
        this.supplyAccount = supplyAccount;
    }

    public String getSupplyTax() {
        return supplyTax;
    }

    public void setSupplyTax(String supplyTax) {
        this.supplyTax = supplyTax;
    }

    public BigDecimal getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(BigDecimal totalAmount) {
        this.totalAmount = totalAmount;
    }

    public String getTotalAmountCh() {
        return totalAmountCh;
    }

    public void setTotalAmountCh(String totalAmountCh) {
        this.totalAmountCh = totalAmountCh;
    }

    public List<ContractItem> getContractItems() {
        return contractItems;
    }

    public void setContractItems(List<ContractItem> contractItems) {
        this.contractItems = contractItems;
    }

    private List<ContractItem> contractItems;

    @Override
    public String toString() {
        return "ContractDTO{" +
                "id=" + id +
                ", customerId='" + customerId + '\'' +
                ", contractNumber='" + contractNumber + '\'' +
                ", signDate=" + signDate +
                ", demandCompany='" + demandCompany + '\'' +
                ", demandAddress='" + demandAddress + '\'' +
                ", demandRepresentative='" + demandRepresentative + '\'' +
                ", demandPhone='" + demandPhone + '\'' +
                ", demandBank='" + demandBank + '\'' +
                ", demandAccount='" + demandAccount + '\'' +
                ", demandTax='" + demandTax + '\'' +
                ", supplyCompany='" + supplyCompany + '\'' +
                ", supplyAddress='" + supplyAddress + '\'' +
                ", supplyRepresentative='" + supplyRepresentative + '\'' +
                ", supplyPhone='" + supplyPhone + '\'' +
                ", supplyBank='" + supplyBank + '\'' +
                ", supplyAccount='" + supplyAccount + '\'' +
                ", supplyTax='" + supplyTax + '\'' +
                ", totalAmount=" + totalAmount +
                ", totalAmountCh='" + totalAmountCh + '\'' +
                ", userId=" + userId +
                ", contractItems=" + contractItems +
                '}';
    }
}
