package com.ruoyi.system.mapper;

import java.util.List;
import com.ruoyi.system.domain.Contract;

/**
 * 合同基础信息Mapper接口
 * 
 * @author ruoyi
 * @date 2025-04-04
 */
public interface ContractMapper 
{
    /**
     * 查询合同基础信息
     * 
     * @param id 合同基础信息主键
     * @return 合同基础信息
     */
    public Contract selectContractById(Long id);

    /**
     * 查询合同基础信息列表
     * 
     * @param contract 合同基础信息
     * @return 合同基础信息集合
     */
    public List<Contract> selectContractList(Contract contract);

    /**
     * 新增合同基础信息
     * 
     * @param contract 合同基础信息
     * @return 结果
     */
    public int insertContract(Contract contract);

    /**
     * 修改合同基础信息
     * 
     * @param contract 合同基础信息
     * @return 结果
     */
    public int updateContract(Contract contract);

    /**
     * 删除合同基础信息
     * 
     * @param id 合同基础信息主键
     * @return 结果
     */
    public int deleteContractById(Long id);

    /**
     * 批量删除合同基础信息
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteContractByIds(Long[] ids);
}
