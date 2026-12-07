package com.example.simine;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;

import java.util.List;

/**
 * Молот: бьёт на 6 урона. Сам по себе интерфейс не открывает - он нужен как "ключ":
 * рунный стол работает только если держать молот в руке.
 */
public class HammerItem extends Item {

    public HammerItem(Properties properties) {
        super(properties);
    }

    @Override
    public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> lines, TooltipFlag flag) {
        lines.add(Component.translatable("tooltip.simine.hammer").withStyle(ChatFormatting.GRAY));
    }
}
