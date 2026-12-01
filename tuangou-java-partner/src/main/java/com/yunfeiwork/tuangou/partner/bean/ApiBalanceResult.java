package com.yunfeiwork.tuangou.partner.bean;

import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;

@Data
@EqualsAndHashCode(callSuper = false)
public class ApiBalanceResult implements Serializable {

    private static final long serialVersionUID = 1L;
    /**
     * 余额，人民币1:1 抵扣
     */
    private BigDecimal balance;

    /**
     * 各平台各接口的计费单价及可用次数
     */
    private List<ApiPrice> apiPrices;

    /**
     * API价格信息
     */
    @Data
    @EqualsAndHashCode(callSuper = false)
    public static class ApiPrice implements Serializable {

        private static final long serialVersionUID = 1L;
        /**
         * 平台：meituan=美团、douyin=抖音、kuaishou=快手
         */
        private String platform;
        /**
         * 接口单价
         */
        private BigDecimal price;
        /**
         * 接口编号，1002=验券接口
         */
        private Integer apiId;
        /**
         * 大约可用次数，余额 / 单价 ≈ 次数
         */
        private Integer count;
    }
}
