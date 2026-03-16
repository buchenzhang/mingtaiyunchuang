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
import com.ruoyi.system.domain.AuditResult;
import com.ruoyi.system.service.IAuditResultService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 审计结果Controller
 *
 * @author ruoyi
 * @date 2025-04-04
 */
@RestController
@RequestMapping("/system/result")
public class AuditResultController extends BaseController
{
    @Autowired
    private IAuditResultService auditResultService;

    /**
     * 查询审计结果列表
     */
    @PreAuthorize("@ss.hasPermi('system:result:list')")
    @GetMapping("/list")
    public TableDataInfo list(AuditResult auditResult)
    {
        System.out.println(auditResult);
        startPage();
        List<AuditResult> list = auditResultService.selectAuditResultList(auditResult);



        return getDataTable(list);
    }

    /**
     * 导出审计结果列表
     */
    @PreAuthorize("@ss.hasPermi('system:result:export')")
    @Log(title = "审计结果", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, AuditResult auditResult)
    {
        List<AuditResult> list = auditResultService.selectAuditResultList(auditResult);
        ExcelUtil<AuditResult> util = new ExcelUtil<AuditResult>(AuditResult.class);
        util.exportExcel(response, list, "审计结果数据");
    }

    /**
     * 获取审计结果详细信息
     */
    @PreAuthorize("@ss.hasPermi('system:result:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(auditResultService.selectAuditResultById(id));
    }

    /**
     * 新增审计结果
     */
    @PreAuthorize("@ss.hasPermi('system:result:add')")
    @Log(title = "审计结果", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody AuditResult auditResult)
    {
        return toAjax(auditResultService.insertAuditResult(auditResult));
    }

    /**
     * 修改审计结果
     */
    @PreAuthorize("@ss.hasPermi('system:result:edit')")
    @Log(title = "审计结果", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody AuditResult auditResult)
    {
        return toAjax(auditResultService.updateAuditResult(auditResult));
    }

    /**
     * 删除审计结果
     */
    @PreAuthorize("@ss.hasPermi('system:result:remove')")
    @Log(title = "审计结果", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(auditResultService.deleteAuditResultByIds(ids));
    }
}
