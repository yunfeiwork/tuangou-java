package com.yunfeiwork.tuangou.partner.api.impl;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.fastjson.TypeReference;
import com.yunfeiwork.tuangou.common.bean.Response;
import com.yunfeiwork.tuangou.partner.api.PartnerBizService;
import com.yunfeiwork.tuangou.partner.api.PartnerService;
import com.yunfeiwork.tuangou.partner.bean.*;
import com.yunfeiwork.tuangou.partner.constant.SysConstants;
import lombok.RequiredArgsConstructor;
import org.apache.commons.lang3.StringUtils;

import java.util.List;

import static com.yunfeiwork.tuangou.partner.constant.ApiUrlConstants.*;

/**
 * 团购验券业务接口
 *
 * @author <a href="https://gitee.com/yunfeiwork">yunfeiwork</a>
 */
@RequiredArgsConstructor
public class PartnerBizServiceImpl implements PartnerBizService {

    private final PartnerService partnerService;

    @Override
    public Response<ApiBalanceResult> apiBalance() {
        return apiBalance(null);
    }

    @Override
    public Response<ApiBalanceResult> apiBalance(String appId) {
        if (StringUtils.isNotBlank(appId)) {
            partnerService.switchoverTo(appId);
        }
        String result = partnerService.post(getUrl(QUERY_API_BALANCE_URL), "{}");
        return JSON.parseObject(result, new TypeReference<Response<ApiBalanceResult>>() {
        });
    }

    @Override
    public Response<List<OpPoiInfoResult>> poiInfoList(String opPoiId, int page) {
        return poiInfoList(opPoiId, null, page, 10);
    }

    @Override
    public Response<List<OpPoiInfoResult>> poiInfoList(String opPoiId, String opBizCode, int page) {
        return poiInfoList(opPoiId, opBizCode, page, 10);
    }

    @Override
    public Response<List<OpPoiInfoResult>> poiInfoList(String opPoiId, String opBizCode, int page, int limit) {
        if (page <= 0) {
            page = 1;
        }
        if (limit <= 0) {
            limit = 10;
        }
        JSONObject jsonObject = new JSONObject();
        jsonObject.put("opPoiId", opPoiId);
        jsonObject.put("opBizCode", opBizCode);
        jsonObject.put("page", page);
        jsonObject.put("limit", limit);
        String result = partnerService.post(getUrl(POI_INFO_LIST_URL), jsonObject.toJSONString());
        return JSON.parseObject(result, new TypeReference<Response<List<OpPoiInfoResult>>>() {
        });
    }

    @Override
    public Response<AppBindShopResult> bindMeituanShop(AppBindMeituanShop param) {
        if (StringUtils.isBlank(param.getMtAccountId())) {
            return Response.fail("美团管理员账号不能为空");
        }
        if (StringUtils.isBlank(param.getMtShopId())) {
            return Response.fail("美团门店ID不能为空");
        }
        if (StringUtils.isBlank(param.getName())) {
            return Response.fail("门店名称不能为空");
        }
        if (StringUtils.isBlank(param.getMtAccountName())) {
            return Response.fail("商家资质 -> 公司名称 or 账号中文名称不能为空");
        }
        if (StringUtils.isBlank(param.getBusinessType())) {
            return Response.fail("业务类型不能为空");
        }
        String result = partnerService.post(getUrl(APP_BIND_SHOP_URL), param.toJson());
        return JSON.parseObject(result, new TypeReference<Response<AppBindShopResult>>() {
        });
    }

    @Override
    public Response<AppBindShopResult> bindDouyinShop(String dyAccountId, String dyShopId) {
        return bindDouyinShop(null, dyAccountId, dyShopId);
    }

    @Override
    public Response<AppBindShopResult> bindDouyinShop(String opPoiId, String dyAccountId, String dyShopId) {
        return bindDouyinShop(new AppBindDouyinShop(opPoiId, dyAccountId, dyShopId, SysConstants.BusinessType.DDZH));
    }

