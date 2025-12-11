package com.example.maxdemo.routes

import org.slf4j.LoggerFactory
import org.springframework.stereotype.Component
import ru.forafox.maxstarter.core.MaxUpdate
import ru.forafox.maxstarter.routing.MaxCallbackRoute
import ru.forafox.maxstarter.routing.MaxCommandRoute
import ru.forafox.maxstarter.routing.MaxUpdateRoute

@Component
class AnnotatedRoutes {
    private val logger = LoggerFactory.getLogger(javaClass)

    @MaxUpdateRoute(updateTypes = ["message_created"])
    suspend fun onAnyMessage(update: MaxUpdate) {
        logger.info("Route:any message type={}", update.updateType)
    }

    @MaxCommandRoute(commands = ["/start"])
    suspend fun onStart(update: MaxUpdate) {
        logger.info("Route:/start")
    }


    @MaxCallbackRoute(payloads = ["demo-btn"])
    suspend fun onCallback(update: MaxUpdate) {
        logger.info("Route:callback payload demo-btn")
    }
}

