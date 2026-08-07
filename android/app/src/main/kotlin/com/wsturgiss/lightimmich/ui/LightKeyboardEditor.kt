package com.wsturgiss.lightimmich.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.BasicText
import androidx.compose.foundation.text.input.TextFieldState
import androidx.compose.foundation.text.input.delete
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.text.TextRange
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.TextUnit
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.compose.viewModel
import com.thelightphone.lp3Keyboard.ui.DarkKeyboardColors
import com.thelightphone.lp3Keyboard.ui.KeyboardOptions
import com.thelightphone.lp3Keyboard.ui.LayoutOptions
import com.thelightphone.lp3Keyboard.ui.LightKeyboardColors
import com.thelightphone.lp3Keyboard.ui.LocalKeyboardColors
import com.thelightphone.lp3Keyboard.ui.Lp3KeyboardTheme
import com.thelightphone.lp3Keyboard.ui.Lp3KeyboardWrapper
import com.thelightphone.lp3Keyboard.ui.SpecialKey
import com.thelightphone.lp3Keyboard.ui.viewmodel.EnQwertyLp3KeyboardViewModel
import com.thelightphone.lp3Keyboard.ui.viewmodel.Lp3KeyboardViewModel
import com.thelightphone.lp3Keyboard.ui.viewmodel.Lp3RepeatableKeyboardCallback
import com.thelightphone.lp3Keyboard.ui.viewmodel.defaultEmojis
import com.thelightphone.sdk.ui.LightBarButton
import com.thelightphone.sdk.ui.LightBottomBar
import com.thelightphone.sdk.ui.LightIcons
import com.thelightphone.sdk.ui.LightThemeColors
import com.thelightphone.sdk.ui.LightThemeTokens
import com.thelightphone.sdk.ui.LightTopBar
import com.thelightphone.sdk.ui.LightTopBarCenter
import com.thelightphone.sdk.ui.gridUnitsAsDp
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import java.util.UUID

@Composable
fun LightKeyboardEditor(
    title: String,
    initialValue: String,
    password: Boolean,
    onSubmit: (String) -> Unit,
    onBack: () -> Unit,
) {
    val state = rememberTextFieldState(initialValue)
    val inputStyle = LightThemeTokens.typography.paragraph.lightPhoneScaled()
    var passwordVisible by remember { mutableStateOf(password) }
    val currentSubmit by rememberUpdatedState(onSubmit)
    val options = remember { MutableStateFlow(defaultKeyboardOptions()) }
    val callback = remember(state) {
        LightKeyboardCallback(state) { currentSubmit(state.text.toString()) }
    }
    // The view model retains its callback after this editor leaves composition. Each
    // editor session needs its own callback so it updates the visible text state.
    val editorSession = remember { UUID.randomUUID().toString() }
    val keyboard: Lp3KeyboardViewModel<*> = viewModel<EnQwertyLp3KeyboardViewModel<*>>(
        key = "ImmichKeyboard-$title-$editorSession",
        factory = keyboardFactory(callback, options),
    )

    Surface {
        Column(Modifier.fillMaxSize()) {
            LightTopBar(
                leftButton = LightBarButton.LightIcon(LightIcons.BACK, onClick = onBack),
                center = LightTopBarCenter.Text(title),
                rightButton = if (password) {
                    LightBarButton.Text(
                        text = if (passwordVisible) "HIDE" else "SHOW",
                        contentDescription = if (passwordVisible) "Hide API key" else "Show API key",
                        onClick = { passwordVisible = !passwordVisible },
                    )
                } else null,
            )
            Box(
                Modifier
                    .weight(1f)
                    .fillMaxWidth()
                    .padding(horizontal = 2f.gridUnitsAsDp()),
                contentAlignment = Alignment.TopStart,
            ) {
                BasicText(
                    text = if (password && !passwordVisible) "•".repeat(state.text.length) else state.text.toString(),
                    style = inputStyle.copy(color = LightThemeTokens.colors.content),
                    maxLines = 1,
                    softWrap = false,
                    overflow = TextOverflow.StartEllipsis,
                )
            }
            EmbeddedLightKeyboard(keyboard)
            LightBottomBar(
                listOf(
                    LightBarButton.Text("DONE", onClick = { onSubmit(state.text.toString()) }),
                ),
            )
        }
    }
}

