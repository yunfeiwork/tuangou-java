package com.yunfeiwork.tuangou.partner.api;

import com.yunfeiwork.tuangou.common.bean.Response;
import com.yunfeiwork.tuangou.partner.bean.BookingDealGroupProductResult;
import com.yunfeiwork.tuangou.partner.bean.BookingDealGroupShopResult;
import com.yunfeiwork.tuangou.partner.bean.BookingRoomQueryResult;

import java.util.List;
import java.util.Map;

/**
 * 预订API（云飞API「API接口/团购核销/预订API」分组）
 * <p>
 * 平台支持（以官方文档为准，SDK 不做平台白名单拦截，新平台放开时无需改动代码即可透传）：
 * <ul>
 * <li>meituan（美团到店综合）：已支持，默认平台</li>
 * <li>douyin（抖音）、kuaishou（快手）、美团到店餐饮：预留，服务端放开后直接传 platform 即可</li>
 * </ul>
 * <p>
 * 所有接口均需要传 platform（平台）与 opPoiId（云飞侧门店ID），SDK 已统一处理：
 * platform 未指定时默认 meituan，opPoiId 必填校验。
 * <p>
 * 每个接口提供四种调用方式（逐层放开控制权）：
 * <ol>
 * <li>便捷方法：{@code xxx(String opPoiId, ...)}，平台默认 meituan；</li>
 * <li>平台显式便捷：{@code xxx(String platform, String opPoiId, ...)}；</li>
 * <li>透传方法：{@code xxx(String opPoiId, Map<String, Object> params)}，platform 可放入 params；</li>
 * <li>平台显式透传：{@code xxx(String platform, String opPoiId, Map<String, Object> params)}。</li>
 * </ol>
 * 复杂嵌套参数（如 roomInfoList、limitPolicys、deskSoldTimePeriods）由开发者按官方文档组装后传入。
 *
 * @author <a href="https://gitee.com/yunfeiwork">yunfeiwork</a>
 */
public interface PartnerBookingService {

    /**
     * 预订规则推送（仅美团到店综合）
     * <p>
     * 创建预订商品前需先维护预订规则，如是否自动接单、免审退单时间等。
     *
     * @param opPoiId        门店ID
     * @param acceptType     接单类型：1-自动接单，2-手动接单
     * @param notifyPhone    接单通知的手机号
     * @param addOrderBefore 提前预定时间（单位：分钟），范围 0-120
     * @param refundBefore   提前退订时间（单位：分钟），可选 60、30、0；阶梯退类型下仅可选择 60
     * @param refundType     退款类型：全额退-fullRefund，阶梯退-tieredRefund
     * @return 接口响应
     */
    Response<Object> bookingRule(String opPoiId, Integer acceptType, String notifyPhone,
                                 Integer addOrderBefore, Integer refundBefore, String refundType);

    /**
     * 预订规则推送（透传全部参数）
     *
     * @param opPoiId 门店ID
     * @param params  其余参数，按官方文档组装，如 acceptType、notifyPhone、acceptOrderPeriod、addOrderBefore、refundBefore、refundType
     * @return 接口响应
     */
    Response<Object> bookingRule(String opPoiId, Map<String, Object> params);

    /**
     * 预订规则推送（指定平台）
     *
     * @param platform       平台：meituan（默认）/douyin/kuaishou
     * @param opPoiId        门店ID
     * @param acceptType     接单类型：1-自动接单，2-手动接单
     * @param notifyPhone    接单通知的手机号
     * @param addOrderBefore 提前预定时间（单位：分钟），范围 0-120
     * @param refundBefore   提前退订时间（单位：分钟）
     * @param refundType     退款类型：全额退-fullRefund，阶梯退-tieredRefund
     * @return 接口响应
     */
    Response<Object> bookingRule(String platform, String opPoiId, Integer acceptType, String notifyPhone,
                                 Integer addOrderBefore, Integer refundBefore, String refundType);

    /**
     * 预订规则推送（指定平台，透传全部参数）
     *
     * @param platform 平台：meituan（默认）/douyin/kuaishou
     * @param opPoiId  门店ID
     * @param params   其余参数，按官方文档组装
     * @return 接口响应
     */
    Response<Object> bookingRule(String platform, String opPoiId, Map<String, Object> params);

    /**
     * 一品多态门店信息查询（仅美团到店综合）
     *
     * @param opPoiId 门店ID
     * @return 门店是否升级一品多态及升级一品多态的团购ID列表
     */
    Response<BookingDealGroupShopResult> dealGroupBookShopQuery(String opPoiId);

