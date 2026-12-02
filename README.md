

# JavaBuddy

Console-based system maintenance tool for Windows and macOS. Built by SpiderX.
Java 25 (Temurin), Maven, no external dependencies, single package: `javabuddy`.

Run from NetBeans (Main.java) or:

    mvn compile exec:java -Dexec.mainClass=javabuddy.Main

Features: system info, memory monitor + GC demo, temp cleanup, DNS flush,
process list, disk info, Windows SFC, scheduled cleanup (background thread).
