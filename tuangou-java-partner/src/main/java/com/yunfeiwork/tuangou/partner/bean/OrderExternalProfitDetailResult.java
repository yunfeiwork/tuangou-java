package com.yunfeiwork.tuangou.partner.bean;

import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serializable;
import java.util.List;

/**
 * 团购订单结算扩展明细结果（美团到店餐饮）
 *
 * @author <a href="https://gitee.com/yunfeiwork">yunfeiwork</a>
 */
@Data
@EqualsAndHashCode(callSuper = false)
public class OrderExternalProfitDetailResult implements Serializable {

    private static final long serialVersionUID = 1L;
    /**
     * 结算明细列表
     */
    private List<ProfitDetail> result;

    /**
     * 结算明细
     */
    @Data
    @EqualsAndHashCode(callSuper = false)
    public static class ProfitDetail {
        /**
         * 团购券券号
         */
        private String orderItemId;
        /**
         * 订单号
         */
        private String orderId;
        /**
         * 美团门店ID
         */
        private Long poiId;
        /**
         * 美团项目ID，等同DealID
         */
        private Long productId;
        /**
         * 流水类型，包括：消费、撤销、已消费退款、保险投保，保险退保
         */
        private String traceType;
        /**
         * 下单时间，精确到秒
         */
        private String orderCreateTime;
        /**
         * 验券时间，精确到秒
         */
        private String useTime;
        /**
         * 撤销时间，精确到秒
         */
        private String cancelTime;
        /**
         * 退款时间，精确到秒
         */
        private String refundTime;
        /**
         * 入账时间，精确到秒
         */
        private String gmtCreateTime;
        /**
         * 原价（单位：分）
         */
        private String originalPrice;
        /**
         * 团购项目在美团平台的销售价格，包含打包费(如有)（单位：分）
         */
        private String salePrice;
        /**
         * 商家应得，表示美团最终结算给商家的金额。运算逻辑为：售价-商家承担促销费-服务费-其他费用-退款
         */
        private String partnerIncome;
        /**
         * 商家承担退款
         */
        private String refund;
        /**
         * 服务费汇总，包含美团收取的平台服务费，商家与合作商合作期间内产生的商业支持服务费
         */
        private String serviceTotal;
        /**
         * 服务费明细，包含 serviceFee（平台技术服务费）、deliveryFee（配送服务费）、adFee（订单通推广费）、
         * mtUnionOdpFee（渠道推广费）、sjlmAdIncome（赏金联盟推广费）、drfxFee（达人分销服务费）
         */
        private Object serviceDTO;
        /**
         * 其他费用total
         */
        private String otherIncomeTotal;
        /**
         * 其他费用明细，包含 insuranceAmount（安心吃保险费用）、partnerSelfDeliverFee（商家自配配送费，负数）、
         * publicBenefitFee（公益捐款）、jyeztgAdFee（交易额转推广费）、ycskAdFee（远程锁客节省转推广费）、
         * sdfAdFee（随单返转推广费）、sharedAmount（美团服务商代运营服务费）、agentCommissionAmount（商家与合作商合作期间内产生的费用）
         */
        private Object otherIncomeDTO;
        /**
         * 促消费total
         */
        private String bizCostTotal;
        /**
         * 营销账户抵扣金额，指门店报名美团神会员等活动时的活动相关金额
         */
        private String bizCostByAccount;
        /**
         * 顾客实付（单位：分）
         */
        private String payAmount;
        /**
         * 平台补贴（单位：分）
         */
        private String mtPreTotal;
        /**
         * 菜品优惠金额
         */
        private Object menuItemDiscountAmount;
        /**
         * 促消费明细，包含 bizCost（商家促销金额，单位：分）、deliverDiscountFee（配送费活动减免）
         */
        private Object bizCostDTO;
    }
}
