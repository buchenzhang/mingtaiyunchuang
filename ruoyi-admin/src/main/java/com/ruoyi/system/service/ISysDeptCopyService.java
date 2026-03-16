package com.ruoyi.system.service;

import java.util.List;
import com.ruoyi.system.domain.SysDeptCopy;

/**
 * 部门镜像Service接口
 * 
 * @author ruoyi
 * @date 2025-03-24
 */
public interface ISysDeptCopyService 
{
    /**
     * 查询部门镜像
     * 
     * @param deptId 部门镜像主键
     * @return 部门镜像
     */
    public SysDeptCopy selectSysDeptCopyByDeptId(Long deptId);

    /**
     * 查询部门镜像列表
     * 
     * @param sysDeptCopy 部门镜像
     * @return 部门镜像集合
     */
    public List<SysDeptCopy> selectSysDeptCopyList(SysDeptCopy sysDeptCopy);

    /**
     * 新增部门镜像
     * 
     * @param sysDeptCopy 部门镜像
     * @return 结果
     */
    public int insertSysDeptCopy(SysDeptCopy sysDeptCopy);

    /**
     * 修改部门镜像
     * 
     * @param sysDeptCopy 部门镜像
     * @return 结果
     */
    public int updateSysDeptCopy(SysDeptCopy sysDeptCopy);

    /**
     * 批量删除部门镜像
     * 
     * @param deptIds 需要删除的部门镜像主键集合
     * @return 结果
     */
    public int deleteSysDeptCopyByDeptIds(Long[] deptIds);

    /**
     * 删除部门镜像信息
     * 
     * @param deptId 部门镜像主键
     * @return 结果
     */
    public int deleteSysDeptCopyByDeptId(Long deptId);
}
