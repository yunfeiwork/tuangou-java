# 本地生活团购 Java SDK —— 美团 / 抖音 / 快手 团购券码核销、预订、退款

[![JDK](https://img.shields.io/badge/JDK-8%2B-blue.svg)](https://www.oracle.com/java/)
[![License](https://img.shields.io/badge/license-Apache%202.0-green.svg)](LICENSE)
![Platform](https://img.shields.io/badge/platform-Meituan%20%7C%20Douyin%20%7C%20Kuaishou-orange.svg)
[![Docs](https://img.shields.io/badge/docs-online-blue.svg)](https://yunfeiapi.com/?ref=javasdk)
[![Maven Central](https://img.shields.io/badge/Maven%20Central-1.1.0--beta-blue.svg)](https://central.sonatype.com/artifact/com.yunfeiwork/tuangou-java-partner/1.1.0-beta)

[云飞API聚合团购核销](https://yunfeiapi.com/?ref=javasdk) `Java` 开发工具包（同时也支持 HTTP 协议直接调用接口），覆盖美团、大众点评、抖音、快手的团购券码核销、团购商品信息查询、团购退款与预订等本地生活经营场景。

> **English**: A Java SDK for Meituan (Dianping), Douyin and Kuaishou local-life group-buying open APIs — coupon query & verification, reverse verification, product query, tuangou refund, booking, store binding and WebHook callbacks. Requires JDK 8+. Works with Maven / Gradle, and the underlying HTTP APIs are documented as well.

### 文档

除本 README 外，按主题拆开的接入文档在 `docs/` 目录：

| 文档 | 讲什么 |
| --- | --- |
| [快速开始](docs/01-quickstart.md) | 引依赖、初始化、第一次查券验券、返回结构怎么读 |
| [平台支持矩阵](docs/02-platform-matrix.md) | 美团 / 大众点评 / 抖音 / 快手各支持哪些能力，撤销与退款限制 |
| [查券、验券与撤销](docs/03-query-verify-reverse.md) | `type` / `verifyCount` / `platform` 语义，`orderId` 与金额口径，撤销时限 |
| [错误码、重试与排查](docs/04-errors-and-retry.md) | 业务码含义、SDK 重试策略、用 `tid` 定位问题 |

### 功能清单

本 SDK 覆盖云飞API团购核销开放平台全部 32 个开放接口，按能力分类：

| 能力 | 说明 | 平台支持 |
| --- | --- | --- |
| 门店绑定 | 美团到店综合 / 到店餐饮、抖音、快手门店绑定与授权 | 美团 / 抖音 / 快手 |
| 门店与授权查询 | 已关联门店列表、服务零售客户授权查询、授权码生成与解除 | 美团 / 抖音 / 快手 |
| 团购商品 | 按门店或团购ID 查询商品信息、指定字段同步、门店团购信息查询 | 美团 / 抖音 |
| 查券验券 | 查券、验券、券码平台自动识别、验券人信息记录 | 美团 / 抖音 / 快手 |
| 撤销验券 | 撤销验券（分平台）、批量撤销验券 | 美团 / 抖音（批量撤销仅美团到店综合） |
| 手机号查券 | 按手机号查询用户可用团购券 | 美团到店综合 |
| 团购退款 | 退款预校验、退款申请、退款信息查询、退款审核 | 美团到店综合 |
| 订单结算 | 券码分摊金额查询、订单结算扩展明细 | 美团 |
| 预订 API | 预订规则、包型包间、团购商品、库存同步、到店核销、下单/退款审核回调等 15 个接口 | 美团到店综合（platform 参数已预留多平台扩展） |
| WebHook 回调 | 自定义回调地址，支持门店授权、预订、退款等 15 类消息推送 | 美团 / 抖音 / 快手 |
| Token 管理 | 内存 / Redis / Redisson 多级存储，自动刷新，内置分布式锁工具 | 全平台 |

### 重要信息
1. 商务合作洽谈请联系微信`18201986514`（在微信里自行搜索并添加好友，请注明来意） 或点击[【联系作者】](https://yunfeiapi.com/?ref=javasdk)
2. 新手重要提示：本项目仅是一个SDK开发工具包，未提供Web实现，建议使用 `maven` 或 `gradle` 引用本项目即可使用本SDK提供的各种功能
3. 新手或者Java开发新手提问或新开Issue提问前，请先阅读[【常见问题汇总】](https://gitee.com/yunfeiwork/tuangou-java/wikis/QA)，并确保已查阅过 [【抖音美团团购核销API接口文档】](https://gitee.com/yunfeiwork/tuangou-java/wikis/Home) ，避免浪费大家的宝贵时间；


### 其他说明
1. **阅读源码的同学请注意，本SDK为简化代码编译时加入了`lombok`支持，如果不了解`lombok`的话，请先学习下相关知识**
2. 如有新功能需求，发现BUG，或者由于官方接口调整导致的代码问题，可以直接在[【Issues】](https://gitee.com/yunfeiwork/tuangou-java/issues)页提出issue，便于讨论追踪问题；
3. 目前本`SDK`最新版本要求的`JDK`最低版本是`8`，而其他更早的JDK版本则需要自己改造实现。

### 模块说明
- tuangou-java-common: SDK公共模块, 如：工具类、异常处理等
- tuangou-java-partner: 聚合团购各接口实现模块, 如：美团、大众点评、抖音查券、查团购商品信息、核销验券等

### Maven引用方式

本 SDK 已发布至 **Maven Central**，无需任何私有仓库配置即可直接引用；国内环境或需内网仓库时可改走云效制品库（Codeup），两者坐标相同。

#### 方式一：Maven Central（推荐，开箱即用）

```xml
<dependency>
    <groupId>com.yunfeiwork</groupId>
    <artifactId>tuangou-java-partner</artifactId>
    <version>1.1.0-beta</version>
</dependency>
```

Gradle：

```groovy
implementation 'com.yunfeiwork:tuangou-java-partner:1.1.0-beta'
```

- 中央仓库直达：<https://repo1.maven.org/maven2/com/yunfeiwork/tuangou-java-partner/>
- Central Portal 页面：<https://central.sonatype.com/artifact/com.yunfeiwork/tuangou-java-partner>

#### 方式二：云效制品库（Codeup，国内加速 / 内网环境）

[点我查看 settings.xml 配置](https://gitee.com/yunfeiwork/tuangou-java/blob/master/static/settings_yunfei.xml)，配置后使用与方式一相同的 Maven 坐标。

![输入图片说明](/static/img_2.png "屏幕截图")

**配置后可能会出现下载包不成功导致本地仓库有目录缓存的问题，可以尝试删除你们本地maven仓库 com/yunfeiwork 下的相关目录，然后重新 `reload all maven` 你的本地项目即可**

![输入图片说明](/static/img_3.png "屏幕截图")

### 调用案例
```java

// @Autowired
// private StringRedisTemplate stringRedisTemplate;

public static void main(String[] args) {
    PartnerServiceImpl partnerService = new PartnerServiceImpl();
    // 纯内存管理token
    PartnerDefaultConfigImpl config = new PartnerDefaultConfigImpl();
    config.setAppId("你的appId");
    config.setAppSecret("你的appSecret");

    // （推荐）如果你希望使用redis管理token，请使用如下代码，请注入StringRedisTemplate
    // RedisTemplateRedisOps redisOps = new RedisTemplateRedisOps(stringRedisTemplate);
    // PartnerRedisConfigImpl config = new PartnerRedisConfigImpl(redisOps, "tuangou_sdk");

    partnerService.addConfig(config.getAppId(), config);

    //String accessToken = partnerService.getAccessToken();
    //System.out.println(accessToken);

    PartnerBizService partnerBizService = partnerService.getPartnerBizService();
    PartnerOrderService partnerOrderService = partnerService.getPartnerOrderService();
    PartnerAppConfigService partnerAppConfigService = partnerService.getPartnerAppConfigService();
    PartnerBookingService partnerBookingService = partnerService.getPartnerBookingService();

    // 查询余额
    Response<ApiBalanceResult> apiBalanceResponse = partnerBizService.apiBalance();
    System.out.println(JSON.toJSONString(apiBalanceResponse));

    // 绑定到店综合门店
    //Response<AppBindShopResult> appBindShopResultResponse = partnerBizService.bindMeituanShop(AppBindMeituanShop.ddzhShop("美团账号Id", "美团账号名称", "美团门店Id", "抖音门店Id", "门店名称", "门店地址", "城市名称"));
    //System.out.println(JSON.toJSONString(appBindShopResultResponse));

    // 绑定到店餐饮门店
    //Response<CouponInfoResult> couponInfoResultResponse = partnerBizService.queryMeituanCoupon("绑定门店成功后返回的opPoiId", "0103607253231");
    //System.out.println(JSON.toJSONString(couponInfoResultResponse));

    // 绑定抖音门店
    Response<AppBindShopResult> appBindShopResultResponse = partnerBizService.bindDouyinShop( "抖音账号ID", "抖音门店ID");
    //Response<AppBindShopResult> appBindShopResultResponse = partnerBizService.bindDouyinShop("绑定美团门店成功后返回的opPoiId", "抖音账号ID", "抖音门店ID");

    // 绑定快手门店
    //Response<AppBindShopResult> bindKuaishouResponse = partnerBizService.bindKuaishouShop("快手账号ID", "快手商家ID", "快手门店ID");
    //Response<AppBindShopResult> bindKuaishouResponse = partnerBizService.bindKuaishouShop("绑定美团门店成功后返回的opPoiId", "快手账号ID", "快手商家ID", "快手门店ID");

    // 查门店信息
    //Response<List<OpPoiInfoResult>> poiInfoResponse = partnerBizService.poiInfoList(null, 1);
    //System.out.println(JSON.toJSONString(poiInfoResponse));

    // 查门店信息（按美团服务零售客户代码查询自动同步关联的门店）
    //Response<List<OpPoiInfoResult>> poiInfoByBizCodeResponse = partnerBizService.poiInfoList(null, "服务零售客户代码", 1, 10);
    //System.out.println(JSON.toJSONString(poiInfoByBizCodeResponse));

    // 查询已授权美团服务零售客户
    //Response<MeituanAuthorizeClientResult> authorizeClientResponse = partnerBizService.queryMeituanAuthorizeClient(1);
    //System.out.println(JSON.toJSONString(authorizeClientResponse));

    // 查询美团团购产品
    Response<List<TuangouProductInfo>> listResponse = partnerBizService.queryMeituanTuangouProduct(1, "绑定门店成功后返回的opPoiId");
    System.out.println(JSON.toJSONString(listResponse));

    // 按团购ID查询美团团购产品（仅美团到店综合，查询时会更新价格）
    //Response<List<TuangouProductInfo>> dealGroupResponse = partnerBizService.queryTuangouProductByDealGroupId("绑定门店成功后返回的opPoiId", 1653289081L);
    //System.out.println(JSON.toJSONString(dealGroupResponse));

    // 同步门店团购商品指定字段（仅美团到店餐饮，dealType 必传）
    //Response<List<TuangouProductInfo>> syncFieldResponse = partnerBizService.syncTuangouProductField(1, "绑定门店成功后返回的opPoiId", "1", "thirdSkuId");
    //System.out.println(JSON.toJSONString(syncFieldResponse));

    // 查询抖音团购产品
    Response<List<TuangouProductInfo>> tuangouProductResponse = partnerBizService.queryDouyinTuangouProduct("绑定门店成功后返回的opPoiId", null);
    System.out.println(JSON.toJSONString(tuangouProductResponse));

    // 查询团购券信息（自动区分是美团券还是抖音券）
    Response<CouponInfoResult> couponInfoResultResponse = partnerBizService.easyQueryCoupon("绑定门店成功后返回的opPoiId", "0103607253231");
    System.out.println(JSON.toJSONString(couponInfoResultResponse));

    // 查询美团团购券信息
    //Response<CouponInfoResult> couponInfoResultResponse = partnerBizService.queryMeituanCoupon("绑定门店成功后返回的opPoiId", "0103607253231");

    // 查询抖音团购券信息
    //Response<CouponInfoResult> couponInfoResultResponse = partnerBizService.queryDouyinCoupon("绑定门店成功后返回的opPoiId", "1075910001130098");
    //System.out.println(JSON.toJSONString(couponInfoResultResponse));

    // 查询快手团购券信息
    //Response<CouponInfoResult> couponInfoResultResponse = partnerBizService.queryKuaishouCoupon("绑定门店成功后返回的opPoiId", "快手券码");

    // 验券（自动区分是美团券还是抖音券，可记录验券者信息）
    //Response<CouponInfoResult> verifyCouponResponse = partnerBizService.easyVerifyCoupon("绑定门店成功后返回的opPoiId", "0103607253231", 1, "登录帐号", "登录用户名");
    //System.out.println(JSON.toJSONString(verifyCouponResponse));

    // 撤销验券（自动区分是美团券还是抖音券）
    //Response<CouponInfoResult> reverseCouponResponse = partnerBizService.easyReverseCoupon("绑定门店成功后返回的opPoiId", "0103607253231");
    //System.out.println(JSON.toJSONString(reverseCouponResponse));

    // 撤销美团验券（可指定套餐ID）
    //Response<CouponInfoResult> reverseMeituanCouponResponse = partnerBizService.reverseMeituanCoupon("绑定门店成功后返回的opPoiId", "0103607253231", null);

    // 撤销抖音验券
    //Response<CouponInfoResult> reverseDouyinCouponResponse = partnerBizService.reverseDouyinCoupon("绑定门店成功后返回的opPoiId", "1075910001130098");

    // 批量撤销验券（当前仅支持美团到店综合券码）
    //Response<BatchReverseConsumeResult> batchReverseCouponResponse = partnerBizService.batchReverseMeituanCoupon("绑定门店成功后返回的opPoiId", Arrays.asList("0105517176633"), "验券接口返回的orderId");
    //System.out.println(JSON.toJSONString(batchReverseCouponResponse));

    // 手机号查询可用团购券（当前仅支持美团到店综合）
    //Response<MobileCouponResult> mobileCouponResponse = partnerBizService.queryCouponByMobile("18512121212");
    //System.out.println(JSON.toJSONString(mobileCouponResponse));

    // 团购退款预校验（当前仅支持美团到店综合）
    //Response<TuangouRefundValidResult> refundValidResponse = partnerBizService.refundValidMeituanCoupon("绑定门店成功后返回的opPoiId", Arrays.asList("0106015682831"));
    //System.out.println(JSON.toJSONString(refundValidResponse));

    // 团购退款申请（当前仅支持美团到店综合）
    //TuangouRefundApplyParam refundApplyParam = TuangouRefundApplyParam.meituanRefund("绑定门店成功后返回的opPoiId", Arrays.asList("0106015682831"));
    //refundApplyParam.setRefundReason("测试退款");
    //Response<TuangouRefundApplyResult> refundApplyResponse = partnerBizService.refundApply(refundApplyParam);
    //System.out.println(JSON.toJSONString(refundApplyResponse));

    // 团购退款信息查询（当前仅支持美团到店综合）
    //Response<TuangouRefundValidResult> refundInfoResponse = partnerBizService.refundInfoMeituanCoupon("绑定门店成功后返回的opPoiId", "5044056519689781558", "256984735094461750", "WS20261118222622Z");
    //System.out.println(JSON.toJSONString(refundInfoResponse));

    // 团购退款审核（当前仅支持美团到店综合）
    //TuangouRefundAuditParam refundAuditParam = TuangouRefundAuditParam.meituanAgree("绑定门店成功后返回的opPoiId", "5044056519689781558", "256984735094461750", "WS20261118222622Z", false, 0L);
    //refundAuditParam.setOperatorName("test");
    //Response<TuangouRefundAuditResult> refundAuditResponse = partnerBizService.refundAudit(refundAuditParam);
    //System.out.println(JSON.toJSONString(refundAuditResponse));

    // 订单券码分摊金额查询（仅适用于美团服务零售门店，建议次日定时查询）
    //Response<OrderReceiptPaymentShareResult> paymentShareResponse = partnerOrderService.receiptPaymentShares("验券接口返回的orderId", "服务零售客户代码");
    //System.out.println(JSON.toJSONString(paymentShareResponse));

    // 查询团购订单结算扩展明细（适用于美团到店餐饮门店）
    //Response<OrderExternalProfitDetailResult> profitDetailResponse = partnerOrderService.orderExternalProfitDetail("绑定门店成功后返回的opPoiId", "034574049005", 110795L);
    //System.out.println(JSON.toJSONString(profitDetailResponse));

    // 设置WebHook(回调)通知地址（整个应用共用回调地址）
    //Response<Object> setNotifyResponse = partnerAppConfigService.setNotifyUrl(SysConstants.NotifyType.SHOP_AUTH, "https://你的回调接口地址.com");
    //System.out.println(JSON.toJSONString(setNotifyResponse));

    // 设置WebHook(回调)通知地址（按门店配置回调地址）
    //Response<Object> setShopNotifyResponse = partnerAppConfigService.setNotifyUrl(SysConstants.NotifyType.ORDER_REFUND_PUSH, "https://你的回调接口地址.com", "绑定门店成功后返回的opPoiId");

    // ===== 预订API（默认平台 meituan，可显式指定 platform）=====

    // 一品多态门店信息查询
    //Response<BookingDealGroupShopResult> bookShopResponse = partnerBookingService.dealGroupBookShopQuery("绑定门店成功后返回的opPoiId");
    //System.out.println(JSON.toJSONString(bookShopResponse));

    // 包型包间查询
    //Response<BookingRoomQueryResult> roomQueryResponse = partnerBookingService.roomQuery("绑定门店成功后返回的opPoiId");
    //System.out.println(JSON.toJSONString(roomQueryResponse));

    // 团购商品查询
    //Response<BookingDealGroupProductResult> bookingProductResponse = partnerBookingService.dealGroupProductQuery("绑定门店成功后返回的opPoiId", 1, 10);
    //System.out.println(JSON.toJSONString(bookingProductResponse));

    // 预订规则推送
    //Response<Object> bookingRuleResponse = partnerBookingService.bookingRule("绑定门店成功后返回的opPoiId", 1, "18201986514", 0, 60, "fullRefund");
    //System.out.println(JSON.toJSONString(bookingRuleResponse));

    // 包型包间推送（roomInfoList 嵌套结构按官方文档组装）
    //Map<String, Object> roomType = new HashMap<>();
    //roomType.put("roomTypeCode", "room001");
    //roomType.put("roomTypeName", "1号房型");
    //Response<Object> roomSyncResponse = partnerBookingService.roomSync("绑定门店成功后返回的opPoiId", Arrays.asList(roomType));

    // 删除包型
    //Response<Object> roomDeleteResponse = partnerBookingService.roomDelete("绑定门店成功后返回的opPoiId", 110L);

    // 团购可订信息推送（limitPolicys 嵌套结构按官方文档组装）
    //Map<String, Object> limitPolicy = new HashMap<>();
    //limitPolicy.put("limitType", 1);
    //limitPolicy.put("effectiveWeek", 1);
    //Response<Object> relateBookingResponse = partnerBookingService.dealGroupRelateBooking("绑定门店成功后返回的opPoiId", "1653289081", Arrays.asList(limitPolicy));

    // 用户到店核销
    //Response<Object> isvConsumeResponse = partnerBookingService.isvConsume("绑定门店成功后返回的opPoiId", "美团订单ID", "2026-12-01 12:00", "2026-12-01 16:00");

    // 预订结果回调（2=预订成功，3=预订失败）
    //Response<Object> bookResultResponse = partnerBookingService.bookResultCallback("绑定门店成功后返回的opPoiId", "美团订单ID", 2, 200);

    // 商家主动申请部分退款（refundType：1=全额退，2=部分退）
    //Response<Object> merchantRefundResponse = partnerBookingService.merchantApplyRefund("绑定门店成功后返回的opPoiId", "美团订单ID", "2", 1000L, "用户临时有事");

    // ===== 预订API-指定平台（抖音、快手、餐饮放开后直接传 platform，SDK 无需改代码）=====

    // 平台显式便捷方法：第一个参数传 platform（meituan/douyin/kuaishou）
    //Response<BookingRoomQueryResult> douyinRoomQuery = partnerBookingService.roomQuery(SysConstants.Platform.DOUYIN, "绑定门店成功后返回的opPoiId");
    //System.out.println(JSON.toJSONString(douyinRoomQuery));

    //Response<Object> douyinIsvConsume = partnerBookingService.isvConsume(SysConstants.Platform.DOUYIN, "绑定门店成功后返回的opPoiId", "订单ID", "2026-12-01 12:00", "2026-12-01 16:00");
    //System.out.println(JSON.toJSONString(douyinIsvConsume));

    // 平台显式 + 全量透传：platform 与嵌套参数都可控
    //Map<String, Object> bookingParams = new HashMap<>();
    //bookingParams.put("dealGroupId", "1653289081");
    //bookingParams.put("limitPolicys", Arrays.asList(limitPolicy));
    //Response<Object> douyinRelateBooking = partnerBookingService.dealGroupRelateBooking(SysConstants.Platform.DOUYIN, "绑定门店成功后返回的opPoiId", bookingParams);

    // 不显式传 platform 时，也可直接把 platform 放进透传 Map（显式参数优先级更高）
    //bookingParams.put("platform", SysConstants.Platform.KUAISHOU);
    //Response<Object> ksRelateBooking = partnerBookingService.dealGroupRelateBooking("绑定门店成功后返回的opPoiId", bookingParams);
}
```

### 常见问题（FAQ）

**Q：支持哪些平台？**
A：美团（含大众点评）、抖音、快手。查券验券、门店绑定三平台全支持；团购退款、手机号查券、批量撤销验券当前仅支持美团到店综合；预订 API 当前支持美团到店综合，`platform` 参数已预留，官方放开抖音/快手/餐饮后直接传参即可，SDK 无需改代码。

**Q：如何区分一个券码属于哪个平台？**
A：调用 `easyQueryCoupon` / `easyVerifyCoupon` 自动识别平台并路由；也可以显式调用 `queryMeituanCoupon`、`queryDouyinCoupon`、`queryKuaishouCoupon` 等分平台方法。

**Q：查券、验券怎么计费？**
A：查券不收费；验券成功才扣费。验券接口返回的金额仅作为订单流水，最终结算金额以平台（美团经营宝、来客核销、快手商家平台）为准。

**Q：access_token 怎么管理？**
A：单机环境用 `PartnerDefaultConfigImpl`（纯内存）；生产环境建议使用 Redis 方案 `PartnerRedisConfigImpl` + `RedisTemplateRedisOps` / `RedissonRedisOps`，token 过期自动刷新，多实例安全。

**Q：JDK 最低版本是多少？**
A：JDK 8。编译期依赖 `lombok`，请在 IDE 中启用 Lombok 插件（IntelliJ IDEA 需开启 Annotation Processing）。

**Q：不想用 SDK，可以直接调 HTTP 接口吗？**
A：可以。SDK 只是对官方 HTTP 接口的封装（鉴权、token 刷新、重试、错误码处理），接口契约以 [官方文档](https://yunfeiapi.com/?ref=javasdk) 为准。

### 已下线接口（不可用）

以下接口官方已下线，原文档链接已失效（HTTP 404），**请勿再对接或调用**：

| 接口名称 | 原文档地址 | 状态 |
| --- | --- | --- |
| 按券查询待入账账单 | `doc.yunfeiapi.com/9031834m0` | ❌ 已下线（404） |
| 单一门店评论数据查询 | `doc.yunfeiapi.com/9031831m0` | ❌ 已下线（404） |

> 说明：上述接口曾出现在云飞API官方更新日志中（「单一门店评论数据查询」2025-07-27、「按券查询待入账账单」2025-09-11），当前文档已无法访问，本 SDK 也未提供对应实现。如有相关业务需求，请联系云飞技术支持确认是否有替代接口。

### 技术支持
![输入图片说明](https://foruda.gitee.com/images/1742530950212709239/695f98b7_15605968.png "屏幕截图")
- 只负责技术支持，咨询接口调用费用，请加商务的企业微信
- **问问题请携带提供给您的 `appId` 接口返回的 `tid` 等请求参数以及问题截图**
- **工作时间：9:30~18:30 ( 周一至周五)**

### 商务合作请扫码添加下方二维码
![输入图片说明](https://foruda.gitee.com/images/1742530810715595208/707a4c19_15605968.png "屏幕截图")

---

### 关键词 Keywords

美团团购核销、抖音团购验券、快手团购券核销、团购券码查询、美团到店综合API、美团到店餐饮API、团购退款接口、团购订单结算、预订API对接、包型包间、库存同步、门店绑定、门店授权、WebHook回调、消息推送、本地生活团购、聚合团购SDK、券码核销Java、Java SDK、Meituan coupon verification API、Douyin group buying SDK、Kuaishou coupon verification、local-life group buying SDK、group-buying coupon consume。
