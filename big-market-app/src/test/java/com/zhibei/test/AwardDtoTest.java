package com.zhibei.test;

import com.zhibei.infrastructure.persistent.dao.IAwardDao;
import com.zhibei.infrastructure.persistent.po.Award;
import lombok.extern.slf4j.Slf4j;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

import javax.annotation.Resource;
import java.util.List;

/**
 * @Author: 时晓雨
 * @description
 * @Time: 2025/12/13 16:45
 */

@Slf4j
@RunWith(SpringRunner.class)
@SpringBootTest
public class AwardDtoTest {

    @Resource
    private IAwardDao awardDao;

    @Test
    public void test_queryAwardList() {
        List<Award> awards = awardDao.queryAwardList();
        System.out.println("测试结果: " + awards);
    }



}

