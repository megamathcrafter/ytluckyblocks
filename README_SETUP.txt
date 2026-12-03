YT LUCKY BLOCKS -> NeoForge 1.21.1  (complete port)

If you already did an earlier step: delete src/main/java/thvardhan/ and src/main/resources/assets/ytluckyblocks in your
repo, then copy this zip's contents into the repo root (it replaces everything).

First time:
1. In gradle.properties set:  mod_id=ytluckyblocks   mod_name=YouTuber's Lucky Blocks   mod_group_id=thvardhan.ytluckyblocks
   (leave the template's NeoForge / plugin version lines alone)
2. Delete the template's example code under src/main/java and any example assets/lang. Keep src/main/templates.
3. Copy this zip's contents into the repo root. Commit + push.
4. GitHub > Actions > "Build mod" > download "mod-jar". Put it in a NeoForge 1.21.1 mods folder.

Test: two creative tabs (blocks+swords, armor). Break a lucky block, step on the lucky pressure plate.
If the build fails, send me the red error text from the Actions log. Read SUBSTITUTIONS_AND_NOTES.txt for details.
