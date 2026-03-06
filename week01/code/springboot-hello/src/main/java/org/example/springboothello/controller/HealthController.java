package org.example.springboothello.controller;

import org.example.springboothello.vo.HealthVO;
import org.example.springboothello.vo.ResultVO;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class HealthController {

    // 从配置文件读取应用名称和版本
    @Value("${app.name}")
    private String appName;
    @Value("${app.version}")
    private String appVersion;

    @GetMapping("/health")
    public ResultVO<HealthVO> healthCheck() {
        // 构建健康检查数据
        HealthVO healthVO = new HealthVO(appName, appVersion);
        return ResultVO.success(healthVO);
    }
}