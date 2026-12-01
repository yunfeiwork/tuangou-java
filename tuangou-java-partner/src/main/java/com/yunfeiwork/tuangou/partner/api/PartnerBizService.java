package com.yunfeiwork.tuangou.partner.api;

import com.yunfeiwork.tuangou.common.bean.Response;
import com.yunfeiwork.tuangou.partner.bean.*;

import java.util.List;

/**
 * <pre>
 * 聚合验券服务相关接口
 *
 * 文档地址：https://gitee.com/yunfeiwork/aggregation-verification-api/wikis/Home
 * 常见问题：https://gitee.com/yunfeiwork/aggregation-verification-api/wikis/QA
 * </pre>
 *
 * @author <a href="https://gitee.com/yunfeiwork">yunfeiwork</a>
 */
public interface PartnerBizService {

    /**
     * 查询余额
     *
     * @return balance
     */
    Response<ApiBalanceResult> apiBalance();

    /**
     * 获取余额
     *
     * @param appId 指定appId
     * @return balance
     */
    Response<ApiBalanceResult> apiBalance(String appId);

    /**
     * 已授权门店查询
     *
     * @param opPoiId 门店ID，若为空则查当前应用绑定的所有门店
     * @param page    页码
     * @return 门店信息
     */
    Response<List<OpPoiInfoResult>> poiInfoList(String opPoiId, int page);

    /**
     * 已授权门店查询
     *
     * @param opPoiId   门店ID，若为空则查当前应用绑定的所有门店
     * @param opBizCode 美团服务零售客户代码，用于查询通过自动同步关联的门店，非必传
     * @param page      页码
     * @return 门店信息
     */
    Response<List<OpPoiInfoResult>> poiInfoList(String opPoiId, String opBizCode, int page);

    /**
     * 已授权门店查询
     *
     * @param opPoiId   门店ID，若为空则查当前应用绑定的所有门店
     * @param opBizCode 美团服务零售客户代码，用于查询通过自动同步关联的门店，非必传
     * @param page      页码
     * @param limit     每页条数
     * @return 门店信息
     */
    Response<List<OpPoiInfoResult>> poiInfoList(String opPoiId, String opBizCode, int page, int limit);

    /**
     * 绑定美团门店
     *
     * @param param 绑定门店参数
     * @return 绑定门店结果
     */
    Response<AppBindShopResult> bindMeituanShop(AppBindMeituanShop param);

    /**
     * 绑定抖音门店
     *
     * @param dyAccountId 抖音账号ID
     * @param dyShopId    抖音门店ID
     * @return 绑定门店结果
     */
    Response<AppBindShopResult> bindDouyinShop(String dyAccountId, String dyShopId);

    /**
     * 绑定抖音门店
     *
     * @param opPoiId     门店ID，如果和之前已经绑定的美团门店是同一商家可以共用一个opPoiId，如有就传；反之，不传会生成新的opPoiId
     * @param dyAccountId 抖音账号ID
     * @param dyShopId    抖音门店ID
     * @return 绑定门店结果
     */
    Response<AppBindShopResult> bindDouyinShop(String opPoiId, String dyAccountId, String dyShopId);

    /**
     * 绑定抖音门店
     *
     * @param param 绑定门店参数
     * @return 绑定门店结果
     */
    Response<AppBindShopResult> bindDouyinShop(AppBindDouyinShop param);

    /**
     * 绑定快手门店
     *
     * @param ksAccountId  快手账号ID
     * @param ksMerchantId 快手商家ID
     * @param ksPoiId      快手门店ID
     * @return 绑定门店结果
     */
    Response<AppBindShopResult> bindKuaishouShop(String ksAccountId, String ksMerchantId, String ksPoiId);

    /**
     * 绑定快手门店
     *
     * @param opPoiId      门店ID，多平台共用一个ID时可以传入；不传会生成新的opPoiId
     * @param ksAccountId  快手账号ID
     * @param ksMerchantId 快手商家ID
     * @param ksPoiId      快手门店ID
     * @return 绑定门店结果
     */
    Response<AppBindShopResult> bindKuaishouShop(String opPoiId, String ksAccountId, String ksMerchantId, String ksPoiId);

    /**
     * 绑定快手门店
     *
     * @param param 绑定门店参数
     * @return 绑定门店结果
     */
    Response<AppBindShopResult> bindKuaishouShop(AppBindKuaishouShop param);