    @Override
    public Response<AppBindShopResult> bindDouyinShop(AppBindDouyinShop param) {
        if (StringUtils.isBlank(param.getDyAccountId())) {
            return Response.fail("抖音管理员账号不能为空");
        }
        if (StringUtils.isBlank(param.getDyShopId())) {
            return Response.fail("抖音门店ID不能为空");
        }
        String result = partnerService.post(getUrl(APP_BIND_SHOP_URL), param.toJson());
        return JSON.parseObject(result, new TypeReference<Response<AppBindShopResult>>() {
        });
    }

    @Override
    public Response<AppBindShopResult> bindKuaishouShop(String ksAccountId, String ksMerchantId, String ksPoiId) {
        return bindKuaishouShop(null, ksAccountId, ksMerchantId, ksPoiId);
    }

    @Override
    public Response<AppBindShopResult> bindKuaishouShop(String opPoiId, String ksAccountId, String ksMerchantId, String ksPoiId) {
        return bindKuaishouShop(new AppBindKuaishouShop(opPoiId, ksAccountId, ksMerchantId, ksPoiId, SysConstants.BusinessType.DDZH));
    }

    @Override
    public Response<AppBindShopResult> bindKuaishouShop(AppBindKuaishouShop param) {
        if (StringUtils.isBlank(param.getKsAccountId())) {
            return Response.fail("快手账号ID不能为空");
        }
        if (StringUtils.isBlank(param.getKsMerchantId())) {
            return Response.fail("快手商家ID不能为空");
        }
        if (StringUtils.isBlank(param.getKsPoiId())) {
            return Response.fail("快手门店ID不能为空");
        }
        if (StringUtils.isBlank(param.getBusinessType())) {
            return Response.fail("业务类型不能为空");
        }
        String result = partnerService.post(getUrl(APP_BIND_SHOP_URL), param.toJson());
        return JSON.parseObject(result, new TypeReference<Response<AppBindShopResult>>() {
        });
    }

    @Override
    public Response<MeituanAuthorizeClientResult> queryMeituanAuthorizeClient(int page) {
        return queryMeituanAuthorizeClient(page, 50);
    }

    @Override
    public Response<MeituanAuthorizeClientResult> queryMeituanAuthorizeClient(int page, int limit) {
        if (page <= 0) {
            page = 1;
        }
        if (limit <= 0 || limit > 50) {
            limit = 50;
        }
        JSONObject param = new JSONObject();
        param.put("page", page);
        param.put("limit", limit);
        String result = partnerService.post(getUrl(QUERY_MEITUAN_AUTHORIZE_CLIENT_URL), param.toJSONString());
        return JSON.parseObject(result, new TypeReference<Response<MeituanAuthorizeClientResult>>() {
        });
    }

    @Override
    public Response<List<TuangouProductInfo>> queryMeituanTuangouProduct(int page, String opPoiId) {
        return queryMeituanTuangouProduct(page, opPoiId, null);
    }

    @Override
    public Response<List<TuangouProductInfo>> queryMeituanTuangouProduct(int page, String opPoiId, String dealType) {
        return queryTuangouProduct(page, opPoiId, SysConstants.Platform.MEITUAN, null, dealType);
    }

    @Override
    public Response<List<TuangouProductInfo>> queryDouyinTuangouProduct(String opPoiId, String cursor) {
        return queryDouyinTuangouProduct(opPoiId, cursor, null);
    }

    @Override
    public Response<List<TuangouProductInfo>> queryDouyinTuangouProduct(String opPoiId, String cursor, String dealType) {
        return queryTuangouProduct(-1, opPoiId, SysConstants.Platform.DOUYIN, cursor, dealType);
    }

    @Override
    public Response<List<TuangouProductInfo>> queryTuangouProduct(int page, String opPoiId, String platform, String cursor, String dealType) {
        return queryTuangouProduct(page, opPoiId, platform, cursor, dealType, null, null);
    }

