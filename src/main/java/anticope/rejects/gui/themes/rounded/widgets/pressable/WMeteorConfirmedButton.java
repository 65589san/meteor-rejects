package anticope.rejects.gui.themes.rounded.widgets.pressable;

import anticope.rejects.gui.themes.rounded.MeteorRoundedGuiTheme;
import anticope.rejects.gui.themes.rounded.MeteorWidget;
import meteordevelopment.meteorclient.gui.renderer.GuiRenderer;
import meteordevelopment.meteorclient.gui.renderer.packer.GuiTexture;
import meteordevelopment.meteorclient.gui.widgets.pressable.WConfirmedButton;

public class WMeteorConfirmedButton extends WConfirmedButton implements MeteorWidget {
    public WMeteorConfirmedButton(String text, String confirmText, GuiTexture texture) {
        super(text, confirmText, texture);
    }

    @Override
    protected void onCalculateSize() {
        super.onCalculateSize();
        if (confirmText != null) {
            width = Math.max(width, theme.scale(4) * 2 + theme.textWidth(confirmText));
        }
    }

    @Override
    protected void onRender(GuiRenderer renderer, double mouseX, double mouseY, double delta) {
        MeteorRoundedGuiTheme theme = theme();
        double pad = pad();
        String displayText = getText();

        renderBackground(renderer, this, pressed, mouseOver);

        if (displayText != null) {
            double displayWidth = theme.textWidth(displayText);
            renderer.text(displayText, x + width / 2 - displayWidth / 2, y + pad, theme.textColor.get(), false);
        } else {
            double size = theme.textHeight();
            renderer.quad(x + width / 2 - size / 2, y + pad, size, size, texture, theme.textColor.get());
        }
    }
}
