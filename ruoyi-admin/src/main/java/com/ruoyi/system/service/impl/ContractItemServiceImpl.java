package com.ruoyi.system.service.impl;

import java.util.List;

import com.ruoyi.system.domain.ContractBase;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.system.mapper.ContractItemMapper;
import com.ruoyi.system.domain.ContractItem;
import com.ruoyi.system.service.IContractItemService;

/**
 * 合同明细项Service业务层处理
 *
 * @author ruoyi
 * @date 2025-04-04
 */
@Service
public class ContractItemServiceImpl implements IContractItemService
{
    @Autowired
    private ContractItemMapper contractItemMapper;

    /**
     * 查询合同明细项
     *
     * @param id 合同明细项主键
     * @return 合同明细项
     */
    @Override
    public ContractItem selectContractItemById(Long id)
    {
        return contractItemMapper.selectContractItemById(id);
    }

    /**
     * 查询合同明细项列表
     *
     * @param contractItem 合同明细项
     * @return 合同明细项
     */
    @Override
    public List<ContractItem> selectContractItemList(ContractItem contractItem)
    {
        return contractItemMapper.selectContractItemList(contractItem);
    }

    /**
     * 新增合同明细项
     *
     * @param contractItem 合同明细项
     * @return 结果
     */
    @Override
    public int insertContractItem(ContractItem contractItem)
    {
        return contractItemMapper.insertContractItem(contractItem);
    }

    /**
     * 修改合同明细项
     *
     * @param contractItem 合同明细项
     * @return 结果
     */
    @Override
    public int updateContractItem(ContractItem contractItem)
    {
        return contractItemMapper.updateContractItem(contractItem);
    }

    /**
     * 批量删除合同明细项
     *
     * @param ids 需要删除的合同明细项主键
     * @return 结果
     */
    @Override
    public int deleteContractItemByIds(Long[] ids)
    {
        return contractItemMapper.deleteContractItemByIds(ids);
    }

    /**
     * 删除合同明细项信息
     *
     * @param id 合同明细项主键
     * @return 结果
     */
    @Override
    public int deleteContractItemById(Long id)
    {
        return contractItemMapper.deleteContractItemById(id);
    }


}