    @Override
    public Response<List<TuangouProductInfo>> queryTuangouProduct(int page, String opPoiId, String platform, String cursor, String dealType, Long dealGroupId, String syncField) {
        if (StringUtils.isBlank(opPoiId)) {
            return Response.fail("opPoiId不能为空");
        }
        JSONObject param = new JSONObject();
        if (!SysConstants.Platform.DOUYIN.equals(platform)) {
            param.put("page", page);
        }
        param.put("opPoiId", opPoiId);
        param.put("platform", platform);
        if (SysConstants.Platform.DOUYIN.equals(platform)) {
            param.put("cursor", cursor);
        }
        param.put("dealType", dealType);
        param.put("dealGroupId", dealGroupId);
        param.put("syncField", syncField);
        String result = partnerService.post(getUrl(QUERY_TUANGOU_PRODUCT_URL), param.toJSONString());
        return JSON.parseObject(result, new TypeReference<Response<List<TuangouProductInfo>>>() {
        });
    }

    @Override
    public Response<List<TuangouProductInfo>> queryTuangouProductByDealGroupId(String opPoiId, Long dealGroupId) {
        if (dealGroupId == null) {
            return Response.fail("dealGroupId不能为空");
        }
        return queryTuangouProduct(1, opPoiId, SysConstants.Platform.MEITUAN, null, null, dealGroupId, null);
    }

    @Override
    public Response<List<TuangouProductInfo>> syncTuangouProductField(int page, String opPoiId, String dealType, String syncField) {
        if (StringUtils.isBlank(syncField)) {
            return Response.fail("syncField不能为空");
        }
        return queryTuangouProduct(page, opPoiId, SysConstants.Platform.MEITUAN, null, dealType, null, syncField);
    }

    @Override
    public Response<CouponInfoResult> queryMeituanCoupon(String opPoiId, String receiptCode) {
        return queryCoupon(opPoiId, receiptCode, SysConstants.Platform.MEITUAN, SysConstants.ConsumerType.QUERY);
    }

    @Override
    public Response<CouponInfoResult> queryDouyinCoupon(String opPoiId, String receiptCode) {
        return queryCoupon(opPoiId, receiptCode, SysConstants.Platform.DOUYIN, SysConstants.ConsumerType.QUERY);
    }

    @Override
    public Response<CouponInfoResult> queryKuaishouCoupon(String opPoiId, String receiptCode) {
        return queryCoupon(opPoiId, receiptCode, SysConstants.Platform.KUAISHOU, SysConstants.ConsumerType.QUERY);
    }

    @Override
    public Response<CouponInfoResult> queryCoupon(String opPoiId, String receiptCode, String platform, String type) {
        return consumerCoupon(opPoiId, receiptCode, platform, type, null);
    }

    @Override
    public Response<CouponInfoResult> verifyMeituanCoupon(String opPoiId, String receiptCode) {
        return verifyMeituanCoupon(opPoiId, receiptCode, null);
    }

    @Override
    public Response<CouponInfoResult> verifyMeituanCoupon(String opPoiId, String receiptCode, Integer verifyCount) {
        return verifyMeituanCoupon(opPoiId, receiptCode, verifyCount, null, null);
    }

    @Override
    public Response<CouponInfoResult> verifyMeituanCoupon(String opPoiId, String receiptCode, Integer verifyCount, String appShopAccount, String appShopAccountName) {
        return consumerCoupon(opPoiId, receiptCode, SysConstants.Platform.MEITUAN, SysConstants.ConsumerType.VERIFY, verifyCount, appShopAccount, appShopAccountName);
    }

    @Override
    public Response<CouponInfoResult> verifyDouyinCoupon(String opPoiId, String receiptCode) {
        return verifyDouyinCoupon(opPoiId, receiptCode, null);
    }

