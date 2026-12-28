# publish-demo

[![publish-packages](https://github.com/IbaiZJ/publish-demo/actions/workflows/publish-packages.yml/badge.svg)](https://github.com/IbaiZJ/publish-demo/actions/workflows/publish-packages.yml)

Practice repository for Lab 8 of Applied DevOps: versioning and publishing packages.

It contains the same small library in three languages. The library calculates the late fee of LendIt: 0.50 per day after 14 days, up to 10.00.

| Folder | Language | Package |
|--------|----------|---------|
| `dotnet-lib/` | C# | `LendIt.Pricing` (NuGet) |
| `java-lib/` | Java | `hr.lendit:lendit-pricing` (Maven) |
| `js-lib/` | JavaScript | `@ibaizj/lendit-pricing` (npm) |

## Tests

```bash
dotnet test dotnet-lib/tests/LendIt.Pricing.Tests
cd java-lib && ./mvnw test
cd js-lib && npm test
```

The projects in `consumers/` install the published packages.

## Versions

The version comes from the Git tags, and nobody writes it by hand. The rules are in [docs/versioning.md](docs/versioning.md).
