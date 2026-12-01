package com.yunfeiwork.tuangou.partner.bean;

import com.alibaba.fastjson.JSON;
import com.yunfeiwork.tuangou.partner.constant.SysConstants;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serializable;

/**
 * 快手门店绑定信息
 *
 * @author <a href="https://gitee.com/yunfeiwork">yunfeiwork</a>
 */
@Data
@EqualsAndHashCode(callSuper = false)
public class AppBindKuaishouShop implements Serializable {

    private static final long serialVersionUID = 1L;
    /**
     * 云飞侧门店ID，多平台共用一个ID时可以传入；不传会生成新的opPoiId
     */
    private String opPoiId;
    /**
     * 快手账号ID
     */
    private String ksAccountId;
    /**
     * 快手商家ID
     */
    private String ksMerchantId;
    /**
     * 快手门店ID，与opPoiId一一对应：若传入的 ksPoiId 已存在，将直接返回原有opPoiId，不会重复创建
     */
    private String ksPoiId;
    /**
     * 业务类型：DDZH=到店综合，DDCY=到店餐饮
     */
    private String businessType;
    /**
     * 平台：kuaishou=快手
     */
    private String platform;

    public String toJson() {
        return JSON.toJSONString(this);
    }

    public AppBindKuaishouShop(String ksAccountId, String ksMerchantId, String ksPoiId, String businessType) {
        this.ksAccountId = ksAccountId;
        this.ksMerchantId = ksMerchantId;
        this.ksPoiId = ksPoiId;
        this.businessType = businessType;
        this.platform = SysConstants.Platform.KUAISHOU;
    }

    public AppBindKuaishouShop(String opPoiId, String ksAccountId, String ksMerchantId, String ksPoiId, String businessType) {
        this.opPoiId = opPoiId;
        this.ksAccountId = ksAccountId;
        this.ksMerchantId = ksMerchantId;
        this.ksPoiId = ksPoiId;
        this.businessType = businessType;
        this.platform = SysConstants.Platform.KUAISHOU;
    }
}
