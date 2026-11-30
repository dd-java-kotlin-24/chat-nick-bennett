package edu.cnm.deepdive.chat.server.service

import edu.cnm.deepdive.chat.server.model.entity.Channel
import edu.cnm.deepdive.chat.server.repository.ChannelRepository
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertNotNull
import org.junit.jupiter.api.Assertions.assertNull
import org.junit.jupiter.api.Test
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.test.context.SpringBootTest

@SpringBootTest
class ChannelServicePersistenceTest @Autowired constructor(
    private val service: ChannelService,
    private val repository: ChannelRepository,
) {

    @Test
    fun persistsChannelLifecycle() {
        val added = service.add(Channel("General", "Original description"))
        val key = checkNotNull(added.externalKey)
        try {
            assertNotNull(added.id)
            assertNotNull(added.created)
            val beforeUpdate = checkNotNull(repository.getChannelByExternalKey(key))

            service.update(key, Channel("Announcements", "Updated description"))

            val updated = checkNotNull(repository.getChannelByExternalKey(key))
            assertEquals("Announcements", updated.name)
            assertEquals("Updated description", updated.description)
            assertEquals(beforeUpdate.id, updated.id)
            assertEquals(beforeUpdate.externalKey, updated.externalKey)
            assertEquals(beforeUpdate.created, updated.created)

            service.delete(key)

            assertNull(repository.getChannelByExternalKey(key))
        } finally {
            repository.getChannelByExternalKey(key)?.let { repository.delete(it) }
        }
    }

}
