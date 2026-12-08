package org.example.learn.spring.boot.bes.helllo;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.notNullValue;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

/**
 * Spring Boot Actuator 端点测试
 */
@SpringBootTest
@AutoConfigureMockMvc
class ActuatorEndpointTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    @DisplayName("测试 /actuator 端点 - 获取所有可用端点")
    void testActuatorRootEndpoint() throws Exception {
        mockMvc.perform(get("/actuator"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$._links").exists());
    }

    @Test
    @DisplayName("测试 /actuator/health 端点 - 健康检查")
    void testHealthEndpoint() throws Exception {
        mockMvc.perform(get("/actuator/health"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value("UP"))
                .andExpect(jsonPath("$.components").exists());
    }

    @Test
    @DisplayName("测试 /actuator/info 端点 - 应用信息")
    void testInfoEndpoint() throws Exception {
        mockMvc.perform(get("/actuator/info"))
                .andExpect(status().isOk());
    }

    @Test
    @DisplayName("测试 /actuator/beans 端点 - Bean 列表")
    void testBeansEndpoint() throws Exception {
        mockMvc.perform(get("/actuator/beans"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.contexts").exists());
    }

    @Test
    @DisplayName("测试 /actuator/env 端点 - 环境变量")
    void testEnvEndpoint() throws Exception {
        mockMvc.perform(get("/actuator/env"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.propertySources").exists());
    }

    @Test
    @DisplayName("测试 /actuator/heapdump 端点 - 堆转储")
    void testHeapdumpEndpoint() throws Exception {
        mockMvc.perform(get("/actuator/heapdump"))
                .andExpect(status().isOk());
    }

    @Test
    @DisplayName("测试 /actuator/threaddump 端点 - 线程转储")
    void testThreaddumpEndpoint() throws Exception {
        mockMvc.perform(get("/actuator/threaddump"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.threads").isArray());
    }

    @Test
    @DisplayName("测试 /actuator/mappings 端点 - 请求映射")
    void testMappingsEndpoint() throws Exception {
        mockMvc.perform(get("/actuator/mappings"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.contexts").exists());
    }

    @Test
    @DisplayName("测试 /actuator/metrics 端点 - 指标列表")
    void testMetricsEndpoint() throws Exception {
        mockMvc.perform(get("/actuator/metrics"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.names").isArray());
    }

    @Test
    @DisplayName("测试 /actuator/metrics/jvm.memory.used - JVM 内存使用")
    void testJvmMemoryMetric() throws Exception {
        mockMvc.perform(get("/actuator/metrics/jvm.memory.used"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("jvm.memory.used"))
                .andExpect(jsonPath("$.measurements").isArray());
    }

    @Test
    @DisplayName("测试 /actuator/loggers 端点 - 日志配置")
    void testLoggersEndpoint() throws Exception {
        mockMvc.perform(get("/actuator/loggers"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.loggers").exists());
    }

    @Test
    @DisplayName("测试 /actuator/configprops 端点 - 配置属性")
    void testConfigPropsEndpoint() throws Exception {
        mockMvc.perform(get("/actuator/configprops"))
                .andExpect(status().isOk());
    }
}
