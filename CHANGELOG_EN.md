# Changelog

## 1.0.2

- Fixed long Lore being split into additional lines before scaling on Fabric 26.4.1 when Stfu is installed. Original lines are now preserved at the final text-splitting call.
- Applied the same anti-wrapping fix to Fabric 26.3, Fabric 26.4 and NeoForge 1.21.1, including compatibility with other mods that split tooltip text before rendering.
- Fixed Mixin injection failures and startup crashes on Fabric 26.4 and 26.4.1 caused by the changed tooltip method signature.
- Updated tooltip height calculation for the new extra-line-spacing parameter to keep scaling accurate.
- Added GitHub Actions builds for all supported versions and JAR artifact uploads.
- Unified Fabric 26.4 and 26.4.1 into `scale-tooltips-fabric-26.4.x-1.0.2.jar`, with Minecraft support declared as `>=26.4 <26.5`.
- Compute final tooltip coordinates after the positioner returns, preventing Stfu from pinning long tooltips to the screen edge using their unscaled dimensions and restoring mouse tracking and edge clamping.
