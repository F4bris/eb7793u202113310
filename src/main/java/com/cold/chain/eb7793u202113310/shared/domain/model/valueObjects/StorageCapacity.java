package com.cold.chain.eb7793u202113310.shared.domain.model.valueObjects;

import com.cold.chain.eb7793u202113310.shared.domain.exceptions.DomainValidationException;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Objects;

public record StorageCapacity(BigDecimal amount , StorageUnit unit) {
    public StorageCapacity {
        if(amount == null || unit == null)
            throw new DomainValidationException("error.capacity.required");

        if(amount.signum() < 0 )
            throw new DomainValidationException("error.capacity.negative");

        var s = amount.signum() ==0 ? BigDecimal.ZERO : amount.stripTrailingZeros();

        if(s.scale() >  2)
            throw new DomainValidationException("error.capacity.scale");

        if(s.precision() - s.scale() >13)
            throw new DomainValidationException("error.capacity.precision");

        amount = s.setScale(2, RoundingMode.UNNECESSARY);
    }

    public StorageCapacity subtract(StorageCapacity other){
        Objects.requireNonNull(other);

        if(unit != other.unit)
            throw new DomainValidationException("error.capacity.unit-mismatch");

        var r = amount.subtract(other.amount);

        if(r.signum() < 0)
            throw new DomainValidationException("error.capacity.negative");

        return new StorageCapacity(r, unit);
    }

    public boolean isPositive(){
        return amount.signum() > 0;
    }

    public boolean hasSameUnitAs (StorageCapacity o){
        return unit == o.unit;
    }

    public boolean isGreaterThan(StorageCapacity o){
        return amount.compareTo(o.amount) > 0;
    }

    @Override
    public boolean equals(Object o){
        return o instanceof StorageCapacity c && unit ==c.unit && amount.compareTo(c.amount) == 0;
    }

    @Override
    public int hashCode(){
        return Objects.hash(amount.stripTrailingZeros(), unit);
    }
}
