package edu.cnm.deepdive.chat.server.service

import edu.cnm.deepdive.chat.server.model.entity.Channel
import edu.cnm.deepdive.chat.server.repository.ChannelRepository
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Isolation
import org.springframework.transaction.annotation.Transactional
import java.util.UUID

@Service
class ChannelServiceImpl(private val channelRepository: ChannelRepository) : ChannelService {

    override fun get(key: UUID): Channel = findChannel(key)

    override fun list(): List<Channel> =
        channelRepository.getChannelsByOrderByNameAsc()
            .sortedWith(compareBy(String.CASE_INSENSITIVE_ORDER) { it.name })

    override fun add(channel: Channel): Channel =
        channelRepository.saveAndFlush(Channel(channel.name, channel.description))

    @Transactional(isolation = Isolation.SERIALIZABLE)
    override fun update(key: UUID, channel: Channel): Channel {
        val existing = findChannel(key)
        existing.name = channel.name
        existing.description = channel.description
        return channelRepository.save(existing)
    }

    @Transactional(isolation = Isolation.SERIALIZABLE)
    override fun delete(key: UUID) {
        channelRepository.delete(findChannel(key))
    }

    private fun findChannel(key: UUID): Channel =
        channelRepository.getChannelByExternalKey(key)
            ?: throw NoSuchElementException("No channel with key $key")

}
