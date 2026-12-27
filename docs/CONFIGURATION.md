# Configuration

Open Firefly Grove from the TV launcher and use the remote to choose habitat, density, flight speed, and glow color. Settings are stored locally and take effect when the screensaver starts. Each choice supports Random. The separate randomize-all control selects new values for the original four options at every start.

| Setting | Choices | Default |
| --- | --- | --- |
| Habitat | Woodland, Meadow, Riverbank, Random | Woodland |
| Firefly density | A few, A handful, Many, A ton, Schools, Random | A handful |
| Flight speed | Slow, Natural, Quick, Random | Natural |
| Glow color | Amber, Lime, Aqua, Random | Amber |
| Glow bloom | Subtle, Natural, Luminous | Natural |
| Moonlight exposure | Dark, Natural, Bright | Natural |
| Moving ground mist | Off, Soft, Dense | Soft |
| Nearby wing detail | Visible, Hidden | Visible |
| Frame rate | 24 fps, 30 fps, 60 fps | 30 fps |
| Randomize original options | On, Off | Off |

The background is a bundled still photograph. Insects and mist animate live. Bloom changes halo spread. Exposure changes the habitat brightness. Near insects have optional wing detail. Choose 24 fps if a slower TV struggles to maintain the default 30 fps. A 60 fps selection requests a shorter frame interval and depends on the TV hardware.

The new provider keys are `bloom` and `exposure` (`low`, `natural`, `high`), `mist` (`off`, `soft`, `dense`), `wings` (`visible`, `hidden`) and `frame_rate` (`24`, `30`, `60`). The original randomize toggle affects habitat, density, flight and color. New controls stay at their explicit values.

The exported provider is `com.jeremykenedy.fireflygrove.settings`:

- `content://com.jeremykenedy.fireflygrove.settings/schema` describes setting keys, labels, defaults, choices, and random support.
- `content://com.jeremykenedy.fireflygrove.settings/settings` returns the saved key-value pairs.
- Update a setting by writing `key` and `value` to the settings URI. Invalid values are rejected.

The provider lets a host app discover these options. The current Fire TV UI picker does not yet include a generic editor for third-party screensaver settings.