    @Override
    public Response<CouponInfoResult> verifyDouyinCoupon(String opPoiId, String receiptCode, Integer verifyCount) {
        return verifyDouyinCoupon(opPoiId, receiptCode, verifyCount, null, null);
    }

    @Override
    public Response<CouponInfoResult> verifyDouyinCoupon(String opPoiId, String receiptCode, Integer verifyCount, String appShopAccount, String appShopAccountName) {
        return consumerCoupon(opPoiId, receiptCode, SysConstants.Platform.DOUYIN, SysConstants.ConsumerType.VERIFY, verifyCount, appShopAccount, appShopAccountName);
    }

    @Override
    public Response<CouponInfoResult> verifyKuaishouCoupon(String opPoiId, String receiptCode, Integer verifyCount) {
        return verifyKuaishouCoupon(opPoiId, receiptCode, verifyCount, null, null);
    }

    @Override
    public Response<CouponInfoResult> verifyKuaishouCoupon(String opPoiId, String receiptCode, Integer verifyCount, String appShopAccount, String appShopAccountName) {
        return consumerCoupon(opPoiId, receiptCode, SysConstants.Platform.KUAISHOU, SysConstants.ConsumerType.VERIFY, verifyCount, appShopAccount, appShopAccountName);
    }

    @Override
    public Response<CouponInfoResult> easyQueryCoupon(String opPoiId, String receiptCode) {
        if (StringUtils.isBlank(receiptCode)) {
            return Response.fail("券码不能为空");
        }
        //判断券码是否为抖音短链接，实例：https://v.douyin.com/iahussE6/
        if (receiptCode.contains("https") && receiptCode.contains("douyin.com")) {
            //抖音短链接转长链接
            return queryDouyinCoupon(opPoiId, receiptCode);
        }

        int length = receiptCode.length();
        if (length <= 13) {
            return queryMeituanCoupon(opPoiId, receiptCode);
        } else if (length == 15) {
            return queryDouyinCoupon(opPoiId, receiptCode);
        } else {
            return Response.fail("未找到券码所属平台");
        }
    }

    @Override
    public Response<CouponInfoResult> easyVerifyCoupon(String opPoiId, String receiptCode, Integer verifyCount) {
        return easyVerifyCoupon(opPoiId, receiptCode, verifyCount, null, null);
    }

    @Override
    public Response<CouponInfoResult> easyVerifyCoupon(String opPoiId, String receiptCode, Integer verifyCount, String appShopAccount, String appShopAccountName) {
        if (StringUtils.isBlank(receiptCode)) {
            return Response.fail("券码不能为空");
        }
        //判断券码是否为抖音短链接，实例：https://v.douyin.com/iahussE6/
        if (receiptCode.contains("https") && receiptCode.contains("douyin.com")) {
            //抖音短链接转长链接
            return verifyDouyinCoupon(opPoiId, receiptCode, verifyCount, appShopAccount, appShopAccountName);
        }

        int length = receiptCode.length();
        if (length <= 13) {
            return verifyMeituanCoupon(opPoiId, receiptCode, verifyCount, appShopAccount, appShopAccountName);
        } else if (length == 15) {
            return verifyDouyinCoupon(opPoiId, receiptCode, verifyCount, appShopAccount, appShopAccountName);
        } else {
            return Response.fail("未找到券码所属平台");
        }
    }

    @Override
    public Response<CouponInfoResult> consumerCoupon(String opPoiId, String receiptCode, String platform, String type, Integer verifyCount) {
        return consumerCoupon(opPoiId, receiptCode, platform, type, verifyCount, null, null);
    }

