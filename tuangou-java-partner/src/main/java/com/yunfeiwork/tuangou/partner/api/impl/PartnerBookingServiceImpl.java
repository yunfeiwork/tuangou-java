package com.yunfeiwork.tuangou.partner.api.impl;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.fastjson.TypeReference;
import com.yunfeiwork.tuangou.common.bean.Response;
import com.yunfeiwork.tuangou.partner.api.PartnerBookingService;
import com.yunfeiwork.tuangou.partner.api.PartnerService;
import com.yunfeiwork.tuangou.partner.bean.BookingDealGroupProductResult;
import com.yunfeiwork.tuangou.partner.bean.BookingDealGroupShopResult;
import com.yunfeiwork.tuangou.partner.bean.BookingRoomQueryResult;
import com.yunfeiwork.tuangou.partner.constant.SysConstants;
import lombok.RequiredArgsConstructor;
import org.apache.commons.lang3.StringUtils;

import java.util.List;
import java.util.Map;

import static com.yunfeiwork.tuangou.partner.constant.ApiUrlConstants.*;

/**
 * 预订API实现（仅美团到店综合）
 *
 * @author <a href="https://gitee.com/yunfeiwork">yunfeiwork</a>
 */
@RequiredArgsConstructor
public class PartnerBookingServiceImpl implements PartnerBookingService {

    private final PartnerService partnerService;

    @Override
    public Response<Object> bookingRule(String opPoiId, Integer acceptType, String notifyPhone,
                                        Integer addOrderBefore, Integer refundBefore, String refundType) {
        return bookingRule(null, opPoiId, acceptType, notifyPhone, addOrderBefore, refundBefore, refundType);
    }

    @Override
    public Response<Object> bookingRule(String platform, String opPoiId, Integer acceptType, String notifyPhone,
                                        Integer addOrderBefore, Integer refundBefore, String refundType) {
        if (acceptType == null) {
            return Response.fail("接单类型acceptType不能为空");
        }
        if (StringUtils.isBlank(notifyPhone)) {
            return Response.fail("接单通知手机号notifyPhone不能为空");
        }
        if (addOrderBefore == null) {
            return Response.fail("提前预定时间addOrderBefore不能为空");
        }
        if (refundBefore == null) {
            return Response.fail("提前退订时间refundBefore不能为空");
        }
        if (StringUtils.isBlank(refundType)) {
            return Response.fail("退款类型refundType不能为空");
        }
        JSONObject params = new JSONObject();
        params.put("acceptType", acceptType);
        params.put("notifyPhone", notifyPhone);
        params.put("addOrderBefore", addOrderBefore);
        params.put("refundBefore", refundBefore);
        params.put("refundType", refundType);
        return bookingRule(platform, opPoiId, params);
    }

    @Override
    public Response<Object> bookingRule(String opPoiId, Map<String, Object> params) {
        return post(BOOKING_SHOP_RULE_URL, opPoiId, params, new TypeReference<Response<Object>>() {
        });
    }

    @Override
    public Response<Object> bookingRule(String platform, String opPoiId, Map<String, Object> params) {
        return post(BOOKING_SHOP_RULE_URL, platform, opPoiId, params, new TypeReference<Response<Object>>() {
        });
    }

    @Override
    public Response<BookingDealGroupShopResult> dealGroupBookShopQuery(String opPoiId) {
        return dealGroupBookShopQuery(null, opPoiId, null);
    }

    @Override
    public Response<BookingDealGroupShopResult> dealGroupBookShopQuery(String platform, String opPoiId) {
        return dealGroupBookShopQuery(platform, opPoiId, null);
    }

    @Override
    public Response<BookingDealGroupShopResult> dealGroupBookShopQuery(String opPoiId, Map<String, Object> params) {
        return post(BOOKING_SHOP_QUERY_URL, opPoiId, params, new TypeReference<Response<BookingDealGroupShopResult>>() {
        });
    }

    @Override
    public Response<BookingDealGroupShopResult> dealGroupBookShopQuery(String platform, String opPoiId, Map<String, Object> params) {
        return post(BOOKING_SHOP_QUERY_URL, platform, opPoiId, params, new TypeReference<Response<BookingDealGroupShopResult>>() {
        });
    }

    @Override
    public Response<BookingDealGroupProductResult> dealGroupProductQuery(String opPoiId, int page, int limit) {
        return dealGroupProductQuery(null, opPoiId, page, limit);
    }

