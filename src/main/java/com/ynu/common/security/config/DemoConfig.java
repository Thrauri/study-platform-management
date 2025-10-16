package com.ynu.common.security.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Configuration;

import java.util.List;

/**
 * 该类的作用就是从配置文件中读取配置信息
 */
@Configuration
@EnableConfigurationProperties(DemoConfig.Security.class)
public class DemoConfig {
    @ConfigurationProperties(prefix = "demo.security")
    public static class Security {
        private List<String> permitAllPath;

        public List<String> getPermitAllPath() {
            return permitAllPath;
        }

        public void setPermitAllPath(List<String> permitAllPath) {
            this.permitAllPath = permitAllPath;
        }
    }
}
