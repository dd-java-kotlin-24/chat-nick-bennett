package edu.cnm.deepdive.chat.server.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotSame;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoMoreInteractions;
import static org.mockito.Mockito.when;

import edu.cnm.deepdive.chat.server.model.entity.Channel;
import edu.cnm.deepdive.chat.server.repository.ChannelRepository;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.UUID;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;

class ChannelServiceImplTest {

  private final ChannelRepository repository = mock(ChannelRepository.class);
  private final ChannelService service = new ChannelServiceImpl(repository);

  @Test
  void returnsChannelByExternalKey() {
    UUID key = UUID.randomUUID();
    Channel existing = new Channel("General", null);
    when(repository.getChannelByExternalKey(key)).thenReturn(existing);

    assertSame(existing, service.get(key));

    verify(repository).getChannelByExternalKey(key);
    verifyNoMoreInteractions(repository);
  }

  @Test
  void rejectsGetOfMissingChannel() {
    UUID key = UUID.randomUUID();

    assertThrows(NoSuchElementException.class, () -> service.get(key));

    verify(repository).getChannelByExternalKey(key);
    verifyNoMoreInteractions(repository);
  }

  @Test
  void listsChannelsInCaseInsensitiveNameOrder() {
    Channel alpha = new Channel("alpha", null);
    Channel bravo = new Channel("Bravo", null);
    Channel charlie = new Channel("charlie", null);
    when(repository.getChannelsByOrderByNameAsc()).thenReturn(List.of(bravo, alpha, charlie));

    assertEquals(List.of(alpha, bravo, charlie), service.list());
  }

  @Test
  void addsNewChannelAndReturnsRepositoryResult() {
    Channel input = new Channel("General", "Announcements");
    input.setId(7L);
    input.setExternalKey(UUID.randomUUID());
    Channel saved = new Channel(input.getName(), input.getDescription());
    saved.setId(8L);
    saved.setExternalKey(UUID.randomUUID());
    when(repository.saveAndFlush(any(Channel.class))).thenReturn(saved);

    assertSame(saved, service.add(input));

    ArgumentCaptor<Channel> channel = ArgumentCaptor.forClass(Channel.class);
    verify(repository).saveAndFlush(channel.capture());
    Channel submitted = channel.getValue();
    assertNotSame(input, submitted);
    assertEquals(input.getName(), submitted.getName());
    assertEquals(input.getDescription(), submitted.getDescription());
    assertNull(submitted.getId());
    assertNull(submitted.getExternalKey());
  }

  @Test
  void updatesExistingChannelByExternalKey() {
    UUID key = UUID.randomUUID();
    Channel existing = new Channel("Original", "Old description");
    existing.setId(7L);
    existing.setExternalKey(key);
    Channel input = new Channel("Renamed", null);
    input.setId(8L);
    input.setExternalKey(UUID.randomUUID());
    when(repository.getChannelByExternalKey(key)).thenReturn(existing);
    when(repository.save(existing)).thenReturn(existing);

    assertSame(existing, service.update(key, input));

    verify(repository).save(existing);
    assertEquals(input.getName(), existing.getName());
    assertNull(existing.getDescription());
    assertEquals(7L, existing.getId());
    assertEquals(key, existing.getExternalKey());
  }

  @Test
  void rejectsUpdateOfMissingChannel() {
    UUID key = UUID.randomUUID();

    assertThrows(NoSuchElementException.class,
        () -> service.update(key, new Channel("Renamed", null)));

    verify(repository).getChannelByExternalKey(key);
    verifyNoMoreInteractions(repository);
  }

  @Test
  void deletesExistingChannelByExternalKey() {
    UUID key = UUID.randomUUID();
    Channel existing = new Channel("General", null);
    when(repository.getChannelByExternalKey(key)).thenReturn(existing);

    service.delete(key);

    verify(repository).delete(existing);
  }

  @Test
  void rejectsDeleteOfMissingChannel() {
    UUID key = UUID.randomUUID();

    assertThrows(NoSuchElementException.class, () -> service.delete(key));

    verify(repository).getChannelByExternalKey(key);
    verifyNoMoreInteractions(repository);
  }

}
