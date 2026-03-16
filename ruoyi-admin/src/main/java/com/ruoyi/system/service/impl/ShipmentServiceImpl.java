package com.ruoyi.system.service.impl;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

import com.ruoyi.system.domain.*;
import com.ruoyi.system.mapper.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.system.service.IShipmentService;
import org.springframework.transaction.annotation.Transactional;

/**
 * 出货管理记录Service业务层处理
 *
 * @author ruoyi
 * @date 2025-03-29
 */
@Service
public class ShipmentServiceImpl implements IShipmentService
{
    @Autowired
    private ShipmentMapper shipmentMapper;
    @Autowired
    private ShipLogMapper shipLogMapper;
    @Autowired
    private ContractItemMapper contractItemMapper;
    @Autowired
    private CustomerMapper customerMapper;
    @Autowired
    private ShipmentStatusMapper shipmentStatusMapper;

    /**
     * 查询出货管理记录
     *
     * @param id 出货管理记录主键
     * @return 出货管理记录
     */
    @Override
    public Shipment selectShipmentById(Long id)
    {
        return shipmentMapper.selectShipmentById(id);
    }

    /**
     * 查询出货管理记录列表
     *
     * @param shipment 出货管理记录
     * @return 出货管理记录
     */
    @Override
    public List<Shipment> selectShipmentList(Shipment shipment)
    {
        return shipmentMapper.selectShipmentList(shipment);
    }

    /**
     * 新增出货管理记录
     *
     * @param shipment 出货管理记录
     * @return 结果
     */
    @Override
    @Transactional
    public int insertShipment(Shipment shipment)
    {
        shipment.setNotshipNumber(shipment.getTotalNumber());
        shipment.setShipNumber(0L);
        shipmentMapper.insertShipment(shipment);
        Long shipmentId = shipmentMapper.selectShipmentList(shipment).get(0).getId();
        // 生产看板数据
        ShipmentStatus shipmentStatus = new ShipmentStatus();
        Customer customer = customerMapper.selectCustomerByCustomerName(shipment.getCustomerCode());
        shipmentStatus.setShipmentId(shipmentId);
        shipmentStatus.setCustomerCode(customer.getCode());
        shipmentStatus.setProductName(shipment.getProductName());
        shipmentStatus.setTotalNumber(String.valueOf(shipment.getTotalNumber()));
        shipmentStatus.setMaterialStatus("板缺料缺");
        shipmentStatus.setSmt("未上线");
        shipmentStatus.setDip("无");
        shipmentStatus.setLast("无");
        shipmentStatus.setFileStatus(shipment.getFileStatus());
        shipmentStatusMapper.insertShipmentStatus(shipmentStatus);
        return 1;
    }

    /**
     * 修改出货管理记录
     *
     * @param shipment 出货管理记录
     * @return 结果
     */
    @Override
    public int updateShipment(Shipment shipment)
    {
        return shipmentMapper.updateShipment(shipment);
    }

    /**
     * 批量删除出货管理记录
     *
     * @param ids 需要删除的出货管理记录主键
     * @return 结果
     */
    @Override
    public int deleteShipmentByIds(Long[] ids)
    {
        return shipmentMapper.deleteShipmentByIds(ids);
    }

    /**
     * 删除出货管理记录信息
     *
     * @param id 出货管理记录主键
     * @return 结果
     */
    @Override
    public int deleteShipmentById(Long id)
    {
        return shipmentMapper.deleteShipmentById(id);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public int ship(ShipDTO shipDTO) {
        // 更新订单数量
        Shipment shipment = shipmentMapper.selectShipmentById(shipDTO.getId());
        shipment.setShipNumber(shipment.getShipNumber()+shipDTO.getShipNumber());
        shipment.setNotshipNumber(shipment.getNotshipNumber()-shipDTO.getShipNumber());
        shipmentMapper.updateShipment(shipment);
        // 出货记录添加
        ShipLog shipLog = new ShipLog();
        // shipment.getCustomerCode()实际是客户名称
        shipLog.setCustomerName(shipment.getCustomerCode());
        shipLog.setShipmentId(shipment.getId());
        shipLog.setMaterialCode(shipment.getMaterialCode());
        shipLog.setTotalNumber(shipment.getTotalNumber());
        shipLog.setShipNumber(shipDTO.getShipNumber());
        shipLog.setProductName(shipment.getProductName());
        shipLog.setContractNo(shipment.getContractNo());
        // 单据信息
        shipLog.setFlowCode("MTYCCH"+getCurrentTimestamp());
        shipLog.setFlowTime(getCurrentFormattedDate());
        // 费用信息
        System.out.println(shipment.getContractItemId());
        shipLog.setRemarkd(shipment.getRemarkd());
        // 只有铭泰云创需要添加金额详细
        if ("铭泰云创".equals(shipment.getSupplyCompany())){
            ContractItem contractItem = contractItemMapper.selectContractItemById(shipment.getContractItemId());
            shipLog.setProductPrice(contractItem.getProductPrice());
            shipLog.setAntiPaint(contractItem.getAntiPaint());
            shipLog.setMaterialPrice(contractItem.getMaterialPrice());
            shipLog.setTestFee(contractItem.getTestFee());
            shipLog.setPackingFee(contractItem.getPackingFee());
            shipLog.setSmtStartupFee(contractItem.getSmtStartupFee());
            shipLog.setPcbStartupFee(contractItem.getPcbStartupFee());
            shipLog.setFixtureFee(contractItem.getFixtureFee());
            shipLog.setStencilFee(contractItem.getStencilFee());
        }

        int i1 = shipLogMapper.insertShipLog(shipLog);
        return i1;
    }

    private String getCurrentTimestamp() {
        // 定义日期时间格式
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyyMMddHHmmss");
        // 获取当前日期时间并格式化为字符串
        return LocalDateTime.now().format(formatter);
    }
    private String getCurrentFormattedDate() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy年M月d日");
        return LocalDate.now().format(formatter);
    }
}

