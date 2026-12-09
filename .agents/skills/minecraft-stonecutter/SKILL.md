---
name: minecraft-stonecutter
description: Use before configuring, reviewing, upgrading, or troubleshooting KikuGie's Stonecutter Gradle plugin (dev.kikugie.stonecutter) for Minecraft mods. Check official versioned docs and changelogs for project nodes, multi-loader builds, active versions, preprocessing, and Gradle tasks.
---

# Minecraft Stonecutter

Establish which Stonecutter release governs the build before advising or making changes.

## Establish the project context

Read repository guidance and trace `dev.kikugie.stonecutter` to its governing
version declaration in the Gradle settings, plugin management, version catalog,
or shared build logic. Inspect the task-relevant controller script, Gradle
wrapper, build scripts, and CI tasks.

Record the plugin version separately from the active and affected Minecraft
versions, loaders, and node names. If a version declaration is missing, dynamic,
or conflicting, establish the resolved plugin version from project evidence.
For a new setup or upgrade, verify the proposed version in the repository the
build uses before recommending it.

## Research from official sources

1. Find the relevant topics in the [Stonecutter wiki](https://stonecutter.kikugie.dev/)
   or under `docs/wiki/` in the
   [official docs repository](https://codeberg.org/stonecutter/docs).
2. Resolve a docs revision that covers the project's release line to a commit
   SHA. Read the full relevant raw pages and any files referenced by `@versions`
   directives whose ranges cover the plugin release. Use
   `https://codeberg.org/stonecutter/docs/raw/commit/<commit-sha>/<path>`.
3. Read the relevant release entries in `changelogs/` at that docs revision.
   For upgrades, establish both versions and check the changelog and migration
   guidance across the whole range for breaking changes and prerequisites.
4. Check published versions in the
   [Gradle Plugin Portal](https://plugins.gradle.org/plugin/dev.kikugie.stonecutter)
   or the project's configured upstream Maven repository. If the docs or
   changelog leave a version-specific question open, inspect the exact release's
   source archive from the publishing repository or a verified matching revision
   in the [official plugin source](https://codeberg.org/stonecutter/stonecutter).
   Treat a release-line branch as context until its commit is tied to the exact
   release.

If sources disagree, check the resolved version and local configuration. State
any remaining evidence gap and pause the affected version-sensitive decision.

## Apply changes and keep references current

Use the project's Gradle wrapper and task conventions. Verify the affected
nodes with the narrowest check that exercises the changed behavior. If you
switch the active node, inspect the resulting source and controller changes and
confirm the final active node matches the intended state.

When an official lookup yields a reusable reference and the skill files are
within the authorized write scope, add or refresh its entry below. Link to the
verified official file or section at a commit SHA. Include the applicable
release line when needed and remove stale duplicates. Recheck applicability
against the governing version before using a saved link.

## Self-verification

- Record the governing plugin version, affected targets, and official pages,
  changelog entries, and source revisions used.
- Confirm that the relevant syntax and behavior apply to that plugin version.
- Record the targeted check and its result for each affected node or task.
