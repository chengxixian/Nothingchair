package app.lawnchair.theme.color

import dev.kdrag0n.monet.theme.ColorScheme
import dev.kdrag0n.monet.theme.ColorSwatch

/**
 * Nothing OS style colour scheme.
 *
 * A hand authored, completely static palette: pure greys for every surface plus Nothing's
 * signature red (0xFFD71921) as the accent. It never reads the wallpaper, the system accent
 * colour or any Monet generated palette, so switching wallpapers cannot tint the launcher.
 *
 * Key convention (must match `Shades.of`, ordered by lightness descending):
 * `key = 1000 - 10 * tone`, i.e. even tones map to the 100-step keys, and the palette
 * stored in the map is *lightest first* (key 10 ~ L*99 ... key 1000 ~ L*0).
 */
object NothingColorScheme : ColorScheme() {

    /** Nothing brand red. */
    private const val RED = 0xFFD71921

    override val neutral1: ColorSwatch = swatch(
        0 to 0xFFFFFFFF, // duplicate of tone 100, matches Monet's mapColors()
        10 to 0xFFFCFCFC, // tone 99
        50 to 0xFFF2F2F2, // tone 95
        100 to 0xFFE6E6E6, // tone 90
        200 to 0xFFCCCCCC, // tone 80
        300 to 0xFFB3B3B3, // tone 70
        400 to 0xFF969696, // tone 60
        500 to 0xFF797979, // tone 50
        600 to 0xFF5E5E5E, // tone 40
        700 to 0xFF474747, // tone 30
        800 to 0xFF2E2E2E, // tone 20
        900 to 0xFF1A1A1A, // tone 10
        1000 to 0xFF000000, // tone 0
    )

    override val neutral2: ColorSwatch = neutral1

    override val accent1: ColorSwatch = swatch(
        0 to 0xFFFFFFFF,
        10 to 0xFFFFF8F7,
        50 to 0xFFFFEDEC,
        100 to 0xFFFFDAD9,
        200 to 0xFFFF6B70, // tone 80: primary in dark mode (vivid Nothing red on black)
        300 to 0xFFFA9298,
        400 to 0xFFF06A70,
        500 to 0xFFE4434A,
        600 to RED, // tone 40: primary in light mode
        700 to 0xFF8A0010,
        800 to 0xFF5E000A,
        900 to 0xFF3B0006,
        1000 to 0xFF1A0002,
    )

    /** Secondary stays monochrome so the red never becomes overwhelming. */
    override val accent2: ColorSwatch = neutral1

    override val accent3: ColorSwatch = swatch(
        0 to 0xFFFFFFFF,
        10 to 0xFFFFF8F7,
        50 to 0xFFFFEDEC,
        100 to 0xFFFFDCDC,
        200 to 0xFFFFA9AD,
        300 to 0xFFF48085,
        400 to 0xFFE85C60,
        500 to 0xFFDB3A3F,
        600 to RED,
        700 to 0xFF80000D,
        800 to 0xFF570008,
        900 to 0xFF3A0005,
        1000 to 0xFF1A0002,
    )

    private fun swatch(vararg entries: Pair<Int, Long>): ColorSwatch =
        entries.associate { (tone, color) -> tone to AndroidColor(color.toInt()) }
}