# tuangou-java 文档

> 云飞API（团购核销接口）官方 Java SDK 的接入文档。仓库根目录的 [README](../README.md) 是安装与全量调用示例，这里按主题拆开讲。

## 目录

| 文档 | 讲什么 | 适合谁 |
| --- | --- | --- |
| [01 快速开始](./01-quickstart.md) | 引依赖、初始化、第一次查券验券、返回结构怎么读 | 第一次接 SDK 的人 |
| [02 平台支持矩阵](./02-platform-matrix.md) | 美团 / 大众点评 / 抖音 / 快手各支持哪些能力、撤销与退款限制 | 做方案评估、排期的人 |
| [03 查券、验券与撤销](./03-query-verify-reverse.md) | `type` / `verifyCount` / `platform` 的语义、`orderId` 与金额口径、撤销时限 | 写核销链路的开发 |
| [04 错误码、重试与排查](./04-errors-and-retry.md) | 业务码含义、SDK 的重试策略、用 `tid` 定位问题 | 联调与线上排障 |

## 三句话版本

- **查券和验券是同一个接口**：`type=1` 查券（只读），`type=2` 验券（写入，不传默认 2）；一次核多张用 `verifyCount` 显式传张数。
- **看 `code` 不看 HTTP 状态**：`200` 成功、`204` 已核销过（不是失败）、`555` 失败、`11004` token 失效；`tid` 是排查凭据。
- **超时先查状态，再决定重试**：SDK 只对 `555` 退避重试，写操作的幂等要自己兜。

## 外部链接

- 官网：<https://yunfeiapi.com>
- 接口文档：<https://doc.yunfeiapi.com>
- 常见响应码表：<https://doc.yunfeiapi.com/9375531m0>
- 查券和验券接口：<https://doc.yunfeiapi.com/8949219m0>
- Gitee 镜像与 Wiki：<https://gitee.com/yunfeiwork/tuangou-java>

## 版本

文档最后核对：2026-12-19，对应 SDK `1.1.0-beta`。接口契约如有调整，以官方接口文档为准。

---

云飞API（团购核销接口）｜上海云飞网络科技工作室
