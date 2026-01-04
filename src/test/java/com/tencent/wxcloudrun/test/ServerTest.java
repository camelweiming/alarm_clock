package com.tencent.wxcloudrun.test;

import com.tencent.wxcloudrun.WxCloudRunApplication;
import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * @author weiming
 * @date 2026/1/4
 */
@SpringBootApplication
@MapperScan(basePackages = {"com.tencent.wxcloudrun.dao"})
public class ServerTest {
    public static void main(String[] args) {
        SpringApplication app = new SpringApplication(WxCloudRunApplication.class);
        app.setAdditionalProfiles("test");
        app.run(args);

    }
}
