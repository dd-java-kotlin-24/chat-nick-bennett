package edu.cnm.deepdive.chat.client.service.repository

import edu.cnm.deepdive.chat.client.model.domain.Channel
import edu.cnm.deepdive.chat.client.model.domain.Message
import java.time.Instant

/**
 * Declares functions for interacting with the Chat web service.
 */
interface ChatRepository {
    /**
     * Retrieves all [channels][Channel] defined in the Chat web service.
     *
     * @return [List&lt;Channel&gt;][List] defined in the web service.
     */
    suspend fun getChannels(): List<Channel>

    /**
     * Retrieves all [messages][Message] posted to [channel] since the cutoff specified by [since].
     *
     * @param channel [Channel] from which messages are to be read.
     * @param since cutoff [Instant] before which no messages will be read.
     * @return [List&lt;Message&gt;][List] posted to [channel] after [since].
     * @throws NoSuchChannelException if the specified [Channel] does not exist in the web service.
     */
    suspend fun getMessages(channel: Channel, since: Instant? = null): List<Message>

    /**
     * Posts [message] to [channel] in the Chat web service.
     *
     * @param channel [Channel] to which [message] is to be posted.
     * @param message [Message] to post.
     * @throws NoSuchChannelException if the specified [Channel] does not exist in the web service.
     */
    suspend fun postMessage(channel: Channel, message: Message)

    class NoSuchChannelException(message: String, cause: Throwable) : NoSuchElementException(message, cause)

}