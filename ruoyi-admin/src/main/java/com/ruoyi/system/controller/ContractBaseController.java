package com.ruoyi.system.controller;

import java.util.List;
import javax.servlet.http.HttpServletResponse;

import com.ruoyi.system.domain.ContractDTO;
import com.ruoyi.system.domain.ContractItem;
import com.ruoyi.system.service.IContractItemService;
import com.ruoyi.system.utils.ChineseAmountUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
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
import com.ruoyi.system.domain.ContractBase;
import com.ruoyi.system.service.IContractBaseService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 合同基础信息Controller
 *
 * @author ruoyi
 * @date 2025-04-04
 */
@RestController
@RequestMapping("/system/base")
public class ContractBaseController extends BaseController
{
    @Autowired
    private IContractBaseService contractBaseService;
    @Autowired
    private IContractItemService contractItemService;


    @PostMapping("/saveContract")
    @Transactional(rollbackFor = Exception.class)
    public AjaxResult saveContract(@RequestBody ContractDTO contractDTO)
    {
        System.out.println(contractDTO.toString());
        ContractBase contractBase = new ContractBase();
        BeanUtils.copyProperties(contractDTO, contractBase);
        String amountToChinese = ChineseAmountUtils.amountToChinese(contractDTO.getTotalAmount());
        contractBase.setTotalAmountCh(amountToChinese);

        contractBaseService.insertContractBase(contractBase);
        ContractBase save = contractBaseService.selectContractItemByContractNumber(contractBase.getContractNumber());
        for (ContractItem item : contractDTO.getContractItems()) {
            item.setContractId(save.getId());
            contractItemService.insertContractItem(item);
        }
        return success();
    }

    /**
     * 查询合同基础信息列表
     */
    @PreAuthorize("@ss.hasPermi('system:base:list')")
    @GetMapping("/list")
    public TableDataInfo list(ContractBase contractBase)
    {
        startPage();
        List<ContractBase> list = contractBaseService.selectContractBaseList(contractBase);
        return getDataTable(list);
    }

    /**
     * 导出合同基础信息列表
     */
    @PreAuthorize("@ss.hasPermi('system:base:export')")
    @Log(title = "合同基础信息", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, ContractBase contractBase)
    {
        List<ContractBase> list = contractBaseService.selectContractBaseList(contractBase);
        ExcelUtil<ContractBase> util = new ExcelUtil<ContractBase>(ContractBase.class);
        util.exportExcel(response, list, "合同基础信息数据");
    }

    /**
     * 获取合同基础信息详细信息
     */
    @PreAuthorize("@ss.hasPermi('system:base:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(contractBaseService.selectContractBaseById(id));
    }

    /**
     * 新增合同基础信息
     */
    @PreAuthorize("@ss.hasPermi('system:base:add')")
    @Log(title = "合同基础信息", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody ContractBase contractBase)
    {
        return toAjax(contractBaseService.insertContractBase(contractBase));
    }

    /**
     * 修改合同基础信息
     */
    @PreAuthorize("@ss.hasPermi('system:base:edit')")
    @Log(title = "合同基础信息", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody ContractBase contractBase)
    {
        return toAjax(contractBaseService.updateContractBase(contractBase));
    }

    /**
     * 删除合同基础信息
     */
    @PreAuthorize("@ss.hasPermi('system:base:remove')")
    @Log(title = "合同基础信息", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(contractBaseService.deleteContractBaseByIds(ids));
    }
}
