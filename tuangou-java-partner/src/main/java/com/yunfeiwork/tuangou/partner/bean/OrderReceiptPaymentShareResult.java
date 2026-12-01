package com.yunfeiwork.tuangou.partner.bean;

import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serializable;
import java.util.List;

/**
 * 订单券码分摊金额查询结果
 *
 * @author <a href="https://gitee.com/yunfeiwork">yunfeiwork</a>
 */
@Data
@EqualsAndHashCode(callSuper = false)
public class OrderReceiptPaymentShareResult implements Serializable {

    private static final long serialVersionUID = 1L;
    /**
     * 券码分摊明细
     */
    private List<PaymentShare> result;

    /**
     * 券码分摊明细
     */
    @Data
    @EqualsAndHashCode(callSuper = false)
    public static class PaymentShare {
        /**
         * 券码
         */
        private String receiptCode;
        /**
         * 分摊金额
         */
        private Double amount;
        /**
         * 分摊金额类型：-1-验证金额（用户实付+平台优惠），2-抵用券，5-积分，6-立减，8-商户抵用券，10-C端美团支付，
         * 12-优惠代码，15-美团立减，17-商家立减，18-美团商家立减，21-次卡，22-打折卡，23-B端美团支付，
         * 24-全渠道会员券，25-pos支付，26-线下认款平台，28-商家折上折
         */
        private Integer amountType;
        /**
         * 当前优惠类型中平台分摊金额
         */
        private String platformAmount;
        /**
         * 当前优惠类型中商家分摊金额
         */
        private String merchantAmount;
    }
}
