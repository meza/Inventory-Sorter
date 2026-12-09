package net.kyrptonaught.inventorysorter.commands;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.tree.ArgumentCommandNode;
import com.mojang.brigadier.tree.CommandNode;
import net.kyrptonaught.inventorysorter.sort.SortPriorityPosition;
import net.kyrptonaught.inventorysorter.sort.SortType;
import net.minecraft.SharedConstants;
import net.minecraft.commands.CommandBuildContext;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
//? if >= 26.4 {
import net.minecraft.commands.CommandSource;
import net.minecraft.commands.arguments.SerializableArgument;
import net.minecraft.network.chat.Component;
import net.minecraft.server.permissions.LevelBasedPermissionSet;
//? if neoforge {
/*import net.minecraft.resources.Identifier;
import net.minecraft.server.permissions.Permission;
*///?}
import net.minecraft.world.phys.Vec2;
import net.minecraft.world.phys.Vec3;
//?}
//? if < 26.4 {
/*import net.minecraft.core.RegistryAccess;
*///?}
import net.minecraft.server.Bootstrap;
import net.minecraft.world.flag.FeatureFlags;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.Set;
import java.util.stream.Collectors;

public class CommandRegistryTest {
    @BeforeAll
    public static void setup() {
        SharedConstants.tryDetectVersion();
        Bootstrap.bootStrap();
    }

    @Test
    public void registerAddsCommonInventorySorterCommands() {
        CommandNode<CommandSourceStack> invsort = registeredInvsortCommand(Commands.CommandSelection.INTEGRATED);

        assertHasChildren(invsort,
                "sort",
                "doubleClickSort",
                "sortPlayerInventory",
                "allowPlayerInventorySorting",
                "sortHighlightedInventory",
                "sortIntoBundles",
                "sortme",
                "sortType",
                "priority",
                "nosort",
                "reload",
                "screenID"
        );
        Assertions.assertNull(invsort.getChild("admin"));
    }

    @Test
    public void standaloneCommandsAreExecutable() {
        CommandNode<CommandSourceStack> invsort = registeredInvsortCommand(Commands.CommandSelection.INTEGRATED);

        assertExecutable(invsort.getChild("sort"));
        assertExecutable(invsort.getChild("sortme"));
        assertExecutable(invsort.getChild("reload"));
        assertExecutable(invsort.getChild("screenID"));
    }

    @Test
    public void toggleCommandsExposeShowOnAndOffActions() {
        CommandNode<CommandSourceStack> invsort = registeredInvsortCommand(Commands.CommandSelection.INTEGRATED);

        assertToggleCommand(invsort.getChild("doubleClickSort"));
        assertToggleCommand(invsort.getChild("sortPlayerInventory"));
        assertToggleCommand(invsort.getChild("allowPlayerInventorySorting"));
        assertToggleCommand(invsort.getChild("sortHighlightedInventory"));
        assertToggleCommand(invsort.getChild("sortIntoBundles"));
    }

    @Test
    public void playerNoSortCommandExposesAddRemoveAndListActions() {
        CommandNode<CommandSourceStack> nosort = registeredInvsortCommand(Commands.CommandSelection.INTEGRATED)
                .getChild("nosort");

        assertHasChildren(nosort, "add", "remove", "list");
        assertExecutable(nosort.getChild("add"));
        assertExecutable(nosort.getChild("remove"));
        assertExecutable(nosort.getChild("list"));
    }

    @Test
    public void sortTypeCommandIncludesEverySortType() {
        CommandNode<CommandSourceStack> sortType = registeredInvsortCommand(Commands.CommandSelection.INTEGRATED)
                .getChild("sortType");

        assertHasChildren(sortType, Arrays.stream(SortType.values())
                .map(SortType::name)
                .toArray(String[]::new));
    }

    @Test
    public void sortTypeCommandOnlyRegistersUppercaseEnumNames() {
        CommandNode<CommandSourceStack> sortType = registeredInvsortCommand(Commands.CommandSelection.INTEGRATED)
                .getChild("sortType");

        Assertions.assertNotNull(sortType.getChild("NAME"));
        Assertions.assertNull(sortType.getChild("name"));
    }

