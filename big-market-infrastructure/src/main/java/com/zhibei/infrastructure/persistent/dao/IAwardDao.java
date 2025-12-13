package com.zhibei.infrastructure.persistent.dao;

import com.zhibei.infrastructure.persistent.po.Award;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * @Author: 时晓雨
 * @description 奖品对接表Dao
 * @Time: 2025/12/13 15:09
 */

@Mapper
public interface IAwardDao {

    List<Award> queryAwardList();

}

