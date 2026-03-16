package com.ruoyi.system.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.system.mapper.ContractMapper;
import com.ruoyi.system.domain.Contract;
import com.ruoyi.system.service.IContractService;

/**
 * 合同基础信息Service业务层处理
 * 
 * @author ruoyi
 * @date 2025-04-04
 */
@Service
public class ContractServiceImpl implements IContractService 
{
    @Autowired
    private ContractMapper contractMapper;

    /**
     * 查询合同基础信息
     * 
     * @param id 合同基础信息主键
     * @return 合同基础信息
     */
    @Override
    public Contract selectContractById(Long id)
    {
        return contractMapper.selectContractById(id);
    }

    /**
     * 查询合同基础信息列表
     * 
     * @param contract 合同基础信息
     * @return 合同基础信息
     */
    @Override
    public List<Contract> selectContractList(Contract contract)
    {
        return contractMapper.selectContractList(contract);
    }

    /**
     * 新增合同基础信息
     * 
     * @param contract 合同基础信息
     * @return 结果
     */
    @Override
    public int insertContract(Contract contract)
    {
        return contractMapper.insertContract(contract);
    }

    /**
     * 修改合同基础信息
     * 
     * @param contract 合同基础信息
     * @return 结果
     */
    @Override
    public int updateContract(Contract contract)
    {
        return contractMapper.updateContract(contract);
    }

    /**
     * 批量删除合同基础信息
     * 
     * @param ids 需要删除的合同基础信息主键
     * @return 结果
     */
    @Override
    public int deleteContractByIds(Long[] ids)
    {
        return contractMapper.deleteContractByIds(ids);
    }

    /**
     * 删除合同基础信息信息
     * 
     * @param id 合同基础信息主键
     * @return 结果
     */
    @Override
    public int deleteContractById(Long id)
    {
        return contractMapper.deleteContractById(id);
    }
}
