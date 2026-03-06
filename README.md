# Chicken Laying Rework

Chicken Laying Rework changes how chickens produce eggs in Minecraft.

Instead of automatically dropping eggs on the ground, chickens become **ready to lay** and the player must **right-click the chicken** to collect the egg.

The goal is to make egg collection feel more intentional while keeping vanilla mechanics simple and intuitive.

---

## Features

- **Manual egg collection**
    - Chickens no longer drop eggs automatically.

- **Ready-to-lay visual state**
    - When a chicken is ready to lay an egg, its texture changes.

- **Right-click harvesting**
    - Right-click a ready chicken with an empty hand to collect the egg.

- **Vanilla-friendly**
    - No new items, blocks, or recipes.
    - Works with existing chickens and farms.

---

## How It Works

1. Chickens internally prepare an egg over time (like vanilla).
2. When ready, the chicken changes its appearance.
3. Right-click the chicken with an empty hand to collect the egg.
4. The egg timer resets and the cycle repeats.

---

## Compatibility

- Designed to be lightweight and vanilla-friendly.
- Does not add new entities or blocks.
- Should work with most mods unless they heavily modify chicken behavior.
