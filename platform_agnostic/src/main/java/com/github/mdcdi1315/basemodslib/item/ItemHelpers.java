package com.github.mdcdi1315.basemodslib.item;

import com.github.mdcdi1315.DotNetLayer.System.ArgumentException;
import com.github.mdcdi1315.DotNetLayer.System.ArgumentNullException;
import com.github.mdcdi1315.DotNetLayer.System.Diagnostics.CodeAnalysis.NotNull;
import com.github.mdcdi1315.DotNetLayer.System.Diagnostics.CodeAnalysis.MaybeNull;
import com.github.mdcdi1315.DotNetLayer.System.Diagnostics.CodeAnalysis.ConstantExpected;

import com.github.mdcdi1315.basemodslib.registries.RegistryUtils;
import com.github.mdcdi1315.basemodslib.utils.annotations.APIStatus;
import com.github.mdcdi1315.basemodslib.RegistryObjectNotFoundException;

import net.minecraft.world.item.Item;
import net.minecraft.world.item.BlockItem;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.registries.BuiltInRegistries;

/**
 * Utility class providing utilities around Minecraft Items, and how to create them.
 */
public final class ItemHelpers
{
    // Do not let anyone instantiate this class.
    private ItemHelpers() {}

    /**
     * Gets a Minecraft creative mode tab for the specified name.
     * @param name The name of the creative mode tab to retrieve.
     * @return The creative mode tab object. Will return {@code null} if not found.
     * @throws ArgumentNullException {@code name} is {@code null}.
     */
    @MaybeNull
    public static CreativeModeTab GetMinecraftCreativeModeTab(@ConstantExpected String name)
        throws ArgumentNullException
    {
        ArgumentNullException.ThrowIfNull(name, "name");
        return BuiltInRegistries.CREATIVE_MODE_TAB.getValue(Identifier.tryBuild(Identifier.DEFAULT_NAMESPACE , name));
    }

    /**
     * Gets a Creative mode tab by the specified location that designates the tab ID.
     * @param tab_location The location identifying the tab.
     * @return The creative mode tab object. Will return {@code null} if not found.
     * @throws ArgumentNullException {@code tab_location} is {@code null}.
     */
    @MaybeNull
    public static CreativeModeTab GetCreativeModeTab(Identifier tab_location)
        throws ArgumentNullException
    {
        ArgumentNullException.ThrowIfNull(tab_location, "tab_location");
        return BuiltInRegistries.CREATIVE_MODE_TAB.getValue(tab_location);
    }

    /**
     * Gets the specified Minecraft creative mode tab, throwing exceptions on any possible programming mistake found.
     * @param name The name of the Creative Mode tab to retrieve. Be careful; only the name of the tab is required; the namespace is appended by the function.
     * @return The object associated with {@code name}, if it was found and it is valid.
     * @throws ArgumentException {@code name} is {@code null} or the empty string ("").
     * @throws CreativeModeTabNotFoundException The constructed creative mode tab was not found.
     */
    @NotNull
    public static CreativeModeTab GetMinecraftCreativeModeTabChecked(@ConstantExpected String name)
            throws ArgumentException, CreativeModeTabNotFoundException
    {
        ArgumentNullException.ThrowIfNull(name, "name");
        Identifier rl = Identifier.tryBuild(Identifier.DEFAULT_NAMESPACE, name);
        if (rl == null) {
            throw new ArgumentException("The resource location could not be constructed.");
        } else {
            CreativeModeTab tab = BuiltInRegistries.CREATIVE_MODE_TAB.getValue(rl);
            if (tab == null) {
                throw new CreativeModeTabNotFoundException(rl);
            } else {
                return tab;
            }
        }
    }

    /**
     * Gets the specified creative mode tab, throwing exceptions on any possible programming mistake found.
     * @param location The resource location of the Creative Mode tab to retrieve.
     * @return The object associated with {@code location}, if it was found and it is valid.
     * @throws ArgumentNullException {@code location} is {@code null}.
     * @throws CreativeModeTabNotFoundException The constructed creative mode tab was not found.
     */
    @NotNull
    public static CreativeModeTab GetCreativeModeTabChecked(Identifier location)
            throws ArgumentNullException, CreativeModeTabNotFoundException
    {
        ArgumentNullException.ThrowIfNull(location, "location");
        CreativeModeTab tab = BuiltInRegistries.CREATIVE_MODE_TAB.getValue(location);
        if (tab == null) {
            throw new CreativeModeTabNotFoundException(location);
        } else {
            return tab;
        }
    }

    /**
     * Gets a previously registered item by the specified location in the item registry.
     * @param location The location of the item to get.
     * @return The item corresponding to the specified resource location, if found.
     * @param <T> The exact type of the item to return.
     * @throws ArgumentNullException {@code location} is {@code null}.
     * @throws RegistryObjectNotFoundException {@code location} is not a valid item declaration registered in the items registry.
     * @since 1.0.3
     */
    @NotNull
    @SuppressWarnings("unchecked")
    @APIStatus(Status = APIStatus.Status.STABLE, Since = "1.0.3")
    public static <T extends Item> T GetItem(Identifier location)
            throws ArgumentNullException, RegistryObjectNotFoundException
    {
        return (T) RegistryUtils.GetRegistryObjectChecked(BuiltInRegistries.ITEM , location);
    }

    /**
     * Provides a mechanism for getting an item through it's block and that block's resource location. <br />
     * It is also suitable to be passed as a method reference to the {@link com.github.mdcdi1315.basemodslib.block.BlockRegistrationInformation#item_for_block_getter()} field.
     * @param b The block in question to create it's corresponding item.
     * @param location The location of the block in {@code b} parameter in the block registry.
     * @return The constructed item.
     * @deprecated Most of the time, the block item needs heavy setup in order to function properly, which is outside the scope and purpose of this method.
     */
    @NotNull
    @Deprecated(since = "1.0.42-beta10")
    @APIStatus(Status = APIStatus.Status.DEPRECATED_UNUSABLE, Since = "1.0.42-beta10")
    public static Item GetItemForBlockSimple(Block b, Identifier location) { return new BlockItem(b, new Item.Properties()); }

    /**
     * Gets a previously registered data component type by the specified location in the data component type registry.
     * @param location The location of the data component type to get.
     * @return The item corresponding to the specified resource location, if found.
     * @param <T> The type that is de/serialized by the data component type.
     * @throws ArgumentNullException {@code location} is {@code null}.
     * @throws RegistryObjectNotFoundException {@code location} is not a valid data component type declaration registered in the data component types registry.
     * @since 1.0.20
     */
    @NotNull
    @SuppressWarnings("unchecked")
    @APIStatus(Status = APIStatus.Status.STABLE, Since = "1.0.20")
    public static <T> DataComponentType<T> GetDataComponentType(Identifier location)
    {
        return (DataComponentType<T>) RegistryUtils.GetRegistryObjectChecked(BuiltInRegistries.DATA_COMPONENT_TYPE, location);
    }
}