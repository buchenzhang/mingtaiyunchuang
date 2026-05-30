package com.ruoyi.system.mapper;

import java.util.List;
import com.ruoyi.system.domain.StockOptRecord;

/**
 * 库存操作记录Mapper接口
 * 
 * @author ruoyi
 * @date 2026-05-30
 */
public interface StockOptRecordMapper 
{
    /**
     * 查询库存操作记录
     * 
     * @param id 库存操作记录主键
     * @return 库存操作记录
     */
    public StockOptRecord selectStockOptRecordById(Long id);

    /**
     * 查询库存操作记录列表
     * 
     * @param stockOptRecord 库存操作记录
     * @return 库存操作记录集合
     */
    public List<StockOptRecord> selectStockOptRecordList(StockOptRecord stockOptRecord);

    /**
     * 新增库存操作记录
     * 
     * @param stockOptRecord 库存操作记录
     * @return 结果
     */
    public int insertStockOptRecord(StockOptRecord stockOptRecord);

    /**
     * 修改库存操作记录
     * 
     * @param stockOptRecord 库存操作记录
     * @return 结果
     */
    public int updateStockOptRecord(StockOptRecord stockOptRecord);

    /**
     * 删除库存操作记录
     * 
     * @param id 库存操作记录主键
     * @return 结果
     */
    public int deleteStockOptRecordById(Long id);

    /**
     * 批量删除库存操作记录
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteStockOptRecordByIds(Long[] ids);
}
