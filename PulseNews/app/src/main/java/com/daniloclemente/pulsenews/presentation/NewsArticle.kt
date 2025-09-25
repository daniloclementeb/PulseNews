package com.daniloclemente.pulsenews.presentation

import org.simpleframework.xml.Element
import org.simpleframework.xml.Root

@Root(name = "rss", strict = false) // Supondo que o elemento raiz do seu XML seja <rss>
data class NewsArticle(
    @field:Element(name = "channel")
    var channel: Canal = Canal() // Fornece uma instância padrão de Canal
)
// Não é necessário o bloco {} vazio para data classes simples