    @Override
    public Response<BookingDealGroupProductResult> dealGroupProductQuery(String platform, String opPoiId, int page, int limit) {
        if (page <= 0) {
            page = 1;
        }
        if (limit <= 0) {
            limit = 10;
        }
        JSONObject params = new JSONObject();
        params.put("page", page);
        params.put("limit", limit);
        return dealGroupProductQuery(platform, opPoiId, params);
    }

    @Override
    public Response<BookingDealGroupProductResult> dealGroupProductQuery(String opPoiId, Map<String, Object> params) {
        return post(BOOKING_DEAL_GROUP_PRODUCT_URL, opPoiId, params, new TypeReference<Response<BookingDealGroupProductResult>>() {
        });
    }

    @Override
    public Response<BookingDealGroupProductResult> dealGroupProductQuery(String platform, String opPoiId, Map<String, Object> params) {
        return post(BOOKING_DEAL_GROUP_PRODUCT_URL, platform, opPoiId, params, new TypeReference<Response<BookingDealGroupProductResult>>() {
        });
    }

    @Override
    public Response<BookingRoomQueryResult> roomQuery(String opPoiId) {
        return roomQuery(null, opPoiId, null);
    }

    @Override
    public Response<BookingRoomQueryResult> roomQuery(String platform, String opPoiId) {
        return roomQuery(platform, opPoiId, null);
    }

    @Override
    public Response<BookingRoomQueryResult> roomQuery(String opPoiId, Map<String, Object> params) {
        return post(BOOKING_ROOM_QUERY_URL, opPoiId, params, new TypeReference<Response<BookingRoomQueryResult>>() {
        });
    }

    @Override
    public Response<BookingRoomQueryResult> roomQuery(String platform, String opPoiId, Map<String, Object> params) {
        return post(BOOKING_ROOM_QUERY_URL, platform, opPoiId, params, new TypeReference<Response<BookingRoomQueryResult>>() {
        });
    }

    @Override
    public Response<Object> roomSync(String opPoiId, List<Map<String, Object>> roomInfoList) {
        return roomSync(null, opPoiId, roomInfoList);
    }

    @Override
    public Response<Object> roomSync(String platform, String opPoiId, List<Map<String, Object>> roomInfoList) {
        if (roomInfoList == null || roomInfoList.isEmpty()) {
            return Response.fail("包型信息列表roomInfoList不能为空");
        }
        JSONObject params = new JSONObject();
        params.put("roomInfoList", roomInfoList);
        return roomSync(platform, opPoiId, params);
    }

    @Override
    public Response<Object> roomSync(String opPoiId, Map<String, Object> params) {
        return post(BOOKING_ROOM_SYNC_URL, opPoiId, params, new TypeReference<Response<Object>>() {
        });
    }

    @Override
    public Response<Object> roomSync(String platform, String opPoiId, Map<String, Object> params) {
        return post(BOOKING_ROOM_SYNC_URL, platform, opPoiId, params, new TypeReference<Response<Object>>() {
        });
    }

    @Override
    public Response<Object> roomDelete(String opPoiId, Long roomTypeId) {
        return roomDelete(null, opPoiId, roomTypeId);
    }

    @Override
    public Response<Object> roomDelete(String platform, String opPoiId, Long roomTypeId) {
        if (roomTypeId == null) {
            return Response.fail("美团包型ID roomTypeId不能为空");
        }
        JSONObject params = new JSONObject();
        params.put("roomTypeId", roomTypeId);
        return roomDelete(platform, opPoiId, params);
    }

    @Override
    public Response<Object> roomDelete(String opPoiId, Map<String, Object> params) {
        return post(BOOKING_ROOM_DELETE_URL, opPoiId, params, new TypeReference<Response<Object>>() {
        });
    }

    @Override
    public Response<Object> roomDelete(String platform, String opPoiId, Map<String, Object> params) {
        return post(BOOKING_ROOM_DELETE_URL, platform, opPoiId, params, new TypeReference<Response<Object>>() {
        });
    }

    @Override
    public Response<Object> dealGroupRelateRoom(String opPoiId, String dealGroupId, List<Map<String, Object>> roomInfoList) {
        return dealGroupRelateRoom(null, opPoiId, dealGroupId, roomInfoList);
    }

    @Override
    public Response<Object> dealGroupRelateRoom(String platform, String opPoiId, String dealGroupId, List<Map<String, Object>> roomInfoList) {
        if (StringUtils.isBlank(dealGroupId)) {
            return Response.fail("团购ID dealGroupId不能为空");
        }
        if (roomInfoList == null || roomInfoList.isEmpty()) {
            return Response.fail("包间关联信息roomInfoList不能为空");
        }
        JSONObject params = new JSONObject();
        params.put("dealGroupId", dealGroupId);
        params.put("roomInfoList", roomInfoList);
        return dealGroupRelateRoom(platform, opPoiId, params);
    }

