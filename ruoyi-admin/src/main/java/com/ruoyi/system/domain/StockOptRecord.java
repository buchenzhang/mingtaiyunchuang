package com.ruoyi.system.domain;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 库存操作记录对象 stock_opt_record
 * 
 * @author ruoyi
 * @date 2026-05-30
 */
public class StockOptRecord extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 主键ID */
    private Long id;

    /** 创建时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "创建时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date gmtCreate;

    /** 更新时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "更新时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date gmtModified;

    /** 库存记录ID */
    @Excel(name = "库存记录ID")
    private Long stockId;

    /** 物料编码 */
    @Excel(name = "物料编码")
    private String materialCode;

    /** 物料料号 */
    @Excel(name = "物料料号")
    private String materialPartNumber;

    /** 仓类型（1-电子仓，2-机构仓，3-外协仓） */
    @Excel(name = "仓类型", readConverterExp = "1=电子仓,2=机构仓,3=外协仓")
    private String warehouseType;

    /** 每盘数 */
    @Excel(name = "每盘数")
    private Long meiPanShu;

    /** 操作类型0入库1出库2调整 */
    @Excel(name = "操作类型0入库1出库2调整")
    private Integer optType;

    /** 操作数量正数表示增加负数表示减少 */
    @Excel(name = "操作数量正数表示增加负数表示减少")
    private Long quantity;

    /** 操作前库存数量 */
    @Excel(name = "操作前库存数量")
    private Long qtyPre;

    /** 操作后库存数量 */
    @Excel(name = "操作后库存数量")
    private Long qtyPost;

    /** 操作人 */
    @Excel(name = "操作人")
    private String optUser;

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

    public void setStockId(Long stockId) 
    {
        this.stockId = stockId;
    }

    public Long getStockId() 
    {
        return stockId;
    }

    public void setMaterialCode(String materialCode) 
    {
        this.materialCode = materialCode;
    }

    public String getMaterialCode() 
    {
        return materialCode;
    }

    public void setMaterialPartNumber(String materialPartNumber) 
    {
        this.materialPartNumber = materialPartNumber;
    }

    public String getMaterialPartNumber() 
    {
        return materialPartNumber;
    }

    public void setWarehouseType(String warehouseType) 
    {
        this.warehouseType = warehouseType;
    }

    public String getWarehouseType() 
    {
        return warehouseType;
    }

    public void setMeiPanShu(Long meiPanShu) 
    {
        this.meiPanShu = meiPanShu;
    }

    public Long getMeiPanShu() 
    {
        return meiPanShu;
    }

    public void setOptType(Integer optType) 
    {
        this.optType = optType;
    }

    public Integer getOptType() 
    {
        return optType;
    }

    public void setQuantity(Long quantity) 
    {
        this.quantity = quantity;
    }

    public Long getQuantity() 
    {
        return quantity;
    }

    public void setQtyPre(Long qtyPre) 
    {
        this.qtyPre = qtyPre;
    }

    public Long getQtyPre() 
    {
        return qtyPre;
    }

    public void setQtyPost(Long qtyPost) 
    {
        this.qtyPost = qtyPost;
    }

    public Long getQtyPost() 
    {
        return qtyPost;
    }

    public void setOptUser(String optUser) 
    {
        this.optUser = optUser;
    }

    public String getOptUser() 
    {
        return optUser;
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
            .append("stockId", getStockId())
            .append("materialCode", getMaterialCode())
            .append("materialPartNumber", getMaterialPartNumber())
            .append("warehouseType", getWarehouseType())
            .append("meiPanShu", getMeiPanShu())
            .append("optType", getOptType())
            .append("quantity", getQuantity())
            .append("qtyPre", getQtyPre())
            .append("qtyPost", getQtyPost())
            .append("optUser", getOptUser())
            .append("remark", getRemark())
            .append("extField", getExtField())
            .toString();
    }
}
