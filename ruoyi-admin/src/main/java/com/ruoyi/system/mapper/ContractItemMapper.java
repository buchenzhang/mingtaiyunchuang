package com.ruoyi.system.mapper;

import java.util.List;

import com.ruoyi.system.domain.ContractBase;
import com.ruoyi.system.domain.ContractItem;

/**
 * 合同明细项Mapper接口
 *
 * @author ruoyi
 * @date 2025-04-04
 */
public interface ContractItemMapper
{
    /**
     * 查询合同明细项
     *
     * @param id 合同明细项主键
     * @return 合同明细项
     */
    public ContractItem selectContractItemById(Long id);

    /**
     * 查询合同明细项列表
     *
     * @param contractItem 合同明细项
     * @return 合同明细项集合
     */
    public List<ContractItem> selectContractItemList(ContractItem contractItem);

    /**
     * 新增合同明细项
     *
     * @param contractItem 合同明细项
     * @return 结果
     */
    public int insertContractItem(ContractItem contractItem);

    /**
     * 修改合同明细项
     *
     * @param contractItem 合同明细项
     * @return 结果
     */
    public int updateContractItem(ContractItem contractItem);

    /**
     * 删除合同明细项
     *
     * @param id 合同明细项主键
     * @return 结果
     */
    public int deleteContractItemById(Long id);

    /**
     * 批量删除合同明细项
     *
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteContractItemByIds(Long[] ids);

    List<ContractItem> selectContractItemByContractId(Long id);
}
