package com.yunfeiwork.tuangou.partner.bean;

import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serializable;
import java.util.List;

/**
 * 预订API-团购商品查询结果
 *
 * @author <a href="https://gitee.com/yunfeiwork">yunfeiwork</a>
 */
@Data
@EqualsAndHashCode(callSuper = false)
public class BookingDealGroupProductResult implements Serializable {

    private static final long serialVersionUID = 1L;
    /**
     * 团购商品列表
     */
    private List<Product> result;

    /**
     * 团购商品信息
     */
    @Data
    @EqualsAndHashCode(callSuper = false)
    public static class Product implements Serializable {

        private static final long serialVersionUID = 1L;
        /**
         * 套餐ID
         */
        private Long dealId;
        /**
         * 套餐名称
         */
        private String dealName;
        /**
         * 团购ID
         */
        private Long dealGroupId;
        /**
         * 团购名称
         */
        private String dealGroupName;
        /**
         * 团购开始售卖时间，格式如 2017-05-24 12:00
         */
        private String beginDate;
        /**
         * 团购结束售卖时间，格式如 2017-05-24 12:00
         */
        private String endDate;
        /**
         * 套餐价格，单位：分
         */
        private String price;
        /**
         * 套餐原价，单位：分
         */
        private String marketPrice;
        /**
         * 团购券开始服务时间
         */
        private String receiptBeginDate;
        /**
         * 团购券结束服务时间
         */
        private String receiptEndDate;
        /**
         * 售卖状态 1-未开始售卖，2-售卖中，3-售卖结束
         */
        private Integer saleStatus;
        /**
         * 团购状态 1-在售团单，2-隐藏单
         */
        private Integer dealGroupStatus;
        /**
         * 团购类型 1-团购套餐，2-代金券
         */
        private String dealType;
    }
}
