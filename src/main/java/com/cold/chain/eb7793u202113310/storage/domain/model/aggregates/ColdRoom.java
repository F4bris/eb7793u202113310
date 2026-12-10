package com.cold.chain.eb7793u202113310.storage.domain.model.aggregates;

import com.cold.chain.eb7793u202113310.shared.domain.exceptions.DomainValidationException;
import com.cold.chain.eb7793u202113310.shared.domain.model.aggregates.AbstractDomainAggregateRoot;
import com.cold.chain.eb7793u202113310.shared.domain.model.valueObjects.StorageCapacity;
import com.cold.chain.eb7793u202113310.storage.domain.exceptions.InsufficientCapacityException;
import com.cold.chain.eb7793u202113310.storage.domain.exceptions.RoomUnavailableException;
import com.cold.chain.eb7793u202113310.storage.domain.exceptions.UnitMismatchException;
import com.cold.chain.eb7793u202113310.storage.domain.model.valueObjects.RoomStatus;

import java.util.regex.Pattern;

public class ColdRoom extends AbstractDomainAggregateRoot<ColdRoom> {
    private static final Pattern Room_Code = Pattern.compile("CC-[0-9]{6}");
    private final Long id;
    private final String roomCode;
    private final String locationCode;
    private StorageCapacity availableCapacity;
    private Long activeBookingId;

    private ColdRoom(Long id, String roomCode, String locationCode, StorageCapacity cap,
                     Long activeBookingId){
        this.id = id;
        this.roomCode = roomCode;
        this.locationCode = locationCode;
        this.availableCapacity = cap;
        this.activeBookingId = activeBookingId;
    }

    public static ColdRoom register(String roomCode, String locationCode, StorageCapacity cap){
        if(roomCode == null || !Room_Code.matcher(roomCode).matches())
            throw new DomainValidationException("error.room.code.invalid");

        if(locationCode == null || locationCode.isBlank())
            throw new DomainValidationException("error.room.location.required");

        if(cap == null)
            throw new DomainValidationException("error.capacity.required");

        return new ColdRoom(null, roomCode, locationCode, cap , null);
    }

    public static ColdRoom restore(Long id, String roomCode, String locationCode
    , StorageCapacity cap, Long activeBookingId){
        return new ColdRoom(id, roomCode, locationCode, cap, activeBookingId);
    }

    public RoomStatus getRoomStatus(){
        return availableCapacity.isPositive() && activeBookingId == null ? RoomStatus.AVAILABLE:
                RoomStatus.UNAVAILABLE;
    }

    public boolean isEligibleForBooking(){
        return getRoomStatus() == RoomStatus.AVAILABLE;
    }

    public boolean hasAlreadyProcessed(Long bookingId ){
        return activeBookingId != null && activeBookingId.equals(bookingId);
    }

    public void ensureCanBook(StorageCapacity requested){
        if(!isEligibleForBooking())
            throw new RoomUnavailableException();

        if(!availableCapacity.hasSameUnitAs(requested))
            throw new UnitMismatchException();

        if(requested.isGreaterThan(availableCapacity))
            throw new InsufficientCapacityException();
    }

    public void assignBooking(Long bookingId, StorageCapacity requested  ){
        ensureCanBook(requested);
        this.availableCapacity = this.availableCapacity.subtract(requested);
        this.activeBookingId = bookingId;
    }
}
