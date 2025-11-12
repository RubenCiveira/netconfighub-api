package net.civeira.netconfighub.features.installations.projectdevice.domain.event;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.SuperBuilder;

@Data
@SuperBuilder(toBuilder = true)
@EqualsAndHashCode(callSuper = true, onlyExplicitlyIncluded = true)
public class ProjectDeviceUpdateEvent extends ProjectDeviceEvent {
}
