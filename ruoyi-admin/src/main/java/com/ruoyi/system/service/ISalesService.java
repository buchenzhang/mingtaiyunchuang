package com.ruoyi.system.service;

import java.util.List;
import com.ruoyi.system.domain.Sales;

/**
 * 销售记录Service接口
 * 
 * @author ruoyi
 * @date 2025-03-29
 */
public interface ISalesService 
{
    /**
     * 查询销售记录
     * 
     * @param id 销售记录主键
     * @return 销售记录
     */
    public Sales selectSalesById(Long id);

    /**
     * 查询销售记录列表
     * 
     * @param sales 销售记录
     * @return 销售记录集合
     */
    public List<Sales> selectSalesList(Sales sales);

    /**
     * 新增销售记录
     * 
     * @param sales 销售记录
     * @return 结果
     */
    public int insertSales(Sales sales);

    /**
     * 修改销售记录
     * 
     * @param sales 销售记录
     * @return 结果
     */
    public int updateSales(Sales sales);

    /**
     * 批量删除销售记录
     * 
     * @param ids 需要删除的销售记录主键集合
     * @return 结果
     */
    public int deleteSalesByIds(Long[] ids);

    /**
     * 删除销售记录信息
     * 
     * @param id 销售记录主键
     * @return 结果
     */
    public int deleteSalesById(Long id);
}