    @Override
    public Response<Object> dealGroupRelateRoom(String opPoiId, Map<String, Object> params) {
        return post(BOOKING_DEAL_ROOM_URL, opPoiId, params, new TypeReference<Response<Object>>() {
        });
    }

    @Override
    public Response<Object> dealGroupRelateRoom(String platform, String opPoiId, Map<String, Object> params) {
        return post(BOOKING_DEAL_ROOM_URL, platform, opPoiId, params, new TypeReference<Response<Object>>() {
        });
    }

    @Override
    public Response<Object> dealGroupRelateBooking(String opPoiId, String dealGroupId, List<Map<String, Object>> limitPolicys) {
        return dealGroupRelateBooking(null, opPoiId, dealGroupId, limitPolicys);
    }

    @Override
    public Response<Object> dealGroupRelateBooking(String platform, String opPoiId, String dealGroupId, List<Map<String, Object>> limitPolicys) {
        if (StringUtils.isBlank(dealGroupId)) {
            return Response.fail("团购ID dealGroupId不能为空");
        }
        if (limitPolicys == null || limitPolicys.isEmpty()) {
            return Response.fail("商品限制策略limitPolicys不能为空");
        }
        JSONObject params = new JSONObject();
        params.put("dealGroupId", dealGroupId);
        params.put("limitPolicys", limitPolicys);
        return dealGroupRelateBooking(platform, opPoiId, params);
    }

    @Override
    public Response<Object> dealGroupRelateBooking(String opPoiId, Map<String, Object> params) {
        return post(BOOKING_DEAL_BOOKING_URL, opPoiId, params, new TypeReference<Response<Object>>() {
        });
    }

    @Override
    public Response<Object> dealGroupRelateBooking(String platform, String opPoiId, Map<String, Object> params) {
        return post(BOOKING_DEAL_BOOKING_URL, platform, opPoiId, params, new TypeReference<Response<Object>>() {
        });
    }

    @Override
    public Response<Object> greatValueSync(String opPoiId, List<Long> dealGroupIds) {
        return greatValueSync(null, opPoiId, dealGroupIds);
    }

    @Override
    public Response<Object> greatValueSync(String platform, String opPoiId, List<Long> dealGroupIds) {
        if (dealGroupIds == null || dealGroupIds.isEmpty()) {
            return Response.fail("团购ID列表dealGroupIds不能为空");
        }
        JSONObject params = new JSONObject();
        params.put("dealGroupIds", dealGroupIds);
        return greatValueSync(platform, opPoiId, params);
    }

    @Override
    public Response<Object> greatValueSync(String opPoiId, Map<String, Object> params) {
        return post(BOOKING_GREAT_VALUE_URL, opPoiId, params, new TypeReference<Response<Object>>() {
        });
    }

    @Override
    public Response<Object> greatValueSync(String platform, String opPoiId, Map<String, Object> params) {
        return post(BOOKING_GREAT_VALUE_URL, platform, opPoiId, params, new TypeReference<Response<Object>>() {
        });
    }

    @Override
    public Response<Object> updateStock(String opPoiId, Long thirdPartyRoomId, String roomName,
                                        List<Map<String, Object>> deskSoldTimePeriods) {
        return updateStock(null, opPoiId, thirdPartyRoomId, roomName, deskSoldTimePeriods);
    }

    @Override
    public Response<Object> updateStock(String platform, String opPoiId, Long thirdPartyRoomId, String roomName,
                                        List<Map<String, Object>> deskSoldTimePeriods) {
        if (thirdPartyRoomId == null) {
            return Response.fail("三方包间ID thirdPartyRoomId不能为空");
        }
        if (StringUtils.isBlank(roomName)) {
            return Response.fail("包间名称roomName不能为空");
        }
        if (deskSoldTimePeriods == null || deskSoldTimePeriods.isEmpty()) {
            return Response.fail("时段占用信息deskSoldTimePeriods不能为空");
        }
        JSONObject params = new JSONObject();
        params.put("thirdPartyRoomId", thirdPartyRoomId);
        params.put("roomName", roomName);
        params.put("deskSoldTimePeriods", deskSoldTimePeriods);
        return updateStock(platform, opPoiId, params);
    }

    @Override
    public Response<Object> updateStock(String opPoiId, Map<String, Object> params) {
        return post(BOOKING_UPDATE_STOCK_URL, opPoiId, params, new TypeReference<Response<Object>>() {
        });
    }

