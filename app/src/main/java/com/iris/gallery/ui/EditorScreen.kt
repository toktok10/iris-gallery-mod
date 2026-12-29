package com.iris.gallery.ui

import android.app.Activity
import android.app.RecoverableSecurityException
import android.content.Context
import android.content.res.Configuration
import android.graphics.Bitmap
import android.graphics.ColorMatrixColorFilter
import android.graphics.Matrix
import android.graphics.RectF
import android.os.Build
import android.provider.MediaStore
import android.widget.Toast
import androidx.activity.compose.BackHandler
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.IntentSenderRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.ScrollState
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.gestures.detectHorizontalDragGestures
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.ArrowForward
import androidx.compose.material.icons.automirrored.outlined.Redo
import androidx.compose.material.icons.automirrored.outlined.RotateLeft
import androidx.compose.material.icons.automirrored.outlined.RotateRight
import androidx.compose.material.icons.automirrored.outlined.Undo
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.outlined.AspectRatio
import androidx.compose.material.icons.outlined.AutoAwesome
import androidx.compose.material.icons.outlined.BlurOn
import androidx.compose.material.icons.outlined.Brightness6
import androidx.compose.material.icons.outlined.Brush
import androidx.compose.material.icons.outlined.Category
import androidx.compose.material.icons.outlined.Circle
import androidx.compose.material.icons.outlined.CleaningServices
import androidx.compose.material.icons.outlined.Close
import androidx.compose.material.icons.outlined.Colorize
import androidx.compose.material.icons.outlined.ColorLens
import androidx.compose.material.icons.outlined.Compare
import androidx.compose.material.icons.outlined.Contrast
import androidx.compose.material.icons.outlined.Crop
import androidx.compose.material.icons.outlined.CropRotate
import androidx.compose.material.icons.outlined.CropSquare
import androidx.compose.material.icons.outlined.Delete
import androidx.compose.material.icons.outlined.DeleteSweep
import androidx.compose.material.icons.outlined.Lock
import androidx.compose.material.icons.outlined.Draw
import androidx.compose.material.icons.outlined.Edit
import androidx.compose.material.icons.outlined.Exposure
import androidx.compose.material.icons.outlined.Flip
import androidx.compose.material.icons.outlined.GridOn
import androidx.compose.material.icons.outlined.HorizontalRule
import androidx.compose.material.icons.outlined.Opacity
import androidx.compose.material.icons.outlined.RestartAlt
import androidx.compose.material.icons.outlined.Straighten
import androidx.compose.material.icons.outlined.SwapHoriz
import androidx.compose.material.icons.outlined.SwapVert
import androidx.compose.material.icons.outlined.TextFields
import androidx.compose.material.icons.outlined.Tonality
import androidx.compose.material.icons.outlined.Tune
import androidx.compose.material.icons.outlined.Vignette
import androidx.compose.material.icons.outlined.WbSunny
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Slider
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.VerticalDivider
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.compositionLocalOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.produceState
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.BlendMode
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.graphics.CompositingStrategy
import androidx.compose.ui.graphics.FilterQuality
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.clipPath
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.IntSize
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.viewinterop.AndroidView
import com.iris.gallery.R
import com.iris.gallery.data.MediaImage
import com.iris.gallery.data.SettingsPreferences
import com.iris.gallery.data.isRaw
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.launch
import kotlin.math.abs
import kotlin.math.roundToInt

private data class EyedropperSession(
    val snapshot: Bitmap,
    val initialColor: Int,
    val currentColor: Int,
    val touchPos: Offset? = null,
    val onApply: (Int) -> Unit,
    val onReopenPicker: (Int) -> Unit,
)

private val LocalImageColorPicker = compositionLocalOf<((Int, (Int) -> Unit, (Int) -> Unit) -> Unit)?> { null }

enum class EditorCategory {
    TRANSFORM,
    FILTERS,
    ADJUST,
    MARKUP,
    PRIVACY
}

enum class MarkupSubMode {
    BRUSH,
    SHAPES,
    TEXT
}

enum class PrivacySubMode {
    BLUR,
    PIXELATE
}

enum class TransformSubPanel {
    STRAIGHTEN,
    VERTICAL,
    HORIZONTAL,
    RATIO
}

enum class AdjustKind(
    val defaultValue: Float,
    val valueRange: ClosedFloatingPointRange<Float>
) {
    BRIGHTNESS(0f, -0.5f..0.5f),
    EXPOSURE(0f, -1f..1f),
    CONTRAST(1f, 0.5f..1.5f),
    SATURATION(1f, 0f..2f),
    WARMTH(0f, -1f..1f),
    TINT(0f, -1f..1f),
    FADE(0f, 0f..1f),
    VIGNETTE(0f, 0f..1f);

    fun displayNumber(value: Float): Int = when (this) {
        BRIGHTNESS -> (value * 200f).roundToInt()
        CONTRAST, SATURATION -> ((value - 1f) * 100f).roundToInt()
        EXPOSURE, WARMTH, TINT, FADE, VIGNETTE -> (value * 100f).roundToInt()
    }

    fun isUnidirectional(): Boolean = this == FADE || this == VIGNETTE
}

enum class ExportFormat(
    val extension: String,
    val mimeType: String,
    val defaultQuality: Int
) {
    JPEG("jpg", "image/jpeg", 94),
    PNG("png", "image/png", 100),
    WEBP("webp", "image/webp", 92);

    val compressFormat: Bitmap.CompressFormat
        get() = when (this) {
            JPEG -> Bitmap.CompressFormat.JPEG
            PNG -> Bitmap.CompressFormat.PNG
            WEBP -> if (Build.VERSION.SDK_INT >= 30) Bitmap.CompressFormat.WEBP_LOSSY else @Suppress("DEPRECATION") Bitmap.CompressFormat.WEBP
        }
}

private val EDITOR_SWATCH_COLORS = listOf(
    android.graphics.Color.WHITE,
    android.graphics.Color.BLACK,
    android.graphics.Color.parseColor("#F44336"),
    android.graphics.Color.parseColor("#FF9800"),
    android.graphics.Color.parseColor("#FFEB3B"),
    android.graphics.Color.parseColor("#4CAF50"),
    android.graphics.Color.parseColor("#00BCD4"),
    android.graphics.Color.parseColor("#2196F3"),
    android.graphics.Color.parseColor("#9C27B0"),
    android.graphics.Color.parseColor("#E91E63"),
)

