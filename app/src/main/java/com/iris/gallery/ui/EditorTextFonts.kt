package com.iris.gallery.ui

import android.content.Context
import android.graphics.Canvas
import android.graphics.Paint
import android.graphics.Typeface
import android.net.Uri
import android.os.Build
import android.provider.OpenableColumns
import java.io.File
import java.util.concurrent.ConcurrentHashMap

internal const val EDITOR_FONT_DEFAULT = "default"
internal const val EDITOR_FONT_SANS = "sans"
internal const val EDITOR_FONT_SERIF = "serif"
internal const val EDITOR_FONT_MONO = "mono"
internal const val EDITOR_FONT_FILE_PREFIX = "file:"

internal data class EditorFontOption(
    val key: String,
    val label: String,
    val isCustom: Boolean,
)

private val BUILT_IN_EDITOR_FONTS = listOf(
    EditorFontOption(EDITOR_FONT_DEFAULT, "Default", isCustom = false),
    EditorFontOption(EDITOR_FONT_SANS, "Sans", isCustom = false),
    EditorFontOption(EDITOR_FONT_SERIF, "Serif", isCustom = false),
    EditorFontOption(EDITOR_FONT_MONO, "Monospace", isCustom = false),
)

private val baseTypefaceCache = ConcurrentHashMap<String, Typeface>()
private val styledTypefaceCache = ConcurrentHashMap<String, Typeface>()

private fun editorFontsDir(context: Context): File =
    File(context.filesDir, "editor_fonts").apply {
        if (!exists()) mkdirs()
    }

internal fun listEditorFonts(context: Context): List<EditorFontOption> {
    val dir = editorFontsDir(context)
    val customFonts = dir.listFiles()
        ?.filter { it.isFile && (it.name.endsWith(".ttf", true) || it.name.endsWith(".otf", true)) }
        ?.sortedBy { it.nameWithoutExtension.lowercase() }
        ?.map { file ->
            EditorFontOption(
                key = "$EDITOR_FONT_FILE_PREFIX${file.name}",
                label = file.nameWithoutExtension,
                isCustom = true,
            )
        }
        .orEmpty()
    return BUILT_IN_EDITOR_FONTS + customFonts
}

internal fun isValidEditorFontKey(context: Context, fontKey: String): Boolean {
    if (!fontKey.startsWith(EDITOR_FONT_FILE_PREFIX)) {
        return BUILT_IN_EDITOR_FONTS.any { it.key == fontKey }
    }
    val fileName = fontKey.removePrefix(EDITOR_FONT_FILE_PREFIX)
    if (fileName.isBlank() || fileName.contains('/') || fileName.contains('\\')) return false
    return File(editorFontsDir(context), fileName).isFile
}

internal fun fontDisplayName(context: Context, fontKey: String): String {
    BUILT_IN_EDITOR_FONTS.find { it.key == fontKey }?.let { return it.label }
    if (fontKey.startsWith(EDITOR_FONT_FILE_PREFIX)) {
        val fileName = fontKey.removePrefix(EDITOR_FONT_FILE_PREFIX)
        val file = File(editorFontsDir(context), fileName)
        if (file.isFile) return file.nameWithoutExtension
    }
    return "Default"
}

private fun queryDisplayName(context: Context, uri: Uri): String? = runCatching {
    context.contentResolver.query(uri, arrayOf(OpenableColumns.DISPLAY_NAME), null, null, null)?.use { cursor ->
        if (cursor.moveToFirst()) {
            val idx = cursor.getColumnIndex(OpenableColumns.DISPLAY_NAME)
            if (idx >= 0) cursor.getString(idx) else null
        } else null
    }
}.getOrNull()

