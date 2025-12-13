package com.zhibei.infrastructure.persistent.dao;

import com.zhibei.infrastructure.persistent.po.Strategy;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * @Author: 时晓雨
 * @description 策略对接表Dao
 * @Time: 2025/12/13 15:10
 */

@Mapper
public interface IStrategyDao {

    List<Strategy> queryStrategyList();

}

