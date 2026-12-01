package com.yunfeiwork.tuangou.partner.bean;

import com.alibaba.fastjson.JSON;
import com.yunfeiwork.tuangou.partner.constant.SysConstants;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serializable;

/**
 * 团购退款审核参数
 *
 * @author <a href="https://gitee.com/yunfeiwork">yunfeiwork</a>
 */
@Data
@EqualsAndHashCode(callSuper = false)
public class TuangouRefundAuditParam implements Serializable {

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
     * 流水号
     */
    private String sequenceId;
    /**
     * 订单号
     */
    private String orderId;
    /**
     * 退款申请单ID
     */
    private String refundId;
    /**
     * 审核结果：1-同意 2-拒绝
     */
    private String auditResult;
    /**
     * 操作人id
     */
    private String operatorId;
    /**
     * 操作人名称
     */
    private String operatorName;
    /**
     * 操作人IP
     */
    private String operatorIp;
    /**
     * 操作人电话
     */
    private String operatorMobile;
    /**
     * 备注
     */
    private String operatorRemark;
    /**
     * 是否部分退：true=是；false=不是
     */
    private Boolean refundFeeType;
    /**
     * 退款金额
     */
    private Long refundAmount;

    public String toJson() {
        return JSON.toJSONString(this);
    }

    public TuangouRefundAuditParam() {
    }

    public TuangouRefundAuditParam(String opPoiId, String orderId, String refundId, String sequenceId,
                                   Boolean refundFeeType, Long refundAmount, String auditResult) {
        this.opPoiId = opPoiId;
        this.orderId = orderId;
        this.refundId = refundId;
        this.sequenceId = sequenceId;
        this.refundFeeType = refundFeeType;
        this.refundAmount = refundAmount;
        this.auditResult = auditResult;
        this.platform = SysConstants.Platform.MEITUAN;
    }

    public static TuangouRefundAuditParam meituanAudit(String opPoiId, String orderId, String refundId, String sequenceId,
                                                       Boolean refundFeeType, Long refundAmount, String auditResult) {
        return new TuangouRefundAuditParam(opPoiId, orderId, refundId, sequenceId, refundFeeType, refundAmount, auditResult);
    }

    public static TuangouRefundAuditParam meituanAgree(String opPoiId, String orderId, String refundId, String sequenceId,
                                                       Boolean refundFeeType, Long refundAmount) {
        return new TuangouRefundAuditParam(opPoiId, orderId, refundId, sequenceId, refundFeeType, refundAmount, SysConstants.RefundAuditResult.AGREE);
    }

    public static TuangouRefundAuditParam meituanReject(String opPoiId, String orderId, String refundId, String sequenceId,
                                                        Boolean refundFeeType, Long refundAmount) {
        return new TuangouRefundAuditParam(opPoiId, orderId, refundId, sequenceId, refundFeeType, refundAmount, SysConstants.RefundAuditResult.REJECT);
    }
}
