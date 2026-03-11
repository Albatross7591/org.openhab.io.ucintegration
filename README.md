# UC Remote Integration

![Unfolded Circle logo](https://support.unfoldedcircle.com/hc/theming_assets/01HZPD64SQSVSAZ60M8V2235YP)
The UC Remote Integration is a System Integration service. This service is used to expose openHAB items to the Unfolded Circle remotes (https://unfoldedcircle.com/) and to controle items with the Unfolded Circle remotes.

This UC Remote Integration works together with UC Remote Binding (https://github.com/Albatross7591/org.openhab.binding.ucremote).
The UC Remote Binding is used to discover remotes and docks, get information of remotes and docks and to control settings, activities and profiles.
The UC Remote Integration is used to expose openHAB items to the UC remotes and to controle them with the UC remotes.

## Discovery

The service supports the openHAB mDNS broadcast function. But enabling it will result in showing multiple integrations on remote, but none is working. (it looks like this is a openHAB issue)

# Install and Configuration

## OpenHAB:

1. Download the binding and the system integration
2. Install both files (1) binding (for controlling remote settings and starting activities) and (2) system integration (for controlling openHAB items with the UC remote) in the openHAB addon folder.
3. Install UC remote(s) with the binding (discover and add them), if you want to control UC dock(s) with openHAB add them too (not necessary)
4. Enter PIN for each remote to get a API key for that remote
5. Open openHAB UC remote integration configurator in browser ```<openhab IP:port>/uc/settings/```
6. Click on 'Install integration' for each remote to install the integration on that remote.
![Install](doc/install.png)


### Configuring in openHAB 
Before UC remotes can control OH items, UC entities need to be configured. The UC Remote integration offers a web interface for this: ```<openhab IP:port>/uc/settings/```
1. Open in browser ```<openhab IP:port>/uc/settings/```
2. Configure items as entities to make them available for UC remotes

The UC Remote integration depends on metadata stored with openHAB items to generate Entities for the UC remote. The web interface will store the correct metadata. You change metadata also manually. When doing so it is possible to misconfiguring the items. Deleting the metadata and starting over again will solve this.

### Items and Entities

An item is used within openHAB (for controlling things: switch light on or off). Entities are used on the UC remote.

### Simple Entity vs Advanced Entity

Configuring an item as a simple entity will configure an entity (like a switch). With the UC you can control the specific item (for a switch ON/OFF). This is a simple/easy way to make items available on the UC remote. But advanced configuration options are not possible.
![Simple entity](doc/simple_entity.png)

### Advanced Entity

An openHAB Groupitem can be configures as an advanced entity. Member items of that groupitem can be configured as features of the entity (understanding entity / features see UC documentation: https://github.com/unfoldedcircle/core-api/tree/main/doc/entities).

For example a light can be powered on/off, dimmed, colored, cold/warm light. Configuring an openHAB groupitem as an advanced entity Light.
![Advanced entity](doc/advanced_entity.png)
Each of these features (on/off, dim, color, cold/warm light) can be assigned to a (different) items.
![Feature](doc/advanced_entity_feature.png)

Other example, configure a openHAB groupitem as a Mediaplayer entity and assign items with title, artist, image(url), album  (etc) as feature 'Media title', 'Media artist', 'Media image' 'Media album'. Assign a playeritem as feature to add player control to the advanced entity.
With an advanced entity you customize UC Entities to your needs.


## Configuring UC Remotes
 
> **Tip:** to see entities, you first have to configure them in openHAB UC remote integration configurator!

For each remote:

1. Open UC configurator in a browser ```<UC remote IP>``` 
2. Go to Integration (topmenu) and click ```openHAB``` integration 
3. Select Entities for the remote
4. 'Customise your remote': add entities to pages to control them
5. Add entities to activities to use them within activities

# Additional

### Voice assistant

When one (or more) STT (speech-to-text) add-ins are installed, these STTs are made available to the UC remote. This service has no logic (like HLI) for processing voice control. It only relays the audio stream to a STT. 
For using voice control in openHAB see https://www.openhab.org/docs/concepts/audio.html and https://dantalion.nl/2025/05/17/openhab-local-voice-control.html. For configuring voice controle on the remote see https://support.unfoldedcircle.com/hc/en-us/articles/24061019101596-Using-Voice-Assistants.

### Docks

The UC Remote Binding can discover UC docks and can add it as a openHAB thing. When (1) creating a openHAB stringitem, (2) linking it to the IR command channel and (3) configuring this stringitem as an IR emitter in the openHAB UC remote integration configurator. The dock can be added to other UC remotes. (you can use a UC dock with multiple UC remotes!)

