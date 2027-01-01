// Copyright (c) 2026 Arun Kaswan
// SPDX-License-Identifier: Apache-2.0

package com.akk.brodue.common

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.TextRange
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.OffsetMapping
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.text.input.TransformedText
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import com.akk.brodue.model.CountryCodes
import ui.feice.mochi.basic.MochiTextFieldDefaults
import ui.feice.mochi.basic.Text
import ui.feice.mochi.icons.MochiIconStyle
import ui.feice.mochi.icons.MochiIonicon
import ui.feice.mochi.theme.LocalContentColor
import ui.feice.mochi.theme.MochiTheme

private val GreyLight = Color(0xFF8A93A3)
private val GreyDark = Color(0xFF98A1B3)
private const val Placeholder = "Mobile Number"
private const val MaxDigitCount = 15

@Composable
fun MobileNumberField(
    value: String,
    onValueChange: (String) -> Unit,
    modifier: Modifier = Modifier,
    focusRequester: FocusRequester? = null,
) {
    val colors = MochiTextFieldDefaults.colors()
    val grey = if (MochiTheme.colorScheme.isDark) GreyDark else GreyLight
    var fieldValue by remember { mutableStateOf(TextFieldValue(value, TextRange(value.length))) }
    LaunchedEffect(value) {
        if (fieldValue.text != value) {
            fieldValue = TextFieldValue(value, TextRange(value.length))
        }
    }

    Row(
        modifier
            .fillMaxWidth()
            .heightIn(min = MochiTextFieldDefaults.Height)
            .background(colors.container, MochiTextFieldDefaults.Shape)
            .padding(
                start = MochiTextFieldDefaults.LeadingIconInset,
                end = MochiTextFieldDefaults.HorizontalPadding,
            ),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        CompositionLocalProvider(LocalContentColor provides colors.icon) {
            MochiIonicon("call", style = MochiIconStyle.Filled)
        }
        Spacer(Modifier.width(10.dp))
        Box(Modifier.weight(1f)) {
            BasicTextField(
                value = fieldValue,
                onValueChange = { v ->
                    val formatted = formatMobile(v.text)
                    fieldValue = TextFieldValue(formatted, TextRange(formatted.length))
                    onValueChange(formatted)
                },
                singleLine = true,
                textStyle = MochiTheme.textStyles.body.copy(color = colors.content),
                visualTransformation = CountryCodeGreyTransformation(grey, colors.content),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
                cursorBrush = SolidColor(colors.cursor),
                modifier = Modifier
                    .fillMaxWidth()
                    .then(focusRequester?.let { Modifier.focusRequester(it) } ?: Modifier),
            )
            if (fieldValue.text.isEmpty()) {
                Text(
                    text = Placeholder,
                    color = colors.placeholder,
                    style = MochiTheme.textStyles.body,
                )
            }
        }
    }
}

/** Keeps only digits and a leading `+`, then applies the spacing rules. */
internal fun formatMobile(input: String): String {
    val trimmed = input.trim()
    if (trimmed.isEmpty()) return ""
    val hasPlus = trimmed.startsWith("+")
    val afterPlus = if (hasPlus) trimmed.substring(1).filter(Char::isAsciiDigit) else ""
    if (hasPlus && afterPlus.isEmpty()) return "+"

    var countryCode: String? = null
    if (hasPlus) {
        for (country in CountryCodes.list.sortedByDescending { it.code.length }) {
            val codeDigits = country.code.filter(Char::isAsciiDigit)
            if (afterPlus.startsWith(codeDigits)) {
                countryCode = country.code
                break
            }
        }
    }

    val codeDigits = countryCode?.filter(Char::isAsciiDigit).orEmpty()
    val allDigits = (if (hasPlus) afterPlus else trimmed.filter(Char::isAsciiDigit)).take(MaxDigitCount)
    val numberDigits = allDigits.drop(codeDigits.length)
    val formattedNumber = formatDigits(numberDigits)

    return when {
        countryCode != null -> if (formattedNumber.isEmpty()) countryCode else "$countryCode $formattedNumber"
        hasPlus -> "+$formattedNumber"
        else -> formattedNumber
    }
}

private fun formatDigits(digits: String): String = when {
    digits.isEmpty() -> ""
    digits.length <= 5 -> digits
    digits.length <= 10 -> digits.substring(0, 5) + " " + digits.substring(5)
    else -> digits.chunked(3).joinToString(" ")
}

private fun Char.isAsciiDigit(): Boolean = this in '0'..'9'

/** Text is already formatted; this only paints `+code` grey. Length is unchanged. */
private class CountryCodeGreyTransformation(
    private val grey: Color,
    private val normal: Color,
) : VisualTransformation {
    override fun filter(text: AnnotatedString): TransformedText {
        val source = text.text
        var greyEnd = 0
        if (source.startsWith("+")) {
            val digitsAfterPlus = source.substring(1).takeWhile(Char::isAsciiDigit)
            for (country in CountryCodes.list.sortedByDescending { it.code.length }) {
                val codeDigits = country.code.filter(Char::isAsciiDigit)
                if (digitsAfterPlus.startsWith(codeDigits)) {
                    greyEnd = codeDigits.length + 1
                    break
                }
            }
        }
        val styled = AnnotatedString.Builder(source).apply {
            if (greyEnd > 0) {
                addStyle(SpanStyle(color = grey), 0, greyEnd)
                addStyle(SpanStyle(color = normal), greyEnd, source.length)
            }
        }.toAnnotatedString()
        return TransformedText(styled, OffsetMapping.Identity)
    }
}
