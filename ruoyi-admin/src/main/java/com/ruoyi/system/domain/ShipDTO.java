package com.ruoyi.system.domain;

/**
 * @Author: Zing
 * @Date: 2025/04/05/22:52
 * @Description:
 */
public class ShipDTO {

    private Long id;
    private Long shipNumber;

    @Override
    public String toString() {
        return "ShipDTO{" +
                "id=" + id +
                ", shipNumber=" + shipNumber +
                '}';
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getShipNumber() {
        return shipNumber;
    }

    public void setShipNumber(Long shipNumber) {
        this.shipNumber = shipNumber;
    }
}
