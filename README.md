# Entity Culling x Aeronautics Fix

Makes [Entity Culling](https://modrinth.com/mod/entityculling) work with [Create Aeronautics](https://modrinth.com/mod/create-aeronautics) ships, and anything else built on [Sable](https://modrinth.com/mod/sable).

Without it, players and mobs riding a moving ship get left behind in mid-air when you are not looking at them, then vanish, or keep popping in and out. See [ryanhcode/sable#1107](https://github.com/ryanhcode/sable/issues/1107) and [tr7zw/EntityCulling#299](https://github.com/tr7zw/EntityCulling/issues/299).

## Why it happens

Entity Culling saves frame rate by skipping the client-side tick of entities you can't see. Sable moves entities that stand on a ship during that same tick. When the tick is skipped, the entity stays where it was while the ship flies on. Entity Culling then keeps culling it at the spot where it was left.

## What this mod does

Entities on a ship keep ticking, so they stay aboard. Entity Culling still decides whether they are drawn, so entities you can't see are still not rendered and you keep the frame rate gain.

For entities you can see, which is most of them, the extra check costs two field reads per tick.

## Requirements

- Minecraft 1.21.1, NeoForge
- Entity Culling 1.12.0 or newer
- Sable 2.0.0 or newer (comes with Create Aeronautics)

Client-side only. Servers don't need it, and players without it can still join.

## Building

```
./gradlew build
```

The jar ends up in `build/libs`.

## License

MIT
