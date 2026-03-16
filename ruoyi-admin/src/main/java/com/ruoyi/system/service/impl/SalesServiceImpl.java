package com.ruoyi.system.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.system.mapper.SalesMapper;
import com.ruoyi.system.domain.Sales;
import com.ruoyi.system.service.ISalesService;

/**
 * 销售记录Service业务层处理
 * 
 * @author ruoyi
 * @date 2025-03-29
 */
@Service
public class SalesServiceImpl implements ISalesService 
{
    @Autowired
    private SalesMapper salesMapper;

    /**
     * 查询销售记录
     * 
     * @param id 销售记录主键
     * @return 销售记录
     */
    @Override
    public Sales selectSalesById(Long id)
    {
        return salesMapper.selectSalesById(id);
    }

    /**
     * 查询销售记录列表
     * 
     * @param sales 销售记录
     * @return 销售记录
     */
    @Override
    public List<Sales> selectSalesList(Sales sales)
    {
        return salesMapper.selectSalesList(sales);
    }

    /**
     * 新增销售记录
     * 
     * @param sales 销售记录
     * @return 结果
     */
    @Override
    public int insertSales(Sales sales)
    {
        return salesMapper.insertSales(sales);
    }

    /**
     * 修改销售记录
     * 
     * @param sales 销售记录
     * @return 结果
     */
    @Override
    public int updateSales(Sales sales)
    {
        return salesMapper.updateSales(sales);
    }

    /**
     * 批量删除销售记录
     * 
     * @param ids 需要删除的销售记录主键
     * @return 结果
     */
    @Override
    public int deleteSalesByIds(Long[] ids)
    {
        return salesMapper.deleteSalesByIds(ids);
    }

    /**
     * 删除销售记录信息
     * 
     * @param id 销售记录主键
     * @return 结果
     */
    @Override
    public int deleteSalesById(Long id)
    {
        return salesMapper.deleteSalesById(id);
    }
}
