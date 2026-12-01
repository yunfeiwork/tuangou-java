package com.yunfeiwork.tuangou.partner.bean;

import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serializable;

/**
 * 团购退款审核结果
 *
 * @author <a href="https://gitee.com/yunfeiwork">yunfeiwork</a>
 */
@Data
@EqualsAndHashCode(callSuper = false)
public class TuangouRefundAuditResult implements Serializable {

    private static final long serialVersionUID = 1L;
    /**
     * 商家结算款退还金额（单位：分，仅部分退场景返回）
     */
    private Long settleRefundAmount;
}
