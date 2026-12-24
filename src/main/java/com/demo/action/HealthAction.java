package com.demo.action;

import com.demo.service.EquipmentService;
import com.demo.service.RentalService;

import java.util.Date;

/**
 * 实验七部署加固：健康检查页面，供部署后验证使用。
 */
public class HealthAction {

    private final EquipmentService equipmentService = new EquipmentService();
    private final RentalService rentalService = new RentalService();

    public String execute() {
        return "success";
    }

    public int getEquipmentCount() {
        return equipmentService.listAll().size();
    }

    public int getOrderCount() {
        return rentalService.countAll();
    }

    public String getCheckTime() {
        return new Date().toString();
    }
}
