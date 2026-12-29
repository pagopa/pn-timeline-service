package it.pagopa.pn.timelineservice.dto.timeline.details.legal;

import it.pagopa.pn.timelineservice.dto.address.AnalogAddressSourceInt;
import it.pagopa.pn.timelineservice.dto.timeline.details.common.CategoryTypeTimelineElementDetailsInt;
import it.pagopa.pn.timelineservice.dto.timeline.details.common.TimelineElementDetailsInt;
import lombok.*;
import lombok.experimental.SuperBuilder;


@NoArgsConstructor
@Getter
@Setter
@SuperBuilder(toBuilder = true)
@EqualsAndHashCode(callSuper = true)
@ToString
public class ValidateNormalizeAddressDetailsInt extends CategoryTypeTimelineElementDetailsInt implements TimelineElementDetailsInt {
    private AnalogAddressSourceInt analogAddressSource;

    public String toLog() {
        return String.format(
                "analogAddressSource=%s",
                analogAddressSource
        );
    }
}
