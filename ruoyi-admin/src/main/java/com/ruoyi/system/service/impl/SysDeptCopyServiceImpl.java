package com.ruoyi.system.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.system.mapper.SysDeptCopyMapper;
import com.ruoyi.system.domain.SysDeptCopy;
import com.ruoyi.system.service.ISysDeptCopyService;

/**
 * 部门镜像Service业务层处理
 * 
 * @author ruoyi
 * @date 2025-03-24
 */
@Service
public class SysDeptCopyServiceImpl implements ISysDeptCopyService 
{
    @Autowired
    private SysDeptCopyMapper sysDeptCopyMapper;

    /**
     * 查询部门镜像
     * 
     * @param deptId 部门镜像主键
     * @return 部门镜像
     */
    @Override
    public SysDeptCopy selectSysDeptCopyByDeptId(Long deptId)
    {
        return sysDeptCopyMapper.selectSysDeptCopyByDeptId(deptId);
    }

    /**
     * 查询部门镜像列表
     * 
     * @param sysDeptCopy 部门镜像
     * @return 部门镜像
     */
    @Override
    public List<SysDeptCopy> selectSysDeptCopyList(SysDeptCopy sysDeptCopy)
    {
        return sysDeptCopyMapper.selectSysDeptCopyList(sysDeptCopy);
    }

    /**
     * 新增部门镜像
     * 
     * @param sysDeptCopy 部门镜像
     * @return 结果
     */
    @Override
    public int insertSysDeptCopy(SysDeptCopy sysDeptCopy)
    {
        sysDeptCopy.setCreateTime(DateUtils.getNowDate());
        return sysDeptCopyMapper.insertSysDeptCopy(sysDeptCopy);
    }

    /**
     * 修改部门镜像
     * 
     * @param sysDeptCopy 部门镜像
     * @return 结果
     */
    @Override
    public int updateSysDeptCopy(SysDeptCopy sysDeptCopy)
    {
        sysDeptCopy.setUpdateTime(DateUtils.getNowDate());
        return sysDeptCopyMapper.updateSysDeptCopy(sysDeptCopy);
    }

    /**
     * 批量删除部门镜像
     * 
     * @param deptIds 需要删除的部门镜像主键
     * @return 结果
     */
    @Override
    public int deleteSysDeptCopyByDeptIds(Long[] deptIds)
    {
        return sysDeptCopyMapper.deleteSysDeptCopyByDeptIds(deptIds);
    }

    /**
     * 删除部门镜像信息
     * 
     * @param deptId 部门镜像主键
     * @return 结果
     */
    @Override
    public int deleteSysDeptCopyByDeptId(Long deptId)
    {
        return sysDeptCopyMapper.deleteSysDeptCopyByDeptId(deptId);
    }
}