private fun Modifier.fadingHorizontalEdges(
    scrollState: ScrollState,
    edgeWidth: Dp = 22.dp
): Modifier = this
    .graphicsLayer(compositingStrategy = CompositingStrategy.Offscreen)
    .drawWithContent {
        drawContent()
        val fadePx = edgeWidth.toPx().coerceAtMost(size.width * 0.25f)
        if (fadePx <= 0f) return@drawWithContent
        if (scrollState.canScrollBackward) {
            drawRect(
                brush = Brush.horizontalGradient(
                    colors = listOf(Color.Transparent, Color.Black),
                    startX = 0f,
                    endX = fadePx
                ),
                topLeft = Offset.Zero,
                size = Size(fadePx, size.height),
                blendMode = BlendMode.DstIn
            )
        }
        if (scrollState.canScrollForward) {
            drawRect(
                brush = Brush.horizontalGradient(
                    colors = listOf(Color.Black, Color.Transparent),
                    startX = size.width - fadePx,
                    endX = size.width
                ),
                topLeft = Offset(size.width - fadePx, 0f),
                size = Size(fadePx, size.height),
                blendMode = BlendMode.DstIn
            )
        }
    }

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EditorScreen(
    image: MediaImage,
    onClose: () -> Unit,
    onSaveVaultEdit: (suspend (
        source: MediaImage,
        bytes: ByteArray,
        extension: String,
        mimeType: String,
        exifTags: Map<String, String>,
        overwrite: Boolean,
    ) -> MediaImage?)? = null,
    onSavedVault: ((saved: Boolean, overwritten: Boolean, savedMedia: MediaImage?) -> Unit)? = null,
    onSaved: (saved: Boolean, overwritten: Boolean, savedUri: android.net.Uri?) -> Unit
) {
    val context = LocalContext.current
    val isVaultImage = remember(image.path) {
        val vaultDirPrefix = java.io.File(context.filesDir, "vault").absolutePath
        image.path.startsWith(vaultDirPrefix)
    }
    val landscape = LocalConfiguration.current.orientation == Configuration.ORIENTATION_LANDSCAPE
    val scope = rememberCoroutineScope()
    val settingsPrefs = remember { SettingsPreferences(context) }
    var overwriteOriginal by remember(image.id) {
        mutableStateOf(settingsPrefs.state.value.editorOverwriteOriginal && !image.isRaw)
    }
    var saving by remember { mutableStateOf(false) }
    var pendingOverwriteBytes by remember { mutableStateOf<ByteArray?>(null) }
    var pendingOverwriteFormat by remember { mutableStateOf<ExportFormat?>(null) }
    var pendingCachedTags by remember { mutableStateOf<Map<String, String>?>(null) }

    val writePermissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.StartIntentSenderForResult()
    ) { result ->
        if (result.resultCode == Activity.RESULT_OK) {
            val bytes = pendingOverwriteBytes
            val fmt = pendingOverwriteFormat ?: ExportFormat.JPEG
            val tags = pendingCachedTags ?: emptyMap()
            pendingOverwriteBytes = null
            pendingOverwriteFormat = null
            pendingCachedTags = null
            if (bytes != null) {
                scope.launch {
                    val success = runCatching {
                        performOverwriteWrite(context, image, bytes, fmt, tags)
                    }.getOrElse {
                        if (it is CancellationException) throw it
                        false
                    }
                    saving = false
                    onSaved(success, true, if (success) image.uri else null)
                }
            } else {
                saving = false
            }
        } else {
            pendingOverwriteBytes = null
            pendingOverwriteFormat = null
            pendingCachedTags = null
            saving = false
            Toast.makeText(context, R.string.action_cancel, Toast.LENGTH_SHORT).show()
        }
    }

    val rawPreview by produceState<Bitmap?>(null, image.id) { value = loadEditorPreview(context, image) }
    var editorView by remember { mutableStateOf<EditorCanvasView?>(null) }

    var category by remember { mutableStateOf(EditorCategory.TRANSFORM) }
    var transformSubPanel by remember { mutableStateOf(TransformSubPanel.STRAIGHTEN) }
    var markupSubMode by remember { mutableStateOf(MarkupSubMode.BRUSH) }
    var privacySubMode by remember { mutableStateOf(PrivacySubMode.BLUR) }

    var rotation by remember { mutableIntStateOf(0) }
    var flipHorizontal by remember { mutableStateOf(false) }
    var flipVertical by remember { mutableStateOf(false) }
    var straightenAngle by remember { mutableFloatStateOf(0f) }
    var perspectiveV by remember { mutableFloatStateOf(0f) }
    var perspectiveH by remember { mutableFloatStateOf(0f) }
    var isStraightening by remember { mutableStateOf(false) }
    var canvasZoom by remember { mutableFloatStateOf(1f) }
    var canUndo by remember { mutableStateOf(false) }
    var canRedo by remember { mutableStateOf(false) }
    var comparingOriginal by remember { mutableStateOf(false) }

    var selectedFilter by remember { mutableStateOf(EditorFilter.ORIGINAL) }
    var filterIntensity by remember { mutableFloatStateOf(1f) }
    var adjustments by remember { mutableStateOf(EditorAdjustments()) }
    var selectedAdjust by remember { mutableStateOf(AdjustKind.BRIGHTNESS) }

    var brushSize by remember { mutableFloatStateOf(.07f) }
    var strength by remember { mutableFloatStateOf(18f) }
    var erasing by remember { mutableStateOf(false) }
    var drawColor by remember { mutableIntStateOf(android.graphics.Color.parseColor("#F44336")) }
    var drawBrushSize by remember { mutableFloatStateOf(0.015f) }
    var drawErasing by remember { mutableStateOf(false) }
    var shapeType by remember { mutableStateOf(ShapeType.RECTANGLE) }
    var shapeFilled by remember { mutableStateOf(false) }
    var shapeStrokeSize by remember { mutableFloatStateOf(0.012f) }
    val editorPrefs = remember(context) {
        context.getSharedPreferences("iris_editor_prefs", Context.MODE_PRIVATE)
    }
    var selectedOverlay by remember { mutableStateOf<TextOverlay?>(null) }
    var lastEnteredText by remember { mutableStateOf(editorPrefs.getString("last_text", "").orEmpty()) }
    var textColor by remember { mutableIntStateOf(editorPrefs.getInt("last_text_color", android.graphics.Color.WHITE)) }
    var textBgStyle by remember { mutableIntStateOf(editorPrefs.getInt("last_text_bg_style", 2).coerceIn(0, 2)) }
    var textSizeRatio by remember { mutableFloatStateOf(editorPrefs.getFloat("last_text_size_ratio", 0.05f).coerceIn(0.02f, 0.24f)) }
    var textFontKey by remember {
        val saved = editorPrefs.getString("last_text_font_key", EDITOR_FONT_DEFAULT).orEmpty()
        mutableStateOf(if (isValidEditorFontKey(context, saved)) saved else EDITOR_FONT_DEFAULT)
    }
    var textBold by remember { mutableStateOf(editorPrefs.getBoolean("last_text_bold", true)) }
    var textItalic by remember { mutableStateOf(editorPrefs.getBoolean("last_text_italic", false)) }
    var textUnderline by remember { mutableStateOf(editorPrefs.getBoolean("last_text_underline", false)) }
    var textOutlineColor by remember {
        val legacyStyle = editorPrefs.getInt("last_text_outline_style", 0)
        val fallbackColor = if (legacyStyle == 2) android.graphics.Color.WHITE else android.graphics.Color.BLACK
        mutableIntStateOf(editorPrefs.getInt("last_text_outline_color", fallbackColor))
    }
    var textOutlineWidth by remember {
        val legacyStyle = editorPrefs.getInt("last_text_outline_style", 0)
        val fallbackWidth = if (legacyStyle != 0) 0.12f else 0f
        mutableFloatStateOf(editorPrefs.getFloat("last_text_outline_width", fallbackWidth).coerceIn(0f, 0.28f))
    }
    var textShadowColor by remember { mutableIntStateOf(editorPrefs.getInt("last_text_shadow_color", android.graphics.Color.BLACK)) }
    var textShadowRadius by remember { mutableFloatStateOf(editorPrefs.getFloat("last_text_shadow_radius", 0f).coerceIn(0f, 0.35f)) }
    var textShadowOffsetX by remember { mutableFloatStateOf(editorPrefs.getFloat("last_text_shadow_dx", 0f).coerceIn(-0.40f, 0.40f)) }
    var textShadowOffsetY by remember { mutableFloatStateOf(editorPrefs.getFloat("last_text_shadow_dy", 0f).coerceIn(-0.40f, 0.40f)) }
    var textShadowOpacity by remember { mutableFloatStateOf(editorPrefs.getFloat("last_text_shadow_opacity", 0.8f).coerceIn(0f, 1f)) }
    var textGradientEnabled by remember { mutableStateOf(editorPrefs.getBoolean("last_text_gradient_enabled", false)) }
    var textGradientEndColor by remember {
        mutableIntStateOf(editorPrefs.getInt("last_text_gradient_end_color", android.graphics.Color.parseColor("#FF9800")))
    }
    var textGradientDirection by remember { mutableIntStateOf(editorPrefs.getInt("last_text_gradient_dir", 0).coerceIn(0, 2)) }
    var textOpacity by remember { mutableFloatStateOf(editorPrefs.getFloat("last_text_opacity", 1f).coerceIn(0f, 1f)) }
    var lastTextX by remember { mutableFloatStateOf(editorPrefs.getFloat("last_text_x", 0.5f).coerceIn(0.05f, 0.95f)) }
    var lastTextY by remember { mutableFloatStateOf(editorPrefs.getFloat("last_text_y", 0.5f).coerceIn(0.05f, 0.95f)) }
    var lastTextRotation by remember { mutableFloatStateOf(editorPrefs.getFloat("last_text_rotation", 0f)) }
    var availableFonts by remember { mutableStateOf(listEditorFonts(context)) }
    var showFontPickerDialog by remember { mutableStateOf(false) }
    var showTextEffectsPanel by remember { mutableStateOf(false) }
    var activeTextEffectTab by remember { mutableIntStateOf(0) }
    var eyedropperSession by remember { mutableStateOf<EyedropperSession?>(null) }
    var webpQuality by remember { mutableIntStateOf(editorPrefs.getInt("webp_quality", ExportFormat.WEBP.defaultQuality).coerceIn(70, 100)) }
    var jpegQuality by remember { mutableIntStateOf(editorPrefs.getInt("jpeg_quality", ExportFormat.JPEG.defaultQuality).coerceIn(70, 100)) }
    var showTextInputDialog by remember { mutableStateOf(false) }

    fun bgColorForStyle(style: Int): Int = when (style) {
        0 -> 0
        1 -> android.graphics.Color.WHITE
        else -> android.graphics.Color.argb(160, 0, 0, 0)
    }

    fun applyAndPersistTextStyle(
        color: Int = textColor,
        bgStyle: Int = textBgStyle,
        sizeRatio: Float = textSizeRatio,
        fontKey: String = textFontKey,
        bold: Boolean = textBold,
        italic: Boolean = textItalic,
        underline: Boolean = textUnderline,
        outlineColor: Int = textOutlineColor,
        outlineWidth: Float = textOutlineWidth,
        shadowColor: Int = textShadowColor,
        shadowRadius: Float = textShadowRadius,
        shadowOffsetX: Float = textShadowOffsetX,
        shadowOffsetY: Float = textShadowOffsetY,
        shadowOpacity: Float = textShadowOpacity,
        gradientEnabled: Boolean = textGradientEnabled,
        gradientEndColor: Int = textGradientEndColor,
        gradientDirection: Int = textGradientDirection,
        opacity: Float = textOpacity,
    ) {
        val clampedOutline = outlineWidth.coerceIn(0f, 0.28f)
        val clampedShadow = shadowRadius.coerceIn(0f, 0.35f)
        val clampedShadowDx = shadowOffsetX.coerceIn(-0.40f, 0.40f)
        val clampedShadowDy = shadowOffsetY.coerceIn(-0.40f, 0.40f)
        val clampedShadowOpacity = shadowOpacity.coerceIn(0f, 1f)
        val clampedOpacity = opacity.coerceIn(0f, 1f)
        val clampedDir = gradientDirection.coerceIn(0, 2)
        textColor = color
        textBgStyle = bgStyle
        textSizeRatio = sizeRatio
        textFontKey = fontKey
        textBold = bold
        textItalic = italic
        textUnderline = underline
        textOutlineColor = outlineColor
        textOutlineWidth = clampedOutline
        textShadowColor = shadowColor
        textShadowRadius = clampedShadow
        textShadowOffsetX = clampedShadowDx
        textShadowOffsetY = clampedShadowDy
        textShadowOpacity = clampedShadowOpacity
        textGradientEnabled = gradientEnabled
        textGradientEndColor = gradientEndColor
        textGradientDirection = clampedDir
        textOpacity = clampedOpacity

        editorPrefs.edit()
            .putInt("last_text_color", color)
            .putInt("last_text_bg_style", bgStyle)
            .putFloat("last_text_size_ratio", sizeRatio)
            .putString("last_text_font_key", fontKey)
            .putBoolean("last_text_bold", bold)
            .putBoolean("last_text_italic", italic)
            .putBoolean("last_text_underline", underline)
            .putInt("last_text_outline_color", outlineColor)
            .putFloat("last_text_outline_width", clampedOutline)
            .putInt("last_text_shadow_color", shadowColor)
            .putFloat("last_text_shadow_radius", clampedShadow)
            .putFloat("last_text_shadow_dx", clampedShadowDx)
            .putFloat("last_text_shadow_dy", clampedShadowDy)
            .putFloat("last_text_shadow_opacity", clampedShadowOpacity)
            .putBoolean("last_text_gradient_enabled", gradientEnabled)
            .putInt("last_text_gradient_end_color", gradientEndColor)
            .putInt("last_text_gradient_dir", clampedDir)
            .putFloat("last_text_opacity", clampedOpacity)
            .apply()

        val overlay = selectedOverlay ?: return
        editorView?.updateSelectedText(
            text = overlay.text,
            color = color,
            bgColor = bgColorForStyle(bgStyle),
            sizeRatio = sizeRatio,
            fontKey = fontKey,
            bold = bold,
            italic = italic,
            underline = underline,
            outlineColor = if (clampedOutline > 0.005f) outlineColor else 0,
            outlineWidthRatio = clampedOutline,
            shadowColor = shadowColor,
            shadowRadiusRatio = clampedShadow,
            shadowOffsetXRatio = clampedShadowDx,
            shadowOffsetYRatio = clampedShadowDy,
            shadowOpacity = clampedShadowOpacity,
            gradientEnabled = gradientEnabled,
            gradientEndColor = gradientEndColor,
            gradientDirection = clampedDir,
            opacity = clampedOpacity,
        )
        selectedOverlay = editorView?.session?.textOverlays?.find { it.id == overlay.id }?.copy()
    }

    val fontPickerLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.OpenDocument()
    ) { uri ->
        if (uri == null) return@rememberLauncherForActivityResult
        val imported = importEditorFont(context, uri)
        if (imported != null) {
            availableFonts = listEditorFonts(context)
            applyAndPersistTextStyle(fontKey = imported.key)
            Toast.makeText(
                context,
                context.getString(R.string.editor_text_font_imported, imported.label),
                Toast.LENGTH_SHORT
            ).show()
        } else {
            Toast.makeText(
                context,
                context.getString(R.string.editor_text_font_import_failed),
                Toast.LENGTH_LONG
            ).show()
        }
    }
    var cropPreset by remember { mutableStateOf("Manual") }

    val baseWidth = if (rotation == 90 || rotation == 270) image.height else image.width
    val baseHeight = if (rotation == 90 || rotation == 270) image.width else image.height
    var resizeWidth by remember(image.id, rotation) { mutableStateOf(baseWidth.toString()) }
    var resizeHeight by remember(image.id, rotation) { mutableStateOf(baseHeight.toString()) }
    var isCustomResized by remember(image.id, rotation) { mutableStateOf(false) }
    var targetMaxBytes by remember(image.id, rotation) { mutableStateOf<Long?>(null) }
    var lockAspect by remember { mutableStateOf(true) }
    var showResizeDialog by remember { mutableStateOf(false) }
    var showSaveAsDialog by remember { mutableStateOf(false) }
    var showDiscardDialog by remember { mutableStateOf(false) }

    val originalExportFormat = remember(image.id, image.mimeType, image.path, image.name) {
        val mime = image.mimeType.lowercase()
        val name = (image.name.ifBlank { image.path }).lowercase()
        when {
            mime.contains("png") || name.endsWith(".png") -> ExportFormat.PNG
            mime.contains("webp") || name.endsWith(".webp") -> ExportFormat.WEBP
            else -> ExportFormat.JPEG
        }
    }
    var selectedExportFormat by remember(image.id) { mutableStateOf(originalExportFormat) }

    val activeTool = when (category) {
        EditorCategory.TRANSFORM -> EditorTool.CROP
        EditorCategory.FILTERS, EditorCategory.ADJUST -> EditorTool.ADJUST
        EditorCategory.MARKUP -> when (markupSubMode) {
            MarkupSubMode.BRUSH -> EditorTool.DRAW
            MarkupSubMode.SHAPES -> EditorTool.SHAPE
            MarkupSubMode.TEXT -> EditorTool.TEXT
        }
        EditorCategory.PRIVACY -> if (privacySubMode == PrivacySubMode.BLUR) EditorTool.BLUR else EditorTool.PIXELATE
    }

    val transformedPreview = remember(rawPreview, rotation, flipHorizontal, flipVertical) {
        val src = rawPreview ?: return@remember null
        val matrix = Matrix()
        if (rotation != 0) matrix.postRotate(rotation.toFloat())
        if (flipHorizontal || flipVertical) matrix.postScale(if (flipHorizontal) -1f else 1f, if (flipVertical) -1f else 1f)
        if (!matrix.isIdentity) {
            Bitmap.createBitmap(src, 0, 0, src.width, src.height, matrix, true)
        } else {
            src
        }
    }

    val filterThumbnail = remember(transformedPreview) {
        val src = transformedPreview ?: return@remember null
        val maxSide = 144f
        val scale = minOf(1f, maxSide / maxOf(src.width, src.height))
        val w = (src.width * scale).roundToInt().coerceAtLeast(1)
        val h = (src.height * scale).roundToInt().coerceAtLeast(1)
        runCatching { Bitmap.createScaledBitmap(src, w, h, true).asImageBitmap() }.getOrNull()
    }

    DisposableEffect(Unit) {
        onDispose {
            editorView?.clearBitmaps()
        }
    }

    val androidFilter = remember(selectedFilter, filterIntensity, adjustments) {
        ColorMatrixColorFilter(buildEditorColorMatrix(selectedFilter, filterIntensity, adjustments))
    }

    val hasAnyEdits = rotation != 0 ||
        flipHorizontal ||
        flipVertical ||
        straightenAngle != 0f ||
        perspectiveH != 0f ||
        perspectiveV != 0f ||
        selectedFilter != EditorFilter.ORIGINAL ||
        adjustments.isModified ||
        isCustomResized ||
        canUndo ||
        (editorView?.session?.textOverlays?.isNotEmpty() == true) ||
        (editorView?.hasCustomCrop() == true)

    val requestClose: () -> Unit = {
        if (hasAnyEdits && !saving) {
            showDiscardDialog = true
        } else {
            onClose()
        }
    }

    BackHandler(onBack = requestClose)

    val computedTextBg = when (textBgStyle) {
        0 -> 0
        1 -> android.graphics.Color.WHITE
        else -> android.graphics.Color.argb(160, 0, 0, 0)
    }

    val canvasPane: @Composable (Modifier) -> Unit = { modifier ->
        Box(
            modifier = modifier.background(MaterialTheme.colorScheme.surfaceContainerLowest),
            contentAlignment = Alignment.Center
        ) {
            AndroidView(
                factory = {
                    EditorCanvasView(it).also { view ->
                        editorView = view
                        view.onTextSelected = { overlay ->
                            selectedOverlay = overlay?.copy()
                            if (overlay != null) {
                                textColor = overlay.color
                                textSizeRatio = overlay.textSizeRatio
                                textFontKey = overlay.fontKey
                                textBold = overlay.bold
                                textItalic = overlay.italic
                                textUnderline = overlay.underline
                                if (overlay.outlineColor != 0 && overlay.outlineWidthRatio > 0.005f) {
                                    textOutlineColor = overlay.outlineColor
                                    textOutlineWidth = overlay.outlineWidthRatio.coerceIn(0f, 0.28f)
                                } else {
                                    textOutlineWidth = 0f
                                }
                                textShadowColor = overlay.shadowColor
                                textShadowRadius = overlay.shadowRadiusRatio.coerceIn(0f, 0.35f)
                                textShadowOffsetX = overlay.shadowOffsetXRatio.coerceIn(-0.40f, 0.40f)
                                textShadowOffsetY = overlay.shadowOffsetYRatio.coerceIn(-0.40f, 0.40f)
                                textShadowOpacity = overlay.shadowOpacity.coerceIn(0f, 1f)
                                textGradientEnabled = overlay.gradientEnabled
                                textGradientEndColor = overlay.gradientEndColor
                                textGradientDirection = overlay.gradientDirection.coerceIn(0, 2)
                                textOpacity = overlay.opacity.coerceIn(0f, 1f)
                                textBgStyle = when (overlay.bgColor) {
                                    0 -> 0
                                    android.graphics.Color.WHITE -> 1
                                    else -> 2
                                }
                                val (nx, ny) = view.normalizedOverlayPosition(overlay)
                                lastTextX = nx
                                lastTextY = ny
                                lastTextRotation = overlay.rotationDeg
                            }
                        }
                        view.onTextTransformed = { overlay ->
                            selectedOverlay = overlay.copy()
                            textSizeRatio = overlay.textSizeRatio
                            lastTextRotation = overlay.rotationDeg
                            val (nx, ny) = view.normalizedOverlayPosition(overlay)
                            lastTextX = nx
                            lastTextY = ny
                        }
                        view.onTextTransformCommitted = { overlay ->
                            val (nx, ny) = view.normalizedOverlayPosition(overlay)
                            lastTextX = nx
                            lastTextY = ny
                            textSizeRatio = overlay.textSizeRatio
                            lastTextRotation = overlay.rotationDeg
                            editorPrefs.edit()
                                .putFloat("last_text_size_ratio", overlay.textSizeRatio)
                                .putFloat("last_text_x", nx)
                                .putFloat("last_text_y", ny)
                                .putFloat("last_text_rotation", overlay.rotationDeg)
                                .apply()
                        }
                        view.onZoomChanged = { zoom ->
                            canvasZoom = zoom
                        }
                        view.onHistoryChanged = { u, r ->
                            canUndo = u
                            canRedo = r
                        }
                    }
                },
                update = { view ->
                    view.originalBitmap = rawPreview
                    view.setSource(transformedPreview)
                    view.comparingOriginal = comparingOriginal
                    view.straightenAngle = straightenAngle
                    view.perspectiveV = perspectiveV
                    view.perspectiveH = perspectiveH
                    view.isStraightening = isStraightening
                    view.tool = activeTool
                    view.brushRadius = when (activeTool) {
                        EditorTool.DRAW -> drawBrushSize
                        EditorTool.SHAPE -> shapeStrokeSize
                        else -> brushSize
                    }
                    view.brushColor = drawColor
                    view.currentShapeType = shapeType
                    view.shapeFilled = shapeFilled
                    view.effectStrength = strength.toInt()
                    view.erasing = if (activeTool == EditorTool.DRAW || activeTool == EditorTool.SHAPE) drawErasing else erasing
                    view.colorFilter = androidFilter
                    view.vignetteStrength = adjustments.vignette
                },
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 8.dp, vertical = 6.dp)
            )

            eyedropperSession?.let { activeEyedropper ->
                CanvasEyedropperOverlay(
                    session = activeEyedropper,
                    onSample = { color, pos ->
                        eyedropperSession = eyedropperSession?.copy(currentColor = color, touchPos = pos)
                    },
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(horizontal = 8.dp, vertical = 6.dp)
                )
            }

            if (transformedPreview == null) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    CircularProgressIndicator(modifier = Modifier.size(28.dp), strokeWidth = 2.5.dp)
                    Text(
                        stringResource(R.string.editor_preparing),
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            androidx.compose.animation.AnimatedVisibility(
                visible = comparingOriginal,
                enter = fadeIn(tween(100)),
                exit = fadeOut(tween(120)),
                modifier = Modifier
                    .align(Alignment.TopCenter)
                    .padding(top = 10.dp)
            ) {
                Surface(
                    shape = RoundedCornerShape(16.dp),
                    color = MaterialTheme.colorScheme.inverseSurface.copy(alpha = 0.88f),
                    contentColor = MaterialTheme.colorScheme.inverseOnSurface
                ) {
                    Text(
                        text = stringResource(R.string.editor_original_badge),
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.SemiBold,
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 5.dp)
                    )
                }
            }

            if (canvasZoom > 1.05f) {
                Surface(
                    onClick = { editorView?.resetZoom() },
                    shape = RoundedCornerShape(16.dp),
                    color = MaterialTheme.colorScheme.surfaceContainerHigh.copy(alpha = 0.90f),
                    contentColor = MaterialTheme.colorScheme.onSurface,
                    tonalElevation = 4.dp,
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .padding(10.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp),
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
                    ) {
                        Text(
                            text = "${((canvasZoom * 10).roundToInt() / 10f)}×",
                            style = MaterialTheme.typography.labelMedium,
                            fontWeight = FontWeight.Bold
                        )
                        Text(text = "•", style = MaterialTheme.typography.labelSmall)
                        Text(
                            text = stringResource(R.string.editor_reset_zoom),
                            style = MaterialTheme.typography.labelSmall
                        )
                    }
                }
            }
        }
    }

    val controlsDeckContent: @Composable (EditorCategory) -> Unit = { currentCategory ->
        when (currentCategory) {
            EditorCategory.TRANSFORM -> TransformDeck(
                subPanel = transformSubPanel,
                onSubPanelChange = { transformSubPanel = it },
                rotation = rotation,
                flipH = flipHorizontal,
                flipV = flipVertical,
                straightenAngle = straightenAngle,
                perspectiveV = perspectiveV,
                perspectiveH = perspectiveH,
                cropPreset = cropPreset,
                isCustomResized = isCustomResized,
                hasCustomCrop = editorView?.hasCustomCrop() == true,
                onRotateLeft = { rotation = (rotation - 90 + 360) % 360 },
                onRotateRight = { rotation = (rotation + 90) % 360 },
                onToggleFlipH = { flipHorizontal = !flipHorizontal },
                onToggleFlipV = { flipVertical = !flipVertical },
                onStraightenChange = { straightenAngle = it },
                onPerspectiveVChange = { perspectiveV = it },
                onPerspectiveHChange = { perspectiveH = it },
                onGridActive = { isStraightening = it },
                onSelectCropAspect = { label, aspect ->
                    cropPreset = label
                    editorView?.setCropAspect(aspect)
                },
                onOpenResize = { showResizeDialog = true },
                onResetAll = {
                    rotation = 0
                    flipHorizontal = false
                    flipVertical = false
                    straightenAngle = 0f
                    perspectiveV = 0f
                    perspectiveH = 0f
                    cropPreset = "Manual"
                    editorView?.resetCrop()
                }
            )
            EditorCategory.FILTERS -> FilterDeck(
                thumbnail = filterThumbnail,
                selectedFilter = selectedFilter,
                intensity = filterIntensity,
                onSelectFilter = { filter ->
                    if (selectedFilter != filter) {
                        selectedFilter = filter
                        filterIntensity = 1f
                    }
                },
                onIntensityChange = { filterIntensity = it }
            )
            EditorCategory.ADJUST -> AdjustDeck(
                selected = selectedAdjust,
                onSelect = { selectedAdjust = it },
                adjustments = adjustments,
                onUpdateAdjustments = { adjustments = it },
                onResetAll = { adjustments = EditorAdjustments() }
            )
            EditorCategory.MARKUP -> MarkupDeck(
                subMode = markupSubMode,
                onSubModeChange = {
                    markupSubMode = it
                    if (it != MarkupSubMode.TEXT) {
                        showTextEffectsPanel = false
                        editorView?.selectedTextId = null
                        selectedOverlay = null
                    }
                },
                brushSize = drawBrushSize,
                brushColor = drawColor,
                erasing = drawErasing,
                onBrushSize = { drawBrushSize = it },
                onColor = {
                    drawColor = it
                    if (drawErasing) drawErasing = false
                },
                onErase = { drawErasing = it },
                onClearStrokes = { editorView?.clearStrokes() },
                shapeType = shapeType,
                onShapeTypeChange = { shapeType = it },
                shapeFilled = shapeFilled,
                onShapeFilledChange = { shapeFilled = it },
                shapeStrokeSize = shapeStrokeSize,
                onShapeStrokeSizeChange = { shapeStrokeSize = it },
                selectedOverlay = selectedOverlay,
                textColor = textColor,
                textBgStyle = textBgStyle,
                textSizeRatio = textSizeRatio,
                textFontLabel = fontDisplayName(context, textFontKey),
                textBold = textBold,
                textItalic = textItalic,
                textUnderline = textUnderline,
                hasTextEffects = showTextEffectsPanel ||
                    textOutlineWidth > 0.005f ||
                    (textShadowOpacity > 0.005f && (textShadowRadius > 0.005f || abs(textShadowOffsetX) > 0.005f || abs(textShadowOffsetY) > 0.005f)) ||
                    textGradientEnabled ||
                    textOpacity < 0.995f,
                onOpenTextInput = { showTextInputDialog = true },
                onOpenFontPicker = {
                    availableFonts = listEditorFonts(context)
                    showFontPickerDialog = true
                },
                onToggleTextBold = { applyAndPersistTextStyle(bold = !textBold) },
                onToggleTextItalic = { applyAndPersistTextStyle(italic = !textItalic) },
                onToggleTextUnderline = { applyAndPersistTextStyle(underline = !textUnderline) },
                onOpenTextEffects = { showTextEffectsPanel = !showTextEffectsPanel },
                onTextColorChange = { c -> applyAndPersistTextStyle(color = c) },
                onCycleTextBgStyle = { applyAndPersistTextStyle(bgStyle = (textBgStyle + 1) % 3) },
                onTextSizeChange = { size -> applyAndPersistTextStyle(sizeRatio = size) },
                onResetTextRotation = {
                    lastTextRotation = 0f
                    editorPrefs.edit().putFloat("last_text_rotation", 0f).apply()
                    editorView?.setSelectedTextRotation(0f)
                    selectedOverlay = editorView?.session?.textOverlays?.find { it.id == selectedOverlay?.id }?.copy()
                },
                onDeleteText = {
                    editorView?.removeSelectedText()
                    selectedOverlay = null
                },
                onDeselectText = {
                    editorView?.selectedTextId = null
                    selectedOverlay = null
                }
            )
            EditorCategory.PRIVACY -> PrivacyDeck(
                subMode = privacySubMode,
                onSubModeChange = {
                    privacySubMode = it
                    if (erasing) erasing = false
                },
                size = brushSize,
                strength = strength,
                erasing = erasing,
                onSize = { brushSize = it },
                onStrength = { strength = it },
                onErase = { erasing = it },
                onClear = { editorView?.clearStrokes() }
            )
        }
    }

    val launchImageEyedropper: (Int, (Int) -> Unit, (Int) -> Unit) -> Unit = { initialColor, onApply, onReopenPicker ->
        val snap = editorView?.captureVisualSnapshot()
        if (snap != null) {
            eyedropperSession = EyedropperSession(
                snapshot = snap,
                initialColor = initialColor,
                currentColor = initialColor,
                touchPos = null,
                onApply = onApply,
                onReopenPicker = onReopenPicker,
            )
        }
    }

    val textEffectsInlineHost: @Composable (Boolean) -> Unit = { isLandscape ->
        TextEffectsInlinePanel(
            isLandscape = isLandscape,
            activeTab = activeTextEffectTab,
            onTabChange = { activeTextEffectTab = it },
            textColor = textColor,
            opacity = textOpacity,
            outlineWidth = textOutlineWidth,
            outlineColor = textOutlineColor,
            shadowRadius = textShadowRadius,
            shadowOffsetX = textShadowOffsetX,
            shadowOffsetY = textShadowOffsetY,
            shadowOpacity = textShadowOpacity,
            shadowColor = textShadowColor,
            gradientEnabled = textGradientEnabled,
            gradientEndColor = textGradientEndColor,
            gradientDirection = textGradientDirection,
            onOpacityChange = { applyAndPersistTextStyle(opacity = it) },
            onOutlineWidthChange = { applyAndPersistTextStyle(outlineWidth = it) },
            onOutlineColorChange = { applyAndPersistTextStyle(outlineColor = it) },
            onShadowRadiusChange = { applyAndPersistTextStyle(shadowRadius = it) },
            onShadowOffsetXChange = { applyAndPersistTextStyle(shadowOffsetX = it) },
            onShadowOffsetYChange = { applyAndPersistTextStyle(shadowOffsetY = it) },
            onShadowOpacityChange = { applyAndPersistTextStyle(shadowOpacity = it) },
            onShadowColorChange = { applyAndPersistTextStyle(shadowColor = it) },
            onGradientEnabledChange = { applyAndPersistTextStyle(gradientEnabled = it) },
            onGradientStartColorChange = { applyAndPersistTextStyle(color = it) },
            onGradientEndColorChange = { applyAndPersistTextStyle(gradientEndColor = it) },
            onGradientDirectionChange = { applyAndPersistTextStyle(gradientDirection = it) },
            onReset = {
                applyAndPersistTextStyle(
                    opacity = 1f,
                    outlineWidth = 0f,
                    shadowRadius = 0f,
                    shadowOffsetX = 0f,
                    shadowOffsetY = 0f,
                    shadowOpacity = 0.8f,
                    gradientEnabled = false,
                )
            },
            onDone = { showTextEffectsPanel = false },
        )
    }

    BackHandler(enabled = eyedropperSession != null) {
        eyedropperSession = null
    }
    BackHandler(enabled = showTextEffectsPanel && eyedropperSession == null) {
        showTextEffectsPanel = false
    }

    CompositionLocalProvider(LocalImageColorPicker provides launchImageEyedropper) {
    Surface(
        modifier = Modifier.fillMaxSize(),
        color = MaterialTheme.colorScheme.surfaceContainerLowest,
        contentColor = MaterialTheme.colorScheme.onSurface
    ) {
        Column(Modifier.fillMaxSize()) {
            // Compact Top Bar
            Surface(
                color = MaterialTheme.colorScheme.surfaceContainerLow,
                contentColor = MaterialTheme.colorScheme.onSurface
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .statusBarsPadding()
                        .height(if (landscape) 46.dp else 52.dp)
                        .padding(horizontal = 8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    IconButton(onClick = requestClose) {
                        Icon(
                            Icons.Outlined.Close,
                            contentDescription = stringResource(R.string.editor_close),
                            modifier = Modifier.size(22.dp)
                        )
                    }
                    Spacer(Modifier.weight(1f))
                    IconButton(
                        onClick = { editorView?.undoStroke() },
                        enabled = canUndo,
                        modifier = Modifier.size(40.dp)
                    ) {
                        Icon(
                            Icons.AutoMirrored.Outlined.Undo,
                            contentDescription = stringResource(R.string.editor_undo_stroke),
                            modifier = Modifier.size(20.dp)
                        )
                    }
                    IconButton(
                        onClick = { editorView?.redoStroke() },
                        enabled = canRedo,
                        modifier = Modifier.size(40.dp)
                    ) {
                        Icon(
                            Icons.AutoMirrored.Outlined.Redo,
                            contentDescription = stringResource(R.string.editor_redo_stroke),
                            modifier = Modifier.size(20.dp)
                        )
                    }
                    Box(
                        modifier = Modifier
                            .size(40.dp)
                            .clip(CircleShape)
                            .pointerInput(hasAnyEdits) {
                                if (!hasAnyEdits) return@pointerInput
                                detectTapGestures(
                                    onPress = {
                                        comparingOriginal = true
                                        try {
                                            tryAwaitRelease()
                                        } finally {
                                            comparingOriginal = false
                                        }
                                    }
                                )
                            },
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            Icons.Outlined.Compare,
                            contentDescription = stringResource(R.string.editor_compare_hold),
                            tint = when {
                                comparingOriginal -> MaterialTheme.colorScheme.primary
                                hasAnyEdits -> MaterialTheme.colorScheme.onSurface
                                else -> MaterialTheme.colorScheme.onSurface.copy(alpha = 0.35f)
                            },
                            modifier = Modifier.size(20.dp)
                        )
                    }
                    Spacer(Modifier.width(6.dp))
                    Button(
                        enabled = !saving && transformedPreview != null,
                        onClick = { showSaveAsDialog = true },
                        shape = RoundedCornerShape(20.dp),
                        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 0.dp),
                        modifier = Modifier.height(34.dp)
                    ) {
                        Text(
                            text = if (saving) stringResource(R.string.action_saving)
                            else stringResource(R.string.action_save),
                            style = MaterialTheme.typography.labelLarge,
                            maxLines = 1
                        )
                    }
                }
            }

            if (landscape) {
                Row(modifier = Modifier.weight(1f).fillMaxWidth()) {
                    canvasPane(Modifier.weight(1f).fillMaxHeight())
                    VerticalDivider(color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.25f))
                    Surface(
                        color = MaterialTheme.colorScheme.surfaceContainerLow,
                        contentColor = MaterialTheme.colorScheme.onSurface,
                        modifier = Modifier
                            .width(304.dp)
                            .fillMaxHeight()
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxSize()
                                .navigationBarsPadding(),
                            verticalArrangement = Arrangement.SpaceBetween
                        ) {
                            val activeEyedropper = eyedropperSession
                            if (activeEyedropper != null) {
                                EyedropperBottomBar(
                                    currentColor = activeEyedropper.currentColor,
                                    isLandscape = true,
                                    onCancel = { eyedropperSession = null },
                                    onOpenRgbHsv = {
                                        val s = eyedropperSession
                                        eyedropperSession = null
                                        s?.onReopenPicker?.invoke(s.currentColor)
                                    },
                                    onApply = {
                                        val s = eyedropperSession
                                        eyedropperSession = null
                                        s?.onApply?.invoke(s.currentColor)
                                    }
                                )
                            } else if (showTextEffectsPanel) {
                                Box(
                                    modifier = Modifier
                                        .weight(1f)
                                        .fillMaxWidth()
                                ) {
                                    textEffectsInlineHost(true)
                                }
                            } else {
                                Box(
                                    modifier = Modifier
                                        .weight(1f)
                                        .fillMaxWidth()
                                        .padding(horizontal = 8.dp, vertical = 6.dp),
                                    contentAlignment = Alignment.Center
                                ) {
                                    AnimatedContent(
                                        targetState = category,
                                        transitionSpec = {
                                            fadeIn(tween(150)) togetherWith fadeOut(tween(100))
                                        },
                                        label = "EditorCategorySwitchLandscape"
                                    ) { currentCategory ->
                                        Column(
                                            modifier = Modifier.fillMaxWidth(),
                                            verticalArrangement = Arrangement.spacedBy(6.dp)
                                        ) {
                                            controlsDeckContent(currentCategory)
                                        }
                                    }
                                }
                                HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.25f))
                                EditorCategoryBar(
                                    selected = category,
                                    onSelect = { next ->
                                        category = next
                                        if (next != EditorCategory.MARKUP) {
                                            showTextEffectsPanel = false
                                            editorView?.selectedTextId = null
                                            selectedOverlay = null
                                        }
                                    }
                                )
                            }
                        }
                    }
                }
            } else {
                canvasPane(Modifier.weight(1f).fillMaxWidth())

                Surface(
                    color = MaterialTheme.colorScheme.surfaceContainerLow,
                    contentColor = MaterialTheme.colorScheme.onSurface,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .navigationBarsPadding()
                    ) {
                        HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.25f))
                        val activeEyedropper = eyedropperSession
                        if (activeEyedropper != null) {
                            EyedropperBottomBar(
                                currentColor = activeEyedropper.currentColor,
                                isLandscape = false,
                                onCancel = { eyedropperSession = null },
                                onOpenRgbHsv = {
                                    val s = eyedropperSession
                                    eyedropperSession = null
                                    s?.onReopenPicker?.invoke(s.currentColor)
                                },
                                onApply = {
                                    val s = eyedropperSession
                                    eyedropperSession = null
                                    s?.onApply?.invoke(s.currentColor)
                                }
                            )
                        } else if (showTextEffectsPanel) {
                            textEffectsInlineHost(false)
                        } else {
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(136.dp)
                                    .padding(top = 6.dp, bottom = 4.dp)
                            ) {
                                AnimatedContent(
                                    targetState = category,
                                    transitionSpec = {
                                        fadeIn(tween(150)) togetherWith fadeOut(tween(100))
                                    },
                                    label = "EditorCategorySwitch"
                                ) { currentCategory ->
                                    Column(
                                        modifier = Modifier.fillMaxSize(),
                                        verticalArrangement = Arrangement.SpaceBetween
                                    ) {
                                        controlsDeckContent(currentCategory)
                                    }
                                }
                            }
                            HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.2f))
                            EditorCategoryBar(
                                selected = category,
                                onSelect = { next ->
                                    category = next
                                    if (next != EditorCategory.MARKUP) {
                                        showTextEffectsPanel = false
                                        editorView?.selectedTextId = null
                                        selectedOverlay = null
                                    }
                                }
                            )
                        }
                    }
                }
            }
        }
    }
    }

    if (showDiscardDialog) {
        AlertDialog(
            onDismissRequest = { showDiscardDialog = false },
            title = { Text(stringResource(R.string.editor_discard_title)) },
            text = { Text(stringResource(R.string.editor_discard_desc)) },
            confirmButton = {
                TextButton(onClick = {
                    showDiscardDialog = false
                    onClose()
                }) {
                    Text(
                        stringResource(R.string.editor_discard_confirm),
                        color = MaterialTheme.colorScheme.error,
                        fontWeight = FontWeight.SemiBold
                    )
                }
            },
            dismissButton = {
                TextButton(onClick = { showDiscardDialog = false }) {
                    Text(stringResource(R.string.editor_keep_editing))
                }
            }
        )
    }

    if (showTextInputDialog) {
        TextOverlayInputDialog(
            initialText = selectedOverlay?.text ?: lastEnteredText,
            isEditing = selectedOverlay != null,
            onDismiss = { showTextInputDialog = false },
            onConfirm = { entered ->
                val clean = entered.trim()
                if (clean.isNotEmpty()) {
                    lastEnteredText = clean
                    editorPrefs.edit()
                        .putString("last_text", clean)
                        .putInt("last_text_color", textColor)
                        .putInt("last_text_bg_style", textBgStyle)
                        .putFloat("last_text_size_ratio", textSizeRatio)
                        .putString("last_text_font_key", textFontKey)
                        .putBoolean("last_text_bold", textBold)
                        .putBoolean("last_text_italic", textItalic)
                        .putBoolean("last_text_underline", textUnderline)
                        .putInt("last_text_outline_color", textOutlineColor)
                        .putFloat("last_text_outline_width", textOutlineWidth)
                        .putInt("last_text_shadow_color", textShadowColor)
                        .putFloat("last_text_shadow_radius", textShadowRadius)
                        .putFloat("last_text_shadow_dx", textShadowOffsetX)
                        .putFloat("last_text_shadow_dy", textShadowOffsetY)
                        .putFloat("last_text_shadow_opacity", textShadowOpacity)
                        .putBoolean("last_text_gradient_enabled", textGradientEnabled)
                        .putInt("last_text_gradient_end_color", textGradientEndColor)
                        .putInt("last_text_gradient_dir", textGradientDirection)
                        .putFloat("last_text_opacity", textOpacity)
                        .putFloat("last_text_x", lastTextX)
                        .putFloat("last_text_y", lastTextY)
                        .putFloat("last_text_rotation", lastTextRotation)
                        .apply()
                    val effectiveOutlineColor = if (textOutlineWidth > 0.005f) textOutlineColor else 0
                    if (selectedOverlay != null) {
                        editorView?.updateSelectedText(
                            text = clean,
                            color = textColor,
                            bgColor = bgColorForStyle(textBgStyle),
                            sizeRatio = textSizeRatio,
                            fontKey = textFontKey,
                            bold = textBold,
                            italic = textItalic,
                            underline = textUnderline,
                            outlineColor = effectiveOutlineColor,
                            outlineWidthRatio = textOutlineWidth,
                            shadowColor = textShadowColor,
                            shadowRadiusRatio = textShadowRadius,
                            shadowOffsetXRatio = textShadowOffsetX,
                            shadowOffsetYRatio = textShadowOffsetY,
                            shadowOpacity = textShadowOpacity,
                            gradientEnabled = textGradientEnabled,
                            gradientEndColor = textGradientEndColor,
                            gradientDirection = textGradientDirection,
                            opacity = textOpacity,
                        )
                        selectedOverlay = editorView?.session?.textOverlays?.find { it.id == selectedOverlay?.id }?.copy()
                    } else {
                        val added = editorView?.addTextOverlay(
                            text = clean,
                            color = textColor,
                            bgColor = bgColorForStyle(textBgStyle),
                            sizeRatio = textSizeRatio,
                            fontKey = textFontKey,
                            bold = textBold,
                            italic = textItalic,
                            underline = textUnderline,
                            outlineColor = effectiveOutlineColor,
                            outlineWidthRatio = textOutlineWidth,
                            shadowColor = textShadowColor,
                            shadowRadiusRatio = textShadowRadius,
                            shadowOffsetXRatio = textShadowOffsetX,
                            shadowOffsetYRatio = textShadowOffsetY,
                            shadowOpacity = textShadowOpacity,
                            gradientEnabled = textGradientEnabled,
                            gradientEndColor = textGradientEndColor,
                            gradientDirection = textGradientDirection,
                            opacity = textOpacity,
                            normX = lastTextX,
                            normY = lastTextY,
                            rotationDeg = lastTextRotation,
                        )
                        selectedOverlay = added?.copy()
                    }
                }
                showTextInputDialog = false
            }
        )
    }

    if (showFontPickerDialog) {
        TextFontPickerDialog(
            context = context,
            fonts = availableFonts,
            selectedFontKey = textFontKey,
            onSelect = { fontKey ->
                applyAndPersistTextStyle(fontKey = fontKey)
                showFontPickerDialog = false
            },
            onImportClick = {
                fontPickerLauncher.launch(arrayOf("*/*"))
            },
            onDeleteCustomFont = { fontKey ->
                deleteEditorFont(context, fontKey)
                availableFonts = listEditorFonts(context)
                if (textFontKey == fontKey) {
                    applyAndPersistTextStyle(fontKey = EDITOR_FONT_DEFAULT)
                }
            },
            onDismiss = { showFontPickerDialog = false }
        )
    }

    if (showResizeDialog) {
        ResizeDialog(
            baseWidth = baseWidth,
            baseHeight = baseHeight,
            currentWidth = resizeWidth,
            currentHeight = resizeHeight,
            lockAspect = lockAspect,
            onDismiss = { showResizeDialog = false },
            onApply = { w, h, maxBytes ->
                isCustomResized = true
                resizeWidth = w
                resizeHeight = h
                targetMaxBytes = maxBytes
                showResizeDialog = false
            },
            onReset = {
                isCustomResized = false
                resizeWidth = baseWidth.toString()
                resizeHeight = baseHeight.toString()
                targetMaxBytes = null
                showResizeDialog = false
            }
        )
    }

    if (showSaveAsDialog) {
        val effectiveDialogFormat = if (overwriteOriginal && !image.isRaw) originalExportFormat else selectedExportFormat
        val dialogQuality = when (effectiveDialogFormat) {
            ExportFormat.WEBP -> webpQuality
            ExportFormat.JPEG -> jpegQuality
            ExportFormat.PNG -> 100
        }
        SaveAsDialog(
            selectedFormat = selectedExportFormat,
            originalFormat = originalExportFormat,
            overwriteOriginal = overwriteOriginal && !image.isRaw,
            isVaultImage = isVaultImage,
            quality = dialogQuality,
            onQualityChange = { q ->
                val clamped = q.coerceIn(70, 100)
                when (effectiveDialogFormat) {
                    ExportFormat.WEBP -> {
                        webpQuality = clamped
                        editorPrefs.edit().putInt("webp_quality", clamped).apply()
                    }
                    ExportFormat.JPEG -> {
                        jpegQuality = clamped
                        editorPrefs.edit().putInt("jpeg_quality", clamped).apply()
                    }
                    ExportFormat.PNG -> Unit
                }
            },
            onToggleOverwrite = {
                if (!image.isRaw) {
                    overwriteOriginal = it
                    if (it) {
                        selectedExportFormat = originalExportFormat
                    }
                } else {
                    overwriteOriginal = false
                }
            },
            onSelectFormat = { selectedExportFormat = it },
            onDismiss = { if (!saving) showSaveAsDialog = false },
            onConfirm = {
                showSaveAsDialog = false
                val session = editorView?.session ?: return@SaveAsDialog
                val crop = RectF(session.crop)
                val strokes = session.strokes.map { it.copy(points = it.points.toMutableList()) }
                val textOverlays = session.textOverlays.map { it.copy() }
                session.textOverlays.lastOrNull()?.let { last ->
                    val (nx, ny) = editorView?.normalizedOverlayPosition(last) ?: (lastTextX to lastTextY)
                    val bgStyle = when (last.bgColor) {
                        0 -> 0
                        android.graphics.Color.WHITE -> 1
                        else -> 2
                    }
                    val outlineColorToSave = if (last.outlineColor != 0) last.outlineColor else textOutlineColor
                    val outlineWidthToSave = if (last.outlineColor != 0 && last.outlineWidthRatio > 0.005f) last.outlineWidthRatio else 0f
                    editorPrefs.edit()
                        .putString("last_text", last.text)
                        .putInt("last_text_color", last.color)
                        .putInt("last_text_bg_style", bgStyle)
                        .putFloat("last_text_size_ratio", last.textSizeRatio)
                        .putString("last_text_font_key", last.fontKey)
                        .putBoolean("last_text_bold", last.bold)
                        .putBoolean("last_text_italic", last.italic)
                        .putBoolean("last_text_underline", last.underline)
                        .putInt("last_text_outline_color", outlineColorToSave)
                        .putFloat("last_text_outline_width", outlineWidthToSave)
                        .putInt("last_text_shadow_color", last.shadowColor)
                        .putFloat("last_text_shadow_radius", last.shadowRadiusRatio)
                        .putFloat("last_text_shadow_dx", last.shadowOffsetXRatio)
                        .putFloat("last_text_shadow_dy", last.shadowOffsetYRatio)
                        .putFloat("last_text_shadow_opacity", last.shadowOpacity)
                        .putBoolean("last_text_gradient_enabled", last.gradientEnabled)
                        .putInt("last_text_gradient_end_color", last.gradientEndColor)
                        .putInt("last_text_gradient_dir", last.gradientDirection)
                        .putFloat("last_text_opacity", last.opacity)
                        .putFloat("last_text_x", nx)
                        .putFloat("last_text_y", ny)
                        .putFloat("last_text_rotation", last.rotationDeg)
                        .apply()
                }
                val shouldOverwrite = overwriteOriginal && !image.isRaw
                val format = if (shouldOverwrite) originalExportFormat else selectedExportFormat
                val exportQuality = when (format) {
                    ExportFormat.WEBP -> webpQuality
                    ExportFormat.JPEG -> jpegQuality
                    ExportFormat.PNG -> 100
                }
                saving = true
                scope.launch {
                    if (isVaultImage && onSaveVaultEdit != null) {
                        val tags = readEditorExifTags(context, image)
                        val bytes = runCatching {
                            renderEditedBitmapToBytes(
                                context = context,
                                image = image,
                                rotation = rotation,
                                flipH = flipHorizontal,
                                flipV = flipVertical,
                                straightenAngle = straightenAngle,
                                perspectiveH = perspectiveH,
                                perspectiveV = perspectiveV,
                                filter = selectedFilter,
                                filterIntensity = filterIntensity,
                                adjustments = adjustments,
                                crop = crop,
                                requestedWidth = if (isCustomResized) resizeWidth.toIntOrNull() else null,
                                requestedHeight = if (isCustomResized) resizeHeight.toIntOrNull() else null,
                                strokes = strokes,
                                textOverlays = textOverlays,
                                targetMaxBytes = if (isCustomResized) targetMaxBytes else null,
                                format = format,
                                quality = exportQuality
                            )
                        }.getOrElse {
                            if (it is CancellationException) throw it
                            null
                        }
                        if (bytes == null) {
                            saving = false
                            if (onSavedVault != null) onSavedVault(false, shouldOverwrite, null)
                            else onSaved(false, shouldOverwrite, null)
                            return@launch
                        }
                        val savedMedia = runCatching {
                            onSaveVaultEdit(image, bytes, format.extension, format.mimeType, tags, shouldOverwrite)
                        }.getOrElse {
                            if (it is CancellationException) throw it
                            null
                        }
                        saving = false
                        if (onSavedVault != null) {
                            onSavedVault(savedMedia != null, shouldOverwrite, savedMedia)
                        } else {
                            onSaved(savedMedia != null, shouldOverwrite, savedMedia?.uri)
                        }
                        return@launch
                    }
                    if (shouldOverwrite) {
                        val tags = readEditorExifTags(context, image)
                        val bytes = runCatching {
                            renderEditedBitmapToBytes(
                                context = context,
                                image = image,
                                rotation = rotation,
                                flipH = flipHorizontal,
                                flipV = flipVertical,
                                straightenAngle = straightenAngle,
                                perspectiveH = perspectiveH,
                                perspectiveV = perspectiveV,
                                filter = selectedFilter,
                                filterIntensity = filterIntensity,
                                adjustments = adjustments,
                                crop = crop,
                                requestedWidth = if (isCustomResized) resizeWidth.toIntOrNull() else null,
                                requestedHeight = if (isCustomResized) resizeHeight.toIntOrNull() else null,
                                strokes = strokes,
                                textOverlays = textOverlays,
                                targetMaxBytes = if (isCustomResized) targetMaxBytes else null,
                                format = format,
                                quality = exportQuality
                            )
                        }.getOrElse {
                            if (it is CancellationException) throw it
                            null
                        }

                        if (bytes == null) {
                            saving = false
                            onSaved(false, true, null)
                            return@launch
                        }

                        try {
                            val success = performOverwriteWrite(context, image, bytes, format, tags)
                            saving = false
                            onSaved(success, true, if (success) image.uri else null)
                        } catch (e: CancellationException) {
                            throw e
                        } catch (e: SecurityException) {
                            val consentSender = when {
                                Build.VERSION.SDK_INT >= 30 -> runCatching {
                                    MediaStore.createWriteRequest(context.contentResolver, listOf(canonicalMediaUri(context, image)))
                                }.getOrNull()?.intentSender
                                Build.VERSION.SDK_INT >= 29 && e is RecoverableSecurityException -> e.userAction.actionIntent.intentSender
                                else -> null
                            }

                            if (consentSender != null) {
                                pendingOverwriteBytes = bytes
                                pendingOverwriteFormat = format
                                pendingCachedTags = tags
                                writePermissionLauncher.launch(
                                    IntentSenderRequest.Builder(consentSender).build()
                                )
                            } else {
                                saving = false
                                onSaved(false, true, null)
                            }
                        } catch (e: Exception) {
                            saving = false
                            onSaved(false, true, null)
                        }
                    } else {
                        val savedUri = runCatching {
                            saveEditedCopy(
                                context = context,
                                image = image,
                                rotation = rotation,
                                flipH = flipHorizontal,
                                flipV = flipVertical,
                                straightenAngle = straightenAngle,
                                perspectiveH = perspectiveH,
                                perspectiveV = perspectiveV,
                                filter = selectedFilter,
                                filterIntensity = filterIntensity,
                                adjustments = adjustments,
                                crop = crop,
                                requestedWidth = if (isCustomResized) resizeWidth.toIntOrNull() else null,
                                requestedHeight = if (isCustomResized) resizeHeight.toIntOrNull() else null,
                                strokes = strokes,
                                textOverlays = textOverlays,
                                targetMaxBytes = if (isCustomResized) targetMaxBytes else null,
                                format = format,
                                quality = exportQuality
                            )
                        }.onFailure {
                            android.util.Log.e("IrisEditor", "saveEditedCopy failed (format=$format, quality=$exportQuality)", it)
                        }.getOrNull()
                        saving = false
                        onSaved(savedUri != null, false, savedUri)
                    }
                }
            }
        )
    }
}

