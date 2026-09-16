package com.ruoyi.system.controller;

import java.util.List;
import javax.servlet.http.HttpServletResponse;
import javax.validation.Valid;

import com.alibaba.fastjson2.JSON;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.system.domain.Inventory;
import com.ruoyi.system.domain.dto.InventoryAdjustmentDTO;
import com.ruoyi.system.domain.dto.InventoryBatchOperationDTO;
import com.ruoyi.system.domain.dto.InventoryImportDTO;
import com.ruoyi.system.service.IInventoryService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 库存管理Controller
 *
 * @author ruoyi
 * @date 2025-04-04
 */
@RestController
@RequestMapping("/system/inventory")
public class InventoryController extends BaseController
{
    @Autowired
    private IInventoryService inventoryService;

    /**
     * 查询库存管理列表
     */
    @PreAuthorize("@ss.hasPermi('system:inventory:list')")
    @GetMapping("/list")
    public TableDataInfo list(Inventory inventory)
    {
        startPage();
        List<Inventory> list = inventoryService.selectInventoryList(inventory);
        return getDataTable(list);
    }

    /**
     * 导出库存管理列表
     */
    @PreAuthorize("@ss.hasPermi('system:inventory:export')")
    @Log(title = "库存管理", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, Inventory inventory)
    {
        List<Inventory> list = inventoryService.selectInventoryList(inventory);
        ExcelUtil<Inventory> util = new ExcelUtil<Inventory>(Inventory.class);
        util.exportExcel(response, list, "库存管理数据");
    }

    /**
     * 获取库存管理详细信息
     */
    @PreAuthorize("@ss.hasPermi('system:inventory:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(inventoryService.selectInventoryById(id));
    }

    /**
     * 新增库存管理
     */
    @PreAuthorize("@ss.hasPermi('system:inventory:add')")
    @Log(title = "库存管理", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody Inventory inventory)
    {
        return toAjax(inventoryService.insertInventory(inventory));
    }

    /**
     * 修改库存管理
     */
    @PreAuthorize("@ss.hasPermi('system:inventory:edit')")
    @Log(title = "库存管理", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody Inventory inventory)
    {
        return toAjax(inventoryService.updateInventory(inventory));
    }

    /**
     * 删除库存管理
     */
    @PreAuthorize("@ss.hasPermi('system:inventory:remove')")
    @Log(title = "库存管理", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(inventoryService.deleteInventoryByIds(ids));
    }

    /**
     * 库存调整
     */
    @PreAuthorize("@ss.hasPermi('system:inventory:edit')")
    @Log(title = "库存调整", businessType = BusinessType.UPDATE)
    @PostMapping("/adjust")
    public AjaxResult adjust(@Valid @RequestBody InventoryAdjustmentDTO dto)
    {
        return toAjax(inventoryService.adjustInventory(dto.getInventoryId(), dto.getQuantity(), dto.getRemark()));
    }

    /**
     * 获取批量操作模板
     */
    @PreAuthorize("@ss.hasPermi('system:inventory:edit')")
    @Log(title = "库存批量操作模板", businessType = BusinessType.EXPORT)
    @GetMapping("/batchTemplate")
    public void batchTemplate(HttpServletResponse response)
    {
        ExcelUtil<InventoryBatchOperationDTO> util = new ExcelUtil<>(InventoryBatchOperationDTO.class);
        util.importTemplateExcel(response, "批量操作模板");
    }

    /**
     * 批量导入库存调整
     */
    @PreAuthorize("@ss.hasPermi('system:inventory:edit')")
    @Log(title = "库存批量导入", businessType = BusinessType.IMPORT)
    @PostMapping("/batchImport")
    public void batchImport(HttpServletResponse response, MultipartFile file) throws Exception
    {
        ExcelUtil<InventoryBatchOperationDTO> util = new ExcelUtil<>(InventoryBatchOperationDTO.class);
        List<InventoryBatchOperationDTO> dataList = util.importExcel(file.getInputStream());
        logger.info("批量导入数据: {}", JSON.toJSONString(dataList));
        // 调用批量导入服务
        List<InventoryBatchOperationDTO> resultList = inventoryService.batchImportInventoryAdjustment(dataList);

        logger.info("批量导入结果: {}", JSON.toJSONString(resultList));

        // 生成带结果的Excel文件，直接写入response
        ExcelUtil<InventoryBatchOperationDTO> util2 = new ExcelUtil<InventoryBatchOperationDTO>(InventoryBatchOperationDTO.class);
        util2.exportExcel(response, resultList, "批量导入结果");

    }

    /**
     * 获取库存导入模板
     */
    @PreAuthorize("@ss.hasPermi('system:inventory:add')")
    @Log(title = "库存导入模板", businessType = BusinessType.EXPORT)
    @GetMapping("/importTemplate")
    public void importTemplate(HttpServletResponse response)
    {
        ExcelUtil<InventoryImportDTO> util = new ExcelUtil<>(InventoryImportDTO.class);
        util.importTemplateExcel(response, "库存导入模板");
    }

    /**
     * 批量导入库存
     */
    @PreAuthorize("@ss.hasPermi('system:inventory:add')")
    @Log(title = "库存批量导入", businessType = BusinessType.IMPORT)
    @PostMapping("/import")
    public void importInventory(HttpServletResponse response, MultipartFile file) throws Exception
    {
        ExcelUtil<InventoryImportDTO> util = new ExcelUtil<>(InventoryImportDTO.class);
        List<InventoryImportDTO> dataList = util.importExcel(file.getInputStream());
        logger.info("库存导入数据: {}", JSON.toJSONString(dataList));

        // 调用批量导入服务
        List<InventoryImportDTO> resultList = inventoryService.batchImportInventory(dataList);

        logger.info("库存导入结果: {}", JSON.toJSONString(resultList));

        // 生成带结果的Excel文件，直接写入response
        ExcelUtil<InventoryImportDTO> util2 = new ExcelUtil<InventoryImportDTO>(InventoryImportDTO.class);
        util2.exportExcel(response, resultList, "库存导入结果");
    }
}
