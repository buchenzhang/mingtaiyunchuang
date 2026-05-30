package com.ruoyi.system.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.system.mapper.StockOptRecordMapper;
import com.ruoyi.system.domain.StockOptRecord;
import com.ruoyi.system.service.IStockOptRecordService;

/**
 * 库存操作记录Service业务层处理
 * 
 * @author ruoyi
 * @date 2026-05-30
 */
@Service
public class StockOptRecordServiceImpl implements IStockOptRecordService 
{
    @Autowired
    private StockOptRecordMapper stockOptRecordMapper;

    /**
     * 查询库存操作记录
     * 
     * @param id 库存操作记录主键
     * @return 库存操作记录
     */
    @Override
    public StockOptRecord selectStockOptRecordById(Long id)
    {
        return stockOptRecordMapper.selectStockOptRecordById(id);
    }

    /**
     * 查询库存操作记录列表
     * 
     * @param stockOptRecord 库存操作记录
     * @return 库存操作记录
     */
    @Override
    public List<StockOptRecord> selectStockOptRecordList(StockOptRecord stockOptRecord)
    {
        return stockOptRecordMapper.selectStockOptRecordList(stockOptRecord);
    }

    /**
     * 新增库存操作记录
     * 
     * @param stockOptRecord 库存操作记录
     * @return 结果
     */
    @Override
    public int insertStockOptRecord(StockOptRecord stockOptRecord)
    {
        return stockOptRecordMapper.insertStockOptRecord(stockOptRecord);
    }

    /**
     * 修改库存操作记录
     * 
     * @param stockOptRecord 库存操作记录
     * @return 结果
     */
    @Override
    public int updateStockOptRecord(StockOptRecord stockOptRecord)
    {
        return stockOptRecordMapper.updateStockOptRecord(stockOptRecord);
    }

    /**
     * 批量删除库存操作记录
     * 
     * @param ids 需要删除的库存操作记录主键
     * @return 结果
     */
    @Override
    public int deleteStockOptRecordByIds(Long[] ids)
    {
        return stockOptRecordMapper.deleteStockOptRecordByIds(ids);
    }

    /**
     * 删除库存操作记录信息
     * 
     * @param id 库存操作记录主键
     * @return 结果
     */
    @Override
    public int deleteStockOptRecordById(Long id)
    {
        return stockOptRecordMapper.deleteStockOptRecordById(id);
    }
}
