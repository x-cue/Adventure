package me.xcue.mobs

enum class SpawnMethod {
    /**
     * Basic spawning method. Spawns a group of that mob-type
     */
    GROUP,

    /**
     * Has a chance to add a single mob to ANY group of mobs spawning
     */
    ADD_SINGLE,

    /**
     * Has a chance to override a single mob from ANY group of mobs spawning
     */
    OVERRIDE_SINGLE
}