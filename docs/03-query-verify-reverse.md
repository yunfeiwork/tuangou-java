# 查券、验券与撤销：参数语义、返回结构、平台限制

> 这是 SDK 最核心、也最容易用错的一条链路。三个动作：**查券（只读）→ 验券（写入）→ 撤销（反向写入）**。用错的地方几乎都不在“调不通”，而在“返回的到底是什么”。
>
> 文档最后核对：2026-12-19。字段与规则来自云飞API「查券和验券」「撤销验券」「批量撤销验券」三份接口文档，规则可能调整，以官方文档为准。

## 一、查券和验券是同一个接口

底层只有一个接口，靠 `type` 区分：

| `type` | 含义 | 是否改变券状态 |
| --- | --- | --- |
| `1` | 验券前准备（查券） | 只读，不改变 |
| `2` | 确认验券（核销券） | 写入，核销即生效 |
| 不传 | 默认 `2`，直接走确认验券 | 写入 |

请求参数（SDK 已封装，直调 HTTP 时的对应关系）：

| 参数 | 类型 | 必填 | 说明 |
| --- | --- | --- | --- |
| `receiptCode` | string | 是 | 团购券码，必须未验证；支持数字券码、抖音券码短链 |
| `opPoiId` | string | 是 | 门店 ID（SDK 里是绑定门店后返回的那个） |
| `platform` | string | 否 | `meituan`=美团（大众点评）、`douyin`=抖音、`kuaishou`=快手；不传默认 `meituan` |
| `type` | string | 否 | `1`=查券，`2`=确认验券；不传默认 `2` |
| `verifyCount` | int | 条件必填 | `type=1` 不传；`type=2` 必传，**不传默认取查券返回的总数** |
| `appShopAccount` | string | 否 | 验券人登录账号，仅记录，不参与校验 |
| `appShopAccountName` | string | 否 | 验券人登录用户名，仅记录，不参与校验 |

对应的 SDK 方法：

```java
// 查券
Response<CouponInfoResult> q = biz.easyQueryCoupon(opPoiId, receiptCode);      // 自动识别平台
Response<CouponInfoResult> q2 = biz.queryMeituanCoupon(opPoiId, receiptCode);  // 显式美团

// 验券（verifyCount 显式传张数；可带验券人信息）
Response<CouponInfoResult> v = biz.easyVerifyCoupon(opPoiId, receiptCode, 1);
Response<CouponInfoResult> v2 = biz.easyVerifyCoupon(opPoiId, receiptCode, 1, "登录账号", "登录用户名");

// 通用入口
Response<CouponInfoResult> r = biz.consumerCoupon(opPoiId, receiptCode, "meituan", "2", 1);
```

## 二、返回结构：看哪几个字段

成功（`code=200`）的 `data` 是 `CouponInfoResult`。按「一次核几张」分成两类读法：

**单张 / 汇总字段**

| 字段 | 说明 |
| --- | --- |
| `receiptCode` | 券码 |
| `dealTitle` | 商品名称 |
| `dealId` / `dealGroupId` / `skuId` / `thirdSkuId` | 套餐 ID / 团购 ID / 抖音商品 ID / 商家系统商品 ID |
| `verifyCount` | `type=1` 时是**可验证张数**；`type=2` 时是**已验证张数** |
| `receiptEndDate` | 券过期时间（毫秒时间戳） |
| `receiptChannel` | 券码渠道（如买单 = 1004） |
| `payAmount` | C 端顾客实付金额（单位：分） |
| `orderId` | 订单号（见下方注意事项） |
| `mobile` | 掩码手机号，**仅美团服务零售类门店返回** |
| `platformAmount` / `merchantAmount` | 平台分摊 / 商户分摊补贴金额（美团返回） |
| `verifiedReceiptCodes` | 一次核多张时返回，已核销的券码列表 |
| `originCode` | 抖音原始数字券码，**只在抖音扫码短链核销成功时返回**，查券时不返回 |
| `result` | 逐张结果数组（见下） |

**`result` 数组（一次多张时逐张看）**

每张含 `receiptCode`、`dealId`、`dealGroupId`、`dealTitle`、`dealMarketPrice`（原价）、`dealPrice`（售价）、`orderId`、`paymentDetail`（支付明细：`amount` / `amountType` / `paymentDetailId`）、`productItemId`、`tgTimesCardFlag`。

**关于 `orderId` 的两条注意**

1. 新版授权后，美团**服务零售（到店综合）**类在**查券时不返回** `orderId`，只有验券成功后才返回；
2. 美团**到店餐饮**切换为新版接口后不再返回 `orderId`，需要时在核销完成后调用「查询团购订单结算扩展明细」——SDK 里是 `partnerOrderService.orderExternalProfitDetail(...)`。

所以：**不要在查券阶段就依赖 `orderId` 做业务判断**，它可能根本不存在。

**关于金额**

验券返回的金额（`payAmount`、`dealPrice`、`platformAmount` 等）只能作为订单流水金额，**不是平台最终结算给商家的入账金额**。最终结算金额以平台商家后台为准（美团经营宝、抖音来客、快手商家平台）。

