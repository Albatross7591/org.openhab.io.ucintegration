# Changelog

## 0.2.0 - 2026-12-30

### Fixed
- New remotes don't show in openHAB configurator
- Sensor not showing mapped values on remote
- Missing states and commands for unlinked items
- Other small bug fixes

### Added
- Webview Entity (requires firmware 2.14.0)
- Number Entity (requires firmware 2.13.0)
- Simple support Media browsing (requires firmware 2.9.0)
- Setup Webview entity (basic changes can be done on remote it self)

### Changed
- Values for Select Entity can be selected individualy

### Known issues
- This release will only work with openHAB v5.2 or earlier (not with v5.3.x!)
- mDNS discovery of openHAB integration fails (perform manual setup via openHAB configurator, see [here](https://community.openhab.org/t/unfolded-circle-remote-two-and-3-binding-and-system-integration/168770))


## 0.1.0 - 2026-03-11
First release

### Known issues
- mDNS discovery of openHAB integration fails (perform manual setup via openHAB configurator, see [here](https://community.openhab.org/t/unfolded-circle-remote-two-and-3-binding-and-system-integration/168770))
