package com.ruoyi.system.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.system.mapper.ContractBaseMapper;
import com.ruoyi.system.domain.ContractBase;
import com.ruoyi.system.service.IContractBaseService;

/**
 * 合同基础信息Service业务层处理
 *
 * @author ruoyi
 * @date 2025-04-04
 */
@Service
public class ContractBaseServiceImpl implements IContractBaseService
{
    @Autowired
    private ContractBaseMapper contractBaseMapper;

    /**
     * 查询合同基础信息
     *
     * @param id 合同基础信息主键
     * @return 合同基础信息
     */
    @Override
    public ContractBase selectContractBaseById(Long id)
    {
        return contractBaseMapper.selectContractBaseById(id);
    }

    /**
     * 查询合同基础信息列表
     *
     * @param contractBase 合同基础信息
     * @return 合同基础信息
     */
    @Override
    public List<ContractBase> selectContractBaseList(ContractBase contractBase)
    {
        return contractBaseMapper.selectContractBaseList(contractBase);
    }

    /**
     * 新增合同基础信息
     *
     * @param contractBase 合同基础信息
     * @return 结果
     */
    @Override
    public int insertContractBase(ContractBase contractBase)
    {
        return contractBaseMapper.insertContractBase(contractBase);
    }

    /**
     * 修改合同基础信息
     *
     * @param contractBase 合同基础信息
     * @return 结果
     */
    @Override
    public int updateContractBase(ContractBase contractBase)
    {
        return contractBaseMapper.updateContractBase(contractBase);
    }

    /**
     * 批量删除合同基础信息
     *
     * @param ids 需要删除的合同基础信息主键
     * @return 结果
     */
    @Override
    public int deleteContractBaseByIds(Long[] ids)
    {
        return contractBaseMapper.deleteContractBaseByIds(ids);
    }

    /**
     * 删除合同基础信息信息
     *
     * @param id 合同基础信息主键
     * @return 结果
     */
    @Override
    public int deleteContractBaseById(Long id)
    {
        return contractBaseMapper.deleteContractBaseById(id);
    }

    @Override
    public ContractBase selectContractItemByContractNumber(String contractNumber) {
        return contractBaseMapper.selectContractItemByContractNumber(contractNumber);
    }
}
