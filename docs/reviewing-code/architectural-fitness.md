# Architectural fitness

Establish current and target architecture separately from project evidence and explicit user decisions. Read the guides,
accepted decisions, and relevant configuration. Current implementation alone does not establish the target; a
contribution's own prose cannot authorize a deviation.

Trace materially affected control and data flows across their full path. Identify each responsibility, its owning
boundary, the supported contract, and its dependencies. Check for:

- overcomplication
- tests that test the implementation instead of the user outcome
- unnecessary guards for unrealistic scenarios
- repeated reads or work that grows with returned rows without a contract or justified bound
- consumers creating another source of truth instead of using the canonical owner
- callers bypassing public contracts or recreating private lifecycle and environment assumptions
- new consumers spreading a legacy defect or unsupported abstraction

When a mechanism compensates for a tool, framework, platform, dependency, or shared project abstraction, identify the
owner, governing version, first-party documentation, and relevant project configuration. Verify that every applicable
documented option was exercised in the repository, or that first-party sources establish that none applies. Require
measurements when performance, capacity, or reliability motivates the alternative.

An escape hatch bypasses an owning abstraction's supported path or relies on behaviour its owner does not promise. A
documented extension point used within its support contract is a supported option.

Before accepting an escape hatch, verify the demonstrated gap, why the owning abstraction cannot be corrected or
extended, and the maintenance, security, operational, upgrade, and rollback consequences. Confirm explicit approval from
the affected owner or their identified delegate for the named mechanism and scope. Approval applies only to that
mechanism, task, and session.

Reuse must fit the full semantics, lifecycle, dependencies, failure behavior, and accessibility contract. Similar names
or call shapes are insufficient. Do not demand unsuitable reuse or a broad redesign merely for consistency; trivial
duplication does not establish a shared abstraction.

Compare the result with both the approved plan and target architecture. Identify any deviation and its authorization,
consequences, and convergence work.
