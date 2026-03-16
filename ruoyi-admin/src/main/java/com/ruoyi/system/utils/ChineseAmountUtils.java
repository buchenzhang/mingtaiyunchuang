package com.ruoyi.system.utils;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.List;

public class ChineseAmountUtils {

    // 中文数字
    private static final List<String> CN_NUMS = Arrays.asList("零", "壹", "贰", "叁", "肆", "伍", "陆", "柒", "捌", "玖");

    // 整数部分单位
    private static final List<String> CN_INT_RADICE = Arrays.asList("", "拾", "佰", "仟");

    // 整数部分扩展单位
    private static final List<String> CN_INT_UNITS = Arrays.asList("", "万", "亿", "兆");

    // 小数部分单位
    private static final List<String> CN_DEC_UNITS = Arrays.asList("角", "分");

    /**
     * 将金额转换为中文大写形式
     * @param amount 金额数值
     * @return 中文大写金额字符串
     */
    public static String amountToChinese(Number amount) {
        // 检查输入是否有效
        if (amount == null) {
            return "无效金额";
        }

        double num;
        try {
            num = amount.doubleValue();
        } catch (NumberFormatException e) {
            return "无效金额";
        }

        // 处理负数
        boolean isNegative = num < 0;
        num = Math.abs(num);

        // 格式化为两位小数
        String numStr = String.format("%.2f", num);
        String[] parts = numStr.split("\\.");
        String integerPart = parts[0];
        String decimalPart = parts.length > 1 ? parts[1] : "00";

        // 处理整数部分
        StringBuilder chineseInteger = new StringBuilder();
        if (Integer.parseInt(integerPart) > 0) {
            int zeroCount = 0;
            int intLen = integerPart.length();

            for (int i = 0; i < intLen; i++) {
                String n = integerPart.substring(i, i + 1);
                int p = intLen - i - 1;
                int q = p / 4;
                int m = p % 4;

                if ("0".equals(n)) {
                    zeroCount++;
                } else {
                    if (zeroCount > 0) {
                        chineseInteger.append(CN_NUMS.get(0));
                    }
                    zeroCount = 0;
                    chineseInteger.append(CN_NUMS.get(Integer.parseInt(n)))
                            .append(CN_INT_RADICE.get(m));
                }

                if (m == 0 && zeroCount < 4) {
                    chineseInteger.append(CN_INT_UNITS.get(q));
                }
            }
            chineseInteger.append("元");
        }

        // 处理小数部分
        StringBuilder chineseDecimal = new StringBuilder();
        for (int i = 0; i < decimalPart.length(); i++) {
            String n = decimalPart.substring(i, i + 1);
            if (!"0".equals(n)) {
                chineseDecimal.append(CN_NUMS.get(Integer.parseInt(n)))
                        .append(CN_DEC_UNITS.get(i));
            }
        }

        // 处理特殊情况
        if (chineseInteger.length() == 0 && chineseDecimal.length() == 0) {
            return "零元整";
        }

        if (chineseDecimal.length() == 0) {
            chineseInteger.append("整");
        }

        // 组合结果
        String result = chineseInteger.toString() + chineseDecimal.toString();

        // 处理负数
        if (isNegative) {
            result = "负" + result;
        }

        return result;
    }

    /**
     * 使用BigDecimal精确转换金额
     * @param amount 金额数值
     * @return 中文大写金额字符串
     */
    public static String amountToChinese(BigDecimal amount) {
        if (amount == null) {
            return "无效金额";
        }
        return amountToChinese(amount.doubleValue());
    }
}
