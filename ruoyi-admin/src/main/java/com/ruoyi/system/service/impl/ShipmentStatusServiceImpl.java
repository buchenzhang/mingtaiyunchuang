package com.ruoyi.system.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.system.mapper.ShipmentStatusMapper;
import com.ruoyi.system.domain.ShipmentStatus;
import com.ruoyi.system.service.IShipmentStatusService;

/**
 * 生产看板Service业务层处理
 * 
 * @author ruoyi
 * @date 2025-04-20
 */
@Service
public class ShipmentStatusServiceImpl implements IShipmentStatusService 
{
    @Autowired
    private ShipmentStatusMapper shipmentStatusMapper;

    /**
     * 查询生产看板
     * 
     * @param id 生产看板主键
     * @return 生产看板
     */
    @Override
    public ShipmentStatus selectShipmentStatusById(Long id)
    {
        return shipmentStatusMapper.selectShipmentStatusById(id);
    }

    /**
     * 查询生产看板列表
     * 
     * @param shipmentStatus 生产看板
     * @return 生产看板
     */
    @Override
    public List<ShipmentStatus> selectShipmentStatusList(ShipmentStatus shipmentStatus)
    {
        return shipmentStatusMapper.selectShipmentStatusList(shipmentStatus);
    }

    /**
     * 新增生产看板
     * 
     * @param shipmentStatus 生产看板
     * @return 结果
     */
    @Override
    public int insertShipmentStatus(ShipmentStatus shipmentStatus)
    {
        return shipmentStatusMapper.insertShipmentStatus(shipmentStatus);
    }

    /**
     * 修改生产看板
     * 
     * @param shipmentStatus 生产看板
     * @return 结果
     */
    @Override
    public int updateShipmentStatus(ShipmentStatus shipmentStatus)
    {
        return shipmentStatusMapper.updateShipmentStatus(shipmentStatus);
    }

    /**
     * 批量删除生产看板
     * 
     * @param ids 需要删除的生产看板主键
     * @return 结果
     */
    @Override
    public int deleteShipmentStatusByIds(Long[] ids)
    {
        return shipmentStatusMapper.deleteShipmentStatusByIds(ids);
    }

    /**
     * 删除生产看板信息
     * 
     * @param id 生产看板主键
     * @return 结果
     */
    @Override
    public int deleteShipmentStatusById(Long id)
    {
        return shipmentStatusMapper.deleteShipmentStatusById(id);
    }
}
