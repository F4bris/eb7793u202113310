package com.cold.chain.eb7793u202113310.storage.domain.model.events;

import com.cold.chain.eb7793u202113310.shared.domain.model.valueObjects.StorageCapacity;

import java.time.LocalDateTime;

public record StorageBookingCreatedEvent(Long roomId, Long bookingId , StorageCapacity requestedCapacity
, LocalDateTime requestedAt) {
}
