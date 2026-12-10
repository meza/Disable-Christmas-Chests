/*? if forge && <1.21.9 {*/
/*package gg.meza.forge;

import gg.meza.DisableChristmasChestsMod;
import gg.meza.DisableChristmasChestsModConfig;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = DisableChristmasChestsModConfig.MOD_ID, bus = Mod.EventBusSubscriber.Bus.FORGE, value = Dist.CLIENT)
public class ClientEvents {
    @SubscribeEvent
    public static void endTick(TickEvent.ClientTickEvent event) {
        if (event.phase == TickEvent.Phase.END && DisableChristmasChestsModConfig.openConfig.consumeClick()) {
            DisableChristmasChestsMod.toggleChristmas();
        }
    }
}
*//*?}*/

/*? if forge && >=1.21.9 {*/
/*package gg.meza.forge;

import gg.meza.DisableChristmasChestsMod;
import gg.meza.DisableChristmasChestsModConfig;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.listener.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = DisableChristmasChestsModConfig.MOD_ID, bus = Mod.EventBusSubscriber.Bus.FORGE, value = Dist.CLIENT)
public class ClientEvents {
    @SubscribeEvent
    public static void endTick(TickEvent.ClientTickEvent.Post event) {
        if (DisableChristmasChestsModConfig.openConfig.consumeClick()) {
            DisableChristmasChestsMod.toggleChristmas();
        }
    }
}
*//*?}*/
