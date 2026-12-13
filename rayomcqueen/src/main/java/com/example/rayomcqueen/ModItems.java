package com.example.rayomcqueen;

import com.example.rayomcqueen.item.RayoMcQueenItem;
import net.minecraft.world.item.Item;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(RayoMod.MODID);

    public static final DeferredItem<RayoMcQueenItem> RAYO_MCQUEEN =
            ITEMS.register("rayo_mcqueen", () -> new RayoMcQueenItem(new Item.Properties().stacksTo(1)));
}
