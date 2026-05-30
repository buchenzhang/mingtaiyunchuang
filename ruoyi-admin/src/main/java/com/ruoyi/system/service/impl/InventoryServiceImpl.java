package com.ruoyi.system.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.system.mapper.InventoryMapper;
import com.ruoyi.system.domain.Inventory;
import com.ruoyi.system.service.IInventoryService;

/**
 * 库存管理Service业务层处理
 * 
 * @author ruoyi
 * @date 2025-04-04
 */
@Service
public class InventoryServiceImpl implements IInventoryService 
{
    @Autowired
    private InventoryMapper inventoryMapper;

    /**
     * 查询库存管理
     * 
     * @param id 库存管理主键
     * @return 库存管理
     */
    @Override
    public Inventory selectInventoryById(Long id)
    {
        return inventoryMapper.selectInventoryById(id);
    }

    /**
     * 查询库存管理列表
     * 
     * @param inventory 库存管理
     * @return 库存管理
     */
    @Override
    public List<Inventory> selectInventoryList(Inventory inventory)
    {
        return inventoryMapper.selectInventoryList(inventory);
    }

    /**
     * 新增库存管理
     * 
     * @param inventory 库存管理
     * @return 结果
     */
    @Override
    public int insertInventory(Inventory inventory)
    {
        // 验证物料编码不能为空
        if (!StringUtils.hasText(inventory.getMaterialCode())) {
            throw new ServiceException("物料编码不能为空");
        }
        
        // 验证物料料号+物料编码的唯一性
        Inventory existInventory = inventoryMapper.selectInventoryByMaterialPartNumberAndCode(
            inventory.getMaterialPartNumber(), 
            inventory.getMaterialCode()
        );
        if (existInventory != null) {
            throw new ServiceException("物料料号【" + inventory.getMaterialPartNumber() + "】与物料编码【" + inventory.getMaterialCode() + "】的组合已存在");
        }
        
        return inventoryMapper.insertInventory(inventory);
    }

    /**
     * 修改库存管理
     * 
     * @param inventory 库存管理
     * @return 结果
     */
    @Override
    public int updateInventory(Inventory inventory)
    {
        // 验证物料编码不能为空
        if (!StringUtils.hasText(inventory.getMaterialCode())) {
            throw new ServiceException("物料编码不能为空");
        }
        
        // 验证物料料号+物料编码的唯一性（排除当前记录）
        Inventory existInventory = inventoryMapper.selectInventoryByMaterialPartNumberAndCode(
            inventory.getMaterialPartNumber(), 
            inventory.getMaterialCode()
        );
        if (existInventory != null && !existInventory.getId().equals(inventory.getId())) {
            throw new ServiceException("物料料号【" + inventory.getMaterialPartNumber() + "】与物料编码【" + inventory.getMaterialCode() + "】的组合已存在");
        }
        
        return inventoryMapper.updateInventory(inventory);
    }

    /**
     * 批量删除库存管理
     * 
     * @param ids 需要删除的库存管理主键
     * @return 结果
     */
    @Override
    public int deleteInventoryByIds(Long[] ids)
    {
        return inventoryMapper.deleteInventoryByIds(ids);
    }

    /**
     * 删除库存管理信息
     * 
     * @param id 库存管理主键
     * @return 结果
     */
    @Override
    public int deleteInventoryById(Long id)
    {
        return inventoryMapper.deleteInventoryById(id);
    }

    /**
     * 根据物料料号和物料编码查询库存
     * 
     * @param materialPartNumber 物料料号
     * @param materialCode 物料编码
     * @return 库存管理
     */
    @Override
    public Inventory selectInventoryByMaterialPartNumberAndCode(String materialPartNumber, String materialCode)
    {
        return inventoryMapper.selectInventoryByMaterialPartNumberAndCode(materialPartNumber, materialCode);
    }
}
