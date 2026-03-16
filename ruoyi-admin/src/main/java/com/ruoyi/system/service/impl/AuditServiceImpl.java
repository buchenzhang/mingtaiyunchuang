package com.ruoyi.system.service.impl;

import java.util.List;

import com.ruoyi.system.domain.*;
import com.ruoyi.system.mapper.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.system.service.IAuditService;
import org.springframework.transaction.annotation.Transactional;

/**
 * 审计Service业务层处理
 *
 * @author ruoyi
 * @date 2025-04-04
 */
@Service
public class AuditServiceImpl implements IAuditService
{
    @Autowired
    private AuditMapper auditMapper;
    @Autowired
    private AuditResultMapper auditResultMapper;
    @Autowired
    private ContractBaseMapper contractBaseMapper;
    @Autowired
    private ShipmentMapper shipmentMapper;
    @Autowired
    private ContractItemMapper contractItemMapper;
    @Autowired
    private ShipmentStatusMapper shipmentStatusMapper;
    @Autowired
    private CustomerMapper customerMapper;

    /**
     * 查询审计
     *
     * @param id 审计主键
     * @return 审计
     */
    @Override
    public Audit selectAuditById(Long id)
    {
        return auditMapper.selectAuditById(id);
    }

    /**
     * 查询审计列表
     *
     * @param audit 审计
     * @return 审计
     */
    @Override
    public List<Audit> selectAuditList(Audit audit)
    {
        return auditMapper.selectAuditList(audit);
    }

    /**
     * 新增审计
     *
     * @param audit 审计
     * @return 结果
     */
    @Override
    public int insertAudit(Audit audit)
    {
        return auditMapper.insertAudit(audit);
    }

    /**
     * 修改审计
     *
     * @param audit 审计
     * @return 结果
     */
    @Override
    public int updateAudit(Audit audit)
    {
        return auditMapper.updateAudit(audit);
    }

    /**
     * 批量删除审计
     *
     * @param ids 需要删除的审计主键
     * @return 结果
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public int deleteAuditByIds(Long[] ids)
    {

        for (int i = 0; i < ids.length; i++) {
            Audit audit = auditMapper.selectAuditById(ids[i]);
            AuditResult auditResult = new AuditResult();
            auditResult.setAuditStatus("驳回");
            auditResult.setContractNo(audit.getContractCode());
            auditResult.setCustomerName(audit.getCustomerName());
//            auditResult.setMaterialCode();
            auditResult.setProductName(audit.getProductName());
            ContractBase contractBase = contractBaseMapper.selectContractBaseByContractCode(audit.getContractCode());
            auditResult.setUserId(contractBase.getUserId());
            auditResultMapper.insertAuditResult(auditResult);
        }
        int deleteAuditByIds = auditMapper.updateAuditToDeletedByIds(ids);

        return deleteAuditByIds;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public int accept(Long[] ids) {
        for (int i = 0; i < ids.length; i++) {
            Audit audit = auditMapper.selectAuditById(ids[i]);

            // 审批结果添加
            AuditResult auditResult = new AuditResult();
            auditResult.setAuditStatus("通过");
            auditResult.setContractNo(audit.getContractCode());
            auditResult.setCustomerName(audit.getCustomerName());
            auditResult.setProductName(audit.getProductName());
            ContractBase contractBase = contractBaseMapper.selectContractBaseByContractCode(audit.getContractCode());
            auditResult.setUserId(contractBase.getUserId());
            auditResultMapper.insertAuditResult(auditResult);

            List<ContractItem> contractItems = contractItemMapper.selectContractItemByContractId(contractBase.getId());
            for (ContractItem item:contractItems){
                // 订单添加
                Shipment shipment = new Shipment();
                // 只要是铭泰云创则认为是系统内部订单，否则就是外部合同
                shipment.setSupplyCompany("铭泰云创");
                shipment.setContractNo(contractBase.getContractNumber());
                shipment.setCustomerCode(contractBase.getDemandCompany());
                shipment.setMaterialCode(item.getMaterialCode());
                shipment.setProductName(item.getNameModel());
                shipment.setTotalNumber(item.getProductQuantity());
                shipment.setShipNumber(0L);
                shipment.setNotshipNumber(item.getProductQuantity());
                shipment.setContractItemId(item.getId());
                shipmentMapper.insertShipment(shipment);
                Long shipmentId = shipmentMapper.selectShipmentList(shipment).get(0).getId();
                // 看板数据添加
                ShipmentStatus shipmentStatus = new ShipmentStatus();
                Customer customer = customerMapper.selectCustomerByCustomerName(audit.getCustomerName());
                shipmentStatus.setShipmentId(shipmentId);
                shipmentStatus.setCustomerCode(customer.getCode());
                shipmentStatus.setProductName(shipment.getProductName());
                shipmentStatus.setTotalNumber(String.valueOf(shipment.getTotalNumber()));
                shipmentStatus.setMaterialStatus("板缺料缺");
                shipmentStatus.setSmt("未上线");
                shipmentStatus.setDip("无");
                shipmentStatus.setLast("无");
                shipmentStatus.setFileStatus(contractBase.getFileStatus());
                shipmentStatusMapper.insertShipmentStatus(shipmentStatus);
            }
        }
        int deleteAuditByIds = auditMapper.updateAuditToDeletedByIds(ids);
        return deleteAuditByIds;
    }


    @Override
    public Audit selectAuditByContractNumber(String id) {
        return auditMapper.selectAuditByContractCode(id);
    }

    /**
     * 删除审计信息
     *
     * @param id 审计主键
     * @return 结果
     */
    @Override
    public int deleteAuditById(Long id)
    {
        return auditMapper.deleteAuditById(id);
    }

    @Override
    public Long nextContractId() {
        return auditMapper.nextContractId();
    }


}
