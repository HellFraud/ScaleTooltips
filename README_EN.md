# Scale Tooltips

![Scale Tooltips cover](art/cover.png)

Some mods and servers give their custom items an entire novel's worth of Lore, leaving tooltips big enough to wreck your screen. Scale Tooltips shrinks the whole tooltip evenly so that its text, icons, and border all stay inside the window. Tooltips that already fit within the screen resolution are not scaled.

## Download

Choose the version you need from [Releases](https://github.com/HellFraud/ScaleTooltips/releases):

| Minecraft | Loader | Java | File |
| --- | --- | --- | --- |
| 1.21.1 | NeoForge 21.1.x | 21+ | `scale-tooltips-neoforge-1.21.1-1.0.1.jar` |
| 1.21.8 | Fabric Loader 0.16.9+ | 21+ | `scale-tooltips-fabric-1.21.8-1.0.1.jar` |
| 26.3 | Fabric Loader 0.20.1+ | 25+ | `scale-tooltips-fabric-26.3-1.0.1.jar` |
| 26.4 | Fabric Loader 0.20.1+ | 25+ | `scale-tooltips-fabric-26.4-1.0.1.jar` |
| 26.4.1 | Fabric Loader 0.20.1+ | 25+ | `scale-tooltips-fabric-26.4.1-1.0.2.jar` |

Drop the file into your client's `mods` folder. Fabric API is not required.

This is a client-side mod. It does nothing on servers.

## Building it yourself

Install JDK 25, then run this from the repository root:

```bat
build-all.bat
```

The builds will be collected in `dist`. If you only need one version, you can also go into its directory and run `gradlew.bat build`.

The five versions are separate Gradle projects because they use different mappings and tooltip rendering methods.

## How it works

Before drawing, the mod measures the tooltip's full width and height, including its border. It then uses the smaller of the window's horizontal and vertical scale ratios. Text, Lore, item components, and the border all share the same matrix transformation, so the contents are not shrunk while the border is left hanging outside the window.

Tooltips that already fit are kept at their original size.

## Credits

This feature is based on a modified version of the tooltip sizing and matrix transformation code from [NBT-Editor](https://github.com/mega12345mega/NBT-Editor). NBT-Editor is MIT-licensed, and the original copyright notice is retained in this project's `LICENSE`.

None of NBT-Editor's other features are included.

## Author and license

Author: **Hell_Fraud**  
License: [MIT](LICENSE)

The cover was drawn by AI, using image assets found on the internet.
