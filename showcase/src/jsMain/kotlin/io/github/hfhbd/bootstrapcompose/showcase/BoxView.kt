package io.github.hfhbd.bootstrapcompose.showcase

import androidx.compose.runtime.*
import io.github.hfhbd.bootstrapcompose.*
import io.github.hfhbd.bootstrapcompose.BorderSpec.BorderWidth.Thicker
import io.github.hfhbd.bootstrapcompose.SpacingSpecs.SpacingSize
import io.github.hfhbd.bootstrapcompose.SpacingSpecs.SpacingSize.Large
import io.github.hfhbd.bootstrapcompose.SpacingSpecs.SpacingSize.Small
import io.github.hfhbd.bootstrapcompose.Text.Alignment
import io.github.hfhbd.bootstrapcompose.Text.Alignment.Center
import io.github.hfhbd.bootstrapcompose.Text.Style.Italic
import io.github.hfhbd.bootstrapcompose.Text.Transform.Uppercase
import io.github.hfhbd.bootstrapcompose.Text.Weight.Bold
import io.github.hfhbd.bootstrapcompose.Text.Wraps.NoWrap
import io.github.hfhbd.bootstrapcompose.icons.*
import org.jetbrains.compose.web.*
import org.jetbrains.compose.web.dom.*
import org.jetbrains.compose.web.svg.*

@OptIn(ExperimentalComposeWebSvgApi::class)
@Composable
fun BoxView() {
    Container {
        Row {
            Column {
                Box(
                    styling = {
                        Margins {
                            Top {
                                size = Large
                            }
                        }
                        Borders {
                            All {
                                width = Thicker
                                color = Color.Primary
                            }
                            radius(BorderSpec.BorderRadius.Top, BorderSpec.RadiusSize.Large)
                        }
                        Text {
                            align(alignment = Center)
                            style = Italic
                        }
                    }
                ) {
                    Text("Thick primary color borders with large radius on top corners and a resized Bootstrap icon")
                    Bootstrap {
                        height(50)
                        width(50)
                        fill("green")
                    }
                }
            }

            Column {
                Box(styling = {
                    Margins {
                        All {
                            size = Large
                        }
                    }

                    Borders {
                        All {
                            width = Thicker
                            color = Color.Primary
                        }
                        radius(type = BorderSpec.BorderRadius.Pill, size = BorderSpec.RadiusSize.Small)
                    }

                    Padding {
                        (Start + End) {
                            size = Large
                        }
                    }

                    Background {
                        color = Color.Danger
                        gradient = true
                    }

                    Text {
                        align(Center)
                    }
                }) {
                    Text("Thick primary color pillbox borders")
                }
            }

            Column {
                Box(styling = {
                    Margins {
                        All {
                            size = Large
                        }
                    }

                    Borders {
                        (Top + Bottom) {
                            width = Thicker
                            color = Color.Primary
                        }
                    }
                }) {
                    Text("Top and Bottom borders")
                }
            }

            Column {
                Color.values().forEach {
                    BackgroundGradientBox(it)
                }
            }
        }
    }
}

@Composable
private fun BackgroundGradientBox(color: Color) {
    Box(styling = {
        Background {
            this.color = color
            gradient = true
        }
        Padding {
            All { size = SpacingSize.Medium }
        }
        Margins {
            Bottom {
                size = Small
            }
        }
        Text {
            align(Alignment.Start)
            align(Center, Breakpoint.Medium)
            align(Alignment.End, Breakpoint.Large)
            wrap = NoWrap
            transform = Uppercase
            size = 4
            weight = Bold
        }
    }) {
        Text(color.toString())
    }
}
