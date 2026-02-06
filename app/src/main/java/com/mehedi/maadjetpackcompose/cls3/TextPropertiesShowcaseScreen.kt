@file:OptIn(ExperimentalMaterial3Api::class)

package com.mehedi.maadjetpackcompose.cls3

import androidx.compose.foundation.text.selection.SelectionContainer
import androidx.compose.ui.graphics.Shadow
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.*
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.text.style.TextDirection
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun TextPropertiesShowcaseScreen() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(20.dp)
    ) {

        // 1. Basic Text
        Text("Basic Text")

        // 2. Color, Size, Weight, Style
        Text(
            text = "Color · Size · Weight · Italic",
            color = Color(0xFF1565C0),
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            fontStyle = FontStyle.Italic
        )

        // 3. Alignment, Line Height, Letter Spacing
        Text(
            text = "Centered text with line height and letter spacing",
            textAlign = TextAlign.Center,
            lineHeight = 26.sp,
            letterSpacing = 1.5.sp,
            modifier = Modifier.fillMaxWidth()
        )

        // 4. MaxLines & Overflow
        Text(
            text = "This is a very very long text to demonstrate ellipsis overflow behavior",
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )

        // 5. Text Decoration
        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            Text("Underline", textDecoration = TextDecoration.Underline)
            Text("Strike", textDecoration = TextDecoration.LineThrough)
        }

        // 6. Font Family
        Text(
            text = "Monospace Font",
            fontFamily = FontFamily.Monospace
        )

        // 7. TextStyle (Recommended)
        Text(
            text = "Using TextStyle",
            style = TextStyle(
                fontSize = 18.sp,
                fontWeight = FontWeight.Medium,
                color = Color(0xFF2E7D32)
            )
        )

        // 8. Material Typography
        Text(
            text = "Material Headline",
            style = MaterialTheme.typography.headlineMedium
        )

        // 9. AnnotatedString (Multi-style)
        Text(
            buildAnnotatedString {
                append("Hello ")
                withStyle(SpanStyle(color = Color.Red, fontWeight = FontWeight.Bold)) {
                    append("Compose")
                }
            }
        )

        // 10. Clickable Text
        Text(
            text = "Clickable Text",
            modifier = Modifier.clickable { }
        )

        // 11. Shadow
        Text(
            text = "Shadow Text",
            style = TextStyle(
                shadow = Shadow(
                    color = Color.Gray,
                    offset = Offset(2f, 2f),
                    blurRadius = 4f
                )
            )
        )

        // 12. Modifier usage
        Text(
            text = "Padding · Background · Width",
            modifier = Modifier
                .fillMaxWidth()
                .background(Color.LightGray)
                .padding(12.dp)
        )

        // 13. Selectable Text
        SelectionContainer {
            Text("Selectable Text")
        }

        // 14. RTL Text
        Text(
            text = "مرحبا بالعالم",
            style = TextStyle(textDirection = TextDirection.Rtl)
        )
    }
}

@Preview(showBackground = true)
@Composable
fun TextPropertiesShowcasePreview() {
    MaterialTheme {
        TextPropertiesShowcaseScreen()
    }
}