    @Override
    public Response<Object> updateStock(String platform, String opPoiId, Map<String, Object> params) {
        return post(BOOKING_UPDATE_STOCK_URL, platform, opPoiId, params, new TypeReference<Response<Object>>() {
        });
    }

    @Override
    public Response<Object> thirdPartyStockSync(String opPoiId, List<Map<String, Object>> stockInfoList,
                                                Map<String, Object> dateRange) {
        return thirdPartyStockSync(null, opPoiId, stockInfoList, dateRange);
    }

    @Override
    public Response<Object> thirdPartyStockSync(String platform, String opPoiId, List<Map<String, Object>> stockInfoList,
                                                Map<String, Object> dateRange) {
        if (stockInfoList == null || stockInfoList.isEmpty()) {
            return Response.fail("库存信息stockInfoList不能为空");
        }
        if (dateRange == null || dateRange.isEmpty()) {
            return Response.fail("同步日期范围dateRange不能为空");
        }
        JSONObject params = new JSONObject();
        params.put("stockInfoList", stockInfoList);
        params.put("dateRange", dateRange);
        return thirdPartyStockSync(platform, opPoiId, params);
    }

    @Override
    public Response<Object> thirdPartyStockSync(String opPoiId, Map<String, Object> params) {
        return post(BOOKING_STOCK_SYNC_URL, opPoiId, params, new TypeReference<Response<Object>>() {
        });
    }

    @Override
    public Response<Object> thirdPartyStockSync(String platform, String opPoiId, Map<String, Object> params) {
        return post(BOOKING_STOCK_SYNC_URL, platform, opPoiId, params, new TypeReference<Response<Object>>() {
        });
    }

    @Override
    public Response<Object> isvConsume(String opPoiId, String orderId, String startTime, String endTime) {
        return isvConsume(null, opPoiId, orderId, startTime, endTime);
    }

    @Override
    public Response<Object> isvConsume(String platform, String opPoiId, String orderId, String startTime, String endTime) {
        if (StringUtils.isBlank(orderId)) {
            return Response.fail("订单ID orderId不能为空");
        }
        if (StringUtils.isBlank(startTime)) {
            return Response.fail("订单实际开始时间startTime不能为空");
        }
        if (StringUtils.isBlank(endTime)) {
            return Response.fail("订单预计结束时间endTime不能为空");
        }
        JSONObject params = new JSONObject();
        params.put("orderId", orderId);
        params.put("startTime", startTime);
        params.put("endTime", endTime);
        return isvConsume(platform, opPoiId, params);
    }

    @Override
    public Response<Object> isvConsume(String opPoiId, Map<String, Object> params) {
        return post(BOOKING_ISV_CONSUME_URL, opPoiId, params, new TypeReference<Response<Object>>() {
        });
    }

    @Override
    public Response<Object> isvConsume(String platform, String opPoiId, Map<String, Object> params) {
        return post(BOOKING_ISV_CONSUME_URL, platform, opPoiId, params, new TypeReference<Response<Object>>() {
        });
    }

    @Override
    public Response<Object> bookResultCallback(String opPoiId, String orderId, Integer bookStatus, Integer code) {
        return bookResultCallback(null, opPoiId, orderId, bookStatus, code);
    }

    @Override
    public Response<Object> bookResultCallback(String platform, String opPoiId, String orderId, Integer bookStatus, Integer code) {
        if (StringUtils.isBlank(orderId)) {
            return Response.fail("订单ID orderId不能为空");
        }
        if (bookStatus == null) {
            return Response.fail("预订结果bookStatus不能为空");
        }
        if (code == null) {
            return Response.fail("业务code不能为空");
        }
        JSONObject params = new JSONObject();
        params.put("orderId", orderId);
        params.put("bookStatus", bookStatus);
        params.put("code", code);
        return bookResultCallback(platform, opPoiId, params);
    }

    @Override
    public Response<Object> bookResultCallback(String opPoiId, Map<String, Object> params) {
        return post(BOOKING_BOOK_RESULT_URL, opPoiId, params, new TypeReference<Response<Object>>() {
        });
    }

    @Override
    public Response<Object> bookResultCallback(String platform, String opPoiId, Map<String, Object> params) {
        return post(BOOKING_BOOK_RESULT_URL, platform, opPoiId, params, new TypeReference<Response<Object>>() {
        });
    }

    @Override
    public Response<Object> refundAuditResult(String opPoiId, String orderId, String auditResult, String type,
                                              List<String> subOrderIds) {
        return refundAuditResult(null, opPoiId, orderId, auditResult, type, subOrderIds);
    }

