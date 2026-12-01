package com.yunfeiwork.tuangou.partner.constant;

public interface ApiUrlConstants {

    String API_HOST = "http://wspacebot.yunfeiwork.com";
    /**
     * 获取access_token
     */
    String GET_ACCESS_TOKEN_URL = "%s/wspace-openapi/oauth/token";

    /**
     * 查询余额
     */
    String QUERY_API_BALANCE_URL = "%s/wspace-openapi/partner/apibalance";

    /**
     * 已授权门店查询
     */
    String POI_INFO_LIST_URL = "%s/wspace-openapi/partner/tuangou/pageQueryPoiList";

    /**
     * 应用绑定门店
     */
    String APP_BIND_SHOP_URL = "%s/wspace-openapi/partner/app/bind/shop";

    /**
     * 查询已授权美团服务零售客户
     */
    String QUERY_MEITUAN_AUTHORIZE_CLIENT_URL = "%s/wspace-openapi/partner/meituan/get-ddzhkh-authorize";

    /**
     * 设置WebHook(回调)通知地址
     */
    String SET_APP_CONFIG_URL = "%s/wspace-openapi/partner/set-appconfig";

    /**
     * 获取门店团购信息
     */
    String QUERY_TUANGOU_PRODUCT_URL = "%s/wspace-openapi/partner/tuangou/queryshopdeal";
    /**
     * 消费券
     */
    String CONSUMER_COUPON_URL = "%s/wspace-openapi/partner/tuangou/receipt/consume";

    /**
     * 撤销验券
     */
    String REVERSE_CONSUME_COUPON_URL = "%s/wspace-openapi/partner/tuangou/reverse/consume";

    /**
     * 批量撤销验券
     */
    String BATCH_REVERSE_CONSUME_COUPON_URL = "%s/wspace-openapi/partner/tuangou/batch/reverse/consume";

    /**
     * 手机号查询可用团购券
     */
    String QUERY_COUPON_BY_MOBILE_URL = "%s/wspace-openapi/partner/tuangou/receipt/querybymobile";

    /**
     * 团购退款预校验
     */
    String TUANGOU_REFUND_VALID_URL = "%s/wspace-openapi/partner/tuangou/refund/valid";

    /**
     * 团购退款申请
     */
    String TUANGOU_REFUND_APPLY_URL = "%s/wspace-openapi/partner/tuangou/refund/apply";

    /**
     * 团购退款信息查询
     */
    String TUANGOU_REFUND_INFO_URL = "%s/wspace-openapi/partner/tuangou/refund/info";

    /**
     * 团购退款审核
     */
    String TUANGOU_REFUND_AUDIT_URL = "%s/wspace-openapi/partner/tuangou/refund/audit";

    /**
     * 订单券码分摊金额查询
     */
    String ORDER_RECEIPT_PAYMENT_SHARES_URL = "%s/wspace-openapi/partner/order/receipt/paymentshares";

    /**
     * 查询团购订单结算扩展明细
     */
    String TUANGOU_ORDER_EXTERNAL_PROFIT_DETAIL_URL = "%s/wspace-openapi/partner/tuangou/orderExternalProfitDetail";

    /**
     * 预订API-预订规则推送（仅美团到店综合）
     */
    String BOOKING_SHOP_RULE_URL = "%s/wspace-openapi/partner/yuding/shoprule/booking";

    /**
     * 预订API-一品多态门店信息查询（仅美团到店综合）
     */
    String BOOKING_SHOP_QUERY_URL = "%s/wspace-openapi/partner/yuding/dealgroupbook-shopquery";

    /**
     * 预订API-团购商品查询（仅美团到店综合）
     */
    String BOOKING_DEAL_GROUP_PRODUCT_URL = "%s/wspace-openapi/partner/yuding/dealgroup/product/query";

    /**
     * 预订API-包型包间查询（仅美团到店综合）
     */
    String BOOKING_ROOM_QUERY_URL = "%s/wspace-openapi/partner/yuding/room/query";

    /**
     * 预订API-包型包间推送（仅美团到店综合）
     */
    String BOOKING_ROOM_SYNC_URL = "%s/wspace-openapi/partner/yuding/room/sync";

    /**
     * 预订API-删除包型（仅美团到店综合）
     */
    String BOOKING_ROOM_DELETE_URL = "%s/wspace-openapi/partner/yuding/room/delete";

    /**
     * 预订API-团购包间信息推送（仅美团到店综合）
     */
    String BOOKING_DEAL_ROOM_URL = "%s/wspace-openapi/partner/yuding/dealgroup/relate/room";

    /**
     * 预订API-团购可订信息推送（仅美团到店综合）
     */
    String BOOKING_DEAL_BOOKING_URL = "%s/wspace-openapi/partner/yuding/dealgroup/relate/booking";

    /**
     * 预订API-门店超值套餐同步（仅美团到店综合）
     */
    String BOOKING_GREAT_VALUE_URL = "%s/wspace-openapi/partner/yuding/dealgroup/greatvalue/sync";

    /**
     * 预订API-更新三方库存（仅美团到店综合）
     */
    String BOOKING_UPDATE_STOCK_URL = "%s/wspace-openapi/partner/yuding/updatestock";

    /**
     * 预订API-场馆实时库存同步（仅美团到店综合）
     */
    String BOOKING_STOCK_SYNC_URL = "%s/wspace-openapi/partner/yuding/thirdParty/stockSync";

    /**
     * 预订API-用户到店核销（仅美团到店综合）
     */
    String BOOKING_ISV_CONSUME_URL = "%s/wspace-openapi/partner/yuding/isvconsume";

    /**
     * 预订API-预订结果回调（仅美团到店综合）
     */
    String BOOKING_BOOK_RESULT_URL = "%s/wspace-openapi/partner/yuding/bookresultcallback";

    /**
     * 预订API-取消预订审核回调（仅美团到店综合）
     */
    String BOOKING_REFUND_AUDIT_URL = "%s/wspace-openapi/partner/yuding/refundauditresult";

    /**
     * 预订API-商家主动申请部分退款（仅美团到店综合）
     */
    String BOOKING_MERCHANT_REFUND_URL = "%s/wspace-openapi/partner/yuding/merchantapply/refund";

    /*
     * ===== 已下线接口（不可用，请勿对接）=====
     * 以下接口官方已下线，原文档链接已失效（HTTP 404），云飞API侧未提供可用地址，SDK 不提供实现：
     * 1. 按券查询待入账账单（2025-09-11 上线）：https://doc.yunfeiapi.com/9031834m0
     * 2. 单一门店评论数据查询（2025-07-27 上线）：https://doc.yunfeiapi.com/9031831m0
     */
}
