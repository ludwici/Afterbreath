# Afterbreath

Minecraft 1.21.1 prototype. Die in survival/adventure, respawn normally as a ghost, and walk to within 4 blocks of your death location in the same dimension to revive automatically. Death drops and experience follow vanilla rules. The ghost cannot attack, use items/blocks, or collect dropped items/XP. Ghost state survives disconnects and server restarts. Operators can use `/afterbreath revive <player>` if a death location is unreachable. Hardcore is not modified.

Build with Java 21 and Gradle 8.14.3 using `gradle build`. CI uploads the production JAR. Install on both client and server for testing. No Architectury.

Prototype: spectral appearance uses vanilla glowing; no custom rendering, corpse storage, or special handling for inaccessible terrain yet.