    @Test
    public void priorityCommandExposesListManagementActions() {
        CommandNode<CommandSourceStack> priority = registeredInvsortCommand(Commands.CommandSelection.INTEGRATED)
                .getChild("priority");

        assertHasChildren(priority, "list", "add", "set", "remove", "move", "clear");
        assertExecutable(priority.getChild("list"));
        assertExecutable(priority.getChild("clear"));
        assertExecutable(priority.getChild("remove").getChild("index"));
    }

    @Test
    public void priorityAddAndSetUseLowercasePositionsAndGreedyMatchExpressions() throws CommandSyntaxException {
        CommandNode<CommandSourceStack> priority = registeredInvsortCommand(Commands.CommandSelection.INTEGRATED)
                .getChild("priority");

        assertHasChildren(priority.getChild("add"), Arrays.stream(SortPriorityPosition.values())
                .map(SortPriorityPosition::configValue)
                .toArray(String[]::new));
        Assertions.assertNull(priority.getChild("add").getChild("FIRST"));

        CommandNode<CommandSourceStack> addMatch = priority.getChild("add")
                .getChild("first")
                .getChild("match");
        Assertions.assertEquals("minecraft:stone | minecraft:granite", parseArgument(addMatch, "minecraft:stone | minecraft:granite"));
        assertExecutable(addMatch);

        CommandNode<CommandSourceStack> setIndex = priority.getChild("set").getChild("index");
        assertOneBasedIndex(setIndex);
        assertExecutable(setIndex.getChild("last"));
        assertExecutable(setIndex.getChild("last").getChild("match"));
    }

    @Test
    public void priorityMoveUsesOneBasedIndexAndDirectionLiterals() throws CommandSyntaxException {
        CommandNode<CommandSourceStack> moveIndex = registeredInvsortCommand(Commands.CommandSelection.INTEGRATED)
                .getChild("priority")
                .getChild("move")
                .getChild("index");

        assertOneBasedIndex(moveIndex);
        assertHasChildren(moveIndex, "up", "down");
        assertExecutable(moveIndex.getChild("up"));
        assertExecutable(moveIndex.getChild("down"));
    }

    @Test
    public void dedicatedRegistrationIncludesAdminCommands() {
        CommandNode<CommandSourceStack> admin = registeredInvsortCommand(Commands.CommandSelection.DEDICATED)
                .getChild("admin");

        Assertions.assertNotNull(admin);
        assertHasChildren(admin, "nosort", "hidebutton", "reload", "remote");
    }

    @Test
    public void adminCommandsExposeExpectedActions() {
        CommandNode<CommandSourceStack> admin = registeredInvsortCommand(Commands.CommandSelection.DEDICATED)
                .getChild("admin");

        assertHasChildren(admin.getChild("nosort"), "add", "remove", "list");
        assertHasChildren(admin.getChild("hidebutton"), "add", "remove", "list");
        assertExecutable(admin.getChild("reload"));
        assertHasChildren(admin.getChild("remote"), "set", "clear", "show");
        assertExecutable(admin.getChild("remote").getChild("clear"));
        assertExecutable(admin.getChild("remote").getChild("show"));
    }

    @Test
    public void adminRemoteSetAcceptsOneQuotedStringArgument() throws CommandSyntaxException {
        CommandNode<CommandSourceStack> set = registeredInvsortCommand(Commands.CommandSelection.DEDICATED)
                .getChild("admin")
                .getChild("remote")
                .getChild("set");

        CommandNode<CommandSourceStack> url = set.getChild("url");

        Assertions.assertEquals("https://example.com/config.json", parseArgument(url, "\"https://example.com/config.json\""));
        assertExecutable(url);
    }

    @Test
    public void allSelectionAlsoIncludesDedicatedAdminCommands() {
        CommandNode<CommandSourceStack> invsort = registeredInvsortCommand(Commands.CommandSelection.ALL);

        Assertions.assertNotNull(invsort.getChild("admin"));
    }

