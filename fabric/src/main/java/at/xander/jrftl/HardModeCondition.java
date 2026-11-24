package at.xander.jrftl;

import com.mojang.serialization.Codec;
import net.fabricmc.fabric.api.resource.conditions.v1.ResourceCondition;
import net.fabricmc.fabric.api.resource.conditions.v1.ResourceConditionType;
import net.minecraft.resources.RegistryOps;

record HardModeCondition(boolean enabled) implements ResourceCondition {
    static final ResourceConditionType<HardModeCondition> TYPE = ResourceConditionType.create(
        JRFTL.id("hard_mode"),
        Codec.BOOL.fieldOf("enabled").xmap(HardModeCondition::new, HardModeCondition::enabled)
    );

    @Override
    public ResourceConditionType<?> getType() {
        return TYPE;
    }

    @Override
    public boolean test(RegistryOps.RegistryInfoLookup registries) {
        return JRFTL.isHardMode() == enabled;
    }
}
