package com.ruoyi.system.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 审计结果对象 audit_result
 *
 * @author ruoyi
 * @date 2025-04-04
 */
public class AuditResult extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** id */
    private Long id;

    /** 合同号 */
    @Excel(name = "合同号")
    private String contractNo;

    /** 客户编码 */
    @Excel(name = "客户编码")
    private String customerName;

    /** 物料代号 */
    @Excel(name = "物料代号")
    private String materialCode;

    /** 产品名称 */
    @Excel(name = "产品名称")
    private String productName;

    /** 审计结果 */
    @Excel(name = "审计结果")
    private String auditStatus;

    private Long userId;

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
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

    public void setAuditStatus(String auditStatus)
    {
        this.auditStatus = auditStatus;
    }

    public String getAuditStatus()
    {
        return auditStatus;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("contractNo", getContractNo())
            .append("customerName", getCustomerName())
            .append("materialCode", getMaterialCode())
            .append("productName", getProductName())
            .append("auditStatus", getAuditStatus())
                .append("userId", getUserId())
            .toString();
    }
}