    /**
     * 查询已授权美团服务零售客户（服务零售（客户）授权记录）
     *
     * @param page  页码，默认第1页
     * @return 已授权客户列表
     */
    Response<MeituanAuthorizeClientResult> queryMeituanAuthorizeClient(int page);

    /**
     * 查询已授权美团服务零售客户（服务零售（客户）授权记录）
     *
     * @param page  页码，默认第1页
     * @param limit 每页条数，最多每页50条
     * @return 已授权客户列表
     */
    Response<MeituanAuthorizeClientResult> queryMeituanAuthorizeClient(int page, int limit);

    /**
     * 查询美团团购产品信息
     *
     * @param page    页码
     * @param opPoiId 门店ID
     * @return 美团团购产品信息
     */
    Response<List<TuangouProductInfo>> queryMeituanTuangouProduct(int page, String opPoiId);

    /**
     * 查询美团团购产品信息
     *
     * @param page     页码
     * @param opPoiId  门店ID
     * @param dealType 团购类型 1-团购套餐，2-代金券 ( 暂时用于到店餐饮 ) 非必传字段
     * @return 美团团购产品信息
     */
    Response<List<TuangouProductInfo>> queryMeituanTuangouProduct(int page, String opPoiId, String dealType);

    /**
     * 获取抖音团购产品信息
     *
     * @param opPoiId 抖音门店ID
     * @param cursor  游标（抖音翻页必传字段）
     * @return 抖音团购产品信息
     */
    Response<List<TuangouProductInfo>> queryDouyinTuangouProduct(String opPoiId, String cursor);

    /**
     * 获取抖音团购产品信息
     *
     * @param opPoiId 抖音门店ID
     * @param cursor  游标（抖音翻页必传字段）
     * @param dealType 团购类型 1-团购套餐，2-代金券 ( 暂时用于到店餐饮 ) 非必传字段
     * @return 抖音团购产品信息
     */
    Response<List<TuangouProductInfo>> queryDouyinTuangouProduct(String opPoiId, String cursor, String dealType);

    Response<List<TuangouProductInfo>> queryTuangouProduct(int page, String opPoiId, String platform, String cursor, String dealType);

    /**
     * 获取门店团购信息（支持按团购ID单查、指定同步字段）
     *
     * @param page        页码（platform=douyin 时此字段无效，可不传）
     * @param opPoiId     门店ID
     * @param platform    团购平台：meituan=美团，douyin=抖音，kuaishou=快手（未传默认美团）
     * @param cursor      抖音翻页专用字段，第一页不传，之后用前一次返回的 nextCursor 传入
     * @param dealType    团购类型 1-团购套餐，2-代金券（暂时用于美团到店餐饮，美团必传）
     * @param dealGroupId 团购ID（按团购ID单个查询时会更新价格，目前仅用于美团到店综合类门店，餐饮类门店不适用，非必传）
     * @param syncField   需要同步更新的字段名，值示例：thirdSkuId 表示更新商家系统（第三方）商品ID（目前仅用于美团到店餐饮类门店，到店综合类门店不适用，非必传）
     * @return 团购产品信息
     */
    Response<List<TuangouProductInfo>> queryTuangouProduct(int page, String opPoiId, String platform, String cursor, String dealType, Long dealGroupId, String syncField);

    /**
     * 按团购ID查询门店团购信息（仅美团到店综合类门店，查询时会更新价格）
     *
     * @param opPoiId     门店ID
     * @param dealGroupId 团购ID
     * @return 团购产品信息
     */
    Response<List<TuangouProductInfo>> queryTuangouProductByDealGroupId(String opPoiId, Long dealGroupId);

    /**
     * 同步门店团购商品的指定字段（仅美团到店餐饮类门店）
     *
     * @param page      页码
     * @param opPoiId   门店ID
     * @param dealType  团购类型 1-团购套餐，2-代金券（美团到店餐饮必传）
     * @param syncField 需要同步更新的字段名，值示例：thirdSkuId 表示更新商家系统（第三方）商品ID
     * @return 团购产品信息
     */
    Response<List<TuangouProductInfo>> syncTuangouProductField(int page, String opPoiId, String dealType, String syncField);

    Response<CouponInfoResult> queryMeituanCoupon(String opPoiId, String receiptCode);

    Response<CouponInfoResult> queryDouyinCoupon(String opPoiId, String receiptCode);

    /**
     * 查询快手团购券信息
     *
     * @param opPoiId     门店ID
     * @param receiptCode 券码
     * @return 团购券信息
     */
    Response<CouponInfoResult> queryKuaishouCoupon(String opPoiId, String receiptCode);

