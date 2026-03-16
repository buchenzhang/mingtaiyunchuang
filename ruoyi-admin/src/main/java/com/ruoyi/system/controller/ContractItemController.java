package com.ruoyi.system.controller;

import java.util.List;
import javax.servlet.http.HttpServletResponse;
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
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.system.domain.ContractItem;
import com.ruoyi.system.service.IContractItemService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 合同明细项Controller
 * 
 * @author ruoyi
 * @date 2025-04-04
 */
@RestController
@RequestMapping("/system/item")
public class ContractItemController extends BaseController
{
    @Autowired
    private IContractItemService contractItemService;

    /**
     * 查询合同明细项列表
     */
    @PreAuthorize("@ss.hasPermi('system:item:list')")
    @GetMapping("/list")
    public TableDataInfo list(ContractItem contractItem)
    {
        startPage();
        List<ContractItem> list = contractItemService.selectContractItemList(contractItem);
        return getDataTable(list);
    }

    /**
     * 导出合同明细项列表
     */
    @PreAuthorize("@ss.hasPermi('system:item:export')")
    @Log(title = "合同明细项", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, ContractItem contractItem)
    {
        List<ContractItem> list = contractItemService.selectContractItemList(contractItem);
        ExcelUtil<ContractItem> util = new ExcelUtil<ContractItem>(ContractItem.class);
        util.exportExcel(response, list, "合同明细项数据");
    }

    /**
     * 获取合同明细项详细信息
     */
    @PreAuthorize("@ss.hasPermi('system:item:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(contractItemService.selectContractItemById(id));
    }

    /**
     * 新增合同明细项
     */
    @PreAuthorize("@ss.hasPermi('system:item:add')")
    @Log(title = "合同明细项", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody ContractItem contractItem)
    {
        return toAjax(contractItemService.insertContractItem(contractItem));
    }

    /**
     * 修改合同明细项
     */
    @PreAuthorize("@ss.hasPermi('system:item:edit')")
    @Log(title = "合同明细项", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody ContractItem contractItem)
    {
        return toAjax(contractItemService.updateContractItem(contractItem));
    }

    /**
     * 删除合同明细项
     */
    @PreAuthorize("@ss.hasPermi('system:item:remove')")
    @Log(title = "合同明细项", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(contractItemService.deleteContractItemByIds(ids));
    }
}
