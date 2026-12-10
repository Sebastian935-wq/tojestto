package pl.novarynek;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;

/** Separate local indicator; does not modify the server's scoreboard or teams. */
public final class WalletHud {
    private WalletHud() {}
    public static void render(DrawContext context) {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.world == null || mc.player == null || mc.options.hudHidden || mc.currentScreen != null) return;
        WalletConfig.Wallet wallet = WalletConfig.cached();
        if (wallet == null) return;
        String label = "NovaRynek DEMO";
        String amount = "Saldo: " + WalletConfig.money(wallet.available());
        int w = Math.max(mc.textRenderer.getWidth(label), mc.textRenderer.getWidth(amount)) + 12;
        int x = context.getScaledWindowWidth() - w - 4;
        int y = 5;
        context.fill(x, y, x + w, y + 26, 0xB0101010);
        context.drawText(mc.textRenderer, label, x+6, y+3, 0xFFFFFF55, true);
        context.drawText(mc.textRenderer, amount, x+6, y+15, 0xFF55FF55, true);
    }
}
