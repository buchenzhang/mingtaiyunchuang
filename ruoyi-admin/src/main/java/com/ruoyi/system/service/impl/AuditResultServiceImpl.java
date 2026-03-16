package com.ruoyi.system.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.system.mapper.AuditResultMapper;
import com.ruoyi.system.domain.AuditResult;
import com.ruoyi.system.service.IAuditResultService;

/**
 * 审计结果Service业务层处理
 * 
 * @author ruoyi
 * @date 2025-04-04
 */
@Service
public class AuditResultServiceImpl implements IAuditResultService 
{
    @Autowired
    private AuditResultMapper auditResultMapper;

    /**
     * 查询审计结果
     * 
     * @param id 审计结果主键
     * @return 审计结果
     */
    @Override
    public AuditResult selectAuditResultById(Long id)
    {
        return auditResultMapper.selectAuditResultById(id);
    }

    /**
     * 查询审计结果列表
     * 
     * @param auditResult 审计结果
     * @return 审计结果
     */
    @Override
    public List<AuditResult> selectAuditResultList(AuditResult auditResult)
    {
        return auditResultMapper.selectAuditResultList(auditResult);
    }

    /**
     * 新增审计结果
     * 
     * @param auditResult 审计结果
     * @return 结果
     */
    @Override
    public int insertAuditResult(AuditResult auditResult)
    {
        return auditResultMapper.insertAuditResult(auditResult);
    }

    /**
     * 修改审计结果
     * 
     * @param auditResult 审计结果
     * @return 结果
     */
    @Override
    public int updateAuditResult(AuditResult auditResult)
    {
        return auditResultMapper.updateAuditResult(auditResult);
    }

    /**
     * 批量删除审计结果
     * 
     * @param ids 需要删除的审计结果主键
     * @return 结果
     */
    @Override
    public int deleteAuditResultByIds(Long[] ids)
    {
        return auditResultMapper.deleteAuditResultByIds(ids);
    }

    /**
     * 删除审计结果信息
     * 
     * @param id 审计结果主键
     * @return 结果
     */
    @Override
    public int deleteAuditResultById(Long id)
    {
        return auditResultMapper.deleteAuditResultById(id);
    }
}
