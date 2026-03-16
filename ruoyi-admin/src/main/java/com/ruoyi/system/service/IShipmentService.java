package com.ruoyi.system.service;

import java.util.List;

import com.ruoyi.system.domain.ShipDTO;
import com.ruoyi.system.domain.Shipment;

/**
 * 出货管理记录Service接口
 *
 * @author ruoyi
 * @date 2025-03-29
 */
public interface IShipmentService
{
    /**
     * 查询出货管理记录
     *
     * @param id 出货管理记录主键
     * @return 出货管理记录
     */
    public Shipment selectShipmentById(Long id);

    /**
     * 查询出货管理记录列表
     *
     * @param shipment 出货管理记录
     * @return 出货管理记录集合
     */
    public List<Shipment> selectShipmentList(Shipment shipment);

    /**
     * 新增出货管理记录
     *
     * @param shipment 出货管理记录
     * @return 结果
     */
    public int insertShipment(Shipment shipment);

    /**
     * 修改出货管理记录
     *
     * @param shipment 出货管理记录
     * @return 结果
     */
    public int updateShipment(Shipment shipment);

    /**
     * 批量删除出货管理记录
     *
     * @param ids 需要删除的出货管理记录主键集合
     * @return 结果
     */
    public int deleteShipmentByIds(Long[] ids);

    /**
     * 删除出货管理记录信息
     *
     * @param id 出货管理记录主键
     * @return 结果
     */
    public int deleteShipmentById(Long id);

    int ship(ShipDTO shipDTO);
}