    //? if >= 26.4 {
    @Test
    public void playersCanSortAndOnlyOperatorsHaveAdminAccessByDefault() {
        CommandNode<CommandSourceStack> invsort = registeredInvsortCommand(Commands.CommandSelection.DEDICATED);
        CommandNode<CommandSourceStack> admin = invsort.getChild("admin");
        CommandSourceStack player = new CommandSourceStack(CommandSource.NULL, Vec3.ZERO, Vec2.ZERO,
                null, LevelBasedPermissionSet.ALL, Component.literal("Player"), null);
        CommandSourceStack operator = player.withPermission(LevelBasedPermissionSet.GAMEMASTER);

        Assertions.assertTrue(invsort.getChild("sort").canUse(player));
        Assertions.assertFalse(admin.canUse(player));
        Assertions.assertFalse(admin.getChild("reload").canUse(player));
        Assertions.assertTrue(admin.canUse(operator));
        Assertions.assertTrue(admin.getChild("reload").canUse(operator));
    }

    @Test
    public void dedicatedCommandTreeInitializes() {
        Assertions.assertDoesNotThrow(() -> new Commands(dispatcher -> CommandRegistry.register(
                dispatcher, CommandBuildContext.simple(FeatureFlags.DEFAULT_FLAGS), Commands.CommandSelection.DEDICATED)));
    }

    //? if neoforge {
    /*@Test
    public void neoForgeChildPermissionExposesOnlyTheGrantedAdminCommand() {
        CommandNode<CommandSourceStack> admin = registeredInvsortCommand(Commands.CommandSelection.DEDICATED).getChild("admin");
        Permission granted = Permission.Atom.create(Identifier.fromNamespaceAndPath("inventorysorter", "command.admin.remote.show"));
        CommandSourceStack player = new CommandSourceStack(CommandSource.NULL, Vec3.ZERO, Vec2.ZERO,
                null, LevelBasedPermissionSet.ALL.union(granted::equals), Component.literal("Player"), null);

        Assertions.assertTrue(admin.canUse(player));
        Assertions.assertTrue(admin.getChild("remote").getChild("show").canUse(player));
        Assertions.assertFalse(admin.getChild("reload").canUse(player));
    }
    *///?}
    //?}

    private static CommandNode<CommandSourceStack> registeredInvsortCommand(Commands.CommandSelection selection) {
        CommandDispatcher<CommandSourceStack> dispatcher = new CommandDispatcher<>();
        CommandBuildContext buildContext = CommandBuildContext.simple(
                /*? if < 26.4 {*/ /*RegistryAccess.EMPTY, *//*?}*/ FeatureFlags.DEFAULT_FLAGS);

        CommandRegistry.register(dispatcher, buildContext, selection);

        CommandNode<CommandSourceStack> invsort = dispatcher.getRoot().getChild("invsort");
        Assertions.assertNotNull(invsort);
        return invsort;
    }

    private static void assertToggleCommand(CommandNode<CommandSourceStack> command) {
        assertExecutable(command);
        assertHasChildren(command, "on", "off");
        assertExecutable(command.getChild("on"));
        assertExecutable(command.getChild("off"));
    }

    private static void assertOneBasedIndex(CommandNode<CommandSourceStack> node) throws CommandSyntaxException {
        Assertions.assertEquals(1, parseArgument(node, "1"));
        Assertions.assertThrows(CommandSyntaxException.class, () -> parseArgument(node, "0"));
    }

    private static Object parseArgument(CommandNode<CommandSourceStack> node, String input) throws CommandSyntaxException {
        ArgumentCommandNode<?, ?> argument = Assertions.assertInstanceOf(ArgumentCommandNode.class, node);
        StringReader reader = new StringReader(input);
        //? if >= 26.4 {
        var parser = Assertions.assertInstanceOf(SerializableArgument.ContextFree.class, SerializableArgument.unwrapOrThrow(argument.getType()));
        //?} else {
        /*var parser = argument.getType();
        *///?}
        Object value = parser.parse(reader);
        Assertions.assertFalse(reader.canRead(), "Expected the argument to consume all input");
        return value;
    }

    private static void assertExecutable(CommandNode<CommandSourceStack> command) {
        Assertions.assertNotNull(command);
        Assertions.assertNotNull(command.getCommand(), () -> command.getName() + " should be executable");
    }

    private static void assertHasChildren(CommandNode<CommandSourceStack> command, String... expectedChildren) {
        Set<String> actualChildren = command.getChildren().stream()
                .map(CommandNode::getName)
                .collect(Collectors.toSet());

        Assertions.assertTrue(actualChildren.containsAll(Set.of(expectedChildren)),
                () -> "Expected children " + Set.of(expectedChildren) + " but found " + actualChildren);
    }
}