    /**
     * 一品多态门店信息查询（透传全部参数）
     *
     * @param opPoiId 门店ID
     * @param params  其余参数，按官方文档组装
     * @return 门店是否升级一品多态及升级一品多态的团购ID列表
     */
    Response<BookingDealGroupShopResult> dealGroupBookShopQuery(String opPoiId, Map<String, Object> params);

    /**
     * 一品多态门店信息查询（指定平台）
     *
     * @param platform 平台：meituan（默认）/douyin/kuaishou
     * @param opPoiId  门店ID
     * @return 门店是否升级一品多态及升级一品多态的团购ID列表
     */
    Response<BookingDealGroupShopResult> dealGroupBookShopQuery(String platform, String opPoiId);

    /**
     * 一品多态门店信息查询（指定平台，透传全部参数）
     *
     * @param platform 平台：meituan（默认）/douyin/kuaishou
     * @param opPoiId  门店ID
     * @param params   其余参数，按官方文档组装
     * @return 门店是否升级一品多态及升级一品多态的团购ID列表
     */
    Response<BookingDealGroupShopResult> dealGroupBookShopQuery(String platform, String opPoiId, Map<String, Object> params);

    /**
     * 团购商品查询（仅美团到店综合）
     *
     * @param opPoiId 门店ID
     * @param page    页码
     * @param limit   单页条数
     * @return 门店下的团购商品列表
     */
    Response<BookingDealGroupProductResult> dealGroupProductQuery(String opPoiId, int page, int limit);

    /**
     * 团购商品查询（透传全部参数）
     *
     * @param opPoiId 门店ID
     * @param params  其余参数，按官方文档组装，如 page、limit
     * @return 门店下的团购商品列表
     */
    Response<BookingDealGroupProductResult> dealGroupProductQuery(String opPoiId, Map<String, Object> params);

    /**
     * 团购商品查询（指定平台）
     *
     * @param platform 平台：meituan（默认）/douyin/kuaishou
     * @param opPoiId  门店ID
     * @param page     页码
     * @param limit    单页条数
     * @return 门店下的团购商品列表
     */
    Response<BookingDealGroupProductResult> dealGroupProductQuery(String platform, String opPoiId, int page, int limit);

    /**
     * 团购商品查询（指定平台，透传全部参数）
     *
     * @param platform 平台：meituan（默认）/douyin/kuaishou
     * @param opPoiId  门店ID
     * @param params   其余参数，按官方文档组装，如 page、limit
     * @return 门店下的团购商品列表
     */
    Response<BookingDealGroupProductResult> dealGroupProductQuery(String platform, String opPoiId, Map<String, Object> params);

    /**
     * 包型包间查询（仅美团到店综合）
     *
     * @param opPoiId 门店ID
     * @return 包型包间信息
     */
    Response<BookingRoomQueryResult> roomQuery(String opPoiId);

    /**
     * 包型包间查询（透传全部参数）
     *
     * @param opPoiId 门店ID
     * @param params  其余参数，按官方文档组装
     * @return 包型包间信息
     */
    Response<BookingRoomQueryResult> roomQuery(String opPoiId, Map<String, Object> params);

    /**
     * 包型包间查询（指定平台）
     *
     * @param platform 平台：meituan（默认）/douyin/kuaishou
     * @param opPoiId  门店ID
     * @return 包型包间信息
     */
    Response<BookingRoomQueryResult> roomQuery(String platform, String opPoiId);

    /**
     * 包型包间查询（指定平台，透传全部参数）
     *
     * @param platform 平台：meituan（默认）/douyin/kuaishou
     * @param opPoiId  门店ID
     * @param params   其余参数，按官方文档组装
     * @return 包型包间信息
     */
    Response<BookingRoomQueryResult> roomQuery(String platform, String opPoiId, Map<String, Object> params);

    /**
     * 包型包间推送（仅美团到店综合）
     *
     * @param opPoiId      门店ID
     * @param roomInfoList 包型信息列表，单次推送最多 50 个包型，元素结构按官方文档组装
     * @return 接口响应
     */
    Response<Object> roomSync(String opPoiId, List<Map<String, Object>> roomInfoList);

    /**
     * 包型包间推送（透传全部参数）
     *
     * @param opPoiId 门店ID
     * @param params  其余参数，按官方文档组装，如 roomInfoList
     * @return 接口响应
     */
    Response<Object> roomSync(String opPoiId, Map<String, Object> params);

