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
import com.ruoyi.system.enums.WarehouseTypeEnum;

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

        // 验证仓类型不能为空
        if (!StringUtils.hasText(inventory.getWarehouseType())) {
            throw new ServiceException("仓类型不能为空");
        }

        // 验证仓类型是否有效
        if (!WarehouseTypeEnum.isValid(inventory.getWarehouseType())) {
            throw new ServiceException("仓类型无效，只能是：1-电子仓，2-机构仓，3-外协仓");
        }

        // 验证每盘数不能为空
        if (inventory.getMeiPanShu() == null) {
            throw new ServiceException("每盘数不能为空");
        }

        // 验证唯一键：仓类型+物料编码+物料料号+每盘数
        Inventory existInventory = inventoryMapper.selectInventoryByUniqueKey(
            inventory.getWarehouseType(),
            inventory.getMaterialCode(),
            inventory.getMaterialPartNumber(),
            inventory.getMeiPanShu()
        );
        if (existInventory != null) {
            throw new ServiceException("该仓类型、物料编码、物料料号、每盘数的组合已存在");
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

        // 验证仓类型不能为空
        if (!StringUtils.hasText(inventory.getWarehouseType())) {
            throw new ServiceException("仓类型不能为空");
        }

        // 验证仓类型是否有效
        if (!WarehouseTypeEnum.isValid(inventory.getWarehouseType())) {
            throw new ServiceException("仓类型无效，只能是：1-电子仓，2-机构仓，3-外协仓");
        }

        // 验证每盘数不能为空
        if (inventory.getMeiPanShu() == null) {
            throw new ServiceException("每盘数不能为空");
        }

        // 验证唯一键：仓类型+物料编码+物料料号+每盘数（排除当前记录）
        Inventory existInventory = inventoryMapper.selectInventoryByUniqueKey(
            inventory.getWarehouseType(),
            inventory.getMaterialCode(),
            inventory.getMaterialPartNumber(),
            inventory.getMeiPanShu()
        );
        if (existInventory != null && !existInventory.getId().equals(inventory.getId())) {
            throw new ServiceException("该仓类型、物料编码、物料料号、每盘数的组合已存在");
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
     * 根据唯一键查询库存（仓类型+物料编码+物料料号+每盘数）
     *
     * @param warehouseType 仓类型
     * @param materialCode 物料编码
     * @param materialPartNumber 物料料号
     * @param meiPanShu 每盘数
     * @return 库存管理
     */
    @Override
    public Inventory selectInventoryByUniqueKey(String warehouseType, String materialCode, String materialPartNumber, Long meiPanShu)
    {
        return inventoryMapper.selectInventoryByUniqueKey(warehouseType, materialCode, materialPartNumber, meiPanShu);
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

        // 记录操作前的盘数
        Long qtyBefore = inventory.getPanShu() != null ? inventory.getPanShu() : 0L;

        // 计算操作后的盘数
        Long qtyAfter = qtyBefore + quantity;

        // 检查调整后盘数是否为负数
        if (qtyAfter < 0) {
            throw new ServiceException("调整后盘数不能为负数，当前盘数：" + qtyBefore + "，调整数量：" + quantity);
        }

        int result;
        // 如果调整后盘数为0，则物理删除记录
        if (qtyAfter == 0) {
            result = inventoryMapper.deleteInventoryById(inventoryId);
        } else {
            // 更新盘数
            inventory.setPanShu(qtyAfter);
            result = inventoryMapper.updateInventory(inventory);
        }

        // 记录库存操作记录
        if (result > 0) {
            StockOptRecord record = new StockOptRecord();
            record.setStockId(inventoryId);
            record.setMaterialCode(inventory.getMaterialCode());
            record.setMaterialPartNumber(inventory.getMaterialPartNumber());
            record.setWarehouseType(inventory.getWarehouseType());
            record.setMeiPanShu(inventory.getMeiPanShu());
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
                if (!StringUtils.hasText(dto.getWarehouseType()))
                {
                    dto.setImportResult("失败：仓类型不能为空");
                    continue;
                }
                
                // 验证仓类型是否有效
                if (!WarehouseTypeEnum.isValid(dto.getWarehouseType()))
                {
                    dto.setImportResult("失败：仓类型无效，只能是：1-电子仓，2-机构仓，3-外协仓");
                    continue;
                }
                
                if (!StringUtils.hasText(dto.getMaterialCode()))
                {
                    dto.setImportResult("失败：物料编码不能为空");
                    continue;
                }
                
                if (dto.getMeiPanShu() == null)
                {
                    dto.setImportResult("失败：每盘数不能为空");
                    continue;
                }
                
                if (dto.getQuantity() == null)
                {
                    dto.setImportResult("失败：盘数不能为空");
                    continue;
                }
                
                if (dto.getQuantity() == 0)
                {
                    dto.setImportResult("失败：盘数不能为0");
                    continue;
                }
                
                // 根据盘数正负判断入库还是出库
                if (dto.getQuantity() > 0) {
                    // 入库操作
                    handleInbound(dto);
                } else {
                    // 出库操作
                    handleOutbound(dto);
                }
                
                dto.setImportResult("成功");
            } catch (Exception e) {
                dto.setImportResult("失败：" + e.getMessage());
            } finally {
                resultList.add(dto);
            }
        }

        return resultList;
    }
    
    /**
     * 处理入库操作
     * 检查唯一键是否存在，存在则累加盘数，不存在则新增
     */
    private void handleInbound(com.ruoyi.system.domain.dto.InventoryBatchOperationDTO dto)
    {
        // 根据唯一键查询是否存在
        Inventory existInventory = inventoryMapper.selectInventoryByUniqueKey(
            dto.getWarehouseType(),
            dto.getMaterialCode(),
            dto.getMaterialPartNumber(),
            dto.getMeiPanShu()
        );
        
        if (existInventory != null) {
            // 存在则累加盘数
            Long newPanShu = existInventory.getPanShu() + dto.getQuantity();
            existInventory.setPanShu(newPanShu);
            inventoryMapper.updateInventory(existInventory);
            
            // 记录操作日志
            recordStockOpt(existInventory.getId(), existInventory.getMaterialCode(), 
                existInventory.getMaterialPartNumber(), existInventory.getWarehouseType(),
                existInventory.getMeiPanShu(), dto.getQuantity(), 
                existInventory.getPanShu() - dto.getQuantity(), newPanShu, 
                "批量入库", dto.getRemark());
        } else {
            // 不存在则新增
            Inventory newInventory = new Inventory();
            newInventory.setWarehouseType(dto.getWarehouseType());
            newInventory.setMaterialCode(dto.getMaterialCode());
            newInventory.setMaterialPartNumber(dto.getMaterialPartNumber());
            newInventory.setMeiPanShu(dto.getMeiPanShu());
            newInventory.setPanShu(dto.getQuantity());
            newInventory.setRemarks(dto.getRemark());
            
            inventoryMapper.insertInventory(newInventory);
            
            // 记录操作日志
            recordStockOpt(newInventory.getId(), newInventory.getMaterialCode(), 
                newInventory.getMaterialPartNumber(), newInventory.getWarehouseType(),
                newInventory.getMeiPanShu(), dto.getQuantity(), 
                0L, newInventory.getPanShu(), 
                "批量入库", dto.getRemark());
        }
    }
    
    /**
     * 处理出库操作
     * 检查库存是否充足，不允许库存为0或负数
     */
    private void handleOutbound(com.ruoyi.system.domain.dto.InventoryBatchOperationDTO dto)
    {
        // 根据唯一键查询是否存在
        Inventory existInventory = inventoryMapper.selectInventoryByUniqueKey(
            dto.getWarehouseType(),
            dto.getMaterialCode(),
            dto.getMaterialPartNumber(),
            dto.getMeiPanShu()
        );
        
        if (existInventory == null) {
            throw new ServiceException("库存不存在，无法出库");
        }
        
        Long currentPanShu = existInventory.getPanShu() != null ? existInventory.getPanShu() : 0L;
        
        // 出库数量必须为正数，但实际扣减时用负数
        Long outQuantity = Math.abs(dto.getQuantity());
        
        // 检查库存是否充足
        if (currentPanShu < outQuantity) {
            throw new ServiceException("库存不足，当前盘数：" + currentPanShu + "，出库盘数：" + outQuantity);
        }
        
        Long newPanShu = currentPanShu - outQuantity;
        
        int result;
        // 如果出库后盘数为0，则物理删除
        if (newPanShu == 0) {
            result = inventoryMapper.deleteInventoryById(existInventory.getId());
        } else {
            existInventory.setPanShu(newPanShu);
            result = inventoryMapper.updateInventory(existInventory);
        }
        
        if (result > 0) {
            // 记录操作日志
            recordStockOpt(existInventory.getId(), existInventory.getMaterialCode(), 
                existInventory.getMaterialPartNumber(), existInventory.getWarehouseType(),
                existInventory.getMeiPanShu(), -outQuantity, 
                currentPanShu, newPanShu, 
                "批量出库", dto.getRemark());
        }
    }
    
    /**
     * 记录库存操作日志
     */
    private void recordStockOpt(Long stockId, String materialCode, String materialPartNumber,
                                 String warehouseType, Long meiPanShu,
                                 Long quantity, Long qtyPre, Long qtyPost,
                                 String optTypeStr, String remark)
    {
        StockOptRecord record = new StockOptRecord();
        record.setStockId(stockId);
        record.setMaterialCode(materialCode);
        record.setMaterialPartNumber(materialPartNumber);
        record.setWarehouseType(warehouseType);
        record.setMeiPanShu(meiPanShu);
        record.setOptType(2); // 2表示调整
        record.setQuantity(quantity);
        record.setQtyPre(qtyPre);
        record.setQtyPost(qtyPost);
        record.setOptUser(SecurityUtils.getUsername());
        record.setRemark(remark != null ? remark : optTypeStr);
        record.setGmtCreate(new Date());
        record.setGmtModified(new Date());
        stockOptRecordService.insertStockOptRecord(record);
    }

    /**
     * 批量导入库存
     *
     * @param dataList 库存数据列表
     * @return 处理结果列表
     */
    @Override
    @Transactional
    public List<com.ruoyi.system.domain.dto.InventoryImportDTO> batchImportInventory(List<com.ruoyi.system.domain.dto.InventoryImportDTO> dataList)
    {
        List<com.ruoyi.system.domain.dto.InventoryImportDTO> resultList = new ArrayList<>();

        for (com.ruoyi.system.domain.dto.InventoryImportDTO dto : dataList)
        {
            try
            {
                // 参数验证
                if (!StringUtils.hasText(dto.getMaterialCode()))
                {
                    dto.setImportResult("失败：物料编码不能为空");
                    continue;
                }
                
                if (!StringUtils.hasText(dto.getWarehouseType()))
                {
                    dto.setImportResult("失败：仓类型不能为空");
                    continue;
                }
                
                // 验证仓类型是否有效
                if (!WarehouseTypeEnum.isValid(dto.getWarehouseType()))
                {
                    dto.setImportResult("失败：仓类型无效，只能是：1-电子仓，2-机构仓，3-外协仓");
                    continue;
                }
                
                if (dto.getMeiPanShu() == null)
                {
                    dto.setImportResult("失败：每盘数不能为空");
                    continue;
                }
                
                // 验证唯一键：仓类型+物料编码+物料料号+每盘数
                Inventory existInventory = inventoryMapper.selectInventoryByUniqueKey(
                    dto.getWarehouseType(),
                    dto.getMaterialCode(),
                    dto.getMaterialPartNumber(),
                    dto.getMeiPanShu()
                );
                if (existInventory != null) {
                    dto.setImportResult("失败：该仓类型、物料编码、物料料号、每盘数的组合已存在");
                    continue;
                }
                
                // 创建新的库存记录
                Inventory newInventory = new Inventory();
                newInventory.setName(dto.getName());
                newInventory.setWarehouseType(dto.getWarehouseType());
                newInventory.setMaterialCode(dto.getMaterialCode());
                newInventory.setMaterialPartNumber(dto.getMaterialPartNumber());
                newInventory.setSpecification(dto.getSpecification());
                newInventory.setPackages(dto.getPackages());
                newInventory.setMeiPanShu(dto.getMeiPanShu());
                newInventory.setPanShu(dto.getPanShu() != null ? dto.getPanShu() : 0L);
                newInventory.setRemarks(dto.getRemarks());
                
                int result = inventoryMapper.insertInventory(newInventory);
                
                if (result > 0) {
                    // 记录操作日志
                    recordStockOpt(newInventory.getId(), newInventory.getMaterialCode(), 
                        newInventory.getMaterialPartNumber(), newInventory.getWarehouseType(),
                        newInventory.getMeiPanShu(), newInventory.getPanShu(), 
                        0L, newInventory.getPanShu(), 
                        "批量导入", dto.getRemarks());
                    dto.setImportResult("成功");
                } else {
                    dto.setImportResult("失败：插入数据库失败");
                }
            } catch (Exception e) {
                dto.setImportResult("失败：" + e.getMessage());
            } finally {
                resultList.add(dto);
            }
        }

        return resultList;
    }
}
