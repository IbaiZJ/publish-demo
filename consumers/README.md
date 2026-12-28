# Consumers

Two small applications that install the published library. GitHub Packages always asks for a token, even for public packages, so the variable `GITHUB_TOKEN` needs one with the permission `read:packages`.

The scripts install the stable version and the test versions, and show which one they received:

```bash
docker run --rm -e GITHUB_TOKEN -v "${PWD}/consumers/js:/src:ro" node:24-alpine sh /src/try.sh
docker run --rm -e GITHUB_TOKEN -v "${PWD}/consumers/dotnet:/src:ro" mcr.microsoft.com/dotnet/sdk:10.0 sh /src/try.sh
```
