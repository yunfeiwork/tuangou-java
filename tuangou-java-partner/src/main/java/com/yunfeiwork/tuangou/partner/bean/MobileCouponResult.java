package com.yunfeiwork.tuangou.partner.bean;

import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serializable;
import java.util.List;

/**
 * 手机号查询可用团购券结果
 *
 * @author <a href="https://gitee.com/yunfeiwork">yunfeiwork</a>
 */
@Data
@EqualsAndHashCode(callSuper = false)
public class MobileCouponResult implements Serializable {

    private static final long serialVersionUID = 1L;
    /**
     * 套餐ID
     */
    private Long dealId;
    /**
     * 团购ID
     */
    private Long dealGroupId;
    /**
     * 可用团购券集合
     */
    private List<String> receiptCodes;
}
