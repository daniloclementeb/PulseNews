package com.daniloclemente.pulsenews.presentation

import org.simpleframework.xml.Element
import org.simpleframework.xml.Root

@Root(name = "item", strict = false)
data class Item @JvmOverloads constructor( // @JvmOverloads pode ser útil se você também instancia isso do Java
    @field:Element(name = "title")
    var title: String,

    @field:Element(name = "link")
    var link: String,

    @field:Element(name = "description")
    var description: String,

    @field:Element(name = "pubDate")
    var pubDate: String
) {
    // Construtor sem argumentos para SimpleXML
    @Suppress("unused")
    constructor() : this("", "", "", "")
}