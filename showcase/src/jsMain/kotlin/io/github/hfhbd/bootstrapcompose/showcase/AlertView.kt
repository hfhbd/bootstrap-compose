package io.github.hfhbd.bootstrapcompose.showcase

import androidx.compose.runtime.*
import io.github.hfhbd.bootstrapcompose.*
import org.jetbrains.compose.web.dom.*

@Composable
fun AlertView() {
    Color.values().forEach {
        var show by remember { mutableStateOf(true) }
        if (show) {
            Alert(it) {
                Text("A simple alert—check it out!")
                Link("#") {
                    Text("Example link")
                }
                val badgeColor = if (it == Color.Secondary) Color.Primary else it
                Badge(badgeColor) {
                    Text("Badge sample")
                }
                CloseButton {
                    show = false
                }
            }
        }
    }
}
