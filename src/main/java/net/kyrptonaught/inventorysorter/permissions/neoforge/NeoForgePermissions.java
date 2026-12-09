/*? if neoforge {*/
/*package net.kyrptonaught.inventorysorter.permissions.neoforge;

import net.minecraft.commands.CommandSourceStack;
import net.minecraft.resources.Identifier;
import net.minecraft.server.permissions.Permission;
import net.minecraft.server.permissions.PermissionLevel;
//? if >= 26.4 {
import com.mojang.serialization.MapCodec;
import net.minecraft.commands.Commands;
import net.minecraft.core.registries.Registries;
import net.minecraft.server.permissions.PermissionCheck;
import net.minecraft.server.permissions.PermissionSet;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.registries.RegisterEvent;
//?}

import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

import static net.kyrptonaught.inventorysorter.InventorySorterMod.MOD_ID;

//? if >= 26.4
@EventBusSubscriber(modid = MOD_ID)
public final class NeoForgePermissions {
    private NeoForgePermissions() {
    }

    public static Predicate<CommandSourceStack> requireAny(String primary, int defaultRequiredLevel, String... alternatives) {
        List<Permission> permissions = new ArrayList<>(alternatives.length + 2);
        for (String alternative : alternatives) {
            permissions.add(permission(alternative));
        }
        permissions.add(permission(primary));
        permissions.add(new Permission.HasCommandLevel(PermissionLevel.byId(defaultRequiredLevel)));
        //? if >= 26.4 {
        return Commands.hasPermission(new AnyPermission(permissions));
        //?} else {
        /^return source -> permissions.stream().anyMatch(source.permissions()::hasPermission);
        ^///?}
    }

    private static Permission.Atom permission(String permission) {
        return Permission.Atom.create(Identifier.fromNamespaceAndPath(MOD_ID, "command." + permission));
    }

    //? if >= 26.4 {
    @SubscribeEvent
    public static void registerPermissionCheck(RegisterEvent event) {
        event.register(Registries.PERMISSION_CHECK_TYPE, Identifier.fromNamespaceAndPath(MOD_ID, "any_permission"), () -> AnyPermission.CODEC);
    }

    private record AnyPermission(List<Permission> permissions) implements PermissionCheck {
        private static final MapCodec<AnyPermission> CODEC = Permission.CODEC.listOf().fieldOf("permissions")
                .xmap(AnyPermission::new, AnyPermission::permissions);

        private AnyPermission {
            permissions = List.copyOf(permissions);
        }

        @Override
        public boolean check(PermissionSet permissionSet) {
            return permissions.stream().anyMatch(permissionSet::hasPermission);
        }

        @Override
        public MapCodec<AnyPermission> codec() {
            return CODEC;
        }
    }
    //?}
}
*//*?}*/