    /**
     * 包型包间推送（指定平台）
     *
     * @param platform     平台：meituan（默认）/douyin/kuaishou
     * @param opPoiId      门店ID
     * @param roomInfoList 包型信息列表，单次推送最多 50 个包型，元素结构按官方文档组装
     * @return 接口响应
     */
    Response<Object> roomSync(String platform, String opPoiId, List<Map<String, Object>> roomInfoList);

    /**
     * 包型包间推送（指定平台，透传全部参数）
     *
     * @param platform 平台：meituan（默认）/douyin/kuaishou
     * @param opPoiId  门店ID
     * @param params   其余参数，按官方文档组装，如 roomInfoList
     * @return 接口响应
     */
    Response<Object> roomSync(String platform, String opPoiId, Map<String, Object> params);

    /**
     * 删除包型（仅美团到店综合）
     *
     * @param opPoiId    门店ID
     * @param roomTypeId 美团包型ID
     * @return 接口响应
     */
    Response<Object> roomDelete(String opPoiId, Long roomTypeId);

    /**
     * 删除包型（透传全部参数）
     *
     * @param opPoiId 门店ID
     * @param params  其余参数，按官方文档组装，如 roomTypeId
     * @return 接口响应
     */
    Response<Object> roomDelete(String opPoiId, Map<String, Object> params);

    /**
     * 删除包型（指定平台）
     *
     * @param platform   平台：meituan（默认）/douyin/kuaishou
     * @param opPoiId    门店ID
     * @param roomTypeId 美团包型ID
     * @return 接口响应
     */
    Response<Object> roomDelete(String platform, String opPoiId, Long roomTypeId);

    /**
     * 删除包型（指定平台，透传全部参数）
     *
     * @param platform 平台：meituan（默认）/douyin/kuaishou
     * @param opPoiId  门店ID
     * @param params   其余参数，按官方文档组装，如 roomTypeId
     * @return 接口响应
     */
    Response<Object> roomDelete(String platform, String opPoiId, Map<String, Object> params);

    /**
     * 团购包间信息推送（仅美团到店综合）
     * <p>
     * 推送团购商品关联包型包间，绑定关联关系。
     *
     * @param opPoiId      门店ID
     * @param dealGroupId  团购ID
     * @param roomInfoList 关联信息列表，元素结构（roomTypeCode、roomBaseCodeList）按官方文档组装
     * @return 接口响应
     */
    Response<Object> dealGroupRelateRoom(String opPoiId, String dealGroupId, List<Map<String, Object>> roomInfoList);

    /**
     * 团购包间信息推送（透传全部参数）
     *
     * @param opPoiId 门店ID
     * @param params  其余参数，按官方文档组装，如 dealGroupId、roomInfoList
     * @return 接口响应
     */
    Response<Object> dealGroupRelateRoom(String opPoiId, Map<String, Object> params);

    /**
     * 团购包间信息推送（指定平台）
     *
     * @param platform     平台：meituan（默认）/douyin/kuaishou
     * @param opPoiId      门店ID
     * @param dealGroupId  团购ID
     * @param roomInfoList 关联信息列表，元素结构（roomTypeCode、roomBaseCodeList）按官方文档组装
     * @return 接口响应
     */
    Response<Object> dealGroupRelateRoom(String platform, String opPoiId, String dealGroupId, List<Map<String, Object>> roomInfoList);

    /**
     * 团购包间信息推送（指定平台，透传全部参数）
     *
     * @param platform 平台：meituan（默认）/douyin/kuaishou
     * @param opPoiId  门店ID
     * @param params   其余参数，按官方文档组装，如 dealGroupId、roomInfoList
     * @return 接口响应
     */
    Response<Object> dealGroupRelateRoom(String platform, String opPoiId, Map<String, Object> params);

    /**
     * 团购可订信息推送（仅美团到店综合）
     *
     * @param opPoiId     门店ID
     * @param dealGroupId 团购ID
     * @param limitPolicys 商品限制策略列表，元素结构（limitType、effectiveWeek、specialStartDate、
     *                     specialEndDate、limitTimeRanges、holidays）按官方文档组装
     * @return 接口响应
     */
    Response<Object> dealGroupRelateBooking(String opPoiId, String dealGroupId, List<Map<String, Object>> limitPolicys);

