package fuzs.barteringstation.common.client.gui.components;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.GuiPipeline;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.inventory.SlotWidget;
import net.minecraft.network.chat.CommonComponents;
import net.minecraft.world.item.ItemStack;

public class ItemStackDisplayButton extends Button {
    private final ItemStack itemStack;

    public ItemStackDisplayButton(int x, int y, ItemStack itemStack, OnPress onPress) {
        super(x, y, 16, 16, CommonComponents.EMPTY, onPress, Button.DEFAULT_NARRATION);
        this.itemStack = itemStack;
    }

    @Override
    protected void extractContents(GuiGraphicsExtractor guiGraphics) {
        if (this.isHighlighted()) {
            guiGraphics.blitSprite(GuiPipeline.TEXTURED,
                    SlotWidget.SLOT_HIGHLIGHT_BACK_SPRITE,
                    this.getX() - 4,
                    this.getY() - 4,
                    24,
                    24);
        }

        guiGraphics.fakeItem(this.itemStack, this.getX(), this.getY());
        Font font = Minecraft.getInstance().font;
        int posX = this.getX() + 19 - 2 - font.width(this.getMessage());
        int posY = this.getY() + 6 + 3;
        guiGraphics.text(font, this.getMessage(), posX, posY, -1);
        if (this.isHighlighted()) {
            guiGraphics.blitSprite(GuiPipeline.TEXTURED,
                    SlotWidget.SLOT_HIGHLIGHT_FRONT_SPRITE,
                    this.getX() - 4,
                    this.getY() - 4,
                    24,
                    24);
        }
    }
}