@Composable
private fun EditorCategoryBar(
    selected: EditorCategory,
    onSelect: (EditorCategory) -> Unit,
) {
    val items = listOf(
        Triple(EditorCategory.TRANSFORM, Icons.Outlined.CropRotate, stringResource(R.string.editor_category_transform)),
        Triple(EditorCategory.FILTERS, Icons.Outlined.AutoAwesome, stringResource(R.string.editor_category_filters)),
        Triple(EditorCategory.ADJUST, Icons.Outlined.Tune, stringResource(R.string.editor_category_adjust)),
        Triple(EditorCategory.MARKUP, Icons.Outlined.Draw, stringResource(R.string.editor_category_markup)),
        Triple(EditorCategory.PRIVACY, Icons.Outlined.BlurOn, stringResource(R.string.editor_category_effects)),
    )
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(54.dp)
            .padding(horizontal = 6.dp, vertical = 4.dp),
        horizontalArrangement = Arrangement.spacedBy(2.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        items.forEach { (cat, icon, label) ->
            val isSelected = selected == cat
            Surface(
                onClick = { onSelect(cat) },
                shape = RoundedCornerShape(14.dp),
                color = if (isSelected) MaterialTheme.colorScheme.secondaryContainer else Color.Transparent,
                contentColor = if (isSelected) MaterialTheme.colorScheme.onSecondaryContainer else MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier
                    .weight(1f)
                    .fillMaxHeight()
            ) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center,
                    modifier = Modifier.padding(horizontal = 2.dp)
                ) {
                    Icon(
                        imageVector = icon,
                        contentDescription = label,
                        modifier = Modifier.size(19.dp)
                    )
                    Spacer(Modifier.height(2.dp))
                    Text(
                        text = label,
                        style = MaterialTheme.typography.labelSmall.copy(fontSize = 10.sp, lineHeight = 12.sp),
                        fontWeight = if (isSelected) FontWeight.SemiBold else FontWeight.Medium,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            }
        }
    }
}

