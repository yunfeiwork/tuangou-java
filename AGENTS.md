# AGENTS.md

本文件面向 AI 编码工具（GitHub Copilot / Cursor / Claude Code / Windsurf 等）。本仓库是「云飞 tuangou-java」：封装云飞API开放平台 32 个开放接口的 Java SDK，覆盖美团（含大众点评）/ 抖音 / 快手 的团购券码核销、验券、退款、预订、门店绑定与 WebHook 回调。

## 技术栈

- JDK 8（maven.compiler.source/target 均为 1.8），Maven 多模块
- Lombok 1.18.30（`@Data` / `@RequiredArgsConstructor`，IDE 需开启注解处理）
- fastjson 1.2.83（`JSONObject` / `TypeReference`，null 字段默认不序列化）
- 测试：JUnit 3.8.1；HTTP：Apache HttpClient 4.5.13 与 httpclient5
- 无 Spring 强依赖；Redis 能力可选（spring-data-redis / jedis / redisson）

## 构建与验证

```bash
# 要求 JDK 8 与 Maven 3.x
JAVA_HOME=/path/to/jdk8 mvn -q -DskipTests clean compile

# 本机（macOS + IDEA 内置 Maven，已验证可用）
JAVA_HOME=/Users/echo/Library/Java/JavaVirtualMachines/corretto-1.8.0_482/Contents/Home \
"/Applications/IntelliJ IDEA.app/Contents/plugins/maven/lib/maven3/bin/mvn" -q -DskipTests clean compile
```

修改代码后以 `clean compile` 通过为完成标准。新增 / 修改服务接口时，必须核对接口声明数与实现类 public 方法数一一对应。

## 模块结构

- `tuangou-java-common`：通用能力（`Response`、异常体系、Redis ops、分布式锁、HTTP executor）
- `tuangou-java-partner`：API 实现
  - `api/`：服务接口（`PartnerService` 总入口 + 4 个业务 Service）
  - `api/impl/`：实现类（`BasePartnerServiceImpl` 以 final 字段持有子服务实例）
  - `bean/`：请求参数与返回模型
  - `config/`：`PartnerConfig` 实现（`PartnerDefaultConfigImpl` 内存 token、`PartnerRedisConfigImpl` Redis token）
  - `constant/`：`ApiUrlConstants`（URL 常量）、`SysConstants`（平台 / 回调事件 / 审核结果常量）

## 新增接口的既定模式（必须遵循）

1. **归属**：订单 → `PartnerOrderService`；WebHook / 应用配置 → `PartnerAppConfigService`；预订 → `PartnerBookingService`；其余（门店 / 验券 / 商品 / 退款 / 余额）→ `PartnerBizService`
2. **平台参数化接口提供 4 种调用形态**：便捷 `xxx(opPoiId, ...)`（platform 默认 meituan）、平台显式 `xxx(platform, opPoiId, ...)`、透传 `xxx(opPoiId, params)`、平台显式透传 `xxx(platform, opPoiId, params)`。便捷方法委托平台版传 null，参数校验逻辑只写在平台版，保持单一来源
3. **URL 常量**加入 `ApiUrlConstants`，格式 `"%s/wspace-openapi/partner/..."`；经各实现类私有 `getUrl()` 格式化，host 优先取 `partnerConfig.getApiHostUrl()`，否则用 `API_HOST`
4. **参数校验失败返回 `Response.fail("...")`**，不要抛异常；`opPoiId` 等必填项必须校验
5. **平台差异不做字段映射**：不做平台白名单拦截，平台放开后直接透传 `platform` 即可，不按平台拆 Service、不引入适配器抽象
6. **返回 bean** 放 `bean/` 包：`@Data` + `@EqualsAndHashCode(callSuper = false)` + `implements Serializable` + `serialVersionUID`
7. 注释与 Javadoc 用中文，`@param` 标注每个参数的业务含义（含单位、取值范围）

## 禁止事项

- 不要修改 pom 版本号，不要在无明确需求时新增依赖
- 不要删除「已下线接口」相关注释（`ApiUrlConstants` 尾部、README 的已下线表格）
- 不要用未加 `platform` 空值兜底的写法构造请求体（预订模块统一 `post()` 已处理）