    /**
     * 团购可订信息推送（透传全部参数）
     *
     * @param opPoiId 门店ID
     * @param params  其余参数，按官方文档组装，如 dealGroupId、limitPolicys
     * @return 接口响应
     */
    Response<Object> dealGroupRelateBooking(String opPoiId, Map<String, Object> params);

    /**
     * 团购可订信息推送（指定平台）
     *
     * @param platform     平台：meituan（默认）/douyin/kuaishou
     * @param opPoiId      门店ID
     * @param dealGroupId  团购ID
     * @param limitPolicys 商品限制策略列表，元素结构按官方文档组装
     * @return 接口响应
     */
    Response<Object> dealGroupRelateBooking(String platform, String opPoiId, String dealGroupId, List<Map<String, Object>> limitPolicys);

    /**
     * 团购可订信息推送（指定平台，透传全部参数）
     *
     * @param platform 平台：meituan（默认）/douyin/kuaishou
     * @param opPoiId  门店ID
     * @param params   其余参数，按官方文档组装，如 dealGroupId、limitPolicys
     * @return 接口响应
     */
    Response<Object> dealGroupRelateBooking(String platform, String opPoiId, Map<String, Object> params);

    /**
     * 门店超值套餐同步（仅美团到店综合）
     *
     * @param opPoiId      门店ID
     * @param dealGroupIds 团购ID列表
     * @return 接口响应
     */
    Response<Object> greatValueSync(String opPoiId, List<Long> dealGroupIds);

    /**
     * 门店超值套餐同步（透传全部参数）
     *
     * @param opPoiId 门店ID
     * @param params  其余参数，按官方文档组装，如 dealGroupIds
     * @return 接口响应
     */
    Response<Object> greatValueSync(String opPoiId, Map<String, Object> params);

    /**
     * 门店超值套餐同步（指定平台）
     *
     * @param platform     平台：meituan（默认）/douyin/kuaishou
     * @param opPoiId      门店ID
     * @param dealGroupIds 团购ID列表
     * @return 接口响应
     */
    Response<Object> greatValueSync(String platform, String opPoiId, List<Long> dealGroupIds);

    /**
     * 门店超值套餐同步（指定平台，透传全部参数）
     *
     * @param platform 平台：meituan（默认）/douyin/kuaishou
     * @param opPoiId  门店ID
     * @param params   其余参数，按官方文档组装，如 dealGroupIds
     * @return 接口响应
     */
    Response<Object> greatValueSync(String platform, String opPoiId, Map<String, Object> params);

    /**
     * 更新三方库存（仅美团到店综合）
     * <p>
     * 推送实时库存信息，如房间在某个时段是否占用。
     *
     * @param opPoiId             门店ID
     * @param thirdPartyRoomId    三方包间ID
     * @param roomName            包间名称
     * @param deskSoldTimePeriods 时段占用信息列表，元素结构（bizType、timePeriodItems）按官方文档组装
     * @return 接口响应
     */
    Response<Object> updateStock(String opPoiId, Long thirdPartyRoomId, String roomName,
                                 List<Map<String, Object>> deskSoldTimePeriods);

    /**
     * 更新三方库存（透传全部参数）
     *
     * @param opPoiId 门店ID
     * @param params  其余参数，按官方文档组装，如 thirdPartyRoomId、roomName、deskSoldTimePeriods
     * @return 接口响应
     */
    Response<Object> updateStock(String opPoiId, Map<String, Object> params);

    /**
     * 更新三方库存（指定平台）
     *
     * @param platform            平台：meituan（默认）/douyin/kuaishou
     * @param opPoiId             门店ID
     * @param thirdPartyRoomId    三方包间ID
     * @param roomName            包间名称
     * @param deskSoldTimePeriods 时段占用信息列表，元素结构按官方文档组装
     * @return 接口响应
     */
    Response<Object> updateStock(String platform, String opPoiId, Long thirdPartyRoomId, String roomName,
                                 List<Map<String, Object>> deskSoldTimePeriods);

    /**
     * 更新三方库存（指定平台，透传全部参数）
     *
     * @param platform 平台：meituan（默认）/douyin/kuaishou
     * @param opPoiId  门店ID
     * @param params   其余参数，按官方文档组装，如 thirdPartyRoomId、roomName、deskSoldTimePeriods
     * @return 接口响应
     */
    Response<Object> updateStock(String platform, String opPoiId, Map<String, Object> params);

