package com.ruoyi.system.mapper;

import java.util.List;
import com.ruoyi.system.domain.AuditResult;

/**
 * 审计结果Mapper接口
 * 
 * @author ruoyi
 * @date 2025-04-04
 */
public interface AuditResultMapper 
{
    /**
     * 查询审计结果
     * 
     * @param id 审计结果主键
     * @return 审计结果
     */
    public AuditResult selectAuditResultById(Long id);

    /**
     * 查询审计结果列表
     * 
     * @param auditResult 审计结果
     * @return 审计结果集合
     */
    public List<AuditResult> selectAuditResultList(AuditResult auditResult);

    /**
     * 新增审计结果
     * 
     * @param auditResult 审计结果
     * @return 结果
     */
    public int insertAuditResult(AuditResult auditResult);

    /**
     * 修改审计结果
     * 
     * @param auditResult 审计结果
     * @return 结果
     */
    public int updateAuditResult(AuditResult auditResult);

    /**
     * 删除审计结果
     * 
     * @param id 审计结果主键
     * @return 结果
     */
    public int deleteAuditResultById(Long id);

    /**
     * 批量删除审计结果
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteAuditResultByIds(Long[] ids);
}
