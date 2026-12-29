package it.pagopa.pn.timelineservice.dto.timeline.details.informal;

import it.pagopa.pn.timelineservice.dto.address.AnalogAddressSourceInt;
import it.pagopa.pn.timelineservice.dto.address.PhysicalAddressInt;
import it.pagopa.pn.timelineservice.dto.timeline.details.common.CategoryTypeTimelineElementDetailsInt;
import it.pagopa.pn.timelineservice.dto.timeline.details.common.PhysicalAddressRelatedTimelineElement;
import it.pagopa.pn.timelineservice.dto.timeline.details.common.TimelineElementDetailsInt;
import lombok.*;
import lombok.experimental.SuperBuilder;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@SuperBuilder(toBuilder = true)
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class AnalogDeliveryAddressDetailsInt extends CategoryTypeTimelineElementDetailsInt implements PhysicalAddressRelatedTimelineElement, TimelineElementDetailsInt {
    private AnalogAddressSourceInt analogAddressSource;
    private PhysicalAddressInt physicalAddress;
    private String registry;

    @Override
    public String toLog() {
        return String.format(
                "analogAddressSource=%s , physicalAddress=%s , registry=%s",
                analogAddressSource, physicalAddress, registry
        );
    }

}
