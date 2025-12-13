package com.zhibei.infrastructure.persistent.po;

import lombok.Data;
import java.util.Date;


/**
 * @Author: 时晓雨
 * @description 抽奖策略表
 * @Time: 2025/12/13 11:24
 */

@Data
public class Strategy {


    //自增ID
    private Long id;

    //抽奖策略ID
    private Long strategyId;

    //抽奖策略描述
    private String strategyDesc;

    //创建时间
    private Date createTime;

    //更新时间
    private Date updateTime;

}

