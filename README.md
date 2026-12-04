# Build PupCraft on GitHub (no local setup)

Needs your mod's SOURCE project (the one with build.gradle and gradlew), not just the jar.

1. Create a GitHub repo and push your project source to it.
2. Copy `.github/workflows/build.yml` from this folder into the same path in your repo.
3. Unzip `pupcraft-patch-v2.zip`, rename the inner folder to `patch-v2`, and put it in the repo root.
   The workflow copies it into src/main automatically.
4. Do the 5 small edits in INSTALL.md (registry init, renderer, creative tab, pose mixin, lang lines).
   These touch your own files, so they can't be automated.
5. Push. Open the repo's Actions tab, pick the run, and download the `pupcraft-jar` artifact.
6. Put the jar from build/libs in your NeoForge mods folder (Minecraft 1.21.11).

If the build fails, open the failed step in Actions, copy the error text here, and I'll fix it.