@Composable
private fun EditorActionTile(
    icon: ImageVector,
    label: String,
    selected: Boolean = false,
    modified: Boolean = false,
    enabled: Boolean = true,
    iconRotation: Float = 0f,
    destructive: Boolean = false,
    onClick: () -> Unit,
) {
    val containerColor = when {
        selected -> MaterialTheme.colorScheme.primaryContainer
        modified -> MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.55f)
        else -> MaterialTheme.colorScheme.surfaceContainerHigh.copy(alpha = 0.7f)
    }
    val contentColor = when {
        !enabled -> MaterialTheme.colorScheme.onSurface.copy(alpha = 0.35f)
        destructive -> MaterialTheme.colorScheme.error
        selected -> MaterialTheme.colorScheme.onPrimaryContainer
        modified -> MaterialTheme.colorScheme.primary
        else -> MaterialTheme.colorScheme.onSurface
    }
    Surface(
        onClick = onClick,
        enabled = enabled,
        shape = RoundedCornerShape(14.dp),
        color = containerColor,
        contentColor = contentColor,
        border = if (selected) BorderStroke(1.2.dp, MaterialTheme.colorScheme.primary) else null,
        modifier = Modifier
            .widthIn(min = 58.dp)
            .height(58.dp)
    ) {
        Box(modifier = Modifier.padding(horizontal = 8.dp, vertical = 6.dp)) {
            if (modified && !selected) {
                Box(
                    modifier = Modifier
                        .size(5.dp)
                        .clip(CircleShape)
                        .background(MaterialTheme.colorScheme.primary)
                        .align(Alignment.TopEnd)
                )
            }
            Column(
                modifier = Modifier.align(Alignment.Center),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(3.dp)
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = label,
                    modifier = Modifier
                        .size(19.dp)
                        .rotate(iconRotation)
                )
                Text(
                    text = label,
                    style = MaterialTheme.typography.labelSmall.copy(fontSize = 10.sp, lineHeight = 12.sp),
                    fontWeight = if (selected || modified) FontWeight.SemiBold else FontWeight.Medium,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }
    }
}

@Composable
private fun PrecisionDialSlider(
    label: String,
    value: Float,
    defaultValue: Float,
    valueRange: ClosedFloatingPointRange<Float>,
    formattedValue: String,
    onValueChange: (Float) -> Unit,
    onActiveChanged: (Boolean) -> Unit = {},
    onReset: () -> Unit,
    extraActionLabel: String? = null,
    onExtraAction: (() -> Unit)? = null,
) {
    val modified = abs(value - defaultValue) > 0.002f
    val primaryColor = MaterialTheme.colorScheme.primary
    val tickColor = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.42f)
    val zeroTickColor = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.78f)
    val span = (valueRange.endInclusive - valueRange.start).coerceAtLeast(0.0001f)
    val normalizedValue = ((value - valueRange.start) / span).coerceIn(0f, 1f)
    val normalizedDefault = ((defaultValue - valueRange.start) / span).coerceIn(0f, 1f)
    val snapWindow = span * 0.018f

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 12.dp),
        verticalArrangement = Arrangement.spacedBy(2.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Text(
                    text = label,
                    style = MaterialTheme.typography.labelMedium,
                    fontWeight = FontWeight.SemiBold,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Surface(
                    shape = RoundedCornerShape(8.dp),
                    color = if (modified) MaterialTheme.colorScheme.primaryContainer else MaterialTheme.colorScheme.surfaceContainerHigh,
                    contentColor = if (modified) MaterialTheme.colorScheme.onPrimaryContainer else MaterialTheme.colorScheme.onSurfaceVariant
                ) {
                    Text(
                        text = formattedValue,
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(horizontal = 7.dp, vertical = 2.dp)
                    )
                }
            }
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                if (modified) {
                    Text(
                        text = stringResource(R.string.editor_action_reset_short),
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.SemiBold,
                        color = MaterialTheme.colorScheme.primary,
                        modifier = Modifier
                            .clip(RoundedCornerShape(8.dp))
                            .clickable(onClick = onReset)
                            .padding(horizontal = 6.dp, vertical = 2.dp)
                    )
                }
                if (extraActionLabel != null && onExtraAction != null) {
                    Text(
                        text = extraActionLabel,
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.Medium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier
                            .clip(RoundedCornerShape(8.dp))
                            .clickable(onClick = onExtraAction)
                            .padding(horizontal = 6.dp, vertical = 2.dp)
                    )
                }
            }
        }

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(34.dp)
                .pointerInput(valueRange, defaultValue) {
                    detectTapGestures { offset ->
                        val frac = (offset.x / size.width.coerceAtLeast(1)).coerceIn(0f, 1f)
                        val raw = valueRange.start + frac * span
                        val snapped = if (abs(raw - defaultValue) <= snapWindow) defaultValue else raw
                        onValueChange(snapped.coerceIn(valueRange.start, valueRange.endInclusive))
                    }
                }
                .pointerInput(valueRange, defaultValue) {
                    detectHorizontalDragGestures(
                        onDragStart = { onActiveChanged(true) },
                        onDragEnd = { onActiveChanged(false) },
                        onDragCancel = { onActiveChanged(false) },
                        onHorizontalDrag = { change, _ ->
                            change.consume()
                            val frac = (change.position.x / size.width.coerceAtLeast(1)).coerceIn(0f, 1f)
                            val raw = valueRange.start + frac * span
                            val snapped = if (abs(raw - defaultValue) <= snapWindow) defaultValue else raw
                            onValueChange(snapped.coerceIn(valueRange.start, valueRange.endInclusive))
                        }
                    )
                }
        ) {
            Canvas(modifier = Modifier.fillMaxSize()) {
                val padX = 10.dp.toPx()
                val usableW = (size.width - padX * 2f).coerceAtLeast(1f)
                val centerY = size.height * 0.56f
                val tickCount = 40
                val minFrac = minOf(normalizedDefault, normalizedValue)
                val maxFrac = maxOf(normalizedDefault, normalizedValue)

                for (i in 0..tickCount) {
                    val frac = i / tickCount.toFloat()
                    val x = padX + frac * usableW
                    val isMajor = i % 5 == 0
                    val isDefaultTick = abs(frac - normalizedDefault) < (0.5f / tickCount)
                    val inActiveSpan = modified && frac in (minFrac - 0.005f)..(maxFrac + 0.005f)
                    val halfH = when {
                        isDefaultTick -> 9.dp.toPx()
                        isMajor -> 7.dp.toPx()
                        else -> 4.dp.toPx()
                    }
                    drawLine(
                        color = when {
                            inActiveSpan -> primaryColor
                            isDefaultTick -> zeroTickColor
                            else -> tickColor
                        },
                        start = Offset(x, centerY - halfH),
                        end = Offset(x, centerY + halfH),
                        strokeWidth = if (isDefaultTick || isMajor) 1.8.dp.toPx() else 1.2.dp.toPx(),
                        cap = StrokeCap.Round
                    )
                }

                // Active thumb needle
                val thumbX = padX + normalizedValue * usableW
                drawLine(
                    color = primaryColor,
                    start = Offset(thumbX, 3.dp.toPx()),
                    end = Offset(thumbX, size.height - 3.dp.toPx()),
                    strokeWidth = 3.dp.toPx(),
                    cap = StrokeCap.Round
                )
            }
        }
    }
}

