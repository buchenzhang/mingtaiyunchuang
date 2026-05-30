package com.ruoyi.system.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.system.mapper.ShipmentDetailMapper;
import com.ruoyi.system.domain.ShipmentDetail;
import com.ruoyi.system.service.IShipmentDetailService;

/**
 * 出货记录明细Service业务层处理
 * 
 * @author ruoyi
 * @date 2026-05-30
 */
@Service
public class ShipmentDetailServiceImpl implements IShipmentDetailService 
{
    @Autowired
    private ShipmentDetailMapper shipmentDetailMapper;

    /**
     * 查询出货记录明细
     * 
     * @param id 出货记录明细主键
     * @return 出货记录明细
     */
    @Override
    public ShipmentDetail selectShipmentDetailById(Long id)
    {
        return shipmentDetailMapper.selectShipmentDetailById(id);
    }

    /**
     * 查询出货记录明细列表
     * 
     * @param shipmentDetail 出货记录明细
     * @return 出货记录明细
     */
    @Override
    public List<ShipmentDetail> selectShipmentDetailList(ShipmentDetail shipmentDetail)
    {
        return shipmentDetailMapper.selectShipmentDetailList(shipmentDetail);
    }

    /**
     * 新增出货记录明细
     * 
     * @param shipmentDetail 出货记录明细
     * @return 结果
     */
    @Override
    public int insertShipmentDetail(ShipmentDetail shipmentDetail)
    {
        return shipmentDetailMapper.insertShipmentDetail(shipmentDetail);
    }

    /**
     * 修改出货记录明细
     * 
     * @param shipmentDetail 出货记录明细
     * @return 结果
     */
    @Override
    public int updateShipmentDetail(ShipmentDetail shipmentDetail)
    {
        return shipmentDetailMapper.updateShipmentDetail(shipmentDetail);
    }

    /**
     * 批量删除出货记录明细
     * 
     * @param ids 需要删除的出货记录明细主键
     * @return 结果
     */
    @Override
    public int deleteShipmentDetailByIds(Long[] ids)
    {
        return shipmentDetailMapper.deleteShipmentDetailByIds(ids);
    }

    /**
     * 删除出货记录明细信息
     * 
     * @param id 出货记录明细主键
     * @return 结果
     */
    @Override
    public int deleteShipmentDetailById(Long id)
    {
        return shipmentDetailMapper.deleteShipmentDetailById(id);
    }
}
