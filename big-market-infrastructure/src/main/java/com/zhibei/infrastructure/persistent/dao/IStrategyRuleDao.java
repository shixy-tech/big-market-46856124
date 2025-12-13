package com.zhibei.infrastructure.persistent.dao;

import com.zhibei.infrastructure.persistent.po.StrategyRule;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * @Author: 时晓雨
 * @description 抽奖规则表Dao
 * @Time: 2025/12/13 15:14
 */

@Mapper
public interface IStrategyRuleDao {

    List<StrategyRule> queryStrategyRuleList();

}
