package com.example.webflux.autoconfigure;

import com.example.webflux.entity.C;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

import javax.annotation.PostConstruct;


//@DependsOn("c")
@Slf4j
@Component
public class ConditionTest {

    @Autowired(required = false)
    @Qualifier("c")
    private C c;

    @Autowired(required = false)
    private String bootAuto;

    @PostConstruct
    public void postConstruct() {
        log.info("自动注入C的结果：{}", c != null);
        log.info("自动注入bootAuto的结果：{}", bootAuto != null);
    }
}
