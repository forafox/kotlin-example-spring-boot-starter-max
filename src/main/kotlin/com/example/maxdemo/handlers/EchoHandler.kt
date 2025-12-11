package com.example.maxdemo.handlers

import org.slf4j.LoggerFactory
import org.springframework.stereotype.Component
import ru.forafox.maxstarter.client.MaxSendClient
import ru.forafox.maxstarter.core.MaxUpdate
import ru.forafox.maxstarter.handler.MaxUpdateHandler
import ru.forafox.maxstarter.model.MessageCreatedUpdate
import ru.forafox.maxstarter.model.NewMessageBody
import ru.forafox.maxstarter.model.CallbackButton
import ru.forafox.maxstarter.model.InlineKeyboardAttachmentRequest
import ru.forafox.maxstarter.model.InlineKeyboardAttachmentRequestPayload

@Component
class EchoHandler(
    private val sendClient: MaxSendClient
) : MaxUpdateHandler {
    private val logger = LoggerFactory.getLogger(javaClass)

    override suspend fun handle(update: MaxUpdate) {
        val typedMessage = update.typed as? MessageCreatedUpdate

        val text = typedMessage
            ?.message?.body?.text
            ?: update.body.path("message").path("body").path("text").asText(null)
            ?: update.body.toString()
        logger.info("Echo handler saw {} text={}", update.updateType, text)

        val recipientNode = update.body.path("message").path("recipient")
        val typedRecipient = typedMessage?.message?.recipient
        val chatId = typedRecipient?.chatId ?: recipientNode.path("chat_id").takeIf { it.isNumber }?.asLong()
        val userId = typedRecipient?.userId ?: recipientNode.path("user_id").takeIf { it.isNumber }?.asLong()

        val keyboard = InlineKeyboardAttachmentRequest(
            type = "inline_keyboard",
            payload = InlineKeyboardAttachmentRequestPayload(
                buttons = listOf(
                    listOf(
                        CallbackButton(
                            type = "callback",
                            text = "👍",
                            payload = "demo-like"
                        )
                    ),
                    listOf(
                        CallbackButton(
                            type = "callback",
                            text = "👎",
                            payload = "demo-dislike"
                        )
                    )
                )
            )
        )

        val reply = NewMessageBody(
            text = "Получено: ${text.take(200)}",
            attachments = listOf(keyboard),
            link = null,
            notify = true,
            format = null
        )

        // Prefer chatId; fallback to userId for dialogs
        if (chatId != null) {
            sendClient.sendMessage(body = reply, chatId = chatId)
        } else if (userId != null) {
            sendClient.sendMessage(body = reply, userId = userId.toLong())
        }
    }
}

