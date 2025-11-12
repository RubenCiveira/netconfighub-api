package net.civeira.netconfighub.features.infrastructure.configtemplate.domain.event;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.SuperBuilder;

@Data
@SuperBuilder(toBuilder = true)
@EqualsAndHashCode(callSuper = true, onlyExplicitlyIncluded = true)
public class ConfigTemplateUpdateEvent extends ConfigTemplateEvent {
}