@Composable
private fun TransformDeck(
    subPanel: TransformSubPanel,
    onSubPanelChange: (TransformSubPanel) -> Unit,
    rotation: Int,
    flipH: Boolean,
    flipV: Boolean,
    straightenAngle: Float,
    perspectiveV: Float,
    perspectiveH: Float,
    cropPreset: String,
    isCustomResized: Boolean,
    hasCustomCrop: Boolean,
    onRotateLeft: () -> Unit,
    onRotateRight: () -> Unit,
    onToggleFlipH: () -> Unit,
    onToggleFlipV: () -> Unit,
    onStraightenChange: (Float) -> Unit,
    onPerspectiveVChange: (Float) -> Unit,
    onPerspectiveHChange: (Float) -> Unit,
    onGridActive: (Boolean) -> Unit,
    onSelectCropAspect: (String, Float?) -> Unit,
    onOpenResize: () -> Unit,
    onResetAll: () -> Unit,
) {
    val anyTransformModified = rotation != 0 || flipH || flipV ||
        straightenAngle != 0f || perspectiveV != 0f || perspectiveH != 0f || hasCustomCrop || cropPreset != "Manual"

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(58.dp),
        contentAlignment = Alignment.Center
    ) {
        when (subPanel) {
            TransformSubPanel.STRAIGHTEN -> {
                val displayDeg = (straightenAngle * 10).roundToInt() / 10f
                PrecisionDialSlider(
                    label = stringResource(R.string.editor_straighten),
                    value = straightenAngle,
                    defaultValue = 0f,
                    valueRange = -45f..45f,
                    formattedValue = "${if (displayDeg > 0) "+" else ""}${displayDeg}°",
                    onValueChange = onStraightenChange,
                    onActiveChanged = onGridActive,
                    onReset = { onStraightenChange(0f) }
                )
            }
            TransformSubPanel.VERTICAL -> {
                val displayDeg = (perspectiveV * 10).roundToInt() / 10f
                PrecisionDialSlider(
                    label = stringResource(R.string.editor_perspective_vertical),
                    value = perspectiveV,
                    defaultValue = 0f,
                    valueRange = -35f..35f,
                    formattedValue = "${if (displayDeg > 0) "+" else ""}${displayDeg}°",
                    onValueChange = onPerspectiveVChange,
                    onActiveChanged = onGridActive,
                    onReset = { onPerspectiveVChange(0f) }
                )
            }
            TransformSubPanel.HORIZONTAL -> {
                val displayDeg = (perspectiveH * 10).roundToInt() / 10f
                PrecisionDialSlider(
                    label = stringResource(R.string.editor_perspective_horizontal),
                    value = perspectiveH,
                    defaultValue = 0f,
                    valueRange = -35f..35f,
                    formattedValue = "${if (displayDeg > 0) "+" else ""}${displayDeg}°",
                    onValueChange = onPerspectiveHChange,
                    onActiveChanged = onGridActive,
                    onReset = { onPerspectiveHChange(0f) }
                )
            }
            TransformSubPanel.RATIO -> {
                val ratioScroll = rememberScrollState()
                val presets = listOf(
                    stringResource(R.string.editor_crop_manual) to null,
                    "1:1" to 1f,
                    "4:3" to 4f / 3f,
                    "3:4" to 3f / 4f,
                    "16:9" to 16f / 9f,
                    "9:16" to 9f / 16f,
                    "3:2" to 3f / 2f,
                    "2:3" to 2f / 3f,
                )
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .fadingHorizontalEdges(ratioScroll)
                        .horizontalScroll(ratioScroll)
                        .padding(horizontal = 12.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    presets.forEach { (name, ratio) ->
                        FilterChip(
                            selected = cropPreset == name,
                            onClick = { onSelectCropAspect(name, ratio) },
                            label = { Text(name, style = MaterialTheme.typography.labelMedium) }
                        )
                    }
                }
            }
        }
    }

    val toolsScroll = rememberScrollState()
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .fadingHorizontalEdges(toolsScroll)
            .horizontalScroll(toolsScroll)
            .padding(horizontal = 12.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        EditorActionTile(
            icon = Icons.Outlined.Straighten,
            label = stringResource(R.string.editor_straighten),
            selected = subPanel == TransformSubPanel.STRAIGHTEN,
            modified = straightenAngle != 0f,
            onClick = { onSubPanelChange(TransformSubPanel.STRAIGHTEN) }
        )
        EditorActionTile(
            icon = Icons.Outlined.SwapVert,
            label = stringResource(R.string.editor_perspective_vertical),
            selected = subPanel == TransformSubPanel.VERTICAL,
            modified = perspectiveV != 0f,
            onClick = { onSubPanelChange(TransformSubPanel.VERTICAL) }
        )
        EditorActionTile(
            icon = Icons.Outlined.SwapHoriz,
            label = stringResource(R.string.editor_perspective_horizontal),
            selected = subPanel == TransformSubPanel.HORIZONTAL,
            modified = perspectiveH != 0f,
            onClick = { onSubPanelChange(TransformSubPanel.HORIZONTAL) }
        )
        EditorActionTile(
            icon = Icons.Outlined.Crop,
            label = stringResource(R.string.editor_action_ratio),
            selected = subPanel == TransformSubPanel.RATIO,
            modified = cropPreset != "Manual" || hasCustomCrop,
            onClick = { onSubPanelChange(TransformSubPanel.RATIO) }
        )
        EditorActionTile(
            icon = Icons.AutoMirrored.Outlined.RotateLeft,
            label = stringResource(R.string.editor_action_rotate_left_short),
            modified = rotation != 0,
            onClick = onRotateLeft
        )
        EditorActionTile(
            icon = Icons.AutoMirrored.Outlined.RotateRight,
            label = stringResource(R.string.editor_action_rotate_right_short),
            modified = rotation != 0,
            onClick = onRotateRight
        )
        EditorActionTile(
            icon = Icons.Outlined.Flip,
            label = stringResource(R.string.editor_action_flip_h_short),
            selected = flipH,
            onClick = onToggleFlipH
        )
        EditorActionTile(
            icon = Icons.Outlined.Flip,
            label = stringResource(R.string.editor_action_flip_v_short),
            selected = flipV,
            iconRotation = 90f,
            onClick = onToggleFlipV
        )
        EditorActionTile(
            icon = Icons.Outlined.AspectRatio,
            label = stringResource(R.string.editor_action_resize_short),
            modified = isCustomResized,
            onClick = onOpenResize
        )
        if (anyTransformModified) {
            EditorActionTile(
                icon = Icons.Outlined.RestartAlt,
                label = stringResource(R.string.editor_action_reset_short),
                onClick = onResetAll
            )
        }
    }
}

@Composable
private fun FilterDeck(
    thumbnail: androidx.compose.ui.graphics.ImageBitmap?,
    selectedFilter: EditorFilter,
    intensity: Float,
    onSelectFilter: (EditorFilter) -> Unit,
    onIntensityChange: (Float) -> Unit,
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(42.dp)
            .padding(horizontal = 12.dp),
        contentAlignment = Alignment.Center
    ) {
        if (selectedFilter == EditorFilter.ORIGINAL) {
            Text(
                text = stringResource(selectedFilter.labelRes),
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        } else {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text(
                    text = stringResource(R.string.editor_action_intensity_short),
                    style = MaterialTheme.typography.labelMedium,
                    fontWeight = FontWeight.Medium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Slider(
                    value = intensity,
                    onValueChange = onIntensityChange,
                    valueRange = 0f..1f,
                    modifier = Modifier.weight(1f)
                )
                Text(
                    text = "${(intensity * 100f).roundToInt()}%",
                    style = MaterialTheme.typography.labelMedium,
                    fontWeight = FontWeight.SemiBold,
                    color = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.width(38.dp),
                    textAlign = TextAlign.End
                )
            }
        }
    }

    val scrollState = rememberScrollState()
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .fadingHorizontalEdges(scrollState)
            .horizontalScroll(scrollState)
            .padding(horizontal = 12.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        EditorFilter.entries.forEach { filter ->
            val isSelected = filter == selectedFilter
            val composeColorFilter = remember(filter) {
                if (filter == EditorFilter.ORIGINAL) null
                else ColorFilter.colorMatrix(androidx.compose.ui.graphics.ColorMatrix(filter.baseMatrix()))
            }
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(4.dp),
                modifier = Modifier
                    .width(60.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .clickable { onSelectFilter(filter) }
                    .padding(vertical = 2.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(54.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .background(MaterialTheme.colorScheme.surfaceContainerHigh)
                        .then(
                            if (isSelected) Modifier.border(2.dp, MaterialTheme.colorScheme.primary, RoundedCornerShape(12.dp))
                            else Modifier.border(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.35f), RoundedCornerShape(12.dp))
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    if (thumbnail != null) {
                        Image(
                            bitmap = thumbnail,
                            contentDescription = stringResource(filter.labelRes),
                            contentScale = ContentScale.Crop,
                            colorFilter = composeColorFilter,
                            modifier = Modifier.fillMaxSize()
                        )
                    } else {
                        Icon(
                            Icons.Outlined.AutoAwesome,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.size(18.dp)
                        )
                    }
                }
                Text(
                    text = stringResource(filter.labelRes),
                    style = MaterialTheme.typography.labelSmall.copy(fontSize = 10.sp, lineHeight = 12.sp),
                    fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                    color = if (isSelected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }
    }
}

@Composable
private fun AdjustDeck(
    selected: AdjustKind,
    onSelect: (AdjustKind) -> Unit,
    adjustments: EditorAdjustments,
    onUpdateAdjustments: (EditorAdjustments) -> Unit,
    onResetAll: () -> Unit,
) {
    val activeValue = adjustValueOf(adjustments, selected)
    val updateActive: (Float) -> Unit = { v ->
        onUpdateAdjustments(withAdjustValue(adjustments, selected, v))
    }
    val displayInt = selected.displayNumber(activeValue)
    val formatted = if (!selected.isUnidirectional() && displayInt > 0) "+$displayInt" else "$displayInt"

    PrecisionDialSlider(
        label = adjustKindLabel(selected),
        value = activeValue,
        defaultValue = selected.defaultValue,
        valueRange = selected.valueRange,
        formattedValue = formatted,
        onValueChange = updateActive,
        onReset = { updateActive(selected.defaultValue) },
        extraActionLabel = if (adjustments.isModified) stringResource(R.string.editor_action_reset_all) else null,
        onExtraAction = if (adjustments.isModified) onResetAll else null
    )

    val scrollState = rememberScrollState()
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .fadingHorizontalEdges(scrollState)
            .horizontalScroll(scrollState)
            .padding(horizontal = 12.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        AdjustKind.entries.forEach { kind ->
            val v = adjustValueOf(adjustments, kind)
            val isModified = abs(v - kind.defaultValue) > 0.002f
            EditorActionTile(
                icon = adjustKindIcon(kind),
                label = adjustKindLabel(kind),
                selected = kind == selected,
                modified = isModified,
                onClick = { onSelect(kind) }
            )
        }
    }
}

private fun adjustValueOf(adj: EditorAdjustments, kind: AdjustKind): Float = when (kind) {
    AdjustKind.BRIGHTNESS -> adj.brightness
    AdjustKind.EXPOSURE -> adj.exposure
    AdjustKind.CONTRAST -> adj.contrast
    AdjustKind.SATURATION -> adj.saturation
    AdjustKind.WARMTH -> adj.warmth
    AdjustKind.TINT -> adj.tint
    AdjustKind.FADE -> adj.fade
    AdjustKind.VIGNETTE -> adj.vignette
}

private fun withAdjustValue(adj: EditorAdjustments, kind: AdjustKind, value: Float): EditorAdjustments = when (kind) {
    AdjustKind.BRIGHTNESS -> adj.copy(brightness = value)
    AdjustKind.EXPOSURE -> adj.copy(exposure = value)
    AdjustKind.CONTRAST -> adj.copy(contrast = value)
    AdjustKind.SATURATION -> adj.copy(saturation = value)
    AdjustKind.WARMTH -> adj.copy(warmth = value)
    AdjustKind.TINT -> adj.copy(tint = value)
    AdjustKind.FADE -> adj.copy(fade = value)
    AdjustKind.VIGNETTE -> adj.copy(vignette = value)
}

@Composable
private fun adjustKindLabel(kind: AdjustKind): String = when (kind) {
    AdjustKind.BRIGHTNESS -> stringResource(R.string.editor_brightness)
    AdjustKind.EXPOSURE -> stringResource(R.string.editor_exposure)
    AdjustKind.CONTRAST -> stringResource(R.string.editor_contrast)
    AdjustKind.SATURATION -> stringResource(R.string.editor_saturation)
    AdjustKind.WARMTH -> stringResource(R.string.editor_warmth)
    AdjustKind.TINT -> stringResource(R.string.editor_tint)
    AdjustKind.FADE -> stringResource(R.string.editor_fade)
    AdjustKind.VIGNETTE -> stringResource(R.string.editor_vignette)
}

private fun adjustKindIcon(kind: AdjustKind): ImageVector = when (kind) {
    AdjustKind.BRIGHTNESS -> Icons.Outlined.Brightness6
    AdjustKind.EXPOSURE -> Icons.Outlined.Exposure
    AdjustKind.CONTRAST -> Icons.Outlined.Contrast
    AdjustKind.SATURATION -> Icons.Outlined.ColorLens
    AdjustKind.WARMTH -> Icons.Outlined.WbSunny
    AdjustKind.TINT -> Icons.Outlined.Tonality
    AdjustKind.FADE -> Icons.Outlined.Opacity
    AdjustKind.VIGNETTE -> Icons.Outlined.Vignette
}

@Composable
private fun CompactColorSwatches(
    selectedColor: Int,
    active: Boolean,
    onSelect: (Int) -> Unit,
    modifier: Modifier = Modifier,
) {
    val scrollState = rememberScrollState()
    var showColorPicker by remember { mutableStateOf(false) }
    var pickerInitialColor by remember { mutableIntStateOf(selectedColor) }
    val imageColorPicker = LocalImageColorPicker.current
    val isCustomSelected = active && selectedColor !in EDITOR_SWATCH_COLORS
    val rainbowBrush = remember {
        Brush.sweepGradient(
            listOf(
                Color(0xFFFF0000),
                Color(0xFFFFFF00),
                Color(0xFF00FF00),
                Color(0xFF00FFFF),
                Color(0xFF0000FF),
                Color(0xFFFF00FF),
                Color(0xFFFF0000),
            )
        )
    }
    Row(
        modifier = modifier
            .fadingHorizontalEdges(scrollState, edgeWidth = 18.dp)
            .horizontalScroll(scrollState),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(28.dp)
                .clip(CircleShape)
                .background(if (isCustomSelected) Color(selectedColor) else MaterialTheme.colorScheme.surfaceContainerHigh)
                .border(
                    width = if (isCustomSelected) 2.5.dp else 2.dp,
                    brush = rainbowBrush,
                    shape = CircleShape
                )
                .clickable {
                    pickerInitialColor = selectedColor
                    showColorPicker = true
                },
            contentAlignment = Alignment.Center
        ) {
            val iconTint = if (isCustomSelected) {
                val lum = (0.299f * android.graphics.Color.red(selectedColor) +
                    0.587f * android.graphics.Color.green(selectedColor) +
                    0.114f * android.graphics.Color.blue(selectedColor)) / 255f
                if (lum > 0.6f) Color.Black else Color.White
            } else {
                MaterialTheme.colorScheme.onSurface
            }
            Icon(
                imageVector = if (isCustomSelected) Icons.Filled.Check else Icons.Outlined.ColorLens,
                contentDescription = stringResource(R.string.editor_color_picker_title),
                tint = iconTint,
                modifier = Modifier.size(15.dp)
            )
        }
        EDITOR_SWATCH_COLORS.forEach { c ->
            val picked = active && selectedColor == c
            Box(
                modifier = Modifier
                    .size(28.dp)
                    .clip(CircleShape)
                    .background(Color(c))
                    .then(
                        if (picked) Modifier.border(2.5.dp, MaterialTheme.colorScheme.primary, CircleShape)
                        else Modifier.border(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.6f), CircleShape)
                    )
                    .clickable { onSelect(c) },
                contentAlignment = Alignment.Center
            ) {
                if (picked) {
                    val checkColor = if (c == android.graphics.Color.WHITE || c == android.graphics.Color.parseColor("#FFEB3B")) {
                        Color.Black
                    } else {
                        Color.White
                    }
                    Icon(
                        Icons.Filled.Check,
                        contentDescription = null,
                        tint = checkColor,
                        modifier = Modifier.size(14.dp)
                    )
                }
            }
        }
    }
    if (showColorPicker) {
        EditorColorPickerDialog(
            initialColor = pickerInitialColor,
            onColorSelected = { color ->
                onSelect(color)
                showColorPicker = false
            },
            onPickFromImage = imageColorPicker?.let { launch ->
                { currentColor ->
                    showColorPicker = false
                    launch(
                        currentColor,
                        { picked -> onSelect(picked) },
                        { picked ->
                            pickerInitialColor = picked
                            showColorPicker = true
                        }
                    )
                }
            },
            onDismiss = { showColorPicker = false }
        )
    }
}

@Composable
private fun EditorColorPickerDialog(
    initialColor: Int,
    onColorSelected: (Int) -> Unit,
    onPickFromImage: ((Int) -> Unit)? = null,
    onDismiss: () -> Unit,
) {
    val initialHsv = remember(initialColor) {
        FloatArray(3).also { android.graphics.Color.colorToHSV(initialColor or -0x1000000, it) }
    }
    var hue by remember(initialColor) { mutableFloatStateOf(initialHsv[0].coerceIn(0f, 360f)) }
    var sat by remember(initialColor) { mutableFloatStateOf(initialHsv[1].coerceIn(0f, 1f)) }
    var value by remember(initialColor) { mutableFloatStateOf(initialHsv[2].coerceIn(0f, 1f)) }

    val currentColor = android.graphics.Color.HSVToColor(floatArrayOf(hue, sat, value))
    val red = android.graphics.Color.red(currentColor)
    val green = android.graphics.Color.green(currentColor)
    val blue = android.graphics.Color.blue(currentColor)
    var hexInput by remember(initialColor) {
        mutableStateOf(String.format("%02X%02X%02X", red, green, blue))
    }

    fun syncFromRgb(r: Int, g: Int, b: Int) {
        val hsv = FloatArray(3)
        android.graphics.Color.RGBToHSV(r.coerceIn(0, 255), g.coerceIn(0, 255), b.coerceIn(0, 255), hsv)
        hue = hsv[0]
        sat = hsv[1]
        value = hsv[2]
        hexInput = String.format("%02X%02X%02X", r.coerceIn(0, 255), g.coerceIn(0, 255), b.coerceIn(0, 255))
    }

    fun syncHexFromHsv() {
        val c = android.graphics.Color.HSVToColor(floatArrayOf(hue, sat, value))
        hexInput = String.format(
            "%02X%02X%02X",
            android.graphics.Color.red(c),
            android.graphics.Color.green(c),
            android.graphics.Color.blue(c)
        )
    }

    val hueColor = remember(hue) {
        Color(android.graphics.Color.HSVToColor(floatArrayOf(hue, 1f, 1f)))
    }
    val hueSpectrum = remember {
        listOf(
            Color(0xFFFF0000),
            Color(0xFFFFFF00),
            Color(0xFF00FF00),
            Color(0xFF00FFFF),
            Color(0xFF0000FF),
            Color(0xFFFF00FF),
            Color(0xFFFF0000),
        )
    }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(stringResource(R.string.editor_color_picker_title)) },
        text = {
            Column(
                modifier = Modifier.verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .height(44.dp)
                            .clip(RoundedCornerShape(10.dp))
                            .background(Color(currentColor))
                            .border(1.dp, MaterialTheme.colorScheme.outlineVariant, RoundedCornerShape(10.dp))
                    )
                    OutlinedTextField(
                        value = hexInput,
                        onValueChange = { raw ->
                            val filtered = raw.uppercase().filter { it in '0'..'9' || it in 'A'..'F' }.take(6)
                            hexInput = filtered
                            if (filtered.length == 6) {
                                runCatching {
                                    val parsed = android.graphics.Color.parseColor("#$filtered")
                                    syncFromRgb(
                                        android.graphics.Color.red(parsed),
                                        android.graphics.Color.green(parsed),
                                        android.graphics.Color.blue(parsed),
                                    )
                                }
                            }
                        },
                        label = { Text(stringResource(R.string.editor_color_picker_hex)) },
                        prefix = { Text("#") },
                        singleLine = true,
                        modifier = Modifier.width(124.dp),
                        shape = RoundedCornerShape(10.dp),
                    )
                }

                if (onPickFromImage != null) {
                    OutlinedButton(
                        onClick = { onPickFromImage(currentColor) },
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp),
                        contentPadding = PaddingValues(horizontal = 12.dp, vertical = 8.dp),
                    ) {
                        Icon(
                            imageVector = Icons.Outlined.Colorize,
                            contentDescription = null,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(Modifier.width(8.dp))
                        Text(
                            text = stringResource(R.string.editor_color_pick_from_image),
                            style = MaterialTheme.typography.labelLarge
                        )
                    }
                }

                // 2D Saturation / Value square
                Canvas(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(140.dp)
                        .clip(RoundedCornerShape(10.dp))
                        .border(1.dp, MaterialTheme.colorScheme.outlineVariant, RoundedCornerShape(10.dp))
                        .pointerInput(hue) {
                            detectTapGestures { offset ->
                                sat = (offset.x / size.width.coerceAtLeast(1)).coerceIn(0f, 1f)
                                value = 1f - (offset.y / size.height.coerceAtLeast(1)).coerceIn(0f, 1f)
                                syncHexFromHsv()
                            }
                        }
                        .pointerInput(hue) {
                            detectDragGestures { change, _ ->
                                change.consume()
                                sat = (change.position.x / size.width.coerceAtLeast(1)).coerceIn(0f, 1f)
                                value = 1f - (change.position.y / size.height.coerceAtLeast(1)).coerceIn(0f, 1f)
                                syncHexFromHsv()
                            }
                        }
                ) {
                    drawRect(brush = Brush.horizontalGradient(listOf(Color.White, hueColor)))
                    drawRect(brush = Brush.verticalGradient(listOf(Color.Transparent, Color.Black)))
                    val cx = sat * size.width
                    val cy = (1f - value) * size.height
                    drawCircle(color = Color.Black, radius = 9.dp.toPx(), center = Offset(cx, cy))
                    drawCircle(color = Color.White, radius = 7.dp.toPx(), center = Offset(cx, cy))
                    drawCircle(color = Color(currentColor), radius = 4.5.dp.toPx(), center = Offset(cx, cy))
                }

                // Hue spectrum bar
                Canvas(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(26.dp)
                        .clip(RoundedCornerShape(13.dp))
                        .border(1.dp, MaterialTheme.colorScheme.outlineVariant, RoundedCornerShape(13.dp))
                        .pointerInput(Unit) {
                            detectTapGestures { offset ->
                                hue = ((offset.x / size.width.coerceAtLeast(1)).coerceIn(0f, 1f)) * 360f
                                syncHexFromHsv()
                            }
                        }
                        .pointerInput(Unit) {
                            detectDragGestures { change, _ ->
                                change.consume()
                                hue = ((change.position.x / size.width.coerceAtLeast(1)).coerceIn(0f, 1f)) * 360f
                                syncHexFromHsv()
                            }
                        }
                ) {
                    drawRect(brush = Brush.horizontalGradient(hueSpectrum))
                    val hx = (hue / 360f).coerceIn(0f, 1f) * size.width
                    drawCircle(color = Color.Black, radius = 10.dp.toPx(), center = Offset(hx, size.height / 2f))
                    drawCircle(color = Color.White, radius = 8.dp.toPx(), center = Offset(hx, size.height / 2f))
                    drawCircle(color = hueColor, radius = 5.5.dp.toPx(), center = Offset(hx, size.height / 2f))
                }

                // RGB sliders
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text("R", style = MaterialTheme.typography.labelMedium, fontWeight = FontWeight.Bold, color = Color(0xFFF44336), modifier = Modifier.width(16.dp))
                    Slider(
                        value = red.toFloat(),
                        onValueChange = { syncFromRgb(it.roundToInt(), green, blue) },
                        valueRange = 0f..255f,
                        modifier = Modifier.weight(1f)
                    )
                    Text("$red", style = MaterialTheme.typography.labelMedium, modifier = Modifier.width(30.dp), textAlign = TextAlign.End)
                }
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text("G", style = MaterialTheme.typography.labelMedium, fontWeight = FontWeight.Bold, color = Color(0xFF4CAF50), modifier = Modifier.width(16.dp))
                    Slider(
                        value = green.toFloat(),
                        onValueChange = { syncFromRgb(red, it.roundToInt(), blue) },
                        valueRange = 0f..255f,
                        modifier = Modifier.weight(1f)
                    )
                    Text("$green", style = MaterialTheme.typography.labelMedium, modifier = Modifier.width(30.dp), textAlign = TextAlign.End)
                }
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text("B", style = MaterialTheme.typography.labelMedium, fontWeight = FontWeight.Bold, color = Color(0xFF2196F3), modifier = Modifier.width(16.dp))
                    Slider(
                        value = blue.toFloat(),
                        onValueChange = { syncFromRgb(red, green, it.roundToInt()) },
                        valueRange = 0f..255f,
                        modifier = Modifier.weight(1f)
                    )
                    Text("$blue", style = MaterialTheme.typography.labelMedium, modifier = Modifier.width(30.dp), textAlign = TextAlign.End)
                }
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text(stringResource(R.string.action_cancel))
            }
        },
        confirmButton = {
            Button(onClick = { onColorSelected(currentColor) }) {
                Text(stringResource(R.string.editor_color_picker_apply))
            }
        }
    )
}