    @Override
    public Response<CouponInfoResult> consumerCoupon(String opPoiId, String receiptCode, String platform, String type, Integer verifyCount, String appShopAccount, String appShopAccountName) {
        if (StringUtils.isBlank(opPoiId)) {
            return Response.fail("opPoiId不能为空");
        }
        if (StringUtils.isBlank(receiptCode)) {
            return Response.fail("券码不能为空");
        }
        JSONObject param = new JSONObject();
        param.put("opPoiId", opPoiId);
        param.put("receiptCode", receiptCode);
        param.put("platform", platform);
        param.put("type", type);
        param.put("verifyCount", verifyCount);
        param.put("appShopAccount", appShopAccount);
        param.put("appShopAccountName", appShopAccountName);
        String result = partnerService.post(getUrl(CONSUMER_COUPON_URL), param.toJSONString());
        return JSON.parseObject(result, new TypeReference<Response<CouponInfoResult>>() {
        });
    }

    @Override
    public Response<CouponInfoResult> reverseMeituanCoupon(String opPoiId, String receiptCode) {
        return reverseMeituanCoupon(opPoiId, receiptCode, null);
    }

    @Override
    public Response<CouponInfoResult> reverseMeituanCoupon(String opPoiId, String receiptCode, Long dealId) {
        return reverseCoupon(opPoiId, receiptCode, SysConstants.Platform.MEITUAN, dealId);
    }

    @Override
    public Response<CouponInfoResult> reverseDouyinCoupon(String opPoiId, String receiptCode) {
        return reverseCoupon(opPoiId, receiptCode, SysConstants.Platform.DOUYIN, null);
    }

    @Override
    public Response<CouponInfoResult> easyReverseCoupon(String opPoiId, String receiptCode) {
        if (StringUtils.isBlank(receiptCode)) {
            return Response.fail("券码不能为空");
        }
        //判断券码是否为抖音短链接，实例：https://v.douyin.com/iahussE6/
        if (receiptCode.contains("https") && receiptCode.contains("douyin.com")) {
            //抖音短链接转长链接
            return reverseDouyinCoupon(opPoiId, receiptCode);
        }

        int length = receiptCode.length();
        if (length <= 13) {
            return reverseMeituanCoupon(opPoiId, receiptCode);
        } else if (length == 15) {
            return reverseDouyinCoupon(opPoiId, receiptCode);
        } else {
            return Response.fail("未找到券码所属平台");
        }
    }

    @Override
    public Response<CouponInfoResult> reverseCoupon(String opPoiId, String receiptCode, String platform, Long dealId) {
        if (StringUtils.isBlank(opPoiId)) {
            return Response.fail("opPoiId不能为空");
        }
        if (StringUtils.isBlank(receiptCode)) {
            return Response.fail("券码不能为空");
        }
        if (StringUtils.isBlank(platform)) {
            platform = SysConstants.Platform.MEITUAN;
        }
        JSONObject param = new JSONObject();
        param.put("opPoiId", opPoiId);
        param.put("receiptCode", receiptCode);
        param.put("platform", platform);
        if (SysConstants.Platform.MEITUAN.equals(platform)) {
            param.put("dealId", dealId);
        }
        String result = partnerService.post(getUrl(REVERSE_CONSUME_COUPON_URL), param.toJSONString());
        return JSON.parseObject(result, new TypeReference<Response<CouponInfoResult>>() {
        });
    }

    @Override
    public Response<BatchReverseConsumeResult> batchReverseMeituanCoupon(String opPoiId, List<String> receiptCodeList, String orderId) {
        return batchReverseCoupon(opPoiId, receiptCodeList, orderId, SysConstants.Platform.MEITUAN);
    }

    @Override
    public Response<BatchReverseConsumeResult> batchReverseCoupon(String opPoiId, List<String> receiptCodeList, String orderId, String platform) {
        if (StringUtils.isBlank(opPoiId)) {
            return Response.fail("opPoiId不能为空");
        }
        if (receiptCodeList == null || receiptCodeList.isEmpty()) {
            return Response.fail("券码列表不能为空");
        }
        if (StringUtils.isBlank(orderId)) {
            return Response.fail("订单ID不能为空");
        }
        if (StringUtils.isBlank(platform)) {
            platform = SysConstants.Platform.MEITUAN;
        }
        JSONObject param = new JSONObject();
        param.put("opPoiId", opPoiId);
        param.put("receiptCodeList", receiptCodeList);
        param.put("orderId", orderId);
        param.put("platform", platform);
        String result = partnerService.post(getUrl(BATCH_REVERSE_CONSUME_COUPON_URL), param.toJSONString());
        return JSON.parseObject(result, new TypeReference<Response<BatchReverseConsumeResult>>() {
        });
    }

