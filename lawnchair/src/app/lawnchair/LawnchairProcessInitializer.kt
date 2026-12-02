package app.lawnchair

import android.content.Context
import android.graphics.Color
import androidx.annotation.Keep
import app.lawnchair.bugreport.LawnchairBugReporter
import app.lawnchair.preferences.PreferenceManager
import app.lawnchair.preferences2.PreferenceManager2
import app.lawnchair.preferences2.firstCached
import app.lawnchair.theme.color.ColorOption
import app.lawnchair.theme.color.tokens.ColorTokens
import com.android.launcher3.Utilities
import com.android.launcher3.icons.mono.ThemedIconDrawable
import com.android.quickstep.QuickstepProcessInitializer

@Keep
class LawnchairProcessInitializer(context: Context) : QuickstepProcessInitializer(context) {

    override fun init(context: Context) {
        LawnchairBugReporter.INSTANCE.get(context)
        ThemedIconDrawable.COLORS_LOADER = {
            if (PreferenceManager2.getInstance(it).accentColor.firstCached() is ColorOption.Nothing) {
                // Nothing OS style: plain black/white themed icons instead of accent tinted ones.
                val themeChoice = PreferenceManager.getInstance(it).launcherTheme.get()
                val isDark = when (themeChoice) {
                    "dark" -> true
                    "light" -> false
                    else -> Utilities.isDarkTheme(it)
                }
                if (isDark) {
                    // Nothing's icon tile is not pure black: a very dark grey reads better on wallpaper.
                    intArrayOf(0xFF1A1A1A.toInt(), Color.WHITE)
                } else {
                    intArrayOf(0xFFF2F2F2.toInt(), 0xFF1A1A1A.toInt())
                }
            } else if (Utilities.isDarkTheme(it)) {
                intArrayOf(
                    ColorTokens.Accent2_800.resolveColor(it),
                    ColorTokens.Accent1_200.resolveColor(it),
                )
            } else {
                intArrayOf(
                    ColorTokens.Accent1_100.resolveColor(it),
                    ColorTokens.Accent1_700.resolveColor(it),
                )
            }
        }
        super.init(context)
    }
}