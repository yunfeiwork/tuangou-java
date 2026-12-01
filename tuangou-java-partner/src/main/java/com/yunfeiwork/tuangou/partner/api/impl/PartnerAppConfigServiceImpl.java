package com.yunfeiwork.tuangou.partner.api.impl;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.fastjson.TypeReference;
import com.yunfeiwork.tuangou.common.bean.Response;
import com.yunfeiwork.tuangou.partner.api.PartnerAppConfigService;
import com.yunfeiwork.tuangou.partner.api.PartnerService;
import lombok.RequiredArgsConstructor;
import org.apache.commons.lang3.StringUtils;

import static com.yunfeiwork.tuangou.partner.constant.ApiUrlConstants.API_HOST;
import static com.yunfeiwork.tuangou.partner.constant.ApiUrlConstants.SET_APP_CONFIG_URL;

/**
 * 应用配置接口
 *
 * @author <a href="https://gitee.com/yunfeiwork">yunfeiwork</a>
 */
@RequiredArgsConstructor
public class PartnerAppConfigServiceImpl implements PartnerAppConfigService {

    private final PartnerService partnerService;

    @Override
    public Response<Object> setNotifyUrl(String type, String notifyUrl) {
        return setNotifyUrl(type, notifyUrl, null);
    }

    @Override
    public Response<Object> setNotifyUrl(String type, String notifyUrl, String opPoiId) {
        if (StringUtils.isBlank(type)) {
            return Response.fail("回调类型不能为空");
        }
        if (StringUtils.isBlank(notifyUrl)) {
            return Response.fail("回调地址不能为空");
        }
        JSONObject param = new JSONObject();
        param.put("type", type);
        param.put("notifyUrl", notifyUrl);
        param.put("opPoiId", opPoiId);
        String result = partnerService.post(getUrl(SET_APP_CONFIG_URL), param.toJSONString());
        return JSON.parseObject(result, new TypeReference<Response<Object>>() {
        });
    }

    private String getUrl(String path) {
        return StringUtils.isNotEmpty(partnerService.getPartnerConfig().getApiHostUrl()) ? String.format(path, partnerService.getPartnerConfig().getApiHostUrl()) : String.format(path, API_HOST);
    }
}
