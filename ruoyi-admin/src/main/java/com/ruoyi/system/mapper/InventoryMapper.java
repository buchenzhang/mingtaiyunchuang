package com.ruoyi.system.mapper;

import java.util.List;
import org.apache.ibatis.annotations.Param;
import com.ruoyi.system.domain.Inventory;

/**
 * 库存管理Mapper接口
 * 
 * @author ruoyi
 * @date 2025-04-04
 */
public interface InventoryMapper 
{
    /**
     * 查询库存管理
     * 
     * @param id 库存管理主键
     * @return 库存管理
     */
    public Inventory selectInventoryById(Long id);

    /**
     * 查询库存管理列表
     * 
     * @param inventory 库存管理
     * @return 库存管理集合
     */
    public List<Inventory> selectInventoryList(Inventory inventory);

    /**
     * 新增库存管理
     * 
     * @param inventory 库存管理
     * @return 结果
     */
    public int insertInventory(Inventory inventory);

    /**
     * 修改库存管理
     * 
     * @param inventory 库存管理
     * @return 结果
     */
    public int updateInventory(Inventory inventory);

    /**
     * 删除库存管理
     * 
     * @param id 库存管理主键
     * @return 结果
     */
    public int deleteInventoryById(Long id);

    /**
     * 批量删除库存管理
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteInventoryByIds(Long[] ids);

    /**
     * 根据物料料号和物料编码查询库存
     * 
     * @param materialPartNumber 物料料号
     * @param materialCode 物料编码
     * @return 库存管理
     */
    public Inventory selectInventoryByMaterialPartNumberAndCode(@Param("materialPartNumber") String materialPartNumber, @Param("materialCode") String materialCode);
}
