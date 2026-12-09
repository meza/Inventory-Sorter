# Reviewing code

Use every guide that applies to the change.

- When reviewing tests, apply the [test coverage guidance](../../CONTRIBUTING.md#test-coverage).
- For changes that materially affect architecture, including ownership boundaries, dependencies, or data and control
  flows, read the [architectural fitness guide](architectural-fitness.md).
- For changes to Stonecutter configuration, version conditions, replacements, or dependency versions that affect shared
  source compatibility, read [Stonecutter correctness](stonecutter-correctness.md).

## Architectural fitness priorities

Prioritize these qualities in order.

- Simplicity
- Readability
- Composability
- Maintainability
- Single responsibility

Use clean code principles and established software architecture patterns to assess the change.
