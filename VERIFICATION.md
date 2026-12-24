# Recovery verification · 2026-12-24

Reference local dev11 SHA-256 `8479b188ef944aef805a68eeb3863a5263c75c8c51e35403af4540ebcaefb583`.

A clean checkout built with OpenJDK 21 and Gradle 8.12.1 offline after caching Gradle. No dev10 or dev11 binaries were present in the build tree. The asset input was the original 1.3.3 bundle. The reference JAR was used outside that tree for comparison only.

| Run | Result |
|---|---|
| clean build, original bundle only | Passed. SHA-256 `fdfdc665be5a0b4ce2d0a836444c1e85d7ee56267121d5d5ae0a75f4cf68e4f1`. Old icon and its metadata field omitted. |
| localJar, same inputs plus legacy icon | Passed. SHA-256 `d063ad26f8abf7cfb16aba7c560fe377899b226bb876bf3936249ecd341fd1b4`. |
| Compare with icon | All 3,025 paths present. 3,004 identical entries. The other 21 classes match after parsing and re-emitting both sides with ASM 9.8 ClassNode and ClassWriter. |
| Isolated tests | Component preservation and slot reload, dimension isolation, rope replacement, 500 randomized balloon cases, 8 transaction outcomes passed. |

The legacy icon's SHA-256 is `dedc8b0d2d486e93f1760ffad768192c67c457f79fd45041310595453d6b354a`. Archive ordering, class serialization and compression affect hashes. The hashes above describe the tested environment.

To repeat the optional comparison with your own reference and icon, put ASM 9.8 and asm-tree 9.8 on the classpath. Use a semicolon as classpath separator on Windows.

```sh
java -cp "asm-9.8.jar:asm-tree-9.8.jar" tools/Compare.java reference.jar build/libs/FallenEden-Aeronautics-LeDok-dev11-local-uk.jar
```

Recovery used ASMifier 9.8 for the executable instruction sources, the dev11 patch sources for the final transformation, and Vineflower 1.11.1 for the readable snapshot. Decompilation can lose names and introduce control-flow artifacts. No Minecraft client, dedicated server or full modpack was launched during this recovery.
