package net.kyrptonaught.inventorysorter.permissions;

//? if fabric {
import me.lucko.fabric.api.permissions.v0.Permissions;
import java.util.Arrays;
//? if >= 26.4 {
import net.fabricmc.fabric.api.permission.v1.PermissionContext;
import net.fabricmc.fabric.api.permission.v1.PermissionPredicates;
//?}
//? }

import net.minecraft.commands.CommandSourceStack;
//? if neoforge
//import net.kyrptonaught.inventorysorter.permissions.neoforge.NeoForgePermissions;
import org.jetbrains.annotations.NotNull;

import java.util.function.Predicate;

import static net.kyrptonaught.inventorysorter.InventorySorterMod.MOD_ID;

public class CommandPermission {

    private static @NotNull String getPermissionFor(@NotNull String permission) {
        return String.format("%s.command.%s", MOD_ID, permission);
    }

    public static @NotNull Predicate<CommandSourceStack> require(@NotNull String permission, int defaultRequiredLevel) {
        return requireAny(permission, defaultRequiredLevel);
    }

    public static @NotNull Predicate<CommandSourceStack> requireAny(String permission, int defaultRequiredLevel, String... alternatives) {
        //? if fabric {
        String primaryNode = getPermissionFor(permission);
        String[] alternativeNodes = Arrays.stream(alternatives).map(CommandPermission::getPermissionFor).toArray(String[]::new);
        Predicate<CommandSourceStack> check = source -> {
            for (String node : alternativeNodes) {
                if (Permissions.check(source, node)) {
                    return true;
                }
            }
            return Permissions.check(source, primaryNode, defaultRequiredLevel);
        };
        //? if >= 26.4 {
        return PermissionPredicates.custom(context -> {
            CommandSourceStack source = context.get(PermissionContext.COMMAND_SOURCE_STACK);
            return source != null && check.test(source);
        }, defaultRequiredLevel == 0);
        //?} else {
        /*return check;
        *///?}
        //? }

        //? if neoforge {
        /*return NeoForgePermissions.requireAny(permission, defaultRequiredLevel, alternatives);
        *///?}
    }

}
