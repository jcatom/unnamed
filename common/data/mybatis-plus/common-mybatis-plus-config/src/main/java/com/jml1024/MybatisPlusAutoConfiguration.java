package com.jml1024;

import com.baomidou.mybatisplus.core.handlers.MetaObjectHandler;
import com.jml1024.config.MyBatisPlusConfig;
import com.jml1024.handler.CustomMetaObjectHandler;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Import;

@Import(MyBatisPlusConfig.class)
@EnableConfigurationProperties(MybatisPlusProperties.class)
public class MybatisPlusAutoConfiguration {

    @Bean
    public MetaObjectHandler metaObjectHandler() {
        return new CustomMetaObjectHandler();
    }
}
