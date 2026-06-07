package com.ruoyi.system.service.impl;

import java.util.Date;
import java.util.List;
import java.util.ArrayList;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.SecurityUtils;
import com.ruoyi.system.mapper.InventoryMapper;
import com.ruoyi.system.domain.Inventory;
import com.ruoyi.system.domain.StockOptRecord;
import com.ruoyi.system.service.IInventoryService;
import com.ruoyi.system.service.IStockOptRecordService;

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

    @Autowired
    private IStockOptRecordService stockOptRecordService;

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

    /**
     * 库存调整
     *
     * @param inventoryId 库存ID
     * @param quantity 调整数量（正数表示增加，负数表示减少）
     * @param remark 备注
     * @return 结果
     */
    @Override
    @Transactional
    public int adjustInventory(Long inventoryId, Long quantity, String remark)
    {
        // 参数验证
        if (inventoryId == null) {
            throw new ServiceException("库存ID不能为空");
        }
        if (quantity == null) {
            throw new ServiceException("调整数量不能为空");
        }
        if (quantity == 0) {
            throw new ServiceException("调整数量不能为0");
        }

        // 查询库存信息
        Inventory inventory = inventoryMapper.selectInventoryById(inventoryId);
        if (inventory == null) {
            throw new ServiceException("库存记录不存在");
        }

        // 记录操作前的库存数量
        Long qtyBefore = inventory.getNumber() != null ? inventory.getNumber() : 0L;

        // 计算操作后的库存数量
        Long qtyAfter = qtyBefore + quantity;

        // 检查调整后库存是否为负数
        if (qtyAfter < 0) {
            throw new ServiceException("调整后库存数量不能为负数，当前库存：" + qtyBefore + "，调整数量：" + quantity);
        }

        int result;
        // 如果调整后库存为0，则物理删除记录
        if (qtyAfter == 0) {
            result = inventoryMapper.deleteInventoryById(inventoryId);
        } else {
            // 更新库存数量
            inventory.setNumber(qtyAfter);
            result = inventoryMapper.updateInventory(inventory);
        }

        // 记录库存操作记录
        if (result > 0) {
            StockOptRecord record = new StockOptRecord();
            record.setStockId(inventoryId);
            record.setMaterialCode(inventory.getMaterialCode());
            record.setMaterialPartNumber(inventory.getMaterialPartNumber());
            record.setOptType(2); // 2表示调整
            record.setQuantity(quantity);
            record.setQtyPre(qtyBefore);
            record.setQtyPost(qtyAfter);
            record.setOptUser(SecurityUtils.getUsername());
            record.setRemark(remark);
            record.setGmtCreate(new Date());
            record.setGmtModified(new Date());
            stockOptRecordService.insertStockOptRecord(record);
        }

        return result;
    }

    /**
     * 批量导入库存调整
     *
     * @param dataList 批量操作数据列表
     * @return 处理结果列表
     */
    @Override
    @Transactional
    public List<com.ruoyi.system.domain.dto.InventoryBatchOperationDTO> batchImportInventoryAdjustment(List<com.ruoyi.system.domain.dto.InventoryBatchOperationDTO> dataList)
    {
        List<com.ruoyi.system.domain.dto.InventoryBatchOperationDTO> resultList = new ArrayList<>();

        for (com.ruoyi.system.domain.dto.InventoryBatchOperationDTO dto : dataList)
        {
            try
            {
                // 参数验证
                if (dto.getId() == null)
                {
                    dto.setImportResult("失败：库存ID不能为空");
                    continue;
                }
                if (dto.getQuantity() == null)
                {
                    dto.setImportResult("失败：调整数量不能为空");
                    continue;
                }
                if (dto.getQuantity() == 0)
                {
                    dto.setImportResult("失败：调整数量不能为0");
                    continue;
                }

                // 调用单个库存调整方法
                adjustInventory(dto.getId(), dto.getQuantity(), dto.getRemark());
                dto.setImportResult("成功");
            } catch (Exception e) {
                dto.setImportResult("失败：" + e.getMessage());
            } finally {
                resultList.add(dto);
            }
        }

        return resultList;
    }
}
