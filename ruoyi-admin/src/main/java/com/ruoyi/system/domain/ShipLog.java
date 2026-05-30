package com.ruoyi.system.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

import java.math.BigDecimal;

/**
 * 出货记录对象 ship_log
 *
 * @author ruoyi
 * @date 2025-04-05
 */
public class ShipLog extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** id */
    private Long id;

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
    /** 合同号 */
    @Excel(name = "合同号")
    private String contractNo;
    @Excel(name = "产品单价(元)")
    private BigDecimal productPrice;
    /** 三防漆 */
    @Excel(name = "三防漆")
    private BigDecimal antiPaint;
    /** 物料单价(元) */
    @Excel(name = "物料单价(元)")
    private BigDecimal materialPrice;
    /** 测试费(元) */
    @Excel(name = "测试费(元)")
    private BigDecimal testFee;

    /** 包装费(元) */
    @Excel(name = "包装费(元)")
    private BigDecimal packingFee;
    /** SMT开机/工程费(元) */
    @Excel(name = "SMT开机/工程费(元)")
    private BigDecimal smtStartupFee;

    /** PCB开机/工程费(元) */
    @Excel(name = "PCB开机/工程费(元)")
    private BigDecimal pcbStartupFee;

    /** 治具费(元) */
    @Excel(name = "治具费(元)")
    private BigDecimal fixtureFee;

    /** 钢网费(元) */
    @Excel(name = "钢网费(元)")
    private BigDecimal stencilFee;

    @Excel(name = "备注")
    private String remarkd;
    @Excel(name = "单据编号")
    private String flowCode;

    public Long getShipmentId() {
        return shipmentId;
    }

    public void setShipmentId(Long shipmentId) {
        this.shipmentId = shipmentId;
    }

    @Excel(name = "订单id")
    private Long shipmentId;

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

        @Excel(name = "单据时间")
    private String flowTime;

    /** 开始月份（格式：yyyy年MM月） */
    private String beginFlowTime;

    /** 结束月份（格式：yyyy年MM月） */
    private String endFlowTime;

    public String getBeginFlowTime() {
        return beginFlowTime;
    }

    public void setBeginFlowTime(String beginFlowTime) {
        this.beginFlowTime = beginFlowTime;
    }

    public String getEndFlowTime() {
        return endFlowTime;
    }

    public void setEndFlowTime(String endFlowTime) {
        this.endFlowTime = endFlowTime;
    }

    public String getRemarkd() {
        return remarkd;
    }

    public void setRemarkd(String remarkd) {
        this.remarkd = remarkd;
    }

    public BigDecimal getProductPrice() {
        return productPrice;
    }

    public void setProductPrice(BigDecimal productPrice) {
        this.productPrice = productPrice;
    }

    public BigDecimal getAntiPaint() {
        return antiPaint;
    }

    public void setAntiPaint(BigDecimal antiPaint) {
        this.antiPaint = antiPaint;
    }

    public BigDecimal getMaterialPrice() {
        return materialPrice;
    }

    public void setMaterialPrice(BigDecimal materialPrice) {
        this.materialPrice = materialPrice;
    }

    public BigDecimal getTestFee() {
        return testFee;
    }

    public void setTestFee(BigDecimal testFee) {
        this.testFee = testFee;
    }

    public BigDecimal getPackingFee() {
        return packingFee;
    }

    public void setPackingFee(BigDecimal packingFee) {
        this.packingFee = packingFee;
    }

    public BigDecimal getSmtStartupFee() {
        return smtStartupFee;
    }

    public void setSmtStartupFee(BigDecimal smtStartupFee) {
        this.smtStartupFee = smtStartupFee;
    }

    public BigDecimal getPcbStartupFee() {
        return pcbStartupFee;
    }

    public void setPcbStartupFee(BigDecimal pcbStartupFee) {
        this.pcbStartupFee = pcbStartupFee;
    }

    public BigDecimal getFixtureFee() {
        return fixtureFee;
    }

    public void setFixtureFee(BigDecimal fixtureFee) {
        this.fixtureFee = fixtureFee;
    }

    public BigDecimal getStencilFee() {
        return stencilFee;
    }

    public void setStencilFee(BigDecimal stencilFee) {
        this.stencilFee = stencilFee;
    }

    public String getContractNo() {
        return contractNo;
    }

    public void setContractNo(String contractNo) {
        this.contractNo = contractNo;
    }

    public void setId(Long id)
    {
        this.id = id;
    }

    public Long getId()
    {
        return id;
    }

    public void setCustomerName(String customerName)
    {
        this.customerName = customerName;
    }

    public String getCustomerName()
    {
        return customerName;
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

    public Long getTotalNumber() {
        return totalNumber;
    }


    public Long getShipNumber() {
        return shipNumber;
    }

    public void setShipNumber(Long shipNumber) {
        this.shipNumber = shipNumber;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("customerName", getCustomerName())
            .append("materialCode", getMaterialCode())
            .append("productName", getProductName())
            .append("totalNumber", getTotalNumber())
            .append("shipNumber", getShipNumber())
            .toString();
    }

    public void setTotalNumber(Long totalNumber) {
        this.totalNumber = totalNumber;
    }
}
