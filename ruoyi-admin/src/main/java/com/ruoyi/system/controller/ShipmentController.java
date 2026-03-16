package com.ruoyi.system.controller;

import java.util.List;
import javax.servlet.http.HttpServletResponse;

import com.ruoyi.system.domain.ShipDTO;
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
import com.ruoyi.system.domain.Shipment;
import com.ruoyi.system.service.IShipmentService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 出货管理记录Controller
 *
 * @author ruoyi
 * @date 2025-03-29
 */
@RestController
@RequestMapping("/system/shipment")
public class ShipmentController extends BaseController
{
    @Autowired
    private IShipmentService shipmentService;


    /**
     * 查询出货管理记录列表
     */
    @PreAuthorize("@ss.hasPermi('system:shipment:list')")
    @GetMapping("/list")
    public TableDataInfo list(Shipment shipment)
    {
        startPage();
        List<Shipment> list = shipmentService.selectShipmentList(shipment);
        return getDataTable(list);
    }

    /**
     * 导出出货管理记录列表
     */
    @PreAuthorize("@ss.hasPermi('system:shipment:export')")
    @Log(title = "出货管理记录", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, Shipment shipment)
    {
        List<Shipment> list = shipmentService.selectShipmentList(shipment);
        ExcelUtil<Shipment> util = new ExcelUtil<Shipment>(Shipment.class);
        util.exportExcel(response, list, "出货管理记录数据");
    }

    /**
     * 获取出货管理记录详细信息
     */
    @PreAuthorize("@ss.hasPermi('system:shipment:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(shipmentService.selectShipmentById(id));
    }

    /**
     * 新增出货管理记录
     */
    @PreAuthorize("@ss.hasPermi('system:shipment:add')")
    @Log(title = "出货管理记录", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody Shipment shipment)
    {
        return toAjax(shipmentService.insertShipment(shipment));
    }


    @Log(title = "出货", businessType = BusinessType.UPDATE)
    @PutMapping("/ship")
    public AjaxResult ship(@RequestBody ShipDTO shipDTO)
    {
        return toAjax(shipmentService.ship(shipDTO));
    }


    /**
     * 修改出货管理记录
     */
    @PreAuthorize("@ss.hasPermi('system:shipment:edit')")
    @Log(title = "出货管理记录", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody Shipment shipment)
    {
        return toAjax(shipmentService.updateShipment(shipment));
    }

    /**
     * 删除出货管理记录
     */
    @PreAuthorize("@ss.hasPermi('system:shipment:remove')")
    @Log(title = "出货管理记录", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(shipmentService.deleteShipmentByIds(ids));
    }
}
