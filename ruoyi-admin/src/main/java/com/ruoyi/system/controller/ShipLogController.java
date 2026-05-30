package com.ruoyi.system.controller;

import java.util.List;
import javax.servlet.http.HttpServletResponse;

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
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.system.domain.ShipLog;
import com.ruoyi.system.service.IShipLogService;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.common.core.page.TableDataInfo;

/**
 * 出货记录Controller
 *
 * @author ruoyi
 * @date 2025-04-05
 */
@RestController
@RequestMapping("/system/log")
public class ShipLogController extends BaseController
{
    @Autowired
    private IShipLogService shipLogService;

    /**
     * 查询开票信息
     * @param ids
     * @return
     */
    @GetMapping("/invoice/{ids}")
    public AjaxResult getInvoiceData(@PathVariable Long[] ids)
    {
        return success(shipLogService.getInvoiceData(ids));
    }

    /**
     * 查询出货记录列表
     */
    @PreAuthorize("@ss.hasPermi('system:log:list')")
    @GetMapping("/list")
    public TableDataInfo list(ShipLog shipLog)
    {
        // 处理日期参数格式：去除月份的前导零
        if (shipLog.getBeginFlowTime() != null && !shipLog.getBeginFlowTime().isEmpty()) {
            shipLog.setBeginFlowTime(removeMonthLeadingZero(shipLog.getBeginFlowTime()));
        }
        if (shipLog.getEndFlowTime() != null && !shipLog.getEndFlowTime().isEmpty()) {
            shipLog.setEndFlowTime(removeMonthLeadingZero(shipLog.getEndFlowTime()));
        }
        
        System.out.println(JSON.toJSONString(shipLog));
        startPage();
        List<ShipLog> list = shipLogService.selectShipLogList(shipLog);
        return getDataTable(list);
    }

    /**
     * 导出出货记录列表
     */
//    @PreAuthorize("@ss.hasPermi('system:log:export')")
    @Log(title = "出货记录", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, ShipLog shipLog)
    {
        // 处理日期参数格式：去除月份的前导零
        if (shipLog.getBeginFlowTime() != null && !shipLog.getBeginFlowTime().isEmpty()) {
            shipLog.setBeginFlowTime(removeMonthLeadingZero(shipLog.getBeginFlowTime()));
        }
        if (shipLog.getEndFlowTime() != null && !shipLog.getEndFlowTime().isEmpty()) {
            shipLog.setEndFlowTime(removeMonthLeadingZero(shipLog.getEndFlowTime()));
        }
        
        List<ShipLog> list = shipLogService.selectShipLogList(shipLog);
        ExcelUtil<ShipLog> util = new ExcelUtil<ShipLog>(ShipLog.class);
        util.exportExcel(response, list, "出货记录数据");
    }

    /**
     * 获取出货记录详细信息
     */
    @PreAuthorize("@ss.hasPermi('system:log:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(shipLogService.selectShipLogById(id));
    }

    /**
     * 新增出货记录
     */
    @PreAuthorize("@ss.hasPermi('system:log:add')")
    @Log(title = "出货记录", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody ShipLog shipLog)
    {
        return toAjax(shipLogService.insertShipLog(shipLog));
    }

    /**
     * 修改出货记录
     */
    @PreAuthorize("@ss.hasPermi('system:log:edit')")
    @Log(title = "出货记录", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody ShipLog shipLog)
    {
        return toAjax(shipLogService.updateShipLog(shipLog));
    }

    /**
     * 删除出货记录
     */
    @PreAuthorize("@ss.hasPermi('system:log:remove')")
    @Log(title = "出货记录", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(shipLogService.deleteShipLogByIds(ids));
    }

    /**
     * 去除月份参数中的前导零
     * 例如：2026年02月 -> 2026年2月
     * @param flowTime 原始日期字符串
     * @return 处理后的日期字符串
     */
    private String removeMonthLeadingZero(String flowTime) {
        if (flowTime == null || flowTime.isEmpty()) {
            return flowTime;
        }
        // 格式：yyyy年MM月 或 yyyy年M月
        // 提取年份和月份部分
        int yearEnd = flowTime.indexOf("年");
        int monthEnd = flowTime.indexOf("月");
        
        if (yearEnd > 0 && monthEnd > yearEnd) {
            String year = flowTime.substring(0, yearEnd);
            String month = flowTime.substring(yearEnd + 1, monthEnd);
            // 将月份转为整数再转回字符串，去除前导零
            int monthInt = Integer.parseInt(month);
            return year + "年" + monthInt + "月";
        }
        
        return flowTime;
    }
}