    Response<CouponInfoResult> queryCoupon(String opPoiId, String receiptCode, String platform, String type);

    Response<CouponInfoResult> verifyMeituanCoupon(String opPoiId, String receiptCode);

    Response<CouponInfoResult> verifyMeituanCoupon(String opPoiId, String receiptCode, Integer verifyCount);

    /**
     * 验证核销美团团购券
     *
     * @param opPoiId            门店ID
     * @param receiptCode        券码
     * @param verifyCount        验券前准备返回的核销数
     * @param appShopAccount     商家在自研系统或第三方服务商系统内登录的帐号（仅用于记录验券者信息，非必传）
     * @param appShopAccountName 商家在自研系统或第三方服务商系统内登录的用户名（仅用于记录验券者信息，非必传）
     * @return 验券结果
     */
    Response<CouponInfoResult> verifyMeituanCoupon(String opPoiId, String receiptCode, Integer verifyCount, String appShopAccount, String appShopAccountName);

    Response<CouponInfoResult> verifyDouyinCoupon(String opPoiId, String receiptCode);

    Response<CouponInfoResult> verifyDouyinCoupon(String opPoiId, String receiptCode, Integer verifyCount);

    /**
     * 验证核销抖音团购券
     *
     * @param opPoiId            门店ID
     * @param receiptCode        券码
     * @param verifyCount        验券前准备返回的核销数
     * @param appShopAccount     商家在自研系统或第三方服务商系统内登录的帐号（仅用于记录验券者信息，非必传）
     * @param appShopAccountName 商家在自研系统或第三方服务商系统内登录的用户名（仅用于记录验券者信息，非必传）
     * @return 验券结果
     */
    Response<CouponInfoResult> verifyDouyinCoupon(String opPoiId, String receiptCode, Integer verifyCount, String appShopAccount, String appShopAccountName);

    /**
     * 验证核销快手团购券
     *
     * @param opPoiId     门店ID
     * @param receiptCode 券码
     * @param verifyCount 验券前准备返回的核销数
     * @return 验券结果
     */
    Response<CouponInfoResult> verifyKuaishouCoupon(String opPoiId, String receiptCode, Integer verifyCount);

    /**
     * 验证核销快手团购券
     *
     * @param opPoiId            门店ID
     * @param receiptCode        券码
     * @param verifyCount        验券前准备返回的核销数
     * @param appShopAccount     商家在自研系统或第三方服务商系统内登录的帐号（仅用于记录验券者信息，非必传）
     * @param appShopAccountName 商家在自研系统或第三方服务商系统内登录的用户名（仅用于记录验券者信息，非必传）
     * @return 验券结果
     */
    Response<CouponInfoResult> verifyKuaishouCoupon(String opPoiId, String receiptCode, Integer verifyCount, String appShopAccount, String appShopAccountName);

    /**
     * 查询团购券信息（自动区分是美团券还是抖音券）
     *
     * @param opPoiId     门店ID
     * @param receiptCode 券码
     * @return 团购券信息
     */
    Response<CouponInfoResult> easyQueryCoupon(String opPoiId, String receiptCode);

    /**
     * 验证核销团购券（自动区分是美团券还是抖音券）
     *
     * @param opPoiId     门店ID
     * @param receiptCode 券码
     * @param verifyCount 验券前准备返回的核销数
     * @return 验券结果
     */
    Response<CouponInfoResult> easyVerifyCoupon(String opPoiId, String receiptCode, Integer verifyCount);

    /**
     * 验证核销团购券（自动区分是美团券还是抖音券，并记录验券者信息）
     *
     * @param opPoiId            门店ID
     * @param receiptCode        券码
     * @param verifyCount        验券前准备返回的核销数
     * @param appShopAccount     商家在自研系统或第三方服务商系统内登录的帐号（仅用于记录验券者信息，非必传）
     * @param appShopAccountName 商家在自研系统或第三方服务商系统内登录的用户名（仅用于记录验券者信息，非必传）
     * @return 验券结果
     */
    Response<CouponInfoResult> easyVerifyCoupon(String opPoiId, String receiptCode, Integer verifyCount, String appShopAccount, String appShopAccountName);

