package it.pagopa.pn.timelineservice.dto.address;

import lombok.Getter;

@Getter
public enum AnalogAddressSourceInt {
    SPECIAL("SPECIAL"),

    GENERAL("GENERAL");

    private final String value;

    AnalogAddressSourceInt(String value) {
        this.value = value;
    }

    @Override
    public String toString() {
        return String.valueOf(value);
    }

}