    @Override
    public Response<Object> refundAuditResult(String platform, String opPoiId, String orderId, String auditResult, String type,
                                              List<String> subOrderIds) {
        if (StringUtils.isBlank(orderId)) {
            return Response.fail("订单ID orderId不能为空");
        }
        if (StringUtils.isBlank(auditResult)) {
            return Response.fail("审核结果auditResult不能为空");
        }
        JSONObject params = new JSONObject();
        params.put("orderId", orderId);
        params.put("auditResult", auditResult);
        params.put("type", type);
        params.put("subOrderIds", subOrderIds);
        return refundAuditResult(platform, opPoiId, params);
    }

    @Override
    public Response<Object> refundAuditResult(String opPoiId, Map<String, Object> params) {
        return post(BOOKING_REFUND_AUDIT_URL, opPoiId, params, new TypeReference<Response<Object>>() {
        });
    }

    @Override
    public Response<Object> refundAuditResult(String platform, String opPoiId, Map<String, Object> params) {
        return post(BOOKING_REFUND_AUDIT_URL, platform, opPoiId, params, new TypeReference<Response<Object>>() {
        });
    }

    @Override
    public Response<Object> merchantApplyRefund(String opPoiId, String orderId, String refundType,
                                                Long refundAmount, String cancelReason) {
        return merchantApplyRefund(null, opPoiId, orderId, refundType, refundAmount, cancelReason);
    }

    @Override
    public Response<Object> merchantApplyRefund(String platform, String opPoiId, String orderId, String refundType,
                                                Long refundAmount, String cancelReason) {
        if (StringUtils.isBlank(orderId)) {
            return Response.fail("订单ID orderId不能为空");
        }
        if (StringUtils.isBlank(refundType)) {
            refundType = "2";
        }
        if ("2".equals(refundType) && refundAmount == null) {
            return Response.fail("部分退款时退款金额refundAmount不能为空");
        }
        if (StringUtils.isBlank(cancelReason)) {
            return Response.fail("取消原因cancelReason不能为空");
        }
        JSONObject params = new JSONObject();
        params.put("orderId", orderId);
        params.put("refundType", refundType);
        params.put("refundAmount", refundAmount);
        params.put("cancelReason", cancelReason);
        return merchantApplyRefund(platform, opPoiId, params);
    }

    @Override
    public Response<Object> merchantApplyRefund(String opPoiId, Map<String, Object> params) {
        return post(BOOKING_MERCHANT_REFUND_URL, opPoiId, params, new TypeReference<Response<Object>>() {
        });
    }

    @Override
    public Response<Object> merchantApplyRefund(String platform, String opPoiId, Map<String, Object> params) {
        return post(BOOKING_MERCHANT_REFUND_URL, platform, opPoiId, params, new TypeReference<Response<Object>>() {
        });
    }

    private <T> Response<T> post(String url, String opPoiId, Map<String, Object> params,
                                 TypeReference<Response<T>> typeReference) {
        return post(url, null, opPoiId, params, typeReference);
    }

    /**
     * 预订API统一请求方法
     * <p>
     * 统一处理：opPoiId 必填校验、platform 默认 meituan、params 透传（null 值自动跳过）
     *
     * @param url           接口地址模板
     * @param platform      平台，为空时默认 meituan
     * @param opPoiId       云飞侧门店ID
     * @param params        其余参数，按官方文档组装
     * @param typeReference 返回类型
     * @return 接口响应
     */
    private <T> Response<T> post(String url, String platform, String opPoiId, Map<String, Object> params,
                                 TypeReference<Response<T>> typeReference) {
        if (StringUtils.isBlank(opPoiId)) {
            return Response.fail("opPoiId不能为空");
        }
        JSONObject body = new JSONObject();
        if (params != null) {
            body.putAll(params);
        }
        body.put("opPoiId", opPoiId);
        if (StringUtils.isNotBlank(platform)) {
            body.put("platform", platform);
        }
        if (StringUtils.isBlank(body.getString("platform"))) {
            body.put("platform", SysConstants.Platform.MEITUAN);
        }
        String result = partnerService.post(getUrl(url), body.toJSONString());
        return JSON.parseObject(result, typeReference);
    }

    private String getUrl(String path) {
        return StringUtils.isNotEmpty(partnerService.getPartnerConfig().getApiHostUrl()) ? String.format(path, partnerService.getPartnerConfig().getApiHostUrl()) : String.format(path, API_HOST);
    }
}
