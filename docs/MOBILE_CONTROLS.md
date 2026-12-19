# Mobile control target

Target device: Samsung Galaxy S24, Android ARM64.

| Input | Mobile behavior |
| --- | --- |
| Movement | Left virtual joystick |
| Camera | Touch-drag anywhere on the gameplay surface outside UI controls |
| Fire | Dedicated shoot button |
| Other actions | Contextual touch buttons mapped to the original game actions after they are identified |

There is intentionally **no right joystick**. Camera look must use touch input. Controls should support multi-touch so movement can continue while the player drags to look or presses shoot. UI controls should use safe-area-aware anchors, scale to portrait/landscape layouts, and avoid obscuring important game content.

This is a control specification, not an implemented game input layer. The current archive does not contain a buildable Unity project in which to implement it.
