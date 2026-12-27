# Architecture

Firefly Grove uses a native Android Canvas view, DreamService, TV settings activity and exported settings provider. Three bundled 1920 by 1080 habitat images provide woodland, meadow and riverbank detail. The background image stays fixed while live insects and ground mist move independently.

A bounded field of 110 insects follows independent smooth paths with continuously varying depth. The flight calculation never resets insects at screen edges. Each insect has its own pulse phase and frequency. Nearby insects render small wing details. Bloom and mist use reusable bitmap sprites with additive light blending. Rendering reuses paints and rectangle buffers.

The view schedules fresh frames through Android while active. Stop and detach remove pending callbacks. Start preserves elapsed animation time after a pause. The configurable frame interval accounts for drawing time. The scene uses the hardware accelerated window without a forced cached hardware layer.

Preferences resolve when a preview or dream starts. The five original keys retain their values and behavior. Bloom, exposure, mist, wings and frame rate are additional local preferences. The screensaver has no internet permission, runtime dependency or reporting service.
