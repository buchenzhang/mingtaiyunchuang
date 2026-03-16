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
import com.ruoyi.system.domain.ShipmentStatus;
import com.ruoyi.system.service.IShipmentStatusService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 生产看板Controller
 * 
 * @author ruoyi
 * @date 2025-04-20
 */
@RestController
@RequestMapping("/system/status")
public class ShipmentStatusController extends BaseController
{
    @Autowired
    private IShipmentStatusService shipmentStatusService;

    /**
     * 查询生产看板列表
     */
    @PreAuthorize("@ss.hasPermi('system:status:list')")
    @GetMapping("/list")
    public TableDataInfo list(ShipmentStatus shipmentStatus)
    {
        startPage();
        List<ShipmentStatus> list = shipmentStatusService.selectShipmentStatusList(shipmentStatus);
        return getDataTable(list);
    }

    /**
     * 导出生产看板列表
     */
    @PreAuthorize("@ss.hasPermi('system:status:export')")
    @Log(title = "生产看板", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, ShipmentStatus shipmentStatus)
    {
        List<ShipmentStatus> list = shipmentStatusService.selectShipmentStatusList(shipmentStatus);
        ExcelUtil<ShipmentStatus> util = new ExcelUtil<ShipmentStatus>(ShipmentStatus.class);
        util.exportExcel(response, list, "生产看板数据");
    }

    /**
     * 获取生产看板详细信息
     */
    @PreAuthorize("@ss.hasPermi('system:status:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(shipmentStatusService.selectShipmentStatusById(id));
    }

    /**
     * 新增生产看板
     */
    @PreAuthorize("@ss.hasPermi('system:status:add')")
    @Log(title = "生产看板", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody ShipmentStatus shipmentStatus)
    {
        return toAjax(shipmentStatusService.insertShipmentStatus(shipmentStatus));
    }

    /**
     * 修改生产看板
     */
    @PreAuthorize("@ss.hasPermi('system:status:edit')")
    @Log(title = "生产看板", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody ShipmentStatus shipmentStatus)
    {
        return toAjax(shipmentStatusService.updateShipmentStatus(shipmentStatus));
    }

    /**
     * 删除生产看板
     */
    @PreAuthorize("@ss.hasPermi('system:status:remove')")
    @Log(title = "生产看板", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(shipmentStatusService.deleteShipmentStatusByIds(ids));
    }
}
