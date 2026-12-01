package com.yunfeiwork.tuangou.partner.bean;

import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serializable;
import java.util.List;

/**
 * 已授权美团服务零售客户查询结果
 *
 * @author <a href="https://gitee.com/yunfeiwork">yunfeiwork</a>
 */
@Data
@EqualsAndHashCode(callSuper = false)
public class MeituanAuthorizeClientResult implements Serializable {

    private static final long serialVersionUID = 1L;
    /**
     * 已授权客户集合，返回空表示没有
     */
    private List<AuthorizeClient> results;

    /**
     * 已授权客户
     */
    @Data
    @EqualsAndHashCode(callSuper = false)
    public static class AuthorizeClient {
        /**
         * 客户代码，授权成功后美团返回，不同的授权客户，客户代码都不一样
         */
        private String opBizCode;
        /**
         * 客户名称，授权成功后美团返回
         */
        private String opBizName;
        /**
         * 授权权限集合
         */
        private List<Scope> scopes;
        /**
         * 过期时间（单位：秒）
         */
        private Integer expiresIn;
        /**
         * 过期时间，格式：yyyy-MM-dd HH:mm:ss
         */
        private String expiresTime;
        /**
         * 授权状态：0=未授权 1=已授权 2=授权失败 3=授权已过期
         */
        private Integer status;
        /**
         * 是否自动续期
         */
        private Boolean autoRenew;

        /**
         * 授权权限
         */
        @Data
        @EqualsAndHashCode(callSuper = false)
        public static class Scope {
            private String scope;
            private String name;
        }
    }
}
