package com.ruoyi.system.service;

import java.util.List;
import com.ruoyi.system.domain.ShipLog;
import com.ruoyi.system.domain.ShipLogInvoiceDTO;

/**
 * 出货记录Service接口
 *
 * @author ruoyi
 * @date 2025-04-05
 */
public interface IShipLogService
{
    /**
     * 查询出货记录
     *
     * @param id 出货记录主键
     * @return 出货记录
     */
    public ShipLog selectShipLogById(Long id);

    /**
     * 查询出货记录列表
     *
     * @param shipLog 出货记录
     * @return 出货记录集合
     */
    public List<ShipLog> selectShipLogList(ShipLog shipLog);

    /**
     * 新增出货记录
     *
     * @param shipLog 出货记录
     * @return 结果
     */
    public int insertShipLog(ShipLog shipLog);

    /**
     * 修改出货记录
     *
     * @param shipLog 出货记录
     * @return 结果
     */
    public int updateShipLog(ShipLog shipLog);

    /**
     * 批量删除出货记录
     *
     * @param ids 需要删除的出货记录主键集合
     * @return 结果
     */
    public int deleteShipLogByIds(Long[] ids);

    /**
     * 删除出货记录信息
     *
     * @param id 出货记录主键
     * @return 结果
     */
    public int deleteShipLogById(Long id);

    List<ShipLogInvoiceDTO> getInvoiceData(Long[] ids);
}
