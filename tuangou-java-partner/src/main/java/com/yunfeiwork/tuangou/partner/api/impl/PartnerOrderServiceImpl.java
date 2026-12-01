package com.yunfeiwork.tuangou.partner.api.impl;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.fastjson.TypeReference;
import com.yunfeiwork.tuangou.common.bean.Response;
import com.yunfeiwork.tuangou.partner.api.PartnerOrderService;
import com.yunfeiwork.tuangou.partner.api.PartnerService;
import com.yunfeiwork.tuangou.partner.bean.OrderExternalProfitDetailResult;
import com.yunfeiwork.tuangou.partner.bean.OrderReceiptPaymentShareResult;
import com.yunfeiwork.tuangou.partner.constant.SysConstants;
import lombok.RequiredArgsConstructor;
import org.apache.commons.lang3.StringUtils;

import static com.yunfeiwork.tuangou.partner.constant.ApiUrlConstants.*;

/**
 * 订单服务接口
 *
 * @author <a href="https://gitee.com/yunfeiwork">yunfeiwork</a>
 */
@RequiredArgsConstructor
public class PartnerOrderServiceImpl implements PartnerOrderService {

    private final PartnerService partnerService;

    @Override
    public Response<OrderReceiptPaymentShareResult> receiptPaymentShares(String orderId, String opBizCode) {
        return receiptPaymentShares(orderId, opBizCode, null, null);
    }

    @Override
    public Response<OrderReceiptPaymentShareResult> receiptPaymentShares(String orderId, String opBizCode, Integer orderType, String platform) {
        if (StringUtils.isBlank(orderId)) {
            return Response.fail("订单id不能为空");
        }
        if (StringUtils.isBlank(opBizCode)) {
            return Response.fail("客户代码不能为空");
        }
        if (StringUtils.isBlank(platform)) {
            platform = SysConstants.Platform.MEITUAN;
        }
        JSONObject param = new JSONObject();
        param.put("orderId", orderId);
        param.put("opBizCode", opBizCode);
        param.put("orderType", orderType);
        param.put("platform", platform);
        String result = partnerService.post(getUrl(ORDER_RECEIPT_PAYMENT_SHARES_URL), param.toJSONString());
        return JSON.parseObject(result, new TypeReference<Response<OrderReceiptPaymentShareResult>>() {
        });
    }

    @Override
    public Response<OrderExternalProfitDetailResult> orderExternalProfitDetail(String opPoiId, String receiptCode, Long dealId) {
        return orderExternalProfitDetail(null, opPoiId, receiptCode, dealId);
    }

    @Override
    public Response<OrderExternalProfitDetailResult> orderExternalProfitDetail(String platform, String opPoiId, String receiptCode, Long dealId) {
        if (StringUtils.isBlank(opPoiId)) {
            return Response.fail("opPoiId不能为空");
        }
        if (StringUtils.isBlank(receiptCode)) {
            return Response.fail("券码不能为空");
        }
        if (dealId == null) {
            return Response.fail("套餐ID不能为空");
        }
        if (StringUtils.isBlank(platform)) {
            platform = SysConstants.Platform.MEITUAN;
        }
        JSONObject param = new JSONObject();
        param.put("opPoiId", opPoiId);
        param.put("receiptCode", receiptCode);
        param.put("dealId", dealId);
        param.put("platform", platform);
        String result = partnerService.post(getUrl(TUANGOU_ORDER_EXTERNAL_PROFIT_DETAIL_URL), param.toJSONString());
        return JSON.parseObject(result, new TypeReference<Response<OrderExternalProfitDetailResult>>() {
        });
    }

    private String getUrl(String path) {
        return StringUtils.isNotEmpty(partnerService.getPartnerConfig().getApiHostUrl()) ? String.format(path, partnerService.getPartnerConfig().getApiHostUrl()) : String.format(path, API_HOST);
    }
}
