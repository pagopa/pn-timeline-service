package it.pagopa.pn.timelineservice.middleware.dao.dynamo.entity;

import lombok.Getter;

@Getter
public enum AnalogAddressSourceEntity {
    SPECIAL("SPECIAL"),

    GENERAL("GENERAL");

    private final String value;

    AnalogAddressSourceEntity(String value) {
        this.value = value;
    }
}
