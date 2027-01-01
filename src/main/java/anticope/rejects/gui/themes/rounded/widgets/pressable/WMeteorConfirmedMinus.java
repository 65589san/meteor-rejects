package anticope.rejects.gui.themes.rounded.widgets.pressable;

import anticope.rejects.gui.themes.rounded.MeteorWidget;
import meteordevelopment.meteorclient.gui.renderer.GuiRenderer;
import meteordevelopment.meteorclient.gui.widgets.pressable.WConfirmedMinus;

public class WMeteorConfirmedMinus extends WConfirmedMinus implements MeteorWidget {
    @Override
    protected void onRender(GuiRenderer renderer, double mouseX, double mouseY, double delta) {
        double pad = pad();
        double size = theme.scale(3);

        renderBackground(renderer, this, pressed, mouseOver);
        renderer.quad(
                x + pad,
                y + height / 2 - size / 2,
                width - pad * 2,
                size,
                pressedOnce ? theme().dangerColor.get() : theme().minusColor.get()
        );
    }
}
