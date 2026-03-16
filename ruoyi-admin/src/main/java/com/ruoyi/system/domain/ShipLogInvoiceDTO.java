package com.ruoyi.system.domain;

import com.ruoyi.common.annotation.Excel;

/**
 * @Author: Zing
 * @Date: 2025/04/12/16:17
 * @Description:
 */
public class ShipLogInvoiceDTO {

    private Long id;
    /** 合同号 */
    @Excel(name = "合同号")
    private String contractNo;

    public String getContractNo() {
        return contractNo;
    }

    public void setContractNo(String contractNo) {
        this.contractNo = contractNo;
    }

    /** 客户名称 */
    @Excel(name = "客户名称")
    private String customerName;

    /** 物料代号 */
    @Excel(name = "物料代号")
    private String materialCode;

    /** 产品名称 */
    @Excel(name = "产品名称")
    private String productName;

    /** 订单数量 */
    @Excel(name = "订单数量")
    private Long totalNumber;

    /** 本次出货数量 */
    @Excel(name = "本次出货数量")
    private Long shipNumber;

    private String flowCode;
    private String flowTime;

    public String getFlowCode() {
        return flowCode;
    }

    public void setFlowCode(String flowCode) {
        this.flowCode = flowCode;
    }

    public String getFlowTime() {
        return flowTime;
    }

    public void setFlowTime(String flowTime) {
        this.flowTime = flowTime;
    }

    private Long noShipNumber;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public String getMaterialCode() {
        return materialCode;
    }

    public void setMaterialCode(String materialCode) {
        this.materialCode = materialCode;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public Long getTotalNumber() {
        return totalNumber;
    }

    public void setTotalNumber(Long totalNumber) {
        this.totalNumber = totalNumber;
    }

    public Long getShipNumber() {
        return shipNumber;
    }

    public void setShipNumber(Long shipNumber) {
        this.shipNumber = shipNumber;
    }

    public Long getNoShipNumber() {
        return noShipNumber;
    }

    public void setNoShipNumber(Long noShipNumber) {
        this.noShipNumber = noShipNumber;
    }
}