@Composable
private fun MarkupDeck(
    subMode: MarkupSubMode,
    onSubModeChange: (MarkupSubMode) -> Unit,
    brushSize: Float,
    brushColor: Int,
    erasing: Boolean,
    onBrushSize: (Float) -> Unit,
    onColor: (Int) -> Unit,
    onErase: (Boolean) -> Unit,
    onClearStrokes: () -> Unit,
    shapeType: ShapeType,
    onShapeTypeChange: (ShapeType) -> Unit,
    shapeFilled: Boolean,
    onShapeFilledChange: (Boolean) -> Unit,
    shapeStrokeSize: Float,
    onShapeStrokeSizeChange: (Float) -> Unit,
    selectedOverlay: TextOverlay?,
    textColor: Int,
    textBgStyle: Int,
    textSizeRatio: Float,
    textFontLabel: String,
    textBold: Boolean,
    textItalic: Boolean,
    textUnderline: Boolean,
    hasTextEffects: Boolean,
    onOpenTextInput: () -> Unit,
    onOpenFontPicker: () -> Unit,
    onToggleTextBold: () -> Unit,
    onToggleTextItalic: () -> Unit,
    onToggleTextUnderline: () -> Unit,
    onOpenTextEffects: () -> Unit,
    onTextColorChange: (Int) -> Unit,
    onCycleTextBgStyle: () -> Unit,
    onTextSizeChange: (Float) -> Unit,
    onResetTextRotation: () -> Unit,
    onDeleteText: () -> Unit,
    onDeselectText: () -> Unit,
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .height(82.dp)
            .padding(horizontal = 12.dp),
        verticalArrangement = Arrangement.SpaceEvenly
    ) {
        when (subMode) {
            MarkupSubMode.BRUSH -> {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        text = stringResource(R.string.editor_action_size_short),
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Slider(
                        value = brushSize,
                        onValueChange = onBrushSize,
                        valueRange = 0.005f..0.12f,
                        modifier = Modifier.weight(1f)
                    )
                    Text(
                        text = "${(brushSize * 1000).roundToInt()}",
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.SemiBold,
                        color = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.width(30.dp),
                        textAlign = TextAlign.End
                    )
                }
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    CompactColorSwatches(
                        selectedColor = brushColor,
                        active = !erasing,
                        onSelect = onColor,
                        modifier = Modifier.weight(1f)
                    )
                    CompactPillButton(
                        icon = Icons.Outlined.CleaningServices,
                        label = stringResource(R.string.editor_action_eraser_short),
                        selected = erasing,
                        onClick = { onErase(!erasing) }
                    )
                    CompactPillButton(
                        icon = Icons.Outlined.DeleteSweep,
                        label = stringResource(R.string.editor_action_clear_short),
                        onClick = onClearStrokes
                    )
                }
            }
            MarkupSubMode.SHAPES -> {
                val shapesScroll = rememberScrollState()
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .fadingHorizontalEdges(shapesScroll, edgeWidth = 18.dp)
                        .horizontalScroll(shapesScroll),
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    CompactPillButton(
                        icon = Icons.Outlined.CropSquare,
                        label = stringResource(R.string.editor_shape_rect),
                        selected = shapeType == ShapeType.RECTANGLE,
                        onClick = { onShapeTypeChange(ShapeType.RECTANGLE) }
                    )
                    CompactPillButton(
                        icon = Icons.Outlined.Circle,
                        label = stringResource(R.string.editor_shape_oval),
                        selected = shapeType == ShapeType.OVAL,
                        onClick = { onShapeTypeChange(ShapeType.OVAL) }
                    )
                    CompactPillButton(
                        icon = Icons.AutoMirrored.Outlined.ArrowForward,
                        label = stringResource(R.string.editor_shape_arrow),
                        selected = shapeType == ShapeType.ARROW,
                        onClick = { onShapeTypeChange(ShapeType.ARROW) }
                    )
                    CompactPillButton(
                        icon = Icons.Outlined.HorizontalRule,
                        label = stringResource(R.string.editor_shape_line),
                        selected = shapeType == ShapeType.LINE,
                        onClick = { onShapeTypeChange(ShapeType.LINE) }
                    )
                    if (shapeType == ShapeType.RECTANGLE || shapeType == ShapeType.OVAL) {
                        CompactPillButton(
                            icon = null,
                            label = if (shapeFilled) stringResource(R.string.editor_shape_fill) else stringResource(R.string.editor_shape_outline),
                            selected = shapeFilled,
                            onClick = { onShapeFilledChange(!shapeFilled) }
                        )
                    }
                    CompactPillButton(
                        icon = Icons.Outlined.CleaningServices,
                        label = stringResource(R.string.editor_action_eraser_short),
                        selected = erasing,
                        onClick = { onErase(!erasing) }
                    )
                    CompactPillButton(
                        icon = Icons.Outlined.DeleteSweep,
                        label = stringResource(R.string.editor_action_clear_short),
                        onClick = onClearStrokes
                    )
                }
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    if (!shapeFilled || shapeType == ShapeType.ARROW || shapeType == ShapeType.LINE) {
                        Text(
                            text = stringResource(R.string.editor_action_size_short),
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Slider(
                            value = shapeStrokeSize,
                            onValueChange = onShapeStrokeSizeChange,
                            valueRange = 0.005f..0.045f,
                            modifier = Modifier.weight(0.45f)
                        )
                    }
                    CompactColorSwatches(
                        selectedColor = brushColor,
                        active = !erasing,
                        onSelect = onColor,
                        modifier = Modifier.weight(0.55f)
                    )
                }
            }
            MarkupSubMode.TEXT -> {
                val actionsScroll = rememberScrollState()
                val bgLabel = when (textBgStyle) {
                    0 -> stringResource(R.string.editor_text_bg_none)
                    1 -> stringResource(R.string.editor_text_bg_light)
                    else -> stringResource(R.string.editor_text_bg_dark)
                }
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .fadingHorizontalEdges(actionsScroll, edgeWidth = 18.dp)
                        .horizontalScroll(actionsScroll),
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    CompactPillButton(
                        icon = Icons.Outlined.Edit,
                        label = if (selectedOverlay != null) stringResource(R.string.editor_text_edit) else stringResource(R.string.editor_add_text),
                        selected = true,
                        onClick = onOpenTextInput
                    )
                    CompactPillButton(
                        icon = Icons.Outlined.TextFields,
                        label = "${stringResource(R.string.editor_text_font)}: $textFontLabel",
                        onClick = onOpenFontPicker
                    )
                    CompactPillButton(
                        icon = null,
                        label = stringResource(R.string.editor_text_bold_short),
                        selected = textBold,
                        onClick = onToggleTextBold
                    )
                    CompactPillButton(
                        icon = null,
                        label = stringResource(R.string.editor_text_italic_short),
                        selected = textItalic,
                        onClick = onToggleTextItalic
                    )
                    CompactPillButton(
                        icon = null,
                        label = stringResource(R.string.editor_text_underline_short),
                        selected = textUnderline,
                        onClick = onToggleTextUnderline
                    )
                    CompactPillButton(
                        icon = Icons.Outlined.AutoAwesome,
                        label = stringResource(R.string.editor_text_effects),
                        selected = hasTextEffects,
                        onClick = onOpenTextEffects
                    )
                    CompactPillButton(
                        icon = null,
                        label = "${stringResource(R.string.editor_text_style_short)}: $bgLabel",
                        onClick = onCycleTextBgStyle
                    )
                    if (selectedOverlay != null) {
                        if (abs(selectedOverlay.rotationDeg) > 0.5f) {
                            CompactPillButton(
                                icon = Icons.Outlined.RestartAlt,
                                label = "${selectedOverlay.rotationDeg.roundToInt()}°",
                                onClick = onResetTextRotation
                            )
                        }
                        CompactPillButton(
                            icon = Icons.Outlined.TextFields,
                            label = stringResource(R.string.editor_text_new),
                            onClick = {
                                onDeselectText()
                                onOpenTextInput()
                            }
                        )
                        CompactPillButton(
                            icon = Icons.Outlined.Delete,
                            label = stringResource(R.string.action_delete),
                            destructive = true,
                            onClick = onDeleteText
                        )
                    }
                }
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        text = stringResource(R.string.editor_action_size_short),
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Slider(
                        value = textSizeRatio,
                        onValueChange = onTextSizeChange,
                        valueRange = 0.02f..0.24f,
                        modifier = Modifier.weight(0.45f)
                    )
                    CompactColorSwatches(
                        selectedColor = textColor,
                        active = true,
                        onSelect = onTextColorChange,
                        modifier = Modifier.weight(0.55f)
                    )
                }
            }
        }
    }

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 12.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        CompactPillButton(
            icon = Icons.Outlined.Brush,
            label = stringResource(R.string.editor_mode_draw),
            selected = subMode == MarkupSubMode.BRUSH,
            onClick = { onSubModeChange(MarkupSubMode.BRUSH) },
            modifier = Modifier.weight(1f)
        )
        CompactPillButton(
            icon = Icons.Outlined.Category,
            label = stringResource(R.string.editor_mode_shape),
            selected = subMode == MarkupSubMode.SHAPES,
            onClick = { onSubModeChange(MarkupSubMode.SHAPES) },
            modifier = Modifier.weight(1f)
        )
        CompactPillButton(
            icon = Icons.Outlined.TextFields,
            label = stringResource(R.string.editor_mode_text),
            selected = subMode == MarkupSubMode.TEXT,
            onClick = { onSubModeChange(MarkupSubMode.TEXT) },
            modifier = Modifier.weight(1f)
        )
    }
}

@Composable
private fun PrivacyDeck(
    subMode: PrivacySubMode,
    onSubModeChange: (PrivacySubMode) -> Unit,
    size: Float,
    strength: Float,
    erasing: Boolean,
    onSize: (Float) -> Unit,
    onStrength: (Float) -> Unit,
    onErase: (Boolean) -> Unit,
    onClear: () -> Unit,
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .height(82.dp)
            .padding(horizontal = 12.dp),
        verticalArrangement = Arrangement.SpaceEvenly
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(
                text = stringResource(R.string.editor_action_size_short),
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.width(58.dp)
            )
            Slider(
                value = size,
                onValueChange = onSize,
                valueRange = 0.015f..0.25f,
                modifier = Modifier.weight(1f)
            )
            Text(
                text = "${(size * 100).roundToInt()}%",
                style = MaterialTheme.typography.labelSmall,
                fontWeight = FontWeight.SemiBold,
                color = MaterialTheme.colorScheme.primary,
                modifier = Modifier.width(34.dp),
                textAlign = TextAlign.End
            )
        }
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(
                text = stringResource(R.string.editor_action_strength_short),
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.width(58.dp)
            )
            Slider(
                value = strength,
                onValueChange = onStrength,
                valueRange = 4f..48f,
                modifier = Modifier.weight(1f)
            )
            Text(
                text = "${strength.roundToInt()}",
                style = MaterialTheme.typography.labelSmall,
                fontWeight = FontWeight.SemiBold,
                color = MaterialTheme.colorScheme.primary,
                modifier = Modifier.width(34.dp),
                textAlign = TextAlign.End
            )
        }
    }

    val scrollState = rememberScrollState()
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .fadingHorizontalEdges(scrollState)
            .horizontalScroll(scrollState)
            .padding(horizontal = 12.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        CompactPillButton(
            icon = Icons.Outlined.BlurOn,
            label = stringResource(R.string.editor_mode_blur),
            selected = !erasing && subMode == PrivacySubMode.BLUR,
            onClick = { onSubModeChange(PrivacySubMode.BLUR) }
        )
        CompactPillButton(
            icon = Icons.Outlined.GridOn,
            label = stringResource(R.string.editor_mode_pixelate),
            selected = !erasing && subMode == PrivacySubMode.PIXELATE,
            onClick = { onSubModeChange(PrivacySubMode.PIXELATE) }
        )
        CompactPillButton(
            icon = Icons.Outlined.CleaningServices,
            label = stringResource(R.string.editor_action_eraser_short),
            selected = erasing,
            onClick = { onErase(!erasing) }
        )
        CompactPillButton(
            icon = Icons.Outlined.DeleteSweep,
            label = stringResource(R.string.editor_action_clear_short),
            onClick = onClear
        )
    }
}

