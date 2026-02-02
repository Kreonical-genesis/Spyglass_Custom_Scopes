package me.kreo.customscope;

import net.minecraft.core.component.DataComponents;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.CustomModelData;

public class ScopeHelper {

    // "csm_hui" -> textures/gui/csm/hui.png
    private static final String CUSTOM_SCOPE_KEY = "custom_scope";
    private static final Identifier SPYGLASS_SCOPE_LOCATION = Identifier.withDefaultNamespace("textures/misc/spyglass_scope.png");

    public static Identifier getScope(ItemStack stack) {
        CustomModelData cmd = stack.get(DataComponents.CUSTOM_MODEL_DATA);
        if (cmd == null) return null;
        String key = cmd.getString(0);
        if (key == null) return null;
        if (key.contains(CUSTOM_SCOPE_KEY)) {
            return Identifier.fromNamespaceAndPath(CustomScopeMod.MOD_ID, "textures/gui/" +CUSTOM_SCOPE_KEY+ "/" + key.replace(CUSTOM_SCOPE_KEY + "_", "") +".png");
        }
        return SPYGLASS_SCOPE_LOCATION;
    }
}