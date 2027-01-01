/*
 * This file is part of the Meteor Client distribution (https://github.com/MeteorDevelopment/meteor-client/).
 * Copyright (c) 2021 Meteor Development.
 */

package anticope.rejects.gui.themes.rounded;

import anticope.rejects.utils.gui.GuiUtils;
import meteordevelopment.meteorclient.gui.renderer.GuiRenderer;
import meteordevelopment.meteorclient.gui.utils.BaseWidget;
import meteordevelopment.meteorclient.gui.widgets.WWidget;
import meteordevelopment.meteorclient.utils.render.color.Color;

public interface MeteorWidget extends BaseWidget {
    default MeteorRoundedGuiTheme theme() {
        return (MeteorRoundedGuiTheme) getTheme();
    }

    default void renderBackground(GuiRenderer renderer, WWidget widget, boolean pressed, boolean mouseOver) {
        MeteorRoundedGuiTheme theme = theme();
        if (theme.classicControls.get()) {
            double edge = theme.scale(1);
            Color light = pressed ? theme.controlShadowColor.get() : theme.controlHighlightColor.get();
            Color dark = pressed ? theme.controlHighlightColor.get() : theme.controlShadowColor.get();

            renderer.quad(widget, theme.backgroundColor.get(pressed, mouseOver));
            renderer.quad(widget.x, widget.y, widget.width, edge, light);
            renderer.quad(widget.x, widget.y, edge, widget.height, light);
            renderer.quad(widget.x, widget.y + widget.height - edge, widget.width, edge, dark);
            renderer.quad(widget.x + widget.width - edge, widget.y, edge, widget.height, dark);
            return;
        }

        int r = theme.roundAmount();
        double s = theme.scale(2);
        Color outlineColor = theme.outlineColor.get(pressed, mouseOver);
        GuiUtils.quadRounded(renderer, widget.x + s, widget.y + s, widget.width - s * 2, widget.height - s * 2, theme.backgroundColor.get(pressed, mouseOver), r - s);
        GuiUtils.quadOutlineRounded(renderer, widget, outlineColor, r, s);
    }
}
