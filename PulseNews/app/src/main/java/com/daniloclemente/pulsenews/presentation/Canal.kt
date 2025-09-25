package com.daniloclemente.pulsenews.presentation

import org.simpleframework.xml.ElementList
import org.simpleframework.xml.Root

@Root(name="channel", strict = false) // É comum que o elemento raiz de um feed RSS seja <channel>
data class Canal(
    @field:ElementList(name = "item", inline = true, required = false)
    var item: List<Item> = mutableListOf() // Fornece uma lista vazia como valor padrão
)
