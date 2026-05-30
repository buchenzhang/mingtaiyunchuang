package com.ruoyi.system.domain;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 出货记录明细对象 shipment_detail
 * 
 * @author ruoyi
 * @date 2026-05-30
 */
public class ShipmentDetail extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 主键ID */
    private Long id;

    /** 创建时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "创建时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date gmtCreate;

    /** 修改时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "修改时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date gmtModified;

    /** 库存编号 */
    @Excel(name = "库存编号")
    private String stockCode;

    /** 操作类型0入库1出库 */
    @Excel(name = "操作类型0入库1出库")
    private Integer operationType;

    /** 数量 */
    @Excel(name = "数量")
    private Long quantity;

    /** 扩展字段(JSON格式) */
    @Excel(name = "扩展字段(JSON格式)")
    private String extField;

    public void setId(Long id) 
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }

    public void setGmtCreate(Date gmtCreate) 
    {
        this.gmtCreate = gmtCreate;
    }

    public Date getGmtCreate() 
    {
        return gmtCreate;
    }

    public void setGmtModified(Date gmtModified) 
    {
        this.gmtModified = gmtModified;
    }

    public Date getGmtModified() 
    {
        return gmtModified;
    }

    public void setStockCode(String stockCode) 
    {
        this.stockCode = stockCode;
    }

    public String getStockCode() 
    {
        return stockCode;
    }

    public void setOperationType(Integer operationType) 
    {
        this.operationType = operationType;
    }

    public Integer getOperationType() 
    {
        return operationType;
    }

    public void setQuantity(Long quantity) 
    {
        this.quantity = quantity;
    }

    public Long getQuantity() 
    {
        return quantity;
    }

    public void setExtField(String extField) 
    {
        this.extField = extField;
    }

    public String getExtField() 
    {
        return extField;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("gmtCreate", getGmtCreate())
            .append("gmtModified", getGmtModified())
            .append("stockCode", getStockCode())
            .append("operationType", getOperationType())
            .append("quantity", getQuantity())
            .append("remark", getRemark())
            .append("extField", getExtField())
            .toString();
    }
}
