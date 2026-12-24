package com.demo.action;

import com.demo.domain.Equipment;
import com.demo.service.EquipmentService;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * 实验三：JSTL/EL 演示页面——器材分类统计。
 */
public class CategoryStatsAction extends BaseAction {

    private static final long serialVersionUID = 1L;

    private final EquipmentService equipmentService = new EquipmentService();

    private List<CategoryStat> stats = new ArrayList<CategoryStat>();

    public String execute() {
        Map<String, List<Equipment>> grouped = new LinkedHashMap<String, List<Equipment>>();
        for (Equipment e : equipmentService.listAll()) {
            List<Equipment> list = grouped.get(e.getCategory());
            if (list == null) {
                list = new ArrayList<Equipment>();
                grouped.put(e.getCategory(), list);
            }
            list.add(e);
        }
        for (Map.Entry<String, List<Equipment>> entry : grouped.entrySet()) {
            double total = 0;
            int rentable = 0;
            for (Equipment e : entry.getValue()) {
                total += e.getDailyRate();
                if (e.isAvailable()) {
                    rentable++;
                }
            }
            stats.add(new CategoryStat(entry.getKey(), entry.getValue().size(),
                    rentable, total / entry.getValue().size()));
        }
        return SUCCESS;
    }

    public List<CategoryStat> getStats() {
        return stats;
    }

    public class CategoryStat {
        private final String category;
        private final int count;
        private final int rentable;
        private final double avgRate;

        public CategoryStat(String category, int count, int rentable, double avgRate) {
            this.category = category;
            this.count = count;
            this.rentable = rentable;
            this.avgRate = avgRate;
        }

        public String getCategory() {
            return category;
        }

        public int getCount() {
            return count;
        }

        public int getRentable() {
            return rentable;
        }

        public double getAvgRate() {
            return avgRate;
        }

        public String getAvgRateText() {
            return com.demo.util.Fmt.moneyShort(avgRate);
        }

        public boolean isMany() {
            return count >= 2;
        }
    }
}
