# 平台支持矩阵：美团 / 大众点评 / 抖音 / 快手各支持什么

> SDK 覆盖云飞API开放平台全部 32 个开放接口，但**不是每个接口都支持所有平台**。这篇把「哪个平台能调哪些能力」列清楚，避免写完代码才发现这个平台根本不支持。
>
> 文档最后核对：2026-12-19。平台能力以官方文档为准，随时可能放开或调整。

## 一、能力 × 平台总表

| 能力 | 美团（含大众点评） | 抖音 | 快手 | 备注 |
| --- | --- | --- | --- | --- |
| 门店绑定与授权 | ✅ 到店综合 / 到店餐饮 | ✅ | ✅ | 三平台都支持，但入参不同，见第三节 |
| 门店与授权查询 | ✅ | ✅ | ✅ | 已关联门店列表、授权码生成与解除、服务零售客户授权查询 |
| 团购商品查询 | ✅ | ✅ | — | 抖音翻页用游标 `cursor` / `nextCursor`，美团用页码 |
| 查券 / 验券 | ✅ | ✅ | ✅ | 核心能力，三平台全支持 |
| 撤销验券 | ✅ | ✅ | 文档未提及 | 见第三节「撤销限制」 |
| 批量撤销验券 | ✅ **仅到店综合** | — | — | `batchReverseMeituanCoupon` |
| 手机号查券 | ✅ **仅到店综合** | — | — | `queryCouponByMobile` |
| 团购退款（预校验 / 申请 / 信息 / 审核） | ✅ **仅到店综合** | — | — | 抖音、快手暂不支持退款类接口 |
| 订单结算（分摊金额 / 扩展明细） | ✅ 服务零售用分摊金额、到店餐饮用扩展明细 | — | — | |
| 预订 API（15 个接口） | ✅ **仅到店综合** | — | — | `platform` 参数已预留，放开后传参即可，无需改代码 |
| WebHook 回调（15 类消息） | ✅ | ✅ | ✅ | 整个应用共用回调地址，或按门店单独配置 |
| Token 管理 | ✅ | ✅ | ✅ | 内存 / Redis / Redisson，全平台通用 |

图例：✅ 支持　— 不支持或文档未提供

## 二、方法对照：自动识别 vs 显式平台

SDK 对查券验券提供了两种调用形态：

| 形态 | 方法 | 适用场景 |
| --- | --- | --- |
| 自动识别平台 | `easyQueryCoupon(opPoiId, receiptCode)`<br>`easyVerifyCoupon(opPoiId, receiptCode, verifyCount)`<br>`easyReverseCoupon(opPoiId, receiptCode)` | 收银台扫券：店员不知道顾客的券从哪来，让 SDK 判 |
| 显式指定平台 | `queryMeituanCoupon` / `queryDouyinCoupon` / `queryKuaishouCoupon`<br>`verifyMeituanCoupon` / `verifyDouyinCoupon` / `verifyKuaishouCoupon`<br>`reverseMeituanCoupon` / `reverseDouyinCoupon` | 业务侧已经明确平台（例如抖音来客订单、美团预订） |

底层统一入口是 `queryCoupon(opPoiId, receiptCode, platform, type)` 与 `consumerCoupon(opPoiId, receiptCode, platform, type, verifyCount)`，`type=1` 查券、`type=2` 验券（不传默认 2）。

平台常量用 `SysConstants.Platform`：

```java
SysConstants.Platform.MEITUAN   // "meituan"
SysConstants.Platform.DOUYIN    // "douyin"
SysConstants.Platform.KUAISHOU  // "kuaishou"
```

> 注意：`platform` 传 `meituan` 同时覆盖美团与大众点评；但**点评的团购券不支持撤销**，退款类接口也只覆盖美团到店综合，见下。

## 三、几个必须按平台区分的细节

### 1. 门店绑定入参不同

| 平台 | 方法 | 需要什么 |
| --- | --- | --- |
| 美团到店综合 | `bindMeituanShop(AppBindMeituanShop.ddzhShop(账号Id, 账号名称, 美团门店Id, 抖音门店Id, 门店名称, 门店地址, 城市名称))` | 美团账号信息 + 门店信息 |
| 抖音 | `bindDouyinShop(dyAccountId, dyShopId)` | 抖音账号 ID + 抖音门店 ID |
| 快手 | `bindKuaishouShop(ksAccountId, ksMerchantId, ksPoiId)` | 快手账号 ID + 商家 ID + 门店 ID |

多平台同一家店，可以共用一个 `opPoiId`：抖音、快手的绑定方法都有带 `opPoiId` 的重载，不传会生成新的门店 ID。**推荐先绑美团拿到 `opPoiId`，再用这个 `opPoiId` 去绑抖音/快手**，一个门店一个内部 ID，后续查券验券不用再区分。

