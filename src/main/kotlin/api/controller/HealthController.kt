package com.nginx_study.api.controller

import io.github.oshai.kotlinlogging.KotlinLogging
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RestController

private val log = KotlinLogging.logger {}

@RestController
class HealthController {

    @GetMapping("/")
    fun healthCheck(): String {
        log.info { "==== [요청 발생] 현재 컨트롤러가 실행되었습니다! ====" }

        return "Hello Nginx Word!!"
    }

}