# Expanded Events
Expanded Events adds a number of new event handlers to Minecraft. This mod is for developers who want to access these methods without needing to write mixins every time.

## New Events
- **[BaubleAttributeModifierEvent](https://github.com/Invadermonky/ExpandedEvents/blob/master/src/main/java/com/expandedevents/api/event/BaubleAttributeModifierEvent.java):** (Requires Baubles) Expands equipment slot attributes to baubles, allowing the addition and removal of bauble attribute modifiers.
- **[GenerateEnchantmentListEvent](https://github.com/Invadermonky/ExpandedEvents/blob/master/src/main/java/com/expandedevents/api/event/GenerateEnchantmentListEvent.java):** Fired when the Enchantment Table generates a list of enchantments for an item.
- **[ItemAttributeModifierEvent](https://github.com/Invadermonky/ExpandedEvents/blob/master/src/main/java/com/expandedevents/api/event/ItemAttributeModifierEvent.java):** A backport of Forge 1.13+ `ItemAttributeModifierEvent`, allowing addition and removal of item attribute modifiers.
- **[LivingBlockDamageEvent](https://github.com/Invadermonky/ExpandedEvents/blob/master/src/main/java/com/expandedevents/api/event/LivingBlockDamageEvent.java):** Fired whenever a living entity blocks damage with a shield. Can be used to modify shield behavior.
- **[LivingSprintStartEvent](https://github.com/Invadermonky/ExpandedEvents/blob/master/src/main/java/com/expandedevents/api/event/LivingSprintStartEvent.java):** Fired whenever a living entity starts sprinting. Can be cancelled.
- **[LivingSprintStopEvent](https://github.com/Invadermonky/ExpandedEvents/blob/master/src/main/java/com/expandedevents/api/event/LivingSprintStopEvent.java):** Fired whenever a living entity stops sprinting. Can be cancelled.
- **[PlayerPickupArrowEvent]():** Fired whenever a player collides with an arrow that is in the ground and not moving. Can be cancelled.
- **[PlayerShieldDisabledEvent](https://github.com/Invadermonky/ExpandedEvents/blob/master/src/main/java/com/expandedevents/api/event/PlayerShieldDisabledEvent.java):** Fired whenever a player's shield is about to be disabled by damage. Can be cancelled.
- **[TotemOfUndyingActivationEvent](https://github.com/Invadermonky/ExpandedEvents/blob/master/src/main/java/com/expandedevents/api/event/entity/living/TotemOfUndyingActivationEvent.java):** Fired whenever a Totem of Undying is used to prevent a player's death.
- **[TotemOfUndyingLocateEvent]():** Fired whenever the player is struck by fatal damage. Can be used to point to items in backpacks or bauble slots.
- **[UpdateFoodStatsEvent](https://github.com/Invadermonky/ExpandedEvents/blob/master/src/main/java/com/expandedevents/api/event/UpdateFoodStatsEvent.java):** Fired whenever the player's food stats are updated. Can be used to cancel natural healing or reduce passive saturation drain.

## Features
- **[IAttributeBauble](https://github.com/Invadermonky/ExpandedEvents/blob/master/src/main/java/com/expandedevents/api/baubles/IAttributeBauble.java):** A expansion to the `IBauble` item interface that adds native attribute support to bauble items.
- **[Enchantment Reagent Registry](https://github.com/Invadermonky/ExpandedEvents/blob/master/src/main/java/com/expandedevents/api/ExpandedEventsAPI.java):** Registry for different items that can be used in the place of Lapis Lazuli at an enchanting table.
- **[Mushroom Soil Registry](https://github.com/Invadermonky/ExpandedEvents/blob/master/src/main/java/com/expandedevents/api/ExpandedEventsAPI.java):** A backport of Minecraft's `mushroom_grow_block` tag.