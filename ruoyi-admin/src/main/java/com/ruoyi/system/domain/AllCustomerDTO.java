package com.ruoyi.system.domain;

/**
 * @Author: Zing
 * @Date: 2025/03/30/22:32
 * @Description: 新增合同下拉列表使用
 */
public class AllCustomerDTO {
    private String label;

    @Override
    public String toString() {
        return "AllCustomerDTO{" +
                "lable='" + label + '\'' +
                ", value=" + value +
                '}';
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public Customer getValue() {
        return value;
    }

    public void setValue(Customer value) {
        this.value = value;
    }

    private Customer value;
}