## 发布到 Maven 仓库

发布目标有三处：云效生产仓库、云效客户仓库、Maven Central。settings 统一用 `~/.m2/settings_prod_release.xml`（`servers` 已配好 `2625845-release-H7dL4y`、`tuangou-java`、`central` 三个条目）。

| 仓库 | URL | 用途 |
|---|---|---|
| 生产仓库 `2625845-release-H7dL4y` | `packages.aliyun.com/692c1367ccf3499544d9cf5a/maven/2625845-release-h7dl4y` | 团队生产发版 |
| 客户仓库 `tuangou-java` | `packages.aliyun.com/692c1367ccf3499544d9cf5a/maven/tuangou-java` | 客户拉包（README 的 `static/settings_yunfei.xml` 指向此仓库，凭证只读） |
| Maven Central | `central.sonatype.com`（namespace `com.yunfeiwork`） | 开源分发 |

云效发布**不能直接 `mvn deploy`**（会被 `central-publishing-maven-plugin` 接管上传 Central，`-Dcentral.publishing.skip=true` 无效），统一用 `package deploy:deploy` 直调 goal：

```bash
# 发布到生产仓库（settings 的 rdc profile 默认目标）
mvn clean package deploy:deploy -DskipTests -Dmaven.deploy.skip=false -s ~/.m2/settings_prod_release.xml

# 发布到客户仓库（覆盖部署目标为 tuangou-java 仓库）
mvn clean package deploy:deploy -rf :tuangou-java-common -DskipTests -Dmaven.deploy.skip=false \
  -s ~/.m2/settings_prod_release.xml \
  "-DaltReleaseDeploymentRepository=tuangou-java::default::https://packages.aliyun.com/692c1367ccf3499544d9cf5a/maven/tuangou-java"

# 发布到 Maven Central（需 GPG 签名，会交互输入密钥口令，autoPublish=false 后到 Portal 点 Publish）
mvn clean deploy -P release -DskipTests -s ~/.m2/settings_prod_release.xml
```

注意：

- 云效 release 仓库**不可覆盖**：同一版本重复发布报 409，首次发布新版本不要加 `-rf`；若 root pom 已上传成功（或需断点续传），再用 `-rf :tuangou-java-common` 跳过已传模块
- 客户仓库发布用生产账号（`settings_prod_release.xml` 中 `tuangou-java` server 条目）；`settings_yunfei.xml` 里的是客户只读凭证，上传会 403
- Central 发布前先 `-DskipTests` 打包验证；`1.1.0-beta` 等已发布版本不可重发，只能发新版本号

## 在业务项目中引用本 SDK

坐标（已发布 Maven Central，可直接引用；国内加速 / 内网环境可用云效制品库，`settings.xml` 配置见 README 的 `static/settings_yunfei.xml`）：

```xml
<dependency>
    <groupId>com.yunfeiwork</groupId>
    <artifactId>tuangou-java-partner</artifactId>
    <version>1.1.0-beta</version>
</dependency>
```

最小初始化：

```java
PartnerServiceImpl partnerService = new PartnerServiceImpl();
PartnerDefaultConfigImpl config = new PartnerDefaultConfigImpl();
config.setAppId("你的appId");
config.setAppSecret("你的appSecret");
partnerService.addConfig(config.getAppId(), config);

PartnerBizService biz = partnerService.getPartnerBizService();
Response<CouponInfoResult> resp = biz.easyQueryCoupon("绑定门店成功后返回的opPoiId", "券码");
if (resp.getCode() == 200) {
    // 成功；resp.getData() 为业务数据
}
```

使用要点：

- 生产环境用 `PartnerRedisConfigImpl` + `RedisTemplateRedisOps` / `RedissonRedisOps` 管理 token，多实例安全
- 单机可用 `PartnerDefaultConfigImpl`（纯内存）
- 查券免费、验券成功才扣费；响应中的 `tid` 是联系技术支持排查的必备字段
- 完整接口契约以官方文档为准：<https://doc.yunfeiapi.com>（在线入口 <https://wspace.yunfeiwork.com/apihub/index.html?channelCode=javasdk>）
