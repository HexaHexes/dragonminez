## Changeset

<!-- One logical change per PR. Split unrelated work into separate PRs. -->

## Issue

<!-- No tracking issue, no work: link the Bug / Feature / Investigation issue this PR lands. -->

Closes #

## Checklist

- [ ] This PR contains one logical changeset
- [ ] `./gradlew build` passes locally, including the JUnit suite
- [ ] New and changed logic has unit tests for the change and the code around it; a
      client-render or server-tick rule states its honest scope as "build green + in-game check"
- [ ] If this PR touches a mixin in the `client` array: `./gradlew runClient` launched once
      (CI never loads it - see `docs/mixin-rules.md`)
- [ ] Datagen output regenerated and committed with the provider change
      (`src/generated/resources`)
- [ ] Change is documented; README updated if user-facing
- [ ] No logs, `run/`, `hs_err_*`, or `crash-reports/` committed

## Breaking change

<!-- Tick only if this breaks backwards compatibility: datapack schema, item/NBT format, or
public API. CI uses this label to require that the next version bump raises major or minor,
never patch. -->

- [ ] This change is **breaking** - apply the `breaking` label before merge