    /**
     * 查券、验券接口
     *
     * @param opPoiId     门店ID
     * @param receiptCode 券码
     * @param platform    团购平台：meituan=美团（大众点评），douyin=抖音（如果没传值则默认美团）
     * @param type        验券类型：1=验券前准备（查券）， 2=确认验券（核销券）（如果没传值则默认确认验券）
     * @param verifyCount type=1 不传 type=2（确认验券时必传，不传则默认取验券前准备返回的总数）<a href="https://gitee.com/yunfeiwork/aggregation-verification-api/wikis/QA#q%E6%9F%A5%E5%88%B8%E9%AA%8C%E5%88%B8%E6%8E%A5%E5%8F%A3-verifycount-%E5%AD%97%E6%AE%B5%E5%A6%82%E4%BD%95%E4%BC%A0%E5%80%BC">verifyCount 字段如何传值</a>
     * @return 领取结果
     */
    Response<CouponInfoResult> consumerCoupon(String opPoiId, String receiptCode, String platform, String type, Integer verifyCount);

    /**
     * 查券、验券接口（可记录验券者信息）
     *
     * @param opPoiId            门店ID
     * @param receiptCode        券码
     * @param platform           团购平台：meituan=美团（大众点评），douyin=抖音（如果没传值则默认美团）
     * @param type               验券类型：1=验券前准备（查券）， 2=确认验券（核销券）（如果没传值则默认确认验券）
     * @param verifyCount        type=1 不传 type=2（确认验券时必传，不传则默认取验券前准备返回的总数）
     * @param appShopAccount     商家在自研系统或第三方服务商系统内登录的帐号（仅用于记录验券者信息，非必传，不参与任何验券校验逻辑）
     * @param appShopAccountName 商家在自研系统或第三方服务商系统内登录的用户名（仅用于记录验券者信息，非必传，不参与任何验券校验逻辑）
     * @return 领取结果
     */
    Response<CouponInfoResult> consumerCoupon(String opPoiId, String receiptCode, String platform, String type, Integer verifyCount, String appShopAccount, String appShopAccountName);

    /**
     * 撤销美团验券
     *
     * @param opPoiId     门店ID
     * @param receiptCode 券码
     * @return 撤销结果
     */
    Response<CouponInfoResult> reverseMeituanCoupon(String opPoiId, String receiptCode);

    /**
     * 撤销美团验券
     *
     * @param opPoiId     门店ID
     * @param receiptCode 券码
     * @param dealId      套餐ID（对应 dealId，非 dealGroupId，非必传）
     * @return 撤销结果
     */
    Response<CouponInfoResult> reverseMeituanCoupon(String opPoiId, String receiptCode, Long dealId);

    /**
     * 撤销抖音验券
     *
     * @param opPoiId     门店ID
     * @param receiptCode 券码
     * @return 撤销结果
     */
    Response<CouponInfoResult> reverseDouyinCoupon(String opPoiId, String receiptCode);

    /**
     * 撤销团购券验券（自动区分是美团券还是抖音券）
     *
     * @param opPoiId     门店ID
     * @param receiptCode 券码
     * @return 撤销结果
     */
    Response<CouponInfoResult> easyReverseCoupon(String opPoiId, String receiptCode);

    /**
     * 撤销验券接口
     *
     * @param opPoiId     门店ID，云飞API侧门店ID
     * @param receiptCode 券码
     * @param platform    团购平台：meituan=美团（大众点评），douyin=抖音（如果没传值则默认美团）
     * @param dealId      套餐ID（仅美团平台可用，对应 dealId，非 dealGroupId，非必传）
     * @return 撤销结果
     */
    Response<CouponInfoResult> reverseCoupon(String opPoiId, String receiptCode, String platform, Long dealId);

    /**
     * 批量撤销美团验券（当前仅支持美团到店综合券码）
     *
     * @param opPoiId         门店ID
     * @param receiptCodeList 团购券码列表
     * @param orderId         订单ID，验券接口返回的 orderId
     * @return 批量撤销结果
     */
    Response<BatchReverseConsumeResult> batchReverseMeituanCoupon(String opPoiId, List<String> receiptCodeList, String orderId);

    /**
     * 批量撤销验券接口
     *
     * @param opPoiId         门店ID，云飞API侧门店ID
     * @param receiptCodeList 团购券码列表
     * @param orderId         订单ID，验券接口返回的 orderId
     * @param platform        团购平台：meituan=美团（如果没传值则默认美团，暂不支持抖音）
     * @return 批量撤销结果
     */
    Response<BatchReverseConsumeResult> batchReverseCoupon(String opPoiId, List<String> receiptCodeList, String orderId, String platform);

    /**
     * 手机号查询可用团购券（当前仅支持美团到店综合）
     *
     * @param mobile 手机号
     * @return 可用团购券
     */
    Response<MobileCouponResult> queryCouponByMobile(String mobile);

