package com.nginx_study

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication

@SpringBootApplication
class NginxStudyApplication

fun main(args: Array<String>) {
    runApplication<NginxStudyApplication>(*args)
}