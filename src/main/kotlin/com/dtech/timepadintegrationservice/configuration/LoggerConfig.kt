package com.dtech.timepadintegrationservice.configuration

import org.slf4j.Logger
import org.slf4j.LoggerFactory
import org.springframework.beans.factory.InjectionPoint
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.context.annotation.Scope

@Configuration
class LoggerConfig {

    @Bean
    @Scope("prototype")
    fun logger(injectionPoint: InjectionPoint): Logger {
        val targetClass = injectionPoint.methodParameter?.containingClass
            ?: injectionPoint.field?.declaringClass
            ?: throw IllegalStateException("Cannot determine class for logger")
        return LoggerFactory.getLogger(targetClass)
    }
}