    /**
     * 场馆实时库存同步（仅美团到店综合）
     *
     * @param opPoiId      门店ID
     * @param stockInfoList 库存信息列表，元素结构按官方文档组装
     * @param dateRange     同步的日期范围（stockInfoList 里的 stockDate 需与此范围一一对应）
     * @return 接口响应
     */
    Response<Object> thirdPartyStockSync(String opPoiId, List<Map<String, Object>> stockInfoList,
                                         Map<String, Object> dateRange);

    /**
     * 场馆实时库存同步（透传全部参数）
     *
     * @param opPoiId 门店ID
     * @param params  其余参数，按官方文档组装，如 stockInfoList、dateRange
     * @return 接口响应
     */
    Response<Object> thirdPartyStockSync(String opPoiId, Map<String, Object> params);

    /**
     * 场馆实时库存同步（指定平台）
     *
     * @param platform      平台：meituan（默认）/douyin/kuaishou
     * @param opPoiId       门店ID
     * @param stockInfoList 库存信息列表，元素结构按官方文档组装
     * @param dateRange     同步的日期范围
     * @return 接口响应
     */
    Response<Object> thirdPartyStockSync(String platform, String opPoiId, List<Map<String, Object>> stockInfoList,
                                         Map<String, Object> dateRange);

    /**
     * 场馆实时库存同步（指定平台，透传全部参数）
     *
     * @param platform 平台：meituan（默认）/douyin/kuaishou
     * @param opPoiId  门店ID
     * @param params   其余参数，按官方文档组装，如 stockInfoList、dateRange
     * @return 接口响应
     */
    Response<Object> thirdPartyStockSync(String platform, String opPoiId, Map<String, Object> params);

    /**
     * 用户到店核销（仅美团到店综合）
     * <p>
     * 通知美团订单已核销。
     *
     * @param opPoiId   门店ID
     * @param orderId   美团订单ID
     * @param startTime 订单实际开始时间，格式 yyyy-MM-dd HH:mm
     * @param endTime   订单预计结束时间，格式 yyyy-MM-dd HH:mm
     * @return 接口响应
     */
    Response<Object> isvConsume(String opPoiId, String orderId, String startTime, String endTime);

    /**
     * 用户到店核销（透传全部参数）
     *
     * @param opPoiId 门店ID
     * @param params  其余参数，按官方文档组装，如 orderId、startTime、endTime
     * @return 接口响应
     */
    Response<Object> isvConsume(String opPoiId, Map<String, Object> params);

    /**
     * 用户到店核销（指定平台）
     *
     * @param platform  平台：meituan（默认）/douyin/kuaishou
     * @param opPoiId   门店ID
     * @param orderId   订单ID
     * @param startTime 订单实际开始时间，格式 yyyy-MM-dd HH:mm
     * @param endTime   订单预计结束时间，格式 yyyy-MM-dd HH:mm
     * @return 接口响应
     */
    Response<Object> isvConsume(String platform, String opPoiId, String orderId, String startTime, String endTime);

    /**
     * 用户到店核销（指定平台，透传全部参数）
     *
     * @param platform 平台：meituan（默认）/douyin/kuaishou
     * @param opPoiId  门店ID
     * @param params   其余参数，按官方文档组装，如 orderId、startTime、endTime
     * @return 接口响应
     */
    Response<Object> isvConsume(String platform, String opPoiId, Map<String, Object> params);

    /**
     * 预订结果回调（仅美团到店综合）
     * <p>
     * 三方系统通知美团是否接单。
     *
     * @param opPoiId   门店ID
     * @param orderId   美团订单ID
     * @param bookStatus 预订结果：2-预订成功，3-预订失败
     * @param code      业务code，成功返回 200；预订失败时用户侧会根据 code 展示对应文案
     * @return 接口响应
     */
    Response<Object> bookResultCallback(String opPoiId, String orderId, Integer bookStatus, Integer code);

    /**
     * 预订结果回调（透传全部参数）
     *
     * @param opPoiId 门店ID
     * @param params  其余参数，按官方文档组装，如 orderId、bookStatus、code、appOrderId、type、extMap、serviceTechId
     * @return 接口响应
     */
    Response<Object> bookResultCallback(String opPoiId, Map<String, Object> params);

    /**
     * 预订结果回调（指定平台）
     *
     * @param platform   平台：meituan（默认）/douyin/kuaishou
     * @param opPoiId    门店ID
     * @param orderId    订单ID
     * @param bookStatus 预订结果：2-预订成功，3-预订失败
     * @param code       业务code，成功返回 200
     * @return 接口响应
     */
    Response<Object> bookResultCallback(String platform, String opPoiId, String orderId, Integer bookStatus, Integer code);

