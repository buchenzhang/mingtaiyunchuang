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
import com.ruoyi.system.domain.SysDeptCopy;
import com.ruoyi.system.service.ISysDeptCopyService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 部门镜像Controller
 * 
 * @author ruoyi
 * @date 2025-03-24
 */
@RestController
@RequestMapping("/system/copy")
public class SysDeptCopyController extends BaseController
{
    @Autowired
    private ISysDeptCopyService sysDeptCopyService;

    /**
     * 查询部门镜像列表
     */
    @PreAuthorize("@ss.hasPermi('system:copy:list')")
    @GetMapping("/list")
    public TableDataInfo list(SysDeptCopy sysDeptCopy)
    {
        startPage();
        List<SysDeptCopy> list = sysDeptCopyService.selectSysDeptCopyList(sysDeptCopy);
        return getDataTable(list);
    }

    /**
     * 导出部门镜像列表
     */
    @PreAuthorize("@ss.hasPermi('system:copy:export')")
    @Log(title = "部门镜像", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, SysDeptCopy sysDeptCopy)
    {
        List<SysDeptCopy> list = sysDeptCopyService.selectSysDeptCopyList(sysDeptCopy);
        ExcelUtil<SysDeptCopy> util = new ExcelUtil<SysDeptCopy>(SysDeptCopy.class);
        util.exportExcel(response, list, "部门镜像数据");
    }

    /**
     * 获取部门镜像详细信息
     */
    @PreAuthorize("@ss.hasPermi('system:copy:query')")
    @GetMapping(value = "/{deptId}")
    public AjaxResult getInfo(@PathVariable("deptId") Long deptId)
    {
        return success(sysDeptCopyService.selectSysDeptCopyByDeptId(deptId));
    }

    /**
     * 新增部门镜像
     */
    @PreAuthorize("@ss.hasPermi('system:copy:add')")
    @Log(title = "部门镜像", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody SysDeptCopy sysDeptCopy)
    {
        return toAjax(sysDeptCopyService.insertSysDeptCopy(sysDeptCopy));
    }

    /**
     * 修改部门镜像
     */
    @PreAuthorize("@ss.hasPermi('system:copy:edit')")
    @Log(title = "部门镜像", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody SysDeptCopy sysDeptCopy)
    {
        return toAjax(sysDeptCopyService.updateSysDeptCopy(sysDeptCopy));
    }

    /**
     * 删除部门镜像
     */
    @PreAuthorize("@ss.hasPermi('system:copy:remove')")
    @Log(title = "部门镜像", businessType = BusinessType.DELETE)
	@DeleteMapping("/{deptIds}")
    public AjaxResult remove(@PathVariable Long[] deptIds)
    {
        return toAjax(sysDeptCopyService.deleteSysDeptCopyByDeptIds(deptIds));
    }
}
