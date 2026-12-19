# 快速开始：5 分钟完成第一次查券验券

> 面向第一次接 `tuangou-java` 的 Java 开发者。读完这一篇你会知道：怎么引依赖、怎么初始化、调哪两个方法、返回结果怎么读。
>
> 文档最后核对：2026-12-19。接口契约以 [api 文档](https://doc.yunfeiapi.com) 为准，SDK 版本当前为 `1.1.0-beta`。

## 一、前置条件

| 条件 | 说明                                                                                                                   |
| --- |----------------------------------------------------------------------------------------------------------------------|
| JDK 8+ | SDK 最低要求 JDK 8；编译期依赖 `lombok`，IDE 需开启 Lombok 注解处理（IntelliJ IDEA：Settings → Build → Compiler → Annotation Processors） |
| `appId` / `appSecret` | 云飞API团购核销开放平台的应用凭证，用于换取 `access_token`                                                                               |
| 门店已完成绑定与授权 | 未绑定 `opPoiId` 或授权失效的门店，接口无法正常调用。授权按**门店 × 平台**生效，逐店授权                                                                |
| Maven / Gradle | 二选一，坐标见下                                                                                                             |

## 二、引入依赖

**Maven（Maven Central，推荐）**

```xml
<dependency>
    <groupId>com.yunfeiwork</groupId>
    <artifactId>tuangou-java-partner</artifactId>
    <version>1.1.0-beta</version>
</dependency>
```

**Gradle**

```groovy
implementation 'com.yunfeiwork:tuangou-java-partner:1.1.0-beta'
```

内网或需要国内加速时可改走云效制品库（Codeup），坐标相同，`settings.xml` 配置见仓库 `static/settings_yunfei.xml`。

## 三、初始化

### 单机 / 测试：内存管理 token

```java
PartnerServiceImpl partnerService = new PartnerServiceImpl();

PartnerDefaultConfigImpl config = new PartnerDefaultConfigImpl();
config.setAppId("你的appId");
config.setAppSecret("你的appSecret");

partnerService.setPartnerConfig(config);
```

### 生产：Redis 管理 token（推荐）

```java
// 注入 StringRedisTemplate
RedisTemplateRedisOps redisOps = new RedisTemplateRedisOps(stringRedisTemplate);
PartnerRedisConfigImpl config = new PartnerRedisConfigImpl(redisOps, "tuangou_sdk");
config.setAppId("你的appId");
config.setAppSecret("你的appSecret");

partnerService.setPartnerConfig(config);
```

多实例部署务必用 Redis 方案（或 `RedissonRedisOps`）：token 由 SDK 自动获取、缓存、过期刷新，内存方案在多实例下会出现重复刷新与失效。

## 四、第一次调用：查券 → 验券

```java
PartnerBizService biz = partnerService.getPartnerBizService();

// 1. 查券（验券前准备）：只读，确认券是否可用、属于哪个平台、对应什么套餐
Response<CouponInfoResult> query = biz.easyQueryCoupon("门店 opPoiId", "券码原文");
System.out.println(JSON.toJSONString(query));

// 2. 验券（确认核销）：写入，verifyCount 显式传确切的张数
Response<CouponInfoResult> verify = biz.easyVerifyCoupon("门店 opPoiId", "券码原文", 1);
System.out.println(JSON.toJSONString(verify));

// 3. 撤销（错了才用）：受平台时限约束，详见 03 篇
Response<CouponInfoResult> reverse = biz.easyReverseCoupon("门店 opPoiId", "券码原文");
```

`easyQueryCoupon` / `easyVerifyCoupon` / `easyReverseCoupon` 会**自动识别券码所属平台**。如果你的业务已经知道平台，也可以用显式方法，把平台写在代码里更可控：

```java
biz.queryMeituanCoupon(opPoiId, receiptCode);
biz.verifyMeituanCoupon(opPoiId, receiptCode, 1);
biz.reverseDouyinCoupon(opPoiId, receiptCode);
```

## 五、返回结果怎么读

所有方法返回统一的 `Response<T>`：

| 字段 | 含义 |
| --- | --- |
| `code` | 业务码。`200` 成功；`204` 券码已被验证（已核销过）；`555` 失败；`11003` token 不存在；`11004` token 无授权或已失效；更多见 [常见响应码表](https://doc.yunfeiapi.com/9375531m0) |
| `msg` | 描述。`204` 时包含验证时间与验证商户 |
| `data` | 业务数据，类型为 `T`（查券验券为 `CouponInfoResult`） |
| `count` | 计数（默认 0，部分接口用于返回条数） |
| `tid` | 日志 ID。**提工单、找技术支持时必带** |
| `nextCursor` | 抖音翻页游标（仅商品列表类接口使用） |

`CouponInfoResult` 最常用的字段：

| 字段 | 说明 |
| --- | --- |
| `receiptCode` | 团购券码 |
| `dealTitle` / `dealId` / `dealGroupId` | 商品名称、套餐 ID、团购 ID |
| `verifyCount` | `type=1` 时表示**可验证张数**；`type=2` 时表示**已验证张数** |
| `verifiedReceiptCodes` | 一次核多张时返回已核销的券码列表 |
| `receiptEndDate` | 券过期时间（毫秒时间戳） |
| `orderId` | 订单号。**新版授权后美团服务零售（到店综合）、到店餐饮在查券时不返回 `orderId`，只有验券成功后才有** |
| `mobile` | 掩码手机号，**仅美团服务零售类门店返回**，美团到店餐饮与抖音不返回 |
| `result` | 逐张结果数组，含每张券的 `receiptCode`、`dealId`、`orderId`、`paymentDetail` 等 |

## 六、新手最容易踩的五个坑

1. **`verifyCount` 必须显式传。** 底层接口 `type=2` 时 `verifyCount` 不传会默认取「查券返回的总数」，等于你自己决定不了一个核几张。
2. **显式方法或直调 HTTP 时，不传 `platform` 默认是美团。** `easy*` 方法会自动识别平台，但只要你用的是 `queryMeituanCoupon` / `verifyDouyinCoupon` 这类显式方法，或自己拼 HTTP 请求，就必须把平台传对。
3. **HTTP 200 不等于核销成功。** 一定看响应体 `code`；`code=204` 是「已被验证」，属于**已经成功过**，不是失败。
4. **超时不要立刻重发。** 先查券确认状态，再决定重试。SDK 对 `555` 有退避重试（见 04 篇），但你自己的写操作仍要有幂等记录。
5. **接口返回金额只是订单流水。** 最终结算金额以平台商家后台口径为准（美团经营宝、抖音来客、快手商家平台）。

## 七、下一步

- 明确各平台支持哪些接口 → [02 平台支持矩阵](./02-platform-matrix.md)
- 查券、验券、撤销的参数与语义 → [03 查券、验券与撤销](./03-query-verify-reverse.md)
- 响应码、重试与排查 → [04 错误码、重试与排查](./04-errors-and-retry.md)

---

云飞API（团购核销接口）｜上海云飞网络科技工作室
