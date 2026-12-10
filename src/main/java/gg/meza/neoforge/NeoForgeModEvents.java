/*? if neoforge {*/
/*package gg.meza.neoforge;

import gg.meza.DisableChristmasChestsMod;
import gg.meza.DisableChristmasChestsModConfig;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.neoforged.neoforge.client.event.RegisterKeyMappingsEvent;

@EventBusSubscriber(modid = DisableChristmasChestsModConfig.MOD_ID)
public class NeoForgeModEvents {
    @SubscribeEvent
    public static void registerKeyMappings(RegisterKeyMappingsEvent event) {
        event.registerCategory(DisableChristmasChestsModConfig.category);
        event.register(DisableChristmasChestsModConfig.openConfig);
    }

    @SubscribeEvent
    public static void endTick(ClientTickEvent.Post event) {
        if (DisableChristmasChestsModConfig.openConfig.consumeClick()) {
            DisableChristmasChestsMod.toggleChristmas();
        }
    }
}
*//*?}*/
