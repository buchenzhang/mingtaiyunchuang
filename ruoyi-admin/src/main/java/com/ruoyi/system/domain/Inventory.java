package com.ruoyi.system.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 库存管理对象 inventory
 * 
 * @author ruoyi
 * @date 2025-04-04
 */
public class Inventory extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** id */
    private Long id;

    /** 名称 */
    @Excel(name = "名称")
    private String name;

    /** 仓类型（1-电子仓，2-机构仓，3-外协仓） */
    @Excel(name = "仓类型", readConverterExp = "1=电子仓,2=机构仓,3=外协仓")
    private String warehouseType;

    /** 物料编码 */
    @Excel(name = "物料编码")
    private String materialCode;

    /** 物料料号 */
    @Excel(name = "物料料号")
    private String materialPartNumber;

    /** 规格 */
    @Excel(name = "规格")
    private String specification;

    /** 封装 */
    @Excel(name = "封装")
    private String packages;

    /** 盘数 */
    @Excel(name = "盘数")
    private Long panShu;

    /** 每盘数 */
    @Excel(name = "每盘数")
    private Long meiPanShu;

    /** 备注 */
    @Excel(name = "备注")
    private String remarks;

    public void setId(Long id) 
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }

    public void setName(String name) 
    {
        this.name = name;
    }

    public String getName() 
    {
        return name;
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

    public void setSpecification(String specification) 
    {
        this.specification = specification;
    }

    public String getSpecification() 
    {
        return specification;
    }

    public void setPackages(String packages) 
    {
        this.packages = packages;
    }

    public String getPackages() 
    {
        return packages;
    }

    public void setWarehouseType(String warehouseType) 
    {
        this.warehouseType = warehouseType;
    }

    public String getWarehouseType() 
    {
        return warehouseType;
    }

    public void setPanShu(Long panShu) 
    {
        this.panShu = panShu;
    }

    public Long getPanShu() 
    {
        return panShu;
    }

    public void setMeiPanShu(Long meiPanShu) 
    {
        this.meiPanShu = meiPanShu;
    }

    public Long getMeiPanShu() 
    {
        return meiPanShu;
    }

    public void setRemarks(String remarks) 
    {
        this.remarks = remarks;
    }

    public String getRemarks() 
    {
        return remarks;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("name", getName())
            .append("warehouseType", getWarehouseType())
            .append("materialCode", getMaterialCode())
            .append("materialPartNumber", getMaterialPartNumber())
            .append("specification", getSpecification())
            .append("packages", getPackages())
            .append("panShu", getPanShu())
            .append("meiPanShu", getMeiPanShu())
            .append("remarks", getRemarks())
            .toString();
    }
}
