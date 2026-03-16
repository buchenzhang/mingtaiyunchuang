package com.ruoyi.system.mapper;

import java.util.List;
import com.ruoyi.system.domain.Audit;

/**
 * 审计Mapper接口
 *
 * @author ruoyi
 * @date 2025-04-04
 */
public interface AuditMapper
{
    /**
     * 查询审计
     *
     * @param id 审计主键
     * @return 审计
     */
    public Audit selectAuditById(Long id);

    /**
     * 查询审计列表
     *
     * @param audit 审计
     * @return 审计集合
     */
    public List<Audit> selectAuditList(Audit audit);

    /**
     * 新增审计
     *
     * @param audit 审计
     * @return 结果
     */
    public int insertAudit(Audit audit);

    /**
     * 修改审计
     *
     * @param audit 审计
     * @return 结果
     */
    public int updateAudit(Audit audit);

    /**
     * 删除审计
     *
     * @param id 审计主键
     * @return 结果
     */
    public int deleteAuditById(Long id);

    /**
     * 批量删除审计
     *
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteAuditByIds(Long[] ids);

    Long nextContractId();
    int updateAuditToDeletedByIds(Long[] ids);

    Audit selectAuditByContractCode(String id);
}