@Composable
private fun CompactPillButton(
    icon: ImageVector?,
    label: String,
    selected: Boolean = false,
    destructive: Boolean = false,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val bg = when {
        selected -> MaterialTheme.colorScheme.primaryContainer
        else -> MaterialTheme.colorScheme.surfaceContainerHigh
    }
    val fg = when {
        destructive -> MaterialTheme.colorScheme.error
        selected -> MaterialTheme.colorScheme.onPrimaryContainer
        else -> MaterialTheme.colorScheme.onSurface
    }
    Surface(
        onClick = onClick,
        shape = RoundedCornerShape(12.dp),
        color = bg,
        contentColor = fg,
        border = if (selected) BorderStroke(1.dp, MaterialTheme.colorScheme.primary) else null,
        modifier = modifier.height(34.dp)
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 10.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(5.dp, Alignment.CenterHorizontally)
        ) {
            if (icon != null) {
                Icon(icon, contentDescription = null, modifier = Modifier.size(16.dp))
            }
            Text(
                text = label,
                style = MaterialTheme.typography.labelMedium,
                fontWeight = if (selected) FontWeight.SemiBold else FontWeight.Medium,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}

@Composable
private fun TextOverlayInputDialog(
    initialText: String,
    isEditing: Boolean,
    onDismiss: () -> Unit,
    onConfirm: (String) -> Unit,
) {
    var value by remember(initialText) { mutableStateOf(initialText) }
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(stringResource(R.string.editor_text_dialog_title)) },
        text = {
            OutlinedTextField(
                value = value,
                onValueChange = { value = it },
                placeholder = { Text(stringResource(R.string.editor_text_hint)) },
                singleLine = true,
                trailingIcon = if (value.isNotEmpty()) {
                    {
                        IconButton(onClick = { value = "" }) {
                            Icon(
                                Icons.Outlined.Close,
                                contentDescription = stringResource(R.string.editor_clear_text)
                            )
                        }
                    }
                } else null,
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier.fillMaxWidth()
            )
        },
        confirmButton = {
            Button(
                onClick = { onConfirm(value) },
                enabled = value.isNotBlank()
            ) {
                Text(
                    if (isEditing) stringResource(R.string.editor_update_text)
                    else stringResource(R.string.editor_add_text)
                )
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text(stringResource(R.string.action_cancel))
            }
        }
    )
}

@Composable
private fun TextFontPickerDialog(
    context: Context,
    fonts: List<EditorFontOption>,
    selectedFontKey: String,
    onSelect: (String) -> Unit,
    onImportClick: () -> Unit,
    onDeleteCustomFont: (String) -> Unit,
    onDismiss: () -> Unit,
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(stringResource(R.string.editor_text_font_dialog_title)) },
        text = {
            Column(
                modifier = Modifier.verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                fonts.forEach { font ->
                    val isSelected = font.key == selectedFontKey
                    val previewFamily = remember(font.key) {
                        FontFamily(resolveEditorTypeface(context, font.key, bold = false, italic = false))
                    }
                    Surface(
                        selected = isSelected,
                        onClick = { onSelect(font.key) },
                        shape = RoundedCornerShape(12.dp),
                        color = if (isSelected) MaterialTheme.colorScheme.primaryContainer else Color.Transparent,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 10.dp, vertical = 8.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            RadioButton(
                                selected = isSelected,
                                onClick = { onSelect(font.key) }
                            )
                            Text(
                                text = font.label,
                                fontFamily = previewFamily,
                                style = MaterialTheme.typography.titleMedium,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis,
                                color = if (isSelected) MaterialTheme.colorScheme.onPrimaryContainer else MaterialTheme.colorScheme.onSurface,
                                modifier = Modifier.weight(1f)
                            )
                            if (font.isCustom) {
                                IconButton(
                                    onClick = { onDeleteCustomFont(font.key) },
                                    modifier = Modifier.size(32.dp)
                                ) {
                                    Icon(
                                        Icons.Outlined.Delete,
                                        contentDescription = stringResource(R.string.action_delete),
                                        tint = MaterialTheme.colorScheme.error,
                                        modifier = Modifier.size(18.dp)
                                    )
                                }
                            }
                        }
                    }
                }
                HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.4f))
                Button(
                    onClick = onImportClick,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Icon(
                        Icons.Outlined.TextFields,
                        contentDescription = null,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(Modifier.width(8.dp))
                    Text(stringResource(R.string.editor_text_font_import))
                }
            }
        },
        confirmButton = {
            TextButton(onClick = onDismiss) {
                Text(stringResource(R.string.action_cancel))
            }
        }
    )
}

@Composable
private fun CompactEffectSliderRow(
    label: String,
    value: Float,
    valueRange: ClosedFloatingPointRange<Float>,
    formattedValue: String,
    onValueChange: (Float) -> Unit,
    labelWidth: Dp = 54.dp,
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(30.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(6.dp)
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
            modifier = Modifier.width(labelWidth)
        )
        Slider(
            value = value.coerceIn(valueRange.start, valueRange.endInclusive),
            onValueChange = onValueChange,
            valueRange = valueRange,
            modifier = Modifier.weight(1f)
        )
        Text(
            text = formattedValue,
            style = MaterialTheme.typography.labelSmall,
            fontWeight = FontWeight.SemiBold,
            color = MaterialTheme.colorScheme.primary,
            modifier = Modifier.width(38.dp),
            textAlign = TextAlign.End
        )
    }
}

@Composable
private fun TextEffectsInlinePanel(
    isLandscape: Boolean,
    activeTab: Int,
    onTabChange: (Int) -> Unit,
    textColor: Int,
    opacity: Float,
    outlineWidth: Float,
    outlineColor: Int,
    shadowRadius: Float,
    shadowOffsetX: Float,
    shadowOffsetY: Float,
    shadowOpacity: Float,
    shadowColor: Int,
    gradientEnabled: Boolean,
    gradientEndColor: Int,
    gradientDirection: Int,
    onOpacityChange: (Float) -> Unit,
    onOutlineWidthChange: (Float) -> Unit,
    onOutlineColorChange: (Int) -> Unit,
    onShadowRadiusChange: (Float) -> Unit,
    onShadowOffsetXChange: (Float) -> Unit,
    onShadowOffsetYChange: (Float) -> Unit,
    onShadowOpacityChange: (Float) -> Unit,
    onShadowColorChange: (Int) -> Unit,
    onGradientEnabledChange: (Boolean) -> Unit,
    onGradientStartColorChange: (Int) -> Unit,
    onGradientEndColorChange: (Int) -> Unit,
    onGradientDirectionChange: (Int) -> Unit,
    onReset: () -> Unit,
    onDone: () -> Unit,
) {
    val offStr = stringResource(R.string.editor_text_outline_off)
    val opacityPct = (opacity.coerceIn(0f, 1f) * 100f).roundToInt()
    val outlinePct = (outlineWidth / 0.28f * 100f).roundToInt().coerceIn(0, 100)
    val shadowBlurPct = (shadowRadius / 0.35f * 100f).roundToInt().coerceIn(0, 100)
    val shadowDxPct = (shadowOffsetX / 0.40f * 100f).roundToInt().coerceIn(-100, 100)
    val shadowDyPct = (shadowOffsetY / 0.40f * 100f).roundToInt().coerceIn(-100, 100)
    val shadowOpacityPct = (shadowOpacity.coerceIn(0f, 1f) * 100f).roundToInt()
    val shadowActive = shadowOpacity > 0.005f &&
        (shadowRadius > 0.005f || abs(shadowOffsetX) > 0.005f || abs(shadowOffsetY) > 0.005f)
    val outlineActive = outlineWidth > 0.005f
    val opacityModified = opacity < 0.995f

    val tabs = listOf(
        Pair(stringResource(R.string.editor_text_opacity), opacityModified),
        Pair(stringResource(R.string.editor_text_outline_thickness), outlineActive),
        Pair(stringResource(R.string.editor_text_shadow), shadowActive),
        Pair(stringResource(R.string.editor_text_gradient), gradientEnabled),
    )

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .then(if (isLandscape) Modifier.fillMaxHeight() else Modifier)
            .padding(horizontal = 10.dp, vertical = 6.dp),
        verticalArrangement = Arrangement.spacedBy(6.dp)
    ) {
        // Header row: horizontal category tabs + Reset + Done
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            val tabScroll = rememberScrollState()
            Row(
                modifier = Modifier
                    .weight(1f)
                    .fadingHorizontalEdges(tabScroll, edgeWidth = 14.dp)
                    .horizontalScroll(tabScroll),
                horizontalArrangement = Arrangement.spacedBy(6.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                tabs.forEachIndexed { index, (label, isActive) ->
                    val selected = activeTab == index
                    Surface(
                        onClick = { onTabChange(index) },
                        shape = RoundedCornerShape(16.dp),
                        color = if (selected) MaterialTheme.colorScheme.primaryContainer
                        else MaterialTheme.colorScheme.surfaceContainerHigh,
                        contentColor = if (selected) MaterialTheme.colorScheme.onPrimaryContainer
                        else MaterialTheme.colorScheme.onSurfaceVariant,
                        border = if (selected) BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.7f)) else null
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            if (isActive) {
                                Box(
                                    modifier = Modifier
                                        .size(6.dp)
                                        .clip(CircleShape)
                                        .background(MaterialTheme.colorScheme.primary)
                                )
                            }
                            Text(
                                text = label,
                                style = MaterialTheme.typography.labelMedium,
                                fontWeight = if (selected) FontWeight.SemiBold else FontWeight.Medium,
                                maxLines = 1
                            )
                        }
                    }
                }
            }
            IconButton(
                onClick = onReset,
                modifier = Modifier.size(32.dp)
            ) {
                Icon(
                    imageVector = Icons.Outlined.RestartAlt,
                    contentDescription = stringResource(R.string.editor_text_effects_reset),
                    modifier = Modifier.size(18.dp)
                )
            }
            Button(
                onClick = onDone,
                shape = RoundedCornerShape(16.dp),
                contentPadding = PaddingValues(horizontal = 12.dp, vertical = 0.dp),
                modifier = Modifier.height(32.dp)
            ) {
                Icon(
                    imageVector = Icons.Filled.Check,
                    contentDescription = null,
                    modifier = Modifier.size(16.dp)
                )
                Spacer(Modifier.width(4.dp))
                Text(
                    text = stringResource(R.string.editor_text_effects_done),
                    style = MaterialTheme.typography.labelMedium,
                    maxLines = 1
                )
            }
        }

        HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.3f))

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .then(
                    if (isLandscape) Modifier.weight(1f)
                    else Modifier.heightIn(max = 200.dp)
                )
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            when (activeTab) {
                0 -> {
                    CompactEffectSliderRow(
                        label = stringResource(R.string.editor_text_opacity),
                        value = opacity,
                        valueRange = 0f..1f,
                        formattedValue = "$opacityPct%",
                        onValueChange = onOpacityChange,
                        labelWidth = 60.dp,
                    )
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        listOf(25, 50, 75, 100).forEach { preset ->
                            FilterChip(
                                modifier = Modifier.weight(1f),
                                selected = opacityPct == preset,
                                onClick = { onOpacityChange(preset / 100f) },
                                label = {
                                    Text(
                                        text = "$preset%",
                                        modifier = Modifier.fillMaxWidth(),
                                        textAlign = TextAlign.Center,
                                        maxLines = 1
                                    )
                                }
                            )
                        }
                    }
                }
                1 -> {
                    CompactEffectSliderRow(
                        label = stringResource(R.string.editor_text_outline_thickness),
                        value = outlineWidth,
                        valueRange = 0f..0.28f,
                        formattedValue = if (!outlineActive) offStr else "$outlinePct%",
                        onValueChange = onOutlineWidthChange,
                        labelWidth = 60.dp,
                    )
                    CompactColorSwatches(
                        selectedColor = outlineColor,
                        active = outlineActive,
                        onSelect = { c ->
                            onOutlineColorChange(c)
                            if (!outlineActive) onOutlineWidthChange(0.09f)
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = 2.dp)
                    )
                }
                2 -> {
                    CompactEffectSliderRow(
                        label = stringResource(R.string.editor_text_shadow_blur),
                        value = shadowRadius,
                        valueRange = 0f..0.35f,
                        formattedValue = "$shadowBlurPct%",
                        onValueChange = onShadowRadiusChange,
                        labelWidth = 48.dp,
                    )
                    CompactEffectSliderRow(
                        label = stringResource(R.string.editor_text_shadow_x_short),
                        value = shadowOffsetX,
                        valueRange = -0.40f..0.40f,
                        formattedValue = if (shadowDxPct > 0) "+$shadowDxPct" else "$shadowDxPct",
                        onValueChange = onShadowOffsetXChange,
                        labelWidth = 48.dp,
                    )
                    CompactEffectSliderRow(
                        label = stringResource(R.string.editor_text_shadow_y_short),
                        value = shadowOffsetY,
                        valueRange = -0.40f..0.40f,
                        formattedValue = if (shadowDyPct > 0) "+$shadowDyPct" else "$shadowDyPct",
                        onValueChange = onShadowOffsetYChange,
                        labelWidth = 48.dp,
                    )
                    CompactEffectSliderRow(
                        label = stringResource(R.string.editor_text_opacity),
                        value = shadowOpacity,
                        valueRange = 0f..1f,
                        formattedValue = "$shadowOpacityPct%",
                        onValueChange = onShadowOpacityChange,
                        labelWidth = 48.dp,
                    )
                    CompactColorSwatches(
                        selectedColor = shadowColor,
                        active = shadowActive,
                        onSelect = { c ->
                            onShadowColorChange(c)
                            if (!shadowActive) {
                                onShadowRadiusChange(0.08f)
                                onShadowOffsetXChange(0.04f)
                                onShadowOffsetYChange(0.04f)
                                if (shadowOpacity <= 0.005f) onShadowOpacityChange(0.8f)
                            }
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = 2.dp)
                    )
                }
                else -> {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = stringResource(R.string.editor_text_gradient),
                            style = MaterialTheme.typography.labelLarge,
                            fontWeight = FontWeight.SemiBold,
                        )
                        Switch(
                            checked = gradientEnabled,
                            onCheckedChange = onGradientEnabledChange,
                            modifier = Modifier.padding(end = 4.dp)
                        )
                        Spacer(Modifier.weight(1f))
                        if (gradientEnabled) {
                            listOf("H", "V", "D").forEachIndexed { index, shortLabel ->
                                FilterChip(
                                    selected = gradientDirection == index,
                                    onClick = { onGradientDirectionChange(index) },
                                    label = { Text(shortLabel, maxLines = 1) }
                                )
                            }
                        }
                    }
                    if (gradientEnabled) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Text(
                                text = stringResource(R.string.editor_text_gradient_start),
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier.width(64.dp),
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                            CompactColorSwatches(
                                selectedColor = textColor,
                                active = true,
                                onSelect = onGradientStartColorChange,
                                modifier = Modifier.weight(1f)
                            )
                        }
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Text(
                                text = stringResource(R.string.editor_text_gradient_end),
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier.width(64.dp),
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                            CompactColorSwatches(
                                selectedColor = gradientEndColor,
                                active = true,
                                onSelect = onGradientEndColorChange,
                                modifier = Modifier.weight(1f)
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun CanvasEyedropperOverlay(
    session: EyedropperSession,
    onSample: (Int, Offset) -> Unit,
    modifier: Modifier = Modifier,
) {
    val imgBitmap = remember(session.snapshot) { session.snapshot.asImageBitmap() }
    val latestColor by androidx.compose.runtime.rememberUpdatedState(session.currentColor)

    Canvas(
        modifier = modifier
            .pointerInput(session.snapshot) {
                fun sampleAt(offset: Offset) {
                    val w = size.width.coerceAtLeast(1)
                    val h = size.height.coerceAtLeast(1)
                    val bmp = session.snapshot
                    val bx = (offset.x / w * bmp.width).toInt().coerceIn(0, bmp.width - 1)
                    val by = (offset.y / h * bmp.height).toInt().coerceIn(0, bmp.height - 1)
                    val px = bmp.getPixel(bx, by)
                    val nextColor = if (android.graphics.Color.alpha(px) > 10) {
                        px or -0x1000000
                    } else {
                        latestColor
                    }
                    onSample(nextColor, Offset(offset.x.coerceIn(0f, w.toFloat()), offset.y.coerceIn(0f, h.toFloat())))
                }
                detectTapGestures { offset -> sampleAt(offset) }
            }
            .pointerInput(session.snapshot) {
                fun sampleAt(offset: Offset) {
                    val w = size.width.coerceAtLeast(1)
                    val h = size.height.coerceAtLeast(1)
                    val bmp = session.snapshot
                    val bx = (offset.x / w * bmp.width).toInt().coerceIn(0, bmp.width - 1)
                    val by = (offset.y / h * bmp.height).toInt().coerceIn(0, bmp.height - 1)
                    val px = bmp.getPixel(bx, by)
                    val nextColor = if (android.graphics.Color.alpha(px) > 10) {
                        px or -0x1000000
                    } else {
                        latestColor
                    }
                    onSample(nextColor, Offset(offset.x.coerceIn(0f, w.toFloat()), offset.y.coerceIn(0f, h.toFloat())))
                }
                detectDragGestures(
                    onDragStart = { offset -> sampleAt(offset) },
                    onDrag = { change, _ ->
                        change.consume()
                        sampleAt(change.position)
                    }
                )
            }
    ) {
        val touch = session.touchPos ?: return@Canvas
        val bmp = session.snapshot
        val bx = (touch.x / size.width.coerceAtLeast(1f) * bmp.width).toInt().coerceIn(0, bmp.width - 1)
        val by = (touch.y / size.height.coerceAtLeast(1f) * bmp.height).toInt().coerceIn(0, bmp.height - 1)

        // Precision crosshair at touch position
        drawCircle(color = Color.Black, radius = 12.dp.toPx(), center = touch, style = Stroke(width = 3.dp.toPx()))
        drawCircle(color = Color.White, radius = 12.dp.toPx(), center = touch, style = Stroke(width = 1.5.dp.toPx()))

        // Floating magnified loupe (104.dp diameter)
        val loupeDiameterPx = 104.dp.toPx()
        val loupeRadius = loupeDiameterPx / 2f
        val verticalOffset = 96.dp.toPx()
        val loupeCenterY = if (touch.y < 140.dp.toPx()) {
            (touch.y + verticalOffset).coerceAtMost(size.height - loupeRadius - 8.dp.toPx())
        } else {
            (touch.y - verticalOffset).coerceAtLeast(loupeRadius + 8.dp.toPx())
        }
        val loupeCenterX = touch.x.coerceIn(loupeRadius + 8.dp.toPx(), (size.width - loupeRadius - 8.dp.toPx()).coerceAtLeast(loupeRadius + 8.dp.toPx()))
        val loupeCenter = Offset(loupeCenterX, loupeCenterY)

        // Sample 27x27 pixel patch centered around (bx, by)
        val patchSize = 27
        val halfPatch = patchSize / 2
        val srcLeft = (bx - halfPatch).coerceIn(0, (bmp.width - patchSize).coerceAtLeast(0))
        val srcTop = (by - halfPatch).coerceIn(0, (bmp.height - patchSize).coerceAtLeast(0))
        val srcW = patchSize.coerceAtMost(bmp.width - srcLeft).coerceAtLeast(1)
        val srcH = patchSize.coerceAtMost(bmp.height - srcTop).coerceAtLeast(1)

        val clipCircle = Path().apply {
            addOval(
                androidx.compose.ui.geometry.Rect(
                    loupeCenter.x - loupeRadius,
                    loupeCenter.y - loupeRadius,
                    loupeCenter.x + loupeRadius,
                    loupeCenter.y + loupeRadius
                )
            )
        }
        // Background fill for transparent margins inside loupe
        drawCircle(color = Color(0xFF1F1F1F), radius = loupeRadius, center = loupeCenter)
        clipPath(clipCircle) {
            drawImage(
                image = imgBitmap,
                srcOffset = IntOffset(srcLeft, srcTop),
                srcSize = IntSize(srcW, srcH),
                dstOffset = IntOffset((loupeCenter.x - loupeRadius).roundToInt(), (loupeCenter.y - loupeRadius).roundToInt()),
                dstSize = IntSize(loupeDiameterPx.roundToInt(), loupeDiameterPx.roundToInt()),
                filterQuality = FilterQuality.None,
            )
            val pixelStepX = loupeDiameterPx / srcW.toFloat()
            val pixelStepY = loupeDiameterPx / srcH.toFloat()
            val targetPxLeft = loupeCenter.x - loupeRadius + (bx - srcLeft) * pixelStepX
            val targetPxTop = loupeCenter.y - loupeRadius + (by - srcTop) * pixelStepY
            drawRect(
                color = Color.Black,
                topLeft = Offset(targetPxLeft, targetPxTop),
                size = Size(pixelStepX, pixelStepY),
                style = Stroke(width = 2.5.dp.toPx())
            )
            drawRect(
                color = Color.White,
                topLeft = Offset(targetPxLeft, targetPxTop),
                size = Size(pixelStepX, pixelStepY),
                style = Stroke(width = 1.2.dp.toPx())
            )
        }

        // Crisp outer sampled color ring with borders
        drawCircle(
            color = Color.Black,
            radius = loupeRadius + 3.dp.toPx(),
            center = loupeCenter,
            style = Stroke(width = 8.dp.toPx())
        )
        drawCircle(
            color = Color(session.currentColor),
            radius = loupeRadius + 2.dp.toPx(),
            center = loupeCenter,
            style = Stroke(width = 6.dp.toPx())
        )
        drawCircle(
            color = Color.White,
            radius = loupeRadius - 1.dp.toPx(),
            center = loupeCenter,
            style = Stroke(width = 1.5.dp.toPx())
        )
    }
}

@Composable
private fun EyedropperBottomBar(
    currentColor: Int,
    isLandscape: Boolean,
    onCancel: () -> Unit,
    onOpenRgbHsv: () -> Unit,
    onApply: () -> Unit,
) {
    val r = android.graphics.Color.red(currentColor)
    val g = android.graphics.Color.green(currentColor)
    val b = android.graphics.Color.blue(currentColor)
    val hex = String.format("#%02X%02X%02X", r, g, b)

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .then(if (isLandscape) Modifier.fillMaxHeight() else Modifier)
            .padding(horizontal = 12.dp, vertical = 10.dp),
        verticalArrangement = if (isLandscape) Arrangement.Center else Arrangement.spacedBy(8.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(34.dp)
                    .clip(CircleShape)
                    .background(Color(currentColor))
                    .border(2.dp, MaterialTheme.colorScheme.outlineVariant, CircleShape)
            )
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "$hex  ·  R:$r G:$g B:$b",
                    style = MaterialTheme.typography.labelLarge,
                    fontWeight = FontWeight.SemiBold,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    text = stringResource(R.string.editor_eyedropper_hint),
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }
        if (isLandscape) Spacer(Modifier.height(12.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            TextButton(onClick = onCancel) {
                Text(stringResource(R.string.action_cancel), maxLines = 1)
            }
            Spacer(Modifier.weight(1f))
            OutlinedButton(
                onClick = onOpenRgbHsv,
                contentPadding = PaddingValues(horizontal = 12.dp, vertical = 0.dp),
                modifier = Modifier.height(36.dp)
            ) {
                Text(stringResource(R.string.editor_eyedropper_tune), maxLines = 1)
            }
            Button(
                onClick = onApply,
                contentPadding = PaddingValues(horizontal = 14.dp, vertical = 0.dp),
                modifier = Modifier.height(36.dp)
            ) {
                Text(stringResource(R.string.editor_color_picker_apply), maxLines = 1)
            }
        }
    }
}


@Composable
private fun SaveAsDialog(
    selectedFormat: ExportFormat,
    originalFormat: ExportFormat,
    overwriteOriginal: Boolean,
    isVaultImage: Boolean = false,
    quality: Int = selectedFormat.defaultQuality,
    onQualityChange: (Int) -> Unit = {},
    onToggleOverwrite: (Boolean) -> Unit,
    onSelectFormat: (ExportFormat) -> Unit,
    onDismiss: () -> Unit,
    onConfirm: () -> Unit
) {
    val effectiveFormat = if (overwriteOriginal) originalFormat else selectedFormat
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(stringResource(R.string.export_format_title)) },
        text = {
            Column(
                modifier = Modifier.verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                if (isVaultImage) {
                    Surface(
                        shape = RoundedCornerShape(10.dp),
                        color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.6f),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Icon(
                                Icons.Outlined.Lock,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.onSecondaryContainer,
                                modifier = Modifier.size(16.dp)
                            )
                            Text(
                                text = stringResource(R.string.editor_vault_save_hint),
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSecondaryContainer,
                                fontWeight = FontWeight.Medium
                            )
                        }
                    }
                }
                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = if (overwriteOriginal)
                        MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.45f)
                    else
                        MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f),
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { onToggleOverwrite(!overwriteOriginal) }
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 14.dp, vertical = 10.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = stringResource(R.string.dialog_overwrite_original_title),
                                style = MaterialTheme.typography.bodyMedium,
                                fontWeight = FontWeight.SemiBold
                            )
                            Text(
                                text = stringResource(R.string.dialog_overwrite_original_desc),
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        Spacer(Modifier.width(8.dp))
                        Switch(
                            checked = overwriteOriginal,
                            onCheckedChange = onToggleOverwrite
                        )
                    }
                }

                HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.4f))

                Text(
                    text = stringResource(R.string.format_original_subtitle, originalFormat.name),
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                ExportFormat.entries.forEach { format ->
                    val isSelected = if (overwriteOriginal) format == originalFormat else selectedFormat == format
                    val desc = when (format) {
                        ExportFormat.JPEG -> stringResource(R.string.format_jpeg_desc)
                        ExportFormat.PNG -> stringResource(R.string.format_png_desc)
                        ExportFormat.WEBP -> stringResource(R.string.format_webp_desc)
                    }
                    Surface(
                        selected = isSelected,
                        onClick = { if (!overwriteOriginal) onSelectFormat(format) },
                        enabled = !overwriteOriginal,
                        shape = RoundedCornerShape(12.dp),
                        color = if (isSelected) MaterialTheme.colorScheme.primaryContainer else Color.Transparent,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 12.dp, vertical = 10.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            RadioButton(
                                selected = isSelected,
                                onClick = { if (!overwriteOriginal) onSelectFormat(format) },
                                enabled = !overwriteOriginal
                            )
                            Column(Modifier.weight(1f)) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    Text(
                                        text = format.name,
                                        style = MaterialTheme.typography.titleMedium,
                                        fontWeight = FontWeight.SemiBold,
                                        color = if (isSelected) MaterialTheme.colorScheme.onPrimaryContainer else MaterialTheme.colorScheme.onSurface
                                    )
                                    if (format == originalFormat) {
                                        Surface(
                                            color = if (isSelected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.secondaryContainer,
                                            shape = RoundedCornerShape(6.dp),
                                        ) {
                                            Text(
                                                text = stringResource(R.string.format_original_tag),
                                                style = MaterialTheme.typography.labelSmall,
                                                color = if (isSelected) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSecondaryContainer,
                                                modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                                            )
                                        }
                                    }
                                }
                                Text(
                                    text = desc,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = if (isSelected) MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.8f) else MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                    }
                }
                if (effectiveFormat != ExportFormat.PNG) {
                    HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.4f))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = stringResource(R.string.editor_export_quality_title),
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.SemiBold
                        )
                        Text(
                            text = "${quality}%",
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.SemiBold,
                            color = MaterialTheme.colorScheme.primary
                        )
                    }
                    Slider(
                        value = quality.toFloat(),
                        onValueChange = { onQualityChange(it.roundToInt().coerceIn(70, 100)) },
                        valueRange = 70f..100f,
                        steps = 29,
                        modifier = Modifier.fillMaxWidth()
                    )
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        listOf(70, 80, 90, 100).forEach { preset ->
                            FilterChip(
                                modifier = Modifier.weight(1f),
                                selected = quality == preset,
                                onClick = { onQualityChange(preset) },
                                label = {
                                    Text(
                                        text = "${preset}%",
                                        modifier = Modifier.fillMaxWidth(),
                                        textAlign = TextAlign.Center,
                                        maxLines = 1
                                    )
                                }
                            )
                        }
                    }
                }
            }
        },
        confirmButton = {
            Button(onClick = onConfirm) {
                Text(
                    if (overwriteOriginal) stringResource(R.string.action_overwrite)
                    else stringResource(R.string.action_save_copy)
                )
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text(stringResource(R.string.action_cancel))
            }
        }
    )
}

