package com.project_mde.items;

import java.util.function.Consumer;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.TooltipDisplay;

public class SuspiciousSubstance extends Item
{
    public SuspiciousSubstance(Properties properties) 
    {
        super(properties);
        //TODO Auto-generated constructor stub
    }

    @Override
    public void appendHoverText(
        ItemStack stack, 
        TooltipContext context, 
        TooltipDisplay displayComponent, 
        Consumer<Component> textConsumer, 
        TooltipFlag type) 
    {
        textConsumer.accept(
            Component
                .translatable("itemTooltip.project-mde.lightning_stick")
                .withStyle(ChatFormatting.GOLD));
    }
}
