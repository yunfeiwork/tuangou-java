package com.yunfeiwork.tuangou.partner.bean;

import com.alibaba.fastjson.JSON;
import com.yunfeiwork.tuangou.partner.constant.SysConstants;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serializable;
import java.util.List;

/**
 * 团购退款申请参数
 *
 * @author <a href="https://gitee.com/yunfeiwork">yunfeiwork</a>
 */
@Data
@EqualsAndHashCode(callSuper = false)
public class TuangouRefundApplyParam implements Serializable {

    private static final long serialVersionUID = 1L;
    /**
     * 团购平台：meituan=美团（大众点评）
     */
    private String platform;
    /**
     * 云飞侧门店ID
     */
    private String opPoiId;
    /**
     * 券码列表（券码列表和订单号其中一个必填）
     */
    private List<String> receiptCodes;
    /**
     * 退款原因
     */
    private String refundReason;
    /**
     * 订单号（订单号和券码列表其中一个必填）
     */
    private String orderId;
    /**
     * 流水号
     */
    private String sequenceId;
    /**
     * 券ID
     */
    private String receiptList;
    /**
     * 操作人id（长度限制为1到32）
     */
    private String operatorId;
    /**
     * 是否部分退：true=是、false=否
     */
    private Boolean refundFeeType;
    /**
     * 退款金额
     */
    private Long refundAmount;

    public String toJson() {
        return JSON.toJSONString(this);
    }

    public TuangouRefundApplyParam() {
    }

    public TuangouRefundApplyParam(String opPoiId, List<String> receiptCodes) {
        this.opPoiId = opPoiId;
        this.receiptCodes = receiptCodes;
        this.platform = SysConstants.Platform.MEITUAN;
    }

    public static TuangouRefundApplyParam meituanRefund(String opPoiId, List<String> receiptCodes) {
        return new TuangouRefundApplyParam(opPoiId, receiptCodes);
    }
}
