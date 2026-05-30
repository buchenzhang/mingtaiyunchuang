package com.ruoyi.system.mapper;

import java.util.List;
import com.ruoyi.system.domain.ShipmentDetail;

/**
 * 出货记录明细Mapper接口
 * 
 * @author ruoyi
 * @date 2026-05-30
 */
public interface ShipmentDetailMapper 
{
    /**
     * 查询出货记录明细
     * 
     * @param id 出货记录明细主键
     * @return 出货记录明细
     */
    public ShipmentDetail selectShipmentDetailById(Long id);

    /**
     * 查询出货记录明细列表
     * 
     * @param shipmentDetail 出货记录明细
     * @return 出货记录明细集合
     */
    public List<ShipmentDetail> selectShipmentDetailList(ShipmentDetail shipmentDetail);

    /**
     * 新增出货记录明细
     * 
     * @param shipmentDetail 出货记录明细
     * @return 结果
     */
    public int insertShipmentDetail(ShipmentDetail shipmentDetail);

    /**
     * 修改出货记录明细
     * 
     * @param shipmentDetail 出货记录明细
     * @return 结果
     */
    public int updateShipmentDetail(ShipmentDetail shipmentDetail);

    /**
     * 删除出货记录明细
     * 
     * @param id 出货记录明细主键
     * @return 结果
     */
    public int deleteShipmentDetailById(Long id);

    /**
     * 批量删除出货记录明细
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteShipmentDetailByIds(Long[] ids);
}
