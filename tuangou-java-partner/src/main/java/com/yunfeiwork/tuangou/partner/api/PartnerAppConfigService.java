package com.yunfeiwork.tuangou.partner.api;

import com.yunfeiwork.tuangou.common.bean.Response;

/**
 * <pre>
 * 应用配置相关接口，如：设置WebHook(回调)通知地址
 *
 * 文档地址：https://doc.yunfeiapi.com
 * </pre>
 *
 * @author <a href="https://gitee.com/yunfeiwork">yunfeiwork</a>
 */
public interface PartnerAppConfigService {

    /**
     * 设置WebHook(回调)通知地址，整个应用（appId）下所有门店共用一个回调地址
     *
     * @param type      回调类型，见 {@link com.yunfeiwork.tuangou.partner.constant.SysConstants.NotifyType}
     * @param notifyUrl 回调接口地址
     * @return 设置结果
     */
    Response<Object> setNotifyUrl(String type, String notifyUrl);

    /**
     * 设置WebHook(回调)通知地址
     *
     * @param type      回调类型，见 {@link com.yunfeiwork.tuangou.partner.constant.SysConstants.NotifyType}
     * @param notifyUrl 回调接口地址
     * @param opPoiId   云飞API侧门店ID，非必传；若有值则按门店来配置回调地址，不传则表示整个应用（appId）下所有门店共用一个回调地址
     * @return 设置结果
     */
    Response<Object> setNotifyUrl(String type, String notifyUrl, String opPoiId);
}
