package com.xxx.myspringboot.service.common;

/**
 * MQTT 服务接口
 */
public interface IMQTTService {

    /**
     * 发送消息到MQTT
     *
     * @param topic   主题
     * @param payload 消息体
     */
    Boolean publish(String topic, String payload);
}