    /**
     * 预订结果回调（指定平台，透传全部参数）
     *
     * @param platform 平台：meituan（默认）/douyin/kuaishou
     * @param opPoiId  门店ID
     * @param params   其余参数，按官方文档组装，如 orderId、bookStatus、code、appOrderId、type、extMap、serviceTechId
     * @return 接口响应
     */
    Response<Object> bookResultCallback(String platform, String opPoiId, Map<String, Object> params);

    /**
     * 取消预订审核回调（仅美团到店综合）
     * <p>
     * 非规则退三方审核结果通知美团。
     *
     * @param opPoiId     门店ID
     * @param orderId     订单ID
     * @param auditResult 审核结果：2-审核通过，3-审核未通过
     * @param type        交易类型：1-预订（生活服务行业新增字段，预订业务非必传）
     * @param subOrderIds 订单关联的续时订单列表，存在续时单时必传
     * @return 接口响应
     */
    Response<Object> refundAuditResult(String opPoiId, String orderId, String auditResult, String type,
                                       List<String> subOrderIds);

    /**
     * 取消预订审核回调（透传全部参数）
     *
     * @param opPoiId 门店ID
     * @param params  其余参数，按官方文档组装，如 orderId、auditResult、type、subOrderIds
     * @return 接口响应
     */
    Response<Object> refundAuditResult(String opPoiId, Map<String, Object> params);

    /**
     * 取消预订审核回调（指定平台）
     *
     * @param platform    平台：meituan（默认）/douyin/kuaishou
     * @param opPoiId     门店ID
     * @param orderId     订单ID
     * @param auditResult 审核结果：2-审核通过，3-审核未通过
     * @param type        交易类型：1-预订
     * @param subOrderIds 订单关联的续时订单列表
     * @return 接口响应
     */
    Response<Object> refundAuditResult(String platform, String opPoiId, String orderId, String auditResult, String type,
                                       List<String> subOrderIds);

    /**
     * 取消预订审核回调（指定平台，透传全部参数）
     *
     * @param platform 平台：meituan（默认）/douyin/kuaishou
     * @param opPoiId  门店ID
     * @param params   其余参数，按官方文档组装，如 orderId、auditResult、type、subOrderIds
     * @return 接口响应
     */
    Response<Object> refundAuditResult(String platform, String opPoiId, Map<String, Object> params);

    /**
     * 商家主动申请部分退款（仅美团到店综合）
     * <p>
     * 支持部分退/全额退，支持未核销/已核销退，仅支持一品多态订单。
     *
     * @param opPoiId      门店ID
     * @param orderId      订单ID
     * @param refundType   退款类型：1-全额退，2-部分退（默认部分退）
     * @param refundAmount 退款金额（单位：分），refundType=2 时必填，不可大于用户实付金额
     * @param cancelReason 取消原因
     * @return 接口响应
     */
    Response<Object> merchantApplyRefund(String opPoiId, String orderId, String refundType,
                                         Long refundAmount, String cancelReason);

    /**
     * 商家主动申请部分退款（透传全部参数）
     *
     * @param opPoiId 门店ID
     * @param params  其余参数，按官方文档组装，如 orderId、refundType、refundAmount、cancelReason
     * @return 接口响应
     */
    Response<Object> merchantApplyRefund(String opPoiId, Map<String, Object> params);

    /**
     * 商家主动申请部分退款（指定平台）
     *
     * @param platform     平台：meituan（默认）/douyin/kuaishou
     * @param opPoiId      门店ID
     * @param orderId      订单ID
     * @param refundType   退款类型：1-全额退，2-部分退
     * @param refundAmount 退款金额（单位：分），部分退时必填
     * @param cancelReason 取消原因
     * @return 接口响应
     */
    Response<Object> merchantApplyRefund(String platform, String opPoiId, String orderId, String refundType,
                                         Long refundAmount, String cancelReason);

    /**
     * 商家主动申请部分退款（指定平台，透传全部参数）
     *
     * @param platform 平台：meituan（默认）/douyin/kuaishou
     * @param opPoiId  门店ID
     * @param params   其余参数，按官方文档组装，如 orderId、refundType、refundAmount、cancelReason
     * @return 接口响应
     */
    Response<Object> merchantApplyRefund(String platform, String opPoiId, Map<String, Object> params);
}
