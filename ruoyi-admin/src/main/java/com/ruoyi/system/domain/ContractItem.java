package com.ruoyi.system.domain;

import java.math.BigDecimal;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 合同明细项对象 contract_item
 * 
 * @author ruoyi
 * @date 2025-04-04
 */
public class ContractItem extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 明细项ID */
    private Long id;

    /** 合同ID */
    @Excel(name = "合同ID")
    private Long contractId;

    /** 物料代号 */
    @Excel(name = "物料代号")
    private String materialCode;

    /** 名称/型号 */
    @Excel(name = "名称/型号")
    private String nameModel;

    /** 物料种类 */
    @Excel(name = "物料种类")
    private String materialType;

    /** 贴片点数 */
    @Excel(name = "贴片点数")
    private Long smtPoints;

    /** 贴片单点单价(元) */
    @Excel(name = "贴片单点单价(元)")
    private BigDecimal smtUnitPrice;

    /** SMT单价(元) */
    @Excel(name = "SMT单价(元)")
    private BigDecimal smtPrice;

    /** DIP点数 */
    @Excel(name = "DIP点数")
    private Long dipPoints;

    /** DIP单点单价(元) */
    @Excel(name = "DIP单点单价(元)")
    private BigDecimal dipUnitPrice;

    /** DIP单价(元) */
    @Excel(name = "DIP单价(元)")
    private BigDecimal dipPrice;

    /** 三防漆 */
    @Excel(name = "三防漆")
    private BigDecimal antiPaint;

    /** 物料单价(元) */
    @Excel(name = "物料单价(元)")
    private BigDecimal materialPrice;

    /** PCB单机(元/张) */
    @Excel(name = "PCB单机(元/张)")
    private BigDecimal pcbUnit;

    /** 测试费(元) */
    @Excel(name = "测试费(元)")
    private BigDecimal testFee;

    /** 包装费(元) */
    @Excel(name = "包装费(元)")
    private BigDecimal packingFee;

    /** 产品单价(元) */
    @Excel(name = "产品单价(元)")
    private BigDecimal productPrice;

    /** 产品数量(PCS) */
    @Excel(name = "产品数量(PCS)")
    private Long productQuantity;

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

    /** 合计金额(元) */
    @Excel(name = "合计金额(元)")
    private BigDecimal totalAmount;

    /** 排序序号 */
    @Excel(name = "排序序号")
    private Long sortOrder;

    public void setId(Long id) 
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }

    public void setContractId(Long contractId) 
    {
        this.contractId = contractId;
    }

    public Long getContractId() 
    {
        return contractId;
    }

    public void setMaterialCode(String materialCode) 
    {
        this.materialCode = materialCode;
    }

    public String getMaterialCode() 
    {
        return materialCode;
    }

    public void setNameModel(String nameModel) 
    {
        this.nameModel = nameModel;
    }

    public String getNameModel() 
    {
        return nameModel;
    }

    public void setMaterialType(String materialType) 
    {
        this.materialType = materialType;
    }

    public String getMaterialType() 
    {
        return materialType;
    }

    public void setSmtPoints(Long smtPoints) 
    {
        this.smtPoints = smtPoints;
    }

    public Long getSmtPoints() 
    {
        return smtPoints;
    }

    public void setSmtUnitPrice(BigDecimal smtUnitPrice) 
    {
        this.smtUnitPrice = smtUnitPrice;
    }

    public BigDecimal getSmtUnitPrice() 
    {
        return smtUnitPrice;
    }

    public void setSmtPrice(BigDecimal smtPrice) 
    {
        this.smtPrice = smtPrice;
    }

    public BigDecimal getSmtPrice() 
    {
        return smtPrice;
    }

    public void setDipPoints(Long dipPoints) 
    {
        this.dipPoints = dipPoints;
    }

    public Long getDipPoints() 
    {
        return dipPoints;
    }

    public void setDipUnitPrice(BigDecimal dipUnitPrice) 
    {
        this.dipUnitPrice = dipUnitPrice;
    }

    public BigDecimal getDipUnitPrice() 
    {
        return dipUnitPrice;
    }

    public void setDipPrice(BigDecimal dipPrice) 
    {
        this.dipPrice = dipPrice;
    }

    public BigDecimal getDipPrice() 
    {
        return dipPrice;
    }

    public void setAntiPaint(BigDecimal antiPaint) 
    {
        this.antiPaint = antiPaint;
    }

    public BigDecimal getAntiPaint() 
    {
        return antiPaint;
    }

    public void setMaterialPrice(BigDecimal materialPrice) 
    {
        this.materialPrice = materialPrice;
    }

    public BigDecimal getMaterialPrice() 
    {
        return materialPrice;
    }

    public void setPcbUnit(BigDecimal pcbUnit) 
    {
        this.pcbUnit = pcbUnit;
    }

    public BigDecimal getPcbUnit() 
    {
        return pcbUnit;
    }

    public void setTestFee(BigDecimal testFee) 
    {
        this.testFee = testFee;
    }

    public BigDecimal getTestFee() 
    {
        return testFee;
    }

    public void setPackingFee(BigDecimal packingFee) 
    {
        this.packingFee = packingFee;
    }

    public BigDecimal getPackingFee() 
    {
        return packingFee;
    }

    public void setProductPrice(BigDecimal productPrice) 
    {
        this.productPrice = productPrice;
    }

    public BigDecimal getProductPrice() 
    {
        return productPrice;
    }

    public void setProductQuantity(Long productQuantity) 
    {
        this.productQuantity = productQuantity;
    }

    public Long getProductQuantity() 
    {
        return productQuantity;
    }

    public void setSmtStartupFee(BigDecimal smtStartupFee) 
    {
        this.smtStartupFee = smtStartupFee;
    }

    public BigDecimal getSmtStartupFee() 
    {
        return smtStartupFee;
    }

    public void setPcbStartupFee(BigDecimal pcbStartupFee) 
    {
        this.pcbStartupFee = pcbStartupFee;
    }

    public BigDecimal getPcbStartupFee() 
    {
        return pcbStartupFee;
    }

    public void setFixtureFee(BigDecimal fixtureFee) 
    {
        this.fixtureFee = fixtureFee;
    }

    public BigDecimal getFixtureFee() 
    {
        return fixtureFee;
    }

    public void setStencilFee(BigDecimal stencilFee) 
    {
        this.stencilFee = stencilFee;
    }

    public BigDecimal getStencilFee() 
    {
        return stencilFee;
    }

    public void setTotalAmount(BigDecimal totalAmount) 
    {
        this.totalAmount = totalAmount;
    }

    public BigDecimal getTotalAmount() 
    {
        return totalAmount;
    }

    public void setSortOrder(Long sortOrder) 
    {
        this.sortOrder = sortOrder;
    }

    public Long getSortOrder() 
    {
        return sortOrder;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("contractId", getContractId())
            .append("materialCode", getMaterialCode())
            .append("nameModel", getNameModel())
            .append("materialType", getMaterialType())
            .append("smtPoints", getSmtPoints())
            .append("smtUnitPrice", getSmtUnitPrice())
            .append("smtPrice", getSmtPrice())
            .append("dipPoints", getDipPoints())
            .append("dipUnitPrice", getDipUnitPrice())
            .append("dipPrice", getDipPrice())
            .append("antiPaint", getAntiPaint())
            .append("materialPrice", getMaterialPrice())
            .append("pcbUnit", getPcbUnit())
            .append("testFee", getTestFee())
            .append("packingFee", getPackingFee())
            .append("productPrice", getProductPrice())
            .append("productQuantity", getProductQuantity())
            .append("smtStartupFee", getSmtStartupFee())
            .append("pcbStartupFee", getPcbStartupFee())
            .append("fixtureFee", getFixtureFee())
            .append("stencilFee", getStencilFee())
            .append("totalAmount", getTotalAmount())
            .append("remark", getRemark())
            .append("sortOrder", getSortOrder())
            .toString();
    }
}
