package com.yunfeiwork.tuangou.partner.bean;

import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serializable;
import java.util.List;

/**
 * 包型包间查询结果
 *
 * @author <a href="https://gitee.com/yunfeiwork">yunfeiwork</a>
 */
@Data
@EqualsAndHashCode(callSuper = false)
public class BookingRoomQueryResult implements Serializable {

    private static final long serialVersionUID = 1L;
    /**
     * 包型包间列表
     */
    private List<RoomType> result;

    /**
     * 包型信息
     */
    @Data
    @EqualsAndHashCode(callSuper = false)
    public static class RoomType implements Serializable {

        private static final long serialVersionUID = 1L;
        /**
         * 美团包型ID
         */
        private Long roomTypeId;
        /**
         * 三方包型ID
         */
        private String roomTypeCode;
        /**
         * 三方包间ID列表
         */
        private List<Long> roomList;
    }
}
