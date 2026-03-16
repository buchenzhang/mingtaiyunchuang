package com.ruoyi.system.domain;

import java.io.Serializable;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;

/**
 * 合同数据实体类
 *
 * @Author: Zing
 * @Date: 2025/04/04/16:28
 * @Description:
 */
public class ContractData implements Serializable {
    private static final long serialVersionUID = 1L;

    // 签约日期
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date signDate;

    // 合同编号
    private String contractNumber;

    // 需求方公司名称
    private String demandCompany;

    // 无参构造器
    public ContractData() {
    }

    // 全参构造器
    public ContractData(Date signDate, String contractNumber, String demandCompany) {
        this.signDate = signDate;
        this.contractNumber = contractNumber;
        this.demandCompany = demandCompany;
    }

    // Getter 和 Setter 方法
    public Date getSignDate() {
        return signDate;
    }

    public void setSignDate(Date signDate) {
        this.signDate = signDate;
    }

    public String getContractNumber() {
        return contractNumber;
    }

    public void setContractNumber(String contractNumber) {
        this.contractNumber = contractNumber;
    }

    public String getDemandCompany() {
        return demandCompany;
    }

    public void setDemandCompany(String demandCompany) {
        this.demandCompany = demandCompany;
    }

    // toString 方法
    @Override
    public String toString() {
        return "ContractData{" +
                "signDate=" + signDate +
                ", contractNumber='" + contractNumber + '\'' +
                ", demandCompany='" + demandCompany + '\'' +
                '}';
    }
}
