package com.lechugones.cocina.feature.recipes.editor

import com.lechugones.cocina.domain.product.ProductKey
import com.lechugones.cocina.domain.recipe.IngredientLink
import org.junit.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

class EditorFormsEditedTest {
    private val potatoes = IngredientLink(ProductKey("mercadona", "3400"), preferred = true)
    private val before =
        IngredientForm(
            name = "patata",
            quantity = "700",
            matchQuery = "patata",
            matchPackage = "3 kg",
            storeBrandOk = false,
            links = listOf(potatoes),
        )

    @Test
    fun `same ingredient keeps its links`() {
        val after = before.copy(name = "Patata ", quantity = "800")
        assertEquals(after, EditorForms.edited(before, after))
    }

    @Test
    fun `renamed ingredient drops links and untouched hints`() {
        val result = EditorForms.edited(before, before.copy(name = "boniato"))
        assertTrue(result.links.isEmpty())
        assertEquals("", result.matchQuery)
        assertEquals("", result.matchPackage)
        assertTrue(result.storeBrandOk)
        assertEquals("700", result.quantity)
    }

    @Test
    fun `hints changed in the same edit are kept`() {
        val after = before.copy(name = "boniato", matchQuery = "boniato", matchPackage = "1 kg")
        val result = EditorForms.edited(before, after)
        assertTrue(result.links.isEmpty())
        assertEquals("boniato", result.matchQuery)
        assertEquals("1 kg", result.matchPackage)
    }
}