    /**
     * 手机号查询可用团购券（当前仅支持美团到店综合）
     *
     * @param mobile      手机号
     * @param dealId      套餐ID（若使用手机号查不到，可传入按精准查询，非必传）
     * @param dealGroupId 团购ID（若使用手机号查不到，可传入按精准查询，非必传）
     * @return 可用团购券
     */
    Response<MobileCouponResult> queryCouponByMobile(String mobile, Long dealId, Long dealGroupId);

    /**
     * 美团团购退款预校验（当前仅支持美团到店综合）
     *
     * @param opPoiId      门店ID
     * @param receiptCodes 券码列表
     * @return 退款预校验结果
     */
    Response<TuangouRefundValidResult> refundValidMeituanCoupon(String opPoiId, List<String> receiptCodes);

    /**
     * 美团团购退款预校验（当前仅支持美团到店综合）
     *
     * @param opPoiId      门店ID
     * @param receiptCodes 券码列表
     * @param orderId      订单号（与券码列表其中一个必填）
     * @param operatorId   操作人id（长度限制为1到32，非必传）
     * @param sequenceId   流水号（非必传）
     * @return 退款预校验结果
     */
    Response<TuangouRefundValidResult> refundValidMeituanCoupon(String opPoiId, List<String> receiptCodes, String orderId, String operatorId, String sequenceId);

    /**
     * 团购退款预校验接口（当前仅支持美团到店综合）
     *
     * @param platform     团购平台：meituan=美团（如果没传值则默认美团）
     * @param opPoiId      门店ID，云飞API侧门店ID
     * @param receiptCodes 券码列表
     * @param orderId      订单号（与券码列表其中一个必填，非必传）
     * @param operatorId   操作人id（长度限制为1到32，非必传）
     * @param sequenceId   流水号（非必传）
     * @return 退款预校验结果
     */
    Response<TuangouRefundValidResult> refundValid(String platform, String opPoiId, List<String> receiptCodes, String orderId, String operatorId, String sequenceId);

    /**
     * 美团团购退款申请（当前仅支持美团到店综合）
     *
     * @param opPoiId      门店ID
     * @param receiptCodes 券码列表
     * @return 退款申请结果
     */
    Response<TuangouRefundApplyResult> refundApplyMeituanCoupon(String opPoiId, List<String> receiptCodes);

    /**
     * 团购退款申请接口（当前仅支持美团到店综合）
     *
     * @param param 退款申请参数
     * @return 退款申请结果
     */
    Response<TuangouRefundApplyResult> refundApply(TuangouRefundApplyParam param);

    /**
     * 美团团购退款信息查询（当前仅支持美团到店综合）
     *
     * @param opPoiId    门店ID
     * @param orderId    订单号
     * @param refundId   退款申请单ID
     * @param sequenceId 流水号
     * @return 退款信息
     */
    Response<TuangouRefundValidResult> refundInfoMeituanCoupon(String opPoiId, String orderId, String refundId, String sequenceId);

    /**
     * 团购退款信息查询接口（当前仅支持美团到店综合）
     *
     * @param platform   团购平台：meituan=美团（如果没传值则默认美团）
     * @param opPoiId    门店ID，云飞API侧门店ID
     * @param orderId    订单号
     * @param refundId   退款申请单ID
     * @param sequenceId 流水号
     * @param operatorId 操作人id（非必传）
     * @return 退款信息
     */
    Response<TuangouRefundValidResult> refundInfo(String platform, String opPoiId, String orderId, String refundId, String sequenceId, String operatorId);

    /**
     * 美团团购退款审核（当前仅支持美团到店综合）
     *
     * @param opPoiId       门店ID
     * @param orderId       订单号
     * @param refundId      退款申请单ID
     * @param sequenceId    流水号
     * @param refundFeeType 是否部分退：true=是；false=不是
     * @param refundAmount  退款金额
     * @param auditResult   审核结果：1-同意 2-拒绝，可传 SysConstants.RefundAuditResult.AGREE/REJECT
     * @return 退款审核结果
     */
    Response<TuangouRefundAuditResult> refundAuditMeituanCoupon(String opPoiId, String orderId, String refundId, String sequenceId, Boolean refundFeeType, Long refundAmount, String auditResult);

    /**
     * 团购退款审核接口（当前仅支持美团到店综合）
     *
     * @param param 退款审核参数
     * @return 退款审核结果
     */
    Response<TuangouRefundAuditResult> refundAudit(TuangouRefundAuditParam param);
}
