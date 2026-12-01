package com.yunfeiwork.tuangou.partner.bean;

import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serializable;
import java.util.List;

/**
 * 一品多态门店信息查询结果
 *
 * @author <a href="https://gitee.com/yunfeiwork">yunfeiwork</a>
 */
@Data
@EqualsAndHashCode(callSuper = false)
public class BookingDealGroupShopResult implements Serializable {

    private static final long serialVersionUID = 1L;
    /**
     * 门店是否一品多态：1-已升级，2-未升级
     */
    private Integer isDealGroupBookShop;
    /**
     * 门店下升级一品多态的团购ID列表
     */
    private List<String> dealGroupIds;
}
