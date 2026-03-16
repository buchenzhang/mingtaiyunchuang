package com.ruoyi.system.service.impl;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

import com.ruoyi.system.domain.ShipLogInvoiceDTO;
import com.ruoyi.system.domain.Shipment;
import com.ruoyi.system.mapper.ShipmentMapper;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.system.mapper.ShipLogMapper;
import com.ruoyi.system.domain.ShipLog;
import com.ruoyi.system.service.IShipLogService;

/**
 * 出货记录Service业务层处理
 *
 * @author ruoyi
 * @date 2025-04-05
 */
@Service
public class ShipLogServiceImpl implements IShipLogService
{
    @Autowired
    private ShipLogMapper shipLogMapper;
    @Autowired
    private ShipmentMapper shipmentMapper;

    /**
     * 查询出货记录
     *
     * @param id 出货记录主键
     * @return 出货记录
     */
    @Override
    public ShipLog selectShipLogById(Long id)
    {
        return shipLogMapper.selectShipLogById(id);
    }

    /**
     * 查询出货记录列表
     *
     * @param shipLog 出货记录
     * @return 出货记录
     */
    @Override
    public List<ShipLog> selectShipLogList(ShipLog shipLog)
    {
        return shipLogMapper.selectShipLogList(shipLog);
    }

    /**
     * 新增出货记录
     *
     * @param shipLog 出货记录
     * @return 结果
     */
    @Override
    public int insertShipLog(ShipLog shipLog)
    {
        return shipLogMapper.insertShipLog(shipLog);
    }

    /**
     * 修改出货记录
     *
     * @param shipLog 出货记录
     * @return 结果
     */
    @Override
    public int updateShipLog(ShipLog shipLog)
    {
        return shipLogMapper.updateShipLog(shipLog);
    }

    /**
     * 批量删除出货记录
     *
     * @param ids 需要删除的出货记录主键
     * @return 结果
     */
    @Override
    public int deleteShipLogByIds(Long[] ids)
    {
        return shipLogMapper.deleteShipLogByIds(ids);
    }

    /**
     * 删除出货记录信息
     *
     * @param id 出货记录主键
     * @return 结果
     */
    @Override
    public int deleteShipLogById(Long id)
    {
        return shipLogMapper.deleteShipLogById(id);
    }

    @Override
    public List<ShipLogInvoiceDTO> getInvoiceData(Long[] ids) {
        List<ShipLogInvoiceDTO> shipLogInvoiceDTOList = new ArrayList<>(ids.length);
        String flowCode = null;
        String flowTime = null;
        for (int i = 0; i < ids.length; i++) {
            ShipLog shipLog = shipLogMapper.selectShipLogById(ids[i]);
            ShipLogInvoiceDTO shipLogInvoiceDTO = new ShipLogInvoiceDTO();
            BeanUtils.copyProperties(shipLog, shipLogInvoiceDTO);
            Shipment shipmentById = shipmentMapper.selectShipmentById(shipLog.getShipmentId());
            // 数量从订单管理获取
            shipLogInvoiceDTO.setNoShipNumber(shipmentById.getNotshipNumber());
            shipLogInvoiceDTO.setTotalNumber(shipmentById.getTotalNumber());
            shipLogInvoiceDTO.setShipNumber(shipLog.getShipNumber());
            shipLogInvoiceDTO.setFlowTime(shipLog.getFlowTime());
            shipLogInvoiceDTO.setFlowCode(shipLog.getFlowCode());
            shipLogInvoiceDTOList.add(shipLogInvoiceDTO);
            if (i==0){
                // 第一次记录
                flowCode = shipLog.getFlowCode();
                flowTime = shipLog.getFlowTime();
            }else {
                // 其他时候回写为一样的code和time
                ShipLog shipLogUpdate = new ShipLog();
                shipLogUpdate.setId(shipLog.getId());
                shipLogUpdate.setFlowTime(flowTime);
                shipLogUpdate.setFlowCode(flowCode);
                shipLogMapper.updateShipLog(shipLogUpdate);
            }
        }

        return shipLogInvoiceDTOList;
    }
}