## 三、`code=204`：券已经被验证过了

券码已被核销时，接口返回业务码 `204`，`msg` 形如：

```
此券码已被验证，验证时间：2025-09-08 15:47:55，验证商户：XXX门店
```

要点：

- 这是**已经成功过**，不是失败。程序里应单独归类，不要丢进「失败」分支引导用户重试；
- `msg` 里有验证时间和验证商户，**排查时很有用**（时间是不是刚刚、商户是不是本店）；
- 不要解析 `msg` 文案做业务判断——文案不受承诺，判断仍以你自己的幂等记录为准。

## 四、一次核多张

```java
Response<CouponInfoResult> v = biz.easyVerifyCoupon(opPoiId, receiptCode, 3);
```

- 张数由 `verifyCount` 显式决定；
- 成功响应的 `verifiedReceiptCodes` 会列出这次核掉的券码；
- 逐张的明细在 `data.result[]` 里；
- 次卡（平台次卡）与拼团场景：`result` 里**不会返回** `dealId` / `dealGroupId`，业务上不要假设这两个字段一定有。

## 五、撤销：三个平台三种规则

```java
biz.easyReverseCoupon(opPoiId, receiptCode);                      // 自动识别平台
biz.reverseMeituanCoupon(opPoiId, receiptCode);                   // 美团（可指定 dealId）
biz.reverseMeituanCoupon(opPoiId, receiptCode, dealId);
biz.reverseDouyinCoupon(opPoiId, receiptCode);                    // 抖音
```

| 券来源 | 能否撤销 | 约束 |
| --- | --- | --- |
| 美团 · 到店综合 | ✅ | 只可撤销**当天核销**且**未超过 10 分钟**的团购券；**不支持平台次卡与拼团** |
| 美团 · 到店餐饮 | ✅ | 需切换至新版授权后才可用 |
| 大众点评 | ❌ | 撤销接口只能撤销美团券，点评侧没有撤销入口 |
| 抖音 | ✅ | 验券超过 **1 小时**不可再撤销 |
| 快手 | 文档未提及 | 以接口实际返回为准 |

**「当天」和「10 分钟」是 AND 关系。** 23:55 核销、00:05 发现核错，业务上才过 10 分钟，但已经跨天——撤不了。如果你的系统要提示店员“还能不能撤”，这两个条件要同时算。

**撤销会改变券码。** 美团撤销成功后原券码作废，新券码由平台另行通知用户。库里还留着旧码，拿它去查只会得到「券码不存在」。

**批量撤销只有美团到店综合。**

```java
Response<BatchReverseConsumeResult> r = biz.batchReverseMeituanCoupon(opPoiId, receiptCodeList, orderId);
```

`orderId` 是验券接口返回的订单号；批量撤销暂不支持抖音。

**撤销请求失败了怎么办。** 先分清是「券状态不允许撤销」（终态，重试多少次都失败，别重试）还是「临时错误/超时」（请求可能已到达，先查券状态再决定）。撤销同样建议带幂等记录。

## 六、超时与重试：先查状态，再决定

核销是写操作，超时不代表失败——请求可能已经在平台生效，只是响应没回来。

```text
超时
 ├─ 先调用查券（type=1）看券状态
 ├─ 已核销 → 按成功处理，补记本地流水，不再重发
 ├─ 未核销 → 可以重试，仍带同一幂等键
 └─ 查询也超时 → 进入「待确认」队列，定时再查，不要凭猜测下结论
```

SDK 层面：对业务码 `555`（系统繁忙）有退避重试，默认最多 5 次、首次等待 1 秒、之后翻倍（`PartnerConfig` 的 `maxRetryTimes` / `retrySleepMillis` 可调）；对 token 失效 `11004` 会刷新 token 后重试一次；其它错误不重试。详见 [04 错误码、重试与排查](./04-errors-and-retry.md)。

**注意**：SDK 的重试是「同一请求再发一次」，它**不会**替你判断「上一次到底成没成」。写操作（验券、撤销、退款）的幂等仍要在你的业务侧做。

## 七、自检清单

- [ ] `verifyCount` 每次显式传，没依赖默认值
- [ ] 用了显式方法（`verifyDouyinCoupon` 之类），平台没传错
- [ ] `code=204` 单独归类为「已核销」，不引导重试
- [ ] 不在查券阶段依赖 `orderId`
- [ ] 不把 `mobile` 当作三平台通用字段
- [ ] 撤销提示里同时算了「当天」和「10 分钟」
- [ ] 知道撤销后美团会换码，旧码不再查
- [ ] 知道点评券不可撤销、次卡与拼团不可撤销
- [ ] 超时的第一动作是查券，不是重发
- [ ] 金额只当流水，不当结算

## 八、参考

- 查券和验券（参数、响应字段、204 示例）：<https://doc.yunfeiapi.com/8949219m0>
- 撤销验券：<https://doc.yunfeiapi.com/498248711e0>
- 批量撤销验券：<https://doc.yunfeiapi.com/520799188e0>
- 常见响应码表：<https://doc.yunfeiapi.com/9375531m0>

---

云飞API（团购核销接口）｜上海云飞网络科技工作室
