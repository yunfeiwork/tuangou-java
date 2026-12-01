package com.yunfeiwork.tuangou.partner.constant;

public interface SysConstants {
    interface Platform {
        String MEITUAN = "meituan";
        String DOUYIN = "douyin";
        String KUAISHOU = "kuaishou";
    }

    interface BusinessType {
        String DDZH = "DDZH";
        String DDCY = "DDCY";
    }

    interface ConsumerType {
        /**
         * 查询
         */
        String QUERY = "1";
        /**
         * 核销
         */
        String VERIFY = "2";
    }

    interface RefundAuditResult {
        /**
         * 同意
         */
        String AGREE = "1";
        /**
         * 拒绝
         */
        String REJECT = "2";
    }

    interface NotifyType {
        /**
         * 门店同步结果通知
         */
        String SHOP_SYNC = "shop_sync";
        /**
         * 门店授权结果通知
         */
        String SHOP_AUTH = "shop_auth";
        /**
         * 服务零售客户授权结果通知
         */
        String DDZHKH_AUTH = "ddzhkh_auth";
        /**
         * 取消预订
         */
        String CANCEL_BOOKING = "M5810001";
        /**
         * 预订结果同步
         */
        String BOOKING_SYNC = "M5810003";
        /**
         * 用户撤销退款通知
         */
        String USER_CANCEL_REFUND = "M5810005";
        /**
         * 取消预订审核
         */
        String CANCEL_BOOKING_AUDIT = "M5810013";
        /**
         * 开始预订
         */
        String BOOKING_START = "M5810017";
        /**
         * 核销状态查询
         */
        String VERIFY_STATUS_QUERY = "M5810023";
        /**
         * 预订设备启动
         */
        String BOOKING_DEVICE_START = "M5810027";
        /**
         * 预订核销同步
         */
        String BOOKING_VERIFY_SYNC = "M5810031";
        /**
         * 多商品库存批量查询接口
         */
        String SKU_STOCK_BATCH_QUERY = "M5810033";
        /**
         * 包型包间推送结果通知
         */
        String PACKAGE_ROOM_PUSH = "M5810162";
        /**
         * 订单退款信息推送
         */
        String ORDER_REFUND_PUSH = "M5810173";
        /**
         * 包型包间审核结果通知
         */
        String PACKAGE_ROOM_AUDIT = "M5810247";
    }
}
