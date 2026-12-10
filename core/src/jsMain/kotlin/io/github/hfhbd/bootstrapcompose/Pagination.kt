package io.github.hfhbd.bootstrapcompose

import androidx.compose.runtime.*
import org.jetbrains.compose.web.dom.*
import org.jetbrains.compose.web.dom.Text
import org.w3c.dom.*

@Composable
public fun Pagination(
    size: PaginationSize = PaginationSize.Normal,
    styling: (Styling.() -> Unit)? = null,
    attrs: AttrBuilderContext<HTMLUListElement>? = null,
    content: @Composable PaginationScope.() -> Unit
) {
    Style
    val style = styling?.let {
        Styling().apply(it).generate()
    }

    Ul(attrs = {
        classes("pagination")
        classes(size.toString())
        if (style != null) {
            classes(classes = style)
        }
        attrs?.invoke(this)
    }) {
        PaginationScope().content()
    }
}

public enum class PaginationSize(private val classes: String) {
    Normal(""), Small("pagination-sm"), Large("pagination-lg");

    override fun toString(): String = classes
}

public class PaginationScope {
    @Composable
    public fun PageItem(active: Boolean = false, disabled: Boolean = false, content: ContentBuilder<HTMLLIElement>) {
        Style
        Li(attrs = {
            classes("page-item")
            if (active) {
                classes(BSClasses.active)
            }
            if (disabled) {
                classes(BSClasses.disabled)
            }
        }) {
            content()
        }
    }

    @Composable
    public fun PageLink(title: String, onClick: () -> Unit) {
        Style
        A(attrs = {
            classes("page-link")
            onClick {
                onClick()
            }
        }) {
            Text(title)
        }
    }
}