@Composable
private fun TextStyle.lightPhoneScaled(): TextStyle {
    val scale = LocalConfiguration.current.screenHeightDp / 600f
    return copy(
        fontSize = fontSize.scaledBy(scale),
        lineHeight = lineHeight.scaledBy(scale),
        letterSpacing = letterSpacing.scaledBy(scale),
    )
}

private fun TextUnit.scaledBy(scale: Float) = if (this == TextUnit.Unspecified) this else this * scale

@Composable
private fun EmbeddedLightKeyboard(viewModel: Lp3KeyboardViewModel<*>) {
    val colors = if (LightThemeTokens.colors == LightThemeColors.Light) LightKeyboardColors else DarkKeyboardColors
    Lp3KeyboardTheme(colors) {
        Box(
            Modifier
                .fillMaxWidth()
                .background(LocalKeyboardColors.current.background)
                .padding(top = 10.dp),
        ) {
            Lp3KeyboardWrapper(viewModel)
        }
    }
}

private fun keyboardFactory(
    callback: Lp3RepeatableKeyboardCallback,
    options: StateFlow<KeyboardOptions>,
): ViewModelProvider.Factory = object : ViewModelProvider.Factory {
    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T =
        EnQwertyLp3KeyboardViewModel<Unit>(
            callback,
            keyboardOptionsFlow = options,
            optionsForLayout = { LayoutOptions(displayCloseButton = !it.isRootLayout) },
        ) as T
}

private fun defaultKeyboardOptions() = KeyboardOptions(
    emojis = defaultEmojis,
    displayReturn = true,
    displayVoice = true,
    enableKeyAnimation = true,
    swipeEnabled = false,
)

private class LightKeyboardCallback(
    private val state: TextFieldState,
    private val onReturn: () -> Unit,
) : Lp3RepeatableKeyboardCallback {
    override fun onKeyPressed(code: Int) = Unit
    override fun onKeyReleased(code: Int) = insert(buildString { appendCodePoint(code) })
    override fun onKeyLongPressed(code: Int) = Unit
    override fun onKeyRepeated(code: Int) = insert(buildString { appendCodePoint(code) })
    override fun onSubmitWord(word: CharSequence) = insert(word.toString())

    override fun onSpecialKeyPressed(key: SpecialKey) {
        if (key == SpecialKey.Space) insert(" ")
    }

    override fun onSpecialKeyReleased(key: SpecialKey) {
        when (key) {
            SpecialKey.Backspace -> deleteBeforeCursor()
            SpecialKey.Return -> onReturn()
            else -> Unit
        }
    }

    override fun onSpecialKeyLongPressed(key: SpecialKey) {
        if (key == SpecialKey.Backspace) deleteWord()
    }

    override fun onSpecialKeyRepeated(key: SpecialKey) {
        if (key == SpecialKey.Space) insert(" ")
    }

    private fun insert(value: String) = state.edit {
        val start = selection.min
        replace(start, selection.max, value)
        selection = TextRange(start + value.length)
    }

    private fun deleteBeforeCursor() = state.edit {
        val end = selection.min
        if (end > 0) {
            delete(end - 1, end)
            selection = TextRange(end - 1)
        }
    }

    private fun deleteWord() {
        val end = state.selection.min
        val start = state.text.subSequence(0, end).toString().trimEnd().lastIndexOf(' ').plus(1)
        state.edit {
            delete(start, end)
            selection = TextRange(start)
        }
    }
}
