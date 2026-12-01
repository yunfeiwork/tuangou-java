package com.yunfeiwork.tuangou.partner.api;

import com.yunfeiwork.tuangou.common.bean.Response;
import com.yunfeiwork.tuangou.partner.bean.OrderExternalProfitDetailResult;
import com.yunfeiwork.tuangou.partner.bean.OrderReceiptPaymentShareResult;

/**
 * <pre>
 * 订单服务相关接口
 *
 * 文档地址：https://doc.yunfeiapi.com
 * </pre>
 *
 * @author <a href="https://gitee.com/yunfeiwork">yunfeiwork</a>
 */
public interface PartnerOrderService {

    /**
     * 订单券码分摊金额查询（仅适用于美团服务零售门店）
     *
     * @param orderId   订单id，验券接口返回的
     * @param opBizCode 客户代码，服务零售（客户）授权后可查询已授权美团服务零售客户接口
     * @return 券码分摊金额
     */
    Response<OrderReceiptPaymentShareResult> receiptPaymentShares(String orderId, String opBizCode);

    /**
     * 订单券码分摊金额查询（仅适用于美团服务零售门店）
     *
     * @param orderId   订单id，验券接口返回的
     * @param opBizCode 客户代码，服务零售（客户）授权后可查询已授权美团服务零售客户接口
     * @param orderType 订单类型：0-团购，1-非团购，默认0
     * @param platform  团购平台：meituan=美团（如果没传值则默认美团）
     * @return 券码分摊金额
     */
    Response<OrderReceiptPaymentShareResult> receiptPaymentShares(String orderId, String opBizCode, Integer orderType, String platform);

    /**
     * 查询团购订单结算扩展明细（当前适用于美团到店餐饮门店）
     *
     * @param opPoiId     门店ID
     * @param receiptCode 券码
     * @param dealId      套餐ID
     * @return 结算明细
     */
    Response<OrderExternalProfitDetailResult> orderExternalProfitDetail(String opPoiId, String receiptCode, Long dealId);

    /**
     * 查询团购订单结算扩展明细（当前适用于美团到店餐饮门店）
     *
     * @param platform    平台：meituan=美团（如果没传值则默认美团）
     * @param opPoiId     门店ID，云飞API侧门店ID
     * @param receiptCode 券码
     * @param dealId      套餐ID
     * @return 结算明细
     */
    Response<OrderExternalProfitDetailResult> orderExternalProfitDetail(String platform, String opPoiId, String receiptCode, Long dealId);
}
