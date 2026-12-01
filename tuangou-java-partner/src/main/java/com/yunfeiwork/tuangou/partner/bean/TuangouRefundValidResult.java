package com.yunfeiwork.tuangou.partner.bean;

import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serializable;
import java.util.List;

/**
 * 团购退款预校验结果
 *
 * @author <a href="https://gitee.com/yunfeiwork">yunfeiwork</a>
 */
@Data
@EqualsAndHashCode(callSuper = false)
public class TuangouRefundValidResult implements Serializable {

    private static final long serialVersionUID = 1L;
    /**
     * 是否可退
     */
    private Boolean canRefund;
    /**
     * 可退数量
     */
    private Integer maxRefundQuantity;
    /**
     * 是否支持部分退：true-是，false-否
     */
    private Boolean canPartRefund;
    /**
     * 最大可退金额（单位：分）
     */
    private String maxRefundAmount;
    /**
     * 最大可退金额（单位：元）
     */
    private String maxRefundAmountYuan;
    /**
     * 可退券列表
     */
    private List<ReceiptInfo> receiptList;
    /**
     * 退款金额组成
     */
    private List<RefundAmountItem> refundAmountItemList;

    /**
     * 可退券信息
     */
    @Data
    @EqualsAndHashCode(callSuper = false)
    public static class ReceiptInfo {
        /**
         * 券id，券码唯一键
         */
        private String receiptId;
        /**
         * 券码，美团券：10位数字，三方码：字符串 WT120230518673335770
         */
        private String receiptCode;
        /**
         * 券码验券门店ID
         */
        private String receiptVerifyShopId;
        /**
         * 券码验券门店名称
         */
        private String receiptVerifyShopName;
        /**
         * 券码验券日期（时间戳）
         */
        private Long receiptVerifyDate;
        /**
         * 券码验券日期，格式：yyyy-MM-dd HH:mm:ss
         */
        private String receiptVerifyDateText;
    }

    /**
     * 退款金额组成
     */
    @Data
    @EqualsAndHashCode(callSuper = false)
    public static class RefundAmountItem {
        /**
         * 资金类型
         */
        private Integer amountType;
        /**
         * 优惠名称
         */
        private String title;
        /**
         * 优惠金额（单位：分）
         */
        private Integer value;
        /**
         * 优惠金额（单位：元）
         */
        private Double valueYuan;
        /**
         * 是否展示可退回
         */
        private Boolean refundable;
    }
}
