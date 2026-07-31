# Hero Tree Assets - Phase 1

## Files

    assets/
    └── tree/
        hero-tree.svg
        hero-tree-glow.svg
        hero-tree-mask.svg
        hero-tree-shadow.svg

## Layer Order

    hero-tree-shadow.svg
    hero-tree.svg
    hero-tree-glow.svg
    (hero-tree-mask.svg is referenced only by animation)

## ViewBox

All SVG assets use:

    viewBox="0 0 800 1000"

## IDs

### hero-tree.svg

-   `tree`
-   `trunk`
-   `branches`
-   `roots`
-   `nodes`

### hero-tree-glow.svg

Glow overlay matching the tree geometry.

### hero-tree-mask.svg

Mask for sap/energy flow animations.

### hero-tree-shadow.svg

Depth/shadow layer positioned beneath the tree.

## Implementation Notes

-   All files have transparent backgrounds.
-   Keep identical width and height for every layer.
-   Position every layer absolutely in the same container.
-   Do not scale layers independently.

## Next Phase

-   Particle assets
-   Industry nodes
-   CSS animations
-   GSAP timelines
