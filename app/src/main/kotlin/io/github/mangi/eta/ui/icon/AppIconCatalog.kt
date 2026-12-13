package io.github.mangi.eta.ui.icon

import android.content.Context
import android.graphics.Bitmap
import android.graphics.Canvas
import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import androidx.compose.runtime.Immutable
import androidx.core.content.ContextCompat
import io.github.mangi.eta.R

@Immutable
internal data class AppIconPreset(
    val id: String,
    val aliasClassName: String,
    @param:StringRes val labelRes: Int,
    @param:DrawableRes val mipmapRes: Int,
)

internal object AppIconCatalog {
    const val DEFAULT_ID = "default"

    // alias 用相对名（前导点），ComponentName 按 context.packageName 展开，适配任意包名
    val presets: List<AppIconPreset> = listOf(
        AppIconPreset("default", ".ui.LauncherIconDefault", R.string.app_icon_default, R.mipmap.ic_launcher),
        AppIconPreset("obsidian", ".ui.LauncherIconObsidian", R.string.app_icon_obsidian, R.mipmap.ic_launcher_obsidian),
        AppIconPreset("liquid_glass", ".ui.LauncherIconLiquidGlass", R.string.app_icon_liquid_glass, R.mipmap.ic_launcher_liquid_glass),
        AppIconPreset("aurora", ".ui.LauncherIconAurora", R.string.app_icon_aurora, R.mipmap.ic_launcher_aurora),
        AppIconPreset("sunset", ".ui.LauncherIconSunset", R.string.app_icon_sunset, R.mipmap.ic_launcher_sunset),
        AppIconPreset("mint", ".ui.LauncherIconMint", R.string.app_icon_mint, R.mipmap.ic_launcher_mint),
        AppIconPreset("terminal", ".ui.LauncherIconTerminal", R.string.app_icon_terminal, R.mipmap.ic_launcher_terminal),
        AppIconPreset("minimal", ".ui.LauncherIconMinimal", R.string.app_icon_minimal, R.mipmap.ic_launcher_minimal),
    )

    fun findById(id: String?): AppIconPreset =
        presets.firstOrNull { it.id == id } ?: presets.first()

    fun renderPreviewBitmap(context: Context, preset: AppIconPreset, sizePx: Int = 160): Bitmap? =
        runCatching {
            val drawable = ContextCompat.getDrawable(context, preset.mipmapRes) ?: return@runCatching null
            val bitmap = Bitmap.createBitmap(sizePx, sizePx, Bitmap.Config.ARGB_8888)
            val canvas = Canvas(bitmap)
            drawable.setBounds(0, 0, sizePx, sizePx)
            drawable.draw(canvas)
            bitmap
        }.getOrNull()
}
