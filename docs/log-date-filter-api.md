# 出货记录接口调整说明

## 新增查询参数

在 `/system/log/list` 和 `/system/log/export` 接口中，需要支持以下两个日期范围筛选参数：

- **beginFlowTime**: 开始月份（格式：yyyy年MM月，如：2025年4月）
- **endFlowTime**: 结束月份（格式：yyyy年MM月，如：2025年6月）

## 筛选字段

对 `flowTime` 字段进行月份范围筛选

## 示例

```
GET /system/log/list?beginFlowTime=2025年4月&endFlowTime=2025年6月
GET /system/log/export?beginFlowTime=2025年4月&endFlowTime=2025年6月
```

## 说明

- 参数为空时不进行日期筛选
- flowTime 数据格式为 "yyyy年MM月dd日"（如：2025年4月14日）
- 按月筛选，比较年月部分即可
