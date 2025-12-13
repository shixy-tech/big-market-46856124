package com.zhibei.infrastructure.persistent.dao;

import com.zhibei.infrastructure.persistent.po.StrategyAward;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * @Author: 时晓雨
 * @description 策略奖品对接表Dao
 * @Time: 2025/12/13 15:11
 */

@Mapper
public interface IStrategyAwardDao {

    List<StrategyAward> queryStrategyAwardList();

}

