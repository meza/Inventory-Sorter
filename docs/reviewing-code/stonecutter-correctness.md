# Stonecutter correctness

## Match conditions to dependency versions

Use Stonecutter version conditions whenever shared code needs to vary by dependency version. For Minecraft API changes,
use the target's Minecraft version. For other dependencies, use a named Stonecutter predicate target set to the same
dependency version the build uses for that target. Verify that every affected version and loader selects the expected
branch.
[Stonecutter conditions reference](https://stonecutter.kikugie.dev/wiki/v2/reference/syntax/conditions)

## Put the newest supported branch first

Start each version chain with the branch for the newest supported version. Put branches for older versions below it in
descending order so the current path is the first one readers see. Stonecutter selects the first matching branch, so
check that each older version still reaches the intended branch.

## Keep signature changes in the source

Limit shared `replacements` blocks in [build.gradle.kts](../../build.gradle.kts) to simple substitutions such as import
changes and class or function renames. Use Stonecutter conditional comments at affected declarations or call sites when
a function signature changes. Arguments and local variable names can vary between call sites. Keeping the versioned code
at each site makes those differences visible and avoids a build-wide substitution that depends on local names.
[Stonecutter replacements reference](https://stonecutter.kikugie.dev/wiki/v2/reference/syntax/replacements)

## Check recent Stonecutter changes

For each Stonecutter review, identify the plugin version the build uses and check the upstream changelog for relevant
new features and changes. Consult the reference for the applicable version and verify that the change uses the most
appropriate Stonecutter mechanism available to the project. [Stonecutter changelog](https://stonecutter.kikugie.dev/blog/changes/)
