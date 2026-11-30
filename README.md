# Pi Terminal Agent

Adds **Pi** to the native **Terminal → AI Agents** dropdown in IntelliJ Platform IDEs (IntelliJ IDEA, WebStorm, PyCharm, and others) on the 2026.2 build line with the JetBrains Terminal plugin enabled. It uses the existing `pi` executable from `PATH` (or `~/.local/bin` on macOS/Linux). It does not install Pi or change its settings. The menu only shows Pi when the Terminal can locate the executable.

## Install

In your IDE, open **Settings → Plugins → ⚙ → Manage Plugin Repositories…** and add:

```text
https://raw.githubusercontent.com/Wain-PC/pi-terminal-agent/main/updatePlugins.xml
```

The custom repository requires anonymous access to both the index and the release ZIP. If this GitHub repository is private, download `pi-terminal-agent.zip` from GitHub Releases while signed in and use **Install Plugin from Disk…** instead.

Once the index is accessible, search for **Pi Terminal Agent** under **Marketplace**, install it, and restart.

Open **Terminal → AI Agents → Pi**. The separate Pi Agent Launcher plugin is not required.

## Build

Run `./build.sh` on macOS or Linux with a 2026.2 IntelliJ Platform IDE, the Gradle 9.6.1 distribution (used for its Kotlin compiler), a JDK's `jar` on `PATH`, and `zip`. The script smoke-tests the packaged provider and writes `build/pi-terminal-agent.zip`.

- Set `IDE_HOME` to the IDE installation directory on Linux or the app's `Contents` directory on macOS. Defaults to `/Applications/IntelliJ IDEA.app/Contents`.
- Set `GRADLE_LIB` to the Gradle distribution's `lib` directory if not using Homebrew Gradle.

JetBrains marks this provider API internal. The plugin descriptor limits compatibility to build line 262; recheck the API before expanding it.

## Release

GitHub Actions builds and tests pull requests, pushes to `main`, and version tags using a pinned IntelliJ IDEA SDK. To release, make sure `resources/META-INF/plugin.xml` has the intended version, then tag that commit and push the tag (for example, `git tag v0.1.0 && git push origin v0.1.0`). A matching tag publishes a GitHub Release with `pi-terminal-agent.zip` attached. The ZIP is not tracked in Git. After publishing, update `updatePlugins.xml` on `main` with the new version, matching IDE build range, and release ZIP URL so IDEs can pick up the update.
