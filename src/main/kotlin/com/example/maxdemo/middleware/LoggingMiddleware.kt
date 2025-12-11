package com.example.maxdemo.middleware

import org.slf4j.LoggerFactory
import org.springframework.stereotype.Component
import ru.forafox.maxstarter.core.MaxUpdate
import ru.forafox.maxstarter.middleware.MaxUpdateMiddleware

@Component
class LoggingMiddleware : MaxUpdateMiddleware {
    private val logger = LoggerFactory.getLogger(javaClass)

    override suspend fun intercept(envelope: MaxUpdate, next: suspend (MaxUpdate) -> Unit) {
        logger.info("Middleware before: {}", envelope.updateType)
        next(envelope)
    }
}