    @Override
    public Response<MobileCouponResult> queryCouponByMobile(String mobile) {
        return queryCouponByMobile(mobile, null, null);
    }

    @Override
    public Response<MobileCouponResult> queryCouponByMobile(String mobile, Long dealId, Long dealGroupId) {
        if (StringUtils.isBlank(mobile)) {
            return Response.fail("手机号不能为空");
        }
        JSONObject param = new JSONObject();
        param.put("mobile", mobile);
        param.put("dealId", dealId);
        param.put("dealGroupId", dealGroupId);
        String result = partnerService.post(getUrl(QUERY_COUPON_BY_MOBILE_URL), param.toJSONString());
        return JSON.parseObject(result, new TypeReference<Response<MobileCouponResult>>() {
        });
    }

    @Override
    public Response<TuangouRefundValidResult> refundValidMeituanCoupon(String opPoiId, List<String> receiptCodes) {
        return refundValidMeituanCoupon(opPoiId, receiptCodes, null, null, null);
    }

    @Override
    public Response<TuangouRefundValidResult> refundValidMeituanCoupon(String opPoiId, List<String> receiptCodes, String orderId, String operatorId, String sequenceId) {
        return refundValid(SysConstants.Platform.MEITUAN, opPoiId, receiptCodes, orderId, operatorId, sequenceId);
    }

    @Override
    public Response<TuangouRefundValidResult> refundValid(String platform, String opPoiId, List<String> receiptCodes, String orderId, String operatorId, String sequenceId) {
        if (StringUtils.isBlank(opPoiId)) {
            return Response.fail("opPoiId不能为空");
        }
        if ((receiptCodes == null || receiptCodes.isEmpty()) && StringUtils.isBlank(orderId)) {
            return Response.fail("券码列表与订单号不能同时为空");
        }
        if (StringUtils.isBlank(platform)) {
            platform = SysConstants.Platform.MEITUAN;
        }
        if (StringUtils.isNotBlank(operatorId) && operatorId.length() > 32) {
            return Response.fail("操作人id长度不能超过32");
        }
        JSONObject param = new JSONObject();
        param.put("platform", platform);
        param.put("opPoiId", opPoiId);
        param.put("receiptCodes", receiptCodes);
        param.put("orderId", orderId);
        param.put("operatorId", operatorId);
        param.put("sequenceId", sequenceId);
        String result = partnerService.post(getUrl(TUANGOU_REFUND_VALID_URL), param.toJSONString());
        return JSON.parseObject(result, new TypeReference<Response<TuangouRefundValidResult>>() {
        });
    }

    @Override
    public Response<TuangouRefundApplyResult> refundApplyMeituanCoupon(String opPoiId, List<String> receiptCodes) {
        return refundApply(TuangouRefundApplyParam.meituanRefund(opPoiId, receiptCodes));
    }

    @Override
    public Response<TuangouRefundApplyResult> refundApply(TuangouRefundApplyParam param) {
        if (param == null) {
            return Response.fail("退款申请参数不能为空");
        }
        if (StringUtils.isBlank(param.getOpPoiId())) {
            return Response.fail("opPoiId不能为空");
        }
        if ((param.getReceiptCodes() == null || param.getReceiptCodes().isEmpty())
                && StringUtils.isBlank(param.getOrderId())) {
            return Response.fail("券码列表与订单号不能同时为空");
        }
        if (StringUtils.isBlank(param.getPlatform())) {
            param.setPlatform(SysConstants.Platform.MEITUAN);
        }
        if (StringUtils.isNotBlank(param.getOperatorId()) && param.getOperatorId().length() > 32) {
            return Response.fail("操作人id长度不能超过32");
        }
        String result = partnerService.post(getUrl(TUANGOU_REFUND_APPLY_URL), param.toJson());
        return JSON.parseObject(result, new TypeReference<Response<TuangouRefundApplyResult>>() {
        });
    }

