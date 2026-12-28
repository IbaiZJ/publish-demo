# Versioning

## Scheme

The three packages follow [Semantic Versioning](https://semver.org) and always have the same version, because they are published together.

| Part | It increases when | Example in this library |
|------|-------------------|-------------------------|
| MAJOR | Code that uses the library may stop working | `calculate` is renamed or needs another parameter |
| MINOR | There is something new, and the existing code still works | A new method that also returns the number of late days |
| PATCH | A bug is fixed | Day 14 was charged by mistake |

A change in the amount of the fee is MAJOR. The code still compiles, but it returns a different result.

## Channels

| Channel | Created by | Version | Who uses it |
|---------|------------|---------|-------------|
| dev | Each push to `main` | `1.1.0-dev.57`: the next MINOR version and the number of the workflow run | Developers |
| rc | Tag `v1.1.0-rc.1` | `1.1.0-rc.1` | Acceptance tests |
| release | Tag `v1.1.0` | `1.1.0` | Everybody |

The three channels are published in GitHub Packages. A pull request never publishes anything.

The script [version.sh](../.github/scripts/version.sh) calculates the version. A tag with another format, such as `v1.1`, stops the pipeline.

## Fixed and moving names

| Name | Can it change? |
|------|----------------|
| Any version: `1.1.0`, `1.1.0-rc.1`, `1.1.0-dev.57` | No. A mistake is corrected with a new version |
| Git tags `v*` | No. A ruleset does not allow moving or deleting them |
| npm tags `dev`, `next` and `latest` | Yes. They point to the newest version of their channel |

An application must use an exact version. The moving names are only for trying the newest one.

## Who can create a release

Only the owner of the repository. Pushing a `v*` tag needs write access, and no one else has it.

## Known limitation

After the tag `v1.3.0-rc.1`, the script gives `1.4.0-dev.N` to the next development build, although `1.3.0` has not been released yet. The version should still be `1.3.0`.
