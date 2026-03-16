package com.ruoyi.system.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 出货管理对象 shipment
 *
 * @author ruoyi
 * @date 2025-04-04
 */
public class Shipment extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** id */
    private Long id;

    /** 合同号 */
    @Excel(name = "合同号")
    private String contractNo;

    public Long getContractItemId() {
        return contractItemId;
    }

    public void setContractItemId(Long contractItemId) {
        this.contractItemId = contractItemId;
    }

    private Long contractItemId;

    /**
     * code存的客户名称
     */
    @Excel(name = "客户名称")
    private String customerCode;

    /** 物料代号 */
    @Excel(name = "物料代号")
    private String materialCode;

    /** 产品名称 */
    @Excel(name = "产品名称")
    private String productName;

    /** 订单数量 */
    @Excel(name = "订单数量")
    private Long totalNumber;

    /** 已出货数量 */
    @Excel(name = "已出货数量")
    private Long shipNumber;



    public String getSupplyCompany() {
        return supplyCompany;
    }

    public void setSupplyCompany(String supplyCompany) {
        this.supplyCompany = supplyCompany;
    }

    public String getRemarkd() {
        return remarkd;
    }

    public void setRemarkd(String remarkd) {
        this.remarkd = remarkd;
    }

    @Excel(name = "备注")
    private String remarkd;

    @Excel(name = "供方")
    private String supplyCompany;

    public void setTotalNumber(Long totalNumber) {
        this.totalNumber = totalNumber;
    }

    public Long getTotalNumber() {
        return totalNumber;
    }

    public Long getShipNumber() {
        return shipNumber;
    }

    public Long getNotshipNumber() {
        return notshipNumber;
    }

    public void setShipNumber(Long shipNumber) {
        this.shipNumber = shipNumber;
    }

    public void setNotshipNumber(Long notshipNumber) {
        this.notshipNumber = notshipNumber;
    }

    /** 未出货数量 */
    @Excel(name = "未出货数量")
    private Long notshipNumber;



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

    public void setContractNo(String contractNo)
    {
        this.contractNo = contractNo;
    }

    public String getContractNo()
    {
        return contractNo;
    }

    public void setCustomerCode(String customerCode)
    {
        this.customerCode = customerCode;
    }

    public String getCustomerCode()
    {
        return customerCode;
    }

    public void setMaterialCode(String materialCode)
    {
        this.materialCode = materialCode;
    }

    public String getMaterialCode()
    {
        return materialCode;
    }

    public void setProductName(String productName)
    {
        this.productName = productName;
    }

    public String getProductName()
    {
        return productName;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("contractNo", getContractNo())
            .append("customerCode", getCustomerCode())
            .append("materialCode", getMaterialCode())
            .append("productName", getProductName())
            .append("totalNumber", getTotalNumber())
            .append("shipNumber", getShipNumber())
            .append("notshipNumber", getNotshipNumber())
            .toString();
    }
}