### 2. 撤销限制按平台不同

| 券来源 | 能否撤销 | 约束 |
| --- | --- | --- |
| 美团 · 到店综合 | ✅ | 只可撤销**当天核销**且**未超过 10 分钟**的券；不支持平台次卡与拼团 |
| 美团 · 到店餐饮 | ✅ | 需切换至新版授权后才可用 |
| 大众点评 | ❌ | 撤销接口只撤美团券，点评侧没有撤销入口 |
| 抖音 | ✅ | 验券超过 **1 小时**不可再撤销 |
| 快手 | 文档未提及 | 以接口实际返回为准，接入前用测试券验证 |

详细规则与换码问题见 [03 查券、验券与撤销](./03-query-verify-reverse.md)。

### 3. 抖音的翻页与游标

抖音的商品列表接口不是页码翻页，而是游标：首屏 `cursor` 传空或不传，之后把上一次返回的 `nextCursor` 传回去。

```java
Response<List<TuangouProductInfo>> page1 = biz.queryDouyinTuangouProduct(opPoiId, null);
Response<List<TuangouProductInfo>> page2 = biz.queryDouyinTuangouProduct(opPoiId, page1.getNextCursor());
```

## 四、能力边界（容易误以为支持的地方）

- **团购退款只有美团到店综合。** `refundValidMeituanCoupon` / `refundApply` / `refundInfo` / `refundAudit` 都是美团到店综合专用，抖音、快手不要指望走这条路退款。
- **批量撤销只有美团到店综合。** 抖音撤销只能单张调 `reverseDouyinCoupon`。
- **预订 API 目前只有美团到店综合。** 但 `platform` 参数已经预留，官方放开抖音、快手、餐饮后直接传参即可，SDK 不需要改代码：
  ```java
  // 显式传平台
  partnerBookingService.dealGroupRelateBooking(SysConstants.Platform.DOUYIN, opPoiId, params);
  // 也可以把 platform 放进透传 Map（显式参数优先级更高）
  ```
- **订单结算分两类。** 服务零售门店用 `partnerOrderService.receiptPaymentShares(orderId, 服务零售客户代码)`，官方建议**次日定时查询**；到店餐饮用 `partnerOrderService.orderExternalProfitDetail(opPoiId, receiptCode, dealId)`。
- **验券返回金额不是结算金额。** 它只能作为订单流水金额，最终结算以平台商家后台为准。

## 五、WebHook：15 类消息，三平台通用

`SysConstants.NotifyType` 里定义了 15 类回调事件，常见的有：

| 常量 | 事件 |
| --- | --- |
| `SHOP_SYNC` | 门店同步结果通知 |
| `SHOP_AUTH` | 门店授权结果通知 |
| `DDZHKH_AUTH` | 服务零售客户授权结果通知 |
| `VERIFY_STATUS_QUERY` | 核销状态查询 |
| `BOOKING_SYNC` | 预订结果同步 |
| `ORDER_REFUND_PUSH` | 订单退款信息推送 |
| `PACKAGE_ROOM_AUDIT` | 包型包间审核结果通知 |

整个应用共用一个回调地址，也可以按门店单独配：

```java
// 应用级
partnerAppConfigService.setNotifyUrl(SysConstants.NotifyType.SHOP_AUTH, "https://your-domain.com/notify");
// 门店级
partnerAppConfigService.setNotifyUrl(SysConstants.NotifyType.ORDER_REFUND_PUSH, "https://your-domain.com/notify", opPoiId);
```

回调地址必须是你自己的 HTTPS 地址；完整事件列表见 `SysConstants.NotifyType` 源码。

## 六、快速判断：你的场景能不能做

| 你的需求 | 能不能做 | 走什么 |
| --- | --- | --- |
| 美团 + 抖音 + 快手门店扫码核销 | ✅ | `easyQueryCoupon` + `easyVerifyCoupon` |
| 核错了要撤销（美团 10 分钟内 / 抖音 1 小时内） | ✅ | `reverseMeituanCoupon` / `reverseDouyinCoupon` |
| 核错的是大众点评券 | ❌ | 只能走退款或线下处理 |
| 要自动退款 | 仅美团到店综合 | `refundValidMeituanCoupon` → `refundApply` |
| 按手机号找顾客的团购券 | 仅美团到店综合 | `queryCouponByMobile` |
| 抖音/快手要退款 | ❌ | 当前不支持 |
| 自助台球/自习室的预订包间 | 仅美团到店综合 | `PartnerBookingService` 15 个接口 |

---

云飞API（团购核销接口）｜上海云飞网络科技工作室
