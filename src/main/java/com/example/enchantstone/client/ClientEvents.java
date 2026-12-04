package com.example.enchantstone.client;

import com.example.enchantstone.EnchantStoneMod;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.inventory.InventoryScreen;
import net.minecraft.network.chat.Component;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.ScreenEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = EnchantStoneMod.MOD_ID, value = Dist.CLIENT)
public final class ClientEvents {
    private static final int BUTTON_W = 46;
    private static final int BUTTON_H = 18;

    private ClientEvents() {}

    /** Adds a "은행" button above the inventory. */
    @SubscribeEvent
    public static void onInit(ScreenEvent.Init.Post event) {
        if (!(event.getScreen() instanceof InventoryScreen inventory)) return;
        int x = inventory.getGuiLeft() + 176 - BUTTON_W;
        int y = inventory.getGuiTop() - BUTTON_H - 4;
        event.addListener(Button.builder(Component.literal("은행"),
                        b -> Minecraft.getInstance().setScreen(new BankScreen(inventory)))
                .bounds(x, y, BUTTON_W, BUTTON_H)
                .build());
    }

    /** Shows the balance above the inventory. */
    @SubscribeEvent
    public static void onRender(ScreenEvent.Render.Post event) {
        if (!(event.getScreen() instanceof InventoryScreen inventory)) return;
        Font font = Minecraft.getInstance().font;
        String text = "보유 금액: " + ClientBalance.format(ClientBalance.get()) + "원";
        event.getGuiGraphics().drawString(font, text, inventory.getGuiLeft() + 4, inventory.getGuiTop() - 14, 0x9FE8FF, true);
    }
}