internal fun importEditorFont(context: Context, uri: Uri): EditorFontOption? {
    val rawName = queryDisplayName(context, uri)?.trim().orEmpty()
    val safeName = rawName.replace(Regex("[^A-Za-z0-9._-]"), "_").ifBlank {
        "custom_font_${System.currentTimeMillis()}.ttf"
    }
    val finalName = when {
        safeName.endsWith(".ttf", true) || safeName.endsWith(".otf", true) -> safeName
        else -> "$safeName.ttf"
    }
    val dest = File(editorFontsDir(context), finalName)
    return runCatching {
        context.contentResolver.openInputStream(uri)?.use { input ->
            dest.outputStream().use { output ->
                input.copyTo(output)
            }
        } ?: return null

        if (dest.length() <= 0L) {
            dest.delete()
            return null
        }

        // Validate that Android can actually parse this font file.
        val parsed = runCatching { Typeface.createFromFile(dest) }.getOrNull()
        if (parsed == null || parsed == Typeface.DEFAULT) {
            dest.delete()
            return null
        }

        val key = "$EDITOR_FONT_FILE_PREFIX${dest.name}"
        baseTypefaceCache.remove(key)
        styledTypefaceCache.keys.removeAll { it.startsWith("$key|") }
        baseTypefaceCache[key] = parsed
        EditorFontOption(key = key, label = dest.nameWithoutExtension, isCustom = true)
    }.getOrElse {
        runCatching { dest.delete() }
        null
    }
}

internal fun deleteEditorFont(context: Context, fontKey: String) {
    if (!fontKey.startsWith(EDITOR_FONT_FILE_PREFIX)) return
    val fileName = fontKey.removePrefix(EDITOR_FONT_FILE_PREFIX)
    if (fileName.isBlank() || fileName.contains('/') || fileName.contains('\\')) return
    val file = File(editorFontsDir(context), fileName)
    runCatching { file.delete() }
    baseTypefaceCache.remove(fontKey)
    styledTypefaceCache.keys.removeAll { it.startsWith("$fontKey|") }
}

private fun resolveBaseTypeface(context: Context, fontKey: String): Typeface {
    baseTypefaceCache[fontKey]?.let { return it }
    val resolved = when (fontKey) {
        EDITOR_FONT_DEFAULT -> Typeface.DEFAULT
        EDITOR_FONT_SANS -> Typeface.SANS_SERIF
        EDITOR_FONT_SERIF -> Typeface.SERIF
        EDITOR_FONT_MONO -> Typeface.MONOSPACE
        else -> {
            if (fontKey.startsWith(EDITOR_FONT_FILE_PREFIX)) {
                val fileName = fontKey.removePrefix(EDITOR_FONT_FILE_PREFIX)
                val file = File(editorFontsDir(context), fileName)
                if (file.isFile) {
                    runCatching { Typeface.createFromFile(file) }.getOrDefault(Typeface.DEFAULT)
                } else {
                    Typeface.DEFAULT
                }
            } else {
                Typeface.DEFAULT
            }
        }
    }
    baseTypefaceCache[fontKey] = resolved
    return resolved
}

internal fun resolveEditorTypeface(
    context: Context,
    fontKey: String,
    bold: Boolean,
    italic: Boolean,
): Typeface {
    val cacheKey = "$fontKey|$bold|$italic"
    styledTypefaceCache[cacheKey]?.let { return it }
    val base = resolveBaseTypeface(context, fontKey)
    val styled = if (Build.VERSION.SDK_INT >= 28) {
        Typeface.create(base, if (bold) 700 else 400, italic)
    } else {
        val style = (if (bold) Typeface.BOLD else 0) or (if (italic) Typeface.ITALIC else 0)
        Typeface.create(base, style)
    }
    styledTypefaceCache[cacheKey] = styled
    return styled
}

internal fun drawStyledEditorText(
    canvas: Canvas,
    text: String,
    x: Float,
    y: Float,
    fillPaint: Paint,
    outlineColor: Int,
) {
    if (outlineColor != 0) {
        val strokePaint = Paint(fillPaint).apply {
            style = Paint.Style.STROKE
            color = outlineColor
            strokeJoin = Paint.Join.ROUND
            strokeCap = Paint.Cap.ROUND
            strokeWidth = (fillPaint.textSize * 0.12f).coerceAtLeast(2f)
        }
        canvas.drawText(text, x, y, strokePaint)
    }
    canvas.drawText(text, x, y, fillPaint)
}
