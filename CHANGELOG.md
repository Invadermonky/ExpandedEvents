# Changelog
## 1.3.6
### Added
- Added `getArrowStack()` to `PlayerPickupArrowEvent` to return the arrow contained in the arrow entity

---

## 1.3.5
### Added
- Added `PlayerPickupArrowEvent` used to control pickup logic when the player comes in contact with a motionless arrow entity
### Changed
- Renamed `FindTotemOfUndyingEvent` to `TotemOfUndyingLocateEvent` to standardize event names

---

## 1.3.4
### Added
- Added `FindTotemOfUndyingEvent` used to search for other possible locations for the totem of undying
- Added `TotemOfUndyingActivationEvent` used to modify Totem of Undying activation behavior

---

## 1.3.3
### Added
- Added `GenerateEnchantmentListEvent#getPlayer()` to access player directly
### Changed
- Modified several ContainerEnchantment mixins for EnchantmentControl compatibility
- `GenerateEnchantmentListEvent` event now extends `PlayerEvent` instead of `BlockEvent`
### Fixed
- Fixed `GenerateEnchantmentListEvent` where the event could modify an unmodifiable list
- Fixed `PlayerShieldDisabledEvent` so it now fires on projectile or indirect blockable damage
- Fixed `LivingBlockDamageEvent` applying 1 additional point of durability damage to shields

---

## 1.3.2
### Added
- Enchanting Table Lapis Lazuli slot now supports Container Items
### Changed
- Changed `ContainerEnchantmentMixin#modifyEnchantmentResetValue()` injection point to improve compatibility
### Fixed
- Fixed issue causing full stacks of lapis to be consumed when enchanting items

---

## 1.3.1
### Added
- Added `getXpSeed()` method to `GenerateEnchantmentListEvent`

---

## 1.3.0
### Added
- Added `GenerateEnchantmentListEvent`
- Added registry for enchanting reagent items

---

## 1.2.3
### Fixed
- Fixed some edge case scenarios were items utilizing the `iBauble` item capability were not recognized by the bauble attribute handler.

---

## 1.2.2
### Fixed
- Fixed loading crash when baubles is not installed

---

## 1.2.1
### Fixed
- Fixed crash when other mods manually modify attribute values

---

## 1.2.0
### Added
- Added `LivingBlockDamageEvent`
- Added `PlayerShieldDisabledEvent`
- Added registry for valid mushroom soils

---

## 1.1.1
### Fixed
- Fixed mixin refmap issue

---

## 1.1.0
### Added
- Added `BaubleAttributeModifierEvent`
- Added `ItemAttributeModifierEvent`
- Added `IAttributeBauble` interface for easier attribute bauble creation

---

## 1.0.0
- Initial Release