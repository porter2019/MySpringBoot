package com.xxx.myspringboot.controller.common;

import cn.dev33.satoken.annotation.SaCheckLogin;
import com.xxx.myspringboot.common.ApiResult;
import com.xxx.myspringboot.service.common.IMQTTService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.constraints.NotBlank;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.ObjectProvider;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * MQTT 控制器
 */
@SaCheckLogin
@RestController
@RequestMapping("/mqtt")
@Tag(name = "MQTT")
@RequiredArgsConstructor
public class MQTTController {

    private final ObjectProvider<IMQTTService> mqttServiceProvider;
//    @Autowired(required = false) //使用这种方式要注释掉@RequiredArgsConstructor
//    private IMQTTService mqttService;

    @GetMapping("/publish")
    @Operation(summary = "发布消息")
    public ApiResult publish(@RequestParam @NotBlank String topic, @RequestParam @NotBlank String payload) {
        var mqttService = mqttServiceProvider.getIfAvailable();
        if (mqttService == null) {
            return ApiResult.error("MQTT服务未启用");
        }
//        if (mqttService == null) {
//            return ApiResult.error("MQTT服务未启用");
//        }
        var result = mqttService.publish(topic, payload);
        return ApiResult.success("发送结果:" + result);
    }
}
