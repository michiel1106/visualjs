package bikerboys.visualjs.client;

import bikerboys.visualjs.client.screen.VisualEditorScreenTest;
import com.mojang.blaze3d.platform.InputConstants;
import dev.architectury.event.events.client.ClientTickEvent;
import dev.architectury.platform.Platform;
import dev.architectury.registry.client.keymappings.KeyMappingRegistry;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;

import java.util.List;

public class VisualJSClient {






    public static final KeyMapping OPEN_SCREEN = new KeyMapping(
            "key.visualjs.openscreen", // The translation key of the name shown in the Controls screen
            InputConstants.Type.KEYSYM, // This key mapping is for Keyboards by default
            InputConstants.KEY_R, // The default keycode
            "category.visualjs.name" // The category translation key used to categorize in the Controls screen
    );

    public static final String MOD_ID = "visualjs";


    public static void init() {
        KeyMappingRegistry.register(OPEN_SCREEN);

        ClientTickEvent.CLIENT_POST.register((minecraft -> {

            if (OPEN_SCREEN.consumeClick()) {
                Minecraft.getInstance().setScreen(new VisualEditorScreenTest(List.of()));
            }
        }));


    }


}
