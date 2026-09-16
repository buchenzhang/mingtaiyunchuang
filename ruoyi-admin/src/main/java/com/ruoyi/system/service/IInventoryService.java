package com.ruoyi.system.service;

import java.util.List;
import com.ruoyi.system.domain.Inventory;

/**
 * 库存管理Service接口
 * 
 * @author ruoyi
 * @date 2025-04-04
 */
public interface IInventoryService 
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
     * 批量删除库存管理
     * 
     * @param ids 需要删除的库存管理主键集合
     * @return 结果
     */
    public int deleteInventoryByIds(Long[] ids);

    /**
     * 删除库存管理信息
     * 
     * @param id 库存管理主键
     * @return 结果
     */
    public int deleteInventoryById(Long id);

    /**
     * 根据物料料号和物料编码查询库存
     * 
     * @param materialPartNumber 物料料号
     * @param materialCode 物料编码
     * @return 库存管理
     */
    public Inventory selectInventoryByMaterialPartNumberAndCode(String materialPartNumber, String materialCode);

    /**
     * 根据唯一键查询库存（仓类型+物料编码+物料料号+每盘数）
     * 
     * @param warehouseType 仓类型
     * @param materialCode 物料编码
     * @param materialPartNumber 物料料号
     * @param meiPanShu 每盘数
     * @return 库存管理
     */
    public Inventory selectInventoryByUniqueKey(String warehouseType, String materialCode, String materialPartNumber, Long meiPanShu);

    /**
     * 库存调整
     * 
     * @param inventoryId 库存ID
     * @param quantity 调整数量（正数表示增加，负数表示减少）
     * @param remark 备注
     * @return 结果
     */
    public int adjustInventory(Long inventoryId, Long quantity, String remark);

    /**
     * 批量导入库存调整
     * 
     * @param dataList 批量操作数据列表
     * @return 处理结果列表
     */
    public java.util.List<com.ruoyi.system.domain.dto.InventoryBatchOperationDTO> batchImportInventoryAdjustment(java.util.List<com.ruoyi.system.domain.dto.InventoryBatchOperationDTO> dataList);

    /**
     * 批量导入库存
     * 
     * @param dataList 库存数据列表
     * @return 处理结果列表
     */
    public java.util.List<com.ruoyi.system.domain.dto.InventoryImportDTO> batchImportInventory(java.util.List<com.ruoyi.system.domain.dto.InventoryImportDTO> dataList);
}
