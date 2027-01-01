package it.pagopa.pn.timelineservice.dto.timeline.details.informal;

import it.pagopa.pn.timelineservice.dto.address.AnalogAddressSourceInt;
import it.pagopa.pn.timelineservice.dto.address.PhysicalAddressInt;
import it.pagopa.pn.timelineservice.dto.timeline.details.common.PhysicalAddressRelatedTimelineElement;
import it.pagopa.pn.timelineservice.dto.timeline.details.common.RecipientRelatedTimelineElementDetails;
import it.pagopa.pn.timelineservice.dto.timeline.details.legal.PublicRegistryResponseDetailsInt;
import lombok.*;
import lombok.experimental.SuperBuilder;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@SuperBuilder(toBuilder = true)
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class NormalizedAddressFailureDetailsInt extends PublicRegistryResponseDetailsInt implements RecipientRelatedTimelineElementDetails, PhysicalAddressRelatedTimelineElement {
    private int recIndex;
    private AnalogAddressSourceInt analogAddressSource;
    private PhysicalAddressInt physicalAddress;
    private String errorDetails;

    public String toLog() {
        return String.format(
                "recIndex=%d analogAddressSource=%s , physicalAddress=%s , errorDetails=%s",
                recIndex, analogAddressSource, physicalAddress, errorDetails
        );
    }

}
