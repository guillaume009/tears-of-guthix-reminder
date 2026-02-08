package com.guillaume009.tearsreminder;
import lombok.Setter;
import net.runelite.client.ui.overlay.infobox.InfoBox;

import java.awt.*;
import java.awt.image.BufferedImage;

@Setter
public class TearsReminderInfobox extends InfoBox
{
    private boolean needsReminder;

    public TearsReminderInfobox(BufferedImage img, TearsReminderPlugin plugin)
    {
        super(img, plugin);
        setTooltip("Time to drink the tears of Guthix");
    }

    @Override
    public String getText() {
        return "ToG";
    }

    @Override
    public Color getTextColor() {
        return Color.GREEN;
    }

    @Override
    public boolean render()
    {
        return needsReminder;
    }

}
