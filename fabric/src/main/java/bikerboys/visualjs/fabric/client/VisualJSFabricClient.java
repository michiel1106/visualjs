package bikerboys.visualjs.fabric.client;

import bikerboys.visualjs.client.VisualJSClient;
import net.fabricmc.api.ClientModInitializer;

public final class VisualJSFabricClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {



        VisualJSClient.init();
    }
}
