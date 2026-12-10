/*? if forge && <1.21.9 {*/
/*package gg.meza.forge;

import gg.meza.DisableChristmasChestsModConfig;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.RegisterKeyMappingsEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = DisableChristmasChestsModConfig.MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class ForgeModEvents {
    @SubscribeEvent
    public static void registerKeyMappings(RegisterKeyMappingsEvent event) {
        event.register(DisableChristmasChestsModConfig.openConfig);
    }
}
*//*?}*/

/*? if forge && >=1.21.9 {*/
/*package gg.meza.forge;

import gg.meza.DisableChristmasChestsModConfig;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.RegisterKeyMappingsEvent;
import net.minecraftforge.eventbus.api.listener.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = DisableChristmasChestsModConfig.MOD_ID, value = Dist.CLIENT)
public class ForgeModEvents {
    @SubscribeEvent
    public static void registerKeyMappings(RegisterKeyMappingsEvent event) {
        event.register(DisableChristmasChestsModConfig.openConfig);
    }
}
*//*?}*/
