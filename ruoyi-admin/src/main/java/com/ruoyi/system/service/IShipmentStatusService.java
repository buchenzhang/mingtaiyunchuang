package com.ruoyi.system.service;

import java.util.List;
import com.ruoyi.system.domain.ShipmentStatus;

/**
 * 生产看板Service接口
 * 
 * @author ruoyi
 * @date 2025-04-20
 */
public interface IShipmentStatusService 
{
    /**
     * 查询生产看板
     * 
     * @param id 生产看板主键
     * @return 生产看板
     */
    public ShipmentStatus selectShipmentStatusById(Long id);

    /**
     * 查询生产看板列表
     * 
     * @param shipmentStatus 生产看板
     * @return 生产看板集合
     */
    public List<ShipmentStatus> selectShipmentStatusList(ShipmentStatus shipmentStatus);

    /**
     * 新增生产看板
     * 
     * @param shipmentStatus 生产看板
     * @return 结果
     */
    public int insertShipmentStatus(ShipmentStatus shipmentStatus);

    /**
     * 修改生产看板
     * 
     * @param shipmentStatus 生产看板
     * @return 结果
     */
    public int updateShipmentStatus(ShipmentStatus shipmentStatus);

    /**
     * 批量删除生产看板
     * 
     * @param ids 需要删除的生产看板主键集合
     * @return 结果
     */
    public int deleteShipmentStatusByIds(Long[] ids);

    /**
     * 删除生产看板信息
     * 
     * @param id 生产看板主键
     * @return 结果
     */
    public int deleteShipmentStatusById(Long id);
}
