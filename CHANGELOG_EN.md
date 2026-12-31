# Changelog

## 1.0.3

- Fixed long Lore being split into additional lines before scaling on Fabric 26.4.1 when Stfu is installed. Original lines are now preserved at the final text-splitting call.

## 1.0.2

- Fixed long Lore being wrapped to the window width before scaling on Fabric 26.4.1 when Stfu is installed. Original text lines are now preserved while the entire tooltip is scaled.

## 1.0.1

- Fixed Mixin injection failures and startup crashes on Fabric 26.4 and 26.4.1 caused by the changed tooltip method signature.
- Updated tooltip height calculation for the new extra-line-spacing parameter to keep scaling accurate.
