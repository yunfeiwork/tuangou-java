package com.yunfeiwork.tuangou.partner.bean;

import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serializable;
import java.util.List;

/**
 * 批量撤销验券结果
 *
 * @author <a href="https://gitee.com/yunfeiwork">yunfeiwork</a>
 */
@Data
@EqualsAndHashCode(callSuper = false)
public class BatchReverseConsumeResult implements Serializable {

    private static final long serialVersionUID = 1L;
    /**
     * 被撤销的券码列表
     */
    private List<String> receiptCodeList;
}
