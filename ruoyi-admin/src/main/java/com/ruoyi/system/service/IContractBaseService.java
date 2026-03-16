package com.ruoyi.system.service;

import java.util.List;
import com.ruoyi.system.domain.ContractBase;

/**
 * 合同基础信息Service接口
 *
 * @author ruoyi
 * @date 2025-04-04
 */
public interface IContractBaseService
{
    /**
     * 查询合同基础信息
     *
     * @param id 合同基础信息主键
     * @return 合同基础信息
     */
    public ContractBase selectContractBaseById(Long id);

    /**
     * 查询合同基础信息列表
     *
     * @param contractBase 合同基础信息
     * @return 合同基础信息集合
     */
    public List<ContractBase> selectContractBaseList(ContractBase contractBase);

    /**
     * 新增合同基础信息
     *
     * @param contractBase 合同基础信息
     * @return 结果
     */
    public int insertContractBase(ContractBase contractBase);

    /**
     * 修改合同基础信息
     *
     * @param contractBase 合同基础信息
     * @return 结果
     */
    public int updateContractBase(ContractBase contractBase);

    /**
     * 批量删除合同基础信息
     *
     * @param ids 需要删除的合同基础信息主键集合
     * @return 结果
     */
    public int deleteContractBaseByIds(Long[] ids);

    /**
     * 删除合同基础信息信息
     *
     * @param id 合同基础信息主键
     * @return 结果
     */
    public int deleteContractBaseById(Long id);

    ContractBase selectContractItemByContractNumber(String contractNumber);
}
