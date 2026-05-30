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
import com.ruoyi.system.domain.ShipmentDetail;
import com.ruoyi.system.service.IShipmentDetailService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 出货记录明细Controller
 * 
 * @author ruoyi
 * @date 2026-05-30
 */
@RestController
@RequestMapping("/system/detail")
public class ShipmentDetailController extends BaseController
{
    @Autowired
    private IShipmentDetailService shipmentDetailService;

    /**
     * 查询出货记录明细列表
     */
    @PreAuthorize("@ss.hasPermi('system:detail:list')")
    @GetMapping("/list")
    public TableDataInfo list(ShipmentDetail shipmentDetail)
    {
        startPage();
        List<ShipmentDetail> list = shipmentDetailService.selectShipmentDetailList(shipmentDetail);
        return getDataTable(list);
    }

    /**
     * 导出出货记录明细列表
     */
    @PreAuthorize("@ss.hasPermi('system:detail:export')")
    @Log(title = "出货记录明细", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, ShipmentDetail shipmentDetail)
    {
        List<ShipmentDetail> list = shipmentDetailService.selectShipmentDetailList(shipmentDetail);
        ExcelUtil<ShipmentDetail> util = new ExcelUtil<ShipmentDetail>(ShipmentDetail.class);
        util.exportExcel(response, list, "出货记录明细数据");
    }

    /**
     * 获取出货记录明细详细信息
     */
    @PreAuthorize("@ss.hasPermi('system:detail:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(shipmentDetailService.selectShipmentDetailById(id));
    }

    /**
     * 新增出货记录明细
     */
    @PreAuthorize("@ss.hasPermi('system:detail:add')")
    @Log(title = "出货记录明细", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody ShipmentDetail shipmentDetail)
    {
        return toAjax(shipmentDetailService.insertShipmentDetail(shipmentDetail));
    }

    /**
     * 修改出货记录明细
     */
    @PreAuthorize("@ss.hasPermi('system:detail:edit')")
    @Log(title = "出货记录明细", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody ShipmentDetail shipmentDetail)
    {
        return toAjax(shipmentDetailService.updateShipmentDetail(shipmentDetail));
    }

    /**
     * 删除出货记录明细
     */
    @PreAuthorize("@ss.hasPermi('system:detail:remove')")
    @Log(title = "出货记录明细", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(shipmentDetailService.deleteShipmentDetailByIds(ids));
    }
}