@Composable
private fun ResizeDialog(
    baseWidth: Int,
    baseHeight: Int,
    currentWidth: String,
    currentHeight: String,
    lockAspect: Boolean,
    onDismiss: () -> Unit,
    onApply: (String, String, Long?) -> Unit,
    onReset: () -> Unit
) {
    var selectedMode by remember { mutableIntStateOf(0) }
    var width by remember { mutableStateOf(currentWidth) }
    var height by remember { mutableStateOf(currentHeight) }
    var locked by remember { mutableStateOf(lockAspect) }
    var percentage by remember { mutableFloatStateOf(100f) }
    var targetSizeInput by remember { mutableStateOf("") }
    var isMb by remember { mutableStateOf(false) }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(stringResource(R.string.editor_resize_title)) },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                val tabsScroll = rememberScrollState()
                Row(
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .fadingHorizontalEdges(tabsScroll, edgeWidth = 16.dp)
                        .horizontalScroll(tabsScroll)
                ) {
                    FilterChip(
                        selected = selectedMode == 0,
                        onClick = { selectedMode = 0 },
                        label = { Text(stringResource(R.string.editor_resize_tab_dimensions), maxLines = 1) }
                    )
                    FilterChip(
                        selected = selectedMode == 1,
                        onClick = { selectedMode = 1 },
                        label = { Text(stringResource(R.string.editor_resize_tab_percentage), maxLines = 1) }
                    )
                    FilterChip(
                        selected = selectedMode == 2,
                        onClick = { selectedMode = 2 },
                        label = { Text(stringResource(R.string.editor_resize_tab_filesize), maxLines = 1) }
                    )
                }

                when (selectedMode) {
                    0 -> {
                        Row(
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            OutlinedTextField(
                                value = width,
                                onValueChange = { value ->
                                    val clean = value.filter(Char::isDigit)
                                    width = clean
                                    if (locked && baseWidth > 0) {
                                        clean.toIntOrNull()?.let {
                                            height = (it * baseHeight.toFloat() / baseWidth).toInt().toString()
                                        }
                                    }
                                },
                                modifier = Modifier.weight(1f),
                                label = { Text(stringResource(R.string.editor_width_px)) },
                                singleLine = true,
                                keyboardOptions = androidx.compose.foundation.text.KeyboardOptions(keyboardType = androidx.compose.ui.text.input.KeyboardType.Number)
                            )
                            Text("×")
                            OutlinedTextField(
                                value = height,
                                onValueChange = { value ->
                                    val clean = value.filter(Char::isDigit)
                                    height = clean
                                    if (locked && baseHeight > 0) {
                                        clean.toIntOrNull()?.let {
                                            width = (it * baseWidth.toFloat() / baseHeight).toInt().toString()
                                        }
                                    }
                                },
                                modifier = Modifier.weight(1f),
                                label = { Text(stringResource(R.string.editor_height_px)) },
                                singleLine = true,
                                keyboardOptions = androidx.compose.foundation.text.KeyboardOptions(keyboardType = androidx.compose.ui.text.input.KeyboardType.Number)
                            )
                        }
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Switch(checked = locked, onCheckedChange = { locked = it })
                            Text(stringResource(R.string.editor_lock_aspect), style = MaterialTheme.typography.bodyMedium)
                        }
                    }
                    1 -> {
                        Row(
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            listOf(25f, 50f, 75f).forEach { pct ->
                                FilterChip(
                                    selected = percentage.toInt() == pct.toInt(),
                                    onClick = {
                                        percentage = pct
                                        val factor = pct / 100f
                                        width = (baseWidth * factor).toInt().coerceAtLeast(1).toString()
                                        height = (baseHeight * factor).toInt().coerceAtLeast(1).toString()
                                    },
                                    label = { Text("${pct.toInt()}%") }
                                )
                            }
                        }
                        Text(
                            text = stringResource(R.string.editor_resize_scale, percentage.toInt()),
                            style = MaterialTheme.typography.bodyMedium,
                            fontWeight = FontWeight.Medium
                        )
                        Slider(
                            value = percentage,
                            onValueChange = { pct ->
                                percentage = pct
                                val factor = pct / 100f
                                width = (baseWidth * factor).toInt().coerceAtLeast(1).toString()
                                height = (baseHeight * factor).toInt().coerceAtLeast(1).toString()
                            },
                            valueRange = 10f..100f,
                            steps = 17,
                            modifier = Modifier.fillMaxWidth()
                        )
                        Text(
                            text = stringResource(R.string.editor_resize_result, width.toIntOrNull() ?: baseWidth, height.toIntOrNull() ?: baseHeight),
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.primary
                        )
                    }
                    2 -> {
                        Row(
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            OutlinedTextField(
                                value = targetSizeInput,
                                onValueChange = { v -> targetSizeInput = v.filter { c -> c.isDigit() || c == '.' } },
                                modifier = Modifier.weight(1f),
                                label = { Text(stringResource(R.string.editor_resize_target_size)) },
                                placeholder = { Text(stringResource(R.string.editor_resize_target_size_hint)) },
                                singleLine = true,
                                keyboardOptions = androidx.compose.foundation.text.KeyboardOptions(keyboardType = androidx.compose.ui.text.input.KeyboardType.Decimal)
                            )
                            Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                                FilterChip(
                                    selected = !isMb,
                                    onClick = { isMb = false },
                                    label = { Text(stringResource(R.string.editor_resize_kb), maxLines = 1) }
                                )
                                FilterChip(
                                    selected = isMb,
                                    onClick = { isMb = true },
                                    label = { Text(stringResource(R.string.editor_resize_mb), maxLines = 1) }
                                )
                            }
                        }
                        Text(
                            text = stringResource(R.string.editor_resize_target_desc),
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }

                Text(
                    text = "${stringResource(R.string.editor_original)}: $baseWidth × $baseHeight px",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        },
        confirmButton = {
            Button(onClick = {
                val targetBytes: Long? = if (selectedMode == 2) {
                    val num = targetSizeInput.toDoubleOrNull()
                    if (num != null && num > 0) {
                        if (isMb) (num * 1_000_000).toLong() else (num * 1_000).toLong()
                    } else null
                } else null
                onApply(width, height, targetBytes)
            }) {
                Text(stringResource(R.string.editor_apply))
            }
        },
        dismissButton = {
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                TextButton(onClick = {
                    width = baseWidth.toString()
                    height = baseHeight.toString()
                    percentage = 100f
                    targetSizeInput = ""
                    onReset()
                }) {
                    Text(stringResource(R.string.editor_original))
                }
                TextButton(onClick = onDismiss) {
                    Text(stringResource(R.string.action_cancel))
                }
            }
        }
    )
}
