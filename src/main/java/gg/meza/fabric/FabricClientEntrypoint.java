/*? if fabric && <26.1 {*/
/*package gg.meza.fabric;

import gg.meza.DisableChristmasChestsMod;
import gg.meza.DisableChristmasChestsModConfig;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;

public class FabricClientEntrypoint implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        KeyBindingHelper.registerKeyBinding(DisableChristmasChestsModConfig.openConfig);
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            if (DisableChristmasChestsModConfig.openConfig.consumeClick()) {
                DisableChristmasChestsMod.toggleChristmas();
            }
        });
    }
}
*//*?}*/

/*? if fabric && >=26.1 {*/
package gg.meza.fabric;

import gg.meza.DisableChristmasChestsMod;
import gg.meza.DisableChristmasChestsModConfig;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;

public class FabricClientEntrypoint implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        KeyMappingHelper.registerKeyMapping(DisableChristmasChestsModConfig.openConfig);
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            if (DisableChristmasChestsModConfig.openConfig.consumeClick()) {
                DisableChristmasChestsMod.toggleChristmas();
            }
        });
    }
}
/*?}*/