    @Override
    public Response<TuangouRefundValidResult> refundInfoMeituanCoupon(String opPoiId, String orderId, String refundId, String sequenceId) {
        return refundInfo(SysConstants.Platform.MEITUAN, opPoiId, orderId, refundId, sequenceId, null);
    }

    @Override
    public Response<TuangouRefundValidResult> refundInfo(String platform, String opPoiId, String orderId, String refundId, String sequenceId, String operatorId) {
        if (StringUtils.isBlank(opPoiId)) {
            return Response.fail("opPoiId不能为空");
        }
        if (StringUtils.isBlank(orderId)) {
            return Response.fail("订单号不能为空");
        }
        if (StringUtils.isBlank(refundId)) {
            return Response.fail("退款申请单ID不能为空");
        }
        if (StringUtils.isBlank(sequenceId)) {
            return Response.fail("流水号不能为空");
        }
        if (StringUtils.isBlank(platform)) {
            platform = SysConstants.Platform.MEITUAN;
        }
        JSONObject param = new JSONObject();
        param.put("platform", platform);
        param.put("opPoiId", opPoiId);
        param.put("orderId", orderId);
        param.put("refundId", refundId);
        param.put("sequenceId", sequenceId);
        param.put("operatorId", operatorId);
        String result = partnerService.post(getUrl(TUANGOU_REFUND_INFO_URL), param.toJSONString());
        return JSON.parseObject(result, new TypeReference<Response<TuangouRefundValidResult>>() {
        });
    }

    @Override
    public Response<TuangouRefundAuditResult> refundAuditMeituanCoupon(String opPoiId, String orderId, String refundId, String sequenceId, Boolean refundFeeType, Long refundAmount, String auditResult) {
        return refundAudit(TuangouRefundAuditParam.meituanAudit(opPoiId, orderId, refundId, sequenceId, refundFeeType, refundAmount, auditResult));
    }

    @Override
    public Response<TuangouRefundAuditResult> refundAudit(TuangouRefundAuditParam param) {
        if (param == null) {
            return Response.fail("退款审核参数不能为空");
        }
        if (StringUtils.isBlank(param.getOpPoiId())) {
            return Response.fail("opPoiId不能为空");
        }
        if (StringUtils.isBlank(param.getOrderId())) {
            return Response.fail("订单号不能为空");
        }
        if (StringUtils.isBlank(param.getRefundId())) {
            return Response.fail("退款申请单ID不能为空");
        }
        if (StringUtils.isBlank(param.getSequenceId())) {
            return Response.fail("流水号不能为空");
        }
        if (param.getRefundFeeType() == null) {
            return Response.fail("是否部分退不能为空");
        }
        if (param.getRefundAmount() == null) {
            return Response.fail("退款金额不能为空");
        }
        if (StringUtils.isBlank(param.getAuditResult())) {
            return Response.fail("审核结果不能为空");
        }
        if (StringUtils.isBlank(param.getPlatform())) {
            param.setPlatform(SysConstants.Platform.MEITUAN);
        }
        String result = partnerService.post(getUrl(TUANGOU_REFUND_AUDIT_URL), param.toJson());
        return JSON.parseObject(result, new TypeReference<Response<TuangouRefundAuditResult>>() {
        });
    }

    private String getUrl(String path) {
        return StringUtils.isNotEmpty(partnerService.getPartnerConfig().getApiHostUrl()) ? String.format(path, partnerService.getPartnerConfig().getApiHostUrl()) : String.format(path, API_HOST);
    }
